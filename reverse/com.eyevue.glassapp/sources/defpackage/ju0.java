package defpackage;

/* JADX INFO: loaded from: classes.dex */
@p9f({"SMAP\nBasicTooltip.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BasicTooltip.kt\nandroidx/compose/foundation/BasicTooltipStateImpl\n+ 2 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n*L\n1#1,246:1\n81#2:247\n107#2,2:248\n*S KotlinDebug\n*F\n+ 1 BasicTooltip.kt\nandroidx/compose/foundation/BasicTooltipStateImpl\n*L\n127#1:247\n127#1:248,2\n*E\n"})
@edf
public final class ju0 implements iu0 {
    public final boolean a;

    @dza
    public final hra b;

    @dza
    public final jqa c;

    @k1b
    public ko1<? super u1h> d;

    @si3(c = "androidx.compose.foundation.BasicTooltipStateImpl$show$2", f = "BasicTooltip.kt", i = {}, l = {156, 158}, m = "invokeSuspend", n = {}, s = {})
    public static final class a extends yrf implements gm6<uy2<? super u1h>, Object> {
        public int a;
        public final /* synthetic */ gm6<uy2<? super u1h>, Object> c;

        /* JADX INFO: renamed from: ju0$a$a, reason: collision with other inner class name */
        @si3(c = "androidx.compose.foundation.BasicTooltipStateImpl$show$2$1", f = "BasicTooltip.kt", i = {}, l = {159}, m = "invokeSuspend", n = {}, s = {})
        public static final class C0457a extends yrf implements wm6<r13, uy2<? super u1h>, Object> {
            public int a;
            public final /* synthetic */ gm6<uy2<? super u1h>, Object> b;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public C0457a(gm6<? super uy2<? super u1h>, ? extends Object> gm6Var, uy2<? super C0457a> uy2Var) {
                super(2, uy2Var);
                this.b = gm6Var;
            }

            @Override // defpackage.wo0
            @dza
            public final uy2<u1h> create(@k1b Object obj, @dza uy2<?> uy2Var) {
                return new C0457a(this.b, uy2Var);
            }

            @Override // defpackage.wm6
            @k1b
            public final Object invoke(@dza r13 r13Var, @k1b uy2<? super u1h> uy2Var) {
                return ((C0457a) create(r13Var, uy2Var)).invokeSuspend(u1h.a);
            }

            @Override // defpackage.wo0
            @k1b
            public final Object invokeSuspend(@dza Object obj) {
                Object coroutine_suspended = w08.getCOROUTINE_SUSPENDED();
                int i = this.a;
                if (i == 0) {
                    opd.throwOnFailure(obj);
                    gm6<uy2<? super u1h>, Object> gm6Var = this.b;
                    this.a = 1;
                    if (gm6Var.invoke(this) == coroutine_suspended) {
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
        /* JADX WARN: Multi-variable type inference failed */
        public a(gm6<? super uy2<? super u1h>, ? extends Object> gm6Var, uy2<? super a> uy2Var) {
            super(1, uy2Var);
            this.c = gm6Var;
        }

        @Override // defpackage.wo0
        @dza
        public final uy2<u1h> create(@dza uy2<?> uy2Var) {
            return ju0.this.new a(this.c, uy2Var);
        }

        @Override // defpackage.gm6
        @k1b
        public final Object invoke(@k1b uy2<? super u1h> uy2Var) {
            return ((a) create(uy2Var)).invokeSuspend(u1h.a);
        }

        @Override // defpackage.wo0
        @k1b
        public final Object invokeSuspend(@dza Object obj) {
            Object coroutine_suspended = w08.getCOROUTINE_SUSPENDED();
            int i = this.a;
            try {
                if (i == 0) {
                    opd.throwOnFailure(obj);
                    if (ju0.this.isPersistent()) {
                        gm6<uy2<? super u1h>, Object> gm6Var = this.c;
                        this.a = 1;
                        if (gm6Var.invoke(this) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    } else {
                        C0457a c0457a = new C0457a(this.c, null);
                        this.a = 2;
                        if (pcg.withTimeout(1500L, c0457a, this) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    }
                } else {
                    if (i != 1 && i != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    opd.throwOnFailure(obj);
                }
                ju0.this.setVisible(false);
                return u1h.a;
            } catch (Throwable th) {
                ju0.this.setVisible(false);
                throw th;
            }
        }
    }

    @p9f({"SMAP\nBasicTooltip.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BasicTooltip.kt\nandroidx/compose/foundation/BasicTooltipStateImpl$show$cancellableShow$1\n+ 2 CancellableContinuation.kt\nkotlinx/coroutines/CancellableContinuationKt\n*L\n1#1,246:1\n314#2,11:247\n*S KotlinDebug\n*F\n+ 1 BasicTooltip.kt\nandroidx/compose/foundation/BasicTooltipStateImpl$show$cancellableShow$1\n*L\n145#1:247,11\n*E\n"})
    @si3(c = "androidx.compose.foundation.BasicTooltipStateImpl$show$cancellableShow$1", f = "BasicTooltip.kt", i = {}, l = {247}, m = "invokeSuspend", n = {}, s = {})
    public static final class b extends yrf implements gm6<uy2<? super u1h>, Object> {
        public Object a;
        public int b;

        public b(uy2<? super b> uy2Var) {
            super(1, uy2Var);
        }

        @Override // defpackage.wo0
        @dza
        public final uy2<u1h> create(@dza uy2<?> uy2Var) {
            return ju0.this.new b(uy2Var);
        }

        @Override // defpackage.gm6
        @k1b
        public final Object invoke(@k1b uy2<? super u1h> uy2Var) {
            return ((b) create(uy2Var)).invokeSuspend(u1h.a);
        }

        @Override // defpackage.wo0
        @k1b
        public final Object invokeSuspend(@dza Object obj) {
            Object coroutine_suspended = w08.getCOROUTINE_SUSPENDED();
            int i = this.b;
            if (i == 0) {
                opd.throwOnFailure(obj);
                ju0 ju0Var = ju0.this;
                this.a = ju0Var;
                this.b = 1;
                mo1 mo1Var = new mo1(v08.intercepted(this), 1);
                mo1Var.initCancellability();
                ju0Var.setVisible(true);
                ju0Var.d = mo1Var;
                Object result = mo1Var.getResult();
                if (result == w08.getCOROUTINE_SUSPENDED()) {
                    zi3.probeCoroutineSuspended(this);
                }
                if (result == coroutine_suspended) {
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

    public ju0(boolean z, boolean z2, @dza hra hraVar) {
        this.a = z2;
        this.b = hraVar;
        this.c = o7f.mutableStateOf$default(Boolean.valueOf(z), null, 2, null);
    }

    @Override // defpackage.iu0
    public void dismiss() {
        setVisible(false);
    }

    @Override // defpackage.iu0
    public boolean isPersistent() {
        return this.a;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.iu0
    public boolean isVisible() {
        return ((Boolean) this.c.getValue()).booleanValue();
    }

    @Override // defpackage.iu0
    public void onDispose() {
        ko1<? super u1h> ko1Var = this.d;
        if (ko1Var != null) {
            ko1.a.cancel$default(ko1Var, null, 1, null);
        }
    }

    public void setVisible(boolean z) {
        this.c.setValue(Boolean.valueOf(z));
    }

    @Override // defpackage.iu0
    @k1b
    public Object show(@dza tqa tqaVar, @dza uy2<? super u1h> uy2Var) {
        Object objMutate = this.b.mutate(tqaVar, new a(new b(null), null), uy2Var);
        return objMutate == w08.getCOROUTINE_SUSPENDED() ? objMutate : u1h.a;
    }
}
