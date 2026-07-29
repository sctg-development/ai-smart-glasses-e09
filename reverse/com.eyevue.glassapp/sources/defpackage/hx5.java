package defpackage;

import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes6.dex */
public final class hx5<T> extends vw5<T> {
    public final or2<? extends T> b;
    public final int c;
    public final tu2<? super o84> d;
    public final AtomicInteger e = new AtomicInteger();

    public hx5(or2<? extends T> source, int numberOfSubscribers, tu2<? super o84> connection) {
        this.b = source;
        this.c = numberOfSubscribers;
        this.d = connection;
    }

    @Override // defpackage.vw5
    public void subscribeActual(oof<? super T> child) {
        this.b.subscribe((oof<? super Object>) child);
        if (this.e.incrementAndGet() == this.c) {
            this.b.connect(this.d);
        }
    }
}
