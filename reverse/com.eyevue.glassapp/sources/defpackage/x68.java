package defpackage;

import java.util.concurrent.CancellationException;
import java.util.concurrent.Future;

/* JADX INFO: loaded from: classes7.dex */
public final class x68 {
    @dza
    /* JADX INFO: renamed from: Job, reason: collision with other method in class */
    public static final tg2 m5171Job(@k1b s68 s68Var) {
        return z68.m5606Job(s68Var);
    }

    @k1b
    public static final Object cancelAndJoin(@dza s68 s68Var, @dza uy2<? super u1h> uy2Var) {
        return z68.cancelAndJoin(s68Var, uy2Var);
    }

    @qz3(level = uz3.WARNING, message = "This function does not do what its name implies: it will not cancel the future if just cancel() was called.", replaceWith = @bkd(expression = "this.invokeOnCancellation { future.cancel(false) }", imports = {}))
    public static final void cancelFutureOnCancellation(@dza ko1<?> ko1Var, @dza Future<?> future) {
        y68.cancelFutureOnCancellation(ko1Var, future);
    }

    @dza
    public static final b94 disposeOnCompletion(@dza s68 s68Var, @dza b94 b94Var) {
        return z68.disposeOnCompletion(s68Var, b94Var);
    }

    public static final void ensureActive(@dza y03 y03Var) {
        z68.ensureActive(y03Var);
    }

    @dza
    public static final s68 getJob(@dza y03 y03Var) {
        return z68.getJob(y03Var);
    }

    @dza
    public static final b94 invokeOnCompletion(@dza s68 s68Var, boolean z, @dza a78 a78Var) {
        return z68.invokeOnCompletion(s68Var, z, a78Var);
    }

    public static final boolean isActive(@dza y03 y03Var) {
        return z68.isActive(y03Var);
    }

    public static final void cancel(@dza y03 y03Var, @k1b CancellationException cancellationException) {
        z68.cancel(y03Var, cancellationException);
    }

    public static final void ensureActive(@dza s68 s68Var) {
        z68.ensureActive(s68Var);
    }

    public static final void cancel(@dza s68 s68Var, @dza String str, @k1b Throwable th) {
        z68.cancel(s68Var, str, th);
    }

    public static final void cancelChildren(@dza y03 y03Var, @k1b CancellationException cancellationException) {
        z68.cancelChildren(y03Var, cancellationException);
    }

    public static final void cancelChildren(@dza s68 s68Var, @k1b CancellationException cancellationException) {
        z68.cancelChildren(s68Var, cancellationException);
    }
}
