package defpackage;

/* JADX INFO: loaded from: classes7.dex */
@p9f({"SMAP\nCompletableDeferred.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CompletableDeferred.kt\nkotlinx/coroutines/CompletableDeferredKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,91:1\n1#2:92\n*E\n"})
public final class hf2 {
    @dza
    public static final <T> ff2<T> CompletableDeferred(@k1b s68 s68Var) {
        return new gf2(s68Var);
    }

    public static /* synthetic */ ff2 CompletableDeferred$default(s68 s68Var, int i, Object obj) {
        if ((i & 1) != 0) {
            s68Var = null;
        }
        return CompletableDeferred(s68Var);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final <T> boolean completeWith(@dza ff2<T> ff2Var, @dza Object obj) {
        Throwable thM3128exceptionOrNullimpl = lpd.m3128exceptionOrNullimpl(obj);
        return thM3128exceptionOrNullimpl == null ? ff2Var.complete(obj) : ff2Var.completeExceptionally(thM3128exceptionOrNullimpl);
    }

    @dza
    public static final <T> ff2<T> CompletableDeferred(T t) {
        gf2 gf2Var = new gf2(null);
        gf2Var.complete(t);
        return gf2Var;
    }
}
