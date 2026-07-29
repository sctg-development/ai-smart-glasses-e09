package defpackage;

/* JADX INFO: loaded from: classes7.dex */
public final class eu1 extends xtc<char[]> {

    @dza
    public final char[] d;

    public eu1(int i) {
        super(i);
        this.d = new char[i];
    }

    public final void add(char c) {
        char[] cArr = this.d;
        int iA = a();
        b(iA + 1);
        cArr[iA] = c;
    }

    @Override // defpackage.xtc
    /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
    public int getSize(@dza char[] cArr) {
        t08.checkNotNullParameter(cArr, "<this>");
        return cArr.length;
    }

    @dza
    public final char[] toArray() {
        return d(this.d, new char[c()]);
    }
}
