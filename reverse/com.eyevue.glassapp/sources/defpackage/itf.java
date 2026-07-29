package defpackage;

/* JADX INFO: loaded from: classes3.dex */
public final class itf {
    public static final <T> T synchronizedImpl(@dza ftf ftfVar, @dza dm6<? extends T> dm6Var) {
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
