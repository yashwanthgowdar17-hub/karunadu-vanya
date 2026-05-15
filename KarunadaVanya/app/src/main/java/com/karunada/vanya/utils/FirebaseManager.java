package com.karunada.vanya.utils;

import androidx.annotation.NonNull;
import com.google.firebase.database.DataSnapshot;
import com.google.firebase.database.DatabaseError;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;
import com.google.firebase.database.Query;
import com.google.firebase.database.ValueEventListener;
import com.karunada.vanya.models.WildlifeAlert;
import java.util.ArrayList;
import java.util.List;
import timber.log.Timber;

/**
 * FirebaseManager
 * ─────────────────────────────────────────────────────────────────
 * Handles ALL Firebase Realtime Database operations for alerts.
 *
 * Database URL: https://karunada-vanya-default-rtdb.firebaseio.com
 *
 * Structure:
 *   /alerts
 *     /{push_id}
 *       animalType, animalEmoji, location, description,
 *       reportedBy, timestamp, expiresAt, isActive, verifiedCount
 */
public class FirebaseManager {

    private static final String TAG = "FirebaseManager";
    private static final String ALERTS_NODE = "alerts";

    private static FirebaseManager instance;
    private final DatabaseReference alertsRef;

    private FirebaseManager() {
        FirebaseDatabase db = FirebaseDatabase.getInstance();
        // Keep data synced locally for offline support
        db.getReference(ALERTS_NODE).keepSynced(true);
        alertsRef = db.getReference(ALERTS_NODE);
    }

    public static synchronized FirebaseManager getInstance() {
        if (instance == null) {
            instance = new FirebaseManager();
        }
        return instance;
    }

    // ══════════════════════════════════════════
    //  POST a new alert
    // ══════════════════════════════════════════
    public void postAlert(WildlifeAlert alert, OnAlertPostedListener listener) {
        // Firebase push() generates a unique key
        DatabaseReference newRef = alertsRef.push();
        alert.setAlertId(newRef.getKey());

        newRef.setValue(alert)
                .addOnSuccessListener(unused -> {
                    Timber.d("Alert posted: %s", alert.getAlertId());
                    if (listener != null) listener.onSuccess(alert.getAlertId());
                })
                .addOnFailureListener(e -> {
                    Timber.e(e, "Failed to post alert");
                    if (listener != null) listener.onFailure(e.getMessage());
                });
    }

    // ══════════════════════════════════════════
    //  LISTEN for real-time active alerts
    //  Only fetches alerts from last 6 hours
    // ══════════════════════════════════════════
    public ValueEventListener listenForActiveAlerts(OnAlertsLoadedListener listener) {
        long sixHoursAgo = System.currentTimeMillis() - WildlifeAlert.SIX_HOURS_MS;

        Query query = alertsRef
                .orderByChild("timestamp")
                .startAt(sixHoursAgo)
                .limitToLast(50);

        ValueEventListener vel = new ValueEventListener() {
            @Override
            public void onDataChange(@NonNull DataSnapshot snapshot) {
                List<WildlifeAlert> activeAlerts = new ArrayList<>();
                List<WildlifeAlert> expiredAlerts = new ArrayList<>();

                for (DataSnapshot child : snapshot.getChildren()) {
                    WildlifeAlert alert = child.getValue(WildlifeAlert.class);
                    if (alert != null) {
                        alert.setAlertId(child.getKey());
                        if (alert.isValid()) {
                            activeAlerts.add(0, alert); // newest first
                        } else {
                            expiredAlerts.add(0, alert);
                        }
                    }
                }

                Timber.d("Loaded %d active, %d expired alerts", activeAlerts.size(), expiredAlerts.size());
                if (listener != null) listener.onLoaded(activeAlerts, expiredAlerts);
            }

            @Override
            public void onCancelled(@NonNull DatabaseError error) {
                Timber.e("Firebase error: %s", error.getMessage());
                if (listener != null) listener.onError(error.getMessage());
            }
        };

        query.addValueEventListener(vel);
        return vel; // caller must remove listener in onDestroy
    }

    // ══════════════════════════════════════════
    //  VERIFY an alert (community confirmation)
    // ══════════════════════════════════════════
    public void verifyAlert(String alertId) {
        alertsRef.child(alertId).child("verifiedCount")
                .get()
                .addOnSuccessListener(snapshot -> {
                    long count = snapshot.getValue(Long.class) != null
                            ? snapshot.getValue(Long.class) : 0;
                    alertsRef.child(alertId).child("verifiedCount").setValue(count + 1);
                    Timber.d("Alert %s verified, count now %d", alertId, count + 1);
                });
    }

    // ══════════════════════════════════════════
    //  REMOVE listener (call in onDestroy)
    // ══════════════════════════════════════════
    public void removeAlertListener(ValueEventListener listener) {
        if (listener != null) {
            alertsRef.removeEventListener(listener);
        }
    }

    // ══════════════════════════════════════════
    //  SEED demo data (for demo purposes)
    // ══════════════════════════════════════════
    public void seedDemoAlerts() {
        alertsRef.get().addOnSuccessListener(snapshot -> {
            if (!snapshot.exists() || snapshot.getChildrenCount() == 0) {
                // No data yet — seed demo alerts
                WildlifeAlert a1 = new WildlifeAlert(
                        "ELEPHANT", "🐘",
                        "Nagarhole · HD Kote Road, near km 14",
                        "Herd of 6 elephants moving towards paddy fields",
                        "Siddapura Village"
                );
                a1.setVerifiedCount(3);
                postAlert(a1, null);

                WildlifeAlert a2 = new WildlifeAlert(
                        "LEOPARD", "🐆",
                        "Bandipur Fringe · Near Mangala village",
                        "Single leopard spotted near cattle shed at dusk",
                        "Mangala Village"
                );
                a2.setVerifiedCount(2);
                // Set timestamp to 4 hours ago
                a2.setTimestamp(System.currentTimeMillis() - (4 * 60 * 60 * 1000));
                a2.setExpiresAt(a2.getTimestamp() + WildlifeAlert.SIX_HOURS_MS);
                postAlert(a2, null);

                Timber.d("Demo alerts seeded");
            }
        });
    }

    // ══════════════════════════════════════════
    //  Interfaces / Callbacks
    // ══════════════════════════════════════════
    public interface OnAlertPostedListener {
        void onSuccess(String alertId);
        void onFailure(String error);
    }

    public interface OnAlertsLoadedListener {
        void onLoaded(List<WildlifeAlert> active, List<WildlifeAlert> expired);
        void onError(String error);
    }
}
