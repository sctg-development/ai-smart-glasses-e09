package defpackage;

import java.util.concurrent.atomic.AtomicBoolean;
import java.util.function.Consumer;

/* JADX INFO: loaded from: classes.dex */
@smd(24)
public final class vy2<T> extends AtomicBoolean implements Consumer<T> {

    @dza
    public final uy2<T> a;

    /* JADX WARN: Multi-variable type inference failed */
    public vy2(@dza uy2<? super T> uy2Var) {
        super(false);
        this.a = uy2Var;
    }

    @Override // java.util.function.Consumer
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
