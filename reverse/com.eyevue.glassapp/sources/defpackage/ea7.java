package defpackage;

import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;
import java.util.logging.Level;
import java.util.logging.Logger;

/* JADX INFO: loaded from: classes6.dex */
public class ea7 {
    public static final Logger g = Logger.getLogger(ea7.class.getName());
    public final long a;
    public final vhf b;

    @i07("this")
    public Map<g22.a, Executor> c = new LinkedHashMap();

    @i07("this")
    public boolean d;

    @i07("this")
    public Throwable e;

    @i07("this")
    public long f;

    public class a implements Runnable {
        public final /* synthetic */ g22.a a;
        public final /* synthetic */ long b;

        public a(g22.a aVar, long j) {
            this.a = aVar;
            this.b = j;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.a.onSuccess(this.b);
        }
    }

    public class b implements Runnable {
        public final /* synthetic */ g22.a a;
        public final /* synthetic */ Throwable b;

        public b(g22.a aVar, Throwable th) {
            this.a = aVar;
            this.b = th;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.a.onFailure(this.b);
        }
    }

    public ea7(long j, vhf vhfVar) {
        this.a = j;
        this.b = vhfVar;
    }

    private static Runnable asRunnable(g22.a aVar, long j) {
        return new a(aVar, j);
    }

    private static void doExecute(Executor executor, Runnable runnable) {
        try {
            executor.execute(runnable);
        } catch (Throwable th) {
            g.log(Level.SEVERE, "Failed to execute PingCallback", th);
        }
    }

    public static void notifyFailed(g22.a aVar, Executor executor, Throwable th) {
        doExecute(executor, asRunnable(aVar, th));
    }

    public void addCallback(g22.a aVar, Executor executor) {
        synchronized (this) {
            try {
                if (!this.d) {
                    this.c.put(aVar, executor);
                } else {
                    Throwable th = this.e;
                    doExecute(executor, th != null ? asRunnable(aVar, th) : asRunnable(aVar, this.f));
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public boolean complete() {
        synchronized (this) {
            try {
                if (this.d) {
                    return false;
                }
                this.d = true;
                long jElapsed = this.b.elapsed(TimeUnit.NANOSECONDS);
                this.f = jElapsed;
                Map<g22.a, Executor> map = this.c;
                this.c = null;
                for (Map.Entry<g22.a, Executor> entry : map.entrySet()) {
                    doExecute(entry.getValue(), asRunnable(entry.getKey(), jElapsed));
                }
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void failed(Throwable th) {
        synchronized (this) {
            try {
                if (this.d) {
                    return;
                }
                this.d = true;
                this.e = th;
                Map<g22.a, Executor> map = this.c;
                this.c = null;
                for (Map.Entry<g22.a, Executor> entry : map.entrySet()) {
                    notifyFailed(entry.getKey(), entry.getValue(), th);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public long payload() {
        return this.a;
    }

    private static Runnable asRunnable(g22.a aVar, Throwable th) {
        return new b(aVar, th);
    }
}
