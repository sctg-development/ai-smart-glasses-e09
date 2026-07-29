package defpackage;

/* JADX INFO: loaded from: classes7.dex */
@nxe(version = "1.3")
public interface yy2 extends y03.b {

    @dza
    public static final b s = b.a;

    public static final class a {
        public static <R> R fold(@dza yy2 yy2Var, R r, @dza wm6<? super R, ? super y03.b, ? extends R> wm6Var) {
            t08.checkNotNullParameter(wm6Var, "operation");
            return (R) y03.b.a.fold(yy2Var, r, wm6Var);
        }

        @k1b
        public static <E extends y03.b> E get(@dza yy2 yy2Var, @dza y03.c<E> cVar) {
            E e;
            t08.checkNotNullParameter(cVar, "key");
            if (!(cVar instanceof y0)) {
                if (yy2.s != cVar) {
                    return null;
                }
                t08.checkNotNull(yy2Var, "null cannot be cast to non-null type E of kotlin.coroutines.ContinuationInterceptor.get");
                return yy2Var;
            }
            y0 y0Var = (y0) cVar;
            if (!y0Var.isSubKey$kotlin_stdlib(yy2Var.getKey()) || (e = (E) y0Var.tryCast$kotlin_stdlib(yy2Var)) == null) {
                return null;
            }
            return e;
        }

        @dza
        public static y03 minusKey(@dza yy2 yy2Var, @dza y03.c<?> cVar) {
            t08.checkNotNullParameter(cVar, "key");
            if (!(cVar instanceof y0)) {
                return yy2.s == cVar ? tr4.a : yy2Var;
            }
            y0 y0Var = (y0) cVar;
            return (!y0Var.isSubKey$kotlin_stdlib(yy2Var.getKey()) || y0Var.tryCast$kotlin_stdlib(yy2Var) == null) ? yy2Var : tr4.a;
        }

        @dza
        public static y03 plus(@dza yy2 yy2Var, @dza y03 y03Var) {
            t08.checkNotNullParameter(y03Var, "context");
            return y03.b.a.plus(yy2Var, y03Var);
        }

        public static void releaseInterceptedContinuation(@dza yy2 yy2Var, @dza uy2<?> uy2Var) {
            t08.checkNotNullParameter(uy2Var, "continuation");
        }
    }

    public static final class b implements y03.c<yy2> {
        public static final /* synthetic */ b a = new b();

        private b() {
        }
    }

    @Override // y03.b, defpackage.y03
    @k1b
    <E extends y03.b> E get(@dza y03.c<E> cVar);

    @dza
    <T> uy2<T> interceptContinuation(@dza uy2<? super T> uy2Var);

    @Override // y03.b, defpackage.y03
    @dza
    y03 minusKey(@dza y03.c<?> cVar);

    void releaseInterceptedContinuation(@dza uy2<?> uy2Var);
}
