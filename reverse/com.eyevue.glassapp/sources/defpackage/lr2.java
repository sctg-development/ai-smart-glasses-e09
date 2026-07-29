package defpackage;

import android.bluetooth.BluetoothDevice;
import android.bluetooth.BluetoothGatt;
import android.os.DeadObjectException;
import java.util.concurrent.Callable;

/* JADX INFO: loaded from: classes5.dex */
public class lr2 extends n5d<BluetoothGatt> {
    public final BluetoothDevice a;
    public final t21 b;
    public final vwd c;
    public final l71 d;
    public final lcg e;
    public final boolean f;
    public final qs2 m;

    public class a implements k8 {
        public final /* synthetic */ o5d a;

        public a(o5d o5dVar) {
            this.a = o5dVar;
        }

        @Override // defpackage.k8
        public void run() {
            this.a.release();
        }
    }

    public class b implements e3f<BluetoothGatt, BluetoothGatt> {
        public b() {
        }

        @Override // defpackage.e3f
        public n2f<BluetoothGatt> apply(oxe<BluetoothGatt> oxeVar) {
            lr2 lr2Var = lr2.this;
            if (lr2Var.f) {
                return oxeVar;
            }
            lcg lcgVar = lr2Var.e;
            return oxeVar.timeout(lcgVar.a, lcgVar.b, lcgVar.c, lr2Var.d());
        }
    }

    public class c implements Callable<BluetoothGatt> {
        public c() {
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // java.util.concurrent.Callable
        public BluetoothGatt call() {
            throw new e31(lr2.this.d.getBluetoothGatt(), j31.b);
        }
    }

    public class d implements q1f<BluetoothGatt> {

        public class a implements tqc<jwd.d> {
            public a() {
            }

            @Override // defpackage.tqc
            public boolean test(jwd.d dVar) {
                return dVar == jwd.d.CONNECTED;
            }
        }

        public d() {
        }

        @Override // defpackage.q1f
        public void subscribe(mze<BluetoothGatt> mzeVar) {
            mzeVar.setDisposable((n94) lr2.this.c().delaySubscription(lr2.this.c.getOnConnectionStateChange().filter(new a())).mergeWith(lr2.this.c.observeDisconnect().firstOrError()).firstOrError().subscribeWith(r94.disposableSingleObserverFromEmitter(mzeVar)));
            lr2.this.m.onConnectionStateChange(jwd.d.CONNECTING);
            lr2 lr2Var = lr2.this;
            lr2.this.d.updateBluetoothGatt(lr2Var.b.connectGatt(lr2Var.a, lr2Var.f, lr2Var.c.getBluetoothGattCallback()));
        }
    }

    public class e implements Callable<BluetoothGatt> {
        public e() {
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // java.util.concurrent.Callable
        public BluetoothGatt call() {
            lr2.this.m.onConnectionStateChange(jwd.d.CONNECTED);
            return lr2.this.d.getBluetoothGatt();
        }
    }

    @jp7
    public lr2(BluetoothDevice bluetoothDevice, t21 t21Var, vwd vwdVar, l71 l71Var, @esa(v14.d) lcg lcgVar, @esa(tr2.b.a) boolean z, qs2 qs2Var) {
        this.a = bluetoothDevice;
        this.b = t21Var;
        this.c = vwdVar;
        this.d = l71Var;
        this.e = lcgVar;
        this.f = z;
        this.m = qs2Var;
    }

    @kya
    private oxe<BluetoothGatt> getConnectedBluetoothGatt() {
        return oxe.create(new d());
    }

    private e3f<BluetoothGatt, BluetoothGatt> wrapWithTimeoutWhenNotAutoconnecting() {
        return new b();
    }

    @Override // defpackage.n5d
    public void a(s7b<BluetoothGatt> s7bVar, o5d o5dVar) {
        s7bVar.setDisposable((n94) getConnectedBluetoothGatt().compose(wrapWithTimeoutWhenNotAutoconnecting()).doFinally(new a(o5dVar)).subscribeWith(r94.disposableSingleObserverFromEmitter(s7bVar)));
        if (this.f) {
            o5dVar.release();
        }
    }

    @Override // defpackage.n5d
    public d31 b(DeadObjectException deadObjectException) {
        return new c31(deadObjectException, this.a.getAddress(), -1);
    }

    public oxe<BluetoothGatt> c() {
        return oxe.fromCallable(new e());
    }

    @kya
    public oxe<BluetoothGatt> d() {
        return oxe.fromCallable(new c());
    }

    public String toString() {
        return "ConnectOperation{" + h69.commonMacMessage(this.a.getAddress()) + ", autoConnect=" + this.f + '}';
    }
}
