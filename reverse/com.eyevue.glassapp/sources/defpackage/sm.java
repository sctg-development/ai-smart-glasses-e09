package defpackage;

import androidx.compose.foundation.layout.a;
import androidx.compose.ui.e;
import androidx.compose.ui.layout.n;

/* JADX INFO: loaded from: classes.dex */
public final class sm extends e.d implements jj8 {

    @dza
    public pm X;
    public long Y;
    public long Z;

    public /* synthetic */ sm(pm pmVar, long j, long j2, oo3 oo3Var) {
        this(pmVar, j, j2);
    }

    /* JADX INFO: renamed from: getAfter-XSAIIZE, reason: not valid java name */
    public final long m4393getAfterXSAIIZE() {
        return this.Z;
    }

    @dza
    public final pm getAlignmentLine() {
        return this.X;
    }

    /* JADX INFO: renamed from: getBefore-XSAIIZE, reason: not valid java name */
    public final long m4394getBeforeXSAIIZE() {
        return this.Y;
    }

    @Override // defpackage.jj8
    @dza
    /* JADX INFO: renamed from: measure-3p2s80s */
    public jy9 mo236measure3p2s80s(@dza n nVar, @dza fy9 fy9Var, long j) {
        return a.m340alignmentLineOffsetMeasuretjqqzMA(nVar, this.X, !e7g.m1565isUnspecifiedR2X_6o(this.Y) ? nVar.mo643toDpGaN1DYA(this.Y) : yf4.b.m5446getUnspecifiedD9Ej5fM(), !e7g.m1565isUnspecifiedR2X_6o(this.Z) ? nVar.mo643toDpGaN1DYA(this.Z) : yf4.b.m5446getUnspecifiedD9Ej5fM(), fy9Var, j);
    }

    /* JADX INFO: renamed from: setAfter--R2X_6o, reason: not valid java name */
    public final void m4395setAfterR2X_6o(long j) {
        this.Z = j;
    }

    public final void setAlignmentLine(@dza pm pmVar) {
        this.X = pmVar;
    }

    /* JADX INFO: renamed from: setBefore--R2X_6o, reason: not valid java name */
    public final void m4396setBeforeR2X_6o(long j) {
        this.Y = j;
    }

    private sm(pm pmVar, long j, long j2) {
        this.X = pmVar;
        this.Y = j;
        this.Z = j2;
    }
}
