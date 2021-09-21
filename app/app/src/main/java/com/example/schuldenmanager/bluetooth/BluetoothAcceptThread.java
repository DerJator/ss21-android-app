package com.example.schuldenmanager.bluetooth;

import android.bluetooth.BluetoothServerSocket;
import android.bluetooth.BluetoothSocket;
import android.util.Log;

import com.example.schuldenmanager.MainActivity;
import com.example.schuldenmanager.database.DebtEntry;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.UUID;

public class BluetoothAcceptThread extends Thread{

    private final BluetoothServerSocket mmServerSocket;
    private AbstractDialogActivity dialogActivity;
    public static final String BLUETOOTH_ID_NAME = "SCHULDENMANAGER";
    public static final UUID BLUETOOTH_UUID = UUID.fromString("1584510a-acc1-4705-8f88-9189f9391f17");
    public static final String END_TOKEN = "<<<<END_TOKEN>>>>";


    public BluetoothAcceptThread(AbstractDialogActivity dialogActivity) {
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
        this.dialogActivity = dialogActivity;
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

                receiveData(socket);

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

    private void receiveData(BluetoothSocket socket){
        InputStream inputStream = null;

        Log.d("AcceptThread", "Start receiving...");

        try{
            inputStream = socket.getInputStream();

            ByteArrayOutputStream result = new ByteArrayOutputStream();
            byte[] buffer = new byte[1024];

            for(int length; (length = inputStream.read(buffer)) != -1;) {
                Log.d("AcceptThread", "fertisch");
                result.write(buffer, 0, length);
                Log.d("AcceptThread", result.toString());
                if (result.toString().contains(END_TOKEN)) break;
            }

            Log.d("AcceptThread", "fertisch");
            MainActivity.dataManager.add(DebtEntry.fromJSON(result.toString("UTF-8")));
            Log.d("AcceptThread", "fertisch");

        } catch (IOException e) {
            e.printStackTrace();
            return;
        }
        Log.d("AcceptThread", "fertisch");
        try {
            socket.close();
        } catch (IOException e) {
            e.printStackTrace();
        }
        Log.d("AcceptThread", "FInished");
        dialogActivity.onBluetoothMessageSuccess();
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
