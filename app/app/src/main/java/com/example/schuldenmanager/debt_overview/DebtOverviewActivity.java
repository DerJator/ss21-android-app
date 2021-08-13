package com.example.schuldenmanager.debt_overview;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.os.Bundle;

import com.example.schuldenmanager.R;


public class DebtOverviewActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_debt_overview);
        initUI();
    }

    private void initUI(){
        RecyclerView recyclerView = findViewById(R.id.nameRecyclerView);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));

        DebtOverviewAdapter adapter = new DebtOverviewAdapter(this);
        recyclerView.setAdapter(adapter);

        adapter.notifyDataSetChanged();
    }
}