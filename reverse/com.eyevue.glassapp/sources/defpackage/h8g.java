package defpackage;

/* JADX INFO: loaded from: classes7.dex */
public interface h8g<S> extends y03.b {

    public static final class a {
        public static <S, R> R fold(@dza h8g<S> h8gVar, R r, @dza wm6<? super R, ? super y03.b, ? extends R> wm6Var) {
            return (R) y03.b.a.fold(h8gVar, r, wm6Var);
        }

        @k1b
        public static <S, E extends y03.b> E get(@dza h8g<S> h8gVar, @dza y03.c<E> cVar) {
            return (E) y03.b.a.get(h8gVar, cVar);
        }

        @dza
        public static <S> y03 minusKey(@dza h8g<S> h8gVar, @dza y03.c<?> cVar) {
            return y03.b.a.minusKey(h8gVar, cVar);
        }

        @dza
        public static <S> y03 plus(@dza h8g<S> h8gVar, @dza y03 y03Var) {
            return y03.b.a.plus(h8gVar, y03Var);
        }
    }

    void restoreThreadContext(@dza y03 y03Var, S s);

    S updateThreadContext(@dza y03 y03Var);
}
