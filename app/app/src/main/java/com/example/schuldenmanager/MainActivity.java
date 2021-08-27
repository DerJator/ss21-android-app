package com.example.schuldenmanager;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;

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
        Button mainToAdd = findViewById(R.id.main_to_add_btn);
        mainToAdd.setOnClickListener(v -> {
            Intent i = new Intent(MainActivity.this, AddDebtActivity.class);
            startActivity(i);
        });

        Button mainToOverview = findViewById(R.id.main_to_overview_btn);
        mainToOverview.setOnClickListener(v -> {
            Intent i = new Intent(MainActivity.this, DebtOverviewActivity.class);
            startActivity(i);
        });
    }
}