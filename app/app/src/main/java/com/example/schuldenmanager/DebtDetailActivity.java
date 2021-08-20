package com.example.schuldenmanager;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.graphics.Color;
import android.os.Bundle;
import android.util.Log;
import android.widget.Button;
import android.widget.ImageButton;
import android.widget.ListView;
import android.widget.TextView;

import com.example.schuldenmanager.database.DataManager;
import com.example.schuldenmanager.database.DebtEntry;

import java.util.ArrayList;

public class DebtDetailActivity extends AppCompatActivity implements DebtDetailListAdapter.DebtEntryDeleteButtonListener{

    private ArrayList<DebtEntry> debtEntries = new ArrayList<>();
    private DebtDetailListAdapter debtEntryArrayAdapter;
    private final DataManager dataManager = MainActivity.dataManager;

    public static final String ADD_DEBT_EXTRA_KEY = "AddDebtName";
    private String name;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_debt_detail);

        debtEntries = dataManager.getData();
        name = getName();
        initDebtEntries();
        initUI();
    }

    // Nach neustart der Activity von AddDebtActivity aus wird immer Fehler angezeigt, egal ob ich
    // onResume, onRestart, onStart oder was auch immer nehme. Code ist 1:1 gleich wie der Intent
    // am Anfang, aber da geht alles. Warum???
    @Override
    protected void onStart() {
        super.onStart();
        //debtEntries = dataManager.getData();
        name = getName();
        //initDebtEntries();
        //initUI();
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
        updateUI();

        deleteBtn.setOnClickListener(v -> {
            for(DebtEntry debtEntry : new ArrayList<>(debtEntries)){
                dataManager.remove(debtEntry);
            }
            debtEntries.clear();
            updateUI();
        });

        addBtn.setOnClickListener(v -> {
            Log.d("DebtDetailActivity", "Addbtn clicked");
            Intent i = new Intent(DebtDetailActivity.this, AddDebtActivity.class);
            i.putExtra(ADD_DEBT_EXTRA_KEY, name);
            startActivity(i);
        });
    }

    private String getName() {
        String retVal;
        Intent intent = getIntent();
        if(intent.getExtras() != null){
            Bundle extras = intent.getExtras();
            retVal = extras.getString(DebtDetailActivity.ADD_DEBT_EXTRA_KEY);
        } else{
            // sollte nicht passieren, passiert beim starten von AddDebtActivity aus.
            retVal = "Fehler";
        }
        return retVal;
    }

    private void updateUI() {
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
        DebtEntry remEntry = debtEntries.get(position);
        debtEntries.remove(position);
        dataManager.remove(remEntry);
        updateUI();
    }
}