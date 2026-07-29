package defpackage;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Iterator;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

/* JADX INFO: loaded from: classes7.dex */
@Deprecated
public class lea {
    public final Object a;
    public final rud b;
    public final j04 c;
    public xzf d;

    public class a implements Runnable {
        public final /* synthetic */ long a;

        /* JADX INFO: renamed from: lea$a$a, reason: collision with other inner class name */
        public class CallableC0502a implements Callable<Object> {
            public CallableC0502a() {
            }

            @Override // java.util.concurrent.Callable
            public Object call() throws Exception {
                lea.this.b();
                return null;
            }
        }

        public a(long j) {
            this.a = j;
        }

        @Override // java.lang.Runnable
        public void run() {
            ExecutorService executorServiceNewSingleThreadExecutor = Executors.newSingleThreadExecutor();
            Future futureSubmit = executorServiceNewSingleThreadExecutor.submit(new CallableC0502a());
            executorServiceNewSingleThreadExecutor.shutdown();
            try {
                long j = this.a;
                TimeUnit timeUnit = TimeUnit.MILLISECONDS;
                if (!executorServiceNewSingleThreadExecutor.awaitTermination(j, timeUnit)) {
                    executorServiceNewSingleThreadExecutor.shutdownNow();
                }
                futureSubmit.get(0L, timeUnit);
            } catch (TimeoutException unused) {
                lea.this.a(new p0g(this.a, TimeUnit.MILLISECONDS));
            } catch (Exception e) {
                lea.this.a(e);
            }
        }
    }

    public class b implements Runnable {
        public b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            lea.this.b();
        }
    }

    public lea(Object obj, xzf xzfVar, rud rudVar, j04 j04Var) {
        this.a = obj;
        this.b = rudVar;
        this.c = j04Var;
        this.d = xzfVar;
    }

    private void runAfters() {
        Iterator<Method> it = this.d.b().iterator();
        while (it.hasNext()) {
            try {
                it.next().invoke(this.a, null);
            } catch (InvocationTargetException e) {
                a(e.getTargetException());
            } catch (Throwable th) {
                a(th);
            }
        }
    }

    private void runBefores() throws ee5 {
        try {
            try {
                Iterator<Method> it = this.d.c().iterator();
                while (it.hasNext()) {
                    it.next().invoke(this.a, null);
                }
            } catch (InvocationTargetException e) {
                throw e.getTargetException();
            }
        } catch (b90 unused) {
            throw new ee5();
        } catch (Throwable th) {
            a(th);
            throw new ee5();
        }
    }

    private void runWithTimeout(long j) {
        runBeforesThenTestThenAfters(new a(j));
    }

    public void a(Throwable th) {
        this.b.fireTestFailure(new he5(this.c, th));
    }

    public void b() {
        try {
            this.d.invoke(this.a);
            if (this.d.a()) {
                a(new AssertionError("Expected exception: " + this.d.d().getName()));
            }
        } catch (InvocationTargetException e) {
            Throwable targetException = e.getTargetException();
            if (targetException instanceof b90) {
                return;
            }
            if (!this.d.a()) {
                a(targetException);
                return;
            }
            if (this.d.e(targetException)) {
                a(new Exception("Unexpected exception, expected<" + this.d.d().getName() + "> but was<" + targetException.getClass().getName() + ">", targetException));
            }
        } catch (Throwable th) {
            a(th);
        }
    }

    public void run() {
        if (this.d.isIgnored()) {
            this.b.fireTestIgnored(this.c);
            return;
        }
        this.b.fireTestStarted(this.c);
        try {
            long timeout = this.d.getTimeout();
            if (timeout > 0) {
                runWithTimeout(timeout);
            } else {
                runTest();
            }
        } finally {
            this.b.fireTestFinished(this.c);
        }
    }

    public void runBeforesThenTestThenAfters(Runnable runnable) {
        try {
            try {
                runBefores();
                runnable.run();
            } catch (ee5 unused) {
            } catch (Exception unused2) {
                throw new RuntimeException("test should never throw an exception to this level");
            }
            runAfters();
        } catch (Throwable th) {
            runAfters();
            throw th;
        }
    }

    public void runTest() {
        runBeforesThenTestThenAfters(new b());
    }
}
