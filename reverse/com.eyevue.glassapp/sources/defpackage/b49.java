package defpackage;

/* JADX INFO: loaded from: classes.dex */
@p9f({"SMAP\nLockExt.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LockExt.kt\nandroidx/collection/internal/LockExtKt\n+ 2 Lock.jvm.kt\nandroidx/collection/internal/Lock\n*L\n1#1,27:1\n26#2:28\n*S KotlinDebug\n*F\n+ 1 LockExt.kt\nandroidx/collection/internal/LockExtKt\n*L\n25#1:28\n*E\n"})
public final class b49 {
    /* JADX INFO: renamed from: synchronized, reason: not valid java name */
    public static final <T> T m858synchronized(@dza a49 a49Var, @dza dm6<? extends T> dm6Var) {
        T tInvoke;
        t08.checkNotNullParameter(a49Var, "<this>");
        t08.checkNotNullParameter(dm6Var, "block");
        synchronized (a49Var) {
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
