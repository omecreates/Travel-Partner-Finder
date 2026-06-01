package com.example.travelpartnerfinder.ui;

import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.example.travelpartnerfinder.databinding.ItemTripBinding;
import com.example.travelpartnerfinder.models.Trip;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;
import java.util.Locale;

public class TripAdapter extends RecyclerView.Adapter<TripAdapter.TripViewHolder> {

    private List<Trip> tripList;
    private OnTripClickListener listener;
    private SimpleDateFormat dateFormat = new SimpleDateFormat("MMM dd, yyyy", Locale.getDefault());

    public interface OnTripClickListener {
        void onTripClick(Trip trip);
    }

    public TripAdapter(List<Trip> tripList, OnTripClickListener listener) {
        this.tripList = tripList;
        this.listener = listener;
    }

    @NonNull
    @Override
    public TripViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        ItemTripBinding binding = ItemTripBinding.inflate(LayoutInflater.from(parent.getContext()), parent, false);
        return new TripViewHolder(binding);
    }

    @Override
    public void onBindViewHolder(@NonNull TripViewHolder holder, int position) {
        Trip trip = tripList.get(position);
        holder.bind(trip);
    }

    @Override
    public int getItemCount() {
        return tripList.size();
    }

    class TripViewHolder extends RecyclerView.ViewHolder {
        private ItemTripBinding binding;

        public TripViewHolder(ItemTripBinding binding) {
            super(binding.getRoot());
            this.binding = binding;
            
            binding.buttonViewTrip.setOnClickListener(v -> {
                if(listener != null && getAdapterPosition() != RecyclerView.NO_POSITION) {
                    listener.onTripClick(tripList.get(getAdapterPosition()));
                }
            });
        }

        public void bind(Trip trip) {
            binding.textDestination.setText(trip.getDestination());
            binding.textRoute.setText(trip.getFromLocation() + " to " + trip.getDestination());
            
            String startDate = dateFormat.format(new Date(trip.getStartDate()));
            String endDate = dateFormat.format(new Date(trip.getEndDate()));
            binding.chipDates.setText(startDate + " - " + endDate);
            
            binding.chipTransport.setText(trip.getTransport());
            binding.textDescription.setText(trip.getDescription());
        }
    }
}
