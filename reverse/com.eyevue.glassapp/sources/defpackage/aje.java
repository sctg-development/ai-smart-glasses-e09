package defpackage;

/* JADX INFO: loaded from: classes7.dex */
public interface aje<T> {

    public static final class a {
        public static <T> boolean isStored(@dza aje<T> ajeVar, @dza wb8<?> wb8Var) {
            t08.checkNotNullParameter(wb8Var, "key");
            return false;
        }
    }

    @k1b
    tc8<T> get(@dza wb8<Object> wb8Var);

    boolean isStored(@dza wb8<?> wb8Var);
}
