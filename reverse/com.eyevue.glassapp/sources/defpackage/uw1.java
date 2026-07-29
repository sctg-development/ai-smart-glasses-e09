package defpackage;

/* JADX INFO: loaded from: classes7.dex */
@sx7
@qz3(level = uz3.ERROR, message = "This is internal API and may be removed in the future releases")
public interface uw1 extends s68 {

    public static final class a {
        public static <R> R fold(@dza uw1 uw1Var, R r, @dza wm6<? super R, ? super y03.b, ? extends R> wm6Var) {
            return (R) s68.a.fold(uw1Var, r, wm6Var);
        }

        @k1b
        public static <E extends y03.b> E get(@dza uw1 uw1Var, @dza y03.c<E> cVar) {
            return (E) s68.a.get(uw1Var, cVar);
        }

        @dza
        public static y03 minusKey(@dza uw1 uw1Var, @dza y03.c<?> cVar) {
            return s68.a.minusKey(uw1Var, cVar);
        }

        @dza
        public static y03 plus(@dza uw1 uw1Var, @dza y03 y03Var) {
            return s68.a.plus(uw1Var, y03Var);
        }

        @qz3(level = uz3.ERROR, message = "Operator '+' on two Job objects is meaningless. Job is a coroutine context element and `+` is a set-sum operator for coroutine contexts. The job to the right of `+` just replaces the job the left of `+`.")
        @dza
        public static s68 plus(@dza uw1 uw1Var, @dza s68 s68Var) {
            return s68.a.plus((s68) uw1Var, s68Var);
        }
    }

    @sx7
    void parentCancelled(@dza k0c k0cVar);
}
