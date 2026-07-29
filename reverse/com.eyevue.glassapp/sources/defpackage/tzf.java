package defpackage;

import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: loaded from: classes4.dex */
public class tzf implements t22 {
    public final AtomicLong a;

    public tzf(long j) {
        this.a = new AtomicLong(j);
    }

    public void advance(long j) {
        if (j < 0) {
            throw new IllegalArgumentException("cannot advance time backwards.");
        }
        this.a.addAndGet(j);
    }

    @Override // defpackage.t22
    public long getTime() {
        return this.a.get();
    }

    public void tick() {
        advance(1L);
    }
}
