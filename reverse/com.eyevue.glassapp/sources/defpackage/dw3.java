package defpackage;

/* JADX INFO: loaded from: classes7.dex */
public class dw3<T> extends w0<T> implements bw3<T> {
    public dw3(@dza y03 y03Var, boolean z) {
        super(y03Var, true, z);
    }

    public static /* synthetic */ <T> Object q(dw3<T> dw3Var, uy2<? super T> uy2Var) throws Throwable {
        Object objB = dw3Var.b(uy2Var);
        w08.getCOROUTINE_SUSPENDED();
        return objB;
    }

    @Override // defpackage.bw3
    @k1b
    public Object await(@dza uy2<? super T> uy2Var) {
        return q(this, uy2Var);
    }

    @Override // defpackage.bw3
    public T getCompleted() {
        return (T) getCompletedInternal$kotlinx_coroutines_core();
    }

    @Override // defpackage.bw3
    @dza
    public ice<T> getOnAwait() {
        ice<T> iceVar = (ice<T>) f();
        t08.checkNotNull(iceVar, "null cannot be cast to non-null type kotlinx.coroutines.selects.SelectClause1<T of kotlinx.coroutines.DeferredCoroutine>");
        return iceVar;
    }
}
