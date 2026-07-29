package defpackage;

import java.util.ArrayDeque;
import java.util.Queue;

/* JADX INFO: loaded from: classes3.dex */
public final class x74 {
    public boolean b;
    public boolean c;
    public boolean a = true;

    @dza
    public final Queue<Runnable> d = new ArrayDeque();

    /* JADX INFO: Access modifiers changed from: private */
    public static final void dispatchAndEnqueue$lambda$2$lambda$1(x74 x74Var, Runnable runnable) {
        t08.checkNotNullParameter(x74Var, "this$0");
        t08.checkNotNullParameter(runnable, "$runnable");
        x74Var.enqueue(runnable);
    }

    @be9
    private final void enqueue(Runnable runnable) {
        if (!this.d.offer(runnable)) {
            throw new IllegalStateException("cannot enqueue any more runnables");
        }
        drainQueue();
    }

    @be9
    public final boolean canRun() {
        return this.b || !this.a;
    }

    @c00
    public final void dispatchAndEnqueue(@dza y03 y03Var, @dza final Runnable runnable) {
        t08.checkNotNullParameter(y03Var, "context");
        t08.checkNotNullParameter(runnable, "runnable");
        wd9 immediate = g84.getMain().getImmediate();
        if (immediate.isDispatchNeeded(y03Var) || canRun()) {
            immediate.mo4859dispatch(y03Var, new Runnable() { // from class: w74
                @Override // java.lang.Runnable
                public final void run() {
                    x74.dispatchAndEnqueue$lambda$2$lambda$1(this.a, runnable);
                }
            });
        } else {
            enqueue(runnable);
        }
    }

    @be9
    public final void drainQueue() {
        if (this.c) {
            return;
        }
        try {
            this.c = true;
            while (!this.d.isEmpty() && canRun()) {
                Runnable runnablePoll = this.d.poll();
                if (runnablePoll != null) {
                    runnablePoll.run();
                }
            }
            this.c = false;
        } catch (Throwable th) {
            this.c = false;
            throw th;
        }
    }

    @be9
    public final void finish() {
        this.b = true;
        drainQueue();
    }

    @be9
    public final void pause() {
        this.a = true;
    }

    @be9
    public final void resume() {
        if (this.a) {
            if (this.b) {
                throw new IllegalStateException("Cannot resume a finished dispatcher");
            }
            this.a = false;
            drainQueue();
        }
    }
}
