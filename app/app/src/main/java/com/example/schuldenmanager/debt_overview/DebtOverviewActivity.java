package com.example.schuldenmanager.debt_overview;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.content.Intent;
import android.os.Bundle;

import com.example.schuldenmanager.DebtDetailActivity;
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
    }

    @Override
    public void onListElementClicked(String name) {
        Intent intent = new Intent(this, DebtDetailActivity.class);
        intent.putExtra(DebtDetailActivity.ADD_DEBT_EXTRA_KEY, name);
        startActivity(intent);
    }
}