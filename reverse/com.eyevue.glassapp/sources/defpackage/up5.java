package defpackage;

import com.google.android.gms.tasks.Task;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes5.dex */
public final class up5 {
    public final fn6<ba0, sp5> a;

    @k07("this")
    public sp5 b;

    @k07("this")
    public ba0 c = new ba0();

    public up5(fn6<ba0, sp5> fn6Var) {
        this.a = fn6Var;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$executeIfShutdown$0(Runnable runnable) {
        this.c.enqueueAndForgetEvenAfterShutdown(runnable);
    }

    public synchronized <T> T b(fn6<sp5, T> fn6Var) {
        c();
        return fn6Var.apply(this.b);
    }

    public synchronized void c() {
        if (!f()) {
            this.b = this.a.apply(this.c);
        }
    }

    public synchronized <T> T d(fn6<Executor, T> fn6Var, fn6<Executor, T> fn6Var2) {
        Executor executor = new Executor() { // from class: tp5
            @Override // java.util.concurrent.Executor
            public final void execute(Runnable runnable) {
                this.a.lambda$executeIfShutdown$0(runnable);
            }
        };
        sp5 sp5Var = this.b;
        if (sp5Var != null && !sp5Var.isTerminated()) {
            return fn6Var2.apply(executor);
        }
        return fn6Var.apply(executor);
    }

    @mkh
    public ba0 e() {
        return this.c;
    }

    public boolean f() {
        return this.b != null;
    }

    public synchronized void g(uu2<sp5> uu2Var) {
        c();
        uu2Var.accept(this.b);
    }

    public synchronized Task<Void> h() {
        Task<Void> taskTerminate;
        c();
        taskTerminate = this.b.terminate();
        this.c.shutdown();
        return taskTerminate;
    }
}
