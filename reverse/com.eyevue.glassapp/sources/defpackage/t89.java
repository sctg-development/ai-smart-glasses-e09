package defpackage;

/* JADX INFO: loaded from: classes7.dex */
public final class t89 extends xtc<long[]> {

    @dza
    public final long[] d;

    public t89(int i) {
        super(i);
        this.d = new long[i];
    }

    public final void add(long j) {
        long[] jArr = this.d;
        int iA = a();
        b(iA + 1);
        jArr[iA] = j;
    }

    @Override // defpackage.xtc
    /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
    public int getSize(@dza long[] jArr) {
        t08.checkNotNullParameter(jArr, "<this>");
        return jArr.length;
    }

    @dza
    public final long[] toArray() {
        return d(this.d, new long[c()]);
    }
}
