package defpackage;

import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes6.dex */
public abstract class pr2<T> extends ww5<T> {
    /* JADX WARN: Multi-variable type inference failed */
    private pr2<T> onRefCount() {
        if (!(this instanceof f56)) {
            return this;
        }
        f56 f56Var = (f56) this;
        return exd.onAssembly((pr2) new e56(f56Var.publishSource(), f56Var.publishBufferSize()));
    }

    @hya
    public ww5<T> autoConnect() {
        return autoConnect(1);
    }

    public final p84 connect() {
        yq2 yq2Var = new yq2();
        connect(yq2Var);
        return yq2Var.a;
    }

    public abstract void connect(@hya su2<? super p84> su2Var);

    @fn0(zm0.PASS_THROUGH)
    @p6e("none")
    @yv1
    @hya
    public ww5<T> refCount() {
        return exd.onAssembly(new u56(onRefCount()));
    }

    @hya
    public ww5<T> autoConnect(int i) {
        return autoConnect(i, ho6.emptyConsumer());
    }

    @yv1
    @fn0(zm0.PASS_THROUGH)
    @p6e("none")
    public final ww5<T> refCount(int i) {
        return refCount(i, 0L, TimeUnit.NANOSECONDS, v6e.trampoline());
    }

    @hya
    public ww5<T> autoConnect(int i, @hya su2<? super p84> su2Var) {
        if (i <= 0) {
            connect(su2Var);
            return exd.onAssembly((pr2) this);
        }
        return exd.onAssembly(new ix5(this, i, su2Var));
    }

    @yv1
    @fn0(zm0.PASS_THROUGH)
    @p6e("io.reactivex:computation")
    public final ww5<T> refCount(long j, TimeUnit timeUnit) {
        return refCount(1, j, timeUnit, v6e.computation());
    }

    @yv1
    @fn0(zm0.PASS_THROUGH)
    @p6e("custom")
    public final ww5<T> refCount(long j, TimeUnit timeUnit, d6e d6eVar) {
        return refCount(1, j, timeUnit, d6eVar);
    }

    @yv1
    @fn0(zm0.PASS_THROUGH)
    @p6e("io.reactivex:computation")
    public final ww5<T> refCount(int i, long j, TimeUnit timeUnit) {
        return refCount(i, j, timeUnit, v6e.computation());
    }

    @yv1
    @fn0(zm0.PASS_THROUGH)
    @p6e("custom")
    public final ww5<T> refCount(int i, long j, TimeUnit timeUnit, d6e d6eVar) {
        d3b.verifyPositive(i, "subscriberCount");
        d3b.requireNonNull(timeUnit, "unit is null");
        d3b.requireNonNull(d6eVar, "scheduler is null");
        return exd.onAssembly(new u56(onRefCount(), i, j, timeUnit, d6eVar));
    }
}
