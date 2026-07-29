package com.eyevue.glassapp.bluetooth.ota.spp;

import android.bluetooth.BluetoothDevice;
import android.bluetooth.BluetoothSocket;
import android.content.Context;
import com.eyevue.glassapp.utils.AppUtil;
import defpackage.n48;
import java.io.IOException;
import java.io.InputStream;
import java.util.UUID;

/* JADX INFO: loaded from: classes4.dex */
public class ReceiveSppDataThread extends Thread {
    public static final int EXIT_REASON_IO_EXCEPTION = 2;
    public static final int EXIT_REASON_PARAM_ERROR = 1;
    public static final int EXIT_REASON_SUCCESS = 0;
    private static final String TAG = "ReceiveSppDataThread";
    private volatile boolean isRunning;
    private final int mBlockSize;
    private final BluetoothSocket mBluetoothSocket;
    private final BluetoothDevice mConnectedSppDev;
    private final Context mContext;
    private final OnRecvSppDataListener mOnRecvSppDataListener;
    private final UUID mSppUUID;

    public interface OnRecvSppDataListener {
        void onRecvSppData(long threadID, BluetoothDevice device, UUID sppUUID, byte[] data);

        void onThreadStart(long threadID);

        void onThreadStop(long threadID, int reason, BluetoothDevice device, UUID sppUUID);
    }

    public ReceiveSppDataThread(Context context, BluetoothDevice device, UUID sppUUID, BluetoothSocket socket, OnRecvSppDataListener listener) {
        this(context, device, sppUUID, socket, 4096, listener);
    }

    public BluetoothSocket getBluetoothSocket() {
        return this.mBluetoothSocket;
    }

    public UUID getSppUUID() {
        return this.mSppUUID;
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public void run() {
        InputStream inputStream;
        super.run();
        n48.i(TAG, "ReceiveDataThread start.");
        int i = 1;
        this.isRunning = true;
        OnRecvSppDataListener onRecvSppDataListener = this.mOnRecvSppDataListener;
        if (onRecvSppDataListener != null) {
            onRecvSppDataListener.onThreadStart(getId());
        }
        if (this.mConnectedSppDev != null && AppUtil.checkHasConnectPermission(this.mContext)) {
            byte[] bArr = new byte[this.mBlockSize];
            BluetoothSocket bluetoothSocket = this.mBluetoothSocket;
            if (bluetoothSocket != null) {
                try {
                    inputStream = bluetoothSocket.getInputStream();
                } catch (IOException e) {
                    e.printStackTrace();
                    inputStream = null;
                }
            } else {
                inputStream = null;
            }
            n48.i(TAG, "ReceiveDataThread isRunning : " + this.isRunning + ", mBluetoothSocket : " + this.mBluetoothSocket + ", inputStream : " + inputStream);
            while (this.isRunning && inputStream != null) {
                try {
                    int i2 = inputStream.read(bArr);
                    if (i2 <= 0) {
                        Thread.sleep(30L);
                    } else {
                        byte[] bArr2 = new byte[i2];
                        System.arraycopy(bArr, 0, bArr2, 0, i2);
                        OnRecvSppDataListener onRecvSppDataListener2 = this.mOnRecvSppDataListener;
                        if (onRecvSppDataListener2 != null) {
                            onRecvSppDataListener2.onRecvSppData(getId(), this.mConnectedSppDev, this.mSppUUID, bArr2);
                        }
                    }
                } catch (Exception e2) {
                    n48.e(TAG, "-ReceiveDataThread- have an exception : " + e2 + ", sppUUID = " + this.mSppUUID);
                    e2.printStackTrace();
                    i = 2;
                }
            }
            i = 0;
        }
        int i3 = i;
        this.isRunning = false;
        OnRecvSppDataListener onRecvSppDataListener3 = this.mOnRecvSppDataListener;
        if (onRecvSppDataListener3 != null) {
            onRecvSppDataListener3.onThreadStop(getId(), i3, this.mConnectedSppDev, this.mSppUUID);
        }
        n48.i(TAG, "ReceiveDataThread exit");
    }

    public void stopThread() {
        n48.e(TAG, "ReceiveDataThread stopThread.");
        this.isRunning = false;
    }

    public ReceiveSppDataThread(Context context, BluetoothDevice device, UUID sppUUID, BluetoothSocket socket, int blockSize, OnRecvSppDataListener listener) {
        super("ReceiveSppDataThread : " + device);
        this.mContext = context;
        this.mConnectedSppDev = device;
        this.mSppUUID = sppUUID;
        this.mBluetoothSocket = socket;
        this.mBlockSize = blockSize;
        this.mOnRecvSppDataListener = listener;
    }
}
