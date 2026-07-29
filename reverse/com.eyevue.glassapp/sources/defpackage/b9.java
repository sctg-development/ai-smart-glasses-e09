package defpackage;

import android.os.Process;
import java.lang.ref.ReferenceQueue;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.ThreadFactory;

/* JADX INFO: loaded from: classes4.dex */
public final class b9 {
    public final boolean a;
    public final Executor b;

    @mkh
    public final Map<md8, d> c;
    public final ReferenceQueue<eu4<?>> d;
    public eu4.a e;
    public volatile boolean f;

    @l1b
    public volatile c g;

    public class a implements ThreadFactory {

        /* JADX INFO: renamed from: b9$a$a, reason: collision with other inner class name */
        public class RunnableC0198a implements Runnable {
            public final /* synthetic */ Runnable a;

            public RunnableC0198a(Runnable runnable) {
                this.a = runnable;
            }

            @Override // java.lang.Runnable
            public void run() {
                Process.setThreadPriority(10);
                this.a.run();
            }
        }

        @Override // java.util.concurrent.ThreadFactory
        public Thread newThread(@kya Runnable runnable) {
            return new Thread(new RunnableC0198a(runnable), "glide-active-resources");
        }
    }

    public class b implements Runnable {
        public b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            b9.this.b();
        }
    }

    @mkh
    public interface c {
        void onResourceDequeued();
    }

    @mkh
    public static final class d extends WeakReference<eu4<?>> {
        public final md8 a;
        public final boolean b;

        @l1b
        public jnd<?> c;

        public d(@kya md8 md8Var, @kya eu4<?> eu4Var, @kya ReferenceQueue<? super eu4<?>> referenceQueue, boolean z) {
            super(eu4Var, referenceQueue);
            this.a = (md8) zpc.checkNotNull(md8Var);
            this.c = (eu4Var.c() && z) ? (jnd) zpc.checkNotNull(eu4Var.b()) : null;
            this.b = eu4Var.c();
        }

        public void a() {
            this.c = null;
            clear();
        }
    }

    public b9(boolean z) {
        this(z, Executors.newSingleThreadExecutor(new a()));
    }

    public synchronized void a(md8 md8Var, eu4<?> eu4Var) {
        d dVarPut = this.c.put(md8Var, new d(md8Var, eu4Var, this.d, this.a));
        if (dVarPut != null) {
            dVarPut.a();
        }
    }

    public void b() {
        while (!this.f) {
            try {
                c((d) this.d.remove());
                c cVar = this.g;
                if (cVar != null) {
                    cVar.onResourceDequeued();
                }
            } catch (InterruptedException unused) {
                Thread.currentThread().interrupt();
            }
        }
    }

    public void c(@kya d dVar) {
        jnd<?> jndVar;
        synchronized (this) {
            this.c.remove(dVar.a);
            if (dVar.b && (jndVar = dVar.c) != null) {
                this.e.onResourceReleased(dVar.a, new eu4<>(jndVar, true, false, dVar.a, this.e));
            }
        }
    }

    public synchronized void d(md8 md8Var) {
        d dVarRemove = this.c.remove(md8Var);
        if (dVarRemove != null) {
            dVarRemove.a();
        }
    }

    @l1b
    public synchronized eu4<?> e(md8 md8Var) {
        d dVar = this.c.get(md8Var);
        if (dVar == null) {
            return null;
        }
        eu4<?> eu4Var = dVar.get();
        if (eu4Var == null) {
            c(dVar);
        }
        return eu4Var;
    }

    @mkh
    public void f(c cVar) {
        this.g = cVar;
    }

    public void g(eu4.a aVar) {
        synchronized (aVar) {
            synchronized (this) {
                this.e = aVar;
            }
        }
    }

    @mkh
    public void h() {
        this.f = true;
        Executor executor = this.b;
        if (executor instanceof ExecutorService) {
            p05.shutdownAndAwaitTermination((ExecutorService) executor);
        }
    }

    @mkh
    public b9(boolean z, Executor executor) {
        this.c = new HashMap();
        this.d = new ReferenceQueue<>();
        this.a = z;
        this.b = executor;
        executor.execute(new b());
    }
}
