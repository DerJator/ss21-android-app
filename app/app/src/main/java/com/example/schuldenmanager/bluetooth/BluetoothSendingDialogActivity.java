package com.example.schuldenmanager.bluetooth;

import androidx.appcompat.app.AppCompatActivity;

import android.app.Activity;
import android.bluetooth.BluetoothAdapter;
import android.bluetooth.BluetoothDevice;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.ListView;

import com.example.schuldenmanager.MainActivity;
import com.example.schuldenmanager.R;

public class BluetoothSendingDialogActivity extends AbstractDialogActivity implements BluetoothDeviceListAdapter.DeviceListener {

    public static final String SEND_DEBT_CODE = "SEND_DEBT_CODE";

    private BluetoothDeviceListAdapter adapter;
    private String debtEntryJSON;
    private BluetoothConnectThread bluetoothConnectThread;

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
        Bundle bundle = getIntent().getExtras();
        if(bundle != null){
            debtEntryJSON = bundle.getString(SEND_DEBT_CODE);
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
    protected void onBluetoothMessageSuccess() {
        onBackButtonClick();
    }

    @Override
    public void onDeviceSelected(BluetoothDevice bluetoothDevice) {
        Log.d("DeviceClicked", bluetoothDevice.getName() + bluetoothDevice.getAddress());
        BluetoothConnectThread connectThread = new BluetoothConnectThread(bluetoothDevice, debtEntryJSON, this);
        connectThread.start();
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