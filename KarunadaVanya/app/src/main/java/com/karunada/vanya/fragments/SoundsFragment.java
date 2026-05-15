package com.karunada.vanya.fragments;

import android.media.MediaPlayer;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.SeekBar;
import android.widget.TextView;
import android.widget.Toast;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.karunada.vanya.R;
import com.karunada.vanya.adapters.SoundAdapter;
import com.karunada.vanya.models.ForestSound;
import java.util.ArrayList;
import java.util.List;

public class SoundsFragment extends Fragment {

    private MediaPlayer mediaPlayer;
    private Handler seekHandler = new Handler(Looper.getMainLooper());
    private SoundAdapter adapter;
    private TextView tvNowPlaying, tvNowPlayingType, tvTimeCurrent, tvTimeTotal;
    private SeekBar seekBar;
    private View btnPlayPause, nowPlayingCard;
    private int currentPlayingPos = -1;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater,
                             @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_sounds, container, false);

        tvNowPlaying     = view.findViewById(R.id.tv_now_playing_name);
        tvNowPlayingType = view.findViewById(R.id.tv_now_playing_type);
        tvTimeCurrent    = view.findViewById(R.id.tv_time_current);
        tvTimeTotal      = view.findViewById(R.id.tv_time_total);
        seekBar          = view.findViewById(R.id.seek_bar);
        btnPlayPause     = view.findViewById(R.id.btn_play_pause);
        nowPlayingCard   = view.findViewById(R.id.card_now_playing);

        RecyclerView rv = view.findViewById(R.id.rv_sounds);
        rv.setLayoutManager(new LinearLayoutManager(getContext()));

        List<ForestSound> sounds = buildSoundList();
        adapter = new SoundAdapter(sounds, this::onSoundSelected);
        rv.setAdapter(adapter);

        btnPlayPause.setOnClickListener(v -> togglePlayPause());

        seekBar.setOnSeekBarChangeListener(new SeekBar.OnSeekBarChangeListener() {
            @Override
            public void onProgressChanged(SeekBar sb, int progress, boolean fromUser) {
                if (fromUser && mediaPlayer != null) {
                    mediaPlayer.seekTo(progress);
                }
            }
            @Override public void onStartTrackingTouch(SeekBar sb) {}
            @Override public void onStopTrackingTouch(SeekBar sb) {}
        });

        return view;
    }

    private List<ForestSound> buildSoundList() {
        List<ForestSound> list = new ArrayList<>();
        // NOTE: Add actual .mp3 files to res/raw/ folder with these names
        // For demo, we use placeholder resource IDs
        list.add(new ForestSound("Malabar Whistling Thrush", "Bird · Dawn Call", "🐦", "1:42", R.raw.placeholder_sound));
        list.add(new ForestSound("Indian Peafowl", "Bird · Monsoon Call", "🦚", "0:58", R.raw.placeholder_sound));
        list.add(new ForestSound("Malabar Pied Hornbill", "Bird · Forest Call", "🦜", "1:15", R.raw.placeholder_sound));
        list.add(new ForestSound("Elephant Rumble", "Mammal · Low-Frequency", "🐘", "0:45", R.raw.placeholder_sound));
        list.add(new ForestSound("Tiger Roar", "Mammal · Territory Mark", "🐅", "0:22", R.raw.placeholder_sound));
        list.add(new ForestSound("Bonnet Macaque Alarm", "Mammal · Predator Alert", "🙊", "0:30", R.raw.placeholder_sound));
        list.add(new ForestSound("Cicada Chorus", "Insect · Dusk Ambience", "🦗", "2:00", R.raw.placeholder_sound));
        list.add(new ForestSound("Jungle Babbler", "Bird · Morning Chorus", "🐤", "1:20", R.raw.placeholder_sound));
        return list;
    }

    private void onSoundSelected(ForestSound sound, int position) {
        stopMedia();
        currentPlayingPos = position;
        adapter.setPlayingPosition(position);

        try {
            mediaPlayer = MediaPlayer.create(getContext(), sound.getResourceId());
            if (mediaPlayer != null) {
                tvNowPlaying.setText(sound.getName());
                tvNowPlayingType.setText(sound.getType());
                nowPlayingCard.setVisibility(View.VISIBLE);
                seekBar.setMax(mediaPlayer.getDuration());
                tvTimeTotal.setText(sound.getDuration());
                mediaPlayer.start();
                startSeekBarUpdate();
                mediaPlayer.setOnCompletionListener(mp -> {
                    adapter.setPlayingPosition(-1);
                    currentPlayingPos = -1;
                });
            }
        } catch (Exception e) {
            Toast.makeText(getContext(),
                    "Add .mp3 files to res/raw/ to hear sounds!", Toast.LENGTH_SHORT).show();
        }
    }

    private void togglePlayPause() {
        if (mediaPlayer == null) return;
        if (mediaPlayer.isPlaying()) {
            mediaPlayer.pause();
        } else {
            mediaPlayer.start();
            startSeekBarUpdate();
        }
    }

    private void startSeekBarUpdate() {
        seekHandler.post(new Runnable() {
            @Override
            public void run() {
                if (mediaPlayer != null && mediaPlayer.isPlaying()) {
                    int pos = mediaPlayer.getCurrentPosition();
                    seekBar.setProgress(pos);
                    int secs = pos / 1000;
                    tvTimeCurrent.setText(String.format("%d:%02d", secs / 60, secs % 60));
                    seekHandler.postDelayed(this, 500);
                }
            }
        });
    }

    private void stopMedia() {
        seekHandler.removeCallbacksAndMessages(null);
        if (mediaPlayer != null) {
            mediaPlayer.stop();
            mediaPlayer.release();
            mediaPlayer = null;
        }
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        stopMedia();
    }
}
