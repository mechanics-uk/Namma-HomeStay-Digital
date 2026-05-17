package com.nammahomestay.ui.profile;

import android.net.Uri;
import android.os.Bundle;
import android.widget.CheckBox;
import android.widget.ImageView;
import android.widget.Toast;

import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.appcompat.app.AppCompatActivity;

import com.bumptech.glide.Glide;
import com.google.android.material.appbar.MaterialToolbar;
import com.google.android.material.button.MaterialButton;
import com.google.firebase.firestore.FirebaseFirestore;
import com.google.firebase.storage.FirebaseStorage;
import com.google.firebase.storage.StorageReference;
import com.nammahomestay.R;

import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

public class HomeProfileActivity extends AppCompatActivity {

    private ImageView imgRoom, imgToilet, imgFarm;
    private CheckBox checkCleanliness, checkWater, checkWifi;
    private ImageView currentImageTarget;

    private Uri roomUri, toiletUri, farmUri;
    private FirebaseFirestore db;
    private FirebaseStorage storage;

    private final ActivityResultLauncher<String> imagePickerLauncher =
            registerForActivityResult(new ActivityResultContracts.GetContent(), uri -> {
                if (uri != null && currentImageTarget != null) {
                    if (currentImageTarget == imgRoom) {
                        roomUri = uri;
                    } else if (currentImageTarget == imgToilet) {
                        toiletUri = uri;
                    } else if (currentImageTarget == imgFarm) {
                        farmUri = uri;
                    }
                    Glide.with(this).load(uri).centerCrop().into(currentImageTarget);
                    currentImageTarget.setPadding(0, 0, 0, 0);
                }
            });

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_home_profile);

        db = FirebaseFirestore.getInstance();
        storage = FirebaseStorage.getInstance();

        // Toolbar
        MaterialToolbar toolbar = findViewById(R.id.toolbar);
        toolbar.setNavigationOnClickListener(v -> finish());

        // Photo views
        imgRoom = findViewById(R.id.imgRoom);
        imgToilet = findViewById(R.id.imgToilet);
        imgFarm = findViewById(R.id.imgFarm);

        // Checkboxes
        checkCleanliness = findViewById(R.id.checkCleanliness);
        checkWater = findViewById(R.id.checkWater);
        checkWifi = findViewById(R.id.checkWifi);

        // Photo click listeners - open image picker
        imgRoom.setOnClickListener(v -> {
            currentImageTarget = imgRoom;
            imagePickerLauncher.launch("image/*");
        });

        imgToilet.setOnClickListener(v -> {
            currentImageTarget = imgToilet;
            imagePickerLauncher.launch("image/*");
        });

        imgFarm.setOnClickListener(v -> {
            currentImageTarget = imgFarm;
            imagePickerLauncher.launch("image/*");
        });

        // Save button
        MaterialButton btnSave = findViewById(R.id.btnSaveProfile);
        btnSave.setOnClickListener(v -> saveProfile());

        // Load existing profile
        loadProfile();
    }

    private void saveProfile() {
        Map<String, Object> profile = new HashMap<>();
        profile.put("cleanliness", checkCleanliness.isChecked());
        profile.put("water", checkWater.isChecked());
        profile.put("wifi", checkWifi.isChecked());

        // Upload images to Firebase Storage
        if (roomUri != null) uploadImage(roomUri, "room");
        if (toiletUri != null) uploadImage(toiletUri, "toilet");
        if (farmUri != null) uploadImage(farmUri, "farm");

        // Save checklist to Firestore
        db.collection("homestays").document("my_homestay")
                .set(profile)
                .addOnSuccessListener(aVoid ->
                        Toast.makeText(this, R.string.profile_saved, Toast.LENGTH_SHORT).show())
                .addOnFailureListener(e ->
                        Toast.makeText(this, "Error: " + e.getMessage(), Toast.LENGTH_SHORT).show());
    }

    private void uploadImage(Uri uri, String category) {
        StorageReference ref = storage.getReference()
                .child("homestay_photos/" + category + "/" + UUID.randomUUID().toString());
        ref.putFile(uri)
                .addOnSuccessListener(taskSnapshot ->
                        ref.getDownloadUrl().addOnSuccessListener(downloadUri -> {
                            db.collection("homestays").document("my_homestay")
                                    .update(category + "_photo", downloadUri.toString());
                        }));
    }

    private void loadProfile() {
        db.collection("homestays").document("my_homestay")
                .get()
                .addOnSuccessListener(doc -> {
                    if (doc.exists()) {
                        Boolean cleanliness = doc.getBoolean("cleanliness");
                        Boolean water = doc.getBoolean("water");
                        Boolean wifi = doc.getBoolean("wifi");

                        if (cleanliness != null) checkCleanliness.setChecked(cleanliness);
                        if (water != null) checkWater.setChecked(water);
                        if (wifi != null) checkWifi.setChecked(wifi);

                        // Load photos if URLs exist
                        loadPhoto(doc.getString("room_photo"), imgRoom);
                        loadPhoto(doc.getString("toilet_photo"), imgToilet);
                        loadPhoto(doc.getString("farm_photo"), imgFarm);
                    }
                });
    }

    private void loadPhoto(String url, ImageView target) {
        if (url != null && !url.isEmpty()) {
            Glide.with(this).load(url).centerCrop().into(target);
            target.setPadding(0, 0, 0, 0);
        }
    }
}
