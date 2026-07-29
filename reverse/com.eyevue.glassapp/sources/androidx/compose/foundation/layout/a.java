package androidx.compose.foundation.layout;

import defpackage.ah8;
import defpackage.d7g;
import defpackage.dza;
import defpackage.e7g;
import defpackage.edf;
import defpackage.fy9;
import defpackage.gm6;
import defpackage.itg;
import defpackage.js7;
import defpackage.jy9;
import defpackage.ku2;
import defpackage.ms7;
import defpackage.p9f;
import defpackage.pm;
import defpackage.qm;
import defpackage.u1h;
import defpackage.u87;
import defpackage.y6d;
import defpackage.yf4;

/* JADX INFO: loaded from: classes.dex */
@p9f({"SMAP\nAlignmentLine.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AlignmentLine.kt\nandroidx/compose/foundation/layout/AlignmentLineKt\n+ 2 InspectableValue.kt\nandroidx/compose/ui/platform/InspectableValueKt\n*L\n1#1,366:1\n135#2:367\n135#2:368\n*S KotlinDebug\n*F\n+ 1 AlignmentLine.kt\nandroidx/compose/foundation/layout/AlignmentLineKt\n*L\n75#1:367\n121#1:368\n*E\n"})
public final class a {

    /* JADX INFO: renamed from: androidx.compose.foundation.layout.a$a, reason: collision with other inner class name */
    public static final class C0064a extends ah8 implements gm6<androidx.compose.ui.layout.t.a, u1h> {
        public final /* synthetic */ pm a;
        public final /* synthetic */ float b;
        public final /* synthetic */ int c;
        public final /* synthetic */ int d;
        public final /* synthetic */ int e;
        public final /* synthetic */ androidx.compose.ui.layout.t f;
        public final /* synthetic */ int m;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C0064a(pm pmVar, float f, int i, int i2, int i3, androidx.compose.ui.layout.t tVar, int i4) {
            super(1);
            this.a = pmVar;
            this.b = f;
            this.c = i;
            this.d = i2;
            this.e = i3;
            this.f = tVar;
            this.m = i4;
        }

        @Override // defpackage.gm6
        public /* bridge */ /* synthetic */ u1h invoke(androidx.compose.ui.layout.t.a aVar) {
            invoke2(aVar);
            return u1h.a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(@dza androidx.compose.ui.layout.t.a aVar) {
            int width;
            int height = 0;
            if (a.getHorizontal(this.a)) {
                width = 0;
            } else {
                width = !yf4.m5431equalsimpl0(this.b, yf4.b.m5446getUnspecifiedD9Ej5fM()) ? this.c : (this.d - this.e) - this.f.getWidth();
            }
            if (a.getHorizontal(this.a)) {
                height = !yf4.m5431equalsimpl0(this.b, yf4.b.m5446getUnspecifiedD9Ej5fM()) ? this.c : (this.m - this.e) - this.f.getHeight();
            }
            androidx.compose.ui.layout.t.a.placeRelative$default(aVar, this.f, width, height, 0.0f, 4, null);
        }
    }

    @p9f({"SMAP\nInspectableValue.kt\nKotlin\n*S Kotlin\n*F\n+ 1 InspectableValue.kt\nandroidx/compose/ui/platform/InspectableValueKt$debugInspectorInfo$1\n+ 2 AlignmentLine.kt\nandroidx/compose/foundation/layout/AlignmentLineKt\n*L\n1#1,178:1\n76#2,5:179\n*E\n"})
    public static final class b extends ah8 implements gm6<ms7, u1h> {
        public final /* synthetic */ pm a;
        public final /* synthetic */ float b;
        public final /* synthetic */ float c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(pm pmVar, float f, float f2) {
            super(1);
            this.a = pmVar;
            this.b = f;
            this.c = f2;
        }

        @Override // defpackage.gm6
        public /* bridge */ /* synthetic */ u1h invoke(ms7 ms7Var) {
            invoke2(ms7Var);
            return u1h.a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(@dza ms7 ms7Var) {
            ms7Var.setName("paddingFrom");
            ms7Var.getProperties().set("alignmentLine", this.a);
            ms7Var.getProperties().set(itg.d0, yf4.m5424boximpl(this.b));
            ms7Var.getProperties().set(itg.e0, yf4.m5424boximpl(this.c));
        }
    }

    @p9f({"SMAP\nInspectableValue.kt\nKotlin\n*S Kotlin\n*F\n+ 1 InspectableValue.kt\nandroidx/compose/ui/platform/InspectableValueKt$debugInspectorInfo$1\n+ 2 AlignmentLine.kt\nandroidx/compose/foundation/layout/AlignmentLineKt\n*L\n1#1,178:1\n122#2,5:179\n*E\n"})
    public static final class c extends ah8 implements gm6<ms7, u1h> {
        public final /* synthetic */ pm a;
        public final /* synthetic */ long b;
        public final /* synthetic */ long c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(pm pmVar, long j, long j2) {
            super(1);
            this.a = pmVar;
            this.b = j;
            this.c = j2;
        }

        @Override // defpackage.gm6
        public /* bridge */ /* synthetic */ u1h invoke(ms7 ms7Var) {
            invoke2(ms7Var);
            return u1h.a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(@dza ms7 ms7Var) {
            ms7Var.setName("paddingFrom");
            ms7Var.getProperties().set("alignmentLine", this.a);
            ms7Var.getProperties().set(itg.d0, d7g.m1246boximpl(this.b));
            ms7Var.getProperties().set(itg.e0, d7g.m1246boximpl(this.c));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: alignmentLineOffsetMeasure-tjqqzMA, reason: not valid java name */
    public static final jy9 m340alignmentLineOffsetMeasuretjqqzMA(androidx.compose.ui.layout.n nVar, pm pmVar, float f, float f2, fy9 fy9Var, long j) {
        androidx.compose.ui.layout.t tVarMo1911measureBRTryo0 = fy9Var.mo1911measureBRTryo0(getHorizontal(pmVar) ? ku2.m2953copyZbe2FdA$default(j, 0, 0, 0, 0, 11, null) : ku2.m2953copyZbe2FdA$default(j, 0, 0, 0, 0, 14, null));
        int i = tVarMo1911measureBRTryo0.get(pmVar);
        if (i == Integer.MIN_VALUE) {
            i = 0;
        }
        int height = getHorizontal(pmVar) ? tVarMo1911measureBRTryo0.getHeight() : tVarMo1911measureBRTryo0.getWidth();
        int iM2961getMaxHeightimpl = getHorizontal(pmVar) ? ku2.m2961getMaxHeightimpl(j) : ku2.m2962getMaxWidthimpl(j);
        yf4.a aVar = yf4.b;
        int i2 = iM2961getMaxHeightimpl - height;
        int iCoerceIn = y6d.coerceIn((!yf4.m5431equalsimpl0(f, aVar.m5446getUnspecifiedD9Ej5fM()) ? nVar.mo642roundToPx0680j_4(f) : 0) - i, 0, i2);
        int iCoerceIn2 = y6d.coerceIn(((!yf4.m5431equalsimpl0(f2, aVar.m5446getUnspecifiedD9Ej5fM()) ? nVar.mo642roundToPx0680j_4(f2) : 0) - height) + i, 0, i2 - iCoerceIn);
        int width = getHorizontal(pmVar) ? tVarMo1911measureBRTryo0.getWidth() : Math.max(tVarMo1911measureBRTryo0.getWidth() + iCoerceIn + iCoerceIn2, ku2.m2964getMinWidthimpl(j));
        int iMax = getHorizontal(pmVar) ? Math.max(tVarMo1911measureBRTryo0.getHeight() + iCoerceIn + iCoerceIn2, ku2.m2963getMinHeightimpl(j)) : tVarMo1911measureBRTryo0.getHeight();
        return androidx.compose.ui.layout.n.layout$default(nVar, width, iMax, null, new C0064a(pmVar, f, iCoerceIn, width, iCoerceIn2, tVarMo1911measureBRTryo0, iMax), 4, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean getHorizontal(pm pmVar) {
        return pmVar instanceof u87;
    }

    @dza
    @edf
    /* JADX INFO: renamed from: paddingFrom-4j6BHR0, reason: not valid java name */
    public static final androidx.compose.ui.e m341paddingFrom4j6BHR0(@dza androidx.compose.ui.e eVar, @dza pm pmVar, float f, float f2) {
        return eVar.then(new AlignmentLineOffsetDpElement(pmVar, f, f2, js7.isDebugInspectorInfoEnabled() ? new b(pmVar, f, f2) : js7.getNoInspectorInfo(), null));
    }

    /* JADX INFO: renamed from: paddingFrom-4j6BHR0$default, reason: not valid java name */
    public static /* synthetic */ androidx.compose.ui.e m342paddingFrom4j6BHR0$default(androidx.compose.ui.e eVar, pm pmVar, float f, float f2, int i, Object obj) {
        if ((i & 2) != 0) {
            f = yf4.b.m5446getUnspecifiedD9Ej5fM();
        }
        if ((i & 4) != 0) {
            f2 = yf4.b.m5446getUnspecifiedD9Ej5fM();
        }
        return m341paddingFrom4j6BHR0(eVar, pmVar, f, f2);
    }

    @dza
    @edf
    /* JADX INFO: renamed from: paddingFrom-Y_r0B1c, reason: not valid java name */
    public static final androidx.compose.ui.e m343paddingFromY_r0B1c(@dza androidx.compose.ui.e eVar, @dza pm pmVar, long j, long j2) {
        return eVar.then(new AlignmentLineOffsetTextUnitElement(pmVar, j, j2, js7.isDebugInspectorInfoEnabled() ? new c(pmVar, j, j2) : js7.getNoInspectorInfo(), null));
    }

    /* JADX INFO: renamed from: paddingFrom-Y_r0B1c$default, reason: not valid java name */
    public static /* synthetic */ androidx.compose.ui.e m344paddingFromY_r0B1c$default(androidx.compose.ui.e eVar, pm pmVar, long j, long j2, int i, Object obj) {
        if ((i & 2) != 0) {
            j = d7g.b.m1267getUnspecifiedXSAIIZE();
        }
        long j3 = j;
        if ((i & 4) != 0) {
            j2 = d7g.b.m1267getUnspecifiedXSAIIZE();
        }
        return m343paddingFromY_r0B1c(eVar, pmVar, j3, j2);
    }

    @dza
    @edf
    /* JADX INFO: renamed from: paddingFromBaseline-VpY3zN4, reason: not valid java name */
    public static final androidx.compose.ui.e m345paddingFromBaselineVpY3zN4(@dza androidx.compose.ui.e eVar, float f, float f2) {
        yf4.a aVar = yf4.b;
        return eVar.then(!yf4.m5431equalsimpl0(f, aVar.m5446getUnspecifiedD9Ej5fM()) ? m342paddingFrom4j6BHR0$default(androidx.compose.ui.e.m0, qm.getFirstBaseline(), f, 0.0f, 4, null) : androidx.compose.ui.e.m0).then(!yf4.m5431equalsimpl0(f2, aVar.m5446getUnspecifiedD9Ej5fM()) ? m342paddingFrom4j6BHR0$default(androidx.compose.ui.e.m0, qm.getLastBaseline(), 0.0f, f2, 2, null) : androidx.compose.ui.e.m0);
    }

    /* JADX INFO: renamed from: paddingFromBaseline-VpY3zN4$default, reason: not valid java name */
    public static /* synthetic */ androidx.compose.ui.e m346paddingFromBaselineVpY3zN4$default(androidx.compose.ui.e eVar, float f, float f2, int i, Object obj) {
        if ((i & 1) != 0) {
            f = yf4.b.m5446getUnspecifiedD9Ej5fM();
        }
        if ((i & 2) != 0) {
            f2 = yf4.b.m5446getUnspecifiedD9Ej5fM();
        }
        return m345paddingFromBaselineVpY3zN4(eVar, f, f2);
    }

    @dza
    @edf
    /* JADX INFO: renamed from: paddingFromBaseline-wCyjxdI, reason: not valid java name */
    public static final androidx.compose.ui.e m347paddingFromBaselinewCyjxdI(@dza androidx.compose.ui.e eVar, long j, long j2) {
        return eVar.then(!e7g.m1565isUnspecifiedR2X_6o(j) ? m344paddingFromY_r0B1c$default(androidx.compose.ui.e.m0, qm.getFirstBaseline(), j, 0L, 4, null) : androidx.compose.ui.e.m0).then(!e7g.m1565isUnspecifiedR2X_6o(j2) ? m344paddingFromY_r0B1c$default(androidx.compose.ui.e.m0, qm.getLastBaseline(), 0L, j2, 2, null) : androidx.compose.ui.e.m0);
    }

    /* JADX INFO: renamed from: paddingFromBaseline-wCyjxdI$default, reason: not valid java name */
    public static /* synthetic */ androidx.compose.ui.e m348paddingFromBaselinewCyjxdI$default(androidx.compose.ui.e eVar, long j, long j2, int i, Object obj) {
        if ((i & 1) != 0) {
            j = d7g.b.m1267getUnspecifiedXSAIIZE();
        }
        if ((i & 2) != 0) {
            j2 = d7g.b.m1267getUnspecifiedXSAIIZE();
        }
        return m347paddingFromBaselinewCyjxdI(eVar, j, j2);
    }
}
