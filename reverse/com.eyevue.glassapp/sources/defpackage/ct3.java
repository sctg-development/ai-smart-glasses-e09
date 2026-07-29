package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class ct3 implements h9e {

    @dza
    public final gm6<Float, Float> a;

    @dza
    public final c9e b = new b();

    @dza
    public final hra c = new hra();

    @dza
    public final jqa<Boolean> d;

    @dza
    public final jqa<Boolean> e;

    @dza
    public final jqa<Boolean> f;

    @si3(c = "androidx.compose.foundation.gestures.DefaultScrollableState$scroll$2", f = "ScrollableState.kt", i = {}, l = {201}, m = "invokeSuspend", n = {}, s = {})
    public static final class a extends yrf implements wm6<r13, uy2<? super u1h>, Object> {
        public int a;
        public final /* synthetic */ tqa c;
        public final /* synthetic */ wm6<c9e, uy2<? super u1h>, Object> d;

        /* JADX INFO: renamed from: ct3$a$a, reason: collision with other inner class name */
        @si3(c = "androidx.compose.foundation.gestures.DefaultScrollableState$scroll$2$1", f = "ScrollableState.kt", i = {}, l = {qm2.m}, m = "invokeSuspend", n = {}, s = {})
        public static final class C0307a extends yrf implements wm6<c9e, uy2<? super u1h>, Object> {
            public int a;
            public /* synthetic */ Object b;
            public final /* synthetic */ ct3 c;
            public final /* synthetic */ wm6<c9e, uy2<? super u1h>, Object> d;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public C0307a(ct3 ct3Var, wm6<? super c9e, ? super uy2<? super u1h>, ? extends Object> wm6Var, uy2<? super C0307a> uy2Var) {
                super(2, uy2Var);
                this.c = ct3Var;
                this.d = wm6Var;
            }

            @Override // defpackage.wo0
            @dza
            public final uy2<u1h> create(@k1b Object obj, @dza uy2<?> uy2Var) {
                C0307a c0307a = new C0307a(this.c, this.d, uy2Var);
                c0307a.b = obj;
                return c0307a;
            }

            @Override // defpackage.wm6
            @k1b
            public final Object invoke(@dza c9e c9eVar, @k1b uy2<? super u1h> uy2Var) {
                return ((C0307a) create(c9eVar, uy2Var)).invokeSuspend(u1h.a);
            }

            @Override // defpackage.wo0
            @k1b
            public final Object invokeSuspend(@dza Object obj) {
                Object coroutine_suspended = w08.getCOROUTINE_SUSPENDED();
                int i = this.a;
                try {
                    if (i == 0) {
                        opd.throwOnFailure(obj);
                        c9e c9eVar = (c9e) this.b;
                        this.c.d.setValue(fb1.boxBoolean(true));
                        wm6<c9e, uy2<? super u1h>, Object> wm6Var = this.d;
                        this.a = 1;
                        if (wm6Var.invoke(c9eVar, this) == coroutine_suspended) {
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
        public a(tqa tqaVar, wm6<? super c9e, ? super uy2<? super u1h>, ? extends Object> wm6Var, uy2<? super a> uy2Var) {
            super(2, uy2Var);
            this.c = tqaVar;
            this.d = wm6Var;
        }

        @Override // defpackage.wo0
        @dza
        public final uy2<u1h> create(@k1b Object obj, @dza uy2<?> uy2Var) {
            return ct3.this.new a(this.c, this.d, uy2Var);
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
                hra hraVar = ct3.this.c;
                c9e c9eVar = ct3.this.b;
                tqa tqaVar = this.c;
                C0307a c0307a = new C0307a(ct3.this, this.d, null);
                this.a = 1;
                if (hraVar.mutateWith(c9eVar, tqaVar, c0307a, this) == coroutine_suspended) {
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

    public static final class b implements c9e {
        public b() {
        }

        @Override // defpackage.c9e
        public float scrollBy(float f) {
            if (Float.isNaN(f)) {
                return 0.0f;
            }
            float fFloatValue = ct3.this.getOnDelta().invoke(Float.valueOf(f)).floatValue();
            ct3.this.e.setValue(Boolean.valueOf(fFloatValue > 0.0f));
            ct3.this.f.setValue(Boolean.valueOf(fFloatValue < 0.0f));
            return fFloatValue;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public ct3(@dza gm6<? super Float, Float> gm6Var) {
        this.a = gm6Var;
        Boolean bool = Boolean.FALSE;
        this.d = o7f.mutableStateOf$default(bool, null, 2, null);
        this.e = o7f.mutableStateOf$default(bool, null, 2, null);
        this.f = o7f.mutableStateOf$default(bool, null, 2, null);
    }

    @Override // defpackage.h9e
    public float dispatchRawDelta(float f) {
        return this.a.invoke(Float.valueOf(f)).floatValue();
    }

    @Override // defpackage.h9e
    public boolean getLastScrolledBackward() {
        return this.f.getValue().booleanValue();
    }

    @Override // defpackage.h9e
    public boolean getLastScrolledForward() {
        return this.e.getValue().booleanValue();
    }

    @dza
    public final gm6<Float, Float> getOnDelta() {
        return this.a;
    }

    @Override // defpackage.h9e
    public boolean isScrollInProgress() {
        return this.d.getValue().booleanValue();
    }

    @Override // defpackage.h9e
    @k1b
    public Object scroll(@dza tqa tqaVar, @dza wm6<? super c9e, ? super uy2<? super u1h>, ? extends Object> wm6Var, @dza uy2<? super u1h> uy2Var) {
        Object objCoroutineScope = s13.coroutineScope(new a(tqaVar, wm6Var, null), uy2Var);
        return objCoroutineScope == w08.getCOROUTINE_SUSPENDED() ? objCoroutineScope : u1h.a;
    }
}
