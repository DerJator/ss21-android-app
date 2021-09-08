package com.example.schuldenmanager.fragments;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.fragment.app.Fragment;

import com.example.schuldenmanager.MainActivity;
import com.example.schuldenmanager.Money;
import com.example.schuldenmanager.R;
import com.example.schuldenmanager.database.DebtEntry;

public class BalanceFragment extends Fragment {

    private View layout;
    private TextView balanceAmount;


    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        layout = inflater.inflate(R.layout.balance_fragment, null);
        initUI();
        return layout;
    }

    @Override
    public void onResume() {
        super.onResume();
        refreshBalance();
    }

    private void initUI() {
        balanceAmount = layout.findViewById(R.id.balance_amount);
    }


    private void refreshBalance() {
        int balance = 0;
        for(DebtEntry entry: MainActivity.dataManager.getData()) {
            balance += entry.amount;
        }

        if(balance < 0) {
            balanceAmount.setTextColor( getResources().getColor( R.color.red ));
        } else if (balance > 0) {
            balanceAmount.setTextColor( getResources().getColor( R.color.green ));
        } else {
            balanceAmount.setTextColor( getResources().getColor( R.color.gray ));
        }

        balanceAmount.setText( Money.getMoneyString(balance, true, false) );
    }
}
