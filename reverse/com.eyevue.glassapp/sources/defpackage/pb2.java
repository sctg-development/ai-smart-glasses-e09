package defpackage;

import java.util.concurrent.Callable;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.RejectedExecutionException;

/* JADX INFO: loaded from: classes5.dex */
@d17
@kp4
public final class pb2<V> extends ui<Object, V> {

    @tv1
    @jm8
    public pb2<V>.c<?> Z;

    public final class a extends pb2<V>.c<lx8<V>> {
        public final g90<V> f;

        public a(g90<V> callable, Executor listenerExecutor) {
            super(listenerExecutor);
            this.f = (g90) bqc.checkNotNull(callable);
        }

        @Override // defpackage.wz7
        public String f() {
            return this.f.toString();
        }

        @Override // defpackage.wz7
        /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
        public lx8<V> e() throws Exception {
            return (lx8) bqc.checkNotNull(this.f.call(), "AsyncCallable.call returned null instead of a Future. Did you mean to return immediateFuture(null)? %s", this.f);
        }

        @Override // pb2.c
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public void h(lx8<V> value) {
            pb2.this.setFuture(value);
        }
    }

    public final class b extends pb2<V>.c<V> {
        public final Callable<V> f;

        public b(Callable<V> callable, Executor listenerExecutor) {
            super(listenerExecutor);
            this.f = (Callable) bqc.checkNotNull(callable);
        }

        @Override // defpackage.wz7
        @hzb
        public V e() throws Exception {
            return this.f.call();
        }

        @Override // defpackage.wz7
        public String f() {
            return this.f.toString();
        }

        @Override // pb2.c
        public void h(@hzb V value) {
            pb2.this.set(value);
        }
    }

    public abstract class c<T> extends wz7<T> {
        public final Executor d;

        public c(Executor listenerExecutor) {
            this.d = (Executor) bqc.checkNotNull(listenerExecutor);
        }

        @Override // defpackage.wz7
        public final void a(Throwable error) {
            pb2.this.Z = null;
            if (error instanceof ExecutionException) {
                pb2.this.setException(((ExecutionException) error).getCause());
            } else if (error instanceof CancellationException) {
                pb2.this.cancel(false);
            } else {
                pb2.this.setException(error);
            }
        }

        @Override // defpackage.wz7
        public final void b(@hzb T result) {
            pb2.this.Z = null;
            h(result);
        }

        @Override // defpackage.wz7
        public final boolean d() {
            return pb2.this.isDone();
        }

        public final void g() {
            try {
                this.d.execute(this);
            } catch (RejectedExecutionException e) {
                pb2.this.setException(e);
            }
        }

        public abstract void h(@hzb T value);
    }

    public pb2(gk7<? extends lx8<?>> futures, boolean allMustSucceed, Executor listenerExecutor, g90<V> callable) {
        super(futures, allMustSucceed, false);
        this.Z = new a(callable, listenerExecutor);
        A();
    }

    @Override // defpackage.ui
    public void B(ui.a reason) {
        super.B(reason);
        if (reason == ui.a.OUTPUT_FUTURE_DONE) {
            this.Z = null;
        }
    }

    @Override // defpackage.q1
    public void l() {
        pb2<V>.c<?> cVar = this.Z;
        if (cVar != null) {
            cVar.c();
        }
    }

    @Override // defpackage.ui
    public void y(int index, @tv1 Object returnValue) {
    }

    @Override // defpackage.ui
    public void z() {
        pb2<V>.c<?> cVar = this.Z;
        if (cVar != null) {
            cVar.g();
        }
    }

    public pb2(gk7<? extends lx8<?>> futures, boolean allMustSucceed, Executor listenerExecutor, Callable<V> callable) {
        super(futures, allMustSucceed, false);
        this.Z = new b(callable, listenerExecutor);
        A();
    }
}
