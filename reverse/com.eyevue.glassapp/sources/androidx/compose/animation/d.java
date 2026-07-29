package androidx.compose.animation;

import androidx.compose.ui.layout.t;
import defpackage.ah8;
import defpackage.bff;
import defpackage.cqa;
import defpackage.cz3;
import defpackage.ddf;
import defpackage.dl5;
import defpackage.dza;
import defpackage.fy9;
import defpackage.g4f;
import defpackage.gm6;
import defpackage.gu7;
import defpackage.h0c;
import defpackage.hog;
import defpackage.ibh;
import defpackage.j7f;
import defpackage.jm2;
import defpackage.jqa;
import defpackage.jy9;
import defpackage.k1b;
import defpackage.k22;
import defpackage.n5e;
import defpackage.ny;
import defpackage.o7f;
import defpackage.oj8;
import defpackage.om;
import defpackage.oog;
import defpackage.p9f;
import defpackage.qm2;
import defpackage.rk2;
import defpackage.t08;
import defpackage.ti8;
import defpackage.ty;
import defpackage.u1h;
import defpackage.uw2;
import defpackage.xu7;
import defpackage.yu7;

/* JADX INFO: loaded from: classes.dex */
@p9f({"SMAP\nAnimatedContent.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AnimatedContent.kt\nandroidx/compose/animation/AnimatedContentTransitionScopeImpl\n+ 2 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n+ 3 Composer.kt\nandroidx/compose/runtime/ComposerKt\n*L\n1#1,899:1\n81#2:900\n107#2,2:901\n81#2:915\n107#2,2:916\n1223#3,6:903\n1223#3,6:909\n*S KotlinDebug\n*F\n+ 1 AnimatedContent.kt\nandroidx/compose/animation/AnimatedContentTransitionScopeImpl\n*L\n561#1:900\n561#1:901,2\n575#1:915\n575#1:916,2\n575#1:903,6\n587#1:909,6\n*E\n"})
@ddf(parameters = 0)
public final class d<S> implements androidx.compose.animation.c<S> {
    public static final int g = 8;

    @dza
    public final hog<S> a;

    @dza
    public om b;

    @dza
    public ti8 c;

    @dza
    public final jqa d = o7f.mutableStateOf$default(xu7.m5240boximpl(xu7.b.m5253getZeroYbymL2g()), null, 2, null);

    @dza
    public final cqa<S, bff<xu7>> e = n5e.mutableScatterMapOf();

    @k1b
    public bff<xu7> f;

    @p9f({"SMAP\nAnimatedContent.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AnimatedContent.kt\nandroidx/compose/animation/AnimatedContentTransitionScopeImpl$ChildData\n+ 2 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n*L\n1#1,899:1\n81#2:900\n107#2,2:901\n*S KotlinDebug\n*F\n+ 1 AnimatedContent.kt\nandroidx/compose/animation/AnimatedContentTransitionScopeImpl$ChildData\n*L\n602#1:900\n602#1:901,2\n*E\n"})
    @ddf(parameters = 1)
    public static final class a implements h0c {
        public static final int b = 0;

        @dza
        public final jqa a;

        public a(boolean z) {
            this.a = o7f.mutableStateOf$default(Boolean.valueOf(z), null, 2, null);
        }

        /* JADX WARN: Multi-variable type inference failed */
        public final boolean isTarget() {
            return ((Boolean) this.a.getValue()).booleanValue();
        }

        @Override // defpackage.h0c
        @dza
        public Object modifyParentData(@dza cz3 cz3Var, @k1b Object obj) {
            return this;
        }

        public final void setTarget(boolean z) {
            this.a.setValue(Boolean.valueOf(z));
        }
    }

    public final class b extends oj8 {

        @dza
        public final hog<S>.a<xu7, ty> b;

        @dza
        public final bff<g4f> c;

        public static final class a extends ah8 implements gm6<t.a, u1h> {
            public final /* synthetic */ d<S> a;
            public final /* synthetic */ t b;
            public final /* synthetic */ long c;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(d<S> dVar, t tVar, long j) {
                super(1);
                this.a = dVar;
                this.b = tVar;
                this.c = j;
            }

            @Override // defpackage.gm6
            public /* bridge */ /* synthetic */ u1h invoke(t.a aVar) {
                invoke2(aVar);
                return u1h.a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@dza t.a aVar) {
                t.a.m684place70tqf50$default(aVar, this.b, this.a.getContentAlignment().mo2526alignKFBX0sM(yu7.IntSize(this.b.getWidth(), this.b.getHeight()), this.c, ti8.Ltr), 0.0f, 2, null);
            }
        }

        /* JADX INFO: renamed from: androidx.compose.animation.d$b$b, reason: collision with other inner class name */
        public static final class C0031b extends ah8 implements gm6<hog.b<S>, dl5<xu7>> {
            public final /* synthetic */ d<S> a;
            public final /* synthetic */ d<S>.b b;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C0031b(d<S> dVar, d<S>.b bVar) {
                super(1);
                this.a = dVar;
                this.b = bVar;
            }

            @Override // defpackage.gm6
            @dza
            public final dl5<xu7> invoke(@dza hog.b<S> bVar) {
                dl5<xu7> dl5VarMo1918createAnimationSpecTemP2vQ;
                bff<xu7> bffVar = this.a.getTargetSizeMap$animation_release().get(bVar.getInitialState());
                long jM5252unboximpl = bffVar != null ? bffVar.getValue().m5252unboximpl() : xu7.b.m5253getZeroYbymL2g();
                bff<xu7> bffVar2 = this.a.getTargetSizeMap$animation_release().get(bVar.getTargetState());
                long jM5252unboximpl2 = bffVar2 != null ? bffVar2.getValue().m5252unboximpl() : xu7.b.m5253getZeroYbymL2g();
                g4f value = this.b.getSizeTransform().getValue();
                return (value == null || (dl5VarMo1918createAnimationSpecTemP2vQ = value.mo1918createAnimationSpecTemP2vQ(jM5252unboximpl, jM5252unboximpl2)) == null) ? ny.spring$default(0.0f, 0.0f, null, 7, null) : dl5VarMo1918createAnimationSpecTemP2vQ;
            }
        }

        public static final class c extends ah8 implements gm6<S, xu7> {
            public final /* synthetic */ d<S> a;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public c(d<S> dVar) {
                super(1);
                this.a = dVar;
            }

            @Override // defpackage.gm6
            public /* bridge */ /* synthetic */ xu7 invoke(Object obj) {
                return xu7.m5240boximpl(m215invokeYEO4UFw(obj));
            }

            /* JADX INFO: renamed from: invoke-YEO4UFw, reason: not valid java name */
            public final long m215invokeYEO4UFw(S s) {
                bff<xu7> bffVar = this.a.getTargetSizeMap$animation_release().get(s);
                return bffVar != null ? bffVar.getValue().m5252unboximpl() : xu7.b.m5253getZeroYbymL2g();
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        public b(@dza hog<S>.a<xu7, ty> aVar, bff<? extends g4f> bffVar) {
            this.b = aVar;
            this.c = bffVar;
        }

        @dza
        public final hog<S>.a<xu7, ty> getSizeAnimation() {
            return this.b;
        }

        @dza
        public final bff<g4f> getSizeTransform() {
            return this.c;
        }

        @Override // defpackage.hj8
        @dza
        /* JADX INFO: renamed from: measure-3p2s80s, reason: not valid java name */
        public jy9 mo214measure3p2s80s(@dza androidx.compose.ui.layout.n nVar, @dza fy9 fy9Var, long j) {
            t tVarMo1911measureBRTryo0 = fy9Var.mo1911measureBRTryo0(j);
            bff<xu7> bffVarAnimate = this.b.animate(new C0031b(d.this, this), new c(d.this));
            d.this.setAnimatedSize$animation_release(bffVarAnimate);
            long jIntSize = nVar.isLookingAhead() ? yu7.IntSize(tVarMo1911measureBRTryo0.getWidth(), tVarMo1911measureBRTryo0.getHeight()) : bffVarAnimate.getValue().m5252unboximpl();
            return androidx.compose.ui.layout.n.layout$default(nVar, xu7.m5248getWidthimpl(jIntSize), xu7.m5247getHeightimpl(jIntSize), null, new a(d.this, tVarMo1911measureBRTryo0, jIntSize), 4, null);
        }
    }

    public static final class c extends ah8 implements gm6<Integer, Integer> {
        public final /* synthetic */ gm6<Integer, Integer> a;
        public final /* synthetic */ d<S> b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public c(gm6<? super Integer, Integer> gm6Var, d<S> dVar) {
            super(1);
            this.a = gm6Var;
            this.b = dVar;
        }

        @Override // defpackage.gm6
        public /* bridge */ /* synthetic */ Integer invoke(Integer num) {
            return invoke(num.intValue());
        }

        @dza
        public final Integer invoke(int i) {
            return this.a.invoke(Integer.valueOf(xu7.m5248getWidthimpl(this.b.m209getCurrentSizeYbymL2g()) - gu7.m2079getXimpl(this.b.m208calculateOffsetemnUabE(yu7.IntSize(i, i), this.b.m209getCurrentSizeYbymL2g()))));
        }
    }

    /* JADX INFO: renamed from: androidx.compose.animation.d$d, reason: collision with other inner class name */
    public static final class C0032d extends ah8 implements gm6<Integer, Integer> {
        public final /* synthetic */ gm6<Integer, Integer> a;
        public final /* synthetic */ d<S> b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public C0032d(gm6<? super Integer, Integer> gm6Var, d<S> dVar) {
            super(1);
            this.a = gm6Var;
            this.b = dVar;
        }

        @Override // defpackage.gm6
        public /* bridge */ /* synthetic */ Integer invoke(Integer num) {
            return invoke(num.intValue());
        }

        @dza
        public final Integer invoke(int i) {
            return this.a.invoke(Integer.valueOf((-gu7.m2079getXimpl(this.b.m208calculateOffsetemnUabE(yu7.IntSize(i, i), this.b.m209getCurrentSizeYbymL2g()))) - i));
        }
    }

    public static final class e extends ah8 implements gm6<Integer, Integer> {
        public final /* synthetic */ gm6<Integer, Integer> a;
        public final /* synthetic */ d<S> b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public e(gm6<? super Integer, Integer> gm6Var, d<S> dVar) {
            super(1);
            this.a = gm6Var;
            this.b = dVar;
        }

        @Override // defpackage.gm6
        public /* bridge */ /* synthetic */ Integer invoke(Integer num) {
            return invoke(num.intValue());
        }

        @dza
        public final Integer invoke(int i) {
            return this.a.invoke(Integer.valueOf(xu7.m5247getHeightimpl(this.b.m209getCurrentSizeYbymL2g()) - gu7.m2080getYimpl(this.b.m208calculateOffsetemnUabE(yu7.IntSize(i, i), this.b.m209getCurrentSizeYbymL2g()))));
        }
    }

    public static final class f extends ah8 implements gm6<Integer, Integer> {
        public final /* synthetic */ gm6<Integer, Integer> a;
        public final /* synthetic */ d<S> b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public f(gm6<? super Integer, Integer> gm6Var, d<S> dVar) {
            super(1);
            this.a = gm6Var;
            this.b = dVar;
        }

        @Override // defpackage.gm6
        public /* bridge */ /* synthetic */ Integer invoke(Integer num) {
            return invoke(num.intValue());
        }

        @dza
        public final Integer invoke(int i) {
            return this.a.invoke(Integer.valueOf((-gu7.m2080getYimpl(this.b.m208calculateOffsetemnUabE(yu7.IntSize(i, i), this.b.m209getCurrentSizeYbymL2g()))) - i));
        }
    }

    public static final class g extends ah8 implements gm6<Integer, Integer> {
        public final /* synthetic */ d<S> a;
        public final /* synthetic */ gm6<Integer, Integer> b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public g(d<S> dVar, gm6<? super Integer, Integer> gm6Var) {
            super(1);
            this.a = dVar;
            this.b = gm6Var;
        }

        @Override // defpackage.gm6
        public /* bridge */ /* synthetic */ Integer invoke(Integer num) {
            return invoke(num.intValue());
        }

        @dza
        public final Integer invoke(int i) {
            bff bffVar = (bff) this.a.getTargetSizeMap$animation_release().get(this.a.getTransition$animation_release().getTargetState());
            return this.b.invoke(Integer.valueOf((-gu7.m2079getXimpl(this.a.m208calculateOffsetemnUabE(yu7.IntSize(i, i), bffVar != null ? ((xu7) bffVar.getValue()).m5252unboximpl() : xu7.b.m5253getZeroYbymL2g()))) - i));
        }
    }

    public static final class h extends ah8 implements gm6<Integer, Integer> {
        public final /* synthetic */ d<S> a;
        public final /* synthetic */ gm6<Integer, Integer> b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public h(d<S> dVar, gm6<? super Integer, Integer> gm6Var) {
            super(1);
            this.a = dVar;
            this.b = gm6Var;
        }

        @Override // defpackage.gm6
        public /* bridge */ /* synthetic */ Integer invoke(Integer num) {
            return invoke(num.intValue());
        }

        @dza
        public final Integer invoke(int i) {
            bff bffVar = (bff) this.a.getTargetSizeMap$animation_release().get(this.a.getTransition$animation_release().getTargetState());
            long jM5252unboximpl = bffVar != null ? ((xu7) bffVar.getValue()).m5252unboximpl() : xu7.b.m5253getZeroYbymL2g();
            return this.b.invoke(Integer.valueOf((-gu7.m2079getXimpl(this.a.m208calculateOffsetemnUabE(yu7.IntSize(i, i), jM5252unboximpl))) + xu7.m5248getWidthimpl(jM5252unboximpl)));
        }
    }

    public static final class i extends ah8 implements gm6<Integer, Integer> {
        public final /* synthetic */ d<S> a;
        public final /* synthetic */ gm6<Integer, Integer> b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public i(d<S> dVar, gm6<? super Integer, Integer> gm6Var) {
            super(1);
            this.a = dVar;
            this.b = gm6Var;
        }

        @Override // defpackage.gm6
        public /* bridge */ /* synthetic */ Integer invoke(Integer num) {
            return invoke(num.intValue());
        }

        @dza
        public final Integer invoke(int i) {
            bff bffVar = (bff) this.a.getTargetSizeMap$animation_release().get(this.a.getTransition$animation_release().getTargetState());
            return this.b.invoke(Integer.valueOf((-gu7.m2080getYimpl(this.a.m208calculateOffsetemnUabE(yu7.IntSize(i, i), bffVar != null ? ((xu7) bffVar.getValue()).m5252unboximpl() : xu7.b.m5253getZeroYbymL2g()))) - i));
        }
    }

    public static final class j extends ah8 implements gm6<Integer, Integer> {
        public final /* synthetic */ d<S> a;
        public final /* synthetic */ gm6<Integer, Integer> b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public j(d<S> dVar, gm6<? super Integer, Integer> gm6Var) {
            super(1);
            this.a = dVar;
            this.b = gm6Var;
        }

        @Override // defpackage.gm6
        public /* bridge */ /* synthetic */ Integer invoke(Integer num) {
            return invoke(num.intValue());
        }

        @dza
        public final Integer invoke(int i) {
            bff bffVar = (bff) this.a.getTargetSizeMap$animation_release().get(this.a.getTransition$animation_release().getTargetState());
            long jM5252unboximpl = bffVar != null ? ((xu7) bffVar.getValue()).m5252unboximpl() : xu7.b.m5253getZeroYbymL2g();
            return this.b.invoke(Integer.valueOf((-gu7.m2080getYimpl(this.a.m208calculateOffsetemnUabE(yu7.IntSize(i, i), jM5252unboximpl))) + xu7.m5247getHeightimpl(jM5252unboximpl)));
        }
    }

    public d(@dza hog<S> hogVar, @dza om omVar, @dza ti8 ti8Var) {
        this.a = hogVar;
        this.b = omVar;
        this.c = ti8Var;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: calculateOffset-emnUabE, reason: not valid java name */
    public final long m208calculateOffsetemnUabE(long j2, long j3) {
        return getContentAlignment().mo2526alignKFBX0sM(j2, j3, ti8.Ltr);
    }

    private static final boolean createSizeAnimationModifier$lambda$2(jqa<Boolean> jqaVar) {
        return jqaVar.getValue().booleanValue();
    }

    private static final void createSizeAnimationModifier$lambda$3(jqa<Boolean> jqaVar, boolean z) {
        jqaVar.setValue(Boolean.valueOf(z));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: getCurrentSize-YbymL2g, reason: not valid java name */
    public final long m209getCurrentSizeYbymL2g() {
        bff<xu7> bffVar = this.f;
        return bffVar != null ? bffVar.getValue().m5252unboximpl() : m212getMeasuredSizeYbymL2g$animation_release();
    }

    /* JADX INFO: renamed from: isLeft-gWo6LJ4, reason: not valid java name */
    private final boolean m210isLeftgWo6LJ4(int i2) {
        androidx.compose.animation.c.a.C0029a c0029a = androidx.compose.animation.c.a.b;
        return androidx.compose.animation.c.a.m196equalsimpl0(i2, c0029a.m202getLeftDKzdypw()) || (androidx.compose.animation.c.a.m196equalsimpl0(i2, c0029a.m204getStartDKzdypw()) && this.c == ti8.Ltr) || (androidx.compose.animation.c.a.m196equalsimpl0(i2, c0029a.m201getEndDKzdypw()) && this.c == ti8.Rtl);
    }

    /* JADX INFO: renamed from: isRight-gWo6LJ4, reason: not valid java name */
    private final boolean m211isRightgWo6LJ4(int i2) {
        androidx.compose.animation.c.a.C0029a c0029a = androidx.compose.animation.c.a.b;
        return androidx.compose.animation.c.a.m196equalsimpl0(i2, c0029a.m203getRightDKzdypw()) || (androidx.compose.animation.c.a.m196equalsimpl0(i2, c0029a.m204getStartDKzdypw()) && this.c == ti8.Rtl) || (androidx.compose.animation.c.a.m196equalsimpl0(i2, c0029a.m201getEndDKzdypw()) && this.c == ti8.Ltr);
    }

    @dza
    @rk2
    public final androidx.compose.ui.e createSizeAnimationModifier$animation_release(@dza uw2 uw2Var, @k1b jm2 jm2Var, int i2) {
        androidx.compose.ui.e eVar;
        if (qm2.isTraceInProgress()) {
            qm2.traceEventStart(93755870, i2, -1, "androidx.compose.animation.AnimatedContentTransitionScopeImpl.createSizeAnimationModifier (AnimatedContent.kt:573)");
        }
        boolean zChanged = jm2Var.changed(this);
        Object objRememberedValue = jm2Var.rememberedValue();
        if (zChanged || objRememberedValue == jm2.a.getEmpty()) {
            objRememberedValue = o7f.mutableStateOf$default(Boolean.FALSE, null, 2, null);
            jm2Var.updateRememberedValue(objRememberedValue);
        }
        jqa jqaVar = (jqa) objRememberedValue;
        bff bffVarRememberUpdatedState = j7f.rememberUpdatedState(uw2Var.getSizeTransform(), jm2Var, 0);
        if (t08.areEqual(this.a.getCurrentState(), this.a.getTargetState())) {
            createSizeAnimationModifier$lambda$3(jqaVar, false);
        } else if (bffVarRememberUpdatedState.getValue() != null) {
            createSizeAnimationModifier$lambda$3(jqaVar, true);
        }
        if (createSizeAnimationModifier$lambda$2(jqaVar)) {
            jm2Var.startReplaceGroup(249037309);
            hog.a aVarCreateDeferredAnimation = oog.createDeferredAnimation(this.a, ibh.getVectorConverter(xu7.b), null, jm2Var, 0, 2);
            boolean zChanged2 = jm2Var.changed(aVarCreateDeferredAnimation);
            Object objRememberedValue2 = jm2Var.rememberedValue();
            if (zChanged2 || objRememberedValue2 == jm2.a.getEmpty()) {
                g4f g4fVar = (g4f) bffVarRememberUpdatedState.getValue();
                objRememberedValue2 = ((g4fVar == null || g4fVar.getClip()) ? k22.clipToBounds(androidx.compose.ui.e.m0) : androidx.compose.ui.e.m0).then(new b(aVarCreateDeferredAnimation, bffVarRememberUpdatedState));
                jm2Var.updateRememberedValue(objRememberedValue2);
            }
            eVar = (androidx.compose.ui.e) objRememberedValue2;
            jm2Var.endReplaceGroup();
        } else {
            jm2Var.startReplaceGroup(249353726);
            jm2Var.endReplaceGroup();
            this.f = null;
            eVar = androidx.compose.ui.e.m0;
        }
        if (qm2.isTraceInProgress()) {
            qm2.traceEventEnd();
        }
        return eVar;
    }

    @k1b
    public final bff<xu7> getAnimatedSize$animation_release() {
        return this.f;
    }

    @Override // androidx.compose.animation.c
    @dza
    public om getContentAlignment() {
        return this.b;
    }

    @Override // hog.b
    public S getInitialState() {
        return this.a.getSegment().getInitialState();
    }

    @dza
    public final ti8 getLayoutDirection$animation_release() {
        return this.c;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: getMeasuredSize-YbymL2g$animation_release, reason: not valid java name */
    public final long m212getMeasuredSizeYbymL2g$animation_release() {
        return ((xu7) this.d.getValue()).m5252unboximpl();
    }

    @dza
    public final cqa<S, bff<xu7>> getTargetSizeMap$animation_release() {
        return this.e;
    }

    @Override // hog.b
    public S getTargetState() {
        return this.a.getSegment().getTargetState();
    }

    @dza
    public final hog<S> getTransition$animation_release() {
        return this.a;
    }

    public final void setAnimatedSize$animation_release(@k1b bff<xu7> bffVar) {
        this.f = bffVar;
    }

    public void setContentAlignment(@dza om omVar) {
        this.b = omVar;
    }

    public final void setLayoutDirection$animation_release(@dza ti8 ti8Var) {
        this.c = ti8Var;
    }

    /* JADX INFO: renamed from: setMeasuredSize-ozmzZPI$animation_release, reason: not valid java name */
    public final void m213setMeasuredSizeozmzZPI$animation_release(long j2) {
        this.d.setValue(xu7.m5240boximpl(j2));
    }

    @Override // androidx.compose.animation.c
    @dza
    /* JADX INFO: renamed from: slideIntoContainer-mOhB8PU */
    public androidx.compose.animation.g mo191slideIntoContainermOhB8PU(int i2, @dza dl5<gu7> dl5Var, @dza gm6<? super Integer, Integer> gm6Var) {
        if (m210isLeftgWo6LJ4(i2)) {
            return androidx.compose.animation.f.slideInHorizontally(dl5Var, new c(gm6Var, this));
        }
        if (m211isRightgWo6LJ4(i2)) {
            return androidx.compose.animation.f.slideInHorizontally(dl5Var, new C0032d(gm6Var, this));
        }
        androidx.compose.animation.c.a.C0029a c0029a = androidx.compose.animation.c.a.b;
        if (androidx.compose.animation.c.a.m196equalsimpl0(i2, c0029a.m205getUpDKzdypw())) {
            return androidx.compose.animation.f.slideInVertically(dl5Var, new e(gm6Var, this));
        }
        return androidx.compose.animation.c.a.m196equalsimpl0(i2, c0029a.m200getDownDKzdypw()) ? androidx.compose.animation.f.slideInVertically(dl5Var, new f(gm6Var, this)) : androidx.compose.animation.g.a.getNone();
    }

    @Override // androidx.compose.animation.c
    @dza
    /* JADX INFO: renamed from: slideOutOfContainer-mOhB8PU */
    public androidx.compose.animation.h mo192slideOutOfContainermOhB8PU(int i2, @dza dl5<gu7> dl5Var, @dza gm6<? super Integer, Integer> gm6Var) {
        if (m210isLeftgWo6LJ4(i2)) {
            return androidx.compose.animation.f.slideOutHorizontally(dl5Var, new g(this, gm6Var));
        }
        if (m211isRightgWo6LJ4(i2)) {
            return androidx.compose.animation.f.slideOutHorizontally(dl5Var, new h(this, gm6Var));
        }
        androidx.compose.animation.c.a.C0029a c0029a = androidx.compose.animation.c.a.b;
        if (androidx.compose.animation.c.a.m196equalsimpl0(i2, c0029a.m205getUpDKzdypw())) {
            return androidx.compose.animation.f.slideOutVertically(dl5Var, new i(this, gm6Var));
        }
        return androidx.compose.animation.c.a.m196equalsimpl0(i2, c0029a.m200getDownDKzdypw()) ? androidx.compose.animation.f.slideOutVertically(dl5Var, new j(this, gm6Var)) : androidx.compose.animation.h.a.getNone();
    }

    @Override // androidx.compose.animation.c
    @dza
    public uw2 using(@dza uw2 uw2Var, @k1b g4f g4fVar) {
        uw2Var.setSizeTransform$animation_release(g4fVar);
        return uw2Var;
    }
}
