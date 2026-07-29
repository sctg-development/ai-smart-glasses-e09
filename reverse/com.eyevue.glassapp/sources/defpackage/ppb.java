package defpackage;

import android.bluetooth.BluetoothGatt;
import android.bluetooth.BluetoothGattCharacteristic;
import android.bluetooth.BluetoothGattDescriptor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes5.dex */
public class ppb implements opb {
    public final vwd a;
    public final BluetoothGatt b;
    public final i69 c;
    public final lcg d;
    public final e6e e;
    public final e6e f;
    public final c0d<t8d> g;

    @jp7
    public ppb(vwd vwdVar, BluetoothGatt bluetoothGatt, i69 i69Var, @esa("operation-timeout") lcg lcgVar, @esa(p02.g.c) e6e e6eVar, @esa(p02.g.b) e6e e6eVar2, c0d<t8d> c0dVar) {
        this.a = vwdVar;
        this.b = bluetoothGatt;
        this.c = i69Var;
        this.d = lcgVar;
        this.e = e6eVar;
        this.f = e6eVar2;
        this.g = c0dVar;
    }

    @Override // defpackage.opb
    @smd(21)
    public is2 provideConnectionPriorityChangeOperation(int i, long j, TimeUnit timeUnit) {
        return new is2(this.a, this.b, this.d, i, new lcg(j, timeUnit, this.f));
    }

    @Override // defpackage.opb
    public iu1 provideLongWriteOperation(BluetoothGattCharacteristic bluetoothGattCharacteristic, jwd.e eVar, jwd.f fVar, i4c i4cVar, byte[] bArr) {
        return new iu1(this.b, this.a, this.e, this.d, bluetoothGattCharacteristic, i4cVar, eVar, fVar, bArr);
    }

    @Override // defpackage.opb
    @smd(21)
    public ila provideMtuChangeOperation(int i) {
        return new ila(this.a, this.b, this.d, i);
    }

    @Override // defpackage.opb
    public lu1 provideReadCharacteristic(BluetoothGattCharacteristic bluetoothGattCharacteristic) {
        return new lu1(this.a, this.b, this.d, bluetoothGattCharacteristic);
    }

    @Override // defpackage.opb
    public n04 provideReadDescriptor(BluetoothGattDescriptor bluetoothGattDescriptor) {
        return new n04(this.a, this.b, this.d, bluetoothGattDescriptor);
    }

    @Override // defpackage.opb
    public t8d provideRssiReadOperation() {
        return this.g.get();
    }

    @Override // defpackage.opb
    public qle provideServiceDiscoveryOperation(long j, TimeUnit timeUnit) {
        return new qle(this.a, this.b, this.c, new lcg(j, timeUnit, this.f));
    }

    @Override // defpackage.opb
    public mu1 provideWriteCharacteristic(BluetoothGattCharacteristic bluetoothGattCharacteristic, byte[] bArr) {
        return new mu1(this.a, this.b, this.d, bluetoothGattCharacteristic, bArr);
    }

    @Override // defpackage.opb
    public q04 provideWriteDescriptor(BluetoothGattDescriptor bluetoothGattDescriptor, byte[] bArr) {
        return new q04(this.a, this.b, this.d, 2, bluetoothGattDescriptor, bArr);
    }
}
