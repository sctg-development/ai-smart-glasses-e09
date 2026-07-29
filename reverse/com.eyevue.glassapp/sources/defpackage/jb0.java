package defpackage;

import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: loaded from: classes6.dex */
public final class jb0 implements q79 {
    public final AtomicLong a = new AtomicLong();

    @Override // defpackage.q79
    public void add(long j) {
        this.a.getAndAdd(j);
    }

    @Override // defpackage.q79
    public long value() {
        return this.a.get();
    }
}
