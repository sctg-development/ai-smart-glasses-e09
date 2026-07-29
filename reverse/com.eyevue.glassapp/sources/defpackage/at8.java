package defpackage;

import java.util.concurrent.Executor;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.Semaphore;

/* JADX INFO: loaded from: classes5.dex */
public class at8 implements Executor {
    public final Executor a;
    public final Semaphore b;
    public final LinkedBlockingQueue<Runnable> c = new LinkedBlockingQueue<>();

    public at8(Executor executor, int i) {
        cqc.checkArgument(i > 0, "concurrency must be positive.");
        this.a = executor;
        this.b = new Semaphore(i, true);
    }

    private Runnable decorate(final Runnable runnable) {
        return new Runnable() { // from class: zs8
            @Override // java.lang.Runnable
            public final void run() {
                this.a.lambda$decorate$0(runnable);
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$decorate$0(Runnable runnable) {
        try {
            runnable.run();
        } finally {
            this.b.release();
            maybeEnqueueNext();
        }
    }

    private void maybeEnqueueNext() {
        while (this.b.tryAcquire()) {
            Runnable runnablePoll = this.c.poll();
            if (runnablePoll == null) {
                this.b.release();
                return;
            }
            this.a.execute(decorate(runnablePoll));
        }
    }

    @Override // java.util.concurrent.Executor
    public void execute(Runnable runnable) {
        this.c.offer(runnable);
        maybeEnqueueNext();
    }
}
