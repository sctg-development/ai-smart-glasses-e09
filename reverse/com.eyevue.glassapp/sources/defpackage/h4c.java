package defpackage;

/* JADX INFO: loaded from: classes3.dex */
public final class h4c extends g13 {

    @dza
    @cb8
    public final x74 c = new x74();

    @Override // defpackage.g13
    /* JADX INFO: renamed from: dispatch */
    public void mo4859dispatch(@dza y03 y03Var, @dza Runnable runnable) {
        t08.checkNotNullParameter(y03Var, "context");
        t08.checkNotNullParameter(runnable, "block");
        this.c.dispatchAndEnqueue(y03Var, runnable);
    }

    @Override // defpackage.g13
    public boolean isDispatchNeeded(@dza y03 y03Var) {
        t08.checkNotNullParameter(y03Var, "context");
        if (g84.getMain().getImmediate().isDispatchNeeded(y03Var)) {
            return true;
        }
        return !this.c.canRun();
    }
}
