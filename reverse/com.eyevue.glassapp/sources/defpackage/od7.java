package defpackage;

import android.bluetooth.BluetoothDevice;

/* JADX INFO: loaded from: classes5.dex */
public interface od7 {
    void configure(s71 s71Var);

    s71 getBluetoothOption();

    dyf getDeviceInfo(BluetoothDevice bluetoothDevice);

    BluetoothDevice getTargetDevice();

    void registerOnRcspCallback(jnb jnbVar);

    void release();

    <T extends sb2<? extends ar0, ? extends nc2>> void sendCommandAsync(BluetoothDevice bluetoothDevice, T t, int i, vb2<T> vb2Var);

    <T extends sb2<? extends ar0, ? extends nc2>> void sendCommandResponse(BluetoothDevice bluetoothDevice, T t, vb2<T> vb2Var);

    void unregisterOnRcspCallback(jnb jnbVar);
}
