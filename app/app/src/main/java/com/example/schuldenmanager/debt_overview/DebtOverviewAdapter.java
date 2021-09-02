package com.example.schuldenmanager.debt_overview;

import android.content.Context;
import android.text.Layout;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.schuldenmanager.DebtDetailActivity;
import com.example.schuldenmanager.MainActivity;
import com.example.schuldenmanager.Money;
import com.example.schuldenmanager.R;
import com.example.schuldenmanager.database.DebtEntry;
import com.example.schuldenmanager.database.NameSumContainer;

import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.HashMap;

public class DebtOverviewAdapter extends RecyclerView.Adapter<DebtOverviewViewholder> implements Runnable{

    public ArrayList<NameSumContainer> namesAndDebtSums;

    private final LayoutInflater layoutInflater;
    private final DebtOverviewActivity debtOverviewActivity;

    public DebtOverviewAdapter(DebtOverviewActivity activity){
        layoutInflater = LayoutInflater.from(activity);
        this.debtOverviewActivity = activity;
    }

    @NonNull
    @Override
    public DebtOverviewViewholder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {

        View view = layoutInflater.inflate(R.layout.debtoverview_listelement_layout, parent, false);
        return new DebtOverviewViewholder(view, debtOverviewActivity.getApplicationContext());
    }

    @Override
    public void onBindViewHolder(@NonNull DebtOverviewViewholder holder, int position) {
        NameSumContainer nameAndSum = namesAndDebtSums.get(position);
        holder.setTextViews( nameAndSum.name, nameAndSum.sumOfDebts, checkIfAllEuroValues() );
        holder.setClickListener(debtOverviewActivity, nameAndSum.name);
    }

    private boolean checkIfAllEuroValues() {
        boolean allEuroValues = true;
        for( NameSumContainer entry : namesAndDebtSums ){
            if( entry.sumOfDebts % 100 != 0 ) {
                allEuroValues = false;
                break;
            }
        }
        return allEuroValues;
    }


    @Override
    public int getItemCount() {
        return namesAndDebtSums.size();
    }

    public void updateData(){
        new Thread(() -> {
            namesAndDebtSums = MainActivity.dataManager.getNamesAndSumsOfDebts();
            debtOverviewActivity.runOnUiThread(this);
        }).start();
    }

    @Override
    public void run() {
        notifyDataSetChanged();
    }
}
