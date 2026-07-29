package defpackage;

import java.util.concurrent.CancellationException;

/* JADX INFO: loaded from: classes7.dex */
@sx7
@qz3(level = uz3.ERROR, message = "This is internal API and may be removed in the future releases")
public interface k0c extends s68 {

    public static final class a {
        public static <R> R fold(@dza k0c k0cVar, R r, @dza wm6<? super R, ? super y03.b, ? extends R> wm6Var) {
            return (R) s68.a.fold(k0cVar, r, wm6Var);
        }

        @k1b
        public static <E extends y03.b> E get(@dza k0c k0cVar, @dza y03.c<E> cVar) {
            return (E) s68.a.get(k0cVar, cVar);
        }

        @dza
        public static y03 minusKey(@dza k0c k0cVar, @dza y03.c<?> cVar) {
            return s68.a.minusKey(k0cVar, cVar);
        }

        @dza
        public static y03 plus(@dza k0c k0cVar, @dza y03 y03Var) {
            return s68.a.plus(k0cVar, y03Var);
        }

        @qz3(level = uz3.ERROR, message = "Operator '+' on two Job objects is meaningless. Job is a coroutine context element and `+` is a set-sum operator for coroutine contexts. The job to the right of `+` just replaces the job the left of `+`.")
        @dza
        public static s68 plus(@dza k0c k0cVar, @dza s68 s68Var) {
            return s68.a.plus((s68) k0cVar, s68Var);
        }
    }

    @sx7
    @dza
    CancellationException getChildJobCancellationCause();
}
