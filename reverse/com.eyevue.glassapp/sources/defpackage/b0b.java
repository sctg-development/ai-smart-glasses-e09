package defpackage;

import android.bluetooth.BluetoothGatt;

/* JADX INFO: loaded from: classes5.dex */
@h8e("com.polidea.rxandroidble3.internal.connection.ConnectionScope")
@m2d({"bleshadow.javax.inject.Named"})
@ee3
public final class b0b implements ld5<a0b> {
    public final c0d<byte[]> a;
    public final c0d<byte[]> b;
    public final c0d<byte[]> c;
    public final c0d<BluetoothGatt> d;
    public final c0d<vwd> e;
    public final c0d<r04> f;

    public b0b(c0d<byte[]> c0dVar, c0d<byte[]> c0dVar2, c0d<byte[]> c0dVar3, c0d<BluetoothGatt> c0dVar4, c0d<vwd> c0dVar5, c0d<r04> c0dVar6) {
        this.a = c0dVar;
        this.b = c0dVar2;
        this.c = c0dVar3;
        this.d = c0dVar4;
        this.e = c0dVar5;
        this.f = c0dVar6;
    }

    public static b0b create(c0d<byte[]> c0dVar, c0d<byte[]> c0dVar2, c0d<byte[]> c0dVar3, c0d<BluetoothGatt> c0dVar4, c0d<vwd> c0dVar5, c0d<r04> c0dVar6) {
        return new b0b(c0dVar, c0dVar2, c0dVar3, c0dVar4, c0dVar5, c0dVar6);
    }

    public static a0b newInstance(byte[] bArr, byte[] bArr2, byte[] bArr3, BluetoothGatt bluetoothGatt, vwd vwdVar, Object obj) {
        return new a0b(bArr, bArr2, bArr3, bluetoothGatt, vwdVar, (r04) obj);
    }

    @Override // defpackage.c0d
    public a0b get() {
        return newInstance(this.a.get(), this.b.get(), this.c.get(), this.d.get(), this.e.get(), this.f.get());
    }
}
