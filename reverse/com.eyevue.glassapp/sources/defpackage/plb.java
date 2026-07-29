package defpackage;

import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes5.dex */
public final class plb {
    public final AtomicInteger a = new AtomicInteger();
    public final AtomicInteger b = new AtomicInteger();

    public int getDroppedOnDemandExceptions() {
        return this.b.get();
    }

    public int getRecordedOnDemandExceptions() {
        return this.a.get();
    }

    public void incrementDroppedOnDemandExceptions() {
        this.b.getAndIncrement();
    }

    public void incrementRecordedOnDemandExceptions() {
        this.a.getAndIncrement();
    }

    public void resetDroppedOnDemandExceptions() {
        this.b.set(0);
    }
}
