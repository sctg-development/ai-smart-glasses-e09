package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class bn8 {
    @u55
    public static final int findIndexByKey(@dza an8 an8Var, @k1b Object obj, int i) {
        int index;
        return (obj == null || an8Var.getItemCount() == 0 || (i < an8Var.getItemCount() && t08.areEqual(obj, an8Var.getKey(i))) || (index = an8Var.getIndex(obj)) == -1) ? i : index;
    }
}
