package com.example.schuldenmanager;

import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.SwitchCompat;

import android.content.Intent;
import android.graphics.Color;
import android.os.Bundle;
import android.text.Editable;
import android.text.InputType;
import android.text.TextWatcher;
import android.util.Log;
import android.view.KeyEvent;
import android.view.View;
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
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class AddDebtActivity extends AppCompatActivity {

    private String name = "";
    private Date debtDate;
    private TextView nameLabel;
    private AutoCompleteTextView nameInput;
    private EditText amountInput;
    private AutoCompleteTextView reasonInput;
    private DatePicker datePicker;
    private Button addNewDebtButton;
    private SwitchCompat ownOrOtherDebtSwitch;
    private EditText[] editTexts;
    private Button navToAddButton;
    private Button navToMainButton;
    private Button navToOverviewButton;

    private final DataManager dataManager = MainActivity.dataManager;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_add_debt);
        initUI();
    }


    private void initUI() {
        getUIObjects();
        handleIntentExtra();
        setupCalendar( datePicker );
        setupAutocompletion();
        amountInput.setInputType(InputType.TYPE_CLASS_NUMBER | InputType.TYPE_NUMBER_FLAG_DECIMAL );
        amountInput.setOnFocusChangeListener(
                (v, hasFocus) -> { if(!hasFocus) checkCorrectMoneyInput(); }
        );
        amountInput.setTextColor(Color.RED);
        ownOrOtherDebtSwitch.setOnCheckedChangeListener(
                (buttonView, isChecked) -> { handleSwitchClick( nameLabel, isChecked ); }
        );
        addNewDebtButton.setOnClickListener(v -> {
            boolean formsFilled = evalInput();
            if( formsFilled ) { setupIntent(); };
        });
        navToMainButton.setOnClickListener(v -> {
            Intent i = new Intent(AddDebtActivity.this, MainActivity.class);
            startActivity(i);
        });
        navToOverviewButton.setOnClickListener(v -> {
            Intent i = new Intent(AddDebtActivity.this, DebtOverviewActivity.class);
            startActivity(i);
        });
        navToAddButton.setOnClickListener(v -> {
            Toast.makeText(this, R.string.current_page, Toast.LENGTH_SHORT).show();
        });
    }


    //Check if EditText for money input has a correct value, if not trim it
    private void checkCorrectMoneyInput() {
        String text = amountInput.getText().toString();
        if(!Money.isValid(text) ){
            amountInput.setText(Money.trimMoneyString(text));
            giveErrorToast(ErrorType.WRONG_MONEY);
        }
    }


    //UI objects are saved in variables
    private void getUIObjects() {
        ownOrOtherDebtSwitch = findViewById(R.id.add_debt_toggle_btn);
        nameLabel = findViewById(R.id.add_debt_name_tv);
        nameInput = findViewById(R.id.add_debt_name_view);
        amountInput = findViewById(R.id.add_debt_betrag_edit_text);
        reasonInput = findViewById(R.id.add_debt_reason_view);
        editTexts = new EditText[]{nameInput, amountInput, reasonInput};
        datePicker = findViewById(R.id.date_picker);
        addNewDebtButton = findViewById(R.id.add_debt_add_this_debt_button);
        navToAddButton = findViewById(R.id.add_debt_button);
        navToMainButton = findViewById(R.id.balance_button);
        navToOverviewButton = findViewById(R.id.overview_button);
    }


    //Provides Views with lists for autocompletion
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
        if( anyHasEmptyText() ) {
            giveErrorToast(ErrorType.EMPTY_FIELDS);
            return false;
        }
        int sign;

        if ( ownOrOtherDebtSwitch.isChecked() ) { sign = 1; } // jemand anders schuldet einem was
        else { sign = -1; } // man selbst schuldet jemandem was

        String moneyString = amountInput.getText().toString();
        if( !Money.isValid(moneyString)){
            giveErrorToast(ErrorType.WRONG_MONEY);
            return false;
        }
        int amount = Money.getAmountInCent(moneyString);
        String reason = reasonInput.getText().toString();
        name = nameInput.getText().toString();
        DebtEntry newDebt = new DebtEntry(sign * amount, reason, debtDate, name);
        dataManager.add(newDebt);

        return true;
    }


    public void giveErrorToast(ErrorType error) {
        switch(error){
            case WRONG_MONEY:
                Toast.makeText(getApplicationContext(), R.string.money_input_error, Toast.LENGTH_SHORT).show();
                break;
            case EMPTY_FIELDS:
                Toast.makeText(getApplicationContext(), R.string.empty_fields_error, Toast.LENGTH_SHORT).show();
                break;
        }
    }


    //Handles change in switch
    private void handleSwitchClick( TextView nameLabel, boolean isChecked ) {
        if(isChecked) {
            nameLabel.setText(R.string.name_schuldner);
            amountInput.setTextColor( getColor(R.color.green) );
        } else {
            nameLabel.setText(R.string.name_glaeubiger);
            amountInput.setTextColor( getColor(R.color.red) );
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
            if( textField.getText().toString().matches("") ) { return true; }
        }
        return false;
    }

    public enum ErrorType {
        WRONG_MONEY,
        EMPTY_FIELDS
    }
}