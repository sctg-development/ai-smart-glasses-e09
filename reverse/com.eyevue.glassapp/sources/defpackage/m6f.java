package defpackage;

/* JADX INFO: loaded from: classes.dex */
@m55
public interface m6f extends y03.b {

    @dza
    public static final b j0 = b.a;

    public static final class a {
        public static <R> R fold(@dza m6f m6fVar, R r, @dza wm6<? super R, ? super y03.b, ? extends R> wm6Var) {
            return (R) y03.b.a.fold(m6fVar, r, wm6Var);
        }

        @k1b
        public static <E extends y03.b> E get(@dza m6f m6fVar, @dza y03.c<E> cVar) {
            return (E) y03.b.a.get(m6fVar, cVar);
        }

        @dza
        public static y03 minusKey(@dza m6f m6fVar, @dza y03.c<?> cVar) {
            return y03.b.a.minusKey(m6fVar, cVar);
        }

        @dza
        public static y03 plus(@dza m6f m6fVar, @dza y03 y03Var) {
            return y03.b.a.plus(m6fVar, y03Var);
        }
    }

    public static final class b implements y03.c<m6f> {
        public static final /* synthetic */ b a = new b();

        private b() {
        }
    }
}
