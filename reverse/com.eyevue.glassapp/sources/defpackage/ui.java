package defpackage;

import java.util.Objects;
import java.util.Set;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Future;
import java.util.logging.Level;

/* JADX INFO: loaded from: classes5.dex */
@d17
@kp4
public abstract class ui<InputT, OutputT> extends vi<OutputT> {
    public static final uo8 Y = new uo8(ui.class);

    @tv1
    @jm8
    public gk7<? extends lx8<? extends InputT>> N;
    public final boolean Q;
    public final boolean X;

    public enum a {
        OUTPUT_FUTURE_DONE,
        ALL_INPUT_FUTURES_PROCESSED
    }

    public ui(gk7<? extends lx8<? extends InputT>> futures, boolean allMustSucceed, boolean collectsValues) {
        super(futures.size());
        this.N = (gk7) bqc.checkNotNull(futures);
        this.Q = allMustSucceed;
        this.X = collectsValues;
    }

    private static boolean addCausalChain(Set<Throwable> seen, Throwable param) {
        while (param != null) {
            if (!seen.add(param)) {
                return false;
            }
            param = param.getCause();
        }
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void collectValueFromNonCancelledFuture(int index, Future<? extends InputT> future) {
        try {
            y(index, o1h.getUninterruptibly(future));
        } catch (ExecutionException e) {
            handleException(e.getCause());
        } catch (Throwable th) {
            handleException(th);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: decrementCountAndMaybeComplete, reason: merged with bridge method [inline-methods] */
    public void lambda$init$1(@tv1 gk7<? extends Future<? extends InputT>> futuresIfNeedToCollectAtCompletion) {
        int iU = u();
        bqc.checkState(iU >= 0, "Less than 0 remaining futures");
        if (iU == 0) {
            processCompleted(futuresIfNeedToCollectAtCompletion);
        }
    }

    private void handleException(Throwable throwable) {
        bqc.checkNotNull(throwable);
        if (this.Q && !setException(throwable) && addCausalChain(v(), throwable)) {
            log(throwable);
        } else if (throwable instanceof Error) {
            log(throwable);
        }
    }

    private static void log(Throwable throwable) {
        Y.a().log(Level.SEVERE, throwable instanceof Error ? "Input Future failed with Error" : "Got more than one input Future failure. Logging failures after the first", throwable);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: processAllMustSucceedDoneFuture, reason: merged with bridge method [inline-methods] */
    public void lambda$init$0(int index, lx8<? extends InputT> future) {
        try {
            if (future.isCancelled()) {
                this.N = null;
                cancel(false);
            } else {
                collectValueFromNonCancelledFuture(index, future);
            }
        } finally {
            lambda$init$1(null);
        }
    }

    private void processCompleted(@tv1 gk7<? extends Future<? extends InputT>> futuresIfNeedToCollectAtCompletion) {
        if (futuresIfNeedToCollectAtCompletion != null) {
            i3h<? extends Future<? extends InputT>> it = futuresIfNeedToCollectAtCompletion.iterator();
            int i = 0;
            while (it.hasNext()) {
                Future<? extends InputT> next = it.next();
                if (!next.isCancelled()) {
                    collectValueFromNonCancelledFuture(i, next);
                }
                i++;
            }
        }
        t();
        z();
        B(a.ALL_INPUT_FUTURES_PROCESSED);
    }

    public final void A() {
        Objects.requireNonNull(this.N);
        if (this.N.isEmpty()) {
            z();
            return;
        }
        if (!this.Q) {
            final gk7<? extends lx8<? extends InputT>> gk7Var = this.X ? this.N : null;
            Runnable runnable = new Runnable() { // from class: ti
                @Override // java.lang.Runnable
                public final void run() {
                    this.a.lambda$init$1(gk7Var);
                }
            };
            i3h<? extends lx8<? extends InputT>> it = this.N.iterator();
            while (it.hasNext()) {
                lx8<? extends InputT> next = it.next();
                if (next.isDone()) {
                    lambda$init$1(gk7Var);
                } else {
                    next.addListener(runnable, sia.directExecutor());
                }
            }
            return;
        }
        i3h<? extends lx8<? extends InputT>> it2 = this.N.iterator();
        final int i = 0;
        while (it2.hasNext()) {
            final lx8<? extends InputT> next2 = it2.next();
            int i2 = i + 1;
            if (next2.isDone()) {
                lambda$init$0(i, next2);
            } else {
                next2.addListener(new Runnable() { // from class: si
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.a.lambda$init$0(i, next2);
                    }
                }, sia.directExecutor());
            }
            i = i2;
        }
    }

    @atb
    @de6
    public void B(a reason) {
        bqc.checkNotNull(reason);
        this.N = null;
    }

    @Override // defpackage.q1
    public final void k() {
        super.k();
        gk7<? extends lx8<? extends InputT>> gk7Var = this.N;
        B(a.OUTPUT_FUTURE_DONE);
        if (isCancelled() && (gk7Var != null)) {
            boolean zO = o();
            i3h<? extends lx8<? extends InputT>> it = gk7Var.iterator();
            while (it.hasNext()) {
                it.next().cancel(zO);
            }
        }
    }

    @Override // defpackage.q1
    @tv1
    public final String n() {
        gk7<? extends lx8<? extends InputT>> gk7Var = this.N;
        if (gk7Var == null) {
            return super.n();
        }
        return "futures=" + gk7Var;
    }

    @Override // defpackage.vi
    public final void s(Set<Throwable> seen) {
        bqc.checkNotNull(seen);
        if (isCancelled()) {
            return;
        }
        Throwable thA = a();
        Objects.requireNonNull(thA);
        addCausalChain(seen, thA);
    }

    public abstract void y(int index, @hzb InputT returnValue);

    public abstract void z();
}
