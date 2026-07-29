package defpackage;

import java.util.concurrent.Future;

/* JADX INFO: loaded from: classes6.dex */
public final class s94 {
    private s94() {
        throw new IllegalStateException("No instances!");
    }

    @hya
    public static p84 disposed() {
        return vr4.INSTANCE;
    }

    @hya
    public static p84 empty() {
        return fromRunnable(ho6.b);
    }

    @hya
    public static p84 fromAction(@hya j8 j8Var) {
        d3b.requireNonNull(j8Var, "run is null");
        return new u8(j8Var);
    }

    @hya
    public static p84 fromFuture(@hya Future<?> future) {
        d3b.requireNonNull(future, "future is null");
        return fromFuture(future, true);
    }

    @hya
    public static p84 fromRunnable(@hya Runnable runnable) {
        d3b.requireNonNull(runnable, "run is null");
        return new cvd(runnable);
    }

    @hya
    public static p84 fromSubscription(@hya vof vofVar) {
        d3b.requireNonNull(vofVar, "subscription is null");
        return new apf(vofVar);
    }

    @hya
    public static p84 fromFuture(@hya Future<?> future, boolean z) {
        d3b.requireNonNull(future, "future is null");
        return new vo6(future, z);
    }
}
