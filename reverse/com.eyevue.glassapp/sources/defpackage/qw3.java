package defpackage;

/* JADX INFO: loaded from: classes7.dex */
@p9f({"SMAP\nDelay.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Delay.kt\nkotlinx/coroutines/DelayKt\n+ 2 CancellableContinuation.kt\nkotlinx/coroutines/CancellableContinuationKt\n*L\n1#1,159:1\n351#2,11:160\n351#2,11:171\n*S KotlinDebug\n*F\n+ 1 Delay.kt\nkotlinx/coroutines/DelayKt\n*L\n103#1:160,11\n123#1:171,11\n*E\n"})
public final class qw3 {

    @si3(c = "kotlinx.coroutines.DelayKt", f = "Delay.kt", i = {}, l = {160}, m = "awaitCancellation", n = {}, s = {})
    public static final class a extends xy2 {
        public /* synthetic */ Object a;
        public int b;

        public a(uy2<? super a> uy2Var) {
            super(uy2Var);
        }

        @Override // defpackage.wo0
        @k1b
        public final Object invokeSuspend(@dza Object obj) {
            this.a = obj;
            this.b |= Integer.MIN_VALUE;
            return qw3.awaitCancellation(this);
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @k1b
    public static final Object awaitCancellation(@dza uy2<?> uy2Var) {
        a aVar;
        if (uy2Var instanceof a) {
            aVar = (a) uy2Var;
            int i = aVar.b;
            if ((i & Integer.MIN_VALUE) != 0) {
                aVar.b = i - Integer.MIN_VALUE;
            } else {
                aVar = new a(uy2Var);
            }
        } else {
            aVar = new a(uy2Var);
        }
        Object obj = aVar.a;
        Object coroutine_suspended = w08.getCOROUTINE_SUSPENDED();
        int i2 = aVar.b;
        if (i2 == 0) {
            opd.throwOnFailure(obj);
            aVar.b = 1;
            mo1 mo1Var = new mo1(v08.intercepted(aVar), 1);
            mo1Var.initCancellability();
            Object result = mo1Var.getResult();
            if (result == w08.getCOROUTINE_SUSPENDED()) {
                zi3.probeCoroutineSuspended(aVar);
            }
            if (result == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            opd.throwOnFailure(obj);
        }
        throw new bg8();
    }

    @k1b
    public static final Object delay(long j, @dza uy2<? super u1h> uy2Var) {
        if (j <= 0) {
            return u1h.a;
        }
        mo1 mo1Var = new mo1(v08.intercepted(uy2Var), 1);
        mo1Var.initCancellability();
        if (j < Long.MAX_VALUE) {
            getDelay(mo1Var.getContext()).mo4860scheduleResumeAfterDelay(j, mo1Var);
        }
        Object result = mo1Var.getResult();
        if (result == w08.getCOROUTINE_SUSPENDED()) {
            zi3.probeCoroutineSuspended(uy2Var);
        }
        return result == w08.getCOROUTINE_SUSPENDED() ? result : u1h.a;
    }

    @k1b
    /* JADX INFO: renamed from: delay-VtjQ1oo, reason: not valid java name */
    public static final Object m4011delayVtjQ1oo(long j, @dza uy2<? super u1h> uy2Var) {
        Object objDelay = delay(m4012toDelayMillisLRDsOJo(j), uy2Var);
        return objDelay == w08.getCOROUTINE_SUSPENDED() ? objDelay : u1h.a;
    }

    @dza
    public static final pw3 getDelay(@dza y03 y03Var) {
        y03.b bVar = y03Var.get(yy2.s);
        pw3 pw3Var = bVar instanceof pw3 ? (pw3) bVar : null;
        return pw3Var == null ? lp3.getDefaultDelay() : pw3Var;
    }

    /* JADX INFO: renamed from: toDelayMillis-LRDsOJo, reason: not valid java name */
    public static final long m4012toDelayMillisLRDsOJo(long j) {
        boolean zM1386isPositiveimpl = dl4.m1386isPositiveimpl(j);
        if (zM1386isPositiveimpl) {
            dl4.a aVar = dl4.b;
            return dl4.m1370getInWholeMillisecondsimpl(dl4.m1388plusLRDsOJo(j, hl4.toDuration(999999L, nl4.NANOSECONDS)));
        }
        if (zM1386isPositiveimpl) {
            throw new ixa();
        }
        return 0L;
    }
}
