package defpackage;

import java.lang.Throwable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes5.dex */
@d17
@kp4
public abstract class o0<V, X extends Throwable, F, T> extends na6.a<V> implements Runnable {

    @tv1
    @jm8
    public lx8<? extends V> F;

    @tv1
    @jm8
    public Class<X> H;

    @tv1
    @jm8
    public F L;

    public static final class a<V, X extends Throwable> extends o0<V, X, q90<? super X, ? extends V>, lx8<? extends V>> {
        public a(lx8<? extends V> input, Class<X> exceptionType, q90<? super X, ? extends V> fallback) {
            super(input, exceptionType, fallback);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // defpackage.o0
        /* JADX INFO: renamed from: t, reason: merged with bridge method [inline-methods] */
        public lx8<? extends V> r(q90<? super X, ? extends V> fallback, X cause) throws Exception {
            lx8<? extends V> lx8VarApply = fallback.apply(cause);
            bqc.checkNotNull(lx8VarApply, "AsyncFunction.apply returned null instead of a Future. Did you mean to return immediateFuture(null)? %s", fallback);
            return lx8VarApply;
        }

        @Override // defpackage.o0
        /* JADX INFO: renamed from: u, reason: merged with bridge method [inline-methods] */
        public void s(lx8<? extends V> result) {
            setFuture(result);
        }
    }

    public static final class b<V, X extends Throwable> extends o0<V, X, bn6<? super X, ? extends V>, V> {
        public b(lx8<? extends V> input, Class<X> exceptionType, bn6<? super X, ? extends V> fallback) {
            super(input, exceptionType, fallback);
        }

        @Override // defpackage.o0
        public void s(@hzb V result) {
            set(result);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // defpackage.o0
        @hzb
        /* JADX INFO: renamed from: t, reason: merged with bridge method [inline-methods] */
        public V r(bn6<? super X, ? extends V> fallback, X cause) throws Exception {
            return fallback.apply(cause);
        }
    }

    public o0(lx8<? extends V> lx8Var, Class<X> cls, F f) {
        this.F = (lx8) bqc.checkNotNull(lx8Var);
        this.H = (Class) bqc.checkNotNull(cls);
        this.L = (F) bqc.checkNotNull(f);
    }

    public static <V, X extends Throwable> lx8<V> p(lx8<? extends V> input, Class<X> exceptionType, bn6<? super X, ? extends V> fallback, Executor executor) {
        b bVar = new b(input, exceptionType, fallback);
        input.addListener(bVar, sia.d(executor, bVar));
        return bVar;
    }

    public static <X extends Throwable, V> lx8<V> q(lx8<? extends V> input, Class<X> exceptionType, q90<? super X, ? extends V> fallback, Executor executor) {
        a aVar = new a(input, exceptionType, fallback);
        input.addListener(aVar, sia.d(executor, aVar));
        return aVar;
    }

    @Override // defpackage.q1
    public final void k() {
        m(this.F);
        this.F = null;
        this.H = null;
        this.L = null;
    }

    @Override // defpackage.q1
    @tv1
    public String n() {
        String str;
        lx8<? extends V> lx8Var = this.F;
        Class<X> cls = this.H;
        F f = this.L;
        String strN = super.n();
        if (lx8Var != null) {
            str = "inputFuture=[" + lx8Var + "], ";
        } else {
            str = "";
        }
        if (cls == null || f == null) {
            if (strN == null) {
                return null;
            }
            return str + strN;
        }
        return str + "exceptionType=[" + cls + "], fallback=[" + f + "]";
    }

    @de6
    @hzb
    public abstract T r(F fallback, X throwable) throws Exception;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v4, types: [F, java.lang.Class<X extends java.lang.Throwable>] */
    @Override // java.lang.Runnable
    public final void run() {
        Object done;
        lx8<? extends V> lx8Var = this.F;
        Class<X> cls = this.H;
        F f = this.L;
        if (((f == null) || ((lx8Var == null) | (cls == null))) || isCancelled()) {
            return;
        }
        ?? r3 = (Class<X>) null;
        this.F = null;
        try {
            th = lx8Var instanceof zx7 ? ay7.tryInternalFastPathGetFailure((zx7) lx8Var) : null;
            done = th == null ? np6.getDone(lx8Var) : null;
        } catch (ExecutionException e) {
            Throwable cause = e.getCause();
            if (cause == null) {
                cause = new NullPointerException("Future type " + lx8Var.getClass() + " threw " + e.getClass() + " without a cause");
            }
            th = cause;
        } catch (Throwable th) {
            th = th;
        }
        if (th == null) {
            set(x1b.a(done));
            return;
        }
        if (!sfc.a(th, cls)) {
            setFuture(lx8Var);
            return;
        }
        try {
            Object objR = r(f, th);
            this.H = null;
            this.L = null;
            s(objR);
        } catch (Throwable th2) {
            try {
                sfc.b(th2);
                setException(th2);
            } finally {
                this.H = null;
                this.L = null;
            }
        }
    }

    @de6
    public abstract void s(@hzb T result);
}
