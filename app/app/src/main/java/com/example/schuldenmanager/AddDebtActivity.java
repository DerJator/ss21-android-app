package com.example.schuldenmanager;

import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.SwitchCompat;

import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.widget.Button;
import android.widget.CompoundButton;
import android.widget.DatePicker;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import com.example.schuldenmanager.database.DataManager;
import com.example.schuldenmanager.database.DebtEntry;
import com.example.schuldenmanager.debt_overview.DebtOverviewActivity;

import java.util.Calendar;
import java.util.Date;
public class AddDebtActivity extends AppCompatActivity {

    private String name = "";
    private EditText[] editTexts;
    private final DataManager dataManager = MainActivity.dataManager;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_add_debt);
        initUI();
    }


    private void initUI() {


        SwitchCompat ownOrOtherDebtSwitch = findViewById(R.id.add_debt_toggle_btn);
        EditText name_et = findViewById(R.id.add_debt_name_edit_text);
        EditText amount_et = findViewById(R.id.add_debt_betrag_edit_text);
        EditText reason_et = findViewById(R.id.add_debt_grund_edit_text);
        editTexts = new EditText[]{name_et, amount_et, reason_et};
        DatePicker datePicker = findViewById(R.id.date_picker);
        Button addBtn = findViewById(R.id.add_debt_hinzufuegen_btn);
        TextView nameLabel = findViewById(R.id.add_debt_name_tv);

        Intent intent = getIntent();
        if(intent.getExtras() != null){
            Bundle extras = intent.getExtras();
            String name = (String) extras.get(DebtDetailActivity.ADD_DEBT_EXTRA_KEY);
            name_et.setText(name);
        }


        final Date date = setCurrentDate( datePicker );

        ownOrOtherDebtSwitch.setOnCheckedChangeListener(
                new CompoundButton.OnCheckedChangeListener() {
                    @Override
                    public void onCheckedChanged(CompoundButton buttonView, boolean isChecked) {
                        handleSwitchClick( nameLabel, isChecked );
                    }
                }
        );


        addBtn.setOnClickListener(v -> {
            if( anyHasEmptyText() ) {return;} //If any EditText is empty, stop
            int sign;
            if (ownOrOtherDebtSwitch.isChecked()){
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

    private void handleSwitchClick( TextView nameLabel, boolean isChecked ) {
        if(isChecked) {
            nameLabel.setText(R.string.name_schuldner);
        } else {
            nameLabel.setText(R.string.name_glaeubiger);
        }
    }

    //Methode, die das aktuelle Datum als Default und Max im DatePicker setzt, und es ausgibt
    private Date setCurrentDate( DatePicker picker ){
        Calendar calendar = Calendar.getInstance();
        final Date[] date = {calendar.getTime()};
        picker.setOnDateChangedListener(
                (view, year, monthOfYear, dayOfMonth) ->
                { date[0] = new Date(year - 1900, monthOfYear, dayOfMonth); }
        );
        picker.setMaxDate(date[0].getTime());
        return date[0];
    }

    private boolean anyHasEmptyText(){
        for( EditText textField : editTexts) {
            if( textField.getText().toString().matches("") ) {
                Toast.makeText(getApplicationContext(), "Bitte alle Felder ausfüllen!", Toast.LENGTH_SHORT).show();
                return true;
            }
        }
        return false;
    }
}