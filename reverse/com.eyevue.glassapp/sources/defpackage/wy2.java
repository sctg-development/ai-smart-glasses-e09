package defpackage;

import java.util.concurrent.CompletionException;
import java.util.function.BiFunction;

/* JADX INFO: loaded from: classes7.dex */
public final class wy2<T> implements BiFunction<T, Throwable, u1h> {

    @cb8
    @k1b
    public volatile uy2<? super T> cont;

    public wy2(@k1b uy2<? super T> uy2Var) {
        this.cont = uy2Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.util.function.BiFunction
    public /* bridge */ /* synthetic */ u1h apply(Object obj, Throwable th) {
        apply2(obj, th);
        return u1h.a;
    }

    /* JADX INFO: renamed from: apply, reason: avoid collision after fix types in other method */
    public void apply2(@k1b T t, @k1b Throwable th) {
        Throwable cause;
        uy2<? super T> uy2Var = this.cont;
        if (uy2Var == null) {
            return;
        }
        if (th == null) {
            lpd.a aVar = lpd.b;
            uy2Var.resumeWith(lpd.m3125constructorimpl(t));
            return;
        }
        CompletionException completionException = th instanceof CompletionException ? (CompletionException) th : null;
        if (completionException != null && (cause = completionException.getCause()) != null) {
            th = cause;
        }
        lpd.a aVar2 = lpd.b;
        uy2Var.resumeWith(lpd.m3125constructorimpl(opd.createFailure(th)));
    }
}
