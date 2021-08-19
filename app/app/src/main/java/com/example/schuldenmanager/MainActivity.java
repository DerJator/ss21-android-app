package com.example.schuldenmanager;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.Bundle;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        Intent testi = new Intent(MainActivity.this, DebtDetailActivity.class);
        testi.putExtra(DebtDetailActivity.ADD_DEBT_EXTRA_KEY, "Jo");
        startActivity(testi);
    }
}