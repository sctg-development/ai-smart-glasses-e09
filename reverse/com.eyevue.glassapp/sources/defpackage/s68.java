package defpackage;

import java.util.concurrent.CancellationException;

/* JADX INFO: loaded from: classes7.dex */
@bof(markerClass = ux7.class)
public interface s68 extends y03.b {

    @dza
    public static final b y = b.a;

    public static final class a {
        public static /* synthetic */ void cancel$default(s68 s68Var, CancellationException cancellationException, int i, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: cancel");
            }
            if ((i & 1) != 0) {
                cancellationException = null;
            }
            s68Var.cancel(cancellationException);
        }

        public static <R> R fold(@dza s68 s68Var, R r, @dza wm6<? super R, ? super y03.b, ? extends R> wm6Var) {
            return (R) y03.b.a.fold(s68Var, r, wm6Var);
        }

        @k1b
        public static <E extends y03.b> E get(@dza s68 s68Var, @dza y03.c<E> cVar) {
            return (E) y03.b.a.get(s68Var, cVar);
        }

        @q55
        public static /* synthetic */ void getParent$annotations() {
        }

        public static /* synthetic */ b94 invokeOnCompletion$default(s68 s68Var, boolean z, boolean z2, gm6 gm6Var, int i, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: invokeOnCompletion");
            }
            if ((i & 1) != 0) {
                z = false;
            }
            if ((i & 2) != 0) {
                z2 = true;
            }
            return s68Var.invokeOnCompletion(z, z2, gm6Var);
        }

        @dza
        public static y03 minusKey(@dza s68 s68Var, @dza y03.c<?> cVar) {
            return y03.b.a.minusKey(s68Var, cVar);
        }

        @dza
        public static y03 plus(@dza s68 s68Var, @dza y03 y03Var) {
            return y03.b.a.plus(s68Var, y03Var);
        }

        public static /* synthetic */ boolean cancel$default(s68 s68Var, Throwable th, int i, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: cancel");
            }
            if ((i & 1) != 0) {
                th = null;
            }
            return s68Var.cancel(th);
        }

        @qz3(level = uz3.ERROR, message = "Operator '+' on two Job objects is meaningless. Job is a coroutine context element and `+` is a set-sum operator for coroutine contexts. The job to the right of `+` just replaces the job the left of `+`.")
        @dza
        public static s68 plus(@dza s68 s68Var, @dza s68 s68Var2) {
            return s68Var2;
        }
    }

    public static final class b implements y03.c<s68> {
        public static final /* synthetic */ b a = new b();

        private b() {
        }
    }

    @sx7
    @dza
    sw1 attachChild(@dza uw1 uw1Var);

    @qz3(level = uz3.HIDDEN, message = "Since 1.2.0, binary compatibility with versions <= 1.1.x")
    /* synthetic */ void cancel();

    void cancel(@k1b CancellationException cancellationException);

    @qz3(level = uz3.HIDDEN, message = "Since 1.2.0, binary compatibility with versions <= 1.1.x")
    /* synthetic */ boolean cancel(Throwable th);

    @sx7
    @dza
    CancellationException getCancellationException();

    @dza
    yfe<s68> getChildren();

    @dza
    gce getOnJoin();

    @k1b
    s68 getParent();

    @dza
    b94 invokeOnCompletion(@dza gm6<? super Throwable, u1h> gm6Var);

    @sx7
    @dza
    b94 invokeOnCompletion(boolean z, boolean z2, @dza gm6<? super Throwable, u1h> gm6Var);

    boolean isActive();

    boolean isCancelled();

    boolean isCompleted();

    @k1b
    Object join(@dza uy2<? super u1h> uy2Var);

    @qz3(level = uz3.ERROR, message = "Operator '+' on two Job objects is meaningless. Job is a coroutine context element and `+` is a set-sum operator for coroutine contexts. The job to the right of `+` just replaces the job the left of `+`.")
    @dza
    s68 plus(@dza s68 s68Var);

    boolean start();
}
