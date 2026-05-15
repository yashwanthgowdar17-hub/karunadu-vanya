package com.karunada.vanya.models;

import com.google.firebase.database.ServerValue;
import java.util.Map;

/**
 * WildlifeAlert - stored in Firebase Realtime Database
 * Path: /alerts/{alertId}
 *
 * Firebase Structure:
 * alerts/
 *   └── alertId/
 *         ├── animalType: "ELEPHANT"
 *         ├── animalEmoji: "🐘"
 *         ├── location: "Near HD Kote Road, km 14"
 *         ├── description: "Herd of 6 elephants moving towards fields"
 *         ├── reportedBy: "Village_Siddapura"
 *         ├── timestamp: 1718000000000   (server timestamp)
 *         ├── expiresAt: 1718021600000   (timestamp + 6h)
 *         ├── isActive: true
 *         └── verifiedCount: 3
 */
public class WildlifeAlert {

    public static final long SIX_HOURS_MS = 6 * 60 * 60 * 1000L; // 6 hours in ms

    public enum AnimalType {
        ELEPHANT("🐘", "Elephant"),
        LEOPARD("🐆", "Leopard"),
        TIGER("🐅", "Tiger"),
        WILD_BOAR("🐗", "Wild Boar"),
        OTHER("🐾", "Other Wildlife");

        public final String emoji;
        public final String displayName;

        AnimalType(String emoji, String displayName) {
            this.emoji = emoji;
            this.displayName = displayName;
        }
    }

    private String alertId;
    private String animalType;
    private String animalEmoji;
    private String location;
    private String description;
    private String reportedBy;
    private long timestamp;
    private long expiresAt;
    private boolean isActive;
    private int verifiedCount;

    // Required empty constructor for Firebase deserialization
    public WildlifeAlert() {}

    public WildlifeAlert(String animalType, String animalEmoji, String location,
                          String description, String reportedBy) {
        this.animalType = animalType;
        this.animalEmoji = animalEmoji;
        this.location = location;
        this.description = description;
        this.reportedBy = reportedBy;
        this.timestamp = System.currentTimeMillis();
        this.expiresAt = this.timestamp + SIX_HOURS_MS;
        this.isActive = true;
        this.verifiedCount = 1;
    }

    /** Returns true if alert has NOT expired (within 6 hours) */
    public boolean isValid() {
        return System.currentTimeMillis() < expiresAt && isActive;
    }

    /** Returns how many hours/minutes remain */
    public String getTimeRemaining() {
        long remaining = expiresAt - System.currentTimeMillis();
        if (remaining <= 0) return "Expired";
        long hours = remaining / (1000 * 60 * 60);
        long minutes = (remaining % (1000 * 60 * 60)) / (1000 * 60);
        if (hours > 0) return "Expires in " + hours + "h " + minutes + "m";
        return "Expires in " + minutes + "m";
    }

    /** Returns time ago string */
    public String getTimeAgo() {
        long diff = System.currentTimeMillis() - timestamp;
        long hours = diff / (1000 * 60 * 60);
        long minutes = (diff % (1000 * 60 * 60)) / (1000 * 60);
        if (hours > 0) return hours + "h ago";
        if (minutes > 0) return minutes + "m ago";
        return "Just now";
    }

    // ── Getters & Setters ──
    public String getAlertId() { return alertId; }
    public void setAlertId(String alertId) { this.alertId = alertId; }

    public String getAnimalType() { return animalType; }
    public void setAnimalType(String animalType) { this.animalType = animalType; }

    public String getAnimalEmoji() { return animalEmoji; }
    public void setAnimalEmoji(String animalEmoji) { this.animalEmoji = animalEmoji; }

    public String getLocation() { return location; }
    public void setLocation(String location) { this.location = location; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    public String getReportedBy() { return reportedBy; }
    public void setReportedBy(String reportedBy) { this.reportedBy = reportedBy; }

    public long getTimestamp() { return timestamp; }
    public void setTimestamp(long timestamp) { this.timestamp = timestamp; }

    public long getExpiresAt() { return expiresAt; }
    public void setExpiresAt(long expiresAt) { this.expiresAt = expiresAt; }

    public boolean isActive() { return isActive; }
    public void setActive(boolean active) { isActive = active; }

    public int getVerifiedCount() { return verifiedCount; }
    public void setVerifiedCount(int verifiedCount) { this.verifiedCount = verifiedCount; }
}
