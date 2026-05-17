package com.nammahomestay.ui.inquiry;

import android.os.Bundle;
import android.view.View;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.google.android.material.appbar.MaterialToolbar;
import com.google.firebase.firestore.FirebaseFirestore;
import com.google.firebase.firestore.QueryDocumentSnapshot;
import com.nammahomestay.R;
import com.nammahomestay.adapter.InquiryAdapter;
import com.nammahomestay.model.Inquiry;

import java.util.ArrayList;
import java.util.List;

public class InquiryBoxActivity extends AppCompatActivity {

    private RecyclerView rvInquiries;
    private TextView tvNoInquiries;
    private List<Inquiry> inquiryList;
    private InquiryAdapter adapter;
    private FirebaseFirestore db;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_inquiry_box);

        db = FirebaseFirestore.getInstance();

        // Toolbar
        MaterialToolbar toolbar = findViewById(R.id.toolbar);
        toolbar.setNavigationOnClickListener(v -> finish());

        rvInquiries = findViewById(R.id.rvInquiries);
        tvNoInquiries = findViewById(R.id.tvNoInquiries);

        inquiryList = new ArrayList<>();
        adapter = new InquiryAdapter(inquiryList);

        rvInquiries.setLayoutManager(new LinearLayoutManager(this));
        rvInquiries.setAdapter(adapter);

        loadInquiries();
    }

    private void loadInquiries() {
        db.collection("homestays").document("my_homestay")
                .collection("inquiries")
                .addSnapshotListener((snapshots, error) -> {
                    if (error != null) return;

                    inquiryList.clear();

                    if (snapshots != null && !snapshots.isEmpty()) {
                        for (QueryDocumentSnapshot doc : snapshots) {
                            Inquiry inquiry = doc.toObject(Inquiry.class);
                            inquiryList.add(inquiry);
                        }
                        tvNoInquiries.setVisibility(View.GONE);
                        rvInquiries.setVisibility(View.VISIBLE);
                    } else {
                        // Show sample data for demo purposes
                        addSampleInquiries();
                        tvNoInquiries.setVisibility(View.GONE);
                        rvInquiries.setVisibility(View.VISIBLE);
                    }

                    adapter.notifyDataSetChanged();
                });
    }

    private void addSampleInquiries() {
        inquiryList.add(new Inquiry(
                "Rahul Sharma",
                "Hi! We are a family of 4, looking to stay this weekend. Do you have availability?",
                "+91 98765 43210",
                "2 hours ago"));

        inquiryList.add(new Inquiry(
                "Priya Menon",
                "We would love to experience the farm life! Can you accommodate 6 people?",
                "+91 87654 32109",
                "5 hours ago"));

        inquiryList.add(new Inquiry(
                "David Miller",
                "Interested in a 3-night stay. Is the waterfall trail accessible from your homestay?",
                "+91 76543 21098",
                "1 day ago"));

        inquiryList.add(new Inquiry(
                "Ananya Reddy",
                "Do you serve traditional Karnataka breakfast? My group loves local cuisine!",
                "+91 65432 10987",
                "2 days ago"));
    }
}
