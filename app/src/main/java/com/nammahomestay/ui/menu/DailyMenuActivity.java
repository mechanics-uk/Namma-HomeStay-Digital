package com.nammahomestay.ui.menu;

import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.google.android.material.appbar.MaterialToolbar;
import com.google.android.material.button.MaterialButton;
import com.google.android.material.textfield.TextInputEditText;
import com.google.firebase.firestore.FirebaseFirestore;

import com.nammahomestay.R;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;

public class DailyMenuActivity extends AppCompatActivity {

    private TextInputEditText etMenuSpecials;
    private TextView tvLastUpdated;
    private FirebaseFirestore db;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_daily_menu);

        db = FirebaseFirestore.getInstance();

        // Toolbar
        MaterialToolbar toolbar = findViewById(R.id.toolbar);
        toolbar.setNavigationOnClickListener(v -> finish());

        etMenuSpecials = findViewById(R.id.etMenuSpecials);
        tvLastUpdated = findViewById(R.id.tvLastUpdated);
        MaterialButton btnSave = findViewById(R.id.btnSaveMenu);

        btnSave.setOnClickListener(v -> saveMenu());

        // Load current menu with real-time listener
        loadMenu();
    }

    private void saveMenu() {
        String specials = etMenuSpecials.getText() != null ?
                etMenuSpecials.getText().toString().trim() : "";

        if (specials.isEmpty()) {
            etMenuSpecials.setError("Please enter today's specials");
            return;
        }

        String timestamp = new SimpleDateFormat("dd MMM yyyy, hh:mm a",
                Locale.getDefault()).format(new Date());

        Map<String, Object> menu = new HashMap<>();
        menu.put("specials", specials);
        menu.put("updatedAt", timestamp);
        menu.put("updatedAtMillis", System.currentTimeMillis());

        db.collection("homestays").document("my_homestay")
                .collection("daily_menu").document("today")
                .set(menu)
                .addOnSuccessListener(aVoid -> {
                    Toast.makeText(this, R.string.menu_saved, Toast.LENGTH_SHORT).show();
                    tvLastUpdated.setText(getString(R.string.last_updated, timestamp));
                    tvLastUpdated.setVisibility(View.VISIBLE);
                })
                .addOnFailureListener(e ->
                        Toast.makeText(this, "Error: " + e.getMessage(),
                                Toast.LENGTH_SHORT).show());
    }

    private void loadMenu() {
        db.collection("homestays").document("my_homestay")
                .collection("daily_menu").document("today")
                .addSnapshotListener((snapshot, error) -> {
                    if (error != null) return;
                    if (snapshot != null && snapshot.exists()) {
                        String specials = snapshot.getString("specials");
                        String updatedAt = snapshot.getString("updatedAt");

                        if (specials != null) {
                            etMenuSpecials.setText(specials);
                        }
                        if (updatedAt != null) {
                            tvLastUpdated.setText(getString(R.string.last_updated, updatedAt));
                            tvLastUpdated.setVisibility(View.VISIBLE);
                        }
                    }
                });
    }
}
