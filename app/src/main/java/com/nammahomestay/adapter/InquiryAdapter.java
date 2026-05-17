package com.nammahomestay.adapter;

import android.content.Intent;
import android.net.Uri;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.google.android.material.button.MaterialButton;
import com.nammahomestay.R;
import com.nammahomestay.model.Inquiry;

import java.util.List;

public class InquiryAdapter extends RecyclerView.Adapter<InquiryAdapter.ViewHolder> {

    private final List<Inquiry> inquiries;

    public InquiryAdapter(List<Inquiry> inquiries) {
        this.inquiries = inquiries;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_inquiry, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        Inquiry inquiry = inquiries.get(position);
        holder.tvTravelerName.setText(inquiry.getTravelerName());
        holder.tvMessage.setText(inquiry.getMessage());
        holder.tvPhone.setText(inquiry.getPhone());

        holder.btnCall.setOnClickListener(v -> {
            Intent dialIntent = new Intent(Intent.ACTION_DIAL);
            dialIntent.setData(Uri.parse("tel:" + inquiry.getPhone()));
            v.getContext().startActivity(dialIntent);
        });
    }

    @Override
    public int getItemCount() {
        return inquiries.size();
    }

    static class ViewHolder extends RecyclerView.ViewHolder {
        TextView tvTravelerName, tvMessage, tvPhone;
        MaterialButton btnCall;

        ViewHolder(@NonNull View itemView) {
            super(itemView);
            tvTravelerName = itemView.findViewById(R.id.tvTravelerName);
            tvMessage = itemView.findViewById(R.id.tvMessage);
            tvPhone = itemView.findViewById(R.id.tvPhone);
            btnCall = itemView.findViewById(R.id.btnCall);
        }
    }
}
