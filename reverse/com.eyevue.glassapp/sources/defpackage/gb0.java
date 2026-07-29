package defpackage;

import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes3.dex */
public final class gb0 {

    @dza
    public final AtomicInteger a;

    public gb0(int i) {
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

    public /* synthetic */ gb0(int i, int i2, oo3 oo3Var) {
        this((i2 & 1) != 0 ? 0 : i);
    }
}
