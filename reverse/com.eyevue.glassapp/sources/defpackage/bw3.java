package defpackage;

/* JADX INFO: loaded from: classes7.dex */
@bof(markerClass = ux7.class)
public interface bw3<T> extends s68 {

    public static final class a {
        public static <T, R> R fold(@dza bw3<? extends T> bw3Var, R r, @dza wm6<? super R, ? super y03.b, ? extends R> wm6Var) {
            return (R) s68.a.fold(bw3Var, r, wm6Var);
        }

        @k1b
        public static <T, E extends y03.b> E get(@dza bw3<? extends T> bw3Var, @dza y03.c<E> cVar) {
            return (E) s68.a.get(bw3Var, cVar);
        }

        @dza
        public static <T> y03 minusKey(@dza bw3<? extends T> bw3Var, @dza y03.c<?> cVar) {
            return s68.a.minusKey(bw3Var, cVar);
        }

        @dza
        public static <T> y03 plus(@dza bw3<? extends T> bw3Var, @dza y03 y03Var) {
            return s68.a.plus(bw3Var, y03Var);
        }

        @qz3(level = uz3.ERROR, message = "Operator '+' on two Job objects is meaningless. Job is a coroutine context element and `+` is a set-sum operator for coroutine contexts. The job to the right of `+` just replaces the job the left of `+`.")
        @dza
        public static <T> s68 plus(@dza bw3<? extends T> bw3Var, @dza s68 s68Var) {
            return s68.a.plus((s68) bw3Var, s68Var);
        }
    }

    @k1b
    Object await(@dza uy2<? super T> uy2Var);

    @q55
    T getCompleted();

    @q55
    @k1b
    Throwable getCompletionExceptionOrNull();

    @dza
    ice<T> getOnAwait();
}
