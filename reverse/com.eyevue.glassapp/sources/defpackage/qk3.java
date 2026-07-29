package defpackage;

/* JADX INFO: loaded from: classes7.dex */
public final class qk3<T, R> extends pk3<T, R> implements uy2<R> {

    @dza
    public an6<? super pk3<?, ?>, Object, ? super uy2<Object>, ? extends Object> a;

    @k1b
    public Object b;

    @k1b
    public uy2<Object> c;

    @dza
    public Object d;

    @p9f({"SMAP\nContinuation.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Continuation.kt\nkotlin/coroutines/ContinuationKt$Continuation$1\n+ 2 DeepRecursive.kt\nkotlin/DeepRecursiveScopeImpl\n*L\n1#1,71:1\n182#2,6:72\n*E\n"})
    public static final class a implements uy2<Object> {
        public final /* synthetic */ y03 a;
        public final /* synthetic */ qk3 b;
        public final /* synthetic */ an6 c;
        public final /* synthetic */ uy2 d;

        public a(y03 y03Var, qk3 qk3Var, an6 an6Var, uy2 uy2Var) {
            this.a = y03Var;
            this.b = qk3Var;
            this.c = an6Var;
            this.d = uy2Var;
        }

        @Override // defpackage.uy2
        public y03 getContext() {
            return this.a;
        }

        @Override // defpackage.uy2
        public void resumeWith(Object obj) {
            this.b.a = this.c;
            this.b.c = this.d;
            this.b.d = obj;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public qk3(@dza an6<? super pk3<T, R>, ? super T, ? super uy2<? super R>, ? extends Object> an6Var, T t) {
        super(null);
        t08.checkNotNullParameter(an6Var, "block");
        this.a = an6Var;
        this.b = t;
        t08.checkNotNull(this, "null cannot be cast to non-null type kotlin.coroutines.Continuation<kotlin.Any?>");
        this.c = this;
        this.d = ok3.a;
    }

    private final uy2<Object> crossFunctionCompletion(an6<? super pk3<?, ?>, Object, ? super uy2<Object>, ? extends Object> an6Var, uy2<Object> uy2Var) {
        return new a(tr4.a, this, an6Var, uy2Var);
    }

    @Override // defpackage.pk3
    @k1b
    public Object callRecursive(T t, @dza uy2<? super R> uy2Var) {
        t08.checkNotNull(uy2Var, "null cannot be cast to non-null type kotlin.coroutines.Continuation<kotlin.Any?>");
        this.c = uy2Var;
        this.b = t;
        Object coroutine_suspended = w08.getCOROUTINE_SUSPENDED();
        if (coroutine_suspended == w08.getCOROUTINE_SUSPENDED()) {
            zi3.probeCoroutineSuspended(uy2Var);
        }
        return coroutine_suspended;
    }

    @Override // defpackage.uy2
    @dza
    public y03 getContext() {
        return tr4.a;
    }

    @Override // defpackage.uy2
    public void resumeWith(@dza Object obj) {
        this.c = null;
        this.d = obj;
    }

    public final R runCallLoop() {
        while (true) {
            R r = (R) this.d;
            uy2<Object> uy2Var = this.c;
            if (uy2Var == null) {
                opd.throwOnFailure(r);
                return r;
            }
            if (lpd.m3127equalsimpl0(ok3.a, r)) {
                try {
                    an6<? super pk3<?, ?>, Object, ? super uy2<Object>, ? extends Object> an6Var = this.a;
                    Object obj = this.b;
                    Object objWrapWithContinuationImpl = !(an6Var instanceof wo0) ? v08.wrapWithContinuationImpl(an6Var, this, obj, uy2Var) : ((an6) kug.beforeCheckcastToFunctionOfArity(an6Var, 3)).invoke(this, obj, uy2Var);
                    if (objWrapWithContinuationImpl != w08.getCOROUTINE_SUSPENDED()) {
                        lpd.a aVar = lpd.b;
                        uy2Var.resumeWith(lpd.m3125constructorimpl(objWrapWithContinuationImpl));
                    }
                } catch (Throwable th) {
                    lpd.a aVar2 = lpd.b;
                    uy2Var.resumeWith(lpd.m3125constructorimpl(opd.createFailure(th)));
                }
            } else {
                this.d = ok3.a;
                uy2Var.resumeWith(r);
            }
        }
    }

    @Override // defpackage.pk3
    @k1b
    public <U, S> Object callRecursive(@dza nk3<U, S> nk3Var, U u, @dza uy2<? super S> uy2Var) {
        an6<pk3<U, S>, U, uy2<? super S>, Object> block$kotlin_stdlib = nk3Var.getBlock$kotlin_stdlib();
        t08.checkNotNull(block$kotlin_stdlib, "null cannot be cast to non-null type @[ExtensionFunctionType] kotlin.coroutines.SuspendFunction2<kotlin.DeepRecursiveScope<*, *>, kotlin.Any?, kotlin.Any?>");
        an6<? super pk3<?, ?>, Object, ? super uy2<Object>, ? extends Object> an6Var = this.a;
        if (block$kotlin_stdlib != an6Var) {
            this.a = block$kotlin_stdlib;
            t08.checkNotNull(uy2Var, "null cannot be cast to non-null type kotlin.coroutines.Continuation<kotlin.Any?>");
            this.c = crossFunctionCompletion(an6Var, uy2Var);
        } else {
            t08.checkNotNull(uy2Var, "null cannot be cast to non-null type kotlin.coroutines.Continuation<kotlin.Any?>");
            this.c = uy2Var;
        }
        this.b = u;
        Object coroutine_suspended = w08.getCOROUTINE_SUSPENDED();
        if (coroutine_suspended == w08.getCOROUTINE_SUSPENDED()) {
            zi3.probeCoroutineSuspended(uy2Var);
        }
        return coroutine_suspended;
    }
}
