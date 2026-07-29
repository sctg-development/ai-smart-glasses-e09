package defpackage;

/* JADX INFO: loaded from: classes7.dex */
@o1d
public class u68 extends b78 implements tg2 {
    public final boolean c;

    public u68(@k1b s68 s68Var) {
        super(true);
        i(s68Var);
        this.c = handlesException();
    }

    private final boolean handlesException() {
        b78 job;
        sw1 parentHandle$kotlinx_coroutines_core = getParentHandle$kotlinx_coroutines_core();
        tw1 tw1Var = parentHandle$kotlinx_coroutines_core instanceof tw1 ? (tw1) parentHandle$kotlinx_coroutines_core : null;
        if (tw1Var != null && (job = tw1Var.getJob()) != null) {
            while (!job.getHandlesException$kotlinx_coroutines_core()) {
                sw1 parentHandle$kotlinx_coroutines_core2 = job.getParentHandle$kotlinx_coroutines_core();
                tw1 tw1Var2 = parentHandle$kotlinx_coroutines_core2 instanceof tw1 ? (tw1) parentHandle$kotlinx_coroutines_core2 : null;
                if (tw1Var2 == null || (job = tw1Var2.getJob()) == null) {
                }
            }
            return true;
        }
        return false;
    }

    @Override // defpackage.tg2
    public boolean complete() {
        return makeCompleting$kotlinx_coroutines_core(u1h.a);
    }

    @Override // defpackage.tg2
    public boolean completeExceptionally(@dza Throwable th) {
        return makeCompleting$kotlinx_coroutines_core(new xi2(th, false, 2, null));
    }

    @Override // defpackage.b78
    public boolean getHandlesException$kotlinx_coroutines_core() {
        return this.c;
    }

    @Override // defpackage.b78
    public boolean getOnCancelComplete$kotlinx_coroutines_core() {
        return true;
    }
}
