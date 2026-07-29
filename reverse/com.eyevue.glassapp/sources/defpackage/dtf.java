package defpackage;

/* JADX INFO: loaded from: classes7.dex */
public final class dtf {
    @sx7
    public static /* synthetic */ void SynchronizedObject$annotations() {
    }

    @sx7
    public static final <T> T synchronizedImpl(@dza Object obj, @dza dm6<? extends T> dm6Var) {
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
