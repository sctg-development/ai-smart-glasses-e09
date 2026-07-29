package defpackage;

/* JADX INFO: loaded from: classes7.dex */
@p9f({"SMAP\nChannelFlow.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ChannelFlow.kt\nkotlinx/coroutines/flow/internal/ChannelFlowKt\n+ 2 CoroutineContext.kt\nkotlinx/coroutines/CoroutineContextKt\n*L\n1#1,241:1\n91#2,5:242\n*S KotlinDebug\n*F\n+ 1 ChannelFlow.kt\nkotlinx/coroutines/flow/internal/ChannelFlowKt\n*L\n222#1:242,5\n*E\n"})
public final class gs1 {
    @dza
    public static final <T> es1<T> asChannelFlow(@dza iu5<? extends T> iu5Var) {
        es1<T> es1Var = iu5Var instanceof es1 ? (es1) iu5Var : null;
        if (es1Var == null) {
            return new js1(iu5Var, null, 0, null, 14, null);
        }
        return es1Var;
    }

    @k1b
    public static final <T, V> Object withContextUndispatched(@dza y03 y03Var, V v, @dza Object obj, @dza wm6<? super V, ? super uy2<? super T>, ? extends Object> wm6Var, @dza uy2<? super T> uy2Var) {
        Object objUpdateThreadContext = m8g.updateThreadContext(y03Var, obj);
        try {
            idf idfVar = new idf(uy2Var, y03Var);
            Object objWrapWithContinuationImpl = !(wm6Var instanceof wo0) ? v08.wrapWithContinuationImpl(wm6Var, v, idfVar) : ((wm6) kug.beforeCheckcastToFunctionOfArity(wm6Var, 2)).invoke(v, idfVar);
            m8g.restoreThreadContext(y03Var, objUpdateThreadContext);
            if (objWrapWithContinuationImpl == w08.getCOROUTINE_SUSPENDED()) {
                zi3.probeCoroutineSuspended(uy2Var);
            }
            return objWrapWithContinuationImpl;
        } catch (Throwable th) {
            m8g.restoreThreadContext(y03Var, objUpdateThreadContext);
            throw th;
        }
    }

    public static /* synthetic */ Object withContextUndispatched$default(y03 y03Var, Object obj, Object obj2, wm6 wm6Var, uy2 uy2Var, int i, Object obj3) {
        if ((i & 4) != 0) {
            obj2 = m8g.threadContextElements(y03Var);
        }
        return withContextUndispatched(y03Var, obj, obj2, wm6Var, uy2Var);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final <T> dv5<T> withUndispatchedContextCollector(dv5<? super T> dv5Var, y03 y03Var) {
        return ((dv5Var instanceof wfe) || (dv5Var instanceof vya)) ? dv5Var : new w0h(dv5Var, y03Var);
    }
}
