package defpackage;

import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes.dex */
public final class nw<T> extends AtomicBoolean implements uu2<T> {

    @dza
    public final uy2<T> a;

    /* JADX WARN: Multi-variable type inference failed */
    public nw(@dza uy2<? super T> uy2Var) {
        super(false);
        this.a = uy2Var;
    }

    @Override // defpackage.uu2
    public void accept(T t) {
        if (compareAndSet(false, true)) {
            uy2<T> uy2Var = this.a;
            lpd.a aVar = lpd.b;
            uy2Var.resumeWith(lpd.m3125constructorimpl(t));
        }
    }

    @Override // java.util.concurrent.atomic.AtomicBoolean
    @dza
    public String toString() {
        return "ContinuationConsumer(resultAccepted = " + get() + ')';
    }
}
