package com.karunada.vanya.adapters;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.karunada.vanya.R;
import com.karunada.vanya.models.WildlifeAnimal;
import java.util.List;

public class WikiAdapter extends RecyclerView.Adapter<WikiAdapter.WikiViewHolder> {

    public interface OnAnimalClickListener {
        void onClick(WildlifeAnimal animal);
    }

    private List<WildlifeAnimal> animals;
    private final OnAnimalClickListener listener;

    public WikiAdapter(List<WildlifeAnimal> animals, OnAnimalClickListener listener) {
        this.animals = animals;
        this.listener = listener;
    }

    public void updateData(List<WildlifeAnimal> newData) {
        this.animals = newData;
        notifyDataSetChanged();
    }

    @NonNull
    @Override
    public WikiViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View v = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_wiki_card, parent, false);
        return new WikiViewHolder(v);
    }

    @Override
    public void onBindViewHolder(@NonNull WikiViewHolder h, int position) {
        WildlifeAnimal a = animals.get(position);
        h.tvEmoji.setText(a.getEmoji());
        h.tvName.setText(a.getName());
        h.tvScientific.setText(a.getScientificName());
        h.tvStatus.setText(a.getConservationStatus());
        h.itemView.setOnClickListener(v -> listener.onClick(a));
    }

    @Override
    public int getItemCount() { return animals.size(); }

    static class WikiViewHolder extends RecyclerView.ViewHolder {
        TextView tvEmoji, tvName, tvScientific, tvStatus;
        WikiViewHolder(@NonNull View v) {
            super(v);
            tvEmoji     = v.findViewById(R.id.tv_wiki_emoji);
            tvName      = v.findViewById(R.id.tv_wiki_name);
            tvScientific= v.findViewById(R.id.tv_wiki_scientific);
            tvStatus    = v.findViewById(R.id.tv_wiki_status);
        }
    }
}
