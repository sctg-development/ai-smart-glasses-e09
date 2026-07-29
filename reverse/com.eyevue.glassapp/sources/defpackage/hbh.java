package defpackage;

/* JADX INFO: loaded from: classes.dex */
public interface hbh {

    public static final class a {
        @Deprecated
        public static <T> T getOrDefault(@dza hbh hbhVar, @dza sbh<T> sbhVar, T t) {
            return (T) hbh.super.getOrDefault(sbhVar, t);
        }
    }

    default <T> T getOrDefault(@dza sbh<T> sbhVar, T t) {
        return t;
    }
}
