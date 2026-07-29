package defpackage;

import android.bluetooth.BluetoothGattDescriptor;

/* JADX INFO: loaded from: classes5.dex */
@ks2
public class r04 {
    public final ds2 a;
    public final opb b;

    @jp7
    public r04(ds2 ds2Var, opb opbVar) {
        this.a = ds2Var;
        this.b = opbVar;
    }

    public he2 a(BluetoothGattDescriptor bluetoothGattDescriptor, byte[] bArr) {
        return this.a.queue(this.b.provideWriteDescriptor(bluetoothGattDescriptor, bArr)).ignoreElements();
    }
}
