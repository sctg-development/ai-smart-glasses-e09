package defpackage;

import java.util.concurrent.Executor;
import java.util.logging.Level;

/* JADX INFO: loaded from: classes5.dex */
@g17
@i48
@kp4
public final class c05 {
    public static final uo8 c = new uo8(c05.class);

    @tv1
    @h07("this")
    public a a;

    @h07("this")
    public boolean b;

    public static final class a {
        public final Runnable a;
        public final Executor b;

        @tv1
        public a c;

        public a(Runnable runnable, Executor executor, @tv1 a next) {
            this.a = runnable;
            this.b = executor;
            this.c = next;
        }
    }

    private static void executeListener(Runnable runnable, Executor executor) {
        try {
            executor.execute(runnable);
        } catch (Exception e) {
            c.a().log(Level.SEVERE, "RuntimeException while executing runnable " + runnable + " with executor " + executor, (Throwable) e);
        }
    }

    public void add(Runnable runnable, Executor executor) {
        bqc.checkNotNull(runnable, "Runnable was null.");
        bqc.checkNotNull(executor, "Executor was null.");
        synchronized (this) {
            try {
                if (this.b) {
                    executeListener(runnable, executor);
                } else {
                    this.a = new a(runnable, executor, this.a);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void execute() {
        synchronized (this) {
            try {
                if (this.b) {
                    return;
                }
                this.b = true;
                a aVar = this.a;
                a aVar2 = null;
                this.a = null;
                while (aVar != null) {
                    a aVar3 = aVar.c;
                    aVar.c = aVar2;
                    aVar2 = aVar;
                    aVar = aVar3;
                }
                while (aVar2 != null) {
                    executeListener(aVar2.a, aVar2.b);
                    aVar2 = aVar2.c;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
