package com.example.schuldenmanager.fragments;

import android.graphics.Color;
import android.os.Bundle;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.fragment.app.Fragment;

import com.example.schuldenmanager.MainActivity;
import com.example.schuldenmanager.Money;
import com.example.schuldenmanager.R;
import com.example.schuldenmanager.database.DebtEntry;
import com.example.schuldenmanager.database.NameSumContainer;

import org.eazegraph.lib.charts.PieChart;
import org.eazegraph.lib.models.PieModel;

import java.util.ArrayList;

import static java.lang.Math.abs;

public class BalanceFragment extends Fragment {

    private View layout;
    private TextView balanceAmount;
    private PieChart pieChart;
    private ArrayList<NameSumContainer> namesAndSums;


    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        layout = inflater.inflate(R.layout.fragment_balance, null);
        updateNamesAndSums();
        initUI();
        return layout;
    }

    public void updateNamesAndSums() {
        namesAndSums = MainActivity.dataManager.getNamesAndSumsOfDebts();
    }

    @Override
    public void onResume() {
        super.onResume();
        refreshBalance();
        setupPieChart();
    }

    private void initUI() {
        balanceAmount = layout.findViewById(R.id.balance_amount);
        pieChart = layout.findViewById(R.id.pie_chart);
    }

    private void setupPieChart() {
        int amount, positiveDebtsSum = 0, negativeDebtsSum = 0;
        pieChart.clearChart();
        pieChart.setInnerValueColor(Color.WHITE);
        pieChart.setInnerPaddingColor(Color.WHITE);
        if(!namesAndSums.isEmpty()) {
            pieChart.setVisibility(View.VISIBLE);
            for (NameSumContainer nameSum : namesAndSums) {
                amount = nameSum.sumOfDebts;
                if (amount < 0) {
                    negativeDebtsSum += abs(amount);
                } else {
                    positiveDebtsSum += amount;
                }
            }
            PieModel pieSlicePos = new PieModel("Positive Debts", positiveDebtsSum, getContext().getColor(R.color.green));
            PieModel pieSliceNeg = new PieModel("Negative Debts", negativeDebtsSum, getContext().getColor(R.color.red));
            pieChart.addPieSlice(pieSlicePos);
            pieChart.addPieSlice(pieSliceNeg);
            pieChart.startAnimation();
        } else {
            pieChart.setVisibility(View.INVISIBLE);
        }
    }


    private void refreshBalance() {
        int balance = 0;
        for(DebtEntry entry: MainActivity.dataManager.getData()) {
            balance += entry.amount;
        }
        balanceAmount.setTextColor( getContext().getColor(Money.getMoneyColor( balance ) ));
        balanceAmount.setText( Money.getMoneyString(balance, true, false) );
    }
}
