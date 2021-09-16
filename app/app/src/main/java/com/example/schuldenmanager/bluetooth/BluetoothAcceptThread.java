package com.example.schuldenmanager.bluetooth;

import android.bluetooth.BluetoothServerSocket;
import android.bluetooth.BluetoothSocket;
import android.util.Log;

import com.example.schuldenmanager.MainActivity;

import java.io.IOException;
import java.util.UUID;

public class BluetoothAcceptThread extends Thread{

    private final BluetoothServerSocket mmServerSocket;
    public final String BLUETOOTH_ID_NAME = "SCHULDENMANAGER";
    public final UUID BLUETOOTH_UUID = UUID.fromString("1584510a-acc1-4705-8f88-9189f9391f16");

    public BluetoothAcceptThread() {
        // Use a temporary object that is later assigned to mmServerSocket
        // because mmServerSocket is final.
        BluetoothServerSocket tmp = null;
        try {
            // MY_UUID is the app's UUID string, also used by the client code.
            tmp = MainActivity.bluetoothAdapter.listenUsingRfcommWithServiceRecord(BLUETOOTH_ID_NAME, BLUETOOTH_UUID);
        } catch (IOException e) {
            Log.e("BluetoothAcceptThread", "Socket's listen() method failed", e);
        }
        mmServerSocket = tmp;
    }

    public void run() {
        BluetoothSocket socket = null;
        // Keep listening until exception occurs or a socket is returned.
        while (true) {
            try {
                socket = mmServerSocket.accept();
            } catch (IOException e) {
                Log.e("BluetoothAcceptThread", "Socket's accept() method failed", e);
                break;
            }

            if (socket != null) {
                // A connection was accepted. Perform work associated with
                // the connection in a separate thread.
                // manageMyConnectedSocket(socket);
                Log.d("BluetoothAcceptThread", "Found device!");
                try {
                    mmServerSocket.close();
                } catch (IOException e) {
                    e.printStackTrace();
                }
                break;
            }
        }
    }

    // Closes the connect socket and causes the thread to finish.
    public void cancel() {
        try {
            mmServerSocket.close();
        } catch (IOException e) {
            Log.e("BluetoothAcceptThread", "Could not close the connect socket", e);
        }
    }
}
