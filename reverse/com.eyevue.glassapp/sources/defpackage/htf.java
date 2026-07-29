package defpackage;

/* JADX INFO: loaded from: classes3.dex */
@p9f({"SMAP\nSynchronizedObject.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SynchronizedObject.kt\nandroidx/lifecycle/viewmodel/internal/SynchronizedObjectKt\n+ 2 SynchronizedObject.jvm.kt\nandroidx/lifecycle/viewmodel/internal/SynchronizedObject_jvmKt\n*L\n1#1,57:1\n23#2:58\n*S KotlinDebug\n*F\n+ 1 SynchronizedObject.kt\nandroidx/lifecycle/viewmodel/internal/SynchronizedObjectKt\n*L\n37#1:58\n*E\n"})
public final class htf {
    /* JADX INFO: renamed from: synchronized, reason: not valid java name */
    public static final <T> T m2232synchronized(@dza ftf ftfVar, @dza dm6<? extends T> dm6Var) {
        T tInvoke;
        t08.checkNotNullParameter(ftfVar, "lock");
        t08.checkNotNullParameter(dm6Var, "action");
        synchronized (ftfVar) {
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
