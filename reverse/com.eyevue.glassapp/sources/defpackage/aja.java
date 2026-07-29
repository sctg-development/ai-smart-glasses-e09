package defpackage;

/* JADX INFO: loaded from: classes.dex */
@edf
public interface aja extends y03.b {

    @dza
    public static final b O = b.a;

    public static final class a {
        public static <R> R fold(@dza aja ajaVar, R r, @dza wm6<? super R, ? super y03.b, ? extends R> wm6Var) {
            return (R) y03.b.a.fold(ajaVar, r, wm6Var);
        }

        @k1b
        public static <E extends y03.b> E get(@dza aja ajaVar, @dza y03.c<E> cVar) {
            return (E) y03.b.a.get(ajaVar, cVar);
        }

        @dza
        public static y03 minusKey(@dza aja ajaVar, @dza y03.c<?> cVar) {
            return y03.b.a.minusKey(ajaVar, cVar);
        }

        @dza
        public static y03 plus(@dza aja ajaVar, @dza y03 y03Var) {
            return y03.b.a.plus(ajaVar, y03Var);
        }
    }

    public static final class b implements y03.c<aja> {
        public static final /* synthetic */ b a = new b();

        private b() {
        }
    }

    @Override // y03.b
    @dza
    default y03.c<?> getKey() {
        return O;
    }

    float getScaleFactor();
}
