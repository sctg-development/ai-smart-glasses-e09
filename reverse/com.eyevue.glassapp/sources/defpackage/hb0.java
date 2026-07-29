package defpackage;

import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes3.dex */
public final class hb0 {

    @dza
    public final AtomicInteger a;

    public hb0(int i) {
        this.a = new AtomicInteger(i);
    }

    public final int decrementAndGet() {
        return this.a.decrementAndGet();
    }

    public final int get() {
        return this.a.get();
    }

    public final int getAndIncrement() {
        return this.a.getAndIncrement();
    }

    public final int incrementAndGet() {
        return this.a.incrementAndGet();
    }
}
