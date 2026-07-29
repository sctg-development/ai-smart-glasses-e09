package defpackage;

import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes6.dex */
public final class p4b<T> extends c4b<T> {
    public final qr2<? extends T> a;
    public final int b;
    public final tu2<? super o84> c;
    public final AtomicInteger d = new AtomicInteger();

    public p4b(qr2<? extends T> source, int numberOfObservers, tu2<? super o84> connection) {
        this.a = source;
        this.b = numberOfObservers;
        this.c = connection;
    }

    @Override // defpackage.c4b
    public void subscribeActual(wgb<? super T> child) {
        this.a.subscribe((wgb<? super Object>) child);
        if (this.d.incrementAndGet() == this.b) {
            this.a.connect(this.c);
        }
    }
}
