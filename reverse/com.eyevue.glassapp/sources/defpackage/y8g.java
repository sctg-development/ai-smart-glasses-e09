package defpackage;

import android.os.Looper;
import android.util.Log;
import java.util.concurrent.Executor;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes6.dex */
public class y8g {
    public static final String d = "ThreadPool";
    public static final int e = 2;
    public static final int f = 4;
    public static final int g = 10;
    public static final int h = 0;
    public static final int i = 1;
    public static final int j = 2;
    public static final e k = new f(null);
    public g a;
    public g b;
    public final Executor c;

    public class a implements d<Object> {
        public final /* synthetic */ Runnable a;

        public a(Runnable runnable) {
            this.a = runnable;
        }

        @Override // y8g.d
        public Object run(e eVar) {
            this.a.run();
            return null;
        }
    }

    public interface b {
        void onCancel();
    }

    public static class c {
        public static final y8g a = new y8g();

        private c() {
        }
    }

    public interface d<T> {
        T run(e eVar);
    }

    public interface e {
        boolean isCancelled();

        void setCancelListener(b bVar);

        boolean setMode(int i);
    }

    public static class f implements e {
        private f() {
        }

        @Override // y8g.e
        public boolean isCancelled() {
            return false;
        }

        @Override // y8g.e
        public void setCancelListener(b bVar) {
        }

        @Override // y8g.e
        public boolean setMode(int i) {
            return true;
        }

        public /* synthetic */ f(a aVar) {
            this();
        }
    }

    public static class g {
        public int a;

        public g(int i) {
            this.a = i;
        }
    }

    public class h<T> implements Runnable, so6<T>, e {
        public static final String H = "Worker";
        public int C;
        public final d<T> a;
        public final cp6<T> b;
        public b c;
        public g d;
        public volatile boolean e;
        public boolean f;
        public T m;

        public h(d<T> dVar, cp6<T> cp6Var) {
            this.a = dVar;
            this.b = cp6Var;
        }

        private boolean acquireResource(g gVar) {
            while (true) {
                synchronized (this) {
                    try {
                        if (this.e) {
                            this.d = null;
                            return false;
                        }
                        this.d = gVar;
                        synchronized (gVar) {
                            int i = gVar.a;
                            if (i > 0) {
                                gVar.a = i - 1;
                                synchronized (this) {
                                    this.d = null;
                                }
                                return true;
                            }
                            try {
                                gVar.wait();
                            } catch (InterruptedException unused) {
                            }
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
        }

        private g modeToCounter(int i) {
            if (i == 1) {
                return y8g.this.a;
            }
            if (i == 2) {
                return y8g.this.b;
            }
            return null;
        }

        private void releaseResource(g gVar) {
            synchronized (gVar) {
                gVar.a++;
                gVar.notifyAll();
            }
        }

        @Override // defpackage.so6
        public synchronized void cancel() {
            try {
                if (this.e) {
                    return;
                }
                this.e = true;
                g gVar = this.d;
                if (gVar != null) {
                    synchronized (gVar) {
                        this.d.notifyAll();
                    }
                }
                b bVar = this.c;
                if (bVar != null) {
                    bVar.onCancel();
                }
            } catch (Throwable th) {
                throw th;
            }
        }

        @Override // defpackage.so6
        public synchronized T get() {
            while (!this.f) {
                try {
                    wait();
                } catch (Exception e) {
                    Log.w(H, "ingore exception", e);
                }
            }
            return this.m;
        }

        @Override // defpackage.so6, y8g.e
        public boolean isCancelled() {
            return this.e;
        }

        @Override // defpackage.so6
        public synchronized boolean isDone() {
            return this.f;
        }

        @Override // java.lang.Runnable
        public void run() {
            T tRun;
            if (setMode(1)) {
                try {
                    tRun = this.a.run(this);
                } catch (Throwable th) {
                    Log.w(H, "Exception in running a job", th);
                    tRun = null;
                }
            } else {
                tRun = null;
            }
            synchronized (this) {
                setMode(0);
                this.m = tRun;
                this.f = true;
                notifyAll();
            }
            cp6<T> cp6Var = this.b;
            if (cp6Var != null) {
                cp6Var.onFutureDone(this);
            }
        }

        @Override // y8g.e
        public synchronized void setCancelListener(b bVar) {
            b bVar2;
            this.c = bVar;
            if (this.e && (bVar2 = this.c) != null) {
                bVar2.onCancel();
            }
        }

        @Override // y8g.e
        public boolean setMode(int i) {
            g gVarModeToCounter = modeToCounter(this.C);
            if (gVarModeToCounter != null) {
                releaseResource(gVarModeToCounter);
            }
            this.C = 0;
            g gVarModeToCounter2 = modeToCounter(i);
            if (gVarModeToCounter2 == null) {
                return true;
            }
            if (!acquireResource(gVarModeToCounter2)) {
                return false;
            }
            this.C = i;
            return true;
        }

        @Override // defpackage.so6
        public void waitDone() {
            get();
        }
    }

    public y8g() {
        this(2, 4);
    }

    public static y8g getInstance() {
        return c.a;
    }

    public static void runOnNonUIThread(Runnable runnable) {
        if (Thread.currentThread() == Looper.getMainLooper().getThread()) {
            getInstance().submit(new a(runnable));
        } else {
            runnable.run();
        }
    }

    public void removeTask(so6 so6Var) {
        if (so6Var instanceof h) {
            ((ThreadPoolExecutor) this.c).remove((Runnable) so6Var);
        }
    }

    public <T> so6<T> submit(d<T> dVar, cp6<T> cp6Var) {
        h hVar = new h(dVar, cp6Var);
        this.c.execute(hVar);
        return hVar;
    }

    public y8g(int i2, int i3) {
        this.a = new g(2);
        this.b = new g(2);
        this.c = new ThreadPoolExecutor(i2, i3, 10L, TimeUnit.SECONDS, new LinkedBlockingQueue(), new nuc("thread-pool", 10));
    }

    public <T> so6<T> submit(d<T> dVar) {
        return submit(dVar, null);
    }
}
