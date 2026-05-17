package com.nammahomestay.ui.guide;

import android.os.Bundle;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.google.android.material.appbar.MaterialToolbar;
import com.nammahomestay.R;
import com.nammahomestay.adapter.SecretSpotAdapter;
import com.nammahomestay.model.SecretSpot;

import java.util.ArrayList;
import java.util.List;

public class LocalGuideActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_local_guide);

        // Toolbar
        MaterialToolbar toolbar = findViewById(R.id.toolbar);
        toolbar.setNavigationOnClickListener(v -> finish());

        RecyclerView rvSpots = findViewById(R.id.rvSpots);
        rvSpots.setLayoutManager(new LinearLayoutManager(this));

        List<SecretSpot> spots = getSecretSpots();
        SecretSpotAdapter adapter = new SecretSpotAdapter(spots);
        rvSpots.setAdapter(adapter);
    }

    private List<SecretSpot> getSecretSpots() {
        List<SecretSpot> spots = new ArrayList<>();

        spots.add(new SecretSpot(
                "Jogi Gundi Falls",
                "A hidden waterfall nestled in the Western Ghats. Best visited during monsoon season for its full glory.",
                "waterfall",
                "3.5 km away"));

        spots.add(new SecretSpot(
                "Kodachadri Sunset Point",
                "Watch the sun dip below the Arabian Sea from this breathtaking hilltop viewpoint at 1,343m altitude.",
                "viewpoint",
                "8 km away"));

        spots.add(new SecretSpot(
                "Magod Falls",
                "The Bedti River plunges 200m in two spectacular steps surrounded by dense evergreen forest.",
                "waterfall",
                "12 km away"));

        spots.add(new SecretSpot(
                "Yana Rocks",
                "Mysterious black crystalline limestone rock formations rising dramatically from the forest floor.",
                "viewpoint",
                "15 km away"));

        spots.add(new SecretSpot(
                "Vibhooti Falls",
                "A serene, milky-white cascade in a pristine forest clearing. Perfect for a quiet afternoon dip.",
                "waterfall",
                "6 km away"));

        spots.add(new SecretSpot(
                "Shivagange Sacred Grove",
                "An ancient forest patch preserved for centuries by the local community. Rich in endemic species.",
                "forest",
                "4 km away"));

        spots.add(new SecretSpot(
                "Sirsi Marikamba Temple",
                "A historic temple with stunning Dravidian architecture, famous for its biennial chariot festival.",
                "temple",
                "10 km away"));

        spots.add(new SecretSpot(
                "Unchalli Falls (Lushington)",
                "A 116m waterfall hidden deep in the forest, once described as one of the finest in India.",
                "waterfall",
                "20 km away"));

        return spots;
    }
}
