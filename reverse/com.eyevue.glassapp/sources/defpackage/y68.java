package defpackage;

import java.util.concurrent.Future;

/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class y68 {
    @qz3(level = uz3.WARNING, message = "This function does not do what its name implies: it will not cancel the future if just cancel() was called.", replaceWith = @bkd(expression = "this.invokeOnCancellation { future.cancel(false) }", imports = {}))
    public static final void cancelFutureOnCancellation(@dza ko1<?> ko1Var, @dza Future<?> future) {
        oo1.invokeOnCancellation(ko1Var, new x0d(future));
    }
}
