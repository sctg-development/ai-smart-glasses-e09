package defpackage;

import java.util.Objects;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes6.dex */
public abstract class qr2<T> extends c4b<T> {
    @iya
    @zv1
    @o6e("none")
    public c4b<T> autoConnect() {
        return autoConnect(1);
    }

    @iya
    @o6e("none")
    public final o84 connect() {
        xq2 xq2Var = new xq2();
        connect(xq2Var);
        return xq2Var.a;
    }

    @o6e("none")
    public abstract void connect(@iya tu2<? super o84> connection);

    @iya
    @zv1
    @o6e("none")
    public c4b<T> refCount() {
        return dxd.onAssembly(new hcb(this));
    }

    @o6e("none")
    public abstract void reset();

    @zv1
    @o6e("none")
    @iya
    public c4b<T> autoConnect(int numberOfObservers) {
        return autoConnect(numberOfObservers, io6.emptyConsumer());
    }

    @zv1
    @o6e("none")
    @iya
    public final c4b<T> refCount(int observerCount) {
        return refCount(observerCount, 0L, TimeUnit.NANOSECONDS, u6e.trampoline());
    }

    @zv1
    @o6e("none")
    @iya
    public c4b<T> autoConnect(int numberOfObservers, @iya tu2<? super o84> connection) {
        Objects.requireNonNull(connection, "connection is null");
        if (numberOfObservers <= 0) {
            connect(connection);
            return dxd.onAssembly((qr2) this);
        }
        return dxd.onAssembly(new p4b(this, numberOfObservers, connection));
    }

    @zv1
    @o6e("io.reactivex:computation")
    @iya
    public final c4b<T> refCount(long timeout, @iya TimeUnit unit) {
        return refCount(1, timeout, unit, u6e.computation());
    }

    @zv1
    @o6e("custom")
    @iya
    public final c4b<T> refCount(long timeout, @iya TimeUnit unit, @iya e6e scheduler) {
        return refCount(1, timeout, unit, scheduler);
    }

    @zv1
    @o6e("io.reactivex:computation")
    @iya
    public final c4b<T> refCount(int observerCount, long timeout, @iya TimeUnit unit) {
        return refCount(observerCount, timeout, unit, u6e.computation());
    }

    @zv1
    @o6e("custom")
    @iya
    public final c4b<T> refCount(int observerCount, long timeout, @iya TimeUnit unit, @iya e6e scheduler) {
        e3b.verifyPositive(observerCount, "observerCount");
        Objects.requireNonNull(unit, "unit is null");
        Objects.requireNonNull(scheduler, "scheduler is null");
        return dxd.onAssembly(new hcb(this, observerCount, timeout, unit, scheduler));
    }
}
