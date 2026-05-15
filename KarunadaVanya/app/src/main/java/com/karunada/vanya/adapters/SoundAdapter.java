package com.karunada.vanya.adapters;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.karunada.vanya.R;
import com.karunada.vanya.models.ForestSound;
import java.util.List;

public class SoundAdapter extends RecyclerView.Adapter<SoundAdapter.SoundViewHolder> {

    public interface OnSoundClickListener {
        void onClick(ForestSound sound, int position);
    }

    private final List<ForestSound> sounds;
    private final OnSoundClickListener listener;
    private int playingPosition = -1;

    public SoundAdapter(List<ForestSound> sounds, OnSoundClickListener listener) {
        this.sounds = sounds;
        this.listener = listener;
    }

    public void setPlayingPosition(int pos) {
        int old = playingPosition;
        playingPosition = pos;
        if (old >= 0) notifyItemChanged(old);
        if (pos >= 0) notifyItemChanged(pos);
    }

    @NonNull
    @Override
    public SoundViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View v = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_sound, parent, false);
        return new SoundViewHolder(v);
    }

    @Override
    public void onBindViewHolder(@NonNull SoundViewHolder h, int position) {
        ForestSound s = sounds.get(position);
        h.tvEmoji.setText(s.getEmoji());
        h.tvName.setText(s.getName());
        h.tvType.setText(s.getType());
        h.tvDuration.setText(s.getDuration());
        boolean playing = (position == playingPosition);
        h.tvPlayIcon.setText(playing ? "⏸" : "▶");
        h.itemView.setAlpha(playing ? 1.0f : 0.85f);
        h.itemView.setOnClickListener(v -> listener.onClick(s, position));
    }

    @Override
    public int getItemCount() { return sounds.size(); }

    static class SoundViewHolder extends RecyclerView.ViewHolder {
        TextView tvEmoji, tvName, tvType, tvDuration, tvPlayIcon;
        SoundViewHolder(@NonNull View v) {
            super(v);
            tvEmoji    = v.findViewById(R.id.tv_sound_emoji);
            tvName     = v.findViewById(R.id.tv_sound_name);
            tvType     = v.findViewById(R.id.tv_sound_type);
            tvDuration = v.findViewById(R.id.tv_sound_duration);
            tvPlayIcon = v.findViewById(R.id.tv_sound_play_icon);
        }
    }
}
