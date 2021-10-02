package com.example.schuldenmanager.debt_overview;

import android.app.Activity;
import android.content.Context;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.schuldenmanager.MainActivity;
import com.example.schuldenmanager.R;
import com.example.schuldenmanager.database.NameSumContainer;

import java.util.ArrayList;

public class DebtOverviewAdapter extends RecyclerView.Adapter<DebtOverviewViewholder> implements Runnable{

    public ArrayList<NameSumContainer> namesAndDebtSums;

    private final LayoutInflater layoutInflater;
    private final Activity mainActivity;
    private final DebtOverviewFragment fragment;

    public DebtOverviewAdapter(Activity mainActivity, DebtOverviewFragment dof){
        layoutInflater = LayoutInflater.from(mainActivity);
        namesAndDebtSums = new ArrayList<>();
        this.mainActivity = mainActivity;
        this.fragment = dof;
    }

    @NonNull
    @Override
    public DebtOverviewViewholder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {

        View view = layoutInflater.inflate(R.layout.debtoverview_listelement_layout, parent, false);
        return new DebtOverviewViewholder(view, mainActivity);
    }

    @Override
    public void onBindViewHolder(@NonNull DebtOverviewViewholder holder, int position) {
        NameSumContainer nameAndSum = namesAndDebtSums.get(position);
        holder.setTextViews( nameAndSum.name, nameAndSum.sumOfDebts, checkIfAllEuroValues() );
        holder.setClickListener(fragment, nameAndSum.name);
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

    public void updateData(ArrayList<NameSumContainer> nameSums){
        new Thread(() -> { //Somehow only seems to work with Thread?
            namesAndDebtSums = nameSums;
            mainActivity.runOnUiThread(this);
        }).start();
    }

    @Override
    public void run() {
        notifyDataSetChanged();
    }
}
