package defpackage;

import java.util.ArrayDeque;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes3.dex */
public final class pmg implements Executor {

    @dza
    public final Executor a;

    @dza
    public final ArrayDeque<Runnable> b;

    @k1b
    public Runnable c;

    @dza
    public final Object d;

    public pmg(@dza Executor executor) {
        t08.checkNotNullParameter(executor, "executor");
        this.a = executor;
        this.b = new ArrayDeque<>();
        this.d = new Object();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void execute$lambda$1$lambda$0(Runnable runnable, pmg pmgVar) {
        t08.checkNotNullParameter(runnable, "$command");
        t08.checkNotNullParameter(pmgVar, "this$0");
        try {
            runnable.run();
        } finally {
            pmgVar.scheduleNext();
        }
    }

    @Override // java.util.concurrent.Executor
    public void execute(@dza final Runnable runnable) {
        t08.checkNotNullParameter(runnable, "command");
        synchronized (this.d) {
            try {
                this.b.offer(new Runnable() { // from class: omg
                    @Override // java.lang.Runnable
                    public final void run() {
                        pmg.execute$lambda$1$lambda$0(runnable, this);
                    }
                });
                if (this.c == null) {
                    scheduleNext();
                }
                u1h u1hVar = u1h.a;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void scheduleNext() {
        synchronized (this.d) {
            try {
                Runnable runnablePoll = this.b.poll();
                Runnable runnable = runnablePoll;
                this.c = runnable;
                if (runnablePoll != null) {
                    this.a.execute(runnable);
                }
                u1h u1hVar = u1h.a;
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
