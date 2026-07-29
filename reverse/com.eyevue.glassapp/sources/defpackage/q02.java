package defpackage;

import android.bluetooth.BluetoothAdapter;

/* JADX INFO: loaded from: classes5.dex */
@m2d
@ee3
@h8e
public final class q02 implements ld5<BluetoothAdapter> {

    public static final class a {
        public static final q02 a = new q02();

        private a() {
        }
    }

    public static q02 create() {
        return a.a;
    }

    @l1b
    public static BluetoothAdapter provideBluetoothAdapter() {
        return p02.d.f();
    }

    @Override // defpackage.c0d
    @l1b
    public BluetoothAdapter get() {
        return provideBluetoothAdapter();
    }
}
