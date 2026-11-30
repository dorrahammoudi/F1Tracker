package com.f1tracker.app.ui;

import android.graphics.Color;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.f1tracker.app.R;
import com.f1tracker.app.data.model.Race;

import java.util.ArrayList;
import java.util.List;

public class RaceAdapter extends RecyclerView.Adapter<RaceAdapter.RaceViewHolder> {

    private final List<Race> items = new ArrayList<>();

    public void setItems(List<Race> newItems) {
        items.clear();
        items.addAll(newItems);
        notifyDataSetChanged();
    }

    @NonNull
    @Override
    public RaceViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_race, parent, false);
        return new RaceViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull RaceViewHolder holder, int position) {
        Race race = items.get(position);
        holder.name.setText(race.getName());
        holder.circuit.setText(race.getCircuit());
        holder.date.setText(race.getRaceDate());
        holder.status.setText(race.getStatus());

        switch (race.getStatus()) {
            case "LIVE":
                holder.status.setTextColor(Color.parseColor("#D32F2F"));
                break;
            case "FINISHED":
                holder.status.setTextColor(Color.GRAY);
                break;
            default:
                holder.status.setTextColor(Color.parseColor("#388E3C"));
        }
    }

    @Override
    public int getItemCount() {
        return items.size();
    }

    static class RaceViewHolder extends RecyclerView.ViewHolder {
        final TextView name, circuit, date, status;

        RaceViewHolder(@NonNull View itemView) {
            super(itemView);
            name = itemView.findViewById(R.id.textName);
            circuit = itemView.findViewById(R.id.textCircuit);
            date = itemView.findViewById(R.id.textDate);
            status = itemView.findViewById(R.id.textStatus);
        }
    }
}