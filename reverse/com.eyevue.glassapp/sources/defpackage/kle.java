package defpackage;

import android.bluetooth.BluetoothGatt;
import android.bluetooth.BluetoothGattService;
import java.util.List;
import java.util.concurrent.Callable;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes5.dex */
@ks2
public class kle {
    public final ds2 a;
    public final BluetoothGatt b;
    public final opb c;
    public oxe<uwd> d;
    public final fof<lcg> e = oy0.create().toSerialized();
    public boolean f = false;

    public class a implements tu2<o84> {
        public final /* synthetic */ long a;
        public final /* synthetic */ TimeUnit b;

        public a(long j, TimeUnit timeUnit) {
            this.a = j;
            this.b = timeUnit;
        }

        @Override // defpackage.tu2
        public void accept(o84 o84Var) {
            kle.this.e.onNext(new lcg(this.a, this.b, u6e.computation()));
        }
    }

    public class b implements k8 {
        public b() {
        }

        @Override // defpackage.k8
        public void run() {
            kle.this.f = true;
        }
    }

    public class c implements k8 {
        public c() {
        }

        @Override // defpackage.k8
        public void run() {
            kle.this.b();
        }
    }

    public class d implements im6<List<BluetoothGattService>, uwd> {
        @Override // defpackage.im6
        public uwd apply(List<BluetoothGattService> list) {
            return new uwd(list);
        }
    }

    public class e implements tqc<List<BluetoothGattService>> {
        public e() {
        }

        @Override // defpackage.tqc
        public boolean test(List<BluetoothGattService> list) {
            return list.size() > 0;
        }
    }

    public class f implements Callable<List<BluetoothGattService>> {
        public f() {
        }

        @Override // java.util.concurrent.Callable
        public List<BluetoothGattService> call() {
            return kle.this.b.getServices();
        }
    }

    public class g implements im6<lcg, oxe<uwd>> {
        public g() {
        }

        @Override // defpackage.im6
        public oxe<uwd> apply(lcg lcgVar) {
            return kle.this.a.queue(kle.this.c.provideServiceDiscoveryOperation(lcgVar.a, lcgVar.b)).firstOrError();
        }
    }

    @jp7
    public kle(ds2 ds2Var, BluetoothGatt bluetoothGatt, opb opbVar) {
        this.a = ds2Var;
        this.b = bluetoothGatt;
        this.c = opbVar;
        b();
    }

    private fr9<List<BluetoothGattService>> getListOfServicesFromGatt() {
        return oxe.fromCallable(new f()).filter(new e());
    }

    @kya
    private oxe<lcg> getTimeoutConfiguration() {
        return this.e.firstOrError();
    }

    @kya
    private im6<lcg, oxe<uwd>> scheduleActualDiscoveryWithTimeout() {
        return new g();
    }

    @kya
    private static im6<List<BluetoothGattService>, uwd> wrapIntoRxBleDeviceServices() {
        return new d();
    }

    public oxe<uwd> a(long j, TimeUnit timeUnit) {
        return this.f ? this.d : this.d.doOnSubscribe(new a(j, timeUnit));
    }

    public void b() {
        this.f = false;
        this.d = getListOfServicesFromGatt().map(wrapIntoRxBleDeviceServices()).switchIfEmpty((n2f<? extends R>) getTimeoutConfiguration().flatMap(scheduleActualDiscoveryWithTimeout())).doOnSuccess(io6.actionConsumer(new b())).doOnError(io6.actionConsumer(new c())).cache();
    }
}
