package defpackage;

import java.util.concurrent.CancellationException;
import java.util.concurrent.CompletableFuture;
import java.util.function.BiFunction;

/* JADX INFO: loaded from: classes7.dex */
public final class qg2<T> extends w0<T> implements BiFunction<T, Throwable, u1h> {

    @dza
    public final CompletableFuture<T> d;

    public qg2(@dza y03 y03Var, @dza CompletableFuture<T> completableFuture) {
        super(y03Var, true, true);
        this.d = completableFuture;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.util.function.BiFunction
    public /* bridge */ /* synthetic */ u1h apply(Object obj, Throwable th) {
        apply2(obj, th);
        return u1h.a;
    }

    @Override // defpackage.w0
    public void onCompleted(T t) {
        this.d.complete(t);
    }

    @Override // defpackage.w0
    public void p(@dza Throwable th, boolean z) {
        this.d.completeExceptionally(th);
    }

    /* JADX INFO: renamed from: apply, reason: avoid collision after fix types in other method */
    public void apply2(@k1b T t, @k1b Throwable th) {
        s68.a.cancel$default((s68) this, (CancellationException) null, 1, (Object) null);
    }
}
