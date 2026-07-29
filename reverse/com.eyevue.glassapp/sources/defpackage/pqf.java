package defpackage;

/* JADX INFO: loaded from: classes7.dex */
public final class pqf {
    @dza
    /* JADX INFO: renamed from: SupervisorJob, reason: collision with other method in class */
    public static final tg2 m3871SupervisorJob(@k1b s68 s68Var) {
        return new oqf(s68Var);
    }

    /* JADX INFO: renamed from: SupervisorJob$default, reason: collision with other method in class */
    public static /* synthetic */ tg2 m3872SupervisorJob$default(s68 s68Var, int i, Object obj) {
        if ((i & 1) != 0) {
            s68Var = null;
        }
        return m3871SupervisorJob(s68Var);
    }

    @k1b
    public static final <R> Object supervisorScope(@dza wm6<? super r13, ? super uy2<? super R>, ? extends Object> wm6Var, @dza uy2<? super R> uy2Var) {
        nqf nqfVar = new nqf(uy2Var.getContext(), uy2Var);
        Object objStartUndispatchedOrReturn = y0h.startUndispatchedOrReturn(nqfVar, nqfVar, wm6Var);
        if (objStartUndispatchedOrReturn == w08.getCOROUTINE_SUSPENDED()) {
            zi3.probeCoroutineSuspended(uy2Var);
        }
        return objStartUndispatchedOrReturn;
    }

    public static /* synthetic */ s68 SupervisorJob$default(s68 s68Var, int i, Object obj) {
        if ((i & 1) != 0) {
            s68Var = null;
        }
        return m3871SupervisorJob(s68Var);
    }
}
