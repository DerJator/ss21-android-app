package com.example.schuldenmanager.debt_overview;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.schuldenmanager.R;

public class DebtOverviewAdapter extends RecyclerView.Adapter<DebtOverviewViewholder>{
    @NonNull
    @Override
    public DebtOverviewViewholder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {

        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.debtoverview_listelement_layout, parent, false);

        return new DebtOverviewViewholder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull DebtOverviewViewholder holder, int position) {

    }

    @Override
    public int getItemCount() {
        return 0;
    }
}
