package com.example.schuldenmanager;

import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.FragmentContainerView;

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
import com.example.schuldenmanager.fragments.BalanceFragment;

public class MainActivity extends AppCompatActivity {

    public static DataManager dataManager;
    FragmentContainerView fragmentContainer;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        initUI();
        if (savedInstanceState == null) {
            getSupportFragmentManager().beginTransaction()
                    .setReorderingAllowed(true)
                    .add(R.id.main_fragment_container, BalanceFragment.class, null)
                    .commit();
        }

        initDataManager();
    }

    @Override
    protected void onResume() {
        super.onResume();
    }


    private void initDataManager() {
        dataManager = new DataManager(getApplicationContext());
    }

    private void initUI() {
        fragmentContainer = findViewById(R.id.main_fragment_container);

        Button mainToAdd = findViewById(R.id.add_debt_button);
        mainToAdd.setOnClickListener(v -> {
            Intent i = new Intent(MainActivity.this, AddDebtActivity.class);
            startActivity(i);
        });

        Button balanceButton = findViewById(R.id.balance_button);
        balanceButton.setOnClickListener(v -> {
            Toast.makeText(this, "Aktuelle Seite", Toast.LENGTH_SHORT).show();
        });

        Button mainToDebtList = findViewById(R.id.overview_button);
        mainToDebtList.setOnClickListener(v -> {
            Intent i = new Intent(this, DebtOverviewActivity.class);
            startActivity(i);
        });
    }
}