package defpackage;

import android.os.Binder;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.Process;
import android.util.Log;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.Callable;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.FutureTask;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes3.dex */
public abstract class oga<Params, Progress, Result> {
    public static final int C = 128;
    public static final int F = 1;
    public static final ThreadFactory H;
    public static final BlockingQueue<Runnable> L;
    public static final Executor M;
    public static final int N = 1;
    public static final int Q = 2;
    public static f X = null;
    public static volatile Executor Y = null;
    public static final String f = "AsyncTask";
    public static final int m = 5;
    public final h<Params, Result> a;
    public final FutureTask<Result> b;
    public volatile g c = g.PENDING;
    public final AtomicBoolean d = new AtomicBoolean();
    public final AtomicBoolean e = new AtomicBoolean();

    public static class a implements ThreadFactory {
        public final AtomicInteger a = new AtomicInteger(1);

        @Override // java.util.concurrent.ThreadFactory
        public Thread newThread(Runnable runnable) {
            return new Thread(runnable, "ModernAsyncTask #" + this.a.getAndIncrement());
        }
    }

    public class b extends h<Params, Result> {
        public b() {
        }

        /* JADX WARN: Type inference fix 'apply assigned field type' failed
        java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
        	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
        	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
        	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
         */
        @Override // java.util.concurrent.Callable
        public Result call() throws Exception {
            oga.this.e.set(true);
            Result result = null;
            try {
                Process.setThreadPriority(10);
                result = (Result) oga.this.a(this.a);
                Binder.flushPendingCommands();
                oga.this.h(result);
                return result;
            } catch (Throwable th) {
                try {
                    oga.this.d.set(true);
                    throw th;
                } catch (Throwable th2) {
                    oga.this.h(result);
                    throw th2;
                }
            }
        }
    }

    public class c extends FutureTask<Result> {
        public c(Callable callable) {
            super(callable);
        }

        @Override // java.util.concurrent.FutureTask
        public void done() {
            try {
                oga.this.i(get());
            } catch (InterruptedException e) {
                Log.w(oga.f, e);
            } catch (CancellationException unused) {
                oga.this.i(null);
            } catch (ExecutionException e2) {
                throw new RuntimeException("An error occurred while executing doInBackground()", e2.getCause());
            } catch (Throwable th) {
                throw new RuntimeException("An error occurred while executing doInBackground()", th);
            }
        }
    }

    public static /* synthetic */ class d {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[g.values().length];
            a = iArr;
            try {
                iArr[g.RUNNING.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[g.FINISHED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    public static class e<Data> {
        public final oga a;
        public final Data[] b;

        public e(oga ogaVar, Data... dataArr) {
            this.a = ogaVar;
            this.b = dataArr;
        }
    }

    public static class f extends Handler {
        public f() {
            super(Looper.getMainLooper());
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference fix 'apply assigned field type' failed
        java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
        	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
        	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
        	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
         */
        @Override // android.os.Handler
        public void handleMessage(Message message) {
            e eVar = (e) message.obj;
            int i = message.what;
            if (i == 1) {
                eVar.a.b(eVar.b[0]);
            } else {
                if (i != 2) {
                    return;
                }
                eVar.a.g(eVar.b);
            }
        }
    }

    public enum g {
        PENDING,
        RUNNING,
        FINISHED
    }

    public static abstract class h<Params, Result> implements Callable<Result> {
        public Params[] a;
    }

    static {
        a aVar = new a();
        H = aVar;
        LinkedBlockingQueue linkedBlockingQueue = new LinkedBlockingQueue(10);
        L = linkedBlockingQueue;
        ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(5, 128, 1L, TimeUnit.SECONDS, linkedBlockingQueue, aVar);
        M = threadPoolExecutor;
        Y = threadPoolExecutor;
    }

    public oga() {
        b bVar = new b();
        this.a = bVar;
        this.b = new c(bVar);
    }

    private static Handler getHandler() {
        f fVar;
        synchronized (oga.class) {
            try {
                if (X == null) {
                    X = new f();
                }
                fVar = X;
            } catch (Throwable th) {
                throw th;
            }
        }
        return fVar;
    }

    @fpd({fpd.a.LIBRARY_GROUP})
    public static void setDefaultExecutor(Executor executor) {
        Y = executor;
    }

    public abstract Result a(Params... paramsArr);

    public void b(Result result) {
        if (isCancelled()) {
            d(result);
        } else {
            e(result);
        }
        this.c = g.FINISHED;
    }

    public void c() {
    }

    public final boolean cancel(boolean z) {
        this.d.set(true);
        return this.b.cancel(z);
    }

    public void d(Result result) {
        c();
    }

    public void e(Result result) {
    }

    public final oga<Params, Progress, Result> execute(Params... paramsArr) {
        return executeOnExecutor(Y, paramsArr);
    }

    public final oga<Params, Progress, Result> executeOnExecutor(Executor executor, Params... paramsArr) {
        if (this.c == g.PENDING) {
            this.c = g.RUNNING;
            f();
            this.a.a = paramsArr;
            executor.execute(this.b);
            return this;
        }
        int i = d.a[this.c.ordinal()];
        if (i == 1) {
            throw new IllegalStateException("Cannot execute task: the task is already running.");
        }
        if (i != 2) {
            throw new IllegalStateException("We should never reach this state");
        }
        throw new IllegalStateException("Cannot execute task: the task has already been executed (a task can be executed only once)");
    }

    public void f() {
    }

    public void g(Progress... progressArr) {
    }

    public final Result get() throws ExecutionException, InterruptedException {
        return this.b.get();
    }

    public final g getStatus() {
        return this.c;
    }

    public Result h(Result result) {
        getHandler().obtainMessage(1, new e(this, result)).sendToTarget();
        return result;
    }

    public void i(Result result) {
        if (this.e.get()) {
            return;
        }
        h(result);
    }

    public final boolean isCancelled() {
        return this.d.get();
    }

    public final void j(Progress... progressArr) {
        if (isCancelled()) {
            return;
        }
        getHandler().obtainMessage(2, new e(this, progressArr)).sendToTarget();
    }

    public static void execute(Runnable runnable) {
        Y.execute(runnable);
    }

    public final Result get(long j, TimeUnit timeUnit) throws ExecutionException, InterruptedException, TimeoutException {
        return this.b.get(j, timeUnit);
    }
}
