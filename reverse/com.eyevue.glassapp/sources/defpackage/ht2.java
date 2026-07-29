package defpackage;

import android.bluetooth.BluetoothGatt;
import java.util.Iterator;
import java.util.Objects;
import java.util.Set;
import java.util.concurrent.Callable;

/* JADX INFO: loaded from: classes5.dex */
public class ht2 implements ct2 {
    public final v12 a;
    public final tr2.a b;
    public final e6e c;

    @jp7
    public ht2(v12 v12Var, tr2.a aVar, @esa(p02.g.d) e6e e6eVar) {
        this.a = v12Var;
        this.b = aVar;
        this.c = e6eVar;
    }

    public static c4b<jwd> e(tr2 tr2Var) {
        return tr2Var.gattCallback().observeDisconnect();
    }

    public static c4b<jwd> f(final tr2 tr2Var) {
        Objects.requireNonNull(tr2Var);
        return c4b.fromCallable(new Callable() { // from class: et2
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return tr2Var.rxBleConnection();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$prepareConnection$0(Set set, o84 o84Var) throws Throwable {
        Iterator it = set.iterator();
        while (it.hasNext()) {
            ((ss2) it.next()).onConnectionSubscribed();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$prepareConnection$1(Set set) throws Throwable {
        Iterator it = set.iterator();
        while (it.hasNext()) {
            ((ss2) it.next()).onConnectionUnsubscribed();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ deb lambda$prepareConnection$2(ls2 ls2Var) throws Throwable {
        tr2 tr2VarBuild = this.b.autoConnect(ls2Var.a).suppressOperationChecks(ls2Var.b).operationTimeout(ls2Var.c).build();
        final Set<ss2> setConnectionSubscriptionWatchers = tr2VarBuild.connectionSubscriptionWatchers();
        return f(tr2VarBuild).mergeWith(e(tr2VarBuild)).delaySubscription(d(tr2VarBuild)).doOnSubscribe(new tu2() { // from class: ft2
            @Override // defpackage.tu2
            public final void accept(Object obj) throws Throwable {
                ht2.lambda$prepareConnection$0(setConnectionSubscriptionWatchers, (o84) obj);
            }
        }).doFinally(new k8() { // from class: gt2
            @Override // defpackage.k8
            public final void run() throws Throwable {
                ht2.lambda$prepareConnection$1(setConnectionSubscriptionWatchers);
            }
        }).subscribeOn(this.c).unsubscribeOn(this.c);
    }

    public c4b<BluetoothGatt> d(tr2 tr2Var) {
        return this.a.queue(tr2Var.connectOperation());
    }

    @Override // defpackage.ct2
    public c4b<jwd> prepareConnection(final ls2 ls2Var) {
        return c4b.defer(new sqf() { // from class: dt2
            @Override // defpackage.sqf
            public final Object get() {
                return this.a.lambda$prepareConnection$2(ls2Var);
            }
        });
    }
}
