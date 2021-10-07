package com.example.schuldenmanager.fragments;

import androidx.appcompat.widget.SwitchCompat;
import androidx.fragment.app.Fragment;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.text.InputType;
import android.view.Gravity;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputMethodManager;
import android.widget.ArrayAdapter;
import android.widget.AutoCompleteTextView;
import android.widget.Button;
import android.widget.DatePicker;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;

import com.example.schuldenmanager.bluetooth.BluetoothReceiveDialogActivity;
import com.example.schuldenmanager.DebtDetailActivity;
import com.example.schuldenmanager.MainActivity;
import com.example.schuldenmanager.Money;
import com.example.schuldenmanager.R;
import com.example.schuldenmanager.database.DataManager;
import com.example.schuldenmanager.database.DebtEntry;

import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;

public class AddDebtFragment extends Fragment {

    private View layout;
    private String name = "";
    private boolean datePickerVisible = false;
    private Date debtDate, deadline;
    private Calendar calendar;
    private TextView nameLabel;
    private AutoCompleteTextView nameInput;
    private EditText amountInput;
    private AutoCompleteTextView reasonInput;
    private LinearLayout dateLayout;
    private DatePicker datePicker;
    private Button addNewDebtButton;
    private SwitchCompat ownOrOtherDebtSwitch;
    private EditText[] editTexts;
    private Button addDeadlineButton;

    private final DataManager dataManager = MainActivity.dataManager;


    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        layout = inflater.inflate(R.layout.fragment_add_debt, null);
        calendar = Calendar.getInstance();
        debtDate = calendar.getTime();
        deadline = DataManager.NULL_DATE; //Initialise with NULL_DATE to avoid null object reference
        initUI();
        return layout;
    }


    private void initUI() {
        getUIObjects();
        handleIntentExtra();
        setupAutocompletion();
        setupOnImeActionListeners();

        ownOrOtherDebtSwitch.setOnCheckedChangeListener(
                (buttonView, isChecked) -> handleSwitchClick( nameLabel, isChecked )
        );

        amountInput.setInputType(InputType.TYPE_CLASS_NUMBER | InputType.TYPE_NUMBER_FLAG_DECIMAL );
        amountInput.setOnFocusChangeListener(
            (v, hasFocus) -> { if(!hasFocus) correctMoneyInput(); }
        );
        amountInput.setTextColor( getResources().getColor(R.color.red, requireActivity().getTheme()) );

        addDeadlineButton.setOnClickListener( v -> {
            toggleDeadlineView();
            hideKeyboard();
        });
        datePicker.setMinDate(debtDate.getTime());
        datePicker.setOnDateChangedListener( (view, year, month, day) -> {
            calendar.set(year, month, day);
            deadline = calendar.getTime();
        });
        addNewDebtButton.setOnClickListener( v -> { if( evalInput() ) setupIntent(); } );

        initBluetoothButton();
    }


    //UI objects are saved in variables
    private void getUIObjects() {
        ownOrOtherDebtSwitch = layout.findViewById(R.id.add_debt_toggle_btn);
        nameLabel = layout.findViewById(R.id.add_debt_name_tv);
        nameInput = layout.findViewById(R.id.add_debt_name_view);
        amountInput = layout.findViewById(R.id.add_debt_betrag_edit_text);
        reasonInput = layout.findViewById(R.id.add_debt_reason_view);
        editTexts = new EditText[]{nameInput, amountInput, reasonInput};
        dateLayout = layout.findViewById(R.id.linearLayoutDate);
        datePicker = layout.findViewById(R.id.date_picker);
        addNewDebtButton = layout.findViewById(R.id.add_debt_add_this_debt_button);
        addDeadlineButton = layout.findViewById(R.id.add_deadline_button);
    }


    //Set up listeners listening and reacting to the Ime button clicked
    private void setupOnImeActionListeners() {
        nameInput.setOnEditorActionListener(
            (v, actionId, event) -> {
                if (actionId == EditorInfo.IME_ACTION_NEXT) {
                    if (nameInput.getText().toString().length() > 0) {
                        amountInput.requestFocus();
                    } else {
                        giveErrorToast(ErrorType.NO_NAME);
                    }
                }
                return true;
            }
        );
        amountInput.setOnEditorActionListener(
            (v, actionId, event) -> {
                if (actionId == EditorInfo.IME_ACTION_NEXT) {
                    if (correctMoneyInput().length() > 0) {
                        reasonInput.requestFocus();
                    }
                }
                return true;
            }
        );
        reasonInput.setOnEditorActionListener(
            (v, actionId, event) -> {
                if(actionId == EditorInfo.IME_ACTION_DONE) {
                    if(reasonInput.getText().toString().length() > 0){
                        hideKeyboard();
                        reasonInput.clearFocus();
                    } else {
                        giveErrorToast(ErrorType.NO_REASON);
                    }
                }
                return true;
            }
        );
    }


    //Get data from intent
    private void handleIntentExtra() {
        if(getActivity() != null) {
            Bundle extras = getActivity().getIntent().getExtras();
            if (extras != null) {
                if (extras.containsKey(DebtDetailActivity.ADD_DEBT_NAME_KEY)) {
                    name = (String) extras.get(DebtDetailActivity.ADD_DEBT_NAME_KEY);
                    nameInput.setText(name);
                }
            }
        }
    }


    private void setupIntent() {
        Intent intent = new Intent( getActivity(), DebtDetailActivity.class );
        intent.putExtra(DebtDetailActivity.ADD_DEBT_NAME_KEY, name);
        startActivity(intent);
    }


    private void toggleDeadlineView() {
        if( datePickerVisible ){
            addDeadlineButton.setText(R.string.add_deadline);
            dateLayout.setVisibility(View.INVISIBLE);
            deadline = DataManager.NULL_DATE;
        } else {
            addDeadlineButton.setText(R.string.remove_deadline);
            dateLayout.setVisibility(View.VISIBLE);
            /*datePicker.updateDate(calendar.get(Calendar.YEAR),
                                  calendar.get(Calendar.MONTH),
                                  calendar.get(Calendar.DAY_OF_MONTH));*/
            deadline = debtDate;
        }
        datePickerVisible = !datePickerVisible;
    }


    //Check if EditText for money input has a correct value, if not trim it
    private String correctMoneyInput() {
        String text = amountInput.getText().toString();
        if(text.length() > 0 && !Money.isValid(text) ){
            text = Money.trimMoneyString(text);
            amountInput.setText(text);
            if(text.length() > 0) { giveErrorToast(ErrorType.MONEY_AUTOCORRECTED); }
            else { giveErrorToast(ErrorType.WRONG_MONEY); }
        } else {
            if(text.length() == 0) { giveErrorToast(ErrorType.WRONG_MONEY); }
        }

        return text;
    }


    private void initBluetoothButton(){
        Button bluetoothButton = layout.findViewById(R.id.get_per_bluetooth_button);
        if(MainActivity.bluetoothAdapter == null){
            bluetoothButton.setEnabled(false);
        }
        bluetoothButton.setOnClickListener(v -> {
            startActivity(new Intent(getActivity(), BluetoothReceiveDialogActivity.class));
            hideKeyboard();
        });
    }


    //Provides Views with lists for autocompletion
    private void setupAutocompletion() {
        ArrayList<DebtEntry> debtEntries = MainActivity.dataManager.getData();
        ArrayList<String> debtorCreditorNames = new ArrayList<>();
        ArrayList<String> oldDebtReasons = new ArrayList<>();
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
        ArrayAdapter<String> namesAdapter = new ArrayAdapter<>(getActivity(), R.layout.support_simple_spinner_dropdown_item, debtorCreditorNames );
        nameInput.setAdapter( namesAdapter );
        ArrayAdapter<String> reasonsAdapter = new ArrayAdapter<>(getActivity(), R.layout.support_simple_spinner_dropdown_item, oldDebtReasons);
        reasonInput.setAdapter( reasonsAdapter );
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

        String moneyString = correctMoneyInput();
        int amount = Money.getAmountInCent(moneyString);

        String reason = reasonInput.getText().toString();
        name = nameInput.getText().toString();

        DebtEntry newDebt = new DebtEntry(sign * amount, reason, debtDate, name, deadline);
        dataManager.add(newDebt);

        return true;
    }


    public void giveErrorToast(ErrorType error) {
        Toast toast;
        switch(error){
            case MONEY_AUTOCORRECTED:
                toast = Toast.makeText(getActivity(), R.string.money_autocorrected_message, Toast.LENGTH_SHORT);
                break;
            case EMPTY_FIELDS:
                toast = Toast.makeText(getActivity(), R.string.empty_fields_error, Toast.LENGTH_SHORT);
                break;
            case WRONG_MONEY:
                toast = Toast.makeText(getActivity(), R.string.money_input_error, Toast.LENGTH_SHORT);
                break;
            case NO_NAME:
                toast = Toast.makeText(getActivity(), R.string.empty_name_field_message, Toast.LENGTH_SHORT);
                break;
            case NO_REASON:
                toast = Toast.makeText(getActivity(), R.string.empty_reason_field_message, Toast.LENGTH_SHORT);
                break;
            default:
                toast = Toast.makeText(getActivity(), R.string.unnamed_error_message, Toast.LENGTH_SHORT);
                break;
        }
        toast.setGravity(Gravity.CENTER_VERTICAL | Gravity.CENTER_HORIZONTAL, 0, 0);
        toast.show();
    }


    //Handles change in switch
    private void handleSwitchClick( TextView nameLabel, boolean isChecked ) {
        if(isChecked) {
            nameLabel.setText(R.string.name_schuldner);
            amountInput.setTextColor( getResources().getColor(R.color.green, requireActivity().getTheme()) );
        } else {
            nameLabel.setText(R.string.name_glaeubiger);
            amountInput.setTextColor( getResources().getColor(R.color.red, requireActivity().getTheme()) );
        }
    }


    //Checks for empty text boxes
    private boolean anyHasEmptyText(){
        for( EditText textField : editTexts) {
            if( textField.getText().toString().matches("") ) { return true; }
        }
        return false;
    }


    public void hideKeyboard() {
        View view = this.getView();
        if( view != null) {
            InputMethodManager inputManager = (InputMethodManager) requireActivity().getSystemService(Context.INPUT_METHOD_SERVICE);
            inputManager.hideSoftInputFromWindow(view.getWindowToken(), 0);
        }
    }


    public enum ErrorType {
        MONEY_AUTOCORRECTED,
        EMPTY_FIELDS,
        WRONG_MONEY,
        NO_NAME,
        NO_REASON
    }
}