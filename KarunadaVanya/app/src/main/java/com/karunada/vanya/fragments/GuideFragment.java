package com.karunada.vanya.fragments;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import com.karunada.vanya.R;

public class GuideFragment extends Fragment {

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater,
                             @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_guide, container, false);

        // Expandable cards - set click listeners
        setupExpandable(view, R.id.card_elephant_guide, R.id.steps_elephant);
        setupExpandable(view, R.id.card_leopard_guide,  R.id.steps_leopard);
        setupExpandable(view, R.id.card_crop_guide,     R.id.steps_crop);
        setupExpandable(view, R.id.card_tiger_guide,    R.id.steps_tiger);

        return view;
    }

    private void setupExpandable(View root, int cardId, int stepsId) {
        View card  = root.findViewById(cardId);
        View steps = root.findViewById(stepsId);
        if (card == null || steps == null) return;

        card.setOnClickListener(v -> {
            if (steps.getVisibility() == View.VISIBLE) {
                steps.setVisibility(View.GONE);
            } else {
                steps.setVisibility(View.VISIBLE);
            }
        });
    }
}
