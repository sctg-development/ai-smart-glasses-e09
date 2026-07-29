package defpackage;

import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes7.dex */
public class h6e extends k05 {

    @dza
    public p13 C;
    public final int d;
    public final int e;
    public final long f;

    @dza
    public final String m;

    public h6e() {
        this(0, 0, 0L, null, 15, null);
    }

    private final p13 createScheduler() {
        return new p13(this.d, this.e, this.f, this.m);
    }

    @Override // defpackage.k05, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws InterruptedException {
        this.C.close();
    }

    @Override // defpackage.g13
    /* JADX INFO: renamed from: dispatch */
    public void mo4859dispatch(@dza y03 y03Var, @dza Runnable runnable) {
        p13.dispatch$default(this.C, runnable, false, false, 6, null);
    }

    public final void dispatchWithContext$kotlinx_coroutines_core(@dza Runnable runnable, boolean z, boolean z2) {
        this.C.dispatch(runnable, z, z2);
    }

    @Override // defpackage.g13
    public void dispatchYield(@dza y03 y03Var, @dza Runnable runnable) {
        p13.dispatch$default(this.C, runnable, false, true, 2, null);
    }

    @Override // defpackage.k05
    @dza
    public Executor getExecutor() {
        return this.C;
    }

    public final void restore$kotlinx_coroutines_core() {
        usePrivateScheduler$kotlinx_coroutines_core();
    }

    public final synchronized void shutdown$kotlinx_coroutines_core(long j) {
        this.C.shutdown(j);
    }

    public final synchronized void usePrivateScheduler$kotlinx_coroutines_core() {
        this.C.shutdown(1000L);
        this.C = createScheduler();
    }

    public /* synthetic */ h6e(int i, int i2, long j, String str, int i3, oo3 oo3Var) {
        this((i3 & 1) != 0 ? wyf.c : i, (i3 & 2) != 0 ? wyf.d : i2, (i3 & 4) != 0 ? wyf.e : j, (i3 & 8) != 0 ? "CoroutineScheduler" : str);
    }

    public h6e(int i, int i2, long j, @dza String str) {
        this.d = i;
        this.e = i2;
        this.f = j;
        this.m = str;
        this.C = createScheduler();
    }
}
