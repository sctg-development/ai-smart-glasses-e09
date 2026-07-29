package defpackage;

/* JADX INFO: loaded from: classes.dex */
@bk7
public final class lef<T> implements my<T> {

    @dza
    public final my<T> a;
    public final long b;

    public lef(@dza my<T> myVar, long j) {
        this.a = myVar;
        this.b = j;
    }

    public boolean equals(@k1b Object obj) {
        if (!(obj instanceof lef)) {
            return false;
        }
        lef lefVar = (lef) obj;
        return lefVar.b == this.b && t08.areEqual(lefVar.a, this.a);
    }

    @dza
    public final my<T> getAnimationSpec() {
        return this.a;
    }

    public final long getStartDelayNanos() {
        return this.b;
    }

    public int hashCode() {
        return (this.a.hashCode() * 31) + Long.hashCode(this.b);
    }

    @Override // defpackage.my
    @dza
    public <V extends wy> vbh<V> vectorize(@dza wtg<T, V> wtgVar) {
        return new mef(this.a.vectorize(wtgVar), this.b);
    }
}
