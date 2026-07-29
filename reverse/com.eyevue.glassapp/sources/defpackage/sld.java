package defpackage;

import android.os.Handler;
import android.os.Process;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.LinkedBlockingDeque;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

/* JADX INFO: loaded from: classes.dex */
public class sld {

    public static class a implements ThreadFactory {
        public String a;
        public int b;

        /* JADX INFO: renamed from: sld$a$a, reason: collision with other inner class name */
        public static class C0646a extends Thread {
            public final int a;

            public C0646a(Runnable runnable, String str, int i) {
                super(runnable, str);
                this.a = i;
            }

            @Override // java.lang.Thread, java.lang.Runnable
            public void run() {
                Process.setThreadPriority(this.a);
                super.run();
            }
        }

        public a(@kya String str, int i) {
            this.a = str;
            this.b = i;
        }

        @Override // java.util.concurrent.ThreadFactory
        public Thread newThread(Runnable runnable) {
            return new C0646a(runnable, this.a, this.b);
        }
    }

    public static class b implements Executor {
        public final Handler a;

        public b(@kya Handler handler) {
            this.a = (Handler) fqc.checkNotNull(handler);
        }

        @Override // java.util.concurrent.Executor
        public void execute(@kya Runnable runnable) {
            if (this.a.post((Runnable) fqc.checkNotNull(runnable))) {
                return;
            }
            throw new RejectedExecutionException(this.a + " is shutting down");
        }
    }

    public static class c<T> implements Runnable {

        @kya
        public Callable<T> a;

        @kya
        public uu2<T> b;

        @kya
        public Handler c;

        public class a implements Runnable {
            public final /* synthetic */ uu2 a;
            public final /* synthetic */ Object b;

            public a(uu2 uu2Var, Object obj) {
                this.a = uu2Var;
                this.b = obj;
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.lang.Runnable
            public void run() {
                this.a.accept(this.b);
            }
        }

        public c(@kya Handler handler, @kya Callable<T> callable, @kya uu2<T> uu2Var) {
            this.a = callable;
            this.b = uu2Var;
            this.c = handler;
        }

        @Override // java.lang.Runnable
        public void run() {
            T tCall;
            try {
                tCall = this.a.call();
            } catch (Exception unused) {
                tCall = null;
            }
            this.c.post(new a(this.b, tCall));
        }
    }

    private sld() {
    }

    public static ThreadPoolExecutor a(@kya String str, int i, @nu7(from = 0) int i2) {
        ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(0, 1, i2, TimeUnit.MILLISECONDS, new LinkedBlockingDeque(), new a(str, i));
        threadPoolExecutor.allowCoreThreadTimeOut(true);
        return threadPoolExecutor;
    }

    public static Executor b(@kya Handler handler) {
        return new b(handler);
    }

    public static <T> void c(@kya Executor executor, @kya Callable<T> callable, @kya uu2<T> uu2Var) {
        executor.execute(new c(an1.a(), callable, uu2Var));
    }

    public static <T> T d(@kya ExecutorService executorService, @kya Callable<T> callable, @nu7(from = 0) int i) throws InterruptedException {
        try {
            return executorService.submit(callable).get(i, TimeUnit.MILLISECONDS);
        } catch (InterruptedException e) {
            throw e;
        } catch (ExecutionException e2) {
            throw new RuntimeException(e2);
        } catch (TimeoutException unused) {
            throw new InterruptedException(p02.g.b);
        }
    }
}
