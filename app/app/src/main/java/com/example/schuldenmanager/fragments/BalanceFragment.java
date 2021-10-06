package com.example.schuldenmanager.fragments;

import android.content.Intent;
import android.graphics.Color;
import android.graphics.Typeface;
import android.os.Bundle;
import android.text.Spannable;
import android.text.SpannableStringBuilder;
import android.text.style.StyleSpan;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.fragment.app.Fragment;

import com.example.schuldenmanager.DebtDetailActivity;
import com.example.schuldenmanager.MainActivity;
import com.example.schuldenmanager.Money;
import com.example.schuldenmanager.R;
import com.example.schuldenmanager.database.DebtEntry;
import com.example.schuldenmanager.database.NameSumContainer;

import org.eazegraph.lib.charts.PieChart;
import org.eazegraph.lib.models.PieModel;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.Locale;

import static java.lang.Math.abs;

public class BalanceFragment extends Fragment {

    private View layout;
    private TextView balanceAmount;
    private PieChart pieChart;
    private TextView nextDeadlineText;
    private ArrayList<NameSumContainer> namesAndSums;


    //Static initializer for BalanceFragment, because creating a new non-standard constructor should be avoided
    public static BalanceFragment newInstance( int balance ) {
        BalanceFragment newFragment = new BalanceFragment();
        Bundle startData = new Bundle();
        startData.putInt(MainActivity.BALANCE_KEY, balance);
        newFragment.setArguments( startData );

        return newFragment;
    }


    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        updateNamesAndSums();
        chooseLayout(inflater);
        initUI();
        refreshBalance();
        setupDeadlineInfo();
        return layout;
    }


    //If there are no entries, choose different layout
    private void chooseLayout(LayoutInflater inflater) {
        if(!namesAndSums.isEmpty()) {
            layout = inflater.inflate(R.layout.fragment_balance, null);
        } else {
            layout = inflater.inflate(R.layout.fragment_balance_empty, null);
        }
    }


    public void updateNamesAndSums() {
        namesAndSums = MainActivity.dataManager.getNamesAndSumsOfDebts();
    }


    @Override
    public void onResume() {
        super.onResume();
        refreshBalance();
        setupPieChart();
        setupDeadlineInfo();
    }


    private void initUI() {
        balanceAmount = layout.findViewById(R.id.balance_amount);
        pieChart = layout.findViewById(R.id.pie_chart);
        nextDeadlineText = layout.findViewById(R.id.next_deadline_info);
    }

    private void setupPieChart() {
        int amount, positiveDebtsSum = 0, negativeDebtsSum = 0;

        /*If there are debts, sum positive and negative debt balances respectively to display them
        in the pie chart */
        if(!namesAndSums.isEmpty()) {
            pieChart.clearChart();
            pieChart.setInnerValueColor(Color.WHITE);
            pieChart.setInnerPaddingColor(Color.WHITE);
            pieChart.setVisibility(View.VISIBLE);
            for (NameSumContainer nameSum : namesAndSums) {
                amount = nameSum.sumOfDebts;
                if (amount < 0) { negativeDebtsSum += abs(amount); }
                else { positiveDebtsSum += amount; }
            }
            PieModel pieSlicePos = new PieModel("Positive Debts", positiveDebtsSum, requireContext().getColor(R.color.green));
            PieModel pieSliceNeg = new PieModel("Negative Debts", negativeDebtsSum, requireContext().getColor(R.color.red));
            pieChart.addPieSlice(pieSlicePos);
            pieChart.addPieSlice(pieSliceNeg);
            pieChart.startAnimation();
        }
    }


    private void refreshBalance() {
        //get balance from Bundle
        Bundle bundle = getArguments();
        if( bundle != null && bundle.containsKey( MainActivity.BALANCE_KEY)) {
            int balance = (int) bundle.getSerializable(MainActivity.BALANCE_KEY);
            balanceAmount.setTextColor( requireContext().getColor(Money.getMoneyColor(balance) ));
            balanceAmount.setText( Money.getMoneyString(balance, true, false) );
        }
    }


    private void setupDeadlineInfo() {
        SimpleDateFormat formatter = new SimpleDateFormat(getString(R.string.date_format), Locale.GERMANY );

        Bundle bundle = getArguments();
        if( bundle != null && bundle.containsKey(MainActivity.NEXT_DEBT_KEY) ) {
            //Get data and setup variables
            DebtEntry nextDebt = (DebtEntry) bundle.getSerializable(MainActivity.NEXT_DEBT_KEY);
            Date today = Calendar.getInstance().getTime();
            Date deadline = nextDebt.deadline;
            String date = formatter.format( nextDebt.deadline );
            String debtAmount = Money.getMoneyString( nextDebt.amount, false, false );
            String debtorCreditor;
            SpannableStringBuilder infoText = new SpannableStringBuilder();

            nextDeadlineText.setTextColor( requireActivity().getColor( R.color.gray ));

            //Check if debtor or creditor
            if( nextDebt.amount < 0 ) { debtorCreditor = getString(R.string.name_glaeubiger); }
            else { debtorCreditor = getString(R.string.name_schuldner); }

            //Adapt formulation based on the date of the deadline
            String formulation = "";
            if( deadline.compareTo(today) > 0 ) { formulation = "ist"; }
            else if( deadline.compareTo(today) < 0 ) {
                formulation = "war";
                nextDeadlineText.setTextColor( requireActivity().getColor( R.color.red ));
            }

            //Build info text with some bold highlights
            infoText.append("Die nächste Schuld über ");
            int boldStart = infoText.length();
            infoText.append(debtAmount)
                    .setSpan( new StyleSpan(Typeface.BOLD), boldStart, infoText.length(), Spannable.SPAN_EXCLUSIVE_EXCLUSIVE );
            infoText.append(" mit Deadline " + formulation + " am ");
            boldStart = infoText.length();
            infoText.append(date)
                    .setSpan( new StyleSpan(Typeface.BOLD), boldStart, infoText.length(), Spannable.SPAN_EXCLUSIVE_EXCLUSIVE );
            infoText.append(" fällig. \n\n" + debtorCreditor + " ist " );
            boldStart = infoText.length();
            infoText.append(nextDebt.name)
                    .setSpan( new StyleSpan(Typeface.BOLD), boldStart, infoText.length(), Spannable.SPAN_EXCLUSIVE_EXCLUSIVE );

            nextDeadlineText.setText( infoText );

            //Set Listener to get to DetailActivity
            nextDeadlineText.setOnClickListener( (v) ->
            {
                Intent intent = new Intent(getActivity(), DebtDetailActivity.class);
                intent.putExtra(DebtDetailActivity.ADD_DEBT_NAME_KEY, nextDebt.name);
                startActivity(intent);
            });
        }
    }

}
