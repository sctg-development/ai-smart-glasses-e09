package defpackage;

import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes6.dex */
public abstract class sg6 extends he9 {
    public final he9 a;

    public sg6(he9 he9Var) {
        this.a = he9Var;
    }

    @Override // defpackage.as1
    public String authority() {
        return this.a.authority();
    }

    @Override // defpackage.he9
    public boolean awaitTermination(long j, TimeUnit timeUnit) throws InterruptedException {
        return this.a.awaitTermination(j, timeUnit);
    }

    @Override // defpackage.he9
    public void enterIdle() {
        this.a.enterIdle();
    }

    @Override // defpackage.he9
    public ys2 getState(boolean z) {
        return this.a.getState(z);
    }

    @Override // defpackage.he9
    public boolean isShutdown() {
        return this.a.isShutdown();
    }

    @Override // defpackage.he9
    public boolean isTerminated() {
        return this.a.isTerminated();
    }

    @Override // defpackage.as1
    public <RequestT, ResponseT> l02<RequestT, ResponseT> newCall(hea<RequestT, ResponseT> heaVar, bm1 bm1Var) {
        return this.a.newCall(heaVar, bm1Var);
    }

    @Override // defpackage.he9
    public void notifyWhenStateChanged(ys2 ys2Var, Runnable runnable) {
        this.a.notifyWhenStateChanged(ys2Var, runnable);
    }

    @Override // defpackage.he9
    public void resetConnectBackoff() {
        this.a.resetConnectBackoff();
    }

    @Override // defpackage.he9
    public he9 shutdown() {
        return this.a.shutdown();
    }

    @Override // defpackage.he9
    public he9 shutdownNow() {
        return this.a.shutdownNow();
    }

    public String toString() {
        return tia.toStringHelper(this).add("delegate", this.a).toString();
    }
}
