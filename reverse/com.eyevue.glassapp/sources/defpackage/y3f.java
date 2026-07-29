package defpackage;

import androidx.compose.animation.e;
import androidx.compose.ui.layout.n;
import androidx.compose.ui.layout.t;

/* JADX INFO: loaded from: classes.dex */
@p9f({"SMAP\nAnimationModifier.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AnimationModifier.kt\nandroidx/compose/animation/SizeAnimationModifierNode\n+ 2 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n+ 3 IntSize.kt\nandroidx/compose/ui/unit/IntSize\n*L\n1#1,289:1\n81#2:290\n107#2,2:291\n56#3,4:293\n*S KotlinDebug\n*F\n+ 1 AnimationModifier.kt\nandroidx/compose/animation/SizeAnimationModifierNode\n*L\n170#1:290\n170#1:291,2\n198#1:293,4\n*E\n"})
public final class y3f extends nj8 {

    @dza
    public my<xu7> Y;

    @dza
    public om Z;

    @k1b
    public wm6<? super xu7, ? super xu7, u1h> g1;
    public long h1;
    public long i1;
    public boolean j1;

    @dza
    public final jqa k1;

    @ddf(parameters = 0)
    public static final class a {
        public static final int c = 8;

        @dza
        public final qw<xu7, ty> a;
        public long b;

        public /* synthetic */ a(qw qwVar, long j, oo3 oo3Var) {
            this(qwVar, j);
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX INFO: renamed from: copy-O0kMr_c$default, reason: not valid java name */
        public static /* synthetic */ a m5381copyO0kMr_c$default(a aVar, qw qwVar, long j, int i, Object obj) {
            if ((i & 1) != 0) {
                qwVar = aVar.a;
            }
            if ((i & 2) != 0) {
                j = aVar.b;
            }
            return aVar.m5383copyO0kMr_c(qwVar, j);
        }

        @dza
        public final qw<xu7, ty> component1() {
            return this.a;
        }

        /* JADX INFO: renamed from: component2-YbymL2g, reason: not valid java name */
        public final long m5382component2YbymL2g() {
            return this.b;
        }

        @dza
        /* JADX INFO: renamed from: copy-O0kMr_c, reason: not valid java name */
        public final a m5383copyO0kMr_c(@dza qw<xu7, ty> qwVar, long j) {
            return new a(qwVar, j, null);
        }

        public boolean equals(@k1b Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return t08.areEqual(this.a, aVar.a) && xu7.m5246equalsimpl0(this.b, aVar.b);
        }

        @dza
        public final qw<xu7, ty> getAnim() {
            return this.a;
        }

        /* JADX INFO: renamed from: getStartSize-YbymL2g, reason: not valid java name */
        public final long m5384getStartSizeYbymL2g() {
            return this.b;
        }

        public int hashCode() {
            return (this.a.hashCode() * 31) + xu7.m5249hashCodeimpl(this.b);
        }

        /* JADX INFO: renamed from: setStartSize-ozmzZPI, reason: not valid java name */
        public final void m5385setStartSizeozmzZPI(long j) {
            this.b = j;
        }

        @dza
        public String toString() {
            return "AnimData(anim=" + this.a + ", startSize=" + ((Object) xu7.m5251toStringimpl(this.b)) + ')';
        }

        private a(qw<xu7, ty> qwVar, long j) {
            this.a = qwVar;
            this.b = j;
        }
    }

    @si3(c = "androidx.compose.animation.SizeAnimationModifierNode$animateTo$data$1$1", f = "AnimationModifier.kt", i = {}, l = {rb2.i}, m = "invokeSuspend", n = {}, s = {})
    public static final class b extends yrf implements wm6<r13, uy2<? super u1h>, Object> {
        public int a;
        public final /* synthetic */ a b;
        public final /* synthetic */ long c;
        public final /* synthetic */ y3f d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(a aVar, long j, y3f y3fVar, uy2<? super b> uy2Var) {
            super(2, uy2Var);
            this.b = aVar;
            this.c = j;
            this.d = y3fVar;
        }

        @Override // defpackage.wo0
        @dza
        public final uy2<u1h> create(@k1b Object obj, @dza uy2<?> uy2Var) {
            return new b(this.b, this.c, this.d, uy2Var);
        }

        @Override // defpackage.wm6
        @k1b
        public final Object invoke(@dza r13 r13Var, @k1b uy2<? super u1h> uy2Var) {
            return ((b) create(r13Var, uy2Var)).invokeSuspend(u1h.a);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // defpackage.wo0
        @k1b
        public final Object invokeSuspend(@dza Object obj) {
            wm6<xu7, xu7, u1h> listener;
            Object coroutine_suspended = w08.getCOROUTINE_SUSPENDED();
            int i = this.a;
            if (i == 0) {
                opd.throwOnFailure(obj);
                qw<xu7, ty> anim = this.b.getAnim();
                xu7 xu7VarM5240boximpl = xu7.m5240boximpl(this.c);
                my<xu7> animationSpec = this.d.getAnimationSpec();
                this.a = 1;
                obj = qw.animateTo$default(anim, xu7VarM5240boximpl, animationSpec, null, null, this, 12, null);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                opd.throwOnFailure(obj);
            }
            ky kyVar = (ky) obj;
            if (kyVar.getEndReason() == fy.Finished && (listener = this.d.getListener()) != 0) {
                listener.invoke(xu7.m5240boximpl(this.b.m5384getStartSizeYbymL2g()), kyVar.getEndState().getValue());
            }
            return u1h.a;
        }
    }

    public static final class c extends ah8 implements gm6<t.a, u1h> {
        public final /* synthetic */ long b;
        public final /* synthetic */ int c;
        public final /* synthetic */ int d;
        public final /* synthetic */ n e;
        public final /* synthetic */ t f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(long j, int i, int i2, n nVar, t tVar) {
            super(1);
            this.b = j;
            this.c = i;
            this.d = i2;
            this.e = nVar;
            this.f = tVar;
        }

        @Override // defpackage.gm6
        public /* bridge */ /* synthetic */ u1h invoke(t.a aVar) {
            invoke2(aVar);
            return u1h.a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(@dza t.a aVar) {
            t.a.m685placeRelative70tqf50$default(aVar, this.f, y3f.this.getAlignment().mo2526alignKFBX0sM(this.b, yu7.IntSize(this.c, this.d), this.e.getLayoutDirection()), 0.0f, 2, null);
        }
    }

    public /* synthetic */ y3f(my myVar, om omVar, wm6 wm6Var, int i, oo3 oo3Var) {
        this(myVar, (i & 2) != 0 ? om.a.getTopStart() : omVar, (i & 4) != 0 ? null : wm6Var);
    }

    /* JADX INFO: renamed from: setLookaheadConstraints-BRTryo0, reason: not valid java name */
    private final void m5378setLookaheadConstraintsBRTryo0(long j) {
        this.i1 = j;
        this.j1 = true;
    }

    /* JADX INFO: renamed from: targetConstraints-ZezNO4M, reason: not valid java name */
    private final long m5379targetConstraintsZezNO4M(long j) {
        return this.j1 ? this.i1 : j;
    }

    /* JADX INFO: renamed from: animateTo-mzRDjE0, reason: not valid java name */
    public final long m5380animateTomzRDjE0(long j) {
        a animData = getAnimData();
        if (animData != null) {
            boolean z = (xu7.m5246equalsimpl0(j, animData.getAnim().getValue().m5252unboximpl()) || animData.getAnim().isRunning()) ? false : true;
            if (!xu7.m5246equalsimpl0(j, animData.getAnim().getTargetValue().m5252unboximpl()) || z) {
                animData.m5385setStartSizeozmzZPI(animData.getAnim().getValue().m5252unboximpl());
                of1.launch$default(getCoroutineScope(), null, null, new b(animData, j, this, null), 3, null);
            }
        } else {
            animData = new a(new qw(xu7.m5240boximpl(j), ibh.getVectorConverter(xu7.b), xu7.m5240boximpl(yu7.IntSize(1, 1)), null, 8, null), j, null);
        }
        setAnimData(animData);
        return animData.getAnim().getValue().m5252unboximpl();
    }

    @dza
    public final om getAlignment() {
        return this.Z;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @k1b
    public final a getAnimData() {
        return (a) this.k1.getValue();
    }

    @dza
    public final my<xu7> getAnimationSpec() {
        return this.Y;
    }

    @k1b
    public final wm6<xu7, xu7, u1h> getListener() {
        return this.g1;
    }

    @Override // defpackage.jj8
    @dza
    /* JADX INFO: renamed from: measure-3p2s80s */
    public jy9 mo236measure3p2s80s(@dza n nVar, @dza fy9 fy9Var, long j) {
        t tVarMo1911measureBRTryo0;
        long jM3480constrain4WqzIAM;
        if (nVar.isLookingAhead()) {
            m5378setLookaheadConstraintsBRTryo0(j);
            tVarMo1911measureBRTryo0 = fy9Var.mo1911measureBRTryo0(j);
        } else {
            tVarMo1911measureBRTryo0 = fy9Var.mo1911measureBRTryo0(m5379targetConstraintsZezNO4M(j));
        }
        t tVar = tVarMo1911measureBRTryo0;
        long jIntSize = yu7.IntSize(tVar.getWidth(), tVar.getHeight());
        if (nVar.isLookingAhead()) {
            this.h1 = jIntSize;
            jM3480constrain4WqzIAM = jIntSize;
        } else {
            jM3480constrain4WqzIAM = nu2.m3480constrain4WqzIAM(j, m5380animateTomzRDjE0(e.m216isValidozmzZPI(this.h1) ? this.h1 : jIntSize));
        }
        int iM5248getWidthimpl = xu7.m5248getWidthimpl(jM3480constrain4WqzIAM);
        int iM5247getHeightimpl = xu7.m5247getHeightimpl(jM3480constrain4WqzIAM);
        return n.layout$default(nVar, iM5248getWidthimpl, iM5247getHeightimpl, null, new c(jIntSize, iM5248getWidthimpl, iM5247getHeightimpl, nVar, tVar), 4, null);
    }

    @Override // androidx.compose.ui.e.d
    public void onAttach() {
        super.onAttach();
        this.h1 = e.getInvalidSize();
        this.j1 = false;
    }

    @Override // androidx.compose.ui.e.d
    public void onReset() {
        super.onReset();
        setAnimData(null);
    }

    public final void setAlignment(@dza om omVar) {
        this.Z = omVar;
    }

    public final void setAnimData(@k1b a aVar) {
        this.k1.setValue(aVar);
    }

    public final void setAnimationSpec(@dza my<xu7> myVar) {
        this.Y = myVar;
    }

    public final void setListener(@k1b wm6<? super xu7, ? super xu7, u1h> wm6Var) {
        this.g1 = wm6Var;
    }

    public y3f(@dza my<xu7> myVar, @dza om omVar, @k1b wm6<? super xu7, ? super xu7, u1h> wm6Var) {
        this.Y = myVar;
        this.Z = omVar;
        this.g1 = wm6Var;
        this.h1 = e.getInvalidSize();
        this.i1 = nu2.Constraints$default(0, 0, 0, 0, 15, null);
        this.k1 = o7f.mutableStateOf$default(null, null, 2, null);
    }
}
