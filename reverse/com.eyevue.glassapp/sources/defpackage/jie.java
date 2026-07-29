package defpackage;

import java.util.ArrayDeque;
import java.util.concurrent.Executor;
import java.util.logging.Level;
import java.util.logging.Logger;

/* JADX INFO: loaded from: classes6.dex */
public class jie implements Executor {
    public static final Logger c = Logger.getLogger(jie.class.getName());
    public boolean a;
    public ArrayDeque<Runnable> b;

    private void completeQueuedTasks() {
        while (true) {
            Runnable runnablePoll = this.b.poll();
            if (runnablePoll == null) {
                return;
            }
            try {
                runnablePoll.run();
            } catch (Throwable th) {
                c.log(Level.SEVERE, "Exception while executing runnable " + runnablePoll, th);
            }
        }
    }

    private void enqueue(Runnable runnable) {
        if (this.b == null) {
            this.b = new ArrayDeque<>(4);
        }
        this.b.add(runnable);
    }

    @Override // java.util.concurrent.Executor
    public void execute(Runnable runnable) {
        bqc.checkNotNull(runnable, "'task' must not be null.");
        if (this.a) {
            enqueue(runnable);
            return;
        }
        this.a = true;
        try {
            runnable.run();
            if (this.b != null) {
            }
        } catch (Throwable th) {
            try {
                c.log(Level.SEVERE, "Exception while executing runnable " + runnable, th);
            } finally {
                if (this.b != null) {
                    completeQueuedTasks();
                }
                this.a = false;
            }
        }
    }
}
