package defpackage;

/* JADX INFO: loaded from: classes3.dex */
@f4h
public final class wt2 implements vcg {
    public final float a;
    public final double b;
    public final int c;
    public final long d;
    public final long e;
    public int f;

    public wt2(@nu7(from = 1) long j, @it5(from = 0.0d, fromInclusive = false) float f) {
        this(0L, j, f);
    }

    private long getTimestampUsAfter(int i) {
        long jRound = this.d + Math.round(this.b * ((double) i));
        r80.checkState(jRound >= 0);
        return jRound;
    }

    @Override // defpackage.vcg
    public long getLastTimestampUs() {
        int i = this.c;
        return i == 0 ? ij1.b : getTimestampUsAfter(i - 1);
    }

    @Override // defpackage.vcg
    public boolean hasNext() {
        return this.f < this.c;
    }

    @Override // defpackage.vcg
    public long next() {
        r80.checkState(hasNext());
        int i = this.f;
        this.f = i + 1;
        return getTimestampUsAfter(i);
    }

    public wt2(@nu7(from = 0) long j, @nu7(from = 1) long j2, @it5(from = 0.0d, fromInclusive = false) float f) {
        boolean z = false;
        r80.checkArgument(j2 > 0);
        r80.checkArgument(f > 0.0f);
        if (0 <= j && j < j2) {
            z = true;
        }
        r80.checkArgument(z);
        this.d = j;
        this.e = j2;
        this.a = f;
        this.c = Math.max(Math.round(((j2 - j) / 1000000.0f) * f), 1);
        this.b = 1000000.0f / f;
    }

    @Override // defpackage.vcg
    public wt2 copyOf() {
        return new wt2(this.d, this.e, this.a);
    }
}
