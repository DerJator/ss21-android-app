package com.example.schuldenmanager;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ImageButton;
import android.widget.Toast;

import com.example.schuldenmanager.database.DataManager;
import com.example.schuldenmanager.debt_overview.DebtOverviewActivity;

public class MainActivity extends AppCompatActivity {

    public static DataManager dataManager;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        initUI();
        initDataManager();
    }

    private void initDataManager() {
        dataManager = new DataManager(getApplicationContext());
    }

    private void initUI() {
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