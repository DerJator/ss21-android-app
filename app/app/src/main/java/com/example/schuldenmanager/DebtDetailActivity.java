package com.example.schuldenmanager;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.graphics.Color;
import android.location.GnssAntennaInfo;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.ImageButton;
import android.widget.ListView;
import android.widget.TextView;

import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.Date;

public class DebtDetailActivity extends AppCompatActivity implements DebtDetailListAdapter.DebtEntryDeleteButtonListener{

    private ArrayList<DebtEntry> debtEntries = new ArrayList<>();
    private DebtDetailListAdapter debtEntryArrayAdapter;
    public static final String ADD_DEBT_EXTRA_KEY = "AddDebtName";
    // spaeter von intent bekommen
    private final String name = "Jo";

    // testing
    DebtEntry de0 = new DebtEntry(100, "aaaaa", new Date(2020,11,1), "Jo");
    DebtEntry de1 = new DebtEntry(100, "bbb", new Date(2020,10,1), "Jo");
    DebtEntry de2 = new DebtEntry(100, "c", new Date(2020,19,1), "Stefan");
    DebtEntry de3 = new DebtEntry(100, "ddddddddddddd", new Date(2020,18,1), "Jo");

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_debt_detail);

        // testing
        debtEntries.add(de0);
        debtEntries.add(de1);
        debtEntries.add(de2);
        debtEntries.add(de3);

        initDebtEntries();
        initUI();
    }

    private void initDebtEntries() {
        ArrayList<DebtEntry> rem = new ArrayList<>();
        for(DebtEntry debtEntry : debtEntries){
            if(!debtEntry.name.equals(name)){
                rem.add(debtEntry);
            }
        }
        for(DebtEntry debtEntry : rem){
            debtEntries.remove(debtEntry);
        }
    }

    private void initUI() {
        TextView nameTV = findViewById(R.id.debt_detail_name);
        ImageButton deleteBtn = findViewById(R.id.debt_detail_delete_btn);
        ListView debtEntriesLV = findViewById(R.id.debt_detail_list_view);
        Button addBtn = findViewById(R.id.debt_detail_add_btn);

        nameTV.setText(name);

        debtEntryArrayAdapter = new DebtDetailListAdapter(this, R.layout.list_item_debt_detail_activity, debtEntries);
        debtEntryArrayAdapter.setListener(this);
        debtEntriesLV.setAdapter(debtEntryArrayAdapter);
        update();

        deleteBtn.setOnClickListener(v -> {
            debtEntries.clear();
            update();
        });

        addBtn.setOnClickListener(v -> {
            // TODO...
            Log.d("DebtDetailActivity", "Addbtn clicked");
            Intent i = new Intent(DebtDetailActivity.this, AddDebtActivity.class);
            i.putExtra(ADD_DEBT_EXTRA_KEY, name);
            startActivity(i);
        });
    }

    private void update() {
        TextView sumTV = findViewById(R.id.debt_detail_amount);
        sumTV.setText(String.valueOf(getSum() / 100));
        if(getSum() < 0){
            sumTV.setTextColor(Color.RED);
        }else{
            sumTV.setTextColor(Color.GREEN);
        }
        debtEntryArrayAdapter.notifyDataSetChanged();
    }

    private int getSum() {
        int sum = 0;
        for(DebtEntry debtEntry : debtEntries){
            sum += debtEntry.amount;
        }
        return sum;
    }

    @Override
    public void onDeleteBtnClicked(int position) {
        debtEntries.remove(position);
        update();
    }
}