package defpackage;

import androidx.compose.ui.layout.n;
import androidx.compose.ui.layout.t;

/* JADX INFO: loaded from: classes.dex */
public final class av4 extends nj8 {

    @dza
    public hog<yu4> Y;

    @k1b
    public hog<yu4>.a<xu7, ty> Z;

    @k1b
    public hog<yu4>.a<gu7, ty> g1;

    @k1b
    public hog<yu4>.a<gu7, ty> h1;

    @dza
    public androidx.compose.animation.g i1;

    @dza
    public androidx.compose.animation.h j1;

    @dza
    public dm6<Boolean> k1;

    @dza
    public hx6 l1;
    public boolean m1;

    @k1b
    public om p1;
    public long n1 = androidx.compose.animation.e.getInvalidSize();
    public long o1 = nu2.Constraints$default(0, 0, 0, 0, 15, null);

    @dza
    public final gm6<hog.b<yu4>, dl5<xu7>> q1 = new i();

    @dza
    public final gm6<hog.b<yu4>, dl5<gu7>> r1 = new j();

    public /* synthetic */ class a {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[yu4.values().length];
            try {
                iArr[yu4.Visible.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[yu4.PreEnter.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[yu4.PostExit.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            a = iArr;
        }
    }

    public static final class b extends ah8 implements gm6<t.a, u1h> {
        public final /* synthetic */ t a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(t tVar) {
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

    public static final class c extends ah8 implements gm6<t.a, u1h> {
        public final /* synthetic */ t a;
        public final /* synthetic */ long b;
        public final /* synthetic */ long c;
        public final /* synthetic */ gm6<androidx.compose.ui.graphics.c, u1h> d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public c(t tVar, long j, long j2, gm6<? super androidx.compose.ui.graphics.c, u1h> gm6Var) {
            super(1);
            this.a = tVar;
            this.b = j;
            this.c = j2;
            this.d = gm6Var;
        }

        @Override // defpackage.gm6
        public /* bridge */ /* synthetic */ u1h invoke(t.a aVar) {
            invoke2(aVar);
            return u1h.a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(@dza t.a aVar) {
            aVar.placeWithLayer(this.a, gu7.m2079getXimpl(this.c) + gu7.m2079getXimpl(this.b), gu7.m2080getYimpl(this.c) + gu7.m2080getYimpl(this.b), 0.0f, this.d);
        }
    }

    public static final class d extends ah8 implements gm6<t.a, u1h> {
        public final /* synthetic */ t a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(t tVar) {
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

    public static final class e extends ah8 implements gm6<yu4, xu7> {
        public final /* synthetic */ long b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(long j) {
            super(1);
            this.b = j;
        }

        @Override // defpackage.gm6
        public /* bridge */ /* synthetic */ xu7 invoke(yu4 yu4Var) {
            return xu7.m5240boximpl(m790invokeYEO4UFw(yu4Var));
        }

        /* JADX INFO: renamed from: invoke-YEO4UFw, reason: not valid java name */
        public final long m790invokeYEO4UFw(@dza yu4 yu4Var) {
            return av4.this.m787sizeByStateUzc_VyU(yu4Var, this.b);
        }
    }

    public static final class f extends ah8 implements gm6<hog.b<yu4>, dl5<gu7>> {
        public static final f a = new f();

        public f() {
            super(1);
        }

        @Override // defpackage.gm6
        @dza
        public final dl5<gu7> invoke(@dza hog.b<yu4> bVar) {
            return androidx.compose.animation.f.c;
        }
    }

    public static final class g extends ah8 implements gm6<yu4, gu7> {
        public final /* synthetic */ long b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public g(long j) {
            super(1);
            this.b = j;
        }

        @Override // defpackage.gm6
        public /* bridge */ /* synthetic */ gu7 invoke(yu4 yu4Var) {
            return gu7.m2070boximpl(m791invokeBjo55l4(yu4Var));
        }

        /* JADX INFO: renamed from: invoke-Bjo55l4, reason: not valid java name */
        public final long m791invokeBjo55l4(@dza yu4 yu4Var) {
            return av4.this.m789targetOffsetByStateoFUgxo0(yu4Var, this.b);
        }
    }

    public static final class h extends ah8 implements gm6<yu4, gu7> {
        public final /* synthetic */ long b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public h(long j) {
            super(1);
            this.b = j;
        }

        @Override // defpackage.gm6
        public /* bridge */ /* synthetic */ gu7 invoke(yu4 yu4Var) {
            return gu7.m2070boximpl(m792invokeBjo55l4(yu4Var));
        }

        /* JADX INFO: renamed from: invoke-Bjo55l4, reason: not valid java name */
        public final long m792invokeBjo55l4(@dza yu4 yu4Var) {
            return av4.this.m788slideTargetValueByStateoFUgxo0(yu4Var, this.b);
        }
    }

    public static final class i extends ah8 implements gm6<hog.b<yu4>, dl5<xu7>> {
        public i() {
            super(1);
        }

        @Override // defpackage.gm6
        @dza
        public final dl5<xu7> invoke(@dza hog.b<yu4> bVar) {
            yu4 yu4Var = yu4.PreEnter;
            yu4 yu4Var2 = yu4.Visible;
            dl5<xu7> animationSpec = null;
            if (bVar.isTransitioningTo(yu4Var, yu4Var2)) {
                wr1 changeSize = av4.this.getEnter().getData$animation_release().getChangeSize();
                if (changeSize != null) {
                    animationSpec = changeSize.getAnimationSpec();
                }
            } else if (bVar.isTransitioningTo(yu4Var2, yu4.PostExit)) {
                wr1 changeSize2 = av4.this.getExit().getData$animation_release().getChangeSize();
                if (changeSize2 != null) {
                    animationSpec = changeSize2.getAnimationSpec();
                }
            } else {
                animationSpec = androidx.compose.animation.f.d;
            }
            return animationSpec == null ? androidx.compose.animation.f.d : animationSpec;
        }
    }

    public static final class j extends ah8 implements gm6<hog.b<yu4>, dl5<gu7>> {
        public j() {
            super(1);
        }

        @Override // defpackage.gm6
        @dza
        public final dl5<gu7> invoke(@dza hog.b<yu4> bVar) {
            dl5<gu7> animationSpec;
            dl5<gu7> animationSpec2;
            yu4 yu4Var = yu4.PreEnter;
            yu4 yu4Var2 = yu4.Visible;
            if (bVar.isTransitioningTo(yu4Var, yu4Var2)) {
                o4f slide = av4.this.getEnter().getData$animation_release().getSlide();
                return (slide == null || (animationSpec2 = slide.getAnimationSpec()) == null) ? androidx.compose.animation.f.c : animationSpec2;
            }
            if (!bVar.isTransitioningTo(yu4Var2, yu4.PostExit)) {
                return androidx.compose.animation.f.c;
            }
            o4f slide2 = av4.this.getExit().getData$animation_release().getSlide();
            return (slide2 == null || (animationSpec = slide2.getAnimationSpec()) == null) ? androidx.compose.animation.f.c : animationSpec;
        }
    }

    public av4(@dza hog<yu4> hogVar, @k1b hog<yu4>.a<xu7, ty> aVar, @k1b hog<yu4>.a<gu7, ty> aVar2, @k1b hog<yu4>.a<gu7, ty> aVar3, @dza androidx.compose.animation.g gVar, @dza androidx.compose.animation.h hVar, @dza dm6<Boolean> dm6Var, @dza hx6 hx6Var) {
        this.Y = hogVar;
        this.Z = aVar;
        this.g1 = aVar2;
        this.h1 = aVar3;
        this.i1 = gVar;
        this.j1 = hVar;
        this.k1 = dm6Var;
        this.l1 = hx6Var;
    }

    /* JADX INFO: renamed from: setLookaheadConstraints-BRTryo0, reason: not valid java name */
    private final void m786setLookaheadConstraintsBRTryo0(long j2) {
        this.m1 = true;
        this.o1 = j2;
    }

    @k1b
    public final om getAlignment() {
        om alignment;
        if (this.Y.getSegment().isTransitioningTo(yu4.PreEnter, yu4.Visible)) {
            wr1 changeSize = this.i1.getData$animation_release().getChangeSize();
            if (changeSize == null || (alignment = changeSize.getAlignment()) == null) {
                wr1 changeSize2 = this.j1.getData$animation_release().getChangeSize();
                if (changeSize2 != null) {
                    return changeSize2.getAlignment();
                }
                return null;
            }
        } else {
            wr1 changeSize3 = this.j1.getData$animation_release().getChangeSize();
            if (changeSize3 == null || (alignment = changeSize3.getAlignment()) == null) {
                wr1 changeSize4 = this.i1.getData$animation_release().getChangeSize();
                if (changeSize4 != null) {
                    return changeSize4.getAlignment();
                }
                return null;
            }
        }
        return alignment;
    }

    @k1b
    public final om getCurrentAlignment() {
        return this.p1;
    }

    @dza
    public final androidx.compose.animation.g getEnter() {
        return this.i1;
    }

    @dza
    public final androidx.compose.animation.h getExit() {
        return this.j1;
    }

    @dza
    public final hx6 getGraphicsLayerBlock() {
        return this.l1;
    }

    @k1b
    public final hog<yu4>.a<gu7, ty> getOffsetAnimation() {
        return this.g1;
    }

    @k1b
    public final hog<yu4>.a<xu7, ty> getSizeAnimation() {
        return this.Z;
    }

    @dza
    public final gm6<hog.b<yu4>, dl5<xu7>> getSizeTransitionSpec() {
        return this.q1;
    }

    @k1b
    public final hog<yu4>.a<gu7, ty> getSlideAnimation() {
        return this.h1;
    }

    @dza
    public final gm6<hog.b<yu4>, dl5<gu7>> getSlideSpec() {
        return this.r1;
    }

    @dza
    public final hog<yu4> getTransition() {
        return this.Y;
    }

    @dza
    public final dm6<Boolean> isEnabled() {
        return this.k1;
    }

    @Override // defpackage.jj8
    @dza
    /* JADX INFO: renamed from: measure-3p2s80s */
    public jy9 mo236measure3p2s80s(@dza n nVar, @dza fy9 fy9Var, long j2) {
        bff<gu7> bffVarAnimate;
        bff<gu7> bffVarAnimate2;
        if (this.Y.getCurrentState() == this.Y.getTargetState()) {
            this.p1 = null;
        } else if (this.p1 == null) {
            om alignment = getAlignment();
            if (alignment == null) {
                alignment = om.a.getTopStart();
            }
            this.p1 = alignment;
        }
        if (nVar.isLookingAhead()) {
            t tVarMo1911measureBRTryo0 = fy9Var.mo1911measureBRTryo0(j2);
            long jIntSize = yu7.IntSize(tVarMo1911measureBRTryo0.getWidth(), tVarMo1911measureBRTryo0.getHeight());
            this.n1 = jIntSize;
            m786setLookaheadConstraintsBRTryo0(j2);
            return n.layout$default(nVar, xu7.m5248getWidthimpl(jIntSize), xu7.m5247getHeightimpl(jIntSize), null, new b(tVarMo1911measureBRTryo0), 4, null);
        }
        if (!this.k1.invoke().booleanValue()) {
            t tVarMo1911measureBRTryo1 = fy9Var.mo1911measureBRTryo0(j2);
            return n.layout$default(nVar, tVarMo1911measureBRTryo1.getWidth(), tVarMo1911measureBRTryo1.getHeight(), null, new d(tVarMo1911measureBRTryo1), 4, null);
        }
        gm6<androidx.compose.ui.graphics.c, u1h> gm6VarInit = this.l1.init();
        t tVarMo1911measureBRTryo2 = fy9Var.mo1911measureBRTryo0(j2);
        long jIntSize2 = yu7.IntSize(tVarMo1911measureBRTryo2.getWidth(), tVarMo1911measureBRTryo2.getHeight());
        long j3 = androidx.compose.animation.e.m216isValidozmzZPI(this.n1) ? this.n1 : jIntSize2;
        hog<yu4>.a<xu7, ty> aVar = this.Z;
        bff<xu7> bffVarAnimate3 = aVar != null ? aVar.animate(this.q1, new e(j3)) : null;
        if (bffVarAnimate3 != null) {
            jIntSize2 = bffVarAnimate3.getValue().m5252unboximpl();
        }
        long jM3480constrain4WqzIAM = nu2.m3480constrain4WqzIAM(j2, jIntSize2);
        hog<yu4>.a<gu7, ty> aVar2 = this.g1;
        long jM2089getZeronOccac = (aVar2 == null || (bffVarAnimate2 = aVar2.animate(f.a, new g(j3))) == null) ? gu7.b.m2089getZeronOccac() : bffVarAnimate2.getValue().m2088unboximpl();
        hog<yu4>.a<gu7, ty> aVar3 = this.h1;
        long jM2089getZeronOccac2 = (aVar3 == null || (bffVarAnimate = aVar3.animate(this.r1, new h(j3))) == null) ? gu7.b.m2089getZeronOccac() : bffVarAnimate.getValue().m2088unboximpl();
        om omVar = this.p1;
        return n.layout$default(nVar, xu7.m5248getWidthimpl(jM3480constrain4WqzIAM), xu7.m5247getHeightimpl(jM3480constrain4WqzIAM), null, new c(tVarMo1911measureBRTryo2, gu7.m2083plusqkQi6aY(omVar != null ? omVar.mo2526alignKFBX0sM(j3, jM3480constrain4WqzIAM, ti8.Ltr) : gu7.b.m2089getZeronOccac(), jM2089getZeronOccac2), jM2089getZeronOccac, gm6VarInit), 4, null);
    }

    @Override // androidx.compose.ui.e.d
    public void onAttach() {
        super.onAttach();
        this.m1 = false;
        this.n1 = androidx.compose.animation.e.getInvalidSize();
    }

    public final void setCurrentAlignment(@k1b om omVar) {
        this.p1 = omVar;
    }

    public final void setEnabled(@dza dm6<Boolean> dm6Var) {
        this.k1 = dm6Var;
    }

    public final void setEnter(@dza androidx.compose.animation.g gVar) {
        this.i1 = gVar;
    }

    public final void setExit(@dza androidx.compose.animation.h hVar) {
        this.j1 = hVar;
    }

    public final void setGraphicsLayerBlock(@dza hx6 hx6Var) {
        this.l1 = hx6Var;
    }

    public final void setOffsetAnimation(@k1b hog<yu4>.a<gu7, ty> aVar) {
        this.g1 = aVar;
    }

    public final void setSizeAnimation(@k1b hog<yu4>.a<xu7, ty> aVar) {
        this.Z = aVar;
    }

    public final void setSlideAnimation(@k1b hog<yu4>.a<gu7, ty> aVar) {
        this.h1 = aVar;
    }

    public final void setTransition(@dza hog<yu4> hogVar) {
        this.Y = hogVar;
    }

    /* JADX INFO: renamed from: sizeByState-Uzc_VyU, reason: not valid java name */
    public final long m787sizeByStateUzc_VyU(@dza yu4 yu4Var, long j2) {
        gm6<xu7, xu7> size;
        gm6<xu7, xu7> size2;
        int i2 = a.a[yu4Var.ordinal()];
        if (i2 == 1) {
            return j2;
        }
        if (i2 == 2) {
            wr1 changeSize = this.i1.getData$animation_release().getChangeSize();
            return (changeSize == null || (size = changeSize.getSize()) == null) ? j2 : size.invoke(xu7.m5240boximpl(j2)).m5252unboximpl();
        }
        if (i2 != 3) {
            throw new ixa();
        }
        wr1 changeSize2 = this.j1.getData$animation_release().getChangeSize();
        return (changeSize2 == null || (size2 = changeSize2.getSize()) == null) ? j2 : size2.invoke(xu7.m5240boximpl(j2)).m5252unboximpl();
    }

    /* JADX INFO: renamed from: slideTargetValueByState-oFUgxo0, reason: not valid java name */
    public final long m788slideTargetValueByStateoFUgxo0(@dza yu4 yu4Var, long j2) {
        gm6<xu7, gu7> slideOffset;
        gm6<xu7, gu7> slideOffset2;
        o4f slide = this.i1.getData$animation_release().getSlide();
        long jM2089getZeronOccac = (slide == null || (slideOffset2 = slide.getSlideOffset()) == null) ? gu7.b.m2089getZeronOccac() : slideOffset2.invoke(xu7.m5240boximpl(j2)).m2088unboximpl();
        o4f slide2 = this.j1.getData$animation_release().getSlide();
        long jM2089getZeronOccac2 = (slide2 == null || (slideOffset = slide2.getSlideOffset()) == null) ? gu7.b.m2089getZeronOccac() : slideOffset.invoke(xu7.m5240boximpl(j2)).m2088unboximpl();
        int i2 = a.a[yu4Var.ordinal()];
        if (i2 == 1) {
            return gu7.b.m2089getZeronOccac();
        }
        if (i2 == 2) {
            return jM2089getZeronOccac;
        }
        if (i2 == 3) {
            return jM2089getZeronOccac2;
        }
        throw new ixa();
    }

    /* JADX INFO: renamed from: targetOffsetByState-oFUgxo0, reason: not valid java name */
    public final long m789targetOffsetByStateoFUgxo0(@dza yu4 yu4Var, long j2) {
        int i2;
        if (this.p1 != null && getAlignment() != null && !t08.areEqual(this.p1, getAlignment()) && (i2 = a.a[yu4Var.ordinal()]) != 1 && i2 != 2) {
            if (i2 != 3) {
                throw new ixa();
            }
            wr1 changeSize = this.j1.getData$animation_release().getChangeSize();
            if (changeSize == null) {
                return gu7.b.m2089getZeronOccac();
            }
            long jM5252unboximpl = changeSize.getSize().invoke(xu7.m5240boximpl(j2)).m5252unboximpl();
            om alignment = getAlignment();
            t08.checkNotNull(alignment);
            ti8 ti8Var = ti8.Ltr;
            long jMo2526alignKFBX0sM = alignment.mo2526alignKFBX0sM(j2, jM5252unboximpl, ti8Var);
            om omVar = this.p1;
            t08.checkNotNull(omVar);
            return gu7.m2082minusqkQi6aY(jMo2526alignKFBX0sM, omVar.mo2526alignKFBX0sM(j2, jM5252unboximpl, ti8Var));
        }
        return gu7.b.m2089getZeronOccac();
    }
}
