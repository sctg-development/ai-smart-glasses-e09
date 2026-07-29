package defpackage;

import java.util.concurrent.CancellationException;

/* JADX INFO: loaded from: classes.dex */
@ddf(parameters = 1)
@p9f({"SMAP\nAndroidTextFieldMagnifier.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AndroidTextFieldMagnifier.android.kt\nandroidx/compose/foundation/text/input/internal/selection/TextFieldMagnifierNodeImpl28\n+ 2 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,203:1\n81#2:204\n107#2,2:205\n1#3:207\n*S KotlinDebug\n*F\n+ 1 AndroidTextFieldMagnifier.android.kt\nandroidx/compose/foundation/text/input/internal/selection/TextFieldMagnifierNodeImpl28\n*L\n52#1:204\n52#1:205,2\n*E\n"})
public final class d3g extends c3g implements sn2 {
    public static final int p1 = 0;

    @dza
    public sng h1;

    @dza
    public n3g i1;

    @dza
    public h5g j1;
    public boolean k1;

    @dza
    public final qw<kib, ty> m1;

    @k1b
    public s68 o1;

    @dza
    public final jqa l1 = o7f.mutableStateOf$default(xu7.m5240boximpl(xu7.b.m5253getZeroYbymL2g()), null, 2, null);

    @dza
    public final md9 n1 = (md9) a(new md9(new a(), null, new b(), 0.0f, true, 0, 0.0f, 0.0f, false, null, 1002, null));

    public static final class a extends ah8 implements gm6<cz3, kib> {
        public a() {
            super(1);
        }

        @Override // defpackage.gm6
        public /* bridge */ /* synthetic */ kib invoke(cz3 cz3Var) {
            return kib.m2888boximpl(m1218invoketuRUvjQ(cz3Var));
        }

        /* JADX INFO: renamed from: invoke-tuRUvjQ, reason: not valid java name */
        public final long m1218invoketuRUvjQ(@dza cz3 cz3Var) {
            return ((kib) d3g.this.m1.getValue()).m2909unboximpl();
        }
    }

    public static final class b extends ah8 implements gm6<dg4, u1h> {
        public b() {
            super(1);
        }

        @Override // defpackage.gm6
        public /* bridge */ /* synthetic */ u1h invoke(dg4 dg4Var) {
            m1219invokeEaSLcWc(dg4Var.m1341unboximpl());
            return u1h.a;
        }

        /* JADX INFO: renamed from: invoke-EaSLcWc, reason: not valid java name */
        public final void m1219invokeEaSLcWc(long j) {
            d3g d3gVar = d3g.this;
            cz3 cz3Var = (cz3) tn2.currentValueOf(d3gVar, yn2.getLocalDensity());
            d3gVar.m1217setMagnifierSizeozmzZPI(yu7.IntSize(cz3Var.mo642roundToPx0680j_4(dg4.m1333getWidthD9Ej5fM(j)), cz3Var.mo642roundToPx0680j_4(dg4.m1331getHeightD9Ej5fM(j))));
        }
    }

    @si3(c = "androidx.compose.foundation.text.input.internal.selection.TextFieldMagnifierNodeImpl28$restartAnimationJob$1", f = "AndroidTextFieldMagnifier.android.kt", i = {}, l = {134}, m = "invokeSuspend", n = {}, s = {})
    public static final class c extends yrf implements wm6<r13, uy2<? super u1h>, Object> {
        public int a;
        public /* synthetic */ Object b;

        public static final class a extends ah8 implements dm6<kib> {
            public final /* synthetic */ d3g a;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(d3g d3gVar) {
                super(0);
                this.a = d3gVar;
            }

            @Override // defpackage.dm6
            public /* bridge */ /* synthetic */ kib invoke() {
                return kib.m2888boximpl(m1220invokeF1C5BW0());
            }

            /* JADX INFO: renamed from: invoke-F1C5BW0, reason: not valid java name */
            public final long m1220invokeF1C5BW0() {
                return (this.a.k1 || this.a.i1.getDirectDragGestureInitiator() == n3g.a.Touch) ? b3g.m856calculateSelectionMagnifierCenterAndroidhUlJWOE(this.a.h1, this.a.i1, this.a.j1, this.a.m1216getMagnifierSizeYbymL2g()) : kib.b.m2914getUnspecifiedF1C5BW0();
            }
        }

        public static final class b<T> implements dv5 {
            public final /* synthetic */ d3g a;
            public final /* synthetic */ r13 b;

            @si3(c = "androidx.compose.foundation.text.input.internal.selection.TextFieldMagnifierNodeImpl28$restartAnimationJob$1$2$1", f = "AndroidTextFieldMagnifier.android.kt", i = {}, l = {148}, m = "invokeSuspend", n = {}, s = {})
            public static final class a extends yrf implements wm6<r13, uy2<? super u1h>, Object> {
                public int a;
                public final /* synthetic */ d3g b;
                public final /* synthetic */ long c;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public a(d3g d3gVar, long j, uy2<? super a> uy2Var) {
                    super(2, uy2Var);
                    this.b = d3gVar;
                    this.c = j;
                }

                @Override // defpackage.wo0
                @dza
                public final uy2<u1h> create(@k1b Object obj, @dza uy2<?> uy2Var) {
                    return new a(this.b, this.c, uy2Var);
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
                        qw qwVar = this.b.m1;
                        kib kibVarM2888boximpl = kib.m2888boximpl(this.c);
                        pcf<kib> magnifierSpringSpec = xde.getMagnifierSpringSpec();
                        this.a = 1;
                        if (qw.animateTo$default(qwVar, kibVarM2888boximpl, magnifierSpringSpec, null, null, this, 12, null) == coroutine_suspended) {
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

            public b(d3g d3gVar, r13 r13Var) {
                this.a = d3gVar;
                this.b = r13Var;
            }

            @Override // defpackage.dv5
            public /* bridge */ /* synthetic */ Object emit(Object obj, uy2 uy2Var) {
                return m1221emit3MmeM6k(((kib) obj).m2909unboximpl(), uy2Var);
            }

            @k1b
            /* JADX INFO: renamed from: emit-3MmeM6k, reason: not valid java name */
            public final Object m1221emit3MmeM6k(long j, @dza uy2<? super u1h> uy2Var) {
                if (oib.m3586isSpecifiedk4lQ0M(((kib) this.a.m1.getValue()).m2909unboximpl()) && oib.m3586isSpecifiedk4lQ0M(j) && kib.m2900getYimpl(((kib) this.a.m1.getValue()).m2909unboximpl()) != kib.m2900getYimpl(j)) {
                    of1.launch$default(this.b, null, null, new a(this.a, j, null), 3, null);
                    return u1h.a;
                }
                Object objSnapTo = this.a.m1.snapTo(kib.m2888boximpl(j), uy2Var);
                return objSnapTo == w08.getCOROUTINE_SUSPENDED() ? objSnapTo : u1h.a;
            }
        }

        public c(uy2<? super c> uy2Var) {
            super(2, uy2Var);
        }

        @Override // defpackage.wo0
        @dza
        public final uy2<u1h> create(@k1b Object obj, @dza uy2<?> uy2Var) {
            c cVar = d3g.this.new c(uy2Var);
            cVar.b = obj;
            return cVar;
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
            if (i == 0) {
                opd.throwOnFailure(obj);
                r13 r13Var = (r13) this.b;
                iu5 iu5VarSnapshotFlow = j7f.snapshotFlow(new a(d3g.this));
                b bVar = new b(d3g.this, r13Var);
                this.a = 1;
                if (iu5VarSnapshotFlow.collect(bVar, this) == coroutine_suspended) {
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

    public d3g(@dza sng sngVar, @dza n3g n3gVar, @dza h5g h5gVar, boolean z) {
        this.h1 = sngVar;
        this.i1 = n3gVar;
        this.j1 = h5gVar;
        this.k1 = z;
        this.m1 = new qw<>(kib.m2888boximpl(b3g.m856calculateSelectionMagnifierCenterAndroidhUlJWOE(this.h1, this.i1, this.j1, m1216getMagnifierSizeYbymL2g())), xde.getUnspecifiedSafeOffsetVectorConverter(), kib.m2888boximpl(xde.getOffsetDisplacementThreshold()), null, 8, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: getMagnifierSize-YbymL2g, reason: not valid java name */
    public final long m1216getMagnifierSizeYbymL2g() {
        return ((xu7) this.l1.getValue()).m5252unboximpl();
    }

    private final void restartAnimationJob() {
        s68 s68Var = this.o1;
        if (s68Var != null) {
            s68.a.cancel$default(s68Var, (CancellationException) null, 1, (Object) null);
        }
        this.o1 = null;
        if (nd9.isPlatformMagnifierSupported$default(0, 1, null)) {
            this.o1 = of1.launch$default(getCoroutineScope(), null, null, new c(null), 3, null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: setMagnifierSize-ozmzZPI, reason: not valid java name */
    public final void m1217setMagnifierSizeozmzZPI(long j) {
        this.l1.setValue(xu7.m5240boximpl(j));
    }

    @Override // defpackage.c3g, defpackage.qee
    public void applySemantics(@dza dfe dfeVar) {
        this.n1.applySemantics(dfeVar);
    }

    @Override // defpackage.c3g, defpackage.th4
    public void draw(@dza lv2 lv2Var) {
        lv2Var.drawContent();
        this.n1.draw(lv2Var);
    }

    @Override // androidx.compose.ui.e.d
    public void onAttach() {
        restartAnimationJob();
    }

    @Override // defpackage.c3g, defpackage.zlb
    public void onGloballyPositioned(@dza ri8 ri8Var) {
        this.n1.onGloballyPositioned(ri8Var);
    }

    @Override // defpackage.c3g
    public void update(@dza sng sngVar, @dza n3g n3gVar, @dza h5g h5gVar, boolean z) {
        sng sngVar2 = this.h1;
        n3g n3gVar2 = this.i1;
        h5g h5gVar2 = this.j1;
        boolean z2 = this.k1;
        this.h1 = sngVar;
        this.i1 = n3gVar;
        this.j1 = h5gVar;
        this.k1 = z;
        if (t08.areEqual(sngVar, sngVar2) && t08.areEqual(n3gVar, n3gVar2) && t08.areEqual(h5gVar, h5gVar2) && z == z2) {
            return;
        }
        restartAnimationJob();
    }
}
