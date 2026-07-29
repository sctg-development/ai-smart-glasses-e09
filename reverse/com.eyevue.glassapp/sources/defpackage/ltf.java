package defpackage;

/* JADX INFO: loaded from: classes7.dex */
@p9f({"SMAP\nSynchronized.common.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Synchronized.common.kt\nkotlinx/coroutines/internal/Synchronized_commonKt\n+ 2 Synchronized.kt\nkotlinx/coroutines/internal/SynchronizedKt\n*L\n1#1,29:1\n16#2:30\n*S KotlinDebug\n*F\n+ 1 Synchronized.common.kt\nkotlinx/coroutines/internal/Synchronized_commonKt\n*L\n27#1:30\n*E\n"})
public final class ltf {
    @sx7
    /* JADX INFO: renamed from: synchronized, reason: not valid java name */
    public static final <T> T m3150synchronized(@dza Object obj, @dza dm6<? extends T> dm6Var) {
        T tInvoke;
        synchronized (obj) {
            try {
                tInvoke = dm6Var.invoke();
                wp7.finallyStart(1);
            } finally {
                wp7.finallyStart(1);
                wp7.finallyEnd(1);
            }
        }
        return tInvoke;
    }
}
