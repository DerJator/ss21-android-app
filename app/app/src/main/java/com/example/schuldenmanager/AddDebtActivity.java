package com.example.schuldenmanager;

import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.SwitchCompat;

import android.content.Intent;
import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.AutoCompleteTextView;
import android.widget.Button;
import android.widget.DatePicker;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import com.example.schuldenmanager.database.DataManager;
import com.example.schuldenmanager.database.DebtEntry;
import com.example.schuldenmanager.debt_overview.DebtOverviewActivity;

import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
public class AddDebtActivity extends AppCompatActivity {

    private String name = "";
    private Date debtDate;
    TextView nameLabel;
    AutoCompleteTextView nameInput;
    EditText amountInput;
    AutoCompleteTextView reasonInput;
    DatePicker datePicker;
    Button addNewDebtButton;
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
        nameInput = findViewById(R.id.add_debt_name_view);
        amountInput = findViewById(R.id.add_debt_betrag_edit_text);
        reasonInput = findViewById(R.id.add_debt_reason_view);
        editTexts = new EditText[]{nameInput, amountInput, reasonInput};
        datePicker = findViewById(R.id.date_picker);
        addNewDebtButton = findViewById(R.id.add_debt_add_this_debt_button);
        Button navToAddButton = findViewById(R.id.ad_add_debt_button);
        Button navToMainButton = findViewById(R.id.ad_balance_button);
        Button navToOverviewBtn = findViewById(R.id.ad_debt_list_button);

        handleIntentExtra();
        setupCalendar( datePicker );
        setupAutocompletion();
        ownOrOtherDebtSwitch.setOnCheckedChangeListener(
                (buttonView, isChecked) -> { handleSwitchClick( nameLabel, isChecked ); }
        );
        addNewDebtButton.setOnClickListener(v -> {
            boolean formsFilled = evalInput();
            if( formsFilled) { setupIntent(); };
        });
        navToMainButton.setOnClickListener(v -> {
            Intent i = new Intent(AddDebtActivity.this, MainActivity.class);
            startActivity(i);
        });
        navToOverviewBtn.setOnClickListener(v -> {
            Intent i = new Intent(AddDebtActivity.this, DebtOverviewActivity.class);
            startActivity(i);
        });
        navToAddButton.setOnClickListener(v -> {
            Toast.makeText(this, "Aktuelle Seite", Toast.LENGTH_SHORT).show();
        });
    }

    private void setupAutocompletion() {
        ArrayList<DebtEntry> debtEntries = MainActivity.dataManager.getData();
        ArrayList<String> debtorCreditorNames = new ArrayList<String>();
        ArrayList<String> oldDebtReasons = new ArrayList<String>();
        for(DebtEntry entry : debtEntries) {
            String currName = entry.name;
            String currReason = entry.reason;
            if(!debtorCreditorNames.contains( currName )) {
                debtorCreditorNames.add( currName );
            }
            if(!oldDebtReasons.contains( currReason )) {
                oldDebtReasons.add( currReason );
            }
        }
        ArrayAdapter<String> namesAdapter = new ArrayAdapter<>(this, R.layout.support_simple_spinner_dropdown_item, debtorCreditorNames);
        nameInput.setAdapter( namesAdapter );
        ArrayAdapter<String> reasonsAdapter = new ArrayAdapter<>(this, R.layout.support_simple_spinner_dropdown_item, oldDebtReasons);
        reasonInput.setAdapter( reasonsAdapter );
    }


    //Fill in name if previous activity knows it already
    private void handleIntentExtra() {
        Intent intent = getIntent();
        if(intent.getExtras() != null){
            Bundle extras = intent.getExtras();
            name = (String) extras.get(DebtDetailActivity.ADD_DEBT_EXTRA_KEY);
            nameInput.setText(name);
        }
    }


    //Sets up intent and starts next Activity
    private void setupIntent() {
        Intent i = new Intent(AddDebtActivity.this, DebtDetailActivity.class);
        i.putExtra(DebtDetailActivity.ADD_DEBT_EXTRA_KEY, name);
        startActivity(i);
    }


    //Reads inputs of input fields. If none are empty, create DebtEntry.
    private boolean evalInput() {
        if( anyHasEmptyText() ) { return false; }
        int sign;

        if ( ownOrOtherDebtSwitch.isChecked() ) { sign = 1; } // jemand anders schuldet einem was
        else { sign = -1; } // man selbst schuldet jemandem was
        int amount = Integer.parseInt( amountInput.getText().toString() );
        String reason = reasonInput.getText().toString();
        name = nameInput.getText().toString();

        DebtEntry newDebt = new DebtEntry(sign * amount, reason, debtDate, name);
        dataManager.add(newDebt);
        return true;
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