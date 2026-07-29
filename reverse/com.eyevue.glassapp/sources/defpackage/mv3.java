package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class mv3 implements jng {

    @dza
    public final an6<Float, kib, Float, u1h> a;

    @dza
    public final ing b = new b();

    @dza
    public final hra c = new hra();

    @dza
    public final jqa<Boolean> d = o7f.mutableStateOf$default(Boolean.FALSE, null, 2, null);

    @si3(c = "androidx.compose.foundation.gestures.DefaultTransformableState$transform$2", f = "TransformableState.kt", i = {}, l = {249}, m = "invokeSuspend", n = {}, s = {})
    public static final class a extends yrf implements wm6<r13, uy2<? super u1h>, Object> {
        public int a;
        public final /* synthetic */ tqa c;
        public final /* synthetic */ wm6<ing, uy2<? super u1h>, Object> d;

        /* JADX INFO: renamed from: mv3$a$a, reason: collision with other inner class name */
        @si3(c = "androidx.compose.foundation.gestures.DefaultTransformableState$transform$2$1", f = "TransformableState.kt", i = {}, l = {252}, m = "invokeSuspend", n = {}, s = {})
        public static final class C0544a extends yrf implements wm6<ing, uy2<? super u1h>, Object> {
            public int a;
            public /* synthetic */ Object b;
            public final /* synthetic */ mv3 c;
            public final /* synthetic */ wm6<ing, uy2<? super u1h>, Object> d;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public C0544a(mv3 mv3Var, wm6<? super ing, ? super uy2<? super u1h>, ? extends Object> wm6Var, uy2<? super C0544a> uy2Var) {
                super(2, uy2Var);
                this.c = mv3Var;
                this.d = wm6Var;
            }

            @Override // defpackage.wo0
            @dza
            public final uy2<u1h> create(@k1b Object obj, @dza uy2<?> uy2Var) {
                C0544a c0544a = new C0544a(this.c, this.d, uy2Var);
                c0544a.b = obj;
                return c0544a;
            }

            @Override // defpackage.wm6
            @k1b
            public final Object invoke(@dza ing ingVar, @k1b uy2<? super u1h> uy2Var) {
                return ((C0544a) create(ingVar, uy2Var)).invokeSuspend(u1h.a);
            }

            @Override // defpackage.wo0
            @k1b
            public final Object invokeSuspend(@dza Object obj) {
                Object coroutine_suspended = w08.getCOROUTINE_SUSPENDED();
                int i = this.a;
                try {
                    if (i == 0) {
                        opd.throwOnFailure(obj);
                        ing ingVar = (ing) this.b;
                        this.c.d.setValue(fb1.boxBoolean(true));
                        wm6<ing, uy2<? super u1h>, Object> wm6Var = this.d;
                        this.a = 1;
                        if (wm6Var.invoke(ingVar, this) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    } else {
                        if (i != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        opd.throwOnFailure(obj);
                    }
                    this.c.d.setValue(fb1.boxBoolean(false));
                    return u1h.a;
                } catch (Throwable th) {
                    this.c.d.setValue(fb1.boxBoolean(false));
                    throw th;
                }
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public a(tqa tqaVar, wm6<? super ing, ? super uy2<? super u1h>, ? extends Object> wm6Var, uy2<? super a> uy2Var) {
            super(2, uy2Var);
            this.c = tqaVar;
            this.d = wm6Var;
        }

        @Override // defpackage.wo0
        @dza
        public final uy2<u1h> create(@k1b Object obj, @dza uy2<?> uy2Var) {
            return mv3.this.new a(this.c, this.d, uy2Var);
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
                hra hraVar = mv3.this.c;
                ing ingVar = mv3.this.b;
                tqa tqaVar = this.c;
                C0544a c0544a = new C0544a(mv3.this, this.d, null);
                this.a = 1;
                if (hraVar.mutateWith(ingVar, tqaVar, c0544a, this) == coroutine_suspended) {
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

    public static final class b implements ing {
        public b() {
        }

        @Override // defpackage.ing
        /* JADX INFO: renamed from: transformBy-d-4ec7I */
        public void mo2297transformByd4ec7I(float f, long j, float f2) {
            mv3.this.getOnTransformation().invoke(Float.valueOf(f), kib.m2888boximpl(j), Float.valueOf(f2));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public mv3(@dza an6<? super Float, ? super kib, ? super Float, u1h> an6Var) {
        this.a = an6Var;
    }

    @dza
    public final an6<Float, kib, Float, u1h> getOnTransformation() {
        return this.a;
    }

    @Override // defpackage.jng
    public boolean isTransformInProgress() {
        return this.d.getValue().booleanValue();
    }

    @Override // defpackage.jng
    @k1b
    public Object transform(@dza tqa tqaVar, @dza wm6<? super ing, ? super uy2<? super u1h>, ? extends Object> wm6Var, @dza uy2<? super u1h> uy2Var) {
        Object objCoroutineScope = s13.coroutineScope(new a(tqaVar, wm6Var, null), uy2Var);
        return objCoroutineScope == w08.getCOROUTINE_SUSPENDED() ? objCoroutineScope : u1h.a;
    }
}
