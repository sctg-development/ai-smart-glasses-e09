package defpackage;

/* JADX INFO: loaded from: classes7.dex */
public final class ph implements xag {

    @dza
    public final xag a;
    public final long b;

    public /* synthetic */ ph(xag xagVar, long j, oo3 oo3Var) {
        this(xagVar, j);
    }

    @Override // defpackage.xag
    /* JADX INFO: renamed from: elapsedNow-UwyO8pc */
    public long mo1517elapsedNowUwyO8pc() {
        return dl4.m1387minusLRDsOJo(this.a.mo1517elapsedNowUwyO8pc(), this.b);
    }

    /* JADX INFO: renamed from: getAdjustment-UwyO8pc, reason: not valid java name */
    public final long m3853getAdjustmentUwyO8pc() {
        return this.b;
    }

    @dza
    public final xag getMark() {
        return this.a;
    }

    @Override // defpackage.xag
    public boolean hasNotPassedNow() {
        return xag.a.hasNotPassedNow(this);
    }

    @Override // defpackage.xag
    public boolean hasPassedNow() {
        return xag.a.hasPassedNow(this);
    }

    @Override // defpackage.xag
    @dza
    /* JADX INFO: renamed from: minus-LRDsOJo */
    public xag mo1017minusLRDsOJo(long j) {
        return xag.a.m5183minusLRDsOJo(this, j);
    }

    @Override // defpackage.xag
    @dza
    /* JADX INFO: renamed from: plus-LRDsOJo */
    public xag mo1019plusLRDsOJo(long j) {
        return new ph(this.a, dl4.m1388plusLRDsOJo(this.b, j), null);
    }

    private ph(xag xagVar, long j) {
        t08.checkNotNullParameter(xagVar, "mark");
        this.a = xagVar;
        this.b = j;
    }
}
