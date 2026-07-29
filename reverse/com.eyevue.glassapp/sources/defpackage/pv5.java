package defpackage;

/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class pv5 {

    /* JADX INFO: Add missing generic type declarations: [T] */
    public static final class a<T> implements dv5<T> {
        public final /* synthetic */ wm6<T, uy2<? super u1h>, Object> a;

        /* JADX INFO: renamed from: pv5$a$a, reason: collision with other inner class name */
        public static final class C0607a extends xy2 {
            public /* synthetic */ Object a;
            public int c;

            public C0607a(uy2<? super C0607a> uy2Var) {
                super(uy2Var);
            }

            @Override // defpackage.wo0
            public final Object invokeSuspend(Object obj) {
                this.a = obj;
                this.c |= Integer.MIN_VALUE;
                return a.this.emit(null, this);
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        public a(wm6<? super T, ? super uy2<? super u1h>, ? extends Object> wm6Var) {
            this.a = wm6Var;
        }

        @Override // defpackage.dv5
        public Object emit(T t, uy2<? super u1h> uy2Var) {
            Object objInvoke = this.a.invoke(t, uy2Var);
            return objInvoke == w08.getCOROUTINE_SUSPENDED() ? objInvoke : u1h.a;
        }

        public Object emit$$forInline(T t, uy2<? super u1h> uy2Var) {
            wp7.mark(4);
            new C0607a(uy2Var);
            wp7.mark(5);
            this.a.invoke(t, uy2Var);
            return u1h.a;
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    @p9f({"SMAP\nCollect.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Collect.kt\nkotlinx/coroutines/flow/FlowKt__CollectKt$collectIndexed$2\n+ 2 FlowExceptions.common.kt\nkotlinx/coroutines/flow/internal/FlowExceptions_commonKt\n*L\n1#1,114:1\n29#2,4:115\n*S KotlinDebug\n*F\n+ 1 Collect.kt\nkotlinx/coroutines/flow/FlowKt__CollectKt$collectIndexed$2\n*L\n58#1:115,4\n*E\n"})
    public static final class b<T> implements dv5<T> {
        public int a;
        public final /* synthetic */ an6<Integer, T, uy2<? super u1h>, Object> b;

        public static final class a extends xy2 {
            public /* synthetic */ Object a;
            public int c;

            public a(uy2<? super a> uy2Var) {
                super(uy2Var);
            }

            @Override // defpackage.wo0
            public final Object invokeSuspend(Object obj) {
                this.a = obj;
                this.c |= Integer.MIN_VALUE;
                return b.this.emit(null, this);
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        public b(an6<? super Integer, ? super T, ? super uy2<? super u1h>, ? extends Object> an6Var) {
            this.b = an6Var;
        }

        @Override // defpackage.dv5
        public Object emit(T t, uy2<? super u1h> uy2Var) {
            an6<Integer, T, uy2<? super u1h>, Object> an6Var = this.b;
            int i = this.a;
            this.a = i + 1;
            if (i < 0) {
                throw new ArithmeticException("Index overflow has happened");
            }
            Object objInvoke = an6Var.invoke(fb1.boxInt(i), t, uy2Var);
            return objInvoke == w08.getCOROUTINE_SUSPENDED() ? objInvoke : u1h.a;
        }

        public Object emit$$forInline(T t, uy2<? super u1h> uy2Var) {
            wp7.mark(4);
            new a(uy2Var);
            wp7.mark(5);
            an6<Integer, T, uy2<? super u1h>, Object> an6Var = this.b;
            int i = this.a;
            this.a = i + 1;
            if (i < 0) {
                throw new ArithmeticException("Index overflow has happened");
            }
            an6Var.invoke(Integer.valueOf(i), t, uy2Var);
            return u1h.a;
        }
    }

    @si3(c = "kotlinx.coroutines.flow.FlowKt__CollectKt$launchIn$1", f = "Collect.kt", i = {}, l = {46}, m = "invokeSuspend", n = {}, s = {})
    public static final class c extends yrf implements wm6<r13, uy2<? super u1h>, Object> {
        public int a;
        public final /* synthetic */ iu5<T> b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public c(iu5<? extends T> iu5Var, uy2<? super c> uy2Var) {
            super(2, uy2Var);
            this.b = iu5Var;
        }

        @Override // defpackage.wo0
        public final uy2<u1h> create(Object obj, uy2<?> uy2Var) {
            return new c(this.b, uy2Var);
        }

        @Override // defpackage.wm6
        public final Object invoke(r13 r13Var, uy2<? super u1h> uy2Var) {
            return ((c) create(r13Var, uy2Var)).invokeSuspend(u1h.a);
        }

        @Override // defpackage.wo0
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = w08.getCOROUTINE_SUSPENDED();
            int i = this.a;
            if (i == 0) {
                opd.throwOnFailure(obj);
                iu5<T> iu5Var = this.b;
                this.a = 1;
                if (mv5.collect(iu5Var, this) == coroutine_suspended) {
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

    @k1b
    public static final Object collect(@dza iu5<?> iu5Var, @dza uy2<? super u1h> uy2Var) {
        Object objCollect = iu5Var.collect(vya.a, uy2Var);
        return objCollect == w08.getCOROUTINE_SUSPENDED() ? objCollect : u1h.a;
    }

    @qz3(level = uz3.HIDDEN, message = "Backwards compatibility with JS and K/N")
    private static final /* synthetic */ <T> Object collect$$forInline(iu5<? extends T> iu5Var, wm6<? super T, ? super uy2<? super u1h>, ? extends Object> wm6Var, uy2<? super u1h> uy2Var) {
        a aVar = new a(wm6Var);
        wp7.mark(0);
        iu5Var.collect(aVar, uy2Var);
        wp7.mark(1);
        return u1h.a;
    }

    @k1b
    public static final <T> Object collectIndexed(@dza iu5<? extends T> iu5Var, @dza an6<? super Integer, ? super T, ? super uy2<? super u1h>, ? extends Object> an6Var, @dza uy2<? super u1h> uy2Var) {
        Object objCollect = iu5Var.collect(new b(an6Var), uy2Var);
        return objCollect == w08.getCOROUTINE_SUSPENDED() ? objCollect : u1h.a;
    }

    private static final <T> Object collectIndexed$$forInline(iu5<? extends T> iu5Var, an6<? super Integer, ? super T, ? super uy2<? super u1h>, ? extends Object> an6Var, uy2<? super u1h> uy2Var) {
        b bVar = new b(an6Var);
        wp7.mark(0);
        iu5Var.collect(bVar, uy2Var);
        wp7.mark(1);
        return u1h.a;
    }

    @k1b
    public static final <T> Object collectLatest(@dza iu5<? extends T> iu5Var, @dza wm6<? super T, ? super uy2<? super u1h>, ? extends Object> wm6Var, @dza uy2<? super u1h> uy2Var) {
        Object objCollect = mv5.collect(rv5.buffer$default(mv5.mapLatest(iu5Var, wm6Var), 0, null, 2, null), uy2Var);
        return objCollect == w08.getCOROUTINE_SUSPENDED() ? objCollect : u1h.a;
    }

    @k1b
    public static final <T> Object emitAll(@dza dv5<? super T> dv5Var, @dza iu5<? extends T> iu5Var, @dza uy2<? super u1h> uy2Var) {
        mv5.ensureActive(dv5Var);
        Object objCollect = iu5Var.collect(dv5Var, uy2Var);
        return objCollect == w08.getCOROUTINE_SUSPENDED() ? objCollect : u1h.a;
    }

    @dza
    public static final <T> s68 launchIn(@dza iu5<? extends T> iu5Var, @dza r13 r13Var) {
        return of1.launch$default(r13Var, null, null, new c(iu5Var, null), 3, null);
    }

    @qz3(level = uz3.HIDDEN, message = "Backwards compatibility with JS and K/N")
    public static final /* synthetic */ <T> Object collect(iu5<? extends T> iu5Var, wm6<? super T, ? super uy2<? super u1h>, ? extends Object> wm6Var, uy2<? super u1h> uy2Var) {
        Object objCollect = iu5Var.collect(new a(wm6Var), uy2Var);
        return objCollect == w08.getCOROUTINE_SUSPENDED() ? objCollect : u1h.a;
    }
}
