package com.example.schuldenmanager;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;

import com.example.schuldenmanager.debt_overview.DebtOverviewActivity;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        initUI();
    }

    private void initUI() {
        Button mainToAdd = findViewById(R.id.main_to_add_btn);
        mainToAdd.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent i = new Intent(MainActivity.this, DebtDetailActivity.class);
                i.putExtra(DebtDetailActivity.ADD_DEBT_EXTRA_KEY, "Jo");
                startActivity(i);
            }
        });
    }
}