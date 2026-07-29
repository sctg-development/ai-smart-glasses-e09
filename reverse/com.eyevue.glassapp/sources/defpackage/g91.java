package defpackage;

/* JADX INFO: loaded from: classes7.dex */
public final class g91 extends xtc<boolean[]> {

    @dza
    public final boolean[] d;

    public g91(int i) {
        super(i);
        this.d = new boolean[i];
    }

    public final void add(boolean z) {
        boolean[] zArr = this.d;
        int iA = a();
        b(iA + 1);
        zArr[iA] = z;
    }

    @Override // defpackage.xtc
    /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
    public int getSize(@dza boolean[] zArr) {
        t08.checkNotNullParameter(zArr, "<this>");
        return zArr.length;
    }

    @dza
    public final boolean[] toArray() {
        return d(this.d, new boolean[c()]);
    }
}
