package defpackage;

import androidx.compose.ui.e;
import androidx.compose.ui.layout.n;
import androidx.compose.ui.layout.t;

/* JADX INFO: loaded from: classes.dex */
@p9f({"SMAP\nPainterModifier.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PainterModifier.kt\nandroidx/compose/ui/draw/PainterNode\n+ 2 Size.kt\nandroidx/compose/ui/geometry/SizeKt\n+ 3 InlineClassHelper.jvm.kt\nandroidx/compose/ui/util/InlineClassHelper_jvmKt\n+ 4 DrawScope.kt\nandroidx/compose/ui/graphics/drawscope/DrawScopeKt\n*L\n1#1,362:1\n198#2:363\n26#3:364\n26#3:365\n26#3:366\n26#3:367\n26#3:368\n26#3:369\n128#4,7:370\n*S KotlinDebug\n*F\n+ 1 PainterModifier.kt\nandroidx/compose/ui/draw/PainterNode\n*L\n163#1:363\n273#1:364\n280#1:365\n299#1:366\n300#1:367\n329#1:368\n330#1:369\n341#1:370,7\n*E\n"})
public final class wvb extends e.d implements jj8, th4 {

    @dza
    public vvb X;
    public boolean Y;

    @dza
    public om Z;

    @dza
    public rw2 g1;
    public float h1;

    @k1b
    public j92 i1;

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

    public /* synthetic */ wvb(vvb vvbVar, boolean z, om omVar, rw2 rw2Var, float f, j92 j92Var, int i, oo3 oo3Var) {
        this(vvbVar, z, (i & 4) != 0 ? om.a.getCenter() : omVar, (i & 8) != 0 ? rw2.a.getInside() : rw2Var, (i & 16) != 0 ? 1.0f : f, (i & 32) != 0 ? null : j92Var);
    }

    /* JADX INFO: renamed from: calculateScaledSize-E7KxVPU, reason: not valid java name */
    private final long m5146calculateScaledSizeE7KxVPU(long j) {
        if (!getUseIntrinsicSize()) {
            return j;
        }
        long jSize = c4f.Size(!m5148hasSpecifiedAndFiniteWidthuvyYCjk(this.X.mo3843getIntrinsicSizeNHjbRc()) ? v3f.m4818getWidthimpl(j) : v3f.m4818getWidthimpl(this.X.mo3843getIntrinsicSizeNHjbRc()), !m5147hasSpecifiedAndFiniteHeightuvyYCjk(this.X.mo3843getIntrinsicSizeNHjbRc()) ? v3f.m4815getHeightimpl(j) : v3f.m4815getHeightimpl(this.X.mo3843getIntrinsicSizeNHjbRc()));
        return (v3f.m4818getWidthimpl(j) == 0.0f || v3f.m4815getHeightimpl(j) == 0.0f) ? v3f.b.m4827getZeroNHjbRc() : b4e.m866timesUQTWf7w(jSize, this.g1.mo1085computeScaleFactorH7hwNQA(jSize, j));
    }

    private final boolean getUseIntrinsicSize() {
        return this.Y && this.X.mo3843getIntrinsicSizeNHjbRc() != rp7.d;
    }

    /* JADX INFO: renamed from: hasSpecifiedAndFiniteHeight-uvyYCjk, reason: not valid java name */
    private final boolean m5147hasSpecifiedAndFiniteHeightuvyYCjk(long j) {
        if (!v3f.m4814equalsimpl0(j, v3f.b.m4826getUnspecifiedNHjbRc())) {
            float fM4815getHeightimpl = v3f.m4815getHeightimpl(j);
            if (!Float.isInfinite(fM4815getHeightimpl) && !Float.isNaN(fM4815getHeightimpl)) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: hasSpecifiedAndFiniteWidth-uvyYCjk, reason: not valid java name */
    private final boolean m5148hasSpecifiedAndFiniteWidthuvyYCjk(long j) {
        if (!v3f.m4814equalsimpl0(j, v3f.b.m4826getUnspecifiedNHjbRc())) {
            float fM4818getWidthimpl = v3f.m4818getWidthimpl(j);
            if (!Float.isInfinite(fM4818getWidthimpl) && !Float.isNaN(fM4818getWidthimpl)) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: modifyConstraints-ZezNO4M, reason: not valid java name */
    private final long m5149modifyConstraintsZezNO4M(long j) {
        boolean z = false;
        boolean z2 = ku2.m2958getHasBoundedWidthimpl(j) && ku2.m2957getHasBoundedHeightimpl(j);
        if (ku2.m2960getHasFixedWidthimpl(j) && ku2.m2959getHasFixedHeightimpl(j)) {
            z = true;
        }
        if ((!getUseIntrinsicSize() && z2) || z) {
            return ku2.m2953copyZbe2FdA$default(j, ku2.m2962getMaxWidthimpl(j), 0, ku2.m2961getMaxHeightimpl(j), 0, 10, null);
        }
        long jMo3843getIntrinsicSizeNHjbRc = this.X.mo3843getIntrinsicSizeNHjbRc();
        long jM5146calculateScaledSizeE7KxVPU = m5146calculateScaledSizeE7KxVPU(c4f.Size(nu2.m3483constrainWidthK40F9xA(j, m5148hasSpecifiedAndFiniteWidthuvyYCjk(jMo3843getIntrinsicSizeNHjbRc) ? Math.round(v3f.m4818getWidthimpl(jMo3843getIntrinsicSizeNHjbRc)) : ku2.m2964getMinWidthimpl(j)), nu2.m3482constrainHeightK40F9xA(j, m5147hasSpecifiedAndFiniteHeightuvyYCjk(jMo3843getIntrinsicSizeNHjbRc) ? Math.round(v3f.m4815getHeightimpl(jMo3843getIntrinsicSizeNHjbRc)) : ku2.m2963getMinHeightimpl(j))));
        return ku2.m2953copyZbe2FdA$default(j, nu2.m3483constrainWidthK40F9xA(j, Math.round(v3f.m4818getWidthimpl(jM5146calculateScaledSizeE7KxVPU))), 0, nu2.m3482constrainHeightK40F9xA(j, Math.round(v3f.m4815getHeightimpl(jM5146calculateScaledSizeE7KxVPU))), 0, 10, null);
    }

    @Override // defpackage.th4
    public void draw(@dza lv2 lv2Var) {
        long jMo3843getIntrinsicSizeNHjbRc = this.X.mo3843getIntrinsicSizeNHjbRc();
        long jSize = c4f.Size(m5148hasSpecifiedAndFiniteWidthuvyYCjk(jMo3843getIntrinsicSizeNHjbRc) ? v3f.m4818getWidthimpl(jMo3843getIntrinsicSizeNHjbRc) : v3f.m4818getWidthimpl(lv2Var.mo4389getSizeNHjbRc()), m5147hasSpecifiedAndFiniteHeightuvyYCjk(jMo3843getIntrinsicSizeNHjbRc) ? v3f.m4815getHeightimpl(jMo3843getIntrinsicSizeNHjbRc) : v3f.m4815getHeightimpl(lv2Var.mo4389getSizeNHjbRc()));
        long jM4827getZeroNHjbRc = (v3f.m4818getWidthimpl(lv2Var.mo4389getSizeNHjbRc()) == 0.0f || v3f.m4815getHeightimpl(lv2Var.mo4389getSizeNHjbRc()) == 0.0f) ? v3f.b.m4827getZeroNHjbRc() : b4e.m866timesUQTWf7w(jSize, this.g1.mo1085computeScaleFactorH7hwNQA(jSize, lv2Var.mo4389getSizeNHjbRc()));
        long jMo2526alignKFBX0sM = this.Z.mo2526alignKFBX0sM(yu7.IntSize(Math.round(v3f.m4818getWidthimpl(jM4827getZeroNHjbRc)), Math.round(v3f.m4815getHeightimpl(jM4827getZeroNHjbRc))), yu7.IntSize(Math.round(v3f.m4818getWidthimpl(lv2Var.mo4389getSizeNHjbRc())), Math.round(v3f.m4815getHeightimpl(lv2Var.mo4389getSizeNHjbRc()))), lv2Var.getLayoutDirection());
        float fM2079getXimpl = gu7.m2079getXimpl(jMo2526alignKFBX0sM);
        float fM2080getYimpl = gu7.m2080getYimpl(jMo2526alignKFBX0sM);
        lv2Var.getDrawContext().getTransform().translate(fM2079getXimpl, fM2080getYimpl);
        try {
            this.X.m4974drawx_KDEd0(lv2Var, jM4827getZeroNHjbRc, this.h1, this.i1);
            lv2Var.getDrawContext().getTransform().translate(-fM2079getXimpl, -fM2080getYimpl);
            lv2Var.drawContent();
        } catch (Throwable th) {
            lv2Var.getDrawContext().getTransform().translate(-fM2079getXimpl, -fM2080getYimpl);
            throw th;
        }
    }

    @dza
    public final om getAlignment() {
        return this.Z;
    }

    public final float getAlpha() {
        return this.h1;
    }

    @k1b
    public final j92 getColorFilter() {
        return this.i1;
    }

    @dza
    public final rw2 getContentScale() {
        return this.g1;
    }

    @dza
    public final vvb getPainter() {
        return this.X;
    }

    @Override // androidx.compose.ui.e.d
    public boolean getShouldAutoInvalidate() {
        return false;
    }

    public final boolean getSizeToIntrinsics() {
        return this.Y;
    }

    @Override // defpackage.jj8
    public int maxIntrinsicHeight(@dza n08 n08Var, @dza l08 l08Var, int i) {
        if (!getUseIntrinsicSize()) {
            return l08Var.maxIntrinsicHeight(i);
        }
        long jM5149modifyConstraintsZezNO4M = m5149modifyConstraintsZezNO4M(nu2.Constraints$default(0, i, 0, 0, 13, null));
        return Math.max(ku2.m2963getMinHeightimpl(jM5149modifyConstraintsZezNO4M), l08Var.maxIntrinsicHeight(i));
    }

    @Override // defpackage.jj8
    public int maxIntrinsicWidth(@dza n08 n08Var, @dza l08 l08Var, int i) {
        if (!getUseIntrinsicSize()) {
            return l08Var.maxIntrinsicWidth(i);
        }
        long jM5149modifyConstraintsZezNO4M = m5149modifyConstraintsZezNO4M(nu2.Constraints$default(0, 0, 0, i, 7, null));
        return Math.max(ku2.m2964getMinWidthimpl(jM5149modifyConstraintsZezNO4M), l08Var.maxIntrinsicWidth(i));
    }

    @Override // defpackage.jj8
    @dza
    /* JADX INFO: renamed from: measure-3p2s80s */
    public jy9 mo236measure3p2s80s(@dza n nVar, @dza fy9 fy9Var, long j) {
        t tVarMo1911measureBRTryo0 = fy9Var.mo1911measureBRTryo0(m5149modifyConstraintsZezNO4M(j));
        return n.layout$default(nVar, tVarMo1911measureBRTryo0.getWidth(), tVarMo1911measureBRTryo0.getHeight(), null, new a(tVarMo1911measureBRTryo0), 4, null);
    }

    @Override // defpackage.jj8
    public int minIntrinsicHeight(@dza n08 n08Var, @dza l08 l08Var, int i) {
        if (!getUseIntrinsicSize()) {
            return l08Var.minIntrinsicHeight(i);
        }
        long jM5149modifyConstraintsZezNO4M = m5149modifyConstraintsZezNO4M(nu2.Constraints$default(0, i, 0, 0, 13, null));
        return Math.max(ku2.m2963getMinHeightimpl(jM5149modifyConstraintsZezNO4M), l08Var.minIntrinsicHeight(i));
    }

    @Override // defpackage.jj8
    public int minIntrinsicWidth(@dza n08 n08Var, @dza l08 l08Var, int i) {
        if (!getUseIntrinsicSize()) {
            return l08Var.minIntrinsicWidth(i);
        }
        long jM5149modifyConstraintsZezNO4M = m5149modifyConstraintsZezNO4M(nu2.Constraints$default(0, 0, 0, i, 7, null));
        return Math.max(ku2.m2964getMinWidthimpl(jM5149modifyConstraintsZezNO4M), l08Var.minIntrinsicWidth(i));
    }

    public final void setAlignment(@dza om omVar) {
        this.Z = omVar;
    }

    public final void setAlpha(float f) {
        this.h1 = f;
    }

    public final void setColorFilter(@k1b j92 j92Var) {
        this.i1 = j92Var;
    }

    public final void setContentScale(@dza rw2 rw2Var) {
        this.g1 = rw2Var;
    }

    public final void setPainter(@dza vvb vvbVar) {
        this.X = vvbVar;
    }

    public final void setSizeToIntrinsics(boolean z) {
        this.Y = z;
    }

    @dza
    public String toString() {
        return "PainterModifier(painter=" + this.X + ", sizeToIntrinsics=" + this.Y + ", alignment=" + this.Z + ", alpha=" + this.h1 + ", colorFilter=" + this.i1 + ')';
    }

    public wvb(@dza vvb vvbVar, boolean z, @dza om omVar, @dza rw2 rw2Var, float f, @k1b j92 j92Var) {
        this.X = vvbVar;
        this.Y = z;
        this.Z = omVar;
        this.g1 = rw2Var;
        this.h1 = f;
        this.i1 = j92Var;
    }
}
