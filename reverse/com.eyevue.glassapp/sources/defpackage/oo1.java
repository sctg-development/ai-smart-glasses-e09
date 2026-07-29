package defpackage;

/* JADX INFO: loaded from: classes7.dex */
@p9f({"SMAP\nCancellableContinuation.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CancellableContinuation.kt\nkotlinx/coroutines/CancellableContinuationKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,423:1\n1#2:424\n*E\n"})
public final class oo1 {
    @sx7
    public static final void disposeOnCancellation(@dza ko1<?> ko1Var, @dza b94 b94Var) {
        invokeOnCancellation(ko1Var, new u94(b94Var));
    }

    @dza
    public static final <T> mo1<T> getOrCreateCancellableContinuation(@dza uy2<? super T> uy2Var) {
        if (!(uy2Var instanceof y74)) {
            return new mo1<>(uy2Var, 1);
        }
        mo1<T> mo1VarClaimReusableCancellableContinuation$kotlinx_coroutines_core = ((y74) uy2Var).claimReusableCancellableContinuation$kotlinx_coroutines_core();
        if (mo1VarClaimReusableCancellableContinuation$kotlinx_coroutines_core != null) {
            if (!mo1VarClaimReusableCancellableContinuation$kotlinx_coroutines_core.resetStateReusable()) {
                mo1VarClaimReusableCancellableContinuation$kotlinx_coroutines_core = null;
            }
            if (mo1VarClaimReusableCancellableContinuation$kotlinx_coroutines_core != null) {
                return mo1VarClaimReusableCancellableContinuation$kotlinx_coroutines_core;
            }
        }
        return new mo1<>(uy2Var, 2);
    }

    public static final <T> void invokeOnCancellation(@dza ko1<? super T> ko1Var, @dza ao1 ao1Var) {
        if (!(ko1Var instanceof mo1)) {
            throw new UnsupportedOperationException("third-party implementation of CancellableContinuation is not supported");
        }
        ((mo1) ko1Var).invokeOnCancellationInternal$kotlinx_coroutines_core(ao1Var);
    }

    @k1b
    public static final <T> Object suspendCancellableCoroutine(@dza gm6<? super ko1<? super T>, u1h> gm6Var, @dza uy2<? super T> uy2Var) {
        mo1 mo1Var = new mo1(v08.intercepted(uy2Var), 1);
        mo1Var.initCancellability();
        gm6Var.invoke(mo1Var);
        Object result = mo1Var.getResult();
        if (result == w08.getCOROUTINE_SUSPENDED()) {
            zi3.probeCoroutineSuspended(uy2Var);
        }
        return result;
    }

    private static final <T> Object suspendCancellableCoroutine$$forInline(gm6<? super ko1<? super T>, u1h> gm6Var, uy2<? super T> uy2Var) {
        wp7.mark(0);
        mo1 mo1Var = new mo1(v08.intercepted(uy2Var), 1);
        mo1Var.initCancellability();
        gm6Var.invoke(mo1Var);
        Object result = mo1Var.getResult();
        if (result == w08.getCOROUTINE_SUSPENDED()) {
            zi3.probeCoroutineSuspended(uy2Var);
        }
        wp7.mark(1);
        return result;
    }

    @k1b
    public static final <T> Object suspendCancellableCoroutineReusable(@dza gm6<? super mo1<? super T>, u1h> gm6Var, @dza uy2<? super T> uy2Var) {
        mo1 orCreateCancellableContinuation = getOrCreateCancellableContinuation(v08.intercepted(uy2Var));
        try {
            gm6Var.invoke(orCreateCancellableContinuation);
            Object result = orCreateCancellableContinuation.getResult();
            if (result == w08.getCOROUTINE_SUSPENDED()) {
                zi3.probeCoroutineSuspended(uy2Var);
            }
            return result;
        } catch (Throwable th) {
            orCreateCancellableContinuation.releaseClaimedReusableContinuation$kotlinx_coroutines_core();
            throw th;
        }
    }

    private static final <T> Object suspendCancellableCoroutineReusable$$forInline(gm6<? super mo1<? super T>, u1h> gm6Var, uy2<? super T> uy2Var) {
        wp7.mark(0);
        mo1 orCreateCancellableContinuation = getOrCreateCancellableContinuation(v08.intercepted(uy2Var));
        try {
            gm6Var.invoke(orCreateCancellableContinuation);
            Object result = orCreateCancellableContinuation.getResult();
            if (result == w08.getCOROUTINE_SUSPENDED()) {
                zi3.probeCoroutineSuspended(uy2Var);
            }
            wp7.mark(1);
            return result;
        } catch (Throwable th) {
            orCreateCancellableContinuation.releaseClaimedReusableContinuation$kotlinx_coroutines_core();
            throw th;
        }
    }
}
