package com.nammahomestay.adapter;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.nammahomestay.R;
import com.nammahomestay.model.SecretSpot;

import java.util.List;

public class SecretSpotAdapter extends RecyclerView.Adapter<SecretSpotAdapter.ViewHolder> {

    private final List<SecretSpot> spots;

    public SecretSpotAdapter(List<SecretSpot> spots) {
        this.spots = spots;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_secret_spot, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        SecretSpot spot = spots.get(position);
        holder.tvSpotName.setText(spot.getName());
        holder.tvSpotDesc.setText(spot.getDescription());
        holder.tvSpotDistance.setText(spot.getDistance());
        holder.tvSpotType.setText(spot.getType().toUpperCase());
    }

    @Override
    public int getItemCount() {
        return spots.size();
    }

    static class ViewHolder extends RecyclerView.ViewHolder {
        TextView tvSpotName, tvSpotDesc, tvSpotDistance, tvSpotType;

        ViewHolder(@NonNull View itemView) {
            super(itemView);
            tvSpotName = itemView.findViewById(R.id.tvSpotName);
            tvSpotDesc = itemView.findViewById(R.id.tvSpotDesc);
            tvSpotDistance = itemView.findViewById(R.id.tvSpotDistance);
            tvSpotType = itemView.findViewById(R.id.tvSpotType);
        }
    }
}
