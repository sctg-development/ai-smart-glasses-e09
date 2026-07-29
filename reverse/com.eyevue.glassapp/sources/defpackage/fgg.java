package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class fgg {
    public static final <T> T trace(@dza String str, @dza dm6<? extends T> dm6Var) {
        Object objBeginSection = agg.a.beginSection(str);
        try {
            T tInvoke = dm6Var.invoke();
            wp7.finallyStart(1);
            return tInvoke;
        } finally {
            wp7.finallyStart(1);
            agg.a.endSection(objBeginSection);
            wp7.finallyEnd(1);
        }
    }
}
