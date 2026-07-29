package defpackage;

/* JADX INFO: loaded from: classes3.dex */
public final class mtf {
    public final <T> T withLock(@dza dm6<? extends T> dm6Var) {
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
