package defpackage;

/* JADX INFO: loaded from: classes.dex */
public interface lo7 extends y03.b {

    @dza
    public static final b x = b.a;

    public static final class a {
        public static <R> R fold(@dza lo7 lo7Var, R r, @dza wm6<? super R, ? super y03.b, ? extends R> wm6Var) {
            return (R) y03.b.a.fold(lo7Var, r, wm6Var);
        }

        @k1b
        public static <E extends y03.b> E get(@dza lo7 lo7Var, @dza y03.c<E> cVar) {
            return (E) y03.b.a.get(lo7Var, cVar);
        }

        @dza
        @Deprecated
        public static y03.c<?> getKey(@dza lo7 lo7Var) {
            return lo7.super.getKey();
        }

        @dza
        public static y03 minusKey(@dza lo7 lo7Var, @dza y03.c<?> cVar) {
            return y03.b.a.minusKey(lo7Var, cVar);
        }

        @dza
        public static y03 plus(@dza lo7 lo7Var, @dza y03 y03Var) {
            return y03.b.a.plus(lo7Var, y03Var);
        }
    }

    public static final class b implements y03.c<lo7> {
        public static final /* synthetic */ b a = new b();

        private b() {
        }
    }

    @Override // y03.b
    @dza
    default y03.c<?> getKey() {
        return x;
    }

    @k1b
    <R> Object onInfiniteOperation(@dza gm6<? super uy2<? super R>, ? extends Object> gm6Var, @dza uy2<? super R> uy2Var);
}
