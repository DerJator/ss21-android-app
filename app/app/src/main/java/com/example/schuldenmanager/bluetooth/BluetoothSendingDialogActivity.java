package com.example.schuldenmanager.bluetooth;

import android.app.Activity;
import android.app.AlertDialog;
import android.bluetooth.BluetoothAdapter;
import android.bluetooth.BluetoothDevice;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.ListView;

import com.example.schuldenmanager.MainActivity;
import com.example.schuldenmanager.R;
import com.example.schuldenmanager.database.DebtEntry;

import org.json.JSONArray;
import org.json.JSONObject;

import java.util.ArrayList;

/*
Diese Klasse ist für den Dialog zuständig, der kommt, wenn man Einträge per Bluetooth verschicken will
 */
public class BluetoothSendingDialogActivity extends AbstractDialogActivity implements BluetoothDeviceListAdapter.DeviceListener {

    public static final String SEND_DEBT_CODE = "SEND_DEBT_CODE";

    private BluetoothDeviceListAdapter adapter;
    private BluetoothConnectThread bluetoothConnectThread;
    private ArrayList<DebtEntry> debtEntries;

    // Create a BroadcastReceiver for ACTION_FOUND.
    private final BroadcastReceiver receiver = new BroadcastReceiver() {
        public void onReceive(Context context, Intent intent) {
            String action = intent.getAction();
            Log.d("Register", "registriert");
            if (BluetoothDevice.ACTION_FOUND.equals(action)) {
                // Discovery has found a device. Get the BluetoothDevice
                // object and its info from the Intent.
                Log.d("DialogReceiver", "Found a device!");
                BluetoothDevice device = intent.getParcelableExtra(BluetoothDevice.EXTRA_DEVICE);
                String deviceName = device.getName();
                String deviceHardwareAddress = device.getAddress(); // MAC address
                Log.d("DialogReceiver", "Found " + deviceName);
                if (adapter != null){
                    adapter.addDevice(device);
                }
            }
        }
    };

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        initBroadcastReceiver();
        handleIntent();
    }

    @Override
    protected void onStop() {
        super.onStop();
        MainActivity.bluetoothAdapter.cancelDiscovery();
        if(bluetoothConnectThread != null){
            bluetoothConnectThread.cancel();
        }
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        unregisterReceiver(receiver);
    }

    @Override
    protected void initUI() {
        super.initUI();
        initDeviceListView();
    }

    private void handleIntent(){
        debtEntries = (ArrayList<DebtEntry>) getIntent().getSerializableExtra(SEND_DEBT_CODE);
        for(DebtEntry debtEntry: debtEntries){
            debtEntry.amount *= -1;
        }
    }

    private void initBroadcastReceiver(){
        IntentFilter filter = new IntentFilter(BluetoothDevice.ACTION_FOUND);
        registerReceiver(receiver, filter);
    }

    private void initDeviceListView(){
        ListView listView = findViewById(R.id.bluetooth_listview);
        listView.setVisibility(View.VISIBLE);
        adapter = new BluetoothDeviceListAdapter(this,
                R.layout.simple_list_item,
                this);
        listView.setAdapter(adapter);
    }

    @Override
    protected void onBackButtonClick() {
        finish();
    }

    @Override
    protected void onSearchingButtonClick() {
        if(!checkAndRequestPermissions()){
            return;
        }
        startDiscovery();
    }

    private void startDiscovery(){
        if(!MainActivity.bluetoothAdapter.isEnabled()){
            Intent enableBtIntent = new Intent(BluetoothAdapter.ACTION_REQUEST_ENABLE);
            startActivityForResult(enableBtIntent, REQUEST_ENABLE_BT);
            return;
        }

        MainActivity.bluetoothAdapter.startDiscovery();
        searchingButton.setEnabled(false);
    }

    @Override
    protected void onFineLocationPermissionResult(boolean granted) {
        if(granted){
            startDiscovery();
        }
    }

    @Override
    protected void onBluetoothMessageSuccess(String bluetoothMessage) {
        DialogInterface.OnClickListener dialogClickListener = (dialog, which) -> {
            if(which == DialogInterface.BUTTON_NEUTRAL){
                onBackButtonClick();
            }
        };

        String message;
        if(debtEntries.size() == 1){
            message = "Eintrag wurde erfolgreich verschickt!";
        } else {
            message = "Einträge wurden erfolgreich verschickt!";
        }

        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        AlertDialog dialog = builder.setMessage(message)
                .setNeutralButton("Ok", dialogClickListener)
                .create();
        dialog.setOnCancelListener(dialog1 -> {
            finish();
        });
        dialog.show();
    }

    protected void onBluetoothMessageFailure(){
        DialogInterface.OnClickListener dialogClickListener = (dialog, which) -> {
            if(which == DialogInterface.BUTTON_NEUTRAL){
                dialog.dismiss();
                startDiscovery();
            }
        };

        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        AlertDialog dialog =  builder.setMessage("Verbindung konnte nicht hergestellt werden!")
                .setNeutralButton("Ok", dialogClickListener)
                .create();
        dialog.setOnCancelListener(dialog1 -> {
            startDiscovery();
        });
        dialog.show();
    }

    @Override
    public void onDeviceSelected(BluetoothDevice bluetoothDevice) {
        String name = bluetoothDevice.getName();
        if(name == null){
            name = bluetoothDevice.getAddress();
        }

        DialogInterface.OnClickListener dialogClickListener = (dialog, which) -> {
            if(which == DialogInterface.BUTTON_POSITIVE){
                startConnectThread(bluetoothDevice);
            }
        };

        String dialogMessage = "Willst du ";
        if(debtEntries.size() == 1){
            dialogMessage += "den Schuldeneintrag " + debtEntries.get(0).reason;
        } else {
            dialogMessage += "alle Schuldeneinträge von " + debtEntries.get(0).name;
        }
        dialogMessage += " mit " + name + " teilen?";

        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        builder.setMessage(dialogMessage)
                .setPositiveButton("Ja", dialogClickListener)
                .setNegativeButton("Nein", dialogClickListener)
                .show();
    }

    private void startConnectThread(BluetoothDevice bluetoothDevice) {
        String ownName = nameEntry.getText().toString();
        if(ownName.equals("")){
            ownName = "Unbekannt";
        }

        for(DebtEntry debtEntry: debtEntries){
            debtEntry.name = nameEntry.getText().toString();
        }

        bluetoothConnectThread = new BluetoothConnectThread(bluetoothDevice,
                convertDebtEntriesToJSON(debtEntries),
                this);
        bluetoothConnectThread.start();
    }

    private String convertDebtEntriesToJSON(ArrayList<DebtEntry> debtEntries){
        JSONArray jsonArray = new JSONArray();
        for(DebtEntry debtEntry: debtEntries){
            jsonArray.put(debtEntry.toJSON());
        }
        return jsonArray.toString();
    }

    @Override
    protected void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);

        if(requestCode == REQUEST_ENABLE_BT){
            if(resultCode == Activity.RESULT_OK){
                startDiscovery();
            }
        }
    }
}