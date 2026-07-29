package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class atf {
    @dza
    public static final gtf createSynchronizedObject() {
        return new gtf();
    }

    @o1d
    /* JADX INFO: renamed from: synchronized, reason: not valid java name */
    public static final <R> R m779synchronized(@dza gtf gtfVar, @dza dm6<? extends R> dm6Var) {
        R rInvoke;
        synchronized (gtfVar) {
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
