package defpackage;

import java.util.Objects;
import java.util.concurrent.Callable;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes5.dex */
@i48
@kp4
public final class h05 {
    public final AtomicReference<lx8<Void>> a = new AtomicReference<>(np6.immediateVoidFuture());

    @jm8
    public e b = new e(null);

    /* JADX INFO: Add missing generic type declarations: [T] */
    public class a<T> implements g90<T> {
        public final /* synthetic */ Callable a;
        public final /* synthetic */ h05 b;

        public a(final h05 this$0, final Callable val$callable) {
            this.a = val$callable;
            this.b = this$0;
        }

        @Override // defpackage.g90
        public lx8<T> call() throws Exception {
            return np6.immediateFuture(this.a.call());
        }

        public String toString() {
            return this.a.toString();
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    public class b<T> implements g90<T> {
        public final /* synthetic */ d a;
        public final /* synthetic */ g90 b;
        public final /* synthetic */ h05 c;

        public b(final h05 this$0, final d val$taskExecutor, final g90 val$callable) {
            this.a = val$taskExecutor;
            this.b = val$callable;
            this.c = this$0;
        }

        @Override // defpackage.g90
        public lx8<T> call() throws Exception {
            return !this.a.trySetStarted() ? np6.immediateCancelledFuture() : this.b.call();
        }

        public String toString() {
            return this.b.toString();
        }
    }

    public enum c {
        NOT_RUN,
        CANCELLED,
        STARTED
    }

    public static final class d extends AtomicReference<c> implements Executor, Runnable {

        @tv1
        public h05 a;

        @tv1
        public Executor b;

        @tv1
        public Runnable c;

        @tv1
        @jm8
        public Thread d;

        public /* synthetic */ d(Executor executor, h05 h05Var, a aVar) {
            this(executor, h05Var);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public boolean trySetCancelled() {
            return compareAndSet(c.NOT_RUN, c.CANCELLED);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public boolean trySetStarted() {
            return compareAndSet(c.NOT_RUN, c.STARTED);
        }

        @Override // java.util.concurrent.Executor
        public void execute(Runnable task) {
            if (get() == c.CANCELLED) {
                this.b = null;
                this.a = null;
                return;
            }
            this.d = Thread.currentThread();
            try {
                h05 h05Var = this.a;
                Objects.requireNonNull(h05Var);
                e eVar = h05Var.b;
                if (eVar.a == this.d) {
                    this.a = null;
                    bqc.checkState(eVar.b == null);
                    eVar.b = task;
                    Executor executor = this.b;
                    Objects.requireNonNull(executor);
                    eVar.c = executor;
                    this.b = null;
                } else {
                    Executor executor2 = this.b;
                    Objects.requireNonNull(executor2);
                    this.b = null;
                    this.c = task;
                    executor2.execute(this);
                }
            } finally {
                this.d = null;
            }
        }

        @Override // java.lang.Runnable
        public void run() {
            Executor executor;
            Thread threadCurrentThread = Thread.currentThread();
            a aVar = null;
            if (threadCurrentThread != this.d) {
                Runnable runnable = this.c;
                Objects.requireNonNull(runnable);
                this.c = null;
                runnable.run();
                return;
            }
            e eVar = new e(aVar);
            eVar.a = threadCurrentThread;
            h05 h05Var = this.a;
            Objects.requireNonNull(h05Var);
            h05Var.b = eVar;
            this.a = null;
            try {
                Runnable runnable2 = this.c;
                Objects.requireNonNull(runnable2);
                this.c = null;
                runnable2.run();
                while (true) {
                    Runnable runnable3 = eVar.b;
                    if (runnable3 == null || (executor = eVar.c) == null) {
                        break;
                    }
                    eVar.b = null;
                    eVar.c = null;
                    executor.execute(runnable3);
                }
                eVar.a = null;
            } catch (Throwable th) {
                eVar.a = null;
                throw th;
            }
        }

        private d(Executor delegate, h05 sequencer) {
            super(c.NOT_RUN);
            this.b = delegate;
            this.a = sequencer;
        }
    }

    public static final class e {

        @tv1
        @jm8
        public Thread a;

        @tv1
        public Runnable b;

        @tv1
        public Executor c;

        private e() {
        }

        public /* synthetic */ e(a aVar) {
            this();
        }
    }

    private h05() {
    }

    public static h05 create() {
        return new h05();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$submitAsync$0(rsg rsgVar, xne xneVar, lx8 lx8Var, lx8 lx8Var2, d dVar) {
        if (rsgVar.isDone()) {
            xneVar.setFuture(lx8Var);
        } else if (lx8Var2.isCancelled() && dVar.trySetCancelled()) {
            rsgVar.cancel(false);
        }
    }

    public <T> lx8<T> submit(Callable<T> callable, Executor executor) {
        bqc.checkNotNull(callable);
        bqc.checkNotNull(executor);
        return submitAsync(new a(this, callable), executor);
    }

    public <T> lx8<T> submitAsync(g90<T> callable, Executor executor) {
        bqc.checkNotNull(callable);
        bqc.checkNotNull(executor);
        final d dVar = new d(executor, this, null);
        b bVar = new b(this, dVar, callable);
        final xne xneVarCreate = xne.create();
        final lx8<Void> andSet = this.a.getAndSet(xneVarCreate);
        final rsg rsgVarP = rsg.p(bVar);
        andSet.addListener(rsgVarP, dVar);
        final lx8<T> lx8VarNonCancellationPropagating = np6.nonCancellationPropagating(rsgVarP);
        Runnable runnable = new Runnable() { // from class: g05
            @Override // java.lang.Runnable
            public final void run() {
                h05.lambda$submitAsync$0(rsgVarP, xneVarCreate, andSet, lx8VarNonCancellationPropagating, dVar);
            }
        };
        lx8VarNonCancellationPropagating.addListener(runnable, sia.directExecutor());
        rsgVarP.addListener(runnable, sia.directExecutor());
        return lx8VarNonCancellationPropagating;
    }
}
