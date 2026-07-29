package defpackage;

/* JADX INFO: loaded from: classes7.dex */
public final class vce {
    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final <T> void resumeUndispatched(ko1<? super T> ko1Var, T t) {
        g13 g13Var = (g13) ko1Var.getContext().get(g13.b);
        if (g13Var != null) {
            ko1Var.resumeUndispatched(g13Var, t);
        } else {
            lpd.a aVar = lpd.b;
            ko1Var.resumeWith(lpd.m3125constructorimpl(t));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void resumeUndispatchedWithException(ko1<?> ko1Var, Throwable th) {
        g13 g13Var = (g13) ko1Var.getContext().get(g13.b);
        if (g13Var != null) {
            ko1Var.resumeUndispatchedWithException(g13Var, th);
        } else {
            lpd.a aVar = lpd.b;
            ko1Var.resumeWith(lpd.m3125constructorimpl(opd.createFailure(th)));
        }
    }

    @k1b
    @o1d
    public static final <R> Object selectOld(@dza gm6<? super ece<? super R>, u1h> gm6Var, @dza uy2<? super R> uy2Var) {
        fce fceVar = new fce(uy2Var);
        try {
            gm6Var.invoke(fceVar);
        } catch (Throwable th) {
            fceVar.handleBuilderException(th);
        }
        Object result = fceVar.getResult();
        if (result == w08.getCOROUTINE_SUSPENDED()) {
            zi3.probeCoroutineSuspended(uy2Var);
        }
        return result;
    }

    @o1d
    private static final <R> Object selectOld$$forInline(gm6<? super ece<? super R>, u1h> gm6Var, uy2<? super R> uy2Var) {
        wp7.mark(0);
        fce fceVar = new fce(uy2Var);
        try {
            gm6Var.invoke(fceVar);
        } catch (Throwable th) {
            fceVar.handleBuilderException(th);
        }
        Object result = fceVar.getResult();
        if (result == w08.getCOROUTINE_SUSPENDED()) {
            zi3.probeCoroutineSuspended(uy2Var);
        }
        wp7.mark(1);
        return result;
    }

    @k1b
    @o1d
    public static final <R> Object selectUnbiasedOld(@dza gm6<? super ece<? super R>, u1h> gm6Var, @dza uy2<? super R> uy2Var) {
        a0h a0hVar = new a0h(uy2Var);
        try {
            gm6Var.invoke(a0hVar);
        } catch (Throwable th) {
            a0hVar.handleBuilderException(th);
        }
        Object objInitSelectResult = a0hVar.initSelectResult();
        if (objInitSelectResult == w08.getCOROUTINE_SUSPENDED()) {
            zi3.probeCoroutineSuspended(uy2Var);
        }
        return objInitSelectResult;
    }

    @o1d
    private static final <R> Object selectUnbiasedOld$$forInline(gm6<? super ece<? super R>, u1h> gm6Var, uy2<? super R> uy2Var) {
        wp7.mark(0);
        a0h a0hVar = new a0h(uy2Var);
        try {
            gm6Var.invoke(a0hVar);
        } catch (Throwable th) {
            a0hVar.handleBuilderException(th);
        }
        Object objInitSelectResult = a0hVar.initSelectResult();
        if (objInitSelectResult == w08.getCOROUTINE_SUSPENDED()) {
            zi3.probeCoroutineSuspended(uy2Var);
        }
        wp7.mark(1);
        return objInitSelectResult;
    }
}
