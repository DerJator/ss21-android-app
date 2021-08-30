package com.example.schuldenmanager;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.Button;
import android.widget.ImageButton;
import android.widget.TextView;
import android.widget.Toast;

import com.example.schuldenmanager.database.DataManager;
import com.example.schuldenmanager.database.DebtEntry;
import com.example.schuldenmanager.debt_overview.DebtOverviewActivity;

public class MainActivity extends AppCompatActivity {

    public static DataManager dataManager;
    TextView balanceAmount;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        initUI();
        initDataManager();
    }

    @Override
    protected void onResume() {
        super.onResume();
        refreshBalance();
    }

    private void refreshBalance() {
        int balance = 0;
        for(DebtEntry entry: dataManager.getData()) {
            balance += entry.amount;
        }

        if(balance < 0) {
            balanceAmount.setTextColor(getColor(R.color.red));
        } else if (balance > 0) {
            balanceAmount.setTextColor( getColor( R.color.green ));
        } else {
            balanceAmount.setTextColor( getColor( R.color.gray ));
        }

        balanceAmount.setText( DebtEntry.getMoneyString(balance, true) );
    }

    private void initDataManager() {
        dataManager = new DataManager(getApplicationContext());
    }

    private void initUI() {
        balanceAmount = findViewById(R.id. balance_amount);
        Button mainToAdd = findViewById(R.id.main_add_new_debt_button);
        mainToAdd.setOnClickListener(v -> {
            Intent i = new Intent(MainActivity.this, AddDebtActivity.class);
            startActivity(i);
        });

        Button balanceButton = findViewById(R.id.main_balance_button);
        balanceButton.setOnClickListener(v -> {
            Toast.makeText(this, "Aktuelle Seite", Toast.LENGTH_SHORT).show();
        });

        Button mainToDebtList = findViewById(R.id.main_debt_list_button);
        mainToDebtList.setOnClickListener(v -> {
            Intent i = new Intent(this, DebtOverviewActivity.class);
            startActivity(i);
        });
    }
}