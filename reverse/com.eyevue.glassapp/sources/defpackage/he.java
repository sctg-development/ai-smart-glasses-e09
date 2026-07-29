package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class he {
    public static /* synthetic */ void AtomicReference$annotations() {
    }

    public static final long currentThreadId() {
        return Thread.currentThread().getId();
    }

    @dza
    public static final String currentThreadName() {
        return Thread.currentThread().getName();
    }

    public static final void ensureMutable(@dza Object obj) {
    }

    public static final int identityHashCode(@k1b Object obj) {
        return System.identityHashCode(obj);
    }

    public static final void invokeComposable(@dza jm2 jm2Var, @dza wm6<? super jm2, ? super Integer, u1h> wm6Var) {
        t08.checkNotNull(wm6Var, "null cannot be cast to non-null type kotlin.Function2<androidx.compose.runtime.Composer, kotlin.Int, kotlin.Unit>");
        ((wm6) kug.beforeCheckcastToFunctionOfArity(wm6Var, 2)).invoke(jm2Var, 1);
    }

    public static final <T> T invokeComposableForResult(@dza jm2 jm2Var, @dza wm6<? super jm2, ? super Integer, ? extends T> wm6Var) {
        t08.checkNotNull(wm6Var, "null cannot be cast to non-null type kotlin.Function2<androidx.compose.runtime.Composer, kotlin.Int, T of androidx.compose.runtime.ActualJvm_jvmKt.invokeComposableForResult>");
        return (T) ((wm6) kug.beforeCheckcastToFunctionOfArity(wm6Var, 2)).invoke(jm2Var, 1);
    }

    @o1d
    /* JADX INFO: renamed from: synchronized, reason: not valid java name */
    public static final <R> R m2167synchronized(@dza Object obj, @dza dm6<? extends R> dm6Var) {
        R rInvoke;
        synchronized (obj) {
            try {
                rInvoke = dm6Var.invoke();
                wp7.finallyStart(1);
            } finally {
                wp7.finallyStart(1);
                wp7.finallyEnd(1);
            }
        }
        return rInvoke;
    }
}
