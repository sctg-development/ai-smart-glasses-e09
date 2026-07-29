package defpackage;

import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes7.dex */
public final class e84 implements Executor {

    @dza
    @cb8
    public final g13 a;

    public e84(@dza g13 g13Var) {
        this.a = g13Var;
    }

    @Override // java.util.concurrent.Executor
    public void execute(@dza Runnable runnable) {
        g13 g13Var = this.a;
        tr4 tr4Var = tr4.a;
        if (g13Var.isDispatchNeeded(tr4Var)) {
            this.a.mo4859dispatch(tr4Var, runnable);
        } else {
            runnable.run();
        }
    }

    @dza
    public String toString() {
        return this.a.toString();
    }
}
