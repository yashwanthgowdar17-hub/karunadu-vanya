package com.karunada.vanya.fragments;

import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.chip.Chip;
import com.google.android.material.chip.ChipGroup;
import com.karunada.vanya.AnimalDetailActivity;
import com.karunada.vanya.R;
import com.karunada.vanya.adapters.WikiAdapter;
import com.karunada.vanya.models.WildlifeAnimal;
import com.karunada.vanya.utils.WildlifeDataHelper;
import java.util.List;

public class WikiFragment extends Fragment {

    private RecyclerView rvWiki;
    private WikiAdapter adapter;
    private ChipGroup chipGroup;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater,
                             @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_wiki, container, false);

        rvWiki    = view.findViewById(R.id.rv_wiki);
        chipGroup = view.findViewById(R.id.chip_group_filter);

        rvWiki.setLayoutManager(new GridLayoutManager(getContext(), 2));

        // Load all animals (fully offline)
        List<WildlifeAnimal> animals = WildlifeDataHelper.getAllAnimals();
        adapter = new WikiAdapter(animals, animal -> {
            Intent intent = new Intent(getContext(), AnimalDetailActivity.class);
            intent.putExtra("animal_name", animal.getName());
            intent.putExtra("animal_kannada", animal.getKannadaName());
            intent.putExtra("animal_scientific", animal.getScientificName());
            intent.putExtra("animal_emoji", animal.getEmoji());
            intent.putExtra("animal_status", animal.getConservationStatus());
            intent.putExtra("animal_description", animal.getDescription());
            intent.putExtra("animal_ecological", animal.getEcologicalRole());
            intent.putExtra("animal_habitat", animal.getHabitat());
            intent.putExtra("animal_funfact", animal.getFunFact());
            intent.putExtra("animal_weight", animal.getWeightKg());
            intent.putExtra("animal_lifespan", animal.getLifespanYears());
            intent.putExtra("animal_population", animal.getKarnatakaPopulation());
            startActivity(intent);
        });

        rvWiki.setAdapter(adapter);

        // Filter chips
        String[] categories = {"ALL", "MAMMAL", "BIRD", "FLORA", "REPTILE"};
        String[] labels     = {"All", "🐅 Mammals", "🦜 Birds", "🌿 Flora", "🦎 Reptiles"};
        for (int i = 0; i < categories.length; i++) {
            Chip chip = new Chip(requireContext());
            chip.setText(labels[i]);
            chip.setCheckable(true);
            chip.setChecked(i == 0);
            final String cat = categories[i];
            chip.setOnCheckedChangeListener((buttonView, isChecked) -> {
                if (isChecked) adapter.updateData(WildlifeDataHelper.getByCategory(cat));
            });
            chipGroup.addView(chip);
        }

        return view;
    }
}
