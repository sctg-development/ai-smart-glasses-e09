package androidx.compose.foundation;

import androidx.compose.ui.layout.n;
import androidx.compose.ui.layout.t;
import defpackage.ah8;
import defpackage.bff;
import defpackage.dm6;
import defpackage.dza;
import defpackage.fb1;
import defpackage.fq9;
import defpackage.fy9;
import defpackage.gm6;
import defpackage.iu5;
import defpackage.ixa;
import defpackage.j7f;
import defpackage.jj8;
import defpackage.jqa;
import defpackage.jy9;
import defpackage.k1b;
import defpackage.ku2;
import defpackage.l08;
import defpackage.lv2;
import defpackage.m22;
import defpackage.mf1;
import defpackage.mv5;
import defpackage.my;
import defpackage.n08;
import defpackage.nu2;
import defpackage.o7f;
import defpackage.of1;
import defpackage.oo3;
import defpackage.opd;
import defpackage.p9f;
import defpackage.ph4;
import defpackage.qb6;
import defpackage.qw;
import defpackage.r13;
import defpackage.s68;
import defpackage.si3;
import defpackage.sy;
import defpackage.th4;
import defpackage.ti8;
import defpackage.u1h;
import defpackage.uoa;
import defpackage.uy2;
import defpackage.v3f;
import defpackage.v6f;
import defpackage.va6;
import defpackage.vh9;
import defpackage.w08;
import defpackage.wm6;
import defpackage.xw;
import defpackage.xw3;
import defpackage.yf4;
import defpackage.yq5;
import defpackage.yrf;
import java.util.concurrent.CancellationException;

/* JADX INFO: loaded from: classes.dex */
@p9f({"SMAP\nBasicMarquee.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BasicMarquee.kt\nandroidx/compose/foundation/MarqueeModifierNode\n+ 2 SnapshotIntState.kt\nandroidx/compose/runtime/SnapshotIntStateKt__SnapshotIntStateKt\n+ 3 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n+ 4 DrawScope.kt\nandroidx/compose/ui/graphics/drawscope/DrawScopeKt\n*L\n1#1,507:1\n75#2:508\n108#2,2:509\n75#2:511\n108#2,2:512\n81#3:514\n107#3,2:515\n81#3:517\n107#3,2:518\n81#3:520\n107#3,2:521\n81#3:523\n225#4,8:524\n272#4,9:532\n123#4,12:541\n282#4,4:553\n*S KotlinDebug\n*F\n+ 1 BasicMarquee.kt\nandroidx/compose/foundation/MarqueeModifierNode\n*L\n213#1:508\n213#1:509,2\n214#1:511\n214#1:512,2\n215#1:514\n215#1:515,2\n217#1:517\n217#1:518,2\n218#1:520\n218#1:521,2\n226#1:523\n325#1:524,8\n325#1:532,9\n335#1:541,12\n325#1:553,4\n*E\n"})
public final class i extends androidx.compose.ui.e.d implements jj8, th4, va6 {
    public int X;
    public int Y;
    public int Z;
    public float g1;

    @dza
    public final uoa h1;

    @dza
    public final uoa i1;

    @dza
    public final jqa j1;

    @k1b
    public s68 k1;

    @dza
    public final jqa l1;

    @dza
    public final jqa m1;

    @dza
    public final qw<Float, sy> n1;

    @dza
    public final bff o1;

    public /* synthetic */ class a {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[ti8.values().length];
            try {
                iArr[ti8.Ltr.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[ti8.Rtl.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            a = iArr;
        }
    }

    public static final class b extends ah8 implements gm6<t.a, u1h> {
        public final /* synthetic */ t a;
        public final /* synthetic */ i b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(t tVar, i iVar) {
            super(1);
            this.a = tVar;
            this.b = iVar;
        }

        @Override // defpackage.gm6
        public /* bridge */ /* synthetic */ u1h invoke(t.a aVar) {
            invoke2(aVar);
            return u1h.a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(@dza t.a aVar) {
            t.a.placeWithLayer$default(aVar, this.a, fq9.roundToInt((-((Number) this.b.n1.getValue()).floatValue()) * this.b.getDirection()), 0, 0.0f, (gm6) null, 12, (Object) null);
        }
    }

    @si3(c = "androidx.compose.foundation.MarqueeModifierNode$restartAnimation$1", f = "BasicMarquee.kt", i = {}, l = {348, 349}, m = "invokeSuspend", n = {}, s = {})
    public static final class c extends yrf implements wm6<r13, uy2<? super u1h>, Object> {
        public int a;
        public final /* synthetic */ s68 b;
        public final /* synthetic */ i c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(s68 s68Var, i iVar, uy2<? super c> uy2Var) {
            super(2, uy2Var);
            this.b = s68Var;
            this.c = iVar;
        }

        @Override // defpackage.wo0
        @dza
        public final uy2<u1h> create(@k1b Object obj, @dza uy2<?> uy2Var) {
            return new c(this.b, this.c, uy2Var);
        }

        @Override // defpackage.wm6
        @k1b
        public final Object invoke(@dza r13 r13Var, @k1b uy2<? super u1h> uy2Var) {
            return ((c) create(r13Var, uy2Var)).invokeSuspend(u1h.a);
        }

        @Override // defpackage.wo0
        @k1b
        public final Object invokeSuspend(@dza Object obj) {
            Object coroutine_suspended = w08.getCOROUTINE_SUSPENDED();
            int i = this.a;
            if (i != 0) {
                if (i == 1) {
                    opd.throwOnFailure(obj);
                } else {
                    if (i != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    opd.throwOnFailure(obj);
                }
                return u1h.a;
            }
            opd.throwOnFailure(obj);
            s68 s68Var = this.b;
            if (s68Var != null) {
                this.a = 1;
                if (s68Var.join(this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            i iVar = this.c;
            this.a = 2;
            if (iVar.runAnimation(this) == coroutine_suspended) {
                return coroutine_suspended;
            }
            return u1h.a;
        }
    }

    @si3(c = "androidx.compose.foundation.MarqueeModifierNode$runAnimation$2", f = "BasicMarquee.kt", i = {}, l = {370}, m = "invokeSuspend", n = {}, s = {})
    public static final class d extends yrf implements wm6<r13, uy2<? super u1h>, Object> {
        public int a;

        public static final class a extends ah8 implements dm6<Float> {
            public final /* synthetic */ i a;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(i iVar) {
                super(0);
                this.a = iVar;
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // defpackage.dm6
            @k1b
            public final Float invoke() {
                if (this.a.getContentWidth() <= this.a.getContainerWidth()) {
                    return null;
                }
                if (!h.m311equalsimpl0(this.a.m317getAnimationModeZbEOnfQ(), h.b.m316getWhileFocusedZbEOnfQ()) || this.a.getHasFocus()) {
                    return Float.valueOf(this.a.getContentWidth() + this.a.getSpacingPx());
                }
                return null;
            }
        }

        @si3(c = "androidx.compose.foundation.MarqueeModifierNode$runAnimation$2$2", f = "BasicMarquee.kt", i = {0, 0}, l = {383, 385, 389, 389}, m = "invokeSuspend", n = {"contentWithSpacingWidth", "spec"}, s = {"L$0", "L$1"})
        public static final class b extends yrf implements wm6<Float, uy2<? super u1h>, Object> {
            public Object a;
            public int b;
            public /* synthetic */ Object c;
            public final /* synthetic */ i d;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public b(i iVar, uy2<? super b> uy2Var) {
                super(2, uy2Var);
                this.d = iVar;
            }

            @Override // defpackage.wo0
            @dza
            public final uy2<u1h> create(@k1b Object obj, @dza uy2<?> uy2Var) {
                b bVar = new b(this.d, uy2Var);
                bVar.c = obj;
                return bVar;
            }

            @Override // defpackage.wm6
            @k1b
            public final Object invoke(@k1b Float f, @k1b uy2<? super u1h> uy2Var) {
                return ((b) create(f, uy2Var)).invokeSuspend(u1h.a);
            }

            /* JADX WARN: Code duplicated, block: B:30:0x00ba A[RETURN] */
            @Override // defpackage.wo0
            @k1b
            public final Object invokeSuspend(@dza Object obj) throws Throwable {
                my myVarM256createMarqueeAnimationSpecZ4HSEVQ;
                Float f;
                qw qwVar;
                Float fBoxFloat;
                Object coroutine_suspended = w08.getCOROUTINE_SUSPENDED();
                int i = this.b;
                try {
                    if (i != 0) {
                        if (i == 1) {
                            my myVar = (my) this.a;
                            f = (Float) this.c;
                            opd.throwOnFailure(obj);
                            myVarM256createMarqueeAnimationSpecZ4HSEVQ = myVar;
                        } else if (i == 2) {
                            opd.throwOnFailure(obj);
                            qwVar = this.d.n1;
                            fBoxFloat = fb1.boxFloat(0.0f);
                            this.b = 3;
                            if (qwVar.snapTo(fBoxFloat, this) == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                        } else {
                            if (i != 3) {
                                if (i != 4) {
                                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                }
                                Throwable th = (Throwable) this.c;
                                opd.throwOnFailure(obj);
                                throw th;
                            }
                            opd.throwOnFailure(obj);
                        }
                        return u1h.a;
                    }
                    opd.throwOnFailure(obj);
                    Float f2 = (Float) this.c;
                    if (f2 == null) {
                        return u1h.a;
                    }
                    myVarM256createMarqueeAnimationSpecZ4HSEVQ = androidx.compose.foundation.b.m256createMarqueeAnimationSpecZ4HSEVQ(this.d.X, f2.floatValue(), this.d.Z, this.d.Y, this.d.g1, xw3.requireDensity(this.d));
                    qw qwVar2 = this.d.n1;
                    Float fBoxFloat2 = fb1.boxFloat(0.0f);
                    this.c = f2;
                    this.a = myVarM256createMarqueeAnimationSpecZ4HSEVQ;
                    this.b = 1;
                    if (qwVar2.snapTo(fBoxFloat2, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    f = f2;
                    qw qwVar3 = this.d.n1;
                    this.c = null;
                    this.a = null;
                    this.b = 2;
                    if (qw.animateTo$default(qwVar3, f, myVarM256createMarqueeAnimationSpecZ4HSEVQ, null, null, this, 12, null) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    qwVar = this.d.n1;
                    fBoxFloat = fb1.boxFloat(0.0f);
                    this.b = 3;
                    if (qwVar.snapTo(fBoxFloat, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    return u1h.a;
                } catch (Throwable th2) {
                    qw qwVar4 = this.d.n1;
                    Float fBoxFloat3 = fb1.boxFloat(0.0f);
                    this.c = th2;
                    this.a = null;
                    this.b = 4;
                    if (qwVar4.snapTo(fBoxFloat3, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    throw th2;
                }
            }
        }

        public d(uy2<? super d> uy2Var) {
            super(2, uy2Var);
        }

        @Override // defpackage.wo0
        @dza
        public final uy2<u1h> create(@k1b Object obj, @dza uy2<?> uy2Var) {
            return i.this.new d(uy2Var);
        }

        @Override // defpackage.wm6
        @k1b
        public final Object invoke(@dza r13 r13Var, @k1b uy2<? super u1h> uy2Var) {
            return ((d) create(r13Var, uy2Var)).invokeSuspend(u1h.a);
        }

        @Override // defpackage.wo0
        @k1b
        public final Object invokeSuspend(@dza Object obj) {
            Object coroutine_suspended = w08.getCOROUTINE_SUSPENDED();
            int i = this.a;
            if (i == 0) {
                opd.throwOnFailure(obj);
                iu5 iu5VarSnapshotFlow = j7f.snapshotFlow(new a(i.this));
                b bVar = new b(i.this, null);
                this.a = 1;
                if (mv5.collectLatest(iu5VarSnapshotFlow, bVar, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                opd.throwOnFailure(obj);
            }
            return u1h.a;
        }
    }

    public static final class e extends ah8 implements dm6<Integer> {
        public final /* synthetic */ vh9 a;
        public final /* synthetic */ i b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(vh9 vh9Var, i iVar) {
            super(0);
            this.a = vh9Var;
            this.b = iVar;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // defpackage.dm6
        @dza
        public final Integer invoke() {
            vh9 vh9Var = this.a;
            i iVar = this.b;
            return Integer.valueOf(vh9Var.calculateSpacing(xw3.requireDensity(iVar), iVar.getContentWidth(), iVar.getContainerWidth()));
        }
    }

    public /* synthetic */ i(int i, int i2, int i3, int i4, vh9 vh9Var, float f, oo3 oo3Var) {
        this(i, i2, i3, i4, vh9Var, f);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final int getContainerWidth() {
        return this.i1.getIntValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final int getContentWidth() {
        return this.h1.getIntValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final float getDirection() {
        float fSignum = Math.signum(this.g1);
        int i = a.a[xw3.requireLayoutDirection(this).ordinal()];
        int i2 = 1;
        if (i != 1) {
            if (i != 2) {
                throw new ixa();
            }
            i2 = -1;
        }
        return fSignum * i2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public final boolean getHasFocus() {
        return ((Boolean) this.j1.getValue()).booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final int getSpacingPx() {
        return ((Number) this.o1.getValue()).intValue();
    }

    private final void restartAnimation() {
        s68 s68Var = this.k1;
        if (s68Var != null) {
            s68.a.cancel$default(s68Var, (CancellationException) null, 1, (Object) null);
        }
        if (isAttached()) {
            this.k1 = of1.launch$default(getCoroutineScope(), null, null, new c(s68Var, this, null), 3, null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object runAnimation(uy2<? super u1h> uy2Var) {
        Object objWithContext;
        return (this.X > 0 && (objWithContext = mf1.withContext(yq5.a, new d(null), uy2Var)) == w08.getCOROUTINE_SUSPENDED()) ? objWithContext : u1h.a;
    }

    private final void setContainerWidth(int i) {
        this.i1.setIntValue(i);
    }

    private final void setContentWidth(int i) {
        this.h1.setIntValue(i);
    }

    private final void setHasFocus(boolean z) {
        this.j1.setValue(Boolean.valueOf(z));
    }

    @Override // defpackage.th4
    public void draw(@dza lv2 lv2Var) {
        float fFloatValue = this.n1.getValue().floatValue() * getDirection();
        boolean z = getDirection() != 1.0f ? this.n1.getValue().floatValue() < ((float) getContainerWidth()) : this.n1.getValue().floatValue() < ((float) getContentWidth());
        boolean z2 = getDirection() != 1.0f ? this.n1.getValue().floatValue() > ((float) getSpacingPx()) : this.n1.getValue().floatValue() > ((float) ((getContentWidth() + getSpacingPx()) - getContainerWidth()));
        float contentWidth = getDirection() == 1.0f ? getContentWidth() + getSpacingPx() : (-getContentWidth()) - getSpacingPx();
        float containerWidth = fFloatValue + getContainerWidth();
        float fM4815getHeightimpl = v3f.m4815getHeightimpl(lv2Var.mo4389getSizeNHjbRc());
        int iM3211getIntersectrtfAjoo = m22.b.m3211getIntersectrtfAjoo();
        ph4 drawContext = lv2Var.getDrawContext();
        long jMo3854getSizeNHjbRc = drawContext.mo3854getSizeNHjbRc();
        drawContext.getCanvas().save();
        try {
            drawContext.getTransform().mo2189clipRectN_I0leg(fFloatValue, 0.0f, containerWidth, fM4815getHeightimpl, iM3211getIntersectrtfAjoo);
            if (z) {
                lv2Var.drawContent();
            }
            if (z2) {
                lv2Var.getDrawContext().getTransform().translate(contentWidth, 0.0f);
                try {
                    lv2Var.drawContent();
                    lv2Var.getDrawContext().getTransform().translate(-contentWidth, -0.0f);
                } catch (Throwable th) {
                    lv2Var.getDrawContext().getTransform().translate(-contentWidth, -0.0f);
                    throw th;
                }
            }
            drawContext.getCanvas().restore();
            drawContext.mo3855setSizeuvyYCjk(jMo3854getSizeNHjbRc);
        } catch (Throwable th2) {
            drawContext.getCanvas().restore();
            drawContext.mo3855setSizeuvyYCjk(jMo3854getSizeNHjbRc);
            throw th2;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: getAnimationMode-ZbEOnfQ, reason: not valid java name */
    public final int m317getAnimationModeZbEOnfQ() {
        return ((h) this.m1.getValue()).m314unboximpl();
    }

    @dza
    public final vh9 getSpacing() {
        return (vh9) this.l1.getValue();
    }

    @Override // defpackage.jj8
    public int maxIntrinsicHeight(@dza n08 n08Var, @dza l08 l08Var, int i) {
        return l08Var.maxIntrinsicHeight(Integer.MAX_VALUE);
    }

    @Override // defpackage.jj8
    public int maxIntrinsicWidth(@dza n08 n08Var, @dza l08 l08Var, int i) {
        return l08Var.maxIntrinsicWidth(i);
    }

    @Override // defpackage.jj8
    @dza
    /* JADX INFO: renamed from: measure-3p2s80s */
    public jy9 mo236measure3p2s80s(@dza n nVar, @dza fy9 fy9Var, long j) {
        t tVarMo1911measureBRTryo0 = fy9Var.mo1911measureBRTryo0(ku2.m2953copyZbe2FdA$default(j, 0, Integer.MAX_VALUE, 0, 0, 13, null));
        setContainerWidth(nu2.m3483constrainWidthK40F9xA(j, tVarMo1911measureBRTryo0.getWidth()));
        setContentWidth(tVarMo1911measureBRTryo0.getWidth());
        return n.layout$default(nVar, getContainerWidth(), tVarMo1911measureBRTryo0.getHeight(), null, new b(tVarMo1911measureBRTryo0, this), 4, null);
    }

    @Override // defpackage.jj8
    public int minIntrinsicHeight(@dza n08 n08Var, @dza l08 l08Var, int i) {
        return l08Var.minIntrinsicHeight(Integer.MAX_VALUE);
    }

    @Override // defpackage.jj8
    public int minIntrinsicWidth(@dza n08 n08Var, @dza l08 l08Var, int i) {
        return 0;
    }

    @Override // androidx.compose.ui.e.d
    public void onAttach() {
        restartAnimation();
    }

    @Override // androidx.compose.ui.e.d
    public void onDetach() {
        s68 s68Var = this.k1;
        if (s68Var != null) {
            s68.a.cancel$default(s68Var, (CancellationException) null, 1, (Object) null);
        }
        this.k1 = null;
    }

    @Override // defpackage.va6
    public void onFocusEvent(@dza qb6 qb6Var) {
        setHasFocus(qb6Var.getHasFocus());
    }

    /* JADX INFO: renamed from: setAnimationMode-97h66l8, reason: not valid java name */
    public final void m318setAnimationMode97h66l8(int i) {
        this.m1.setValue(h.m308boximpl(i));
    }

    public final void setSpacing(@dza vh9 vh9Var) {
        this.l1.setValue(vh9Var);
    }

    /* JADX INFO: renamed from: update-lWfNwf4, reason: not valid java name */
    public final void m319updatelWfNwf4(int i, int i2, int i3, int i4, @dza vh9 vh9Var, float f) {
        setSpacing(vh9Var);
        m318setAnimationMode97h66l8(i2);
        if (this.X == i && this.Y == i3 && this.Z == i4 && yf4.m5431equalsimpl0(this.g1, f)) {
            return;
        }
        this.X = i;
        this.Y = i3;
        this.Z = i4;
        this.g1 = f;
        restartAnimation();
    }

    private i(int i, int i2, int i3, int i4, vh9 vh9Var, float f) {
        this.X = i;
        this.Y = i3;
        this.Z = i4;
        this.g1 = f;
        this.h1 = v6f.mutableIntStateOf(0);
        this.i1 = v6f.mutableIntStateOf(0);
        this.j1 = o7f.mutableStateOf$default(Boolean.FALSE, null, 2, null);
        this.l1 = o7f.mutableStateOf$default(vh9Var, null, 2, null);
        this.m1 = o7f.mutableStateOf$default(h.m308boximpl(i2), null, 2, null);
        this.n1 = xw.Animatable$default(0.0f, 0.0f, 2, null);
        this.o1 = j7f.derivedStateOf(new e(vh9Var, this));
    }
}
