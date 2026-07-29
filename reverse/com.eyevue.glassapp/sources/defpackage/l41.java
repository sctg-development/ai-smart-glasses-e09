package defpackage;

import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: loaded from: classes5.dex */
public class l41 {

    @nu7(from = 0)
    public final long a;

    @nu7(from = 0)
    public final long b;
    public final AtomicLong c;

    public l41(long j, long j2) {
        this(j, j2, 0L);
    }

    public l41 copy() {
        return new l41(this.a, this.b, this.c.get());
    }

    public long getContentLength() {
        return this.b;
    }

    public long getCurrentOffset() {
        return this.c.get();
    }

    public long getRangeLeft() {
        return this.a + this.c.get();
    }

    public long getRangeRight() {
        return (this.a + this.b) - 1;
    }

    public long getStartOffset() {
        return this.a;
    }

    public void increaseCurrentOffset(@nu7(from = 1) long j) {
        this.c.addAndGet(j);
    }

    public void resetBlock() {
        this.c.set(0L);
    }

    public String toString() {
        return "[" + this.a + ", " + getRangeRight() + ")-current:" + this.c;
    }

    public l41(long j, long j2, @nu7(from = 0) long j3) {
        if (j < 0 || ((j2 < 0 && j2 != -1) || j3 < 0)) {
            throw new IllegalArgumentException();
        }
        this.a = j;
        this.b = j2;
        this.c = new AtomicLong(j3);
    }
}
