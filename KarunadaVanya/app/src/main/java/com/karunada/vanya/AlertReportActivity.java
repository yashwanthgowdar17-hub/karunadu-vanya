package com.karunada.vanya;

import android.os.Bundle;
import android.view.View;
import android.widget.EditText;
import android.widget.ProgressBar;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import com.google.android.material.button.MaterialButton;
import com.google.android.material.card.MaterialCardView;
import com.karunada.vanya.models.WildlifeAlert;
import com.karunada.vanya.utils.FirebaseManager;

public class AlertReportActivity extends AppCompatActivity {

    private String selectedAnimalType = "ELEPHANT";
    private String selectedEmoji = "🐘";
    private EditText etLocation, etDescription;
    private ProgressBar progressBar;
    private MaterialButton btnSubmit;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_alert_report);

        etLocation    = findViewById(R.id.et_location);
        etDescription = findViewById(R.id.et_description);
        progressBar   = findViewById(R.id.progress_submit);
        btnSubmit     = findViewById(R.id.btn_submit_alert);

        setupAnimalPicker();

        findViewById(R.id.btn_back).setOnClickListener(v -> finish());

        btnSubmit.setOnClickListener(v -> submitAlert());
    }

    private void setupAnimalPicker() {
        int[] cardIds  = {R.id.card_elephant, R.id.card_leopard, R.id.card_tiger, R.id.card_boar};
        String[] types = {"ELEPHANT", "LEOPARD", "TIGER", "WILD_BOAR"};
        String[] emojis = {"🐘", "🐆", "🐅", "🐗"};

        for (int i = 0; i < cardIds.length; i++) {
            MaterialCardView card = findViewById(cardIds[i]);
            final String type  = types[i];
            final String emoji = emojis[i];
            final int idx = i;
            card.setOnClickListener(v -> {
                selectedAnimalType = type;
                selectedEmoji = emoji;
                // Visual feedback
                for (int j = 0; j < cardIds.length; j++) {
                    MaterialCardView c = findViewById(cardIds[j]);
                    c.setStrokeWidth(j == idx ? 4 : 0);
                }
            });
        }
    }

    private void submitAlert() {
        String location = etLocation.getText().toString().trim();
        String desc     = etDescription.getText().toString().trim();

        if (location.isEmpty()) {
            etLocation.setError("Please enter location");
            return;
        }

        progressBar.setVisibility(View.VISIBLE);
        btnSubmit.setEnabled(false);

        WildlifeAlert alert = new WildlifeAlert(
                selectedAnimalType,
                selectedEmoji,
                location,
                desc.isEmpty() ? "Wildlife spotted near " + location : desc,
                "Community Member"
        );

        FirebaseManager.getInstance().postAlert(alert, new FirebaseManager.OnAlertPostedListener() {
            @Override
            public void onSuccess(String alertId) {
                runOnUiThread(() -> {
                    progressBar.setVisibility(View.GONE);
                    Toast.makeText(AlertReportActivity.this,
                            "✅ Alert posted! Community notified. Expires in 6 hours.",
                            Toast.LENGTH_LONG).show();
                    finish();
                });
            }

            @Override
            public void onFailure(String error) {
                runOnUiThread(() -> {
                    progressBar.setVisibility(View.GONE);
                    btnSubmit.setEnabled(true);
                    Toast.makeText(AlertReportActivity.this,
                            "❌ Failed: " + error, Toast.LENGTH_LONG).show();
                });
            }
        });
    }
}
