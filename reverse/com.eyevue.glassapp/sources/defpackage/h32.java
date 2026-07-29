package defpackage;

/* JADX INFO: loaded from: classes3.dex */
public final class h32 {
    public static final <T extends b32, R> R use(@dza T t, @dza gm6<? super T, ? extends R> gm6Var) throws Throwable {
        t08.checkNotNullParameter(t, "<this>");
        t08.checkNotNullParameter(gm6Var, "block");
        try {
            R rInvoke = gm6Var.invoke(t);
            wp7.finallyStart(1);
            try {
                t.close();
                th = null;
            } catch (Throwable th) {
                th = th;
            }
            if (th != null) {
                throw th;
            }
            wp7.finallyEnd(1);
            return rInvoke;
        } catch (Throwable th2) {
            wp7.finallyStart(1);
            try {
                t.close();
            } catch (Throwable th3) {
                rz4.addSuppressed(th2, th3);
            }
            throw th2;
        }
    }
}
