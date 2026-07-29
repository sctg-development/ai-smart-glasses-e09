package defpackage;

import android.graphics.Insets;
import android.os.CancellationSignal;
import android.view.View;
import android.view.WindowInsetsAnimationControlListener;
import android.view.WindowInsetsAnimationController;
import android.view.WindowInsetsController;
import java.util.concurrent.CancellationException;

/* JADX INFO: loaded from: classes.dex */
@p9f({"SMAP\nWindowInsetsConnection.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 WindowInsetsConnection.android.kt\nandroidx/compose/foundation/layout/WindowInsetsNestedScrollConnection\n+ 2 CancellableContinuation.kt\nkotlinx/coroutines/CancellableContinuationKt\n+ 3 InlineClassHelper.jvm.kt\nandroidx/compose/ui/util/InlineClassHelper_jvmKt\n*L\n1#1,725:1\n314#2,11:726\n26#3:737\n26#3:738\n26#3:739\n*S KotlinDebug\n*F\n+ 1 WindowInsetsConnection.android.kt\nandroidx/compose/foundation/layout/WindowInsetsNestedScrollConnection\n*L\n213#1:726,11\n272#1:737\n273#1:738\n391#1:739\n*E\n"})
@smd(30)
public final class uvh implements ota, WindowInsetsAnimationControlListener {
    public float C;

    @k1b
    public s68 F;

    @k1b
    public ko1<? super WindowInsetsAnimationController> H;

    @dza
    public final lw a;

    @dza
    public final View b;

    @dza
    public final wse c;

    @dza
    public final cz3 d;

    @k1b
    public WindowInsetsAnimationController e;
    public boolean f;

    @dza
    public final CancellationSignal m = new CancellationSignal();

    public static final class a extends ah8 implements gm6<Throwable, u1h> {
        public static final a a = new a();

        public a() {
            super(1);
        }

        @Override // defpackage.gm6
        public /* bridge */ /* synthetic */ u1h invoke(Throwable th) {
            invoke2(th);
            return u1h.a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(@dza Throwable th) {
        }
    }

    public static final class b extends ah8 implements gm6<Throwable, u1h> {
        public static final b a = new b();

        public b() {
            super(1);
        }

        @Override // defpackage.gm6
        public /* bridge */ /* synthetic */ u1h invoke(Throwable th) {
            invoke2(th);
            return u1h.a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(@dza Throwable th) {
        }
    }

    @si3(c = "androidx.compose.foundation.layout.WindowInsetsNestedScrollConnection", f = "WindowInsetsConnection.android.kt", i = {0, 0, 0, 1, 1, 1, 2, 2}, l = {320, 346, 371}, m = "fling-huYlsQE", n = {"this", "available", "flingAmount", "this", "endVelocity", "available", "this", "available"}, s = {"L$0", "J$0", "F$0", "L$0", "L$1", "J$0", "L$0", "J$0"})
    public static final class c extends xy2 {
        public Object a;
        public Object b;
        public long c;
        public float d;
        public /* synthetic */ Object e;
        public int m;

        public c(uy2<? super c> uy2Var) {
            super(uy2Var);
        }

        @Override // defpackage.wo0
        @k1b
        public final Object invokeSuspend(@dza Object obj) {
            this.e = obj;
            this.m |= Integer.MIN_VALUE;
            return uvh.this.m4710flinghuYlsQE(0L, 0.0f, false, this);
        }
    }

    @si3(c = "androidx.compose.foundation.layout.WindowInsetsNestedScrollConnection$fling$2", f = "WindowInsetsConnection.android.kt", i = {}, l = {364}, m = "invokeSuspend", n = {}, s = {})
    public static final class d extends yrf implements wm6<r13, uy2<? super u1h>, Object> {
        public final /* synthetic */ int C;
        public final /* synthetic */ gdd.e F;
        public final /* synthetic */ WindowInsetsAnimationController H;
        public final /* synthetic */ boolean L;
        public int a;
        public /* synthetic */ Object b;
        public final /* synthetic */ int d;
        public final /* synthetic */ float e;
        public final /* synthetic */ xbf f;
        public final /* synthetic */ int m;

        @si3(c = "androidx.compose.foundation.layout.WindowInsetsNestedScrollConnection$fling$2$1", f = "WindowInsetsConnection.android.kt", i = {}, l = {348}, m = "invokeSuspend", n = {}, s = {})
        public static final class a extends yrf implements wm6<r13, uy2<? super u1h>, Object> {
            public final /* synthetic */ gdd.e C;
            public final /* synthetic */ WindowInsetsAnimationController F;
            public final /* synthetic */ boolean H;
            public int a;
            public final /* synthetic */ int b;
            public final /* synthetic */ float c;
            public final /* synthetic */ xbf d;
            public final /* synthetic */ int e;
            public final /* synthetic */ int f;
            public final /* synthetic */ uvh m;

            /* JADX INFO: renamed from: uvh$d$a$a, reason: collision with other inner class name */
            public static final class C0725a extends ah8 implements wm6<Float, Float, u1h> {
                public final /* synthetic */ int a;
                public final /* synthetic */ int b;
                public final /* synthetic */ uvh c;
                public final /* synthetic */ gdd.e d;
                public final /* synthetic */ WindowInsetsAnimationController e;
                public final /* synthetic */ boolean f;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C0725a(int i, int i2, uvh uvhVar, gdd.e eVar, WindowInsetsAnimationController windowInsetsAnimationController, boolean z) {
                    super(2);
                    this.a = i;
                    this.b = i2;
                    this.c = uvhVar;
                    this.d = eVar;
                    this.e = windowInsetsAnimationController;
                    this.f = z;
                }

                @Override // defpackage.wm6
                public /* bridge */ /* synthetic */ u1h invoke(Float f, Float f2) {
                    invoke(f.floatValue(), f2.floatValue());
                    return u1h.a;
                }

                public final void invoke(float f, float f2) {
                    float f3 = this.a;
                    if (f <= this.b && f3 <= f) {
                        this.c.adjustInsets(f);
                        return;
                    }
                    this.d.a = f2;
                    this.e.finish(this.f);
                    this.c.e = null;
                    s68 s68Var = this.c.F;
                    if (s68Var != null) {
                        s68Var.cancel((CancellationException) new zsh());
                    }
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(int i, float f, xbf xbfVar, int i2, int i3, uvh uvhVar, gdd.e eVar, WindowInsetsAnimationController windowInsetsAnimationController, boolean z, uy2<? super a> uy2Var) {
                super(2, uy2Var);
                this.b = i;
                this.c = f;
                this.d = xbfVar;
                this.e = i2;
                this.f = i3;
                this.m = uvhVar;
                this.C = eVar;
                this.F = windowInsetsAnimationController;
                this.H = z;
            }

            @Override // defpackage.wo0
            @dza
            public final uy2<u1h> create(@k1b Object obj, @dza uy2<?> uy2Var) {
                return new a(this.b, this.c, this.d, this.e, this.f, this.m, this.C, this.F, this.H, uy2Var);
            }

            @Override // defpackage.wm6
            @k1b
            public final Object invoke(@dza r13 r13Var, @k1b uy2<? super u1h> uy2Var) {
                return ((a) create(r13Var, uy2Var)).invokeSuspend(u1h.a);
            }

            @Override // defpackage.wo0
            @k1b
            public final Object invokeSuspend(@dza Object obj) {
                Object coroutine_suspended = w08.getCOROUTINE_SUSPENDED();
                int i = this.a;
                if (i == 0) {
                    opd.throwOnFailure(obj);
                    float f = this.b;
                    float f2 = this.c;
                    xbf xbfVar = this.d;
                    C0725a c0725a = new C0725a(this.e, this.f, this.m, this.C, this.F, this.H);
                    this.a = 1;
                    if (vrf.animateDecay(f, f2, xbfVar, c0725a, this) == coroutine_suspended) {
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

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(int i, float f, xbf xbfVar, int i2, int i3, gdd.e eVar, WindowInsetsAnimationController windowInsetsAnimationController, boolean z, uy2<? super d> uy2Var) {
            super(2, uy2Var);
            this.d = i;
            this.e = f;
            this.f = xbfVar;
            this.m = i2;
            this.C = i3;
            this.F = eVar;
            this.H = windowInsetsAnimationController;
            this.L = z;
        }

        @Override // defpackage.wo0
        @dza
        public final uy2<u1h> create(@k1b Object obj, @dza uy2<?> uy2Var) {
            d dVar = uvh.this.new d(this.d, this.e, this.f, this.m, this.C, this.F, this.H, this.L, uy2Var);
            dVar.b = obj;
            return dVar;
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
                r13 r13Var = (r13) this.b;
                uvh uvhVar = uvh.this;
                uvhVar.F = of1.launch$default(r13Var, null, null, new a(this.d, this.e, this.f, this.m, this.C, uvhVar, this.F, this.H, this.L, null), 3, null);
                s68 s68Var = uvh.this.F;
                if (s68Var != null) {
                    this.a = 1;
                    if (s68Var.join(this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                opd.throwOnFailure(obj);
            }
            uvh.this.F = null;
            return u1h.a;
        }
    }

    @si3(c = "androidx.compose.foundation.layout.WindowInsetsNestedScrollConnection$fling$3", f = "WindowInsetsConnection.android.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    public static final class e extends yrf implements wm6<r13, uy2<? super u1h>, Object> {
        public final /* synthetic */ boolean C;
        public int a;
        public /* synthetic */ Object b;
        public final /* synthetic */ int d;
        public final /* synthetic */ int e;
        public final /* synthetic */ float f;
        public final /* synthetic */ WindowInsetsAnimationController m;

        @si3(c = "androidx.compose.foundation.layout.WindowInsetsNestedScrollConnection$fling$3$1", f = "WindowInsetsConnection.android.kt", i = {}, l = {374}, m = "invokeSuspend", n = {}, s = {})
        public static final class a extends yrf implements wm6<r13, uy2<? super u1h>, Object> {
            public int a;
            public final /* synthetic */ int b;
            public final /* synthetic */ int c;
            public final /* synthetic */ float d;
            public final /* synthetic */ WindowInsetsAnimationController e;
            public final /* synthetic */ boolean f;
            public final /* synthetic */ uvh m;

            /* JADX INFO: renamed from: uvh$e$a$a, reason: collision with other inner class name */
            public static final class C0726a extends ah8 implements gm6<qw<Float, sy>, u1h> {
                public final /* synthetic */ uvh a;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C0726a(uvh uvhVar) {
                    super(1);
                    this.a = uvhVar;
                }

                @Override // defpackage.gm6
                public /* bridge */ /* synthetic */ u1h invoke(qw<Float, sy> qwVar) {
                    invoke2(qwVar);
                    return u1h.a;
                }

                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2(@dza qw<Float, sy> qwVar) {
                    this.a.adjustInsets(qwVar.getValue().floatValue());
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(int i, int i2, float f, WindowInsetsAnimationController windowInsetsAnimationController, boolean z, uvh uvhVar, uy2<? super a> uy2Var) {
                super(2, uy2Var);
                this.b = i;
                this.c = i2;
                this.d = f;
                this.e = windowInsetsAnimationController;
                this.f = z;
                this.m = uvhVar;
            }

            @Override // defpackage.wo0
            @dza
            public final uy2<u1h> create(@k1b Object obj, @dza uy2<?> uy2Var) {
                return new a(this.b, this.c, this.d, this.e, this.f, this.m, uy2Var);
            }

            @Override // defpackage.wm6
            @k1b
            public final Object invoke(@dza r13 r13Var, @k1b uy2<? super u1h> uy2Var) {
                return ((a) create(r13Var, uy2Var)).invokeSuspend(u1h.a);
            }

            @Override // defpackage.wo0
            @k1b
            public final Object invokeSuspend(@dza Object obj) {
                Object coroutine_suspended = w08.getCOROUTINE_SUSPENDED();
                int i = this.a;
                if (i == 0) {
                    opd.throwOnFailure(obj);
                    qw qwVarAnimatable$default = xw.Animatable$default(this.b, 0.0f, 2, null);
                    Float fBoxFloat = fb1.boxFloat(this.c);
                    Float fBoxFloat2 = fb1.boxFloat(this.d);
                    C0726a c0726a = new C0726a(this.m);
                    this.a = 1;
                    if (qw.animateTo$default(qwVarAnimatable$default, fBoxFloat, null, fBoxFloat2, c0726a, this, 2, null) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    opd.throwOnFailure(obj);
                }
                this.e.finish(this.f);
                this.m.e = null;
                return u1h.a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(int i, int i2, float f, WindowInsetsAnimationController windowInsetsAnimationController, boolean z, uy2<? super e> uy2Var) {
            super(2, uy2Var);
            this.d = i;
            this.e = i2;
            this.f = f;
            this.m = windowInsetsAnimationController;
            this.C = z;
        }

        @Override // defpackage.wo0
        @dza
        public final uy2<u1h> create(@k1b Object obj, @dza uy2<?> uy2Var) {
            e eVar = uvh.this.new e(this.d, this.e, this.f, this.m, this.C, uy2Var);
            eVar.b = obj;
            return eVar;
        }

        @Override // defpackage.wm6
        @k1b
        public final Object invoke(@dza r13 r13Var, @k1b uy2<? super u1h> uy2Var) {
            return ((e) create(r13Var, uy2Var)).invokeSuspend(u1h.a);
        }

        @Override // defpackage.wo0
        @k1b
        public final Object invokeSuspend(@dza Object obj) {
            w08.getCOROUTINE_SUSPENDED();
            if (this.a != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            opd.throwOnFailure(obj);
            r13 r13Var = (r13) this.b;
            uvh uvhVar = uvh.this;
            uvhVar.F = of1.launch$default(r13Var, null, null, new a(this.d, this.e, this.f, this.m, this.C, uvhVar, null), 3, null);
            return u1h.a;
        }
    }

    public static final class f extends ah8 implements gm6<Throwable, u1h> {
        public static final f a = new f();

        public f() {
            super(1);
        }

        @Override // defpackage.gm6
        public /* bridge */ /* synthetic */ u1h invoke(Throwable th) {
            invoke2(th);
            return u1h.a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(@dza Throwable th) {
        }
    }

    public uvh(@dza lw lwVar, @dza View view, @dza wse wseVar, @dza cz3 cz3Var) {
        this.a = lwVar;
        this.b = view;
        this.c = wseVar;
        this.d = cz3Var;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void adjustInsets(float f2) {
        WindowInsetsAnimationController windowInsetsAnimationController = this.e;
        if (windowInsetsAnimationController != null) {
            windowInsetsAnimationController.setInsetsAndAlpha(this.c.adjustInsets(windowInsetsAnimationController.getCurrentInsets(), Math.round(f2)), 1.0f, 0.0f);
        }
    }

    private final void animationEnded() {
        WindowInsetsAnimationController windowInsetsAnimationController;
        WindowInsetsAnimationController windowInsetsAnimationController2 = this.e;
        if (windowInsetsAnimationController2 != null && windowInsetsAnimationController2.isReady() && (windowInsetsAnimationController = this.e) != null) {
            windowInsetsAnimationController.finish(this.a.isVisible());
        }
        this.e = null;
        ko1<? super WindowInsetsAnimationController> ko1Var = this.H;
        if (ko1Var != null) {
            ko1Var.resume((Object) null, a.a);
        }
        this.H = null;
        s68 s68Var = this.F;
        if (s68Var != null) {
            s68Var.cancel((CancellationException) new zsh());
        }
        this.F = null;
        this.C = 0.0f;
        this.f = false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x001b  */
    /* JADX INFO: renamed from: fling-huYlsQE, reason: not valid java name */
    public final Object m4710flinghuYlsQE(long j, float f2, boolean z, uy2<? super kch> uy2Var) {
        c cVar;
        long j2;
        uvh uvhVar;
        uvh uvhVar2;
        gdd.e eVar;
        long j3;
        uvh uvhVar3;
        long j4;
        float f3 = f2;
        if (uy2Var instanceof c) {
            cVar = (c) uy2Var;
            int i = cVar.m;
            if ((i & Integer.MIN_VALUE) != 0) {
                cVar.m = i - Integer.MIN_VALUE;
            } else {
                cVar = new c(uy2Var);
            }
        } else {
            cVar = new c(uy2Var);
        }
        Object obj = cVar.e;
        Object coroutine_suspended = w08.getCOROUTINE_SUSPENDED();
        int i2 = cVar.m;
        if (i2 == 0) {
            opd.throwOnFailure(obj);
            s68 s68Var = this.F;
            if (s68Var != null) {
                s68Var.cancel((CancellationException) new zsh());
            }
            this.F = null;
            this.C = 0.0f;
            if ((f3 == 0.0f && !z) || (this.e == null && this.a.isVisible() == z)) {
                return kch.m2571boximpl(kch.b.m2591getZero9UxMQ8M());
            }
            cVar.a = this;
            cVar.c = j;
            cVar.d = f3;
            cVar.m = 1;
            Object animationController = getAnimationController(cVar);
            if (animationController == coroutine_suspended) {
                return coroutine_suspended;
            }
            j2 = j;
            obj = animationController;
            uvhVar = this;
        } else {
            if (i2 != 1) {
                if (i2 == 2) {
                    j3 = cVar.c;
                    eVar = (gdd.e) cVar.b;
                    uvhVar2 = (uvh) cVar.a;
                    opd.throwOnFailure(obj);
                    return kch.m2571boximpl(uvhVar2.c.mo5141consumedVelocityQWom1Mo(j3, eVar.a));
                }
                if (i2 != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                j4 = cVar.c;
                uvhVar3 = (uvh) cVar.a;
                opd.throwOnFailure(obj);
                return kch.m2571boximpl(uvhVar3.c.mo5141consumedVelocityQWom1Mo(j4, 0.0f));
            }
            f3 = cVar.d;
            j2 = cVar.c;
            uvhVar = (uvh) cVar.a;
            opd.throwOnFailure(obj);
        }
        WindowInsetsAnimationController windowInsetsAnimationControllerA = pvh.a(obj);
        if (windowInsetsAnimationControllerA == null) {
            return kch.m2571boximpl(kch.b.m2591getZero9UxMQ8M());
        }
        int iValueOf = uvhVar.c.valueOf(windowInsetsAnimationControllerA.getHiddenStateInsets());
        int iValueOf2 = uvhVar.c.valueOf(windowInsetsAnimationControllerA.getShownStateInsets());
        int iValueOf3 = uvhVar.c.valueOf(windowInsetsAnimationControllerA.getCurrentInsets());
        if ((f3 <= 0.0f && iValueOf3 == iValueOf) || (f3 >= 0.0f && iValueOf3 == iValueOf2)) {
            windowInsetsAnimationControllerA.finish(iValueOf3 == iValueOf2);
            uvhVar.e = null;
            return kch.m2571boximpl(kch.b.m2591getZero9UxMQ8M());
        }
        xbf xbfVar = new xbf(uvhVar.d);
        float fFlingDistance = iValueOf3 + xbfVar.flingDistance(f3);
        float f4 = iValueOf;
        boolean z2 = (fFlingDistance - f4) / ((float) (iValueOf2 - iValueOf)) > 0.5f;
        int i3 = z2 ? iValueOf2 : iValueOf;
        if (fFlingDistance <= iValueOf2 && fFlingDistance >= f4) {
            e eVar2 = uvhVar.new e(iValueOf3, i3, f3, windowInsetsAnimationControllerA, z2, null);
            cVar.a = uvhVar;
            cVar.c = j2;
            cVar.m = 3;
            if (s13.coroutineScope(eVar2, cVar) == coroutine_suspended) {
                return coroutine_suspended;
            }
            uvhVar3 = uvhVar;
            j4 = j2;
            return kch.m2571boximpl(uvhVar3.c.mo5141consumedVelocityQWom1Mo(j4, 0.0f));
        }
        gdd.e eVar3 = new gdd.e();
        d dVar = uvhVar.new d(iValueOf3, f3, xbfVar, iValueOf, iValueOf2, eVar3, windowInsetsAnimationControllerA, z2, null);
        cVar.a = uvhVar;
        cVar.b = eVar3;
        cVar.c = j2;
        cVar.m = 2;
        if (s13.coroutineScope(dVar, cVar) == coroutine_suspended) {
            return coroutine_suspended;
        }
        uvhVar2 = uvhVar;
        eVar = eVar3;
        j3 = j2;
        return kch.m2571boximpl(uvhVar2.c.mo5141consumedVelocityQWom1Mo(j3, eVar.a));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object getAnimationController(uy2<? super WindowInsetsAnimationController> uy2Var) {
        Object result = this.e;
        if (result == null) {
            mo1 mo1Var = new mo1(v08.intercepted(uy2Var), 1);
            mo1Var.initCancellability();
            this.H = mo1Var;
            requestAnimationController();
            result = mo1Var.getResult();
            if (result == w08.getCOROUTINE_SUSPENDED()) {
                zi3.probeCoroutineSuspended(uy2Var);
            }
        }
        return result;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void requestAnimationController() {
        if (this.f) {
            return;
        }
        this.f = true;
        WindowInsetsController windowInsetsController = this.b.getWindowInsetsController();
        if (windowInsetsController != null) {
            windowInsetsController.controlWindowInsetsAnimation(this.a.getType$foundation_layout_release(), -1L, null, this.m, nvh.a(this));
        }
    }

    /* JADX INFO: renamed from: scroll-8S9VItk, reason: not valid java name */
    private final long m4711scroll8S9VItk(long j, float f2) {
        s68 s68Var = this.F;
        if (s68Var != null) {
            s68Var.cancel((CancellationException) new zsh());
            this.F = null;
        }
        WindowInsetsAnimationController windowInsetsAnimationController = this.e;
        if (f2 != 0.0f) {
            if (this.a.isVisible() != (f2 > 0.0f) || windowInsetsAnimationController != null) {
                if (windowInsetsAnimationController == null) {
                    this.C = 0.0f;
                    requestAnimationController();
                    return this.c.mo5140consumedOffsetsMKHz9U(j);
                }
                int iValueOf = this.c.valueOf(windowInsetsAnimationController.getHiddenStateInsets());
                int iValueOf2 = this.c.valueOf(windowInsetsAnimationController.getShownStateInsets());
                Insets currentInsets = windowInsetsAnimationController.getCurrentInsets();
                int iValueOf3 = this.c.valueOf(currentInsets);
                if (iValueOf3 == (f2 > 0.0f ? iValueOf2 : iValueOf)) {
                    this.C = 0.0f;
                    return kib.b.m2915getZeroF1C5BW0();
                }
                float f3 = iValueOf3 + f2 + this.C;
                int iCoerceIn = y6d.coerceIn(Math.round(f3), iValueOf, iValueOf2);
                this.C = f3 - Math.round(f3);
                if (iCoerceIn != iValueOf3) {
                    windowInsetsAnimationController.setInsetsAndAlpha(this.c.adjustInsets(currentInsets, iCoerceIn), 1.0f, 0.0f);
                }
                return this.c.mo5140consumedOffsetsMKHz9U(j);
            }
        }
        return kib.b.m2915getZeroF1C5BW0();
    }

    public final void dispose() {
        ko1<? super WindowInsetsAnimationController> ko1Var = this.H;
        if (ko1Var != null) {
            ko1Var.resume((Object) null, b.a);
        }
        s68 s68Var = this.F;
        if (s68Var != null) {
            s68.a.cancel$default(s68Var, (CancellationException) null, 1, (Object) null);
        }
        WindowInsetsAnimationController windowInsetsAnimationController = this.e;
        if (windowInsetsAnimationController != null) {
            windowInsetsAnimationController.finish(!t08.areEqual(windowInsetsAnimationController.getCurrentInsets(), windowInsetsAnimationController.getHiddenStateInsets()));
        }
    }

    @dza
    public final cz3 getDensity() {
        return this.d;
    }

    @dza
    public final wse getSideCalculator() {
        return this.c;
    }

    @dza
    public final View getView() {
        return this.b;
    }

    @dza
    public final lw getWindowInsets() {
        return this.a;
    }

    public void onCancelled(@k1b WindowInsetsAnimationController windowInsetsAnimationController) {
        animationEnded();
    }

    public void onFinished(@dza WindowInsetsAnimationController windowInsetsAnimationController) {
        animationEnded();
    }

    @Override // defpackage.ota
    @k1b
    /* JADX INFO: renamed from: onPostFling-RZ2iAVY */
    public Object mo1923onPostFlingRZ2iAVY(long j, long j2, @dza uy2<? super kch> uy2Var) {
        return m4710flinghuYlsQE(j2, this.c.showMotion(kch.m2580getXimpl(j2), kch.m2581getYimpl(j2)), true, uy2Var);
    }

    @Override // defpackage.ota
    /* JADX INFO: renamed from: onPostScroll-DzOQY0M */
    public long mo1924onPostScrollDzOQY0M(long j, long j2, int i) {
        return m4711scroll8S9VItk(j2, this.c.showMotion(kib.m2899getXimpl(j2), kib.m2900getYimpl(j2)));
    }

    @Override // defpackage.ota
    @k1b
    /* JADX INFO: renamed from: onPreFling-QWom1Mo */
    public Object mo3807onPreFlingQWom1Mo(long j, @dza uy2<? super kch> uy2Var) {
        return m4710flinghuYlsQE(j, this.c.hideMotion(kch.m2580getXimpl(j), kch.m2581getYimpl(j)), false, uy2Var);
    }

    @Override // defpackage.ota
    /* JADX INFO: renamed from: onPreScroll-OzD1aCk */
    public long mo3808onPreScrollOzD1aCk(long j, int i) {
        return m4711scroll8S9VItk(j, this.c.hideMotion(kib.m2899getXimpl(j), kib.m2900getYimpl(j)));
    }

    public void onReady(@dza WindowInsetsAnimationController windowInsetsAnimationController, int i) {
        this.e = windowInsetsAnimationController;
        this.f = false;
        ko1<? super WindowInsetsAnimationController> ko1Var = this.H;
        if (ko1Var != null) {
            ko1Var.resume(windowInsetsAnimationController, f.a);
        }
        this.H = null;
    }
}
