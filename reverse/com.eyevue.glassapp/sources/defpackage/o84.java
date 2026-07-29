package defpackage;

import java.util.Objects;
import java.util.concurrent.Future;

/* JADX INFO: loaded from: classes6.dex */
public interface o84 {
    @iya
    static o84 disposed() {
        return ur4.INSTANCE;
    }

    @iya
    static o84 empty() {
        return fromRunnable(io6.b);
    }

    @iya
    static o84 fromAction(@iya k8 action) {
        Objects.requireNonNull(action, "action is null");
        return new t8(action);
    }

    @iya
    static o84 fromAutoCloseable(@iya AutoCloseable autoCloseable) {
        Objects.requireNonNull(autoCloseable, "autoCloseable is null");
        return new yg0(autoCloseable);
    }

    @iya
    static o84 fromFuture(@iya Future<?> future) {
        Objects.requireNonNull(future, "future is null");
        return fromFuture(future, true);
    }

    @iya
    static o84 fromRunnable(@iya Runnable run) {
        Objects.requireNonNull(run, "run is null");
        return new bvd(run);
    }

    @iya
    static o84 fromSubscription(@iya vof subscription) {
        Objects.requireNonNull(subscription, "subscription is null");
        return new zof(subscription);
    }

    @iya
    static AutoCloseable toAutoCloseable(@iya final o84 disposable) {
        Objects.requireNonNull(disposable, "disposable is null");
        return new AutoCloseable() { // from class: n84
            @Override // java.lang.AutoCloseable
            public final void close() {
                this.a.dispose();
            }
        };
    }

    void dispose();

    boolean isDisposed();

    @iya
    static o84 fromFuture(@iya Future<?> future, boolean allowInterrupt) {
        Objects.requireNonNull(future, "future is null");
        return new uo6(future, allowInterrupt);
    }
}
