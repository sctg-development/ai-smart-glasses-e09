package defpackage;

import androidx.compose.ui.e;
import androidx.compose.ui.layout.n;
import androidx.compose.ui.layout.t;

/* JADX INFO: loaded from: classes.dex */
@p9f({"SMAP\nLazyItemScopeImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LazyItemScopeImpl.kt\nandroidx/compose/foundation/lazy/ParentSizeNode\n+ 2 InlineClassHelper.jvm.kt\nandroidx/compose/ui/util/InlineClassHelper_jvmKt\n*L\n1#1,163:1\n26#2:164\n26#2:165\n*S KotlinDebug\n*F\n+ 1 LazyItemScopeImpl.kt\nandroidx/compose/foundation/lazy/ParentSizeNode\n*L\n138#1:164\n146#1:165\n*E\n"})
public final class m0c extends e.d implements jj8 {
    public float X;

    @k1b
    public bff<Integer> Y;

    @k1b
    public bff<Integer> Z;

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

    public /* synthetic */ m0c(float f, bff bffVar, bff bffVar2, int i, oo3 oo3Var) {
        this(f, (i & 2) != 0 ? null : bffVar, (i & 4) != 0 ? null : bffVar2);
    }

    public final float getFraction() {
        return this.X;
    }

    @k1b
    public final bff<Integer> getHeightState() {
        return this.Z;
    }

    @k1b
    public final bff<Integer> getWidthState() {
        return this.Y;
    }

    @Override // defpackage.jj8
    @dza
    /* JADX INFO: renamed from: measure-3p2s80s */
    public jy9 mo236measure3p2s80s(@dza n nVar, @dza fy9 fy9Var, long j) {
        bff<Integer> bffVar = this.Y;
        int iRound = (bffVar == null || bffVar.getValue().intValue() == Integer.MAX_VALUE) ? Integer.MAX_VALUE : Math.round(bffVar.getValue().floatValue() * this.X);
        bff<Integer> bffVar2 = this.Z;
        int iRound2 = (bffVar2 == null || bffVar2.getValue().intValue() == Integer.MAX_VALUE) ? Integer.MAX_VALUE : Math.round(bffVar2.getValue().floatValue() * this.X);
        int iM2964getMinWidthimpl = iRound != Integer.MAX_VALUE ? iRound : ku2.m2964getMinWidthimpl(j);
        int iM2963getMinHeightimpl = iRound2 != Integer.MAX_VALUE ? iRound2 : ku2.m2963getMinHeightimpl(j);
        if (iRound == Integer.MAX_VALUE) {
            iRound = ku2.m2962getMaxWidthimpl(j);
        }
        if (iRound2 == Integer.MAX_VALUE) {
            iRound2 = ku2.m2961getMaxHeightimpl(j);
        }
        t tVarMo1911measureBRTryo0 = fy9Var.mo1911measureBRTryo0(nu2.Constraints(iM2964getMinWidthimpl, iRound, iM2963getMinHeightimpl, iRound2));
        return n.layout$default(nVar, tVarMo1911measureBRTryo0.getWidth(), tVarMo1911measureBRTryo0.getHeight(), null, new a(tVarMo1911measureBRTryo0), 4, null);
    }

    public final void setFraction(float f) {
        this.X = f;
    }

    public final void setHeightState(@k1b bff<Integer> bffVar) {
        this.Z = bffVar;
    }

    public final void setWidthState(@k1b bff<Integer> bffVar) {
        this.Y = bffVar;
    }

    public m0c(float f, @k1b bff<Integer> bffVar, @k1b bff<Integer> bffVar2) {
        this.X = f;
        this.Y = bffVar;
        this.Z = bffVar2;
    }
}
