package defpackage;

import androidx.compose.ui.e;
import androidx.compose.ui.layout.n;
import androidx.compose.ui.layout.t;

/* JADX INFO: loaded from: classes.dex */
@p9f({"SMAP\nPadding.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Padding.kt\nandroidx/compose/foundation/layout/PaddingNode\n+ 2 Dp.kt\nandroidx/compose/ui/unit/DpKt\n*L\n1#1,484:1\n148#2:485\n148#2:486\n148#2:487\n148#2:488\n*S KotlinDebug\n*F\n+ 1 Padding.kt\nandroidx/compose/foundation/layout/PaddingNode\n*L\n399#1:485\n400#1:486\n401#1:487\n402#1:488\n*E\n"})
public final class bub extends e.d implements jj8 {
    public float X;
    public float Y;
    public float Z;
    public float g1;
    public boolean h1;

    public static final class a extends ah8 implements gm6<t.a, u1h> {
        public final /* synthetic */ t b;
        public final /* synthetic */ n c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(t tVar, n nVar) {
            super(1);
            this.b = tVar;
            this.c = nVar;
        }

        @Override // defpackage.gm6
        public /* bridge */ /* synthetic */ u1h invoke(t.a aVar) {
            invoke2(aVar);
            return u1h.a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(@dza t.a aVar) {
            if (bub.this.getRtlAware()) {
                t.a.placeRelative$default(aVar, this.b, this.c.mo642roundToPx0680j_4(bub.this.m945getStartD9Ej5fM()), this.c.mo642roundToPx0680j_4(bub.this.m946getTopD9Ej5fM()), 0.0f, 4, null);
            } else {
                t.a.place$default(aVar, this.b, this.c.mo642roundToPx0680j_4(bub.this.m945getStartD9Ej5fM()), this.c.mo642roundToPx0680j_4(bub.this.m946getTopD9Ej5fM()), 0.0f, 4, null);
            }
        }
    }

    public /* synthetic */ bub(float f, float f2, float f3, float f4, boolean z, oo3 oo3Var) {
        this(f, f2, f3, f4, z);
    }

    /* JADX INFO: renamed from: getBottom-D9Ej5fM, reason: not valid java name */
    public final float m943getBottomD9Ej5fM() {
        return this.g1;
    }

    /* JADX INFO: renamed from: getEnd-D9Ej5fM, reason: not valid java name */
    public final float m944getEndD9Ej5fM() {
        return this.Z;
    }

    public final boolean getRtlAware() {
        return this.h1;
    }

    /* JADX INFO: renamed from: getStart-D9Ej5fM, reason: not valid java name */
    public final float m945getStartD9Ej5fM() {
        return this.X;
    }

    /* JADX INFO: renamed from: getTop-D9Ej5fM, reason: not valid java name */
    public final float m946getTopD9Ej5fM() {
        return this.Y;
    }

    @Override // defpackage.jj8
    @dza
    /* JADX INFO: renamed from: measure-3p2s80s */
    public jy9 mo236measure3p2s80s(@dza n nVar, @dza fy9 fy9Var, long j) {
        int iMo642roundToPx0680j_4 = nVar.mo642roundToPx0680j_4(this.X) + nVar.mo642roundToPx0680j_4(this.Z);
        int iMo642roundToPx0680j_5 = nVar.mo642roundToPx0680j_4(this.Y) + nVar.mo642roundToPx0680j_4(this.g1);
        t tVarMo1911measureBRTryo0 = fy9Var.mo1911measureBRTryo0(nu2.m3485offsetNN6EwU(j, -iMo642roundToPx0680j_4, -iMo642roundToPx0680j_5));
        return n.layout$default(nVar, nu2.m3483constrainWidthK40F9xA(j, tVarMo1911measureBRTryo0.getWidth() + iMo642roundToPx0680j_4), nu2.m3482constrainHeightK40F9xA(j, tVarMo1911measureBRTryo0.getHeight() + iMo642roundToPx0680j_5), null, new a(tVarMo1911measureBRTryo0, nVar), 4, null);
    }

    /* JADX INFO: renamed from: setBottom-0680j_4, reason: not valid java name */
    public final void m947setBottom0680j_4(float f) {
        this.g1 = f;
    }

    /* JADX INFO: renamed from: setEnd-0680j_4, reason: not valid java name */
    public final void m948setEnd0680j_4(float f) {
        this.Z = f;
    }

    public final void setRtlAware(boolean z) {
        this.h1 = z;
    }

    /* JADX INFO: renamed from: setStart-0680j_4, reason: not valid java name */
    public final void m949setStart0680j_4(float f) {
        this.X = f;
    }

    /* JADX INFO: renamed from: setTop-0680j_4, reason: not valid java name */
    public final void m950setTop0680j_4(float f) {
        this.Y = f;
    }

    private bub(float f, float f2, float f3, float f4, boolean z) {
        this.X = f;
        this.Y = f2;
        this.Z = f3;
        this.g1 = f4;
        this.h1 = z;
    }

    public /* synthetic */ bub(float f, float f2, float f3, float f4, boolean z, int i, oo3 oo3Var) {
        this((i & 1) != 0 ? yf4.m5426constructorimpl(0) : f, (i & 2) != 0 ? yf4.m5426constructorimpl(0) : f2, (i & 4) != 0 ? yf4.m5426constructorimpl(0) : f3, (i & 8) != 0 ? yf4.m5426constructorimpl(0) : f4, z, null);
    }
}
