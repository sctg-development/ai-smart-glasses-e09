package defpackage;

/* JADX INFO: loaded from: classes7.dex */
@p9f({"SMAP\nSafeCollector.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SafeCollector.kt\nkotlinx/coroutines/flow/internal/SafeCollector\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,182:1\n1#2:183\n*E\n"})
public final class y1e<T> extends xy2 implements dv5<T>, u13 {

    @dza
    @cb8
    public final dv5<T> a;

    @dza
    @cb8
    public final y03 b;

    @cb8
    public final int c;

    @k1b
    public y03 d;

    @k1b
    public uy2<? super u1h> e;

    /* JADX WARN: Multi-variable type inference failed */
    public y1e(@dza dv5<? super T> dv5Var, @dza y03 y03Var) {
        super(xwa.a, tr4.a);
        this.a = dv5Var;
        this.b = y03Var;
        this.c = ((Number) y03Var.fold(0, new wm6() { // from class: x1e
            @Override // defpackage.wm6
            public final Object invoke(Object obj, Object obj2) {
                return Integer.valueOf(y1e.collectContextSize$lambda$0(((Integer) obj).intValue(), (y03.b) obj2));
            }
        })).intValue();
    }

    private final void checkContext(y03 y03Var, y03 y03Var2, T t) {
        if (y03Var2 instanceof xf4) {
            exceptionTransparencyViolated((xf4) y03Var2, t);
        }
        b2e.checkContext(this, y03Var);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int collectContextSize$lambda$0(int i, y03.b bVar) {
        return i + 1;
    }

    private final void exceptionTransparencyViolated(xf4 xf4Var, Object obj) {
        throw new IllegalStateException(nlf.trimIndent("\n            Flow exception transparency is violated:\n                Previous 'emit' call has thrown exception " + xf4Var.b + ", but then emission attempt of value '" + obj + "' has been detected.\n                Emissions from 'catch' blocks are prohibited in order to avoid unspecified behaviour, 'Flow.catch' operator can be used instead.\n                For a more detailed explanation, please refer to Flow documentation.\n            ").toString());
    }

    @Override // defpackage.dv5
    @k1b
    public Object emit(T t, @dza uy2<? super u1h> uy2Var) {
        try {
            Object objEmit = emit(uy2Var, t);
            if (objEmit == w08.getCOROUTINE_SUSPENDED()) {
                zi3.probeCoroutineSuspended(uy2Var);
            }
            return objEmit == w08.getCOROUTINE_SUSPENDED() ? objEmit : u1h.a;
        } catch (Throwable th) {
            this.d = new xf4(th, uy2Var.getContext());
            throw th;
        }
    }

    @Override // defpackage.wo0, defpackage.u13
    @k1b
    public u13 getCallerFrame() {
        uy2<? super u1h> uy2Var = this.e;
        if (uy2Var instanceof u13) {
            return (u13) uy2Var;
        }
        return null;
    }

    @Override // defpackage.xy2, defpackage.uy2
    @dza
    public y03 getContext() {
        y03 y03Var = this.d;
        return y03Var == null ? tr4.a : y03Var;
    }

    @Override // defpackage.wo0, defpackage.u13
    @k1b
    public StackTraceElement getStackTraceElement() {
        return null;
    }

    @Override // defpackage.wo0
    @dza
    public Object invokeSuspend(@dza Object obj) {
        Throwable thM3128exceptionOrNullimpl = lpd.m3128exceptionOrNullimpl(obj);
        if (thM3128exceptionOrNullimpl != null) {
            this.d = new xf4(thM3128exceptionOrNullimpl, getContext());
        }
        uy2<? super u1h> uy2Var = this.e;
        if (uy2Var != null) {
            uy2Var.resumeWith(obj);
        }
        return w08.getCOROUTINE_SUSPENDED();
    }

    @Override // defpackage.xy2, defpackage.wo0
    public void releaseIntercepted() {
        super.releaseIntercepted();
    }

    private final Object emit(uy2<? super u1h> uy2Var, T t) {
        y03 context = uy2Var.getContext();
        x68.ensureActive(context);
        y03 y03Var = this.d;
        if (y03Var != context) {
            checkContext(context, y03Var, t);
            this.d = context;
        }
        this.e = uy2Var;
        an6 an6Var = z1e.a;
        dv5<T> dv5Var = this.a;
        t08.checkNotNull(dv5Var, "null cannot be cast to non-null type kotlinx.coroutines.flow.FlowCollector<kotlin.Any?>");
        t08.checkNotNull(this, "null cannot be cast to non-null type kotlin.coroutines.Continuation<kotlin.Unit>");
        Object objInvoke = an6Var.invoke(dv5Var, t, this);
        if (!t08.areEqual(objInvoke, w08.getCOROUTINE_SUSPENDED())) {
            this.e = null;
        }
        return objInvoke;
    }
}
