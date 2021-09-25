package com.example.schuldenmanager.bluetooth;

import android.Manifest;
import android.app.Activity;
import android.content.Context;
import android.content.SharedPreferences;
import android.content.pm.PackageManager;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.core.content.ContextCompat;

import com.example.schuldenmanager.MainActivity;
import com.example.schuldenmanager.R;

public abstract class AbstractDialogActivity extends Activity {

    public final static int REQUEST_ENABLE_BT = 816370075;
    public final static int REQUEST_FINE_LOCATION = 234983724;
    public final static int REQUEST_BT_DISCOVERABLE = 1;

    protected Button backButton, searchingButton;
    protected EditText nameEntry;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        getWindow().setBackgroundDrawable(new ColorDrawable(android.graphics.Color.TRANSPARENT));
        setContentView(R.layout.bluetooth_receive_dialog);
        initUI();
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        saveUsername();
    }

    protected void initUI(){
        TextView deviceNameView = findViewById(R.id.name_of_device_inserter);
        deviceNameView.setText(MainActivity.bluetoothAdapter.getName());
        initNameEntry();
        initButtons();
    }

    private void initButtons(){
        backButton = findViewById(R.id.go_back_button);
        searchingButton = findViewById(R.id.bluetooth_searching_button);
        backButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                onBackButtonClick();
            }
        });
        searchingButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                onSearchingButtonClick();
            }
        });
    }

    private void initNameEntry(){
        nameEntry = findViewById(R.id.your_name_textedit);
        SharedPreferences sharedPref = getSharedPreferences("UserName", Context.MODE_PRIVATE);
        nameEntry.setText(sharedPref.getString("UserName", ""));
    }

    private void saveUsername(){
        SharedPreferences sharedPref = getSharedPreferences("UserName", Context.MODE_PRIVATE);
        SharedPreferences.Editor editor = sharedPref.edit();
        editor.putString("UserName", nameEntry.getText().toString());
        editor.apply();
    }

    protected boolean checkAndRequestPermissions(){
        if (ContextCompat.checkSelfPermission(
                this, Manifest.permission.ACCESS_FINE_LOCATION) ==
                PackageManager.PERMISSION_GRANTED){
            return true;
        }
        requestPermissions(new String[] {Manifest.permission.ACCESS_FINE_LOCATION},
                REQUEST_FINE_LOCATION);
        return false;
    }

    @Override
    public void onRequestPermissionsResult(int requestCode, @NonNull String[] permissions, @NonNull int[] grantResults) {
        super.onRequestPermissionsResult(requestCode, permissions, grantResults);

        if (requestCode == REQUEST_FINE_LOCATION){
            onFineLocationPermissionResult(grantResults.length > 0 && grantResults[0] == PackageManager.PERMISSION_GRANTED);
        }
    }

    protected abstract void onBackButtonClick();
    protected abstract void onSearchingButtonClick();
    protected abstract void onFineLocationPermissionResult(boolean granted);
    protected abstract void onBluetoothMessageSuccess(String bluetoothMessage, String NameOfOtherDevice);
}
