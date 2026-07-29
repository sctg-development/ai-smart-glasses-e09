package defpackage;

import androidx.compose.ui.e;
import androidx.compose.ui.layout.n;
import androidx.compose.ui.layout.t;

/* JADX INFO: loaded from: classes.dex */
@p9f({"SMAP\nAspectRatio.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AspectRatio.kt\nandroidx/compose/foundation/layout/AspectRatioNode\n+ 2 InlineClassHelper.jvm.kt\nandroidx/compose/ui/util/InlineClassHelper_jvmKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,236:1\n26#2:237\n26#2:238\n26#2:239\n26#2:240\n26#2:242\n26#2:243\n26#2:244\n26#2:245\n1#3:241\n*S KotlinDebug\n*F\n+ 1 AspectRatio.kt\nandroidx/compose/foundation/layout/AspectRatioNode\n*L\n129#1:237\n138#1:238\n147#1:239\n156#1:240\n187#1:242\n201#1:243\n214#1:244\n226#1:245\n*E\n"})
public final class f80 extends e.d implements jj8 {
    public float X;
    public boolean Y;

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

    public f80(float f, boolean z) {
        this.X = f;
        this.Y = z;
    }

    public static /* synthetic */ long a(f80 f80Var, long j, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            z = true;
        }
        return f80Var.m1781tryMaxHeightJN0ABg(j, z);
    }

    public static /* synthetic */ long b(f80 f80Var, long j, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            z = true;
        }
        return f80Var.m1782tryMaxWidthJN0ABg(j, z);
    }

    public static /* synthetic */ long c(f80 f80Var, long j, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            z = true;
        }
        return f80Var.m1783tryMinHeightJN0ABg(j, z);
    }

    public static /* synthetic */ long d(f80 f80Var, long j, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            z = true;
        }
        return f80Var.m1784tryMinWidthJN0ABg(j, z);
    }

    /* JADX INFO: renamed from: findSize-ToXhtMw, reason: not valid java name */
    private final long m1780findSizeToXhtMw(long j) {
        if (this.Y) {
            long jA = a(this, j, false, 1, null);
            xu7.a aVar = xu7.b;
            if (!xu7.m5246equalsimpl0(jA, aVar.m5253getZeroYbymL2g())) {
                return jA;
            }
            long jB = b(this, j, false, 1, null);
            if (!xu7.m5246equalsimpl0(jB, aVar.m5253getZeroYbymL2g())) {
                return jB;
            }
            long jC = c(this, j, false, 1, null);
            if (!xu7.m5246equalsimpl0(jC, aVar.m5253getZeroYbymL2g())) {
                return jC;
            }
            long jD = d(this, j, false, 1, null);
            if (!xu7.m5246equalsimpl0(jD, aVar.m5253getZeroYbymL2g())) {
                return jD;
            }
            long jM1781tryMaxHeightJN0ABg = m1781tryMaxHeightJN0ABg(j, false);
            if (!xu7.m5246equalsimpl0(jM1781tryMaxHeightJN0ABg, aVar.m5253getZeroYbymL2g())) {
                return jM1781tryMaxHeightJN0ABg;
            }
            long jM1782tryMaxWidthJN0ABg = m1782tryMaxWidthJN0ABg(j, false);
            if (!xu7.m5246equalsimpl0(jM1782tryMaxWidthJN0ABg, aVar.m5253getZeroYbymL2g())) {
                return jM1782tryMaxWidthJN0ABg;
            }
            long jM1783tryMinHeightJN0ABg = m1783tryMinHeightJN0ABg(j, false);
            if (!xu7.m5246equalsimpl0(jM1783tryMinHeightJN0ABg, aVar.m5253getZeroYbymL2g())) {
                return jM1783tryMinHeightJN0ABg;
            }
            long jM1784tryMinWidthJN0ABg = m1784tryMinWidthJN0ABg(j, false);
            if (!xu7.m5246equalsimpl0(jM1784tryMinWidthJN0ABg, aVar.m5253getZeroYbymL2g())) {
                return jM1784tryMinWidthJN0ABg;
            }
        } else {
            long jB2 = b(this, j, false, 1, null);
            xu7.a aVar2 = xu7.b;
            if (!xu7.m5246equalsimpl0(jB2, aVar2.m5253getZeroYbymL2g())) {
                return jB2;
            }
            long jA2 = a(this, j, false, 1, null);
            if (!xu7.m5246equalsimpl0(jA2, aVar2.m5253getZeroYbymL2g())) {
                return jA2;
            }
            long jD2 = d(this, j, false, 1, null);
            if (!xu7.m5246equalsimpl0(jD2, aVar2.m5253getZeroYbymL2g())) {
                return jD2;
            }
            long jC2 = c(this, j, false, 1, null);
            if (!xu7.m5246equalsimpl0(jC2, aVar2.m5253getZeroYbymL2g())) {
                return jC2;
            }
            long jM1782tryMaxWidthJN0ABg2 = m1782tryMaxWidthJN0ABg(j, false);
            if (!xu7.m5246equalsimpl0(jM1782tryMaxWidthJN0ABg2, aVar2.m5253getZeroYbymL2g())) {
                return jM1782tryMaxWidthJN0ABg2;
            }
            long jM1781tryMaxHeightJN0ABg2 = m1781tryMaxHeightJN0ABg(j, false);
            if (!xu7.m5246equalsimpl0(jM1781tryMaxHeightJN0ABg2, aVar2.m5253getZeroYbymL2g())) {
                return jM1781tryMaxHeightJN0ABg2;
            }
            long jM1784tryMinWidthJN0ABg2 = m1784tryMinWidthJN0ABg(j, false);
            if (!xu7.m5246equalsimpl0(jM1784tryMinWidthJN0ABg2, aVar2.m5253getZeroYbymL2g())) {
                return jM1784tryMinWidthJN0ABg2;
            }
            long jM1783tryMinHeightJN0ABg2 = m1783tryMinHeightJN0ABg(j, false);
            if (!xu7.m5246equalsimpl0(jM1783tryMinHeightJN0ABg2, aVar2.m5253getZeroYbymL2g())) {
                return jM1783tryMinHeightJN0ABg2;
            }
        }
        return xu7.b.m5253getZeroYbymL2g();
    }

    /* JADX INFO: renamed from: tryMaxHeight-JN-0ABg, reason: not valid java name */
    private final long m1781tryMaxHeightJN0ABg(long j, boolean z) {
        int iRound;
        int iM2961getMaxHeightimpl = ku2.m2961getMaxHeightimpl(j);
        if (iM2961getMaxHeightimpl != Integer.MAX_VALUE && (iRound = Math.round(iM2961getMaxHeightimpl * this.X)) > 0) {
            long jIntSize = yu7.IntSize(iRound, iM2961getMaxHeightimpl);
            if (!z || nu2.m3484isSatisfiedBy4WqzIAM(j, jIntSize)) {
                return jIntSize;
            }
        }
        return xu7.b.m5253getZeroYbymL2g();
    }

    /* JADX INFO: renamed from: tryMaxWidth-JN-0ABg, reason: not valid java name */
    private final long m1782tryMaxWidthJN0ABg(long j, boolean z) {
        int iRound;
        int iM2962getMaxWidthimpl = ku2.m2962getMaxWidthimpl(j);
        if (iM2962getMaxWidthimpl != Integer.MAX_VALUE && (iRound = Math.round(iM2962getMaxWidthimpl / this.X)) > 0) {
            long jIntSize = yu7.IntSize(iM2962getMaxWidthimpl, iRound);
            if (!z || nu2.m3484isSatisfiedBy4WqzIAM(j, jIntSize)) {
                return jIntSize;
            }
        }
        return xu7.b.m5253getZeroYbymL2g();
    }

    /* JADX INFO: renamed from: tryMinHeight-JN-0ABg, reason: not valid java name */
    private final long m1783tryMinHeightJN0ABg(long j, boolean z) {
        int iM2963getMinHeightimpl = ku2.m2963getMinHeightimpl(j);
        int iRound = Math.round(iM2963getMinHeightimpl * this.X);
        if (iRound > 0) {
            long jIntSize = yu7.IntSize(iRound, iM2963getMinHeightimpl);
            if (!z || nu2.m3484isSatisfiedBy4WqzIAM(j, jIntSize)) {
                return jIntSize;
            }
        }
        return xu7.b.m5253getZeroYbymL2g();
    }

    /* JADX INFO: renamed from: tryMinWidth-JN-0ABg, reason: not valid java name */
    private final long m1784tryMinWidthJN0ABg(long j, boolean z) {
        int iM2964getMinWidthimpl = ku2.m2964getMinWidthimpl(j);
        int iRound = Math.round(iM2964getMinWidthimpl / this.X);
        if (iRound > 0) {
            long jIntSize = yu7.IntSize(iM2964getMinWidthimpl, iRound);
            if (!z || nu2.m3484isSatisfiedBy4WqzIAM(j, jIntSize)) {
                return jIntSize;
            }
        }
        return xu7.b.m5253getZeroYbymL2g();
    }

    public final float getAspectRatio() {
        return this.X;
    }

    public final boolean getMatchHeightConstraintsFirst() {
        return this.Y;
    }

    @Override // defpackage.jj8
    public int maxIntrinsicHeight(@dza n08 n08Var, @dza l08 l08Var, int i) {
        return i != Integer.MAX_VALUE ? Math.round(i / this.X) : l08Var.maxIntrinsicHeight(i);
    }

    @Override // defpackage.jj8
    public int maxIntrinsicWidth(@dza n08 n08Var, @dza l08 l08Var, int i) {
        return i != Integer.MAX_VALUE ? Math.round(i * this.X) : l08Var.maxIntrinsicWidth(i);
    }

    @Override // defpackage.jj8
    @dza
    /* JADX INFO: renamed from: measure-3p2s80s */
    public jy9 mo236measure3p2s80s(@dza n nVar, @dza fy9 fy9Var, long j) {
        long jM1780findSizeToXhtMw = m1780findSizeToXhtMw(j);
        if (!xu7.m5246equalsimpl0(jM1780findSizeToXhtMw, xu7.b.m5253getZeroYbymL2g())) {
            j = ku2.b.m2972fixedJhjzzOo(xu7.m5248getWidthimpl(jM1780findSizeToXhtMw), xu7.m5247getHeightimpl(jM1780findSizeToXhtMw));
        }
        t tVarMo1911measureBRTryo0 = fy9Var.mo1911measureBRTryo0(j);
        return n.layout$default(nVar, tVarMo1911measureBRTryo0.getWidth(), tVarMo1911measureBRTryo0.getHeight(), null, new a(tVarMo1911measureBRTryo0), 4, null);
    }

    @Override // defpackage.jj8
    public int minIntrinsicHeight(@dza n08 n08Var, @dza l08 l08Var, int i) {
        return i != Integer.MAX_VALUE ? Math.round(i / this.X) : l08Var.minIntrinsicHeight(i);
    }

    @Override // defpackage.jj8
    public int minIntrinsicWidth(@dza n08 n08Var, @dza l08 l08Var, int i) {
        return i != Integer.MAX_VALUE ? Math.round(i * this.X) : l08Var.minIntrinsicWidth(i);
    }

    public final void setAspectRatio(float f) {
        this.X = f;
    }

    public final void setMatchHeightConstraintsFirst(boolean z) {
        this.Y = z;
    }
}
