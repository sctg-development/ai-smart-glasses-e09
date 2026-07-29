package defpackage;

/* JADX INFO: loaded from: classes7.dex */
public final class zre extends xtc<short[]> {

    @dza
    public final short[] d;

    public zre(int i) {
        super(i);
        this.d = new short[i];
    }

    public final void add(short s) {
        short[] sArr = this.d;
        int iA = a();
        b(iA + 1);
        sArr[iA] = s;
    }

    @Override // defpackage.xtc
    /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
    public int getSize(@dza short[] sArr) {
        t08.checkNotNullParameter(sArr, "<this>");
        return sArr.length;
    }

    @dza
    public final short[] toArray() {
        return d(this.d, new short[c()]);
    }
}
