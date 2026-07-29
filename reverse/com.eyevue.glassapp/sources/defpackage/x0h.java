package defpackage;

/* JADX INFO: loaded from: classes7.dex */
@p9f({"SMAP\nCoroutineContext.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CoroutineContext.kt\nkotlinx/coroutines/UndispatchedCoroutine\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 CoroutineContext.kt\nkotlinx/coroutines/CoroutineContextKt\n*L\n1#1,310:1\n1#2:311\n103#3,13:312\n*S KotlinDebug\n*F\n+ 1 CoroutineContext.kt\nkotlinx/coroutines/UndispatchedCoroutine\n*L\n265#1:312,13\n*E\n"})
public final class x0h<T> extends c8e<T> {

    @dza
    public final ThreadLocal<zvb<y03, Object>> e;
    private volatile boolean threadLocalIsSet;

    /* JADX WARN: Illegal instructions before constructor call */
    public x0h(@dza y03 y03Var, @dza uy2<? super T> uy2Var) {
        z0h z0hVar = z0h.a;
        super(y03Var.get(z0hVar) == null ? y03Var.plus(z0hVar) : y03Var, uy2Var);
        this.e = new ThreadLocal<>();
        if (uy2Var.getContext().get(yy2.s) instanceof g13) {
            return;
        }
        Object objUpdateThreadContext = m8g.updateThreadContext(y03Var, null);
        m8g.restoreThreadContext(y03Var, objUpdateThreadContext);
        saveThreadContext(y03Var, objUpdateThreadContext);
    }

    public final boolean clearThreadContext() {
        boolean z = this.threadLocalIsSet && this.e.get() == null;
        this.e.remove();
        return !z;
    }

    @Override // defpackage.c8e, defpackage.w0
    public void o(@k1b Object obj) {
        if (this.threadLocalIsSet) {
            zvb<y03, Object> zvbVar = this.e.get();
            if (zvbVar != null) {
                m8g.restoreThreadContext(zvbVar.component1(), zvbVar.component2());
            }
            this.e.remove();
        }
        Object objRecoverResult = bj2.recoverResult(obj, this.d);
        uy2<T> uy2Var = this.d;
        y03 context = uy2Var.getContext();
        Object objUpdateThreadContext = m8g.updateThreadContext(context, null);
        x0h<?> x0hVarUpdateUndispatchedCompletion = objUpdateThreadContext != m8g.a ? d13.updateUndispatchedCompletion(uy2Var, context, objUpdateThreadContext) : null;
        try {
            this.d.resumeWith(objRecoverResult);
            u1h u1hVar = u1h.a;
        } finally {
            if (x0hVarUpdateUndispatchedCompletion == null || x0hVarUpdateUndispatchedCompletion.clearThreadContext()) {
                m8g.restoreThreadContext(context, objUpdateThreadContext);
            }
        }
    }

    public final void saveThreadContext(@dza y03 y03Var, @k1b Object obj) {
        this.threadLocalIsSet = true;
        this.e.set(rtg.to(y03Var, obj));
    }
}
