package com.example.schuldenmanager.debt_overview;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.Toast;

import com.example.schuldenmanager.AddDebtActivity;
import com.example.schuldenmanager.DebtDetailActivity;
import com.example.schuldenmanager.MainActivity;
import com.example.schuldenmanager.R;


public class DebtOverviewActivity extends AppCompatActivity implements DebtOverviewViewholder.OverviewListListener {

    private DebtOverviewAdapter adapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_debt_overview);
        initUI();
    }

    @Override
    protected void onResume() {
        super.onResume();
        adapter.updateData();
    }

    private void initUI(){
        RecyclerView recyclerView = findViewById(R.id.nameRecyclerView);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));

        adapter = new DebtOverviewAdapter(this);
        recyclerView.setAdapter(adapter);

        Button buttonAddDebt = findViewById(R.id.ov_add_debt_button);
        Button buttonBalance = findViewById(R.id.ov_balance_button);
        Button buttonOverview = findViewById(R.id.ov_debt_list_button);

        buttonAddDebt.setOnClickListener(v -> startActivity(new Intent(DebtOverviewActivity.this, AddDebtActivity.class)));
        buttonBalance.setOnClickListener(v -> startActivity(new Intent(DebtOverviewActivity.this, MainActivity.class)));
        buttonOverview.setOnClickListener(v -> Toast.makeText(this, "Aktuelle Seite", Toast.LENGTH_SHORT).show());
    }

    @Override
    public void onListElementClicked(String name) {
        Intent intent = new Intent(this, DebtDetailActivity.class);
        intent.putExtra(DebtDetailActivity.ADD_DEBT_EXTRA_KEY, name);
        startActivity(intent);
    }

}