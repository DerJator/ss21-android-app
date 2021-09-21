package com.example.schuldenmanager.bluetooth;

import androidx.appcompat.app.AppCompatActivity;

import android.app.Activity;
import android.bluetooth.BluetoothAdapter;
import android.content.Intent;
import android.graphics.Color;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;

import com.example.schuldenmanager.MainActivity;
import com.example.schuldenmanager.R;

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
    protected void onBluetoothMessageSuccess() {
        onBackButtonClick();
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