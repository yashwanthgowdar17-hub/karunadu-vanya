package com.karunada.vanya.fragments;

import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton;
import com.google.firebase.database.ValueEventListener;
import com.karunada.vanya.AlertReportActivity;
import com.karunada.vanya.R;
import com.karunada.vanya.adapters.AlertAdapter;
import com.karunada.vanya.models.WildlifeAlert;
import com.karunada.vanya.utils.FirebaseManager;
import java.util.ArrayList;
import java.util.List;

public class AlertsFragment extends Fragment {

    private RecyclerView rvActiveAlerts, rvExpiredAlerts;
    private AlertAdapter activeAdapter, expiredAdapter;
    private ValueEventListener alertListener;
    private TextView tvNoAlerts, tvActiveCount;
    private View progressBar;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater,
                             @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_alerts, container, false);

        rvActiveAlerts  = view.findViewById(R.id.rv_active_alerts);
        rvExpiredAlerts = view.findViewById(R.id.rv_expired_alerts);
        tvNoAlerts      = view.findViewById(R.id.tv_no_alerts);
        tvActiveCount   = view.findViewById(R.id.tv_active_count);
        progressBar     = view.findViewById(R.id.progress_alerts);

        rvActiveAlerts.setLayoutManager(new LinearLayoutManager(getContext()));
        rvExpiredAlerts.setLayoutManager(new LinearLayoutManager(getContext()));

        activeAdapter  = new AlertAdapter(new ArrayList<>(), false,
                alertId -> FirebaseManager.getInstance().verifyAlert(alertId));
        expiredAdapter = new AlertAdapter(new ArrayList<>(), true, null);

        rvActiveAlerts.setAdapter(activeAdapter);
        rvExpiredAlerts.setAdapter(expiredAdapter);

        // FAB — report new alert
        ExtendedFloatingActionButton fab = view.findViewById(R.id.fab_report);
        fab.setOnClickListener(v ->
                startActivity(new Intent(getContext(), AlertReportActivity.class)));

        listenForAlerts();
        return view;
    }

    private void listenForAlerts() {
        progressBar.setVisibility(View.VISIBLE);

        alertListener = FirebaseManager.getInstance()
                .listenForActiveAlerts(new FirebaseManager.OnAlertsLoadedListener() {
                    @Override
                    public void onLoaded(List<WildlifeAlert> active, List<WildlifeAlert> expired) {
                        progressBar.setVisibility(View.GONE);

                        activeAdapter.updateData(active);
                        expiredAdapter.updateData(expired);

                        tvActiveCount.setText(active.size() + " Active Alert" + (active.size() != 1 ? "s" : ""));
                        tvNoAlerts.setVisibility(active.isEmpty() ? View.VISIBLE : View.GONE);
                    }

                    @Override
                    public void onError(String error) {
                        progressBar.setVisibility(View.GONE);
                        tvNoAlerts.setVisibility(View.VISIBLE);
                        tvNoAlerts.setText("⚡ Error loading alerts. Check internet.");
                    }
                });
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        FirebaseManager.getInstance().removeAlertListener(alertListener);
    }
}
