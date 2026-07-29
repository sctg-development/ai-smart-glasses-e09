package defpackage;

import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes3.dex */
@f4h
public abstract class aq0 implements mz9 {
    public final long b;
    public final long c;
    public long d;

    public aq0(long j, long j2) {
        this.b = j;
        this.c = j2;
        reset();
    }

    public final void a() {
        long j = this.d;
        if (j < this.b || j > this.c) {
            throw new NoSuchElementException();
        }
    }

    public final long b() {
        return this.d;
    }

    @Override // defpackage.mz9
    public boolean isEnded() {
        return this.d > this.c;
    }

    @Override // defpackage.mz9
    public boolean next() {
        this.d++;
        return !isEnded();
    }

    @Override // defpackage.mz9
    public void reset() {
        this.d = this.b - 1;
    }
}
