package defpackage;

/* JADX INFO: loaded from: classes.dex */
public interface dx6 {

    public static final class a {
        @Deprecated
        public static long getOwnerViewId(@dza dx6 dx6Var) {
            return dx6.super.getOwnerViewId();
        }
    }

    long getLayerId();

    default long getOwnerViewId() {
        return 0L;
    }
}
