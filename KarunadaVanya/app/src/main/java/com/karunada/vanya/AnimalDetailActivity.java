package com.karunada.vanya;

import android.os.Bundle;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import com.google.android.material.appbar.MaterialToolbar;

public class AnimalDetailActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_animal_detail);

        Bundle extras = getIntent().getExtras();
        if (extras == null) { finish(); return; }

        String name       = extras.getString("animal_name", "");
        String kannada    = extras.getString("animal_kannada", "");
        String scientific = extras.getString("animal_scientific", "");
        String emoji      = extras.getString("animal_emoji", "🐾");
        String status     = extras.getString("animal_status", "");
        String desc       = extras.getString("animal_description", "");
        String ecological = extras.getString("animal_ecological", "");
        String habitat    = extras.getString("animal_habitat", "");
        String funFact    = extras.getString("animal_funfact", "");
        double weight     = extras.getDouble("animal_weight", 0);
        int lifespan      = extras.getInt("animal_lifespan", 0);
        int population    = extras.getInt("animal_population", 0);

        // Toolbar back
        MaterialToolbar toolbar = findViewById(R.id.toolbar_detail);
        toolbar.setNavigationOnClickListener(v -> finish());

        // Hero
        ((TextView) findViewById(R.id.tv_detail_emoji)).setText(emoji);
        ((TextView) findViewById(R.id.tv_detail_status)).setText(status);

        // Names
        ((TextView) findViewById(R.id.tv_detail_name)).setText(name);
        ((TextView) findViewById(R.id.tv_detail_kannada)).setText(kannada);
        ((TextView) findViewById(R.id.tv_detail_scientific)).setText(scientific);

        // Stats
        ((TextView) findViewById(R.id.tv_stat_weight)).setText(weight > 0 ? weight + " kg" : "N/A");
        ((TextView) findViewById(R.id.tv_stat_lifespan)).setText(lifespan > 0 ? lifespan + " yrs" : "N/A");
        ((TextView) findViewById(R.id.tv_stat_population)).setText(population > 0 ? "~" + population : "Unknown");

        // Text sections
        ((TextView) findViewById(R.id.tv_detail_description)).setText(desc);
        ((TextView) findViewById(R.id.tv_detail_ecological)).setText(ecological);
        ((TextView) findViewById(R.id.tv_detail_habitat)).setText(habitat);
        ((TextView) findViewById(R.id.tv_detail_funfact)).setText("💡 " + funFact);
    }
}
