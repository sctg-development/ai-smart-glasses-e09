package defpackage;

import androidx.compose.ui.e;
import androidx.compose.ui.layout.n;
import androidx.compose.ui.layout.t;

/* JADX INFO: loaded from: classes.dex */
@p9f({"SMAP\nSize.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Size.kt\nandroidx/compose/foundation/layout/FillNode\n+ 2 InlineClassHelper.jvm.kt\nandroidx/compose/ui/util/InlineClassHelper_jvmKt\n*L\n1#1,1112:1\n26#2:1113\n26#2:1114\n*S KotlinDebug\n*F\n+ 1 Size.kt\nandroidx/compose/foundation/layout/FillNode\n*L\n680#1:1113\n691#1:1114\n*E\n"})
public final class rj5 extends e.d implements jj8 {

    @dza
    public t64 X;
    public float Y;

    public static final class a extends ah8 implements gm6<t.a, u1h> {
        public final /* synthetic */ t a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(t tVar) {
            super(1);
            this.a = tVar;
        }

        @Override // defpackage.gm6
        public /* bridge */ /* synthetic */ u1h invoke(t.a aVar) {
            invoke2(aVar);
            return u1h.a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(@dza t.a aVar) {
            t.a.placeRelative$default(aVar, this.a, 0, 0, 0.0f, 4, null);
        }
    }

    public rj5(@dza t64 t64Var, float f) {
        this.X = t64Var;
        this.Y = f;
    }

    @dza
    public final t64 getDirection() {
        return this.X;
    }

    public final float getFraction() {
        return this.Y;
    }

    @Override // defpackage.jj8
    @dza
    /* JADX INFO: renamed from: measure-3p2s80s */
    public jy9 mo236measure3p2s80s(@dza n nVar, @dza fy9 fy9Var, long j) {
        int iM2964getMinWidthimpl;
        int iM2962getMaxWidthimpl;
        int iM2961getMaxHeightimpl;
        int iCoerceIn;
        if (!ku2.m2958getHasBoundedWidthimpl(j) || this.X == t64.Vertical) {
            iM2964getMinWidthimpl = ku2.m2964getMinWidthimpl(j);
            iM2962getMaxWidthimpl = ku2.m2962getMaxWidthimpl(j);
        } else {
            iM2964getMinWidthimpl = y6d.coerceIn(Math.round(ku2.m2962getMaxWidthimpl(j) * this.Y), ku2.m2964getMinWidthimpl(j), ku2.m2962getMaxWidthimpl(j));
            iM2962getMaxWidthimpl = iM2964getMinWidthimpl;
        }
        if (!ku2.m2957getHasBoundedHeightimpl(j) || this.X == t64.Horizontal) {
            int iM2963getMinHeightimpl = ku2.m2963getMinHeightimpl(j);
            iM2961getMaxHeightimpl = ku2.m2961getMaxHeightimpl(j);
            iCoerceIn = iM2963getMinHeightimpl;
        } else {
            iCoerceIn = y6d.coerceIn(Math.round(ku2.m2961getMaxHeightimpl(j) * this.Y), ku2.m2963getMinHeightimpl(j), ku2.m2961getMaxHeightimpl(j));
            iM2961getMaxHeightimpl = iCoerceIn;
        }
        t tVarMo1911measureBRTryo0 = fy9Var.mo1911measureBRTryo0(nu2.Constraints(iM2964getMinWidthimpl, iM2962getMaxWidthimpl, iCoerceIn, iM2961getMaxHeightimpl));
        return n.layout$default(nVar, tVarMo1911measureBRTryo0.getWidth(), tVarMo1911measureBRTryo0.getHeight(), null, new a(tVarMo1911measureBRTryo0), 4, null);
    }

    public final void setDirection(@dza t64 t64Var) {
        this.X = t64Var;
    }

    public final void setFraction(float f) {
        this.Y = f;
    }
}
