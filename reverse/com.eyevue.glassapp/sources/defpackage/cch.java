package defpackage;

import defpackage.wy;

/* JADX INFO: loaded from: classes.dex */
@ddf(parameters = 0)
public final class cch<V extends wy> implements vbh<V> {
    public static final int e = 8;

    @dza
    public final ybh<V> a;

    @dza
    public final rjd b;
    public final long c;
    public final long d;

    public /* synthetic */ cch(ybh ybhVar, rjd rjdVar, long j, oo3 oo3Var) {
        this(ybhVar, rjdVar, j);
    }

    private final long repetitionPlayTimeNanos(long j) {
        long j2 = this.d;
        if (j + j2 <= 0) {
            return 0L;
        }
        long j3 = j + j2;
        long j4 = this.c;
        long j5 = j3 / j4;
        return (this.b == rjd.Restart || j5 % ((long) 2) == 0) ? j3 - (j5 * j4) : ((j5 + 1) * j4) - j3;
    }

    private final V repetitionStartVelocity(long j, V v, V v2, V v3) {
        long j2 = this.d;
        long j3 = j + j2;
        long j4 = this.c;
        return j3 > j4 ? this.a.getVelocityFromNanos(j4 - j2, v, v3, v2) : v2;
    }

    @Override // defpackage.vbh
    public long getDurationNanos(@dza V v, @dza V v2, @dza V v3) {
        return Long.MAX_VALUE;
    }

    public final long getDurationNanos$animation_core_release() {
        return this.c;
    }

    @Override // defpackage.vbh
    @dza
    public V getValueFromNanos(long j, @dza V v, @dza V v2, @dza V v3) {
        return this.a.getValueFromNanos(repetitionPlayTimeNanos(j), v, v2, repetitionStartVelocity(j, v, v3, v2));
    }

    @Override // defpackage.vbh
    @dza
    public V getVelocityFromNanos(long j, @dza V v, @dza V v2, @dza V v3) {
        return this.a.getVelocityFromNanos(repetitionPlayTimeNanos(j), v, v2, repetitionStartVelocity(j, v, v3, v2));
    }

    @Override // defpackage.vbh
    public boolean isInfinite() {
        return true;
    }

    private cch(ybh<V> ybhVar, rjd rjdVar, long j) {
        this.a = ybhVar;
        this.b = rjdVar;
        this.c = ((long) (ybhVar.getDelayMillis() + ybhVar.getDurationMillis())) * 1000000;
        this.d = j * 1000000;
    }

    public /* synthetic */ cch(ybh ybhVar, rjd rjdVar, long j, int i, oo3 oo3Var) {
        this(ybhVar, (i & 2) != 0 ? rjd.Restart : rjdVar, (i & 4) != 0 ? nef.m3408constructorimpl$default(0, 0, 2, null) : j, (oo3) null);
    }

    public /* synthetic */ cch(ybh ybhVar, rjd rjdVar, int i, oo3 oo3Var) {
        this(ybhVar, (i & 2) != 0 ? rjd.Restart : rjdVar);
    }

    @qz3(level = uz3.HIDDEN, message = "This method has been deprecated in favor of the constructor that accepts start offset.")
    public /* synthetic */ cch(ybh ybhVar, rjd rjdVar) {
        this(ybhVar, rjdVar, nef.m3408constructorimpl$default(0, 0, 2, null), (oo3) null);
    }
}
