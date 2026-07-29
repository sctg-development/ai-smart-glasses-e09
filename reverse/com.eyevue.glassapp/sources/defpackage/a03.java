package defpackage;

/* JADX INFO: loaded from: classes7.dex */
@ty3
@q55
public interface a03<S> extends h8g<S> {

    public static final class a {
        public static <S, R> R fold(@dza a03<S> a03Var, R r, @dza wm6<? super R, ? super y03.b, ? extends R> wm6Var) {
            return (R) h8g.a.fold(a03Var, r, wm6Var);
        }

        @k1b
        public static <S, E extends y03.b> E get(@dza a03<S> a03Var, @dza y03.c<E> cVar) {
            return (E) h8g.a.get(a03Var, cVar);
        }

        @dza
        public static <S> y03 minusKey(@dza a03<S> a03Var, @dza y03.c<?> cVar) {
            return h8g.a.minusKey(a03Var, cVar);
        }

        @dza
        public static <S> y03 plus(@dza a03<S> a03Var, @dza y03 y03Var) {
            return h8g.a.plus(a03Var, y03Var);
        }
    }

    @dza
    a03<S> copyForChild();

    @dza
    y03 mergeForChild(@dza y03.b bVar);
}
