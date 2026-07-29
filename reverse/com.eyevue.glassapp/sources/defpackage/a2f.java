package defpackage;

import android.bluetooth.BluetoothGatt;
import android.os.DeadObjectException;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes5.dex */
public abstract class a2f<T> extends n5d<T> {
    public final BluetoothGatt a;
    public final vwd b;
    public final j31 c;
    public final lcg d;

    public a2f(BluetoothGatt bluetoothGatt, vwd vwdVar, j31 j31Var, lcg lcgVar) {
        this.a = bluetoothGatt;
        this.b = vwdVar;
        this.c = j31Var;
        this.d = lcgVar;
    }

    @Override // defpackage.n5d
    public final void a(s7b<T> s7bVar, o5d o5dVar) {
        p5d p5dVar = new p5d(s7bVar, o5dVar);
        oxe<T> oxeVarC = c(this.b);
        lcg lcgVar = this.d;
        long j = lcgVar.a;
        TimeUnit timeUnit = lcgVar.b;
        e6e e6eVar = lcgVar.c;
        oxeVarC.timeout(j, timeUnit, e6eVar, e(this.a, this.b, e6eVar)).toObservable().subscribe(p5dVar);
        if (d(this.a)) {
            return;
        }
        p5dVar.cancel();
        p5dVar.onError(new f31(this.a, this.c));
    }

    @Override // defpackage.n5d
    public d31 b(DeadObjectException deadObjectException) {
        return new c31(deadObjectException, this.a.getDevice().getAddress(), -1);
    }

    public abstract oxe<T> c(vwd vwdVar);

    public abstract boolean d(BluetoothGatt bluetoothGatt);

    public oxe<T> e(BluetoothGatt bluetoothGatt, vwd vwdVar, e6e e6eVar) {
        return oxe.error(new e31(this.a, this.c));
    }

    public String toString() {
        return h69.commonMacMessage(this.a);
    }
}
