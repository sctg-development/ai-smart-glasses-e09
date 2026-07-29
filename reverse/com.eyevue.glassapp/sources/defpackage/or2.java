package defpackage;

import java.util.Objects;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes6.dex */
public abstract class or2<T> extends vw5<T> {
    @zv1
    @o6e("none")
    @en0(ym0.PASS_THROUGH)
    @iya
    public vw5<T> autoConnect() {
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

    @zv1
    @o6e("none")
    @en0(ym0.PASS_THROUGH)
    @iya
    public vw5<T> refCount() {
        return dxd.onAssembly(new v56(this));
    }

    @o6e("none")
    public abstract void reset();

    @zv1
    @o6e("none")
    @en0(ym0.PASS_THROUGH)
    @iya
    public vw5<T> autoConnect(int numberOfSubscribers) {
        return autoConnect(numberOfSubscribers, io6.emptyConsumer());
    }

    @zv1
    @o6e("none")
    @en0(ym0.PASS_THROUGH)
    @iya
    public final vw5<T> refCount(int subscriberCount) {
        return refCount(subscriberCount, 0L, TimeUnit.NANOSECONDS, u6e.trampoline());
    }

    @zv1
    @o6e("none")
    @en0(ym0.PASS_THROUGH)
    @iya
    public vw5<T> autoConnect(int numberOfSubscribers, @iya tu2<? super o84> connection) {
        Objects.requireNonNull(connection, "connection is null");
        if (numberOfSubscribers <= 0) {
            connect(connection);
            return dxd.onAssembly((or2) this);
        }
        return dxd.onAssembly(new hx5(this, numberOfSubscribers, connection));
    }

    @zv1
    @o6e("io.reactivex:computation")
    @en0(ym0.PASS_THROUGH)
    @iya
    public final vw5<T> refCount(long timeout, @iya TimeUnit unit) {
        return refCount(1, timeout, unit, u6e.computation());
    }

    @zv1
    @o6e("custom")
    @en0(ym0.PASS_THROUGH)
    @iya
    public final vw5<T> refCount(long timeout, @iya TimeUnit unit, @iya e6e scheduler) {
        return refCount(1, timeout, unit, scheduler);
    }

    @zv1
    @o6e("io.reactivex:computation")
    @en0(ym0.PASS_THROUGH)
    @iya
    public final vw5<T> refCount(int subscriberCount, long timeout, @iya TimeUnit unit) {
        return refCount(subscriberCount, timeout, unit, u6e.computation());
    }

    @zv1
    @o6e("custom")
    @en0(ym0.PASS_THROUGH)
    @iya
    public final vw5<T> refCount(int subscriberCount, long timeout, @iya TimeUnit unit, @iya e6e scheduler) {
        e3b.verifyPositive(subscriberCount, "subscriberCount");
        Objects.requireNonNull(unit, "unit is null");
        Objects.requireNonNull(scheduler, "scheduler is null");
        return dxd.onAssembly(new v56(this, subscriberCount, timeout, unit, scheduler));
    }
}
