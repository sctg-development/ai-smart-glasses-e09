package defpackage;

/* JADX INFO: loaded from: classes7.dex */
@p9f({"SMAP\nCompletionState.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CompletionState.kt\nkotlinx/coroutines/CompletionStateKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 StackTraceRecovery.kt\nkotlinx/coroutines/internal/StackTraceRecoveryKt\n*L\n1#1,51:1\n1#2:52\n57#3,2:53\n57#3,2:55\n*S KotlinDebug\n*F\n+ 1 CompletionState.kt\nkotlinx/coroutines/CompletionStateKt\n*L\n11#1:53,2\n16#1:55,2\n*E\n"})
public final class bj2 {
    @dza
    public static final <T> Object recoverResult(@k1b Object obj, @dza uy2<? super T> uy2Var) {
        if (obj instanceof xi2) {
            lpd.a aVar = lpd.b;
            return lpd.m3125constructorimpl(opd.createFailure(((xi2) obj).a));
        }
        lpd.a aVar2 = lpd.b;
        return lpd.m3125constructorimpl(obj);
    }

    @k1b
    public static final <T> Object toState(@dza Object obj) {
        Throwable thM3128exceptionOrNullimpl = lpd.m3128exceptionOrNullimpl(obj);
        return thM3128exceptionOrNullimpl == null ? obj : new xi2(thM3128exceptionOrNullimpl, false, 2, null);
    }

    @k1b
    public static final <T> Object toState(@dza Object obj, @dza ko1<?> ko1Var) {
        Throwable thM3128exceptionOrNullimpl = lpd.m3128exceptionOrNullimpl(obj);
        return thM3128exceptionOrNullimpl == null ? obj : new xi2(thM3128exceptionOrNullimpl, false, 2, null);
    }
}
