package defpackage;

import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes7.dex */
public final class oq3 extends k05 implements Executor {

    @dza
    public static final oq3 d = new oq3();

    @dza
    public static final g13 e = g13.limitedParallelism$default(f3h.c, cvf.systemProp$default(h84.a, y6d.coerceAtLeast(64, avf.getAVAILABLE_PROCESSORS()), 0, 0, 12, (Object) null), null, 2, null);

    private oq3() {
    }

    @Override // defpackage.k05, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        throw new IllegalStateException("Cannot be invoked on Dispatchers.IO");
    }

    @Override // defpackage.g13
    /* JADX INFO: renamed from: dispatch */
    public void mo4859dispatch(@dza y03 y03Var, @dza Runnable runnable) {
        e.mo4859dispatch(y03Var, runnable);
    }

    @Override // defpackage.g13
    @sx7
    public void dispatchYield(@dza y03 y03Var, @dza Runnable runnable) {
        e.dispatchYield(y03Var, runnable);
    }

    @Override // java.util.concurrent.Executor
    public void execute(@dza Runnable runnable) {
        mo4859dispatch(tr4.a, runnable);
    }

    @Override // defpackage.k05
    @dza
    public Executor getExecutor() {
        return this;
    }

    @Override // defpackage.g13
    @dza
    public g13 limitedParallelism(int i, @k1b String str) {
        return f3h.c.limitedParallelism(i, str);
    }

    @Override // defpackage.g13
    @dza
    public String toString() {
        return "Dispatchers.IO";
    }
}
