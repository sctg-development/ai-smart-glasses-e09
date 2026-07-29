package defpackage;

import android.bluetooth.BluetoothDevice;

/* JADX INFO: loaded from: classes5.dex */
public interface nwd {
    c4b<jwd> establishConnection(boolean z);

    c4b<jwd> establishConnection(boolean z, @kya jcg jcgVar);

    BluetoothDevice getBluetoothDevice();

    jwd.d getConnectionState();

    String getMacAddress();

    @l1b
    String getName();

    c4b<jwd.d> observeConnectionStateChanges();
}
