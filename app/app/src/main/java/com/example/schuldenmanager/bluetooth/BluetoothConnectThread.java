package com.example.schuldenmanager.bluetooth;

import android.bluetooth.BluetoothDevice;
import android.bluetooth.BluetoothSocket;
import android.util.Log;

import com.example.schuldenmanager.MainActivity;

import java.io.IOException;
import java.io.OutputStream;
import java.nio.charset.StandardCharsets;

public class BluetoothConnectThread extends Thread {
    private final BluetoothSocket mmSocket;
    private final BluetoothDevice mmDevice;

    private String dataToSend;
    private BluetoothSendingDialogActivity dialogActivity;

    public BluetoothConnectThread(BluetoothDevice device, String dataToSend, BluetoothSendingDialogActivity dialogActivity) {
        // Use a temporary object that is later assigned to mmSocket
        // because mmSocket is final.
        BluetoothSocket tmp = null;
        mmDevice = device;
        this.dataToSend = dataToSend;
        this.dialogActivity = dialogActivity;

        Log.d("ConnectThread", "He");

        try {
            // Get a BluetoothSocket to connect with the given BluetoothDevice.
            // MY_UUID is the app's UUID string, also used in the server code.
            tmp = device.createRfcommSocketToServiceRecord(BluetoothAcceptThread.BLUETOOTH_UUID);
        } catch (IOException e) {
            Log.e("ConnectThread", "Socket's create() method failed", e);
        }
        Log.d("ConnectThread", "He");
        mmSocket = tmp;
        Log.d("ConnectThread", "He");
    }

    public void run() {
        // Cancel discovery because it otherwise slows down the connection.
        MainActivity.bluetoothAdapter.cancelDiscovery();
        Log.d("ConnectThread", "He");
        try {
            // Connect to the remote device through the socket. This call blocks
            // until it succeeds or throws an exception.
            mmSocket.connect();
        } catch (IOException connectException) {
            // Unable to connect; close the socket and return.
            Log.d("ConnectThread", "Hem");
            try {
                mmSocket.close();
            } catch (IOException closeException) {
                Log.e("ConnectThread", "Could not close the client socket", closeException);
            }
            Log.d("ConnectThread", "Hem");
            dialogActivity.runOnUiThread(() -> {
                dialogActivity.onBluetoothMessageFailure();
            });
            return;
        }

        // The connection attempt succeeded. Perform work associated with
        // the connection in a separate thread.
        Log.d("ConnectThread", "He");
        sendData();
    }

    private void sendData(){
        OutputStream outputStream = null;
        Log.d("ConnectThread", "Sending data..");
        try {
            outputStream = mmSocket.getOutputStream();
        } catch (IOException e) {
            Log.e("ConnectThread", "Error occurred when creating output stream", e);
        }

        if (outputStream == null) return;

        if(dataToSend.contains(BluetoothAcceptThread.END_TOKEN)){
            Log.d("AcceptThread", "Msg contains END_TOKEN!");
            return;
        }

        try {
            outputStream.write(dataToSend.getBytes(StandardCharsets.UTF_8));
            sleep(300);
            outputStream.write(BluetoothAcceptThread.END_TOKEN.getBytes(StandardCharsets.UTF_8));
        } catch (IOException | InterruptedException e){
            e.printStackTrace();
        }

        Log.d("ConnectThread", "Data sent successfully");
        dialogActivity.runOnUiThread(() -> {
            dialogActivity.onBluetoothMessageSuccess(dataToSend);
        });
    }

    // Closes the client socket and causes the thread to finish.
    public void cancel() {
        try {
            mmSocket.close();
        } catch (IOException e) {
            Log.e("ConnectThread", "Could not close the client socket", e);
        }
    }
}

