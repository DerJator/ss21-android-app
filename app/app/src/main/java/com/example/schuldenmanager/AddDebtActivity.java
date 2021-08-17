package com.example.schuldenmanager;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.SwitchCompat;

import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.Button;
import android.widget.CalendarView;
import android.widget.EditText;
import android.widget.Spinner;
import android.widget.Switch;
import android.widget.Toast;
import android.widget.ToggleButton;

import java.util.Calendar;
import java.util.Date;

import static java.util.logging.Logger.global;

public class AddDebtActivity extends AppCompatActivity {

    private String name;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_add_debt);

        initUI();
    }

    private void initUI() {
        Intent intent = getIntent();
        if(intent.getExtras() != null){
            Bundle extras = intent.getExtras();
            name = (String) extras.get(DebtDetailActivity.ADD_DEBT_EXTRA_KEY);
        }

        SwitchCompat eigene_andere_schulden_btn = findViewById(R.id.add_debt_toggle_btn);
        Spinner name_spinner = findViewById(R.id.add_debt_name_spinner);
        EditText amount_et = findViewById(R.id.add_debt_betrag_edit_text);
        EditText reason_et = findViewById(R.id.add_debt_grund_edit_text);
        CalendarView calendarView = findViewById(R.id.add_debt_calendar_view);
        Button addBtn = findViewById(R.id.add_debt_hinzufuegen_btn);

        final Date[] date = {Calendar.getInstance().getTime()};
        Log.d("currentDate: ", date[0].toString());
        calendarView.setOnDateChangeListener(new CalendarView.OnDateChangeListener() {
            @Override
            public void onSelectedDayChange(@NonNull CalendarView view, int y, int m, int d) {
                date[0] = new Date(y - 1900, m, d);
            }
        });

        addBtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if(amount_et.getText().toString().matches("") || reason_et.getText().toString().matches("")){
                    Toast.makeText(getApplicationContext(), "Bitte alle Felder ausfüllen!", Toast.LENGTH_SHORT).show();
                    return;
                }
                Log.d("AddDebtActivity", "hinzufuegen clicked");
                // TODO: Spinner for selecting name
                // TODO: switch position fuer Vorzeichen auswerten
                int amount = Integer.parseInt(amount_et.getText().toString());
                String reason = reason_et.getText().toString();
                DebtEntry newDebt = new DebtEntry(amount, reason, date[0], name);

                // TODO: DebtDetailActivity mit namen starten.
            }
        });
    }
}