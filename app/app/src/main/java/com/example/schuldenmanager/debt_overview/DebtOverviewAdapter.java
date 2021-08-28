package com.example.schuldenmanager.debt_overview;

import android.content.Context;
import android.text.Layout;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.schuldenmanager.DebtDetailActivity;
import com.example.schuldenmanager.MainActivity;
import com.example.schuldenmanager.R;
import com.example.schuldenmanager.database.DebtEntry;

import java.util.ArrayList;
import java.util.HashMap;

public class DebtOverviewAdapter extends RecyclerView.Adapter<DebtOverviewViewholder>{

    private ArrayList<DebtEntry> debtEntries;
    private ArrayList<String> names;
    private ArrayList<Integer> debts;

    private final LayoutInflater layoutInflater;
    private final DebtOverviewViewholder.OverviewListListener overviewListListener;

    public DebtOverviewAdapter(DebtOverviewActivity activity){
        layoutInflater = LayoutInflater.from(activity);
        overviewListListener = activity;
    }

    @NonNull
    @Override
    public DebtOverviewViewholder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {

        View view = layoutInflater.inflate(R.layout.debtoverview_listelement_layout, parent, false);

        return new DebtOverviewViewholder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull DebtOverviewViewholder holder, int position) {
        holder.setTextViews(names.get(position), debts.get(position));
        holder.setClickListener(overviewListListener, names.get(position));
    }

    @Override
    public int getItemCount() {
        return names.size();
    }

    public void updateData(){
        names = MainActivity.dataManager.getNames();
        debts = new ArrayList<>();

        for(String name: names){
            ArrayList<DebtEntry> entriesForName = MainActivity.dataManager.getDataForName(name);
            int debt = 0;
            for(DebtEntry entry: entriesForName){
                debt += entry.amount;
            }
            debts.add(debt);
        }
        notifyDataSetChanged();
    }
}
