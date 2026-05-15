package com.karunada.vanya.adapters;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.button.MaterialButton;
import com.karunada.vanya.R;
import com.karunada.vanya.models.WildlifeAlert;
import java.util.List;

public class AlertAdapter extends RecyclerView.Adapter<AlertAdapter.AlertViewHolder> {

    public interface OnVerifyClickListener {
        void onVerify(String alertId);
    }

    private List<WildlifeAlert> alerts;
    private final boolean isExpired;
    private final OnVerifyClickListener verifyListener;

    public AlertAdapter(List<WildlifeAlert> alerts, boolean isExpired, OnVerifyClickListener listener) {
        this.alerts = alerts;
        this.isExpired = isExpired;
        this.verifyListener = listener;
    }

    public void updateData(List<WildlifeAlert> newData) {
        this.alerts = newData;
        notifyDataSetChanged();
    }

    @NonNull
    @Override
    public AlertViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_alert, parent, false);
        return new AlertViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull AlertViewHolder holder, int position) {
        WildlifeAlert alert = alerts.get(position);
        holder.tvEmoji.setText(alert.getAnimalEmoji());
        holder.tvTitle.setText(alert.getAnimalType() + " Movement Alert");
        holder.tvLocation.setText("📍 " + alert.getLocation());
        holder.tvDescription.setText(alert.getDescription());
        holder.tvTimeAgo.setText("🕐 " + alert.getTimeAgo());
        holder.tvVerified.setText("✅ Verified by " + alert.getVerifiedCount());

        if (isExpired) {
            holder.tvStatus.setText("EXPIRED");
            holder.tvStatus.setBackgroundResource(R.drawable.bg_badge_expired);
            holder.tvTimeRemaining.setText("Expired");
            holder.btnVerify.setVisibility(View.GONE);
            holder.itemView.setAlpha(0.5f);
        } else {
            holder.tvStatus.setText("ACTIVE");
            holder.tvStatus.setBackgroundResource(R.drawable.bg_badge_active);
            holder.tvTimeRemaining.setText(alert.getTimeRemaining());
            holder.btnVerify.setVisibility(View.VISIBLE);
            holder.itemView.setAlpha(1.0f);
            holder.btnVerify.setOnClickListener(v -> {
                if (verifyListener != null && alert.getAlertId() != null) {
                    verifyListener.onVerify(alert.getAlertId());
                }
            });
        }
    }

    @Override
    public int getItemCount() { return alerts.size(); }

    static class AlertViewHolder extends RecyclerView.ViewHolder {
        TextView tvEmoji, tvTitle, tvLocation, tvDescription;
        TextView tvTimeAgo, tvTimeRemaining, tvStatus, tvVerified;
        MaterialButton btnVerify;

        AlertViewHolder(@NonNull View itemView) {
            super(itemView);
            tvEmoji         = itemView.findViewById(R.id.tv_alert_emoji);
            tvTitle         = itemView.findViewById(R.id.tv_alert_title);
            tvLocation      = itemView.findViewById(R.id.tv_alert_location);
            tvDescription   = itemView.findViewById(R.id.tv_alert_description);
            tvTimeAgo       = itemView.findViewById(R.id.tv_alert_time_ago);
            tvTimeRemaining = itemView.findViewById(R.id.tv_alert_time_remaining);
            tvStatus        = itemView.findViewById(R.id.tv_alert_status);
            tvVerified      = itemView.findViewById(R.id.tv_alert_verified);
            btnVerify       = itemView.findViewById(R.id.btn_verify_alert);
        }
    }
}
