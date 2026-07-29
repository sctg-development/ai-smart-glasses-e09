package defpackage;

/* JADX INFO: loaded from: classes7.dex */
@sx7
public interface pw3 {

    @p9f({"SMAP\nDelay.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Delay.kt\nkotlinx/coroutines/Delay$DefaultImpls\n+ 2 CancellableContinuation.kt\nkotlinx/coroutines/CancellableContinuationKt\n*L\n1#1,159:1\n351#2,11:160\n*S KotlinDebug\n*F\n+ 1 Delay.kt\nkotlinx/coroutines/Delay$DefaultImpls\n*L\n27#1:160,11\n*E\n"})
    public static final class a {
        @qz3(level = uz3.ERROR, message = "Deprecated without replacement as an internal method never intended for public use")
        @k1b
        public static Object delay(@dza pw3 pw3Var, long j, @dza uy2<? super u1h> uy2Var) {
            if (j <= 0) {
                return u1h.a;
            }
            mo1 mo1Var = new mo1(v08.intercepted(uy2Var), 1);
            mo1Var.initCancellability();
            pw3Var.mo4860scheduleResumeAfterDelay(j, mo1Var);
            Object result = mo1Var.getResult();
            if (result == w08.getCOROUTINE_SUSPENDED()) {
                zi3.probeCoroutineSuspended(uy2Var);
            }
            return result == w08.getCOROUTINE_SUSPENDED() ? result : u1h.a;
        }

        @dza
        public static b94 invokeOnTimeout(@dza pw3 pw3Var, long j, @dza Runnable runnable, @dza y03 y03Var) {
            return lp3.getDefaultDelay().invokeOnTimeout(j, runnable, y03Var);
        }
    }

    @qz3(level = uz3.ERROR, message = "Deprecated without replacement as an internal method never intended for public use")
    @k1b
    Object delay(long j, @dza uy2<? super u1h> uy2Var);

    @dza
    b94 invokeOnTimeout(long j, @dza Runnable runnable, @dza y03 y03Var);

    /* JADX INFO: renamed from: scheduleResumeAfterDelay */
    void mo4860scheduleResumeAfterDelay(long j, @dza ko1<? super u1h> ko1Var);
}
