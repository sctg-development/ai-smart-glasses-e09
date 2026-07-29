package defpackage;

import java.util.concurrent.Callable;

/* JADX INFO: loaded from: classes6.dex */
public final class svd {
    public static volatile im6<Callable<e6e>, e6e> a;
    public static volatile im6<e6e, e6e> b;

    private svd() {
        throw new AssertionError("No instances.");
    }

    public static <T, R> R a(im6<T, R> f, T t) {
        try {
            return f.apply(t);
        } catch (Throwable th) {
            throw fz4.propagate(th);
        }
    }

    public static e6e b(im6<Callable<e6e>, e6e> f, Callable<e6e> s) {
        e6e e6eVar = (e6e) a(f, s);
        if (e6eVar != null) {
            return e6eVar;
        }
        throw new NullPointerException("Scheduler Callable returned null");
    }

    public static e6e c(Callable<e6e> s) {
        try {
            e6e e6eVarCall = s.call();
            if (e6eVarCall != null) {
                return e6eVarCall;
            }
            throw new NullPointerException("Scheduler Callable returned null");
        } catch (Throwable th) {
            throw fz4.propagate(th);
        }
    }

    public static im6<Callable<e6e>, e6e> getInitMainThreadSchedulerHandler() {
        return a;
    }

    public static im6<e6e, e6e> getOnMainThreadSchedulerHandler() {
        return b;
    }

    public static e6e initMainThreadScheduler(Callable<e6e> scheduler) {
        if (scheduler == null) {
            throw new NullPointerException("scheduler == null");
        }
        im6<Callable<e6e>, e6e> im6Var = a;
        return im6Var == null ? c(scheduler) : b(im6Var, scheduler);
    }

    public static e6e onMainThreadScheduler(e6e scheduler) {
        if (scheduler == null) {
            throw new NullPointerException("scheduler == null");
        }
        im6<e6e, e6e> im6Var = b;
        return im6Var == null ? scheduler : (e6e) a(im6Var, scheduler);
    }

    public static void reset() {
        setInitMainThreadSchedulerHandler(null);
        setMainThreadSchedulerHandler(null);
    }

    public static void setInitMainThreadSchedulerHandler(im6<Callable<e6e>, e6e> handler) {
        a = handler;
    }

    public static void setMainThreadSchedulerHandler(im6<e6e, e6e> handler) {
        b = handler;
    }
}
