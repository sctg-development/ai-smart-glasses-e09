package defpackage;

import android.bluetooth.BluetoothGatt;
import java.util.concurrent.Callable;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes5.dex */
public class qle extends a2f<uwd> {
    public final BluetoothGatt e;
    public final i69 f;

    public qle(vwd vwdVar, BluetoothGatt bluetoothGatt, i69 i69Var, lcg lcgVar) {
        super(bluetoothGatt, vwdVar, j31.c, lcgVar);
        this.e = bluetoothGatt;
        this.f = i69Var;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$getCallback$0(uwd uwdVar) throws Throwable {
        this.f.log(uwdVar, this.e.getDevice());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ uwd lambda$timeoutFallbackProcedure$1(BluetoothGatt bluetoothGatt) throws Exception {
        return new uwd(bluetoothGatt.getServices());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ oxe lambda$timeoutFallbackProcedure$2(final BluetoothGatt bluetoothGatt, Long l) throws Throwable {
        return oxe.fromCallable(new Callable() { // from class: nle
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return qle.lambda$timeoutFallbackProcedure$1(bluetoothGatt);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ n2f lambda$timeoutFallbackProcedure$3(final BluetoothGatt bluetoothGatt, e6e e6eVar) throws Throwable {
        return bluetoothGatt.getServices().size() == 0 ? oxe.error(new e31(bluetoothGatt, j31.c)) : oxe.timer(5L, TimeUnit.SECONDS, e6eVar).flatMap(new im6() { // from class: mle
            @Override // defpackage.im6
            public final Object apply(Object obj) {
                return qle.lambda$timeoutFallbackProcedure$2(bluetoothGatt, (Long) obj);
            }
        });
    }

    @Override // defpackage.a2f
    public oxe<uwd> c(vwd vwdVar) {
        return vwdVar.getOnServicesDiscovered().firstOrError().doOnSuccess(new tu2() { // from class: ole
            @Override // defpackage.tu2
            public final void accept(Object obj) throws Throwable {
                this.a.lambda$getCallback$0((uwd) obj);
            }
        });
    }

    @Override // defpackage.a2f
    public boolean d(BluetoothGatt bluetoothGatt) {
        return bluetoothGatt.discoverServices();
    }

    @Override // defpackage.a2f
    @kya
    public oxe<uwd> e(final BluetoothGatt bluetoothGatt, vwd vwdVar, final e6e e6eVar) {
        return oxe.defer(new sqf() { // from class: ple
            @Override // defpackage.sqf
            public final Object get() {
                return qle.lambda$timeoutFallbackProcedure$3(bluetoothGatt, e6eVar);
            }
        });
    }

    @Override // defpackage.a2f
    public String toString() {
        return "ServiceDiscoveryOperation{" + super.toString() + '}';
    }
}
