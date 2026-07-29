package defpackage;

/* JADX INFO: loaded from: classes7.dex */
public class ydf extends xdf {
    @bq7
    /* JADX INFO: renamed from: synchronized, reason: not valid java name */
    private static final <R> R m5421synchronized(Object obj, dm6<? extends R> dm6Var) {
        R rInvoke;
        t08.checkNotNullParameter(obj, "lock");
        t08.checkNotNullParameter(dm6Var, "block");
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
