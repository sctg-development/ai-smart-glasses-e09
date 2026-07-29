package defpackage;

/* JADX INFO: loaded from: classes7.dex */
public final class gsa extends g13 implements pw3 {
    public final /* synthetic */ pw3 c;

    @dza
    public final g13 d;

    @dza
    public final String e;

    /* JADX WARN: Multi-variable type inference failed */
    public gsa(@dza g13 g13Var, @dza String str) {
        pw3 pw3Var = g13Var instanceof pw3 ? (pw3) g13Var : null;
        this.c = pw3Var == null ? lp3.getDefaultDelay() : pw3Var;
        this.d = g13Var;
        this.e = str;
    }

    @Override // defpackage.pw3
    @qz3(level = uz3.ERROR, message = "Deprecated without replacement as an internal method never intended for public use")
    @k1b
    public Object delay(long j, @dza uy2<? super u1h> uy2Var) {
        return this.c.delay(j, uy2Var);
    }

    @Override // defpackage.g13
    /* JADX INFO: renamed from: dispatch */
    public void mo4859dispatch(@dza y03 y03Var, @dza Runnable runnable) {
        this.d.mo4859dispatch(y03Var, runnable);
    }

    @Override // defpackage.g13
    @sx7
    public void dispatchYield(@dza y03 y03Var, @dza Runnable runnable) {
        this.d.dispatchYield(y03Var, runnable);
    }

    @Override // defpackage.pw3
    @dza
    public b94 invokeOnTimeout(long j, @dza Runnable runnable, @dza y03 y03Var) {
        return this.c.invokeOnTimeout(j, runnable, y03Var);
    }

    @Override // defpackage.g13
    public boolean isDispatchNeeded(@dza y03 y03Var) {
        return this.d.isDispatchNeeded(y03Var);
    }

    @Override // defpackage.pw3
    /* JADX INFO: renamed from: scheduleResumeAfterDelay */
    public void mo4860scheduleResumeAfterDelay(long j, @dza ko1<? super u1h> ko1Var) {
        this.c.mo4860scheduleResumeAfterDelay(j, ko1Var);
    }

    @Override // defpackage.g13
    @dza
    public String toString() {
        return this.e;
    }
}
