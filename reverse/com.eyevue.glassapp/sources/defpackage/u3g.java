package defpackage;

import androidx.compose.ui.e;
import androidx.compose.ui.layout.n;
import androidx.compose.ui.layout.t;
import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
@ddf(parameters = 0)
@p9f({"SMAP\nTextFieldTextLayoutModifier.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TextFieldTextLayoutModifier.kt\nandroidx/compose/foundation/text/input/internal/TextFieldTextLayoutModifierNode\n+ 2 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 3 InlineClassHelper.jvm.kt\nandroidx/compose/ui/util/InlineClassHelper_jvmKt\n*L\n1#1,174:1\n148#2:175\n26#3:176\n26#3:177\n*S KotlinDebug\n*F\n+ 1 TextFieldTextLayoutModifier.kt\nandroidx/compose/foundation/text/input/internal/TextFieldTextLayoutModifierNode\n*L\n156#1:175\n161#1:176\n162#1:177\n*E\n"})
public final class u3g extends e.d implements jj8, cv6, sn2 {
    public static final int g1 = 8;

    @dza
    public h5g X;
    public boolean Y;

    @k1b
    public Map<pm, Integer> Z;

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
            t.a.place$default(aVar, this.a, 0, 0, 0.0f, 4, null);
        }
    }

    public u3g(@dza h5g h5gVar, @dza sng sngVar, @dza s6g s6gVar, boolean z, @k1b wm6<? super cz3, ? super dm6<d5g>, u1h> wm6Var) {
        this.X = h5gVar;
        this.Y = z;
        h5gVar.setOnTextLayout(wm6Var);
        h5g h5gVar2 = this.X;
        boolean z2 = this.Y;
        h5gVar2.updateNonMeasureInputs(sngVar, s6gVar, z2, !z2);
    }

    private static /* synthetic */ void getBaselineCache$annotations() {
    }

    @Override // defpackage.jj8
    @dza
    /* JADX INFO: renamed from: measure-3p2s80s */
    public jy9 mo236measure3p2s80s(@dza n nVar, @dza fy9 fy9Var, long j) {
        d5g d5gVarM2136layoutWithNewMeasureInputshBUhpc = this.X.m2136layoutWithNewMeasureInputshBUhpc(nVar, nVar.getLayoutDirection(), (lc6.b) tn2.currentValueOf(this, yn2.getLocalFontFamilyResolver()), j);
        t tVarMo1911measureBRTryo0 = fy9Var.mo1911measureBRTryo0(ku2.b.m2971fitPrioritizingWidthZbe2FdA(xu7.m5248getWidthimpl(d5gVarM2136layoutWithNewMeasureInputshBUhpc.m1244getSizeYbymL2g()), xu7.m5248getWidthimpl(d5gVarM2136layoutWithNewMeasureInputshBUhpc.m1244getSizeYbymL2g()), xu7.m5247getHeightimpl(d5gVarM2136layoutWithNewMeasureInputshBUhpc.m1244getSizeYbymL2g()), xu7.m5247getHeightimpl(d5gVarM2136layoutWithNewMeasureInputshBUhpc.m1244getSizeYbymL2g())));
        this.X.m2137setMinHeightForSingleLineField0680j_4(this.Y ? nVar.mo645toDpu2uoSUM(s1g.ceilToIntPx(d5gVarM2136layoutWithNewMeasureInputshBUhpc.getLineBottom(0))) : yf4.m5426constructorimpl(0));
        Map<pm, Integer> linkedHashMap = this.Z;
        if (linkedHashMap == null) {
            linkedHashMap = new LinkedHashMap<>(2);
        }
        linkedHashMap.put(qm.getFirstBaseline(), Integer.valueOf(Math.round(d5gVarM2136layoutWithNewMeasureInputshBUhpc.getFirstBaseline())));
        linkedHashMap.put(qm.getLastBaseline(), Integer.valueOf(Math.round(d5gVarM2136layoutWithNewMeasureInputshBUhpc.getLastBaseline())));
        this.Z = linkedHashMap;
        int iM5248getWidthimpl = xu7.m5248getWidthimpl(d5gVarM2136layoutWithNewMeasureInputshBUhpc.m1244getSizeYbymL2g());
        int iM5247getHeightimpl = xu7.m5247getHeightimpl(d5gVarM2136layoutWithNewMeasureInputshBUhpc.m1244getSizeYbymL2g());
        Map<pm, Integer> map = this.Z;
        t08.checkNotNull(map);
        return nVar.layout(iM5248getWidthimpl, iM5247getHeightimpl, map, new a(tVarMo1911measureBRTryo0));
    }

    @Override // defpackage.cv6
    public void onGloballyPositioned(@dza ri8 ri8Var) {
        this.X.setTextLayoutNodeCoordinates(ri8Var);
    }

    public final void updateNode(@dza h5g h5gVar, @dza sng sngVar, @dza s6g s6gVar, boolean z, @k1b wm6<? super cz3, ? super dm6<d5g>, u1h> wm6Var) {
        this.X = h5gVar;
        h5gVar.setOnTextLayout(wm6Var);
        this.Y = z;
        this.X.updateNonMeasureInputs(sngVar, s6gVar, z, !z);
    }
}
