package com.karunada.vanya.fragments;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import com.google.firebase.database.ValueEventListener;
import com.karunada.vanya.MainActivity;
import com.karunada.vanya.R;
import com.karunada.vanya.models.WildlifeAlert;
import com.karunada.vanya.utils.FirebaseManager;
import java.util.List;

public class HomeFragment extends Fragment {

    private TextView tvAlertBanner, tvAlertSub, tvAlertTime;
    private View alertBannerCard;
    private ValueEventListener alertListener;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater,
                             @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_home, container, false);

        alertBannerCard = view.findViewById(R.id.card_alert_banner);
        tvAlertBanner   = view.findViewById(R.id.tv_alert_banner_title);
        tvAlertSub      = view.findViewById(R.id.tv_alert_banner_sub);
        tvAlertTime     = view.findViewById(R.id.tv_alert_banner_time);

        // Navigation buttons
        view.findViewById(R.id.btn_wiki).setOnClickListener(v ->
                ((MainActivity) requireActivity()).getSupportFragmentManager()
                        .beginTransaction()
                        .replace(R.id.fragment_container, new WikiFragment())
                        .commit());

        view.findViewById(R.id.btn_alerts).setOnClickListener(v ->
                ((MainActivity) requireActivity()).navigateToAlerts());

        view.findViewById(R.id.btn_guide).setOnClickListener(v ->
                ((MainActivity) requireActivity()).getSupportFragmentManager()
                        .beginTransaction()
                        .replace(R.id.fragment_container, new GuideFragment())
                        .commit());

        view.findViewById(R.id.btn_sounds).setOnClickListener(v ->
                ((MainActivity) requireActivity()).getSupportFragmentManager()
                        .beginTransaction()
                        .replace(R.id.fragment_container, new SoundsFragment())
                        .commit());

        view.findViewById(R.id.card_featured).setOnClickListener(v ->
                ((MainActivity) requireActivity()).getSupportFragmentManager()
                        .beginTransaction()
                        .replace(R.id.fragment_container, new WikiFragment())
                        .commit());

        alertBannerCard.setOnClickListener(v ->
                ((MainActivity) requireActivity()).navigateToAlerts());

        // Seed demo data and load latest alert
        FirebaseManager.getInstance().seedDemoAlerts();
        loadLatestAlert();

        return view;
    }

    private void loadLatestAlert() {
        alertListener = FirebaseManager.getInstance()
                .listenForActiveAlerts(new FirebaseManager.OnAlertsLoadedListener() {
                    @Override
                    public void onLoaded(List<WildlifeAlert> active, List<WildlifeAlert> expired) {
                        if (!active.isEmpty()) {
                            WildlifeAlert latest = active.get(0);
                            alertBannerCard.setVisibility(View.VISIBLE);
                            tvAlertBanner.setText("⚠️ " + latest.getAnimalEmoji()
                                    + " " + latest.getAnimalType() + " Movement Alert");
                            tvAlertSub.setText("📍 " + latest.getLocation());
                            tvAlertTime.setText("🕐 " + latest.getTimeAgo()
                                    + " · " + latest.getTimeRemaining());
                        } else {
                            alertBannerCard.setVisibility(View.GONE);
                        }
                    }
                    @Override
                    public void onError(String error) {
                        alertBannerCard.setVisibility(View.GONE);
                    }
                });
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        FirebaseManager.getInstance().removeAlertListener(alertListener);
    }
}
