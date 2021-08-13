package com.example.schuldenmanager.debt_overview;

import android.content.Context;
import android.text.Layout;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.schuldenmanager.R;

public class DebtOverviewAdapter extends RecyclerView.Adapter<DebtOverviewViewholder>{

    String[] names = {"Jannis", "Stefan", "Jo"};
    int[] debts = {510, 4746, -10};

    private final LayoutInflater layoutInflater;

    public DebtOverviewAdapter(Context context){
        layoutInflater = LayoutInflater.from(context);
    }

    @NonNull
    @Override
    public DebtOverviewViewholder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {

        View view = layoutInflater.inflate(R.layout.debtoverview_listelement_layout, parent, false);

        return new DebtOverviewViewholder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull DebtOverviewViewholder holder, int position) {
        holder.setTextViews(names[position], debts[position]);
    }

    @Override
    public int getItemCount() {
        return names.length;
    }
}
