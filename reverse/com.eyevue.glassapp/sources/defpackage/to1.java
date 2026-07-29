package defpackage;

/* JADX INFO: loaded from: classes7.dex */
@p9f({"SMAP\nCancellable.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Cancellable.kt\nkotlinx/coroutines/intrinsics/CancellableKt\n*L\n1#1,64:1\n45#1,6:65\n45#1,6:71\n45#1,6:77\n*S KotlinDebug\n*F\n+ 1 Cancellable.kt\nkotlinx/coroutines/intrinsics/CancellableKt\n*L\n15#1:65,6\n25#1:71,6\n34#1:77,6\n*E\n"})
public final class to1 {
    private static final void dispatcherFailure(uy2<?> uy2Var, Throwable th) throws Throwable {
        lpd.a aVar = lpd.b;
        uy2Var.resumeWith(lpd.m3125constructorimpl(opd.createFailure(th)));
        throw th;
    }

    private static final void runSafely(uy2<?> uy2Var, dm6<u1h> dm6Var) throws Throwable {
        try {
            dm6Var.invoke();
        } catch (Throwable th) {
            dispatcherFailure(uy2Var, th);
        }
    }

    @sx7
    public static final <T> void startCoroutineCancellable(@dza gm6<? super uy2<? super T>, ? extends Object> gm6Var, @dza uy2<? super T> uy2Var) throws Throwable {
        try {
            uy2 uy2VarIntercepted = v08.intercepted(v08.createCoroutineUnintercepted(gm6Var, uy2Var));
            lpd.a aVar = lpd.b;
            z74.resumeCancellableWith(uy2VarIntercepted, lpd.m3125constructorimpl(u1h.a));
        } catch (Throwable th) {
            dispatcherFailure(uy2Var, th);
        }
    }

    public static final <R, T> void startCoroutineCancellable(@dza wm6<? super R, ? super uy2<? super T>, ? extends Object> wm6Var, R r, @dza uy2<? super T> uy2Var) {
        try {
            uy2 uy2VarIntercepted = v08.intercepted(v08.createCoroutineUnintercepted(wm6Var, r, uy2Var));
            lpd.a aVar = lpd.b;
            z74.resumeCancellableWith(uy2VarIntercepted, lpd.m3125constructorimpl(u1h.a));
        } catch (Throwable th) {
            dispatcherFailure(uy2Var, th);
        }
    }

    public static final void startCoroutineCancellable(@dza uy2<? super u1h> uy2Var, @dza uy2<?> uy2Var2) throws Throwable {
        try {
            uy2 uy2VarIntercepted = v08.intercepted(uy2Var);
            lpd.a aVar = lpd.b;
            z74.resumeCancellableWith(uy2VarIntercepted, lpd.m3125constructorimpl(u1h.a));
        } catch (Throwable th) {
            dispatcherFailure(uy2Var2, th);
        }
    }
}
