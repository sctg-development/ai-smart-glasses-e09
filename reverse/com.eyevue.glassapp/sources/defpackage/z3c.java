package defpackage;

import java.util.concurrent.Executor;
import java.util.concurrent.LinkedBlockingQueue;

/* JADX INFO: loaded from: classes5.dex */
public final class z3c implements y3c {
    public volatile boolean a;
    public final Executor b;

    @mkh
    public final LinkedBlockingQueue<Runnable> c = new LinkedBlockingQueue<>();

    public z3c(boolean z, Executor executor) {
        this.a = z;
        this.b = executor;
    }

    private void maybeEnqueueNext() {
        if (this.a) {
            return;
        }
        Runnable runnablePoll = this.c.poll();
        while (runnablePoll != null) {
            this.b.execute(runnablePoll);
            runnablePoll = !this.a ? this.c.poll() : null;
        }
    }

    @Override // java.util.concurrent.Executor
    public void execute(Runnable runnable) {
        this.c.offer(runnable);
        maybeEnqueueNext();
    }

    @Override // defpackage.y3c
    public boolean isPaused() {
        return this.a;
    }

    @Override // defpackage.y3c
    public void pause() {
        this.a = true;
    }

    @Override // defpackage.y3c
    public void resume() {
        this.a = false;
        maybeEnqueueNext();
    }
}
