package defpackage;

/* JADX INFO: loaded from: classes7.dex */
@bof(markerClass = ux7.class)
public interface tg2 extends s68 {

    public static final class a {
        public static <R> R fold(@dza tg2 tg2Var, R r, @dza wm6<? super R, ? super y03.b, ? extends R> wm6Var) {
            return (R) s68.a.fold(tg2Var, r, wm6Var);
        }

        @k1b
        public static <E extends y03.b> E get(@dza tg2 tg2Var, @dza y03.c<E> cVar) {
            return (E) s68.a.get(tg2Var, cVar);
        }

        @dza
        public static y03 minusKey(@dza tg2 tg2Var, @dza y03.c<?> cVar) {
            return s68.a.minusKey(tg2Var, cVar);
        }

        @dza
        public static y03 plus(@dza tg2 tg2Var, @dza y03 y03Var) {
            return s68.a.plus(tg2Var, y03Var);
        }

        @qz3(level = uz3.ERROR, message = "Operator '+' on two Job objects is meaningless. Job is a coroutine context element and `+` is a set-sum operator for coroutine contexts. The job to the right of `+` just replaces the job the left of `+`.")
        @dza
        public static s68 plus(@dza tg2 tg2Var, @dza s68 s68Var) {
            return s68.a.plus((s68) tg2Var, s68Var);
        }
    }

    boolean complete();

    boolean completeExceptionally(@dza Throwable th);
}
