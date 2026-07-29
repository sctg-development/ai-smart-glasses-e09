package defpackage;

/* JADX INFO: loaded from: classes7.dex */
public final class so1<T> implements ro1<T> {

    @dza
    public final iu5<T> a;

    @p9f({"SMAP\nContext.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Context.kt\nkotlinx/coroutines/flow/CancellableFlowImpl$collect$2\n+ 2 CoroutineScope.kt\nkotlinx/coroutines/CoroutineScopeKt\n*L\n1#1,281:1\n326#2:282\n*S KotlinDebug\n*F\n+ 1 Context.kt\nkotlinx/coroutines/flow/CancellableFlowImpl$collect$2\n*L\n270#1:282\n*E\n"})
    public static final class a<T> implements dv5 {
        public final /* synthetic */ dv5<T> a;

        /* JADX INFO: renamed from: so1$a$a, reason: collision with other inner class name */
        @si3(c = "kotlinx.coroutines.flow.CancellableFlowImpl$collect$2", f = "Context.kt", i = {}, l = {271}, m = "emit", n = {}, s = {})
        public static final class C0652a extends xy2 {
            public /* synthetic */ Object a;
            public final /* synthetic */ a<T> b;
            public int c;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public C0652a(a<? super T> aVar, uy2<? super C0652a> uy2Var) {
                super(uy2Var);
                this.b = aVar;
            }

            @Override // defpackage.wo0
            public final Object invokeSuspend(Object obj) {
                this.a = obj;
                this.c |= Integer.MIN_VALUE;
                return this.b.emit(null, this);
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        public a(dv5<? super T> dv5Var) {
            this.a = dv5Var;
        }

        /* JADX WARN: Code duplicated, block: B:7:0x0013  */
        @Override // defpackage.dv5
        public final Object emit(T t, uy2<? super u1h> uy2Var) {
            C0652a c0652a;
            if (uy2Var instanceof C0652a) {
                c0652a = (C0652a) uy2Var;
                int i = c0652a.c;
                if ((i & Integer.MIN_VALUE) != 0) {
                    c0652a.c = i - Integer.MIN_VALUE;
                } else {
                    c0652a = new C0652a(this, uy2Var);
                }
            } else {
                c0652a = new C0652a(this, uy2Var);
            }
            Object obj = c0652a.a;
            Object coroutine_suspended = w08.getCOROUTINE_SUSPENDED();
            int i2 = c0652a.c;
            if (i2 == 0) {
                opd.throwOnFailure(obj);
                x68.ensureActive(c0652a.getContext());
                dv5<T> dv5Var = this.a;
                c0652a.c = 1;
                if (dv5Var.emit(t, c0652a) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i2 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                opd.throwOnFailure(obj);
            }
            return u1h.a;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public so1(@dza iu5<? extends T> iu5Var) {
        this.a = iu5Var;
    }

    @Override // defpackage.iu5
    @k1b
    public Object collect(@dza dv5<? super T> dv5Var, @dza uy2<? super u1h> uy2Var) {
        Object objCollect = this.a.collect(new a(dv5Var), uy2Var);
        return objCollect == w08.getCOROUTINE_SUSPENDED() ? objCollect : u1h.a;
    }
}
