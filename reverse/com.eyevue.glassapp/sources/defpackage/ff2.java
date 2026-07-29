package defpackage;

/* JADX INFO: loaded from: classes7.dex */
@bof(markerClass = ux7.class)
public interface ff2<T> extends bw3<T> {

    public static final class a {
        public static <T, R> R fold(@dza ff2<T> ff2Var, R r, @dza wm6<? super R, ? super y03.b, ? extends R> wm6Var) {
            return (R) bw3.a.fold(ff2Var, r, wm6Var);
        }

        @k1b
        public static <T, E extends y03.b> E get(@dza ff2<T> ff2Var, @dza y03.c<E> cVar) {
            return (E) bw3.a.get(ff2Var, cVar);
        }

        @dza
        public static <T> y03 minusKey(@dza ff2<T> ff2Var, @dza y03.c<?> cVar) {
            return bw3.a.minusKey(ff2Var, cVar);
        }

        @dza
        public static <T> y03 plus(@dza ff2<T> ff2Var, @dza y03 y03Var) {
            return bw3.a.plus(ff2Var, y03Var);
        }

        @qz3(level = uz3.ERROR, message = "Operator '+' on two Job objects is meaningless. Job is a coroutine context element and `+` is a set-sum operator for coroutine contexts. The job to the right of `+` just replaces the job the left of `+`.")
        @dza
        public static <T> s68 plus(@dza ff2<T> ff2Var, @dza s68 s68Var) {
            return bw3.a.plus((bw3) ff2Var, s68Var);
        }
    }

    boolean complete(T t);

    boolean completeExceptionally(@dza Throwable th);
}
