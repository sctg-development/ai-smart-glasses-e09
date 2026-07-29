package defpackage;

import java.util.concurrent.Callable;
import java.util.concurrent.Executors;
import java.util.concurrent.RunnableFuture;

/* JADX INFO: loaded from: classes5.dex */
@d17
@kp4
public class rsg<V> extends na6.a<V> implements RunnableFuture<V> {

    @tv1
    public volatile wz7<?> F;

    public final class a extends wz7<lx8<V>> {
        public final g90<V> d;

        public a(g90<V> callable) {
            this.d = (g90) bqc.checkNotNull(callable);
        }

        @Override // defpackage.wz7
        public void a(Throwable error) {
            rsg.this.setException(error);
        }

        @Override // defpackage.wz7
        public final boolean d() {
            return rsg.this.isDone();
        }

        @Override // defpackage.wz7
        public String f() {
            return this.d.toString();
        }

        @Override // defpackage.wz7
        /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
        public void b(lx8<V> result) {
            rsg.this.setFuture(result);
        }

        @Override // defpackage.wz7
        /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
        public lx8<V> e() throws Exception {
            return (lx8) bqc.checkNotNull(this.d.call(), "AsyncCallable.call returned null instead of a Future. Did you mean to return immediateFuture(null)? %s", this.d);
        }
    }

    public final class b extends wz7<V> {
        public final Callable<V> d;

        public b(Callable<V> callable) {
            this.d = (Callable) bqc.checkNotNull(callable);
        }

        @Override // defpackage.wz7
        public void a(Throwable error) {
            rsg.this.setException(error);
        }

        @Override // defpackage.wz7
        public void b(@hzb V result) {
            rsg.this.set(result);
        }

        @Override // defpackage.wz7
        public final boolean d() {
            return rsg.this.isDone();
        }

        @Override // defpackage.wz7
        @hzb
        public V e() throws Exception {
            return this.d.call();
        }

        @Override // defpackage.wz7
        public String f() {
            return this.d.toString();
        }
    }

    public rsg(Callable<V> callable) {
        this.F = new b(callable);
    }

    public static <V> rsg<V> p(g90<V> callable) {
        return new rsg<>(callable);
    }

    public static <V> rsg<V> q(Runnable runnable, @hzb V result) {
        return new rsg<>(Executors.callable(runnable, result));
    }

    public static <V> rsg<V> r(Callable<V> callable) {
        return new rsg<>(callable);
    }

    @Override // defpackage.q1
    public void k() {
        wz7<?> wz7Var;
        super.k();
        if (o() && (wz7Var = this.F) != null) {
            wz7Var.c();
        }
        this.F = null;
    }

    @Override // defpackage.q1
    @tv1
    public String n() {
        wz7<?> wz7Var = this.F;
        if (wz7Var == null) {
            return super.n();
        }
        return "task=[" + wz7Var + "]";
    }

    @Override // java.util.concurrent.RunnableFuture, java.lang.Runnable
    public void run() {
        wz7<?> wz7Var = this.F;
        if (wz7Var != null) {
            wz7Var.run();
        }
        this.F = null;
    }

    public rsg(g90<V> callable) {
        this.F = new a(callable);
    }
}
