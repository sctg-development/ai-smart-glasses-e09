package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class a49 {
    public final <T> T synchronizedImpl(@dza dm6<? extends T> dm6Var) {
        T tInvoke;
        t08.checkNotNullParameter(dm6Var, "block");
        synchronized (this) {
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
