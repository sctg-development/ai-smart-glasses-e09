package defpackage;

/* JADX INFO: loaded from: classes7.dex */
public final class zu7 extends xtc<int[]> {

    @dza
    public final int[] d;

    public zu7(int i) {
        super(i);
        this.d = new int[i];
    }

    public final void add(int i) {
        int[] iArr = this.d;
        int iA = a();
        b(iA + 1);
        iArr[iA] = i;
    }

    @Override // defpackage.xtc
    /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
    public int getSize(@dza int[] iArr) {
        t08.checkNotNullParameter(iArr, "<this>");
        return iArr.length;
    }

    @dza
    public final int[] toArray() {
        return d(this.d, new int[c()]);
    }
}
