package defpackage;

/* JADX INFO: loaded from: classes7.dex */
public final class gf2<T> extends b78 implements ff2<T> {
    public gf2(@k1b s68 s68Var) {
        super(true);
        i(s68Var);
    }

    @Override // defpackage.bw3
    @k1b
    public Object await(@dza uy2<? super T> uy2Var) throws Throwable {
        Object objB = b(uy2Var);
        w08.getCOROUTINE_SUSPENDED();
        return objB;
    }

    @Override // defpackage.ff2
    public boolean complete(T t) {
        return makeCompleting$kotlinx_coroutines_core(t);
    }

    @Override // defpackage.ff2
    public boolean completeExceptionally(@dza Throwable th) {
        return makeCompleting$kotlinx_coroutines_core(new xi2(th, false, 2, null));
    }

    @Override // defpackage.bw3
    public T getCompleted() {
        return (T) getCompletedInternal$kotlinx_coroutines_core();
    }

    @Override // defpackage.bw3
    @dza
    public ice<T> getOnAwait() {
        ice<T> iceVar = (ice<T>) f();
        t08.checkNotNull(iceVar, "null cannot be cast to non-null type kotlinx.coroutines.selects.SelectClause1<T of kotlinx.coroutines.CompletableDeferredImpl>");
        return iceVar;
    }

    @Override // defpackage.b78
    public boolean getOnCancelComplete$kotlinx_coroutines_core() {
        return true;
    }
}
