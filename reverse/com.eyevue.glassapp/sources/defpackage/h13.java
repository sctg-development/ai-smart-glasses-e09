package defpackage;

/* JADX INFO: loaded from: classes7.dex */
public interface h13 extends y03.b {

    @dza
    public static final b t = b.a;

    public static final class a {
        public static <R> R fold(@dza h13 h13Var, R r, @dza wm6<? super R, ? super y03.b, ? extends R> wm6Var) {
            return (R) y03.b.a.fold(h13Var, r, wm6Var);
        }

        @k1b
        public static <E extends y03.b> E get(@dza h13 h13Var, @dza y03.c<E> cVar) {
            return (E) y03.b.a.get(h13Var, cVar);
        }

        @dza
        public static y03 minusKey(@dza h13 h13Var, @dza y03.c<?> cVar) {
            return y03.b.a.minusKey(h13Var, cVar);
        }

        @dza
        public static y03 plus(@dza h13 h13Var, @dza y03 y03Var) {
            return y03.b.a.plus(h13Var, y03Var);
        }
    }

    public static final class b implements y03.c<h13> {
        public static final /* synthetic */ b a = new b();

        private b() {
        }
    }

    void handleException(@dza y03 y03Var, @dza Throwable th);
}
