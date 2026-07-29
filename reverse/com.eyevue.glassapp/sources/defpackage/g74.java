package defpackage;

import android.bluetooth.BluetoothGatt;
import android.bluetooth.BluetoothManager;
import android.os.DeadObjectException;

/* JADX INFO: loaded from: classes5.dex */
public class g74 extends n5d<Void> {
    public final vwd a;
    public final l71 b;
    public final String c;
    public final BluetoothManager d;
    public final e6e e;
    public final lcg f;
    public final qs2 m;

    public class a implements l1f<BluetoothGatt> {
        public final /* synthetic */ s7b a;
        public final /* synthetic */ o5d b;

        public a(s7b s7bVar, o5d o5dVar) {
            this.a = s7bVar;
            this.b = o5dVar;
        }

        @Override // defpackage.l1f
        public void onError(Throwable th) {
            zwd.w(th, "Disconnect operation has been executed but finished with an error - considering disconnected.", new Object[0]);
            g74.this.c(this.a, this.b);
        }

        @Override // defpackage.l1f
        public void onSubscribe(o84 o84Var) {
        }

        @Override // defpackage.l1f
        public void onSuccess(BluetoothGatt bluetoothGatt) {
            bluetoothGatt.close();
            g74.this.c(this.a, this.b);
        }
    }

    public static class b extends oxe<BluetoothGatt> {
        public final BluetoothGatt a;
        public final vwd b;
        public final e6e c;

        public class a implements im6<jwd.d, BluetoothGatt> {
            public a() {
            }

            @Override // defpackage.im6
            public BluetoothGatt apply(jwd.d dVar) {
                return b.this.a;
            }
        }

        /* JADX INFO: renamed from: g74$b$b, reason: collision with other inner class name */
        public class C0371b implements tqc<jwd.d> {
            public C0371b() {
            }

            @Override // defpackage.tqc
            public boolean test(jwd.d dVar) {
                return dVar == jwd.d.DISCONNECTED;
            }
        }

        public class c implements Runnable {
            public c() {
            }

            @Override // java.lang.Runnable
            public void run() {
                b.this.a.disconnect();
            }
        }

        public b(BluetoothGatt bluetoothGatt, vwd vwdVar, e6e e6eVar) {
            this.a = bluetoothGatt;
            this.b = vwdVar;
            this.c = e6eVar;
        }

        @Override // defpackage.oxe
        public void subscribeActual(l1f<? super BluetoothGatt> l1fVar) {
            this.b.getOnConnectionStateChange().filter(new C0371b()).firstOrError().map(new a()).subscribe(l1fVar);
            this.c.createWorker().schedule(new c());
        }
    }

    @jp7
    public g74(vwd vwdVar, l71 l71Var, @esa(v14.a) String str, BluetoothManager bluetoothManager, @esa(p02.g.c) e6e e6eVar, @esa(v14.c) lcg lcgVar, qs2 qs2Var) {
        this.a = vwdVar;
        this.b = l71Var;
        this.c = str;
        this.d = bluetoothManager;
        this.e = e6eVar;
        this.f = lcgVar;
        this.m = qs2Var;
    }

    private oxe<BluetoothGatt> disconnect(BluetoothGatt bluetoothGatt) {
        b bVar = new b(bluetoothGatt, this.a, this.e);
        lcg lcgVar = this.f;
        return bVar.timeout(lcgVar.a, lcgVar.b, lcgVar.c, oxe.just(bluetoothGatt));
    }

    private oxe<BluetoothGatt> disconnectIfRequired(BluetoothGatt bluetoothGatt) {
        return isDisconnected(bluetoothGatt) ? oxe.just(bluetoothGatt) : disconnect(bluetoothGatt);
    }

    private boolean isDisconnected(BluetoothGatt bluetoothGatt) {
        return this.d.getConnectionState(bluetoothGatt.getDevice(), 7) == 0;
    }

    @Override // defpackage.n5d
    public void a(s7b<Void> s7bVar, o5d o5dVar) {
        this.m.onConnectionStateChange(jwd.d.DISCONNECTING);
        BluetoothGatt bluetoothGatt = this.b.getBluetoothGatt();
        if (bluetoothGatt != null) {
            disconnectIfRequired(bluetoothGatt).observeOn(this.e).subscribe(new a(s7bVar, o5dVar));
        } else {
            zwd.w("Disconnect operation has been executed but GATT instance was null - considering disconnected.", new Object[0]);
            c(s7bVar, o5dVar);
        }
    }

    @Override // defpackage.n5d
    public d31 b(DeadObjectException deadObjectException) {
        return new c31(deadObjectException, this.c, -1);
    }

    @fpd({fpd.a.SUBCLASSES})
    public void c(jq4<Void> jq4Var, o5d o5dVar) {
        this.m.onConnectionStateChange(jwd.d.DISCONNECTED);
        o5dVar.release();
        jq4Var.onComplete();
    }

    public String toString() {
        return "DisconnectOperation{" + h69.commonMacMessage(this.c) + '}';
    }
}
