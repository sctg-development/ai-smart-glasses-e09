package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class oub implements bc1 {

    @dza
    public final kvb b;

    @dza
    public final bc1 c;

    @dza
    public final my<Float> d;

    public oub(@dza kvb kvbVar, @dza bc1 bc1Var) {
        this.b = kvbVar;
        this.c = bc1Var;
        this.d = bc1Var.getScrollAnimationSpec();
    }

    private final float overrideProposedOffsetMove(float f) {
        float firstVisiblePageOffset$foundation_release = this.b.getFirstVisiblePageOffset$foundation_release() * (-1);
        while (f > 0.0f && firstVisiblePageOffset$foundation_release < f) {
            firstVisiblePageOffset$foundation_release += this.b.getPageSizeWithSpacing$foundation_release();
        }
        while (f < 0.0f && firstVisiblePageOffset$foundation_release > f) {
            firstVisiblePageOffset$foundation_release -= this.b.getPageSizeWithSpacing$foundation_release();
        }
        return firstVisiblePageOffset$foundation_release;
    }

    @Override // defpackage.bc1
    public float calculateScrollDistance(float f, float f2, float f3) {
        float fCalculateScrollDistance = this.c.calculateScrollDistance(f, f2, f3);
        if (fCalculateScrollDistance != 0.0f) {
            return overrideProposedOffsetMove(fCalculateScrollDistance);
        }
        if (this.b.getFirstVisiblePageOffset$foundation_release() == 0) {
            return 0.0f;
        }
        float firstVisiblePageOffset$foundation_release = this.b.getFirstVisiblePageOffset$foundation_release() * (-1.0f);
        if (this.b.getLastScrolledForward()) {
            firstVisiblePageOffset$foundation_release += this.b.getPageSizeWithSpacing$foundation_release();
        }
        return y6d.coerceIn(firstVisiblePageOffset$foundation_release, -f3, f3);
    }

    @dza
    public final bc1 getDefaultBringIntoViewSpec() {
        return this.c;
    }

    @dza
    public final kvb getPagerState() {
        return this.b;
    }

    @Override // defpackage.bc1
    @dza
    public my<Float> getScrollAnimationSpec() {
        return this.d;
    }
}
