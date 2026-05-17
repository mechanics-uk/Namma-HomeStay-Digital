package com.nammahomestay.ui.home;

import android.content.Intent;
import android.os.Bundle;

import androidx.appcompat.app.AppCompatActivity;
import androidx.cardview.widget.CardView;

import com.nammahomestay.R;
import com.nammahomestay.ui.guide.LocalGuideActivity;
import com.nammahomestay.ui.inquiry.InquiryBoxActivity;
import com.nammahomestay.ui.menu.DailyMenuActivity;
import com.nammahomestay.ui.profile.HomeProfileActivity;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        CardView cardProfile = findViewById(R.id.cardProfile);
        CardView cardMenu = findViewById(R.id.cardMenu);
        CardView cardInquiry = findViewById(R.id.cardInquiry);
        CardView cardGuide = findViewById(R.id.cardGuide);

        cardProfile.setOnClickListener(v ->
                startActivity(new Intent(this, HomeProfileActivity.class)));

        cardMenu.setOnClickListener(v ->
                startActivity(new Intent(this, DailyMenuActivity.class)));

        cardInquiry.setOnClickListener(v ->
                startActivity(new Intent(this, InquiryBoxActivity.class)));

        cardGuide.setOnClickListener(v ->
                startActivity(new Intent(this, LocalGuideActivity.class)));
    }
}
