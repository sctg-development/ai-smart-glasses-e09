package defpackage;

import java.util.concurrent.CancellationException;

/* JADX INFO: loaded from: classes7.dex */
public final class s13 {
    @dza
    public static final r13 CoroutineScope(@dza y03 y03Var) {
        if (y03Var.get(s68.y) == null) {
            y03Var = y03Var.plus(z68.m5607Job$default((s68) null, 1, (Object) null));
        }
        return new by2(y03Var);
    }

    @dza
    public static final r13 MainScope() {
        return new by2(pqf.m3872SupervisorJob$default((s68) null, 1, (Object) null).plus(g84.getMain()));
    }

    public static final void cancel(@dza r13 r13Var, @k1b CancellationException cancellationException) {
        s68 s68Var = (s68) r13Var.getCoroutineContext().get(s68.y);
        if (s68Var != null) {
            s68Var.cancel(cancellationException);
            return;
        }
        throw new IllegalStateException(("Scope cannot be cancelled because it does not have a job: " + r13Var).toString());
    }

    public static /* synthetic */ void cancel$default(r13 r13Var, CancellationException cancellationException, int i, Object obj) {
        if ((i & 1) != 0) {
            cancellationException = null;
        }
        cancel(r13Var, cancellationException);
    }

    @k1b
    public static final <R> Object coroutineScope(@dza wm6<? super r13, ? super uy2<? super R>, ? extends Object> wm6Var, @dza uy2<? super R> uy2Var) {
        c8e c8eVar = new c8e(uy2Var.getContext(), uy2Var);
        Object objStartUndispatchedOrReturn = y0h.startUndispatchedOrReturn(c8eVar, c8eVar, wm6Var);
        if (objStartUndispatchedOrReturn == w08.getCOROUTINE_SUSPENDED()) {
            zi3.probeCoroutineSuspended(uy2Var);
        }
        return objStartUndispatchedOrReturn;
    }

    @k1b
    public static final Object currentCoroutineContext(@dza uy2<? super y03> uy2Var) {
        return uy2Var.getContext();
    }

    private static final Object currentCoroutineContext$$forInline(uy2<? super y03> uy2Var) {
        wp7.mark(3);
        throw null;
    }

    public static final void ensureActive(@dza r13 r13Var) {
        x68.ensureActive(r13Var.getCoroutineContext());
    }

    public static final boolean isActive(@dza r13 r13Var) {
        s68 s68Var = (s68) r13Var.getCoroutineContext().get(s68.y);
        if (s68Var != null) {
            return s68Var.isActive();
        }
        return true;
    }

    public static /* synthetic */ void isActive$annotations(r13 r13Var) {
    }

    @dza
    public static final r13 plus(@dza r13 r13Var, @dza y03 y03Var) {
        return new by2(r13Var.getCoroutineContext().plus(y03Var));
    }

    public static /* synthetic */ void cancel$default(r13 r13Var, String str, Throwable th, int i, Object obj) {
        if ((i & 2) != 0) {
            th = null;
        }
        cancel(r13Var, str, th);
    }

    public static final void cancel(@dza r13 r13Var, @dza String str, @k1b Throwable th) {
        cancel(r13Var, pz4.CancellationException(str, th));
    }
}
