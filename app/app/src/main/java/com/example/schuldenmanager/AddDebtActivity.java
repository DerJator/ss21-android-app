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
    private Date debtDate;
    TextView nameLabel;
    EditText name_et;
    EditText amount_et;
    EditText reason_et;
    DatePicker datePicker;
    Button addBtn;
    SwitchCompat ownOrOtherDebtSwitch;
    private EditText[] editTexts;

    private final DataManager dataManager = MainActivity.dataManager;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_add_debt);
        initUI();
    }


    private void initUI() {
        ownOrOtherDebtSwitch = findViewById(R.id.add_debt_toggle_btn);
        nameLabel = findViewById(R.id.add_debt_name_tv);
        name_et = findViewById(R.id.add_debt_name_edit_text);
        amount_et = findViewById(R.id.add_debt_betrag_edit_text);
        reason_et = findViewById(R.id.add_debt_grund_edit_text);
        editTexts = new EditText[]{name_et, amount_et, reason_et};
        datePicker = findViewById(R.id.date_picker);
        addBtn = findViewById(R.id.add_debt_hinzufuegen_btn);
        Button toMainBtn = findViewById(R.id.add_debt_to_main_btn);
        Button toOverviewBtn = findViewById(R.id.add_debt_to_debt_overview_btn);

        handleIntentExtra();
        setupCalendar( datePicker );
        ownOrOtherDebtSwitch.setOnCheckedChangeListener(
                (buttonView, isChecked) -> { handleSwitchClick( nameLabel, isChecked ); }
        );
        addBtn.setOnClickListener(v -> {
            evalInput();
            setupIntent();
        });
        toMainBtn.setOnClickListener(v -> {
            Intent i = new Intent(AddDebtActivity.this, MainActivity.class);
            startActivity(i);
        });
        toOverviewBtn.setOnClickListener(v -> {
            Intent i = new Intent(AddDebtActivity.this, DebtOverviewActivity.class);
            startActivity(i);
        });
    }


    //Fill in name if previous activity knows it already
    private void handleIntentExtra() {
        Intent intent = getIntent();
        if(intent.getExtras() != null){
            Bundle extras = intent.getExtras();
            name = (String) extras.get(DebtDetailActivity.ADD_DEBT_EXTRA_KEY);
            name_et.setText(name);
        }
    }


    //Sets up intent and starts next Activity
    private void setupIntent() {
        Intent i = new Intent(AddDebtActivity.this, DebtDetailActivity.class);
        i.putExtra(DebtDetailActivity.ADD_DEBT_EXTRA_KEY, name);
        startActivity(i);
    }


    //Reads inputs of input fields. If none are empty, create DebtEntry.
    private void evalInput() {
        if( anyHasEmptyText() ) {return;}
        int sign;

        if ( ownOrOtherDebtSwitch.isChecked() ) { sign = 1; } // jemand anders schuldet einem was
        else { sign = -1; } // man selbst schuldet jemandem was
        int amount = Integer.parseInt( amount_et.getText().toString() );
        String reason = reason_et.getText().toString();
        name = name_et.getText().toString();

        DebtEntry newDebt = new DebtEntry(sign * amount, reason, debtDate, name);
        dataManager.add(newDebt);
    }


    //Handles change in switch
    private void handleSwitchClick( TextView nameLabel, boolean isChecked ) {
        if(isChecked) {
            nameLabel.setText(R.string.name_schuldner);
        } else {
            nameLabel.setText(R.string.name_glaeubiger);
        }
    }


    //Set up calendar
    private void setupCalendar(DatePicker picker ){
        Calendar calendar = Calendar.getInstance();
        debtDate = calendar.getTime();
        picker.setMaxDate(debtDate.getTime());
        picker.setOnDateChangedListener(
                (view, year, month, day) -> { debtDate = new Date(year - 1900, month, day); }
        );
    }


    //Checks for empty text boxes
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