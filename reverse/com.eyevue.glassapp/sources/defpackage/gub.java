package defpackage;

import androidx.compose.ui.e;
import androidx.compose.ui.layout.n;
import androidx.compose.ui.layout.t;

/* JADX INFO: loaded from: classes.dex */
@p9f({"SMAP\nPadding.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Padding.kt\nandroidx/compose/foundation/layout/PaddingValuesModifier\n+ 2 Dp.kt\nandroidx/compose/ui/unit/DpKt\n*L\n1#1,484:1\n148#2:485\n148#2:486\n148#2:487\n148#2:488\n*S KotlinDebug\n*F\n+ 1 Padding.kt\nandroidx/compose/foundation/layout/PaddingValuesModifier\n*L\n460#1:485\n461#1:486\n462#1:487\n463#1:488\n*E\n"})
public final class gub extends e.d implements jj8 {

    @dza
    public cub X;

    public static final class a extends ah8 implements gm6<t.a, u1h> {
        public final /* synthetic */ t a;
        public final /* synthetic */ n b;
        public final /* synthetic */ gub c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(t tVar, n nVar, gub gubVar) {
            super(1);
            this.a = tVar;
            this.b = nVar;
            this.c = gubVar;
        }

        @Override // defpackage.gm6
        public /* bridge */ /* synthetic */ u1h invoke(t.a aVar) {
            invoke2(aVar);
            return u1h.a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(@dza t.a aVar) {
            t.a.place$default(aVar, this.a, this.b.mo642roundToPx0680j_4(this.c.getPaddingValues().mo1096calculateLeftPaddingu2uoSUM(this.b.getLayoutDirection())), this.b.mo642roundToPx0680j_4(this.c.getPaddingValues().mo1098calculateTopPaddingD9Ej5fM()), 0.0f, 4, null);
        }
    }

    public gub(@dza cub cubVar) {
        this.X = cubVar;
    }

    @dza
    public final cub getPaddingValues() {
        return this.X;
    }

    @Override // defpackage.jj8
    @dza
    /* JADX INFO: renamed from: measure-3p2s80s */
    public jy9 mo236measure3p2s80s(@dza n nVar, @dza fy9 fy9Var, long j) {
        float f = 0;
        if (yf4.m5425compareTo0680j_4(this.X.mo1096calculateLeftPaddingu2uoSUM(nVar.getLayoutDirection()), yf4.m5426constructorimpl(f)) < 0 || yf4.m5425compareTo0680j_4(this.X.mo1098calculateTopPaddingD9Ej5fM(), yf4.m5426constructorimpl(f)) < 0 || yf4.m5425compareTo0680j_4(this.X.mo1097calculateRightPaddingu2uoSUM(nVar.getLayoutDirection()), yf4.m5426constructorimpl(f)) < 0 || yf4.m5425compareTo0680j_4(this.X.mo1095calculateBottomPaddingD9Ej5fM(), yf4.m5426constructorimpl(f)) < 0) {
            throw new IllegalArgumentException("Padding must be non-negative");
        }
        int iMo642roundToPx0680j_4 = nVar.mo642roundToPx0680j_4(this.X.mo1096calculateLeftPaddingu2uoSUM(nVar.getLayoutDirection())) + nVar.mo642roundToPx0680j_4(this.X.mo1097calculateRightPaddingu2uoSUM(nVar.getLayoutDirection()));
        int iMo642roundToPx0680j_5 = nVar.mo642roundToPx0680j_4(this.X.mo1098calculateTopPaddingD9Ej5fM()) + nVar.mo642roundToPx0680j_4(this.X.mo1095calculateBottomPaddingD9Ej5fM());
        t tVarMo1911measureBRTryo0 = fy9Var.mo1911measureBRTryo0(nu2.m3485offsetNN6EwU(j, -iMo642roundToPx0680j_4, -iMo642roundToPx0680j_5));
        return n.layout$default(nVar, nu2.m3483constrainWidthK40F9xA(j, tVarMo1911measureBRTryo0.getWidth() + iMo642roundToPx0680j_4), nu2.m3482constrainHeightK40F9xA(j, tVarMo1911measureBRTryo0.getHeight() + iMo642roundToPx0680j_5), null, new a(tVarMo1911measureBRTryo0, nVar, this), 4, null);
    }

    public final void setPaddingValues(@dza cub cubVar) {
        this.X = cubVar;
    }
}
