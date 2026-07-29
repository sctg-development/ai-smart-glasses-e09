package defpackage;

import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes5.dex */
@d17
@kp4
public abstract class n5<I, O, F, T> extends na6.a<O> implements Runnable {

    @tv1
    @jm8
    public lx8<? extends I> F;

    @tv1
    @jm8
    public F H;

    public static final class a<I, O> extends n5<I, O, q90<? super I, ? extends O>, lx8<? extends O>> {
        public a(lx8<? extends I> inputFuture, q90<? super I, ? extends O> function) {
            super(inputFuture, function);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // defpackage.n5
        /* JADX INFO: renamed from: t, reason: merged with bridge method [inline-methods] */
        public lx8<? extends O> r(q90<? super I, ? extends O> function, @hzb I input) throws Exception {
            lx8<? extends O> lx8VarApply = function.apply(input);
            bqc.checkNotNull(lx8VarApply, "AsyncFunction.apply returned null instead of a Future. Did you mean to return immediateFuture(null)? %s", function);
            return lx8VarApply;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // defpackage.n5
        /* JADX INFO: renamed from: u, reason: merged with bridge method [inline-methods] */
        public void s(lx8<? extends O> result) {
            setFuture(result);
        }
    }

    public static final class b<I, O> extends n5<I, O, bn6<? super I, ? extends O>, O> {
        public b(lx8<? extends I> inputFuture, bn6<? super I, ? extends O> function) {
            super(inputFuture, function);
        }

        @Override // defpackage.n5
        public void s(@hzb O result) {
            set(result);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // defpackage.n5
        @hzb
        /* JADX INFO: renamed from: t, reason: merged with bridge method [inline-methods] */
        public O r(bn6<? super I, ? extends O> function, @hzb I input) {
            return function.apply(input);
        }
    }

    public n5(lx8<? extends I> lx8Var, F f) {
        this.F = (lx8) bqc.checkNotNull(lx8Var);
        this.H = (F) bqc.checkNotNull(f);
    }

    public static <I, O> lx8<O> p(lx8<I> input, bn6<? super I, ? extends O> function, Executor executor) {
        bqc.checkNotNull(function);
        b bVar = new b(input, function);
        input.addListener(bVar, sia.d(executor, bVar));
        return bVar;
    }

    public static <I, O> lx8<O> q(lx8<I> input, q90<? super I, ? extends O> function, Executor executor) {
        bqc.checkNotNull(executor);
        a aVar = new a(input, function);
        input.addListener(aVar, sia.d(executor, aVar));
        return aVar;
    }

    @Override // defpackage.q1
    public final void k() {
        m(this.F);
        this.F = null;
        this.H = null;
    }

    @Override // defpackage.q1
    @tv1
    public String n() {
        String str;
        lx8<? extends I> lx8Var = this.F;
        F f = this.H;
        String strN = super.n();
        if (lx8Var != null) {
            str = "inputFuture=[" + lx8Var + "], ";
        } else {
            str = "";
        }
        if (f != null) {
            return str + "function=[" + f + "]";
        }
        if (strN == null) {
            return null;
        }
        return str + strN;
    }

    @de6
    @hzb
    public abstract T r(F function, @hzb I result) throws Exception;

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.lang.Runnable
    public final void run() {
        lx8<? extends I> lx8Var = this.F;
        F f = this.H;
        if ((isCancelled() | (lx8Var == null)) || (f == null)) {
            return;
        }
        this.F = null;
        if (lx8Var.isCancelled()) {
            setFuture(lx8Var);
            return;
        }
        try {
            try {
                Object objR = r(f, np6.getDone(lx8Var));
                this.H = null;
                s(objR);
            } catch (Throwable th) {
                try {
                    sfc.b(th);
                    setException(th);
                } finally {
                    this.H = null;
                }
            }
        } catch (Error e) {
            setException(e);
        } catch (CancellationException unused) {
            cancel(false);
        } catch (ExecutionException e2) {
            setException(e2.getCause());
        } catch (Exception e3) {
            setException(e3);
        }
    }

    @de6
    public abstract void s(@hzb T result);
}
