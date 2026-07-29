package defpackage;

/* JADX INFO: loaded from: classes3.dex */
@f4h
public final class pr5 implements lbe {
    public final qr5 d;
    public final long e;

    public pr5(qr5 qr5Var, long j) {
        this.d = qr5Var;
        this.e = j;
    }

    private nbe getSeekPoint(long j, long j2) {
        return new nbe((j * 1000000) / ((long) this.d.e), this.e + j2);
    }

    @Override // defpackage.lbe
    public long getDurationUs() {
        return this.d.getDurationUs();
    }

    @Override // defpackage.lbe
    public lbe.a getSeekPoints(long j) {
        r80.checkStateNotNull(this.d.k);
        qr5 qr5Var = this.d;
        qr5.a aVar = qr5Var.k;
        long[] jArr = aVar.a;
        long[] jArr2 = aVar.b;
        int iBinarySearchFloor = x8h.binarySearchFloor(jArr, qr5Var.getSampleNumber(j), true, false);
        nbe seekPoint = getSeekPoint(iBinarySearchFloor == -1 ? 0L : jArr[iBinarySearchFloor], iBinarySearchFloor != -1 ? jArr2[iBinarySearchFloor] : 0L);
        if (seekPoint.a == j || iBinarySearchFloor == jArr.length - 1) {
            return new lbe.a(seekPoint);
        }
        int i = iBinarySearchFloor + 1;
        return new lbe.a(seekPoint, getSeekPoint(jArr[i], jArr2[i]));
    }

    @Override // defpackage.lbe
    public boolean isSeekable() {
        return true;
    }
}
