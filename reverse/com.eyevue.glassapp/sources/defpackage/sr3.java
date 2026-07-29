package defpackage;

import java.util.concurrent.CancellationException;

/* JADX INFO: loaded from: classes.dex */
public final class sr3 implements ota {

    @dza
    public final kvb a;

    @dza
    public final xqb b;

    public sr3(@dza kvb kvbVar, @dza xqb xqbVar) {
        this.a = kvbVar;
        this.b = xqbVar;
    }

    /* JADX INFO: renamed from: mainAxis-k-4lQ0M, reason: not valid java name */
    private final float m4426mainAxisk4lQ0M(long j) {
        return this.b == xqb.Horizontal ? kib.m2899getXimpl(j) : kib.m2900getYimpl(j);
    }

    /* JADX INFO: renamed from: consumeOnOrientation-QWom1Mo, reason: not valid java name */
    public final long m4427consumeOnOrientationQWom1Mo(long j, @dza xqb xqbVar) {
        return xqbVar == xqb.Vertical ? kch.m2576copyOhffZ5M$default(j, 0.0f, 0.0f, 2, null) : kch.m2576copyOhffZ5M$default(j, 0.0f, 0.0f, 1, null);
    }

    @dza
    public final xqb getOrientation() {
        return this.b;
    }

    @dza
    public final kvb getState() {
        return this.a;
    }

    @Override // defpackage.ota
    @k1b
    /* JADX INFO: renamed from: onPostFling-RZ2iAVY */
    public Object mo1923onPostFlingRZ2iAVY(long j, long j2, @dza uy2<? super kch> uy2Var) {
        return kch.m2571boximpl(m4427consumeOnOrientationQWom1Mo(j2, this.b));
    }

    @Override // defpackage.ota
    /* JADX INFO: renamed from: onPostScroll-DzOQY0M */
    public long mo1924onPostScrollDzOQY0M(long j, long j2, int i) {
        if (!vta.m4952equalsimpl0(i, vta.b.m4963getSideEffectWNlRxjI()) || m4426mainAxisk4lQ0M(j2) == 0.0f) {
            return kib.b.m2915getZeroF1C5BW0();
        }
        throw new CancellationException();
    }

    @Override // defpackage.ota
    /* JADX INFO: renamed from: onPreScroll-OzD1aCk */
    public long mo3808onPreScrollOzD1aCk(long j, int i) {
        if (!vta.m4952equalsimpl0(i, vta.b.m4964getUserInputWNlRxjI()) || Math.abs(this.a.getCurrentPageOffsetFraction()) <= 1.0E-6d) {
            return kib.b.m2915getZeroF1C5BW0();
        }
        float currentPageOffsetFraction = this.a.getCurrentPageOffsetFraction() * this.a.getPageSize$foundation_release();
        float pageSize = ((this.a.getLayoutInfo().getPageSize() + this.a.getLayoutInfo().getPageSpacing()) * (-Math.signum(this.a.getCurrentPageOffsetFraction()))) + currentPageOffsetFraction;
        if (this.a.getCurrentPageOffsetFraction() > 0.0f) {
            pageSize = currentPageOffsetFraction;
            currentPageOffsetFraction = pageSize;
        }
        xqb xqbVar = this.b;
        xqb xqbVar2 = xqb.Horizontal;
        float fM2900getYimpl = -this.a.dispatchRawDelta(-y6d.coerceIn(xqbVar == xqbVar2 ? kib.m2899getXimpl(j) : kib.m2900getYimpl(j), currentPageOffsetFraction, pageSize));
        float fM2899getXimpl = this.b == xqbVar2 ? fM2900getYimpl : kib.m2899getXimpl(j);
        if (this.b != xqb.Vertical) {
            fM2900getYimpl = kib.m2900getYimpl(j);
        }
        return kib.m2892copydBAh8RU(j, fM2899getXimpl, fM2900getYimpl);
    }
}
