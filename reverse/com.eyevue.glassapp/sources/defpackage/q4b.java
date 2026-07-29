package defpackage;

import io.reactivex.Observable;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes6.dex */
public final class q4b<T> extends Observable<T> {
    public final rr2<? extends T> a;
    public final int b;
    public final su2<? super p84> c;
    public final AtomicInteger d = new AtomicInteger();

    public q4b(rr2<? extends T> rr2Var, int i, su2<? super p84> su2Var) {
        this.a = rr2Var;
        this.b = i;
        this.c = su2Var;
    }

    @Override // io.reactivex.Observable
    public void subscribeActual(vgb<? super T> vgbVar) {
        this.a.subscribe((vgb<? super Object>) vgbVar);
        if (this.d.incrementAndGet() == this.b) {
            this.a.connect(this.c);
        }
    }
}
