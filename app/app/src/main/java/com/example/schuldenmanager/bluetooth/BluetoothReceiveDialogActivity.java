package com.example.schuldenmanager.bluetooth;

import android.app.Activity;
import android.app.AlertDialog;
import android.bluetooth.BluetoothAdapter;
import android.content.DialogInterface;
import android.content.Intent;
import android.view.View;
import android.widget.RelativeLayout;

import com.example.schuldenmanager.DebtDetailActivity;
import com.example.schuldenmanager.MainActivity;
import com.example.schuldenmanager.R;
import com.example.schuldenmanager.database.DebtEntry;

import org.json.JSONArray;
import org.json.JSONException;

import java.util.ArrayList;

/*
Diese Klasse ist für den Dialog verantwortlich, der kommt, wenn man einen Eintrag per Bluetooth empfangen will
 */
public class BluetoothReceiveDialogActivity extends AbstractDialogActivity {

    private RelativeLayout loadingPanelLayout;
    private BluetoothAcceptThread bluetoothAcceptThread;

    @Override
    protected void initUI() {
        super.initUI();
        loadingPanelLayout = findViewById(R.id.loadingPanel);
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        if(bluetoothAcceptThread != null){
            bluetoothAcceptThread.cancel();
        }
    }

    @Override
    protected void onBackButtonClick() {
        finish();
    }

    @Override
    protected void onSearchingButtonClick() {
        loadingPanelLayout.setVisibility(View.VISIBLE);
        if(checkAndRequestPermissions()){
            makeDeviceDiscoverable();
        }
    }

    @Override
    protected void onFineLocationPermissionResult(boolean granted) {
        if(granted) {
            makeDeviceDiscoverable();
        }
    }

    @Override
    protected void onBluetoothMessageSuccess(String bluetoothMessage) {
        try {
            JSONArray receivedData = new JSONArray(bluetoothMessage);
            ArrayList<DebtEntry> debtEntries = convertJSONArrayToDebtList(receivedData);
            askToSaveData(debtEntries);
        } catch (JSONException e) {
            e.printStackTrace();
        }
    }

    private void askToSaveData(ArrayList<DebtEntry> debtEntries){
        DialogInterface.OnClickListener dialogClickListener = (dialog, which) -> {
            if(which == DialogInterface.BUTTON_POSITIVE){
                for(DebtEntry debtEntry: debtEntries){
                    MainActivity.dataManager.add(debtEntry);
                }
                setupDetailIntent(debtEntries.get(0).name);
            } else {
                onBackButtonClick();
            }
        };

        String dialogMessage = debtEntries.get(0).name + " möchte mit dir ";
        if(debtEntries.size() == 1){
            dialogMessage += "den Eintrag \"" + debtEntries.get(0).reason + "\" teilen. Möchtest du diesen speichern?";
        } else {
            dialogMessage += debtEntries.size() + " Einträge teilen. Möchtest du diese speichern?";
        }

        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        AlertDialog dialog = builder.setMessage(dialogMessage)
                .setPositiveButton("Speichern", dialogClickListener)
                .setNegativeButton("Nicht Speichern", dialogClickListener)
                .create();
        dialog.setOnCancelListener(dialog1 -> {
            finish();
        });
        dialog.show();
    }

    private void setupDetailIntent(String name){
        Intent intent = new Intent(this, DebtDetailActivity.class);
        intent.putExtra(DebtDetailActivity.ADD_DEBT_NAME_KEY, name);
        startActivity(intent);
    }

    private ArrayList<DebtEntry> convertJSONArrayToDebtList(JSONArray jsonArray) throws JSONException {
        ArrayList<DebtEntry> debtEntries = new ArrayList<>();
        for(int i = 0; i < jsonArray.length(); i++){
            debtEntries.add(DebtEntry.fromJSON(jsonArray.getJSONObject(i)));
        }
        return debtEntries;
    }

    private void makeDeviceDiscoverable(){
        Intent discoverableIntent = new Intent(BluetoothAdapter.ACTION_REQUEST_DISCOVERABLE);
        startActivityForResult(discoverableIntent, REQUEST_BT_DISCOVERABLE);
    }

    private void startAcceptThread(){
        bluetoothAcceptThread = new BluetoothAcceptThread(this);
        bluetoothAcceptThread.start();
    }

    @Override
    protected void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        if(requestCode == REQUEST_BT_DISCOVERABLE){
            if(resultCode != Activity.RESULT_CANCELED){
                searchingButton.setEnabled(false);
                startAcceptThread();
            } else {
                loadingPanelLayout.setVisibility(View.INVISIBLE);
            }
        }
    }
}