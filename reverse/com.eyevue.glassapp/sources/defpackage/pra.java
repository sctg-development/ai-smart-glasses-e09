package defpackage;

/* JADX INFO: loaded from: classes3.dex */
public final class pra {
    @p55
    public static final <R> R withTryLock(@dza ira iraVar, @k1b Object obj, @dza gm6<? super Boolean, ? extends R> gm6Var) {
        t08.checkNotNullParameter(iraVar, "<this>");
        t08.checkNotNullParameter(gm6Var, "block");
        boolean zTryLock = iraVar.tryLock(obj);
        try {
            return gm6Var.invoke(Boolean.valueOf(zTryLock));
        } finally {
            wp7.finallyStart(1);
            if (zTryLock) {
                iraVar.unlock(obj);
            }
            wp7.finallyEnd(1);
        }
    }

    public static /* synthetic */ Object withTryLock$default(ira iraVar, Object obj, gm6 gm6Var, int i, Object obj2) {
        if ((i & 1) != 0) {
            obj = null;
        }
        t08.checkNotNullParameter(iraVar, "<this>");
        t08.checkNotNullParameter(gm6Var, "block");
        boolean zTryLock = iraVar.tryLock(obj);
        try {
            return gm6Var.invoke(Boolean.valueOf(zTryLock));
        } finally {
            wp7.finallyStart(1);
            if (zTryLock) {
                iraVar.unlock(obj);
            }
            wp7.finallyEnd(1);
        }
    }
}
