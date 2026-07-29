package defpackage;

import defpackage.wy;

/* JADX INFO: loaded from: classes.dex */
@ddf(parameters = 0)
public final class gch<V extends wy> implements zbh<V> {
    public static final int f = 8;
    public final int a;

    @dza
    public final ybh<V> b;

    @dza
    public final rjd c;
    public final long d;
    public final long e;

    public /* synthetic */ gch(int i, ybh ybhVar, rjd rjdVar, long j, oo3 oo3Var) {
        this(i, ybhVar, rjdVar, j);
    }

    private final long repetitionPlayTimeNanos(long j) {
        long j2 = this.e;
        if (j + j2 <= 0) {
            return 0L;
        }
        long j3 = j + j2;
        long jMin = Math.min(j3 / this.d, ((long) this.a) - 1);
        return (this.c == rjd.Restart || jMin % ((long) 2) == 0) ? j3 - (jMin * this.d) : ((jMin + 1) * this.d) - j3;
    }

    private final V repetitionStartVelocity(long j, V v, V v2, V v3) {
        long j2 = this.e;
        long j3 = j + j2;
        long j4 = this.d;
        return j3 > j4 ? (V) getVelocityFromNanos(j4 - j2, v, v2, v3) : v2;
    }

    @Override // defpackage.vbh
    public long getDurationNanos(@dza V v, @dza V v2, @dza V v3) {
        return (((long) this.a) * this.d) - this.e;
    }

    public final long getDurationNanos$animation_core_release() {
        return this.d;
    }

    @Override // defpackage.vbh
    @dza
    public V getValueFromNanos(long j, @dza V v, @dza V v2, @dza V v3) {
        return this.b.getValueFromNanos(repetitionPlayTimeNanos(j), v, v2, repetitionStartVelocity(j, v, v3, v2));
    }

    @Override // defpackage.vbh
    @dza
    public V getVelocityFromNanos(long j, @dza V v, @dza V v2, @dza V v3) {
        return this.b.getVelocityFromNanos(repetitionPlayTimeNanos(j), v, v2, repetitionStartVelocity(j, v, v3, v2));
    }

    private gch(int i, ybh<V> ybhVar, rjd rjdVar, long j) {
        this.a = i;
        this.b = ybhVar;
        this.c = rjdVar;
        if (i < 1) {
            throw new IllegalArgumentException("Iterations count can't be less than 1");
        }
        this.d = ((long) (ybhVar.getDelayMillis() + ybhVar.getDurationMillis())) * 1000000;
        this.e = j * 1000000;
    }

    public /* synthetic */ gch(int i, ybh ybhVar, rjd rjdVar, long j, int i2, oo3 oo3Var) {
        this(i, ybhVar, (i2 & 4) != 0 ? rjd.Restart : rjdVar, (i2 & 8) != 0 ? nef.m3408constructorimpl$default(0, 0, 2, null) : j, (oo3) null);
    }

    public /* synthetic */ gch(int i, ybh ybhVar, rjd rjdVar, int i2, oo3 oo3Var) {
        this(i, ybhVar, (i2 & 4) != 0 ? rjd.Restart : rjdVar);
    }

    @qz3(level = uz3.HIDDEN, message = "This method has been deprecated in favor of the constructor that accepts start offset.")
    public /* synthetic */ gch(int i, ybh ybhVar, rjd rjdVar) {
        this(i, ybhVar, rjdVar, nef.m3408constructorimpl$default(0, 0, 2, null), (oo3) null);
    }
}
