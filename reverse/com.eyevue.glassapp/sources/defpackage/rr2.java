package defpackage;

import io.reactivex.Observable;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes6.dex */
public abstract class rr2<T> extends Observable<T> {
    /* JADX WARN: Multi-variable type inference failed */
    private rr2<T> onRefCount() {
        return this instanceof rbb ? exd.onAssembly((rr2) new qbb(((rbb) this).publishSource())) : this;
    }

    @hya
    public Observable<T> autoConnect() {
        return autoConnect(1);
    }

    public final p84 connect() {
        yq2 yq2Var = new yq2();
        connect(yq2Var);
        return yq2Var.a;
    }

    public abstract void connect(@hya su2<? super p84> su2Var);

    @yv1
    @p6e("none")
    @hya
    public Observable<T> refCount() {
        return exd.onAssembly(new gcb(onRefCount()));
    }

    @hya
    public Observable<T> autoConnect(int i) {
        return autoConnect(i, ho6.emptyConsumer());
    }

    @yv1
    @p6e("none")
    public final Observable<T> refCount(int i) {
        return refCount(i, 0L, TimeUnit.NANOSECONDS, v6e.trampoline());
    }

    @hya
    public Observable<T> autoConnect(int i, @hya su2<? super p84> su2Var) {
        if (i <= 0) {
            connect(su2Var);
            return exd.onAssembly((rr2) this);
        }
        return exd.onAssembly(new q4b(this, i, su2Var));
    }

    @yv1
    @p6e("io.reactivex:computation")
    public final Observable<T> refCount(long j, TimeUnit timeUnit) {
        return refCount(1, j, timeUnit, v6e.computation());
    }

    @yv1
    @p6e("custom")
    public final Observable<T> refCount(long j, TimeUnit timeUnit, d6e d6eVar) {
        return refCount(1, j, timeUnit, d6eVar);
    }

    @yv1
    @p6e("io.reactivex:computation")
    public final Observable<T> refCount(int i, long j, TimeUnit timeUnit) {
        return refCount(i, j, timeUnit, v6e.computation());
    }

    @yv1
    @p6e("custom")
    public final Observable<T> refCount(int i, long j, TimeUnit timeUnit, d6e d6eVar) {
        d3b.verifyPositive(i, "subscriberCount");
        d3b.requireNonNull(timeUnit, "unit is null");
        d3b.requireNonNull(d6eVar, "scheduler is null");
        return exd.onAssembly(new gcb(onRefCount(), i, j, timeUnit, d6eVar));
    }
}
