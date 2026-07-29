package defpackage;

/* JADX INFO: loaded from: classes.dex */
public interface h7f<T> {

    public static final class a {
        @Deprecated
        @k1b
        public static <T> T merge(@dza h7f<T> h7fVar, T t, T t2, T t3) {
            return (T) h7f.super.merge(t, t2, t3);
        }
    }

    boolean equivalent(T t, T t2);

    @k1b
    default T merge(T t, T t2, T t3) {
        return null;
    }
}
