package defpackage;

import defpackage.wy;

/* JADX INFO: loaded from: classes.dex */
@bk7
public final class mef<V extends wy> implements vbh<V> {

    @dza
    public final vbh<V> a;
    public final long b;

    public mef(@dza vbh<V> vbhVar, long j) {
        this.a = vbhVar;
        this.b = j;
    }

    public boolean equals(@k1b Object obj) {
        if (!(obj instanceof mef)) {
            return false;
        }
        mef mefVar = (mef) obj;
        return mefVar.b == this.b && t08.areEqual(mefVar.a, this.a);
    }

    @Override // defpackage.vbh
    public long getDurationNanos(@dza V v, @dza V v2, @dza V v3) {
        return this.a.getDurationNanos(v, v2, v3) + this.b;
    }

    public final long getStartDelayNanos() {
        return this.b;
    }

    @Override // defpackage.vbh
    @dza
    public V getValueFromNanos(long j, @dza V v, @dza V v2, @dza V v3) {
        long j2 = this.b;
        return j < j2 ? v : (V) this.a.getValueFromNanos(j - j2, v, v2, v3);
    }

    @dza
    public final vbh<V> getVectorizedAnimationSpec() {
        return this.a;
    }

    @Override // defpackage.vbh
    @dza
    public V getVelocityFromNanos(long j, @dza V v, @dza V v2, @dza V v3) {
        long j2 = this.b;
        return j < j2 ? v3 : (V) this.a.getVelocityFromNanos(j - j2, v, v2, v3);
    }

    public int hashCode() {
        return (this.a.hashCode() * 31) + Long.hashCode(this.b);
    }

    @Override // defpackage.vbh
    public boolean isInfinite() {
        return this.a.isInfinite();
    }
}
