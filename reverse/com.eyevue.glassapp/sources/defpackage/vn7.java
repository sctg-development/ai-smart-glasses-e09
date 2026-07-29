package defpackage;

/* JADX INFO: loaded from: classes3.dex */
@f4h
public final class vn7 implements lbe {
    public final g79 d;
    public final g79 e;
    public long f;

    public vn7(long[] jArr, long[] jArr2, long j) {
        r80.checkArgument(jArr.length == jArr2.length);
        int length = jArr2.length;
        if (length <= 0 || jArr2[0] <= 0) {
            this.d = new g79(length);
            this.e = new g79(length);
        } else {
            int i = length + 1;
            g79 g79Var = new g79(i);
            this.d = g79Var;
            g79 g79Var2 = new g79(i);
            this.e = g79Var2;
            g79Var.add(0L);
            g79Var2.add(0L);
        }
        this.d.addAll(jArr);
        this.e.addAll(jArr2);
        this.f = j;
    }

    public void addSeekPoint(long j, long j2) {
        if (this.e.size() == 0 && j > 0) {
            this.d.add(0L);
            this.e.add(0L);
        }
        this.d.add(j2);
        this.e.add(j);
    }

    @Override // defpackage.lbe
    public long getDurationUs() {
        return this.f;
    }

    @Override // defpackage.lbe
    public lbe.a getSeekPoints(long j) {
        if (this.e.size() == 0) {
            return new lbe.a(nbe.c);
        }
        int iBinarySearchFloor = x8h.binarySearchFloor(this.e, j, true, true);
        nbe nbeVar = new nbe(this.e.get(iBinarySearchFloor), this.d.get(iBinarySearchFloor));
        if (nbeVar.a == j || iBinarySearchFloor == this.e.size() - 1) {
            return new lbe.a(nbeVar);
        }
        int i = iBinarySearchFloor + 1;
        return new lbe.a(nbeVar, new nbe(this.e.get(i), this.d.get(i)));
    }

    public long getTimeUs(long j) {
        if (this.e.size() == 0) {
            return ij1.b;
        }
        return this.e.get(x8h.binarySearchFloor(this.d, j, true, true));
    }

    @Override // defpackage.lbe
    public boolean isSeekable() {
        return this.e.size() > 0;
    }

    public boolean isTimeUsInIndex(long j, long j2) {
        if (this.e.size() == 0) {
            return false;
        }
        g79 g79Var = this.e;
        return j - g79Var.get(g79Var.size() - 1) < j2;
    }

    public void setDurationUs(long j) {
        this.f = j;
    }
}
