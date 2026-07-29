package defpackage;

import androidx.compose.foundation.layout.a;
import androidx.compose.ui.e;
import androidx.compose.ui.layout.n;

/* JADX INFO: loaded from: classes.dex */
public final class rm extends e.d implements jj8 {

    @dza
    public pm X;
    public float Y;
    public float Z;

    public /* synthetic */ rm(pm pmVar, float f, float f2, oo3 oo3Var) {
        this(pmVar, f, f2);
    }

    /* JADX INFO: renamed from: getAfter-D9Ej5fM, reason: not valid java name */
    public final float m4173getAfterD9Ej5fM() {
        return this.Z;
    }

    @dza
    public final pm getAlignmentLine() {
        return this.X;
    }

    /* JADX INFO: renamed from: getBefore-D9Ej5fM, reason: not valid java name */
    public final float m4174getBeforeD9Ej5fM() {
        return this.Y;
    }

    @Override // defpackage.jj8
    @dza
    /* JADX INFO: renamed from: measure-3p2s80s */
    public jy9 mo236measure3p2s80s(@dza n nVar, @dza fy9 fy9Var, long j) {
        return a.m340alignmentLineOffsetMeasuretjqqzMA(nVar, this.X, this.Y, this.Z, fy9Var, j);
    }

    /* JADX INFO: renamed from: setAfter-0680j_4, reason: not valid java name */
    public final void m4175setAfter0680j_4(float f) {
        this.Z = f;
    }

    public final void setAlignmentLine(@dza pm pmVar) {
        this.X = pmVar;
    }

    /* JADX INFO: renamed from: setBefore-0680j_4, reason: not valid java name */
    public final void m4176setBefore0680j_4(float f) {
        this.Y = f;
    }

    private rm(pm pmVar, float f, float f2) {
        this.X = pmVar;
        this.Y = f;
        this.Z = f2;
    }
}
