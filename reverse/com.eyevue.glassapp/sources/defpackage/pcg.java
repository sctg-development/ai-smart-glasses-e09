package defpackage;

/* JADX INFO: loaded from: classes7.dex */
public final class pcg {

    @si3(c = "kotlinx.coroutines.TimeoutKt", f = "Timeout.kt", i = {0, 0, 0}, l = {101}, m = "withTimeoutOrNull", n = {"block", "coroutine", "timeMillis"}, s = {"L$0", "L$1", "J$0"})
    public static final class a<T> extends xy2 {
        public long a;
        public Object b;
        public Object c;
        public /* synthetic */ Object d;
        public int e;

        public a(uy2<? super a> uy2Var) {
            super(uy2Var);
        }

        @Override // defpackage.wo0
        @k1b
        public final Object invokeSuspend(@dza Object obj) {
            this.d = obj;
            this.e |= Integer.MIN_VALUE;
            return pcg.withTimeoutOrNull(0L, null, this);
        }
    }

    /* JADX WARN: Code duplicated, block: B:9:0x0018  */
    /* JADX WARN: Instruction removed from duplicated block: B:9:0x0018, please report this as an issue */
    @dza
    public static final kcg TimeoutCancellationException(long j, @dza pw3 pw3Var, @dza s68 s68Var) {
        String strM4211timeoutMessageLRDsOJo;
        rw3 rw3Var = pw3Var instanceof rw3 ? (rw3) pw3Var : null;
        if (rw3Var != null) {
            dl4.a aVar = dl4.b;
            strM4211timeoutMessageLRDsOJo = rw3Var.m4211timeoutMessageLRDsOJo(hl4.toDuration(j, nl4.MILLISECONDS));
            if (strM4211timeoutMessageLRDsOJo == null) {
                strM4211timeoutMessageLRDsOJo = "Timed out waiting for " + j + " ms";
            }
        } else {
            strM4211timeoutMessageLRDsOJo = "Timed out waiting for " + j + " ms";
        }
        return new kcg(strM4211timeoutMessageLRDsOJo, s68Var);
    }

    private static final <U, T extends U> Object setupTimeout(mcg<U, ? super T> mcgVar, wm6<? super r13, ? super uy2<? super T>, ? extends Object> wm6Var) {
        x68.disposeOnCompletion(mcgVar, qw3.getDelay(mcgVar.d.getContext()).invokeOnTimeout(mcgVar.e, mcgVar, mcgVar.getContext()));
        return y0h.startUndispatchedOrReturnIgnoreTimeout(mcgVar, mcgVar, wm6Var);
    }

    @k1b
    public static final <T> Object withTimeout(long j, @dza wm6<? super r13, ? super uy2<? super T>, ? extends Object> wm6Var, @dza uy2<? super T> uy2Var) {
        if (j <= 0) {
            throw new kcg("Timed out immediately");
        }
        Object obj = setupTimeout(new mcg(j, uy2Var), wm6Var);
        if (obj == w08.getCOROUTINE_SUSPENDED()) {
            zi3.probeCoroutineSuspended(uy2Var);
        }
        return obj;
    }

    @k1b
    /* JADX INFO: renamed from: withTimeout-KLykuaI, reason: not valid java name */
    public static final <T> Object m3850withTimeoutKLykuaI(long j, @dza wm6<? super r13, ? super uy2<? super T>, ? extends Object> wm6Var, @dza uy2<? super T> uy2Var) {
        return withTimeout(qw3.m4012toDelayMillisLRDsOJo(j), wm6Var, uy2Var);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Type inference failed for: r2v1, types: [T, mcg] */
    @k1b
    public static final <T> Object withTimeoutOrNull(long j, @dza wm6<? super r13, ? super uy2<? super T>, ? extends Object> wm6Var, @dza uy2<? super T> uy2Var) {
        a aVar;
        gdd.h hVar;
        if (uy2Var instanceof a) {
            aVar = (a) uy2Var;
            int i = aVar.e;
            if ((i & Integer.MIN_VALUE) != 0) {
                aVar.e = i - Integer.MIN_VALUE;
            } else {
                aVar = new a(uy2Var);
            }
        } else {
            aVar = new a(uy2Var);
        }
        Object obj = aVar.d;
        Object coroutine_suspended = w08.getCOROUTINE_SUSPENDED();
        int i2 = aVar.e;
        if (i2 == 0) {
            opd.throwOnFailure(obj);
            if (j <= 0) {
                return null;
            }
            gdd.h hVar2 = new gdd.h();
            try {
                aVar.b = wm6Var;
                aVar.c = hVar2;
                aVar.a = j;
                aVar.e = 1;
                ?? r2 = (T) new mcg(j, aVar);
                hVar2.a = r2;
                Object obj2 = setupTimeout(r2, wm6Var);
                if (obj2 == w08.getCOROUTINE_SUSPENDED()) {
                    zi3.probeCoroutineSuspended(aVar);
                }
                return obj2 == coroutine_suspended ? coroutine_suspended : obj2;
            } catch (kcg e) {
                e = e;
                hVar = hVar2;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            hVar = (gdd.h) aVar.c;
            try {
                opd.throwOnFailure(obj);
                return obj;
            } catch (kcg e2) {
                e = e2;
            }
        }
        if (e.a == hVar.a) {
            return null;
        }
        throw e;
    }

    @k1b
    /* JADX INFO: renamed from: withTimeoutOrNull-KLykuaI, reason: not valid java name */
    public static final <T> Object m3851withTimeoutOrNullKLykuaI(long j, @dza wm6<? super r13, ? super uy2<? super T>, ? extends Object> wm6Var, @dza uy2<? super T> uy2Var) {
        return withTimeoutOrNull(qw3.m4012toDelayMillisLRDsOJo(j), wm6Var, uy2Var);
    }
}
