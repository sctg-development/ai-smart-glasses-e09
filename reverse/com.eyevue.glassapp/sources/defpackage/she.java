package defpackage;

import java.util.ArrayDeque;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes3.dex */
public class she implements Executor {
    public final Executor b;
    public volatile Runnable d;
    public final ArrayDeque<a> a = new ArrayDeque<>();
    public final Object c = new Object();

    public static class a implements Runnable {
        public final she a;
        public final Runnable b;

        public a(@kya she serialExecutor, @kya Runnable runnable) {
            this.a = serialExecutor;
            this.b = runnable;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                this.b.run();
            } finally {
                this.a.a();
            }
        }
    }

    public she(@kya Executor executor) {
        this.b = executor;
    }

    public void a() {
        synchronized (this.c) {
            try {
                a aVarPoll = this.a.poll();
                this.d = aVarPoll;
                if (aVarPoll != null) {
                    this.b.execute(this.d);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // java.util.concurrent.Executor
    public void execute(@kya Runnable command) {
        synchronized (this.c) {
            try {
                this.a.add(new a(this, command));
                if (this.d == null) {
                    a();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @kya
    @mkh
    public Executor getDelegatedExecutor() {
        return this.b;
    }

    public boolean hasPendingTasks() {
        boolean z;
        synchronized (this.c) {
            z = !this.a.isEmpty();
        }
        return z;
    }
}
