package defpackage;

import java.util.concurrent.Callable;

/* JADX INFO: loaded from: classes6.dex */
public final class tvd {
    public static volatile fm6<Callable<d6e>, d6e> a;
    public static volatile fm6<d6e, d6e> b;

    private tvd() {
        throw new AssertionError("No instances.");
    }

    public static <T, R> R a(fm6<T, R> fm6Var, T t) {
        try {
            return fm6Var.apply(t);
        } catch (Throwable th) {
            throw ez4.propagate(th);
        }
    }

    public static d6e b(fm6<Callable<d6e>, d6e> fm6Var, Callable<d6e> callable) {
        d6e d6eVar = (d6e) a(fm6Var, callable);
        if (d6eVar != null) {
            return d6eVar;
        }
        throw new NullPointerException("Scheduler Callable returned null");
    }

    public static d6e c(Callable<d6e> callable) {
        try {
            d6e d6eVarCall = callable.call();
            if (d6eVarCall != null) {
                return d6eVarCall;
            }
            throw new NullPointerException("Scheduler Callable returned null");
        } catch (Throwable th) {
            throw ez4.propagate(th);
        }
    }

    public static fm6<Callable<d6e>, d6e> getInitMainThreadSchedulerHandler() {
        return a;
    }

    public static fm6<d6e, d6e> getOnMainThreadSchedulerHandler() {
        return b;
    }

    public static d6e initMainThreadScheduler(Callable<d6e> callable) {
        if (callable == null) {
            throw new NullPointerException("scheduler == null");
        }
        fm6<Callable<d6e>, d6e> fm6Var = a;
        return fm6Var == null ? c(callable) : b(fm6Var, callable);
    }

    public static d6e onMainThreadScheduler(d6e d6eVar) {
        if (d6eVar == null) {
            throw new NullPointerException("scheduler == null");
        }
        fm6<d6e, d6e> fm6Var = b;
        return fm6Var == null ? d6eVar : (d6e) a(fm6Var, d6eVar);
    }

    public static void reset() {
        setInitMainThreadSchedulerHandler(null);
        setMainThreadSchedulerHandler(null);
    }

    public static void setInitMainThreadSchedulerHandler(fm6<Callable<d6e>, d6e> fm6Var) {
        a = fm6Var;
    }

    public static void setMainThreadSchedulerHandler(fm6<d6e, d6e> fm6Var) {
        b = fm6Var;
    }
}
