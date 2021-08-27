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
import android.widget.Toast;

import com.example.schuldenmanager.debt_overview.DebtOverviewActivity;

import java.util.Calendar;
import java.util.Date;
public class AddDebtActivity extends AppCompatActivity {

    private String name = "";
    private final DataManager dataManager = new DataManager();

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
        EditText name_et = findViewById(R.id.add_debt_name_edit_text);
        EditText amount_et = findViewById(R.id.add_debt_betrag_edit_text);
        EditText reason_et = findViewById(R.id.add_debt_grund_edit_text);
        CalendarView calendarView = findViewById(R.id.add_debt_calendar_view);
        Button addBtn = findViewById(R.id.add_debt_hinzufuegen_btn);

        name_et.setText(name);

        final Date date = setCurrentDate( calendarView );

        addBtn.setOnClickListener(v -> {
            if(amount_et.getText().toString().matches("") || reason_et.getText().toString().matches("") || name_et.getText().toString().matches("")){
                Toast.makeText(getApplicationContext(), "Bitte alle Felder ausfüllen!", Toast.LENGTH_SHORT).show();
                return;
            }

            int sign;
            if (eigene_andere_schulden_btn.isChecked()){
                // jemand anders schuldet einem was
                sign = 1;
            } else {
                // man selbst schuldet jemandem was
                sign = -1;
            }
            int amount = Integer.parseInt(amount_et.getText().toString());
            String reason = reason_et.getText().toString();
            name = name_et.getText().toString();
            DebtEntry newDebt = new DebtEntry(sign * amount, reason, date, name);
            dataManager.add(newDebt);

            Intent i = new Intent(AddDebtActivity.this, DebtDetailActivity.class);
            //intent.putExtra(DebtDetailActivity.ADD_DEBT_EXTRA_KEY, "Jo"); // geht auch nicht
            i.putExtra(DebtDetailActivity.ADD_DEBT_EXTRA_KEY, name);
            Log.d("AddDebtActivity", "hinzufuegen clicked, name = " + name);
            startActivity(i);
        });

        // geht schöner wenn alles in einem Listener ist und die id abgefragt wird denke aber so ist vlt auch in Ordnung, kA
        Button toMainBtn = findViewById(R.id.add_debt_to_main_btn);
        Button toOverviewBtn = findViewById(R.id.add_debt_to_debt_overview_btn);

        toMainBtn.setOnClickListener(v -> {
            Intent i = new Intent(AddDebtActivity.this, MainActivity.class);
            startActivity(i);
        });

        toOverviewBtn.setOnClickListener(v -> {
            Intent i = new Intent(AddDebtActivity.this, DebtOverviewActivity.class);
            startActivity(i);
        });
    }

    //Methode, die das aktuelle Datum als Default im CalendarView setzt, und es ausgibt
    private Date setCurrentDate( CalendarView calendarView){
        Calendar calendar = Calendar.getInstance();
        final Date[] date = {calendar.getTime()};
        Log.d("currentDate: ", date[0].toString());
        calendarView.setOnDateChangeListener((view, y, m, d) -> date[0] = new Date(y - 1900, m, d));
        calendarView.setMaxDate(date[0].getTime());
        return date[0];
    }
}