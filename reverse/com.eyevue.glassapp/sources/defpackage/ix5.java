package defpackage;

import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes6.dex */
public final class ix5<T> extends ww5<T> {
    public final pr2<? extends T> b;
    public final int c;
    public final su2<? super p84> d;
    public final AtomicInteger e = new AtomicInteger();

    public ix5(pr2<? extends T> pr2Var, int i, su2<? super p84> su2Var) {
        this.b = pr2Var;
        this.c = i;
        this.d = su2Var;
    }

    @Override // defpackage.ww5
    public void subscribeActual(oof<? super T> oofVar) {
        this.b.subscribe((oof<? super Object>) oofVar);
        if (this.e.incrementAndGet() == this.c) {
            this.b.connect(this.d);
        }
    }
}
