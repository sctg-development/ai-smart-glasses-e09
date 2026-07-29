package defpackage;

/* JADX INFO: loaded from: classes7.dex */
public final class ri1 extends xtc<byte[]> {

    @dza
    public final byte[] d;

    public ri1(int i) {
        super(i);
        this.d = new byte[i];
    }

    public final void add(byte b) {
        byte[] bArr = this.d;
        int iA = a();
        b(iA + 1);
        bArr[iA] = b;
    }

    @Override // defpackage.xtc
    /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
    public int getSize(@dza byte[] bArr) {
        t08.checkNotNullParameter(bArr, "<this>");
        return bArr.length;
    }

    @dza
    public final byte[] toArray() {
        return d(this.d, new byte[c()]);
    }
}
