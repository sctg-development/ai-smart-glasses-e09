package defpackage;

import io.reactivex.Observable;
import java.util.concurrent.Callable;
import java.util.concurrent.ThreadFactory;

/* JADX INFO: loaded from: classes6.dex */
public final class exd {

    @g1b
    public static volatile su2<? super Throwable> a;

    @g1b
    public static volatile fm6<? super Runnable, ? extends Runnable> b;

    @g1b
    public static volatile fm6<? super Callable<d6e>, ? extends d6e> c;

    @g1b
    public static volatile fm6<? super Callable<d6e>, ? extends d6e> d;

    @g1b
    public static volatile fm6<? super Callable<d6e>, ? extends d6e> e;

    @g1b
    public static volatile fm6<? super Callable<d6e>, ? extends d6e> f;

    @g1b
    public static volatile fm6<? super d6e, ? extends d6e> g;

    @g1b
    public static volatile fm6<? super d6e, ? extends d6e> h;

    @g1b
    public static volatile fm6<? super d6e, ? extends d6e> i;

    @g1b
    public static volatile fm6<? super d6e, ? extends d6e> j;

    @g1b
    public static volatile fm6<? super ww5, ? extends ww5> k;

    @g1b
    public static volatile fm6<? super pr2, ? extends pr2> l;

    @g1b
    public static volatile fm6<? super Observable, ? extends Observable> m;

    @g1b
    public static volatile fm6<? super rr2, ? extends rr2> n;

    @g1b
    public static volatile fm6<? super gr9, ? extends gr9> o;

    @g1b
    public static volatile fm6<? super pxe, ? extends pxe> p;

    @g1b
    public static volatile fm6<? super ie2, ? extends ie2> q;

    @g1b
    public static volatile fm6<? super mxb, ? extends mxb> r;

    @g1b
    public static volatile fz0<? super ww5, ? super oof, ? extends oof> s;

    @g1b
    public static volatile fz0<? super gr9, ? super zv9, ? extends zv9> t;

    @g1b
    public static volatile fz0<? super Observable, ? super vgb, ? extends vgb> u;

    @g1b
    public static volatile fz0<? super pxe, ? super m1f, ? extends m1f> v;

    @g1b
    public static volatile fz0<? super ie2, ? super nh2, ? extends nh2> w;

    @g1b
    public static volatile l91 x;
    public static volatile boolean y;
    public static volatile boolean z;

    private exd() {
        throw new IllegalStateException("No instances!");
    }

    @hya
    public static <T, U, R> R a(@hya fz0<T, U, R> fz0Var, @hya T t2, @hya U u2) {
        try {
            return fz0Var.apply(t2, u2);
        } catch (Throwable th) {
            throw az4.wrapOrThrow(th);
        }
    }

    @hya
    public static <T, R> R b(@hya fm6<T, R> fm6Var, @hya T t2) {
        try {
            return fm6Var.apply(t2);
        } catch (Throwable th) {
            throw az4.wrapOrThrow(th);
        }
    }

    @hya
    public static d6e c(@hya fm6<? super Callable<d6e>, ? extends d6e> fm6Var, Callable<d6e> callable) {
        return (d6e) d3b.requireNonNull(b(fm6Var, callable), "Scheduler Callable result can't be null");
    }

    @hya
    public static d6e createComputationScheduler(@hya ThreadFactory threadFactory) {
        return new xo2((ThreadFactory) d3b.requireNonNull(threadFactory, "threadFactory is null"));
    }

    @hya
    public static d6e createIoScheduler(@hya ThreadFactory threadFactory) {
        return new h28((ThreadFactory) d3b.requireNonNull(threadFactory, "threadFactory is null"));
    }

    @hya
    public static d6e createNewThreadScheduler(@hya ThreadFactory threadFactory) {
        return new cwa((ThreadFactory) d3b.requireNonNull(threadFactory, "threadFactory is null"));
    }

    @hya
    public static d6e createSingleScheduler(@hya ThreadFactory threadFactory) {
        return new j2f((ThreadFactory) d3b.requireNonNull(threadFactory, "threadFactory is null"));
    }

    @hya
    public static d6e d(@hya Callable<d6e> callable) {
        try {
            return (d6e) d3b.requireNonNull(callable.call(), "Scheduler Callable result can't be null");
        } catch (Throwable th) {
            throw az4.wrapOrThrow(th);
        }
    }

    public static boolean e(Throwable th) {
        return (th instanceof slb) || (th instanceof rfa) || (th instanceof IllegalStateException) || (th instanceof NullPointerException) || (th instanceof IllegalArgumentException) || (th instanceof zm2);
    }

    public static void f(@hya Throwable th) {
        Thread threadCurrentThread = Thread.currentThread();
        threadCurrentThread.getUncaughtExceptionHandler().uncaughtException(threadCurrentThread, th);
    }

    public static void g() {
        y = false;
    }

    @g1b
    public static fm6<? super d6e, ? extends d6e> getComputationSchedulerHandler() {
        return g;
    }

    @g1b
    public static su2<? super Throwable> getErrorHandler() {
        return a;
    }

    @g1b
    public static fm6<? super Callable<d6e>, ? extends d6e> getInitComputationSchedulerHandler() {
        return c;
    }

    @g1b
    public static fm6<? super Callable<d6e>, ? extends d6e> getInitIoSchedulerHandler() {
        return e;
    }

    @g1b
    public static fm6<? super Callable<d6e>, ? extends d6e> getInitNewThreadSchedulerHandler() {
        return f;
    }

    @g1b
    public static fm6<? super Callable<d6e>, ? extends d6e> getInitSingleSchedulerHandler() {
        return d;
    }

    @g1b
    public static fm6<? super d6e, ? extends d6e> getIoSchedulerHandler() {
        return i;
    }

    @g1b
    public static fm6<? super d6e, ? extends d6e> getNewThreadSchedulerHandler() {
        return j;
    }

    @g1b
    public static l91 getOnBeforeBlocking() {
        return x;
    }

    @g1b
    public static fm6<? super ie2, ? extends ie2> getOnCompletableAssembly() {
        return q;
    }

    @g1b
    public static fz0<? super ie2, ? super nh2, ? extends nh2> getOnCompletableSubscribe() {
        return w;
    }

    @g1b
    public static fm6<? super pr2, ? extends pr2> getOnConnectableFlowableAssembly() {
        return l;
    }

    @g1b
    public static fm6<? super rr2, ? extends rr2> getOnConnectableObservableAssembly() {
        return n;
    }

    @g1b
    public static fm6<? super ww5, ? extends ww5> getOnFlowableAssembly() {
        return k;
    }

    @g1b
    public static fz0<? super ww5, ? super oof, ? extends oof> getOnFlowableSubscribe() {
        return s;
    }

    @g1b
    public static fm6<? super gr9, ? extends gr9> getOnMaybeAssembly() {
        return o;
    }

    @g1b
    public static fz0<? super gr9, ? super zv9, ? extends zv9> getOnMaybeSubscribe() {
        return t;
    }

    @g1b
    public static fm6<? super Observable, ? extends Observable> getOnObservableAssembly() {
        return m;
    }

    @g1b
    public static fz0<? super Observable, ? super vgb, ? extends vgb> getOnObservableSubscribe() {
        return u;
    }

    @g1b
    public static fm6<? super mxb, ? extends mxb> getOnParallelAssembly() {
        return r;
    }

    @g1b
    public static fm6<? super pxe, ? extends pxe> getOnSingleAssembly() {
        return p;
    }

    @g1b
    public static fz0<? super pxe, ? super m1f, ? extends m1f> getOnSingleSubscribe() {
        return v;
    }

    @g1b
    public static fm6<? super Runnable, ? extends Runnable> getScheduleHandler() {
        return b;
    }

    @g1b
    public static fm6<? super d6e, ? extends d6e> getSingleSchedulerHandler() {
        return h;
    }

    @hya
    public static d6e initComputationScheduler(@hya Callable<d6e> callable) {
        d3b.requireNonNull(callable, "Scheduler Callable can't be null");
        fm6<? super Callable<d6e>, ? extends d6e> fm6Var = c;
        return fm6Var == null ? d(callable) : c(fm6Var, callable);
    }

    @hya
    public static d6e initIoScheduler(@hya Callable<d6e> callable) {
        d3b.requireNonNull(callable, "Scheduler Callable can't be null");
        fm6<? super Callable<d6e>, ? extends d6e> fm6Var = e;
        return fm6Var == null ? d(callable) : c(fm6Var, callable);
    }

    @hya
    public static d6e initNewThreadScheduler(@hya Callable<d6e> callable) {
        d3b.requireNonNull(callable, "Scheduler Callable can't be null");
        fm6<? super Callable<d6e>, ? extends d6e> fm6Var = f;
        return fm6Var == null ? d(callable) : c(fm6Var, callable);
    }

    @hya
    public static d6e initSingleScheduler(@hya Callable<d6e> callable) {
        d3b.requireNonNull(callable, "Scheduler Callable can't be null");
        fm6<? super Callable<d6e>, ? extends d6e> fm6Var = d;
        return fm6Var == null ? d(callable) : c(fm6Var, callable);
    }

    public static boolean isFailOnNonBlockingScheduler() {
        return z;
    }

    public static boolean isLockdown() {
        return y;
    }

    public static void lockdown() {
        y = true;
    }

    @hya
    public static <T> gr9<T> onAssembly(@hya gr9<T> gr9Var) {
        fm6<? super gr9, ? extends gr9> fm6Var = o;
        return fm6Var != null ? (gr9) b(fm6Var, gr9Var) : gr9Var;
    }

    public static boolean onBeforeBlocking() {
        l91 l91Var = x;
        if (l91Var == null) {
            return false;
        }
        try {
            return l91Var.getAsBoolean();
        } catch (Throwable th) {
            throw az4.wrapOrThrow(th);
        }
    }

    @hya
    public static d6e onComputationScheduler(@hya d6e d6eVar) {
        fm6<? super d6e, ? extends d6e> fm6Var = g;
        return fm6Var == null ? d6eVar : (d6e) b(fm6Var, d6eVar);
    }

    public static void onError(@hya Throwable th) {
        su2<? super Throwable> su2Var = a;
        if (th == null) {
            th = new NullPointerException("onError called with null. Null values are generally not allowed in 2.x operators and sources.");
        } else if (!e(th)) {
            th = new n0h(th);
        }
        if (su2Var != null) {
            try {
                su2Var.accept(th);
                return;
            } catch (Throwable th2) {
                th2.printStackTrace();
                f(th2);
            }
        }
        th.printStackTrace();
        f(th);
    }

    @hya
    public static d6e onIoScheduler(@hya d6e d6eVar) {
        fm6<? super d6e, ? extends d6e> fm6Var = i;
        return fm6Var == null ? d6eVar : (d6e) b(fm6Var, d6eVar);
    }

    @hya
    public static d6e onNewThreadScheduler(@hya d6e d6eVar) {
        fm6<? super d6e, ? extends d6e> fm6Var = j;
        return fm6Var == null ? d6eVar : (d6e) b(fm6Var, d6eVar);
    }

    @hya
    public static Runnable onSchedule(@hya Runnable runnable) {
        d3b.requireNonNull(runnable, "run is null");
        fm6<? super Runnable, ? extends Runnable> fm6Var = b;
        return fm6Var == null ? runnable : (Runnable) b(fm6Var, runnable);
    }

    @hya
    public static d6e onSingleScheduler(@hya d6e d6eVar) {
        fm6<? super d6e, ? extends d6e> fm6Var = h;
        return fm6Var == null ? d6eVar : (d6e) b(fm6Var, d6eVar);
    }

    @hya
    public static <T> oof<? super T> onSubscribe(@hya ww5<T> ww5Var, @hya oof<? super T> oofVar) {
        fz0<? super ww5, ? super oof, ? extends oof> fz0Var = s;
        return fz0Var != null ? (oof) a(fz0Var, ww5Var, oofVar) : oofVar;
    }

    public static void reset() {
        setErrorHandler(null);
        setScheduleHandler(null);
        setComputationSchedulerHandler(null);
        setInitComputationSchedulerHandler(null);
        setIoSchedulerHandler(null);
        setInitIoSchedulerHandler(null);
        setSingleSchedulerHandler(null);
        setInitSingleSchedulerHandler(null);
        setNewThreadSchedulerHandler(null);
        setInitNewThreadSchedulerHandler(null);
        setOnFlowableAssembly(null);
        setOnFlowableSubscribe(null);
        setOnObservableAssembly(null);
        setOnObservableSubscribe(null);
        setOnSingleAssembly(null);
        setOnSingleSubscribe(null);
        setOnCompletableAssembly(null);
        setOnCompletableSubscribe(null);
        setOnConnectableFlowableAssembly(null);
        setOnConnectableObservableAssembly(null);
        setOnMaybeAssembly(null);
        setOnMaybeSubscribe(null);
        setOnParallelAssembly(null);
        setFailOnNonBlockingScheduler(false);
        setOnBeforeBlocking(null);
    }

    public static void setComputationSchedulerHandler(@g1b fm6<? super d6e, ? extends d6e> fm6Var) {
        if (y) {
            throw new IllegalStateException("Plugins can't be changed anymore");
        }
        g = fm6Var;
    }

    public static void setErrorHandler(@g1b su2<? super Throwable> su2Var) {
        if (y) {
            throw new IllegalStateException("Plugins can't be changed anymore");
        }
        a = su2Var;
    }

    public static void setFailOnNonBlockingScheduler(boolean z2) {
        if (y) {
            throw new IllegalStateException("Plugins can't be changed anymore");
        }
        z = z2;
    }

    public static void setInitComputationSchedulerHandler(@g1b fm6<? super Callable<d6e>, ? extends d6e> fm6Var) {
        if (y) {
            throw new IllegalStateException("Plugins can't be changed anymore");
        }
        c = fm6Var;
    }

    public static void setInitIoSchedulerHandler(@g1b fm6<? super Callable<d6e>, ? extends d6e> fm6Var) {
        if (y) {
            throw new IllegalStateException("Plugins can't be changed anymore");
        }
        e = fm6Var;
    }

    public static void setInitNewThreadSchedulerHandler(@g1b fm6<? super Callable<d6e>, ? extends d6e> fm6Var) {
        if (y) {
            throw new IllegalStateException("Plugins can't be changed anymore");
        }
        f = fm6Var;
    }

    public static void setInitSingleSchedulerHandler(@g1b fm6<? super Callable<d6e>, ? extends d6e> fm6Var) {
        if (y) {
            throw new IllegalStateException("Plugins can't be changed anymore");
        }
        d = fm6Var;
    }

    public static void setIoSchedulerHandler(@g1b fm6<? super d6e, ? extends d6e> fm6Var) {
        if (y) {
            throw new IllegalStateException("Plugins can't be changed anymore");
        }
        i = fm6Var;
    }

    public static void setNewThreadSchedulerHandler(@g1b fm6<? super d6e, ? extends d6e> fm6Var) {
        if (y) {
            throw new IllegalStateException("Plugins can't be changed anymore");
        }
        j = fm6Var;
    }

    public static void setOnBeforeBlocking(@g1b l91 l91Var) {
        if (y) {
            throw new IllegalStateException("Plugins can't be changed anymore");
        }
        x = l91Var;
    }

    public static void setOnCompletableAssembly(@g1b fm6<? super ie2, ? extends ie2> fm6Var) {
        if (y) {
            throw new IllegalStateException("Plugins can't be changed anymore");
        }
        q = fm6Var;
    }

    public static void setOnCompletableSubscribe(@g1b fz0<? super ie2, ? super nh2, ? extends nh2> fz0Var) {
        if (y) {
            throw new IllegalStateException("Plugins can't be changed anymore");
        }
        w = fz0Var;
    }

    public static void setOnConnectableFlowableAssembly(@g1b fm6<? super pr2, ? extends pr2> fm6Var) {
        if (y) {
            throw new IllegalStateException("Plugins can't be changed anymore");
        }
        l = fm6Var;
    }

    public static void setOnConnectableObservableAssembly(@g1b fm6<? super rr2, ? extends rr2> fm6Var) {
        if (y) {
            throw new IllegalStateException("Plugins can't be changed anymore");
        }
        n = fm6Var;
    }

    public static void setOnFlowableAssembly(@g1b fm6<? super ww5, ? extends ww5> fm6Var) {
        if (y) {
            throw new IllegalStateException("Plugins can't be changed anymore");
        }
        k = fm6Var;
    }

    public static void setOnFlowableSubscribe(@g1b fz0<? super ww5, ? super oof, ? extends oof> fz0Var) {
        if (y) {
            throw new IllegalStateException("Plugins can't be changed anymore");
        }
        s = fz0Var;
    }

    public static void setOnMaybeAssembly(@g1b fm6<? super gr9, ? extends gr9> fm6Var) {
        if (y) {
            throw new IllegalStateException("Plugins can't be changed anymore");
        }
        o = fm6Var;
    }

    public static void setOnMaybeSubscribe(@g1b fz0<? super gr9, zv9, ? extends zv9> fz0Var) {
        if (y) {
            throw new IllegalStateException("Plugins can't be changed anymore");
        }
        t = fz0Var;
    }

    public static void setOnObservableAssembly(@g1b fm6<? super Observable, ? extends Observable> fm6Var) {
        if (y) {
            throw new IllegalStateException("Plugins can't be changed anymore");
        }
        m = fm6Var;
    }

    public static void setOnObservableSubscribe(@g1b fz0<? super Observable, ? super vgb, ? extends vgb> fz0Var) {
        if (y) {
            throw new IllegalStateException("Plugins can't be changed anymore");
        }
        u = fz0Var;
    }

    public static void setOnParallelAssembly(@g1b fm6<? super mxb, ? extends mxb> fm6Var) {
        if (y) {
            throw new IllegalStateException("Plugins can't be changed anymore");
        }
        r = fm6Var;
    }

    public static void setOnSingleAssembly(@g1b fm6<? super pxe, ? extends pxe> fm6Var) {
        if (y) {
            throw new IllegalStateException("Plugins can't be changed anymore");
        }
        p = fm6Var;
    }

    public static void setOnSingleSubscribe(@g1b fz0<? super pxe, ? super m1f, ? extends m1f> fz0Var) {
        if (y) {
            throw new IllegalStateException("Plugins can't be changed anymore");
        }
        v = fz0Var;
    }

    public static void setScheduleHandler(@g1b fm6<? super Runnable, ? extends Runnable> fm6Var) {
        if (y) {
            throw new IllegalStateException("Plugins can't be changed anymore");
        }
        b = fm6Var;
    }

    public static void setSingleSchedulerHandler(@g1b fm6<? super d6e, ? extends d6e> fm6Var) {
        if (y) {
            throw new IllegalStateException("Plugins can't be changed anymore");
        }
        h = fm6Var;
    }

    @hya
    public static <T> ww5<T> onAssembly(@hya ww5<T> ww5Var) {
        fm6<? super ww5, ? extends ww5> fm6Var = k;
        return fm6Var != null ? (ww5) b(fm6Var, ww5Var) : ww5Var;
    }

    @hya
    public static <T> vgb<? super T> onSubscribe(@hya Observable<T> observable, @hya vgb<? super T> vgbVar) {
        fz0<? super Observable, ? super vgb, ? extends vgb> fz0Var = u;
        return fz0Var != null ? (vgb) a(fz0Var, observable, vgbVar) : vgbVar;
    }

    @hya
    public static <T> pr2<T> onAssembly(@hya pr2<T> pr2Var) {
        fm6<? super pr2, ? extends pr2> fm6Var = l;
        return fm6Var != null ? (pr2) b(fm6Var, pr2Var) : pr2Var;
    }

    @hya
    public static <T> m1f<? super T> onSubscribe(@hya pxe<T> pxeVar, @hya m1f<? super T> m1fVar) {
        fz0<? super pxe, ? super m1f, ? extends m1f> fz0Var = v;
        return fz0Var != null ? (m1f) a(fz0Var, pxeVar, m1fVar) : m1fVar;
    }

    @hya
    public static <T> Observable<T> onAssembly(@hya Observable<T> observable) {
        fm6<? super Observable, ? extends Observable> fm6Var = m;
        return fm6Var != null ? (Observable) b(fm6Var, observable) : observable;
    }

    @hya
    public static nh2 onSubscribe(@hya ie2 ie2Var, @hya nh2 nh2Var) {
        fz0<? super ie2, ? super nh2, ? extends nh2> fz0Var = w;
        return fz0Var != null ? (nh2) a(fz0Var, ie2Var, nh2Var) : nh2Var;
    }

    @hya
    public static <T> rr2<T> onAssembly(@hya rr2<T> rr2Var) {
        fm6<? super rr2, ? extends rr2> fm6Var = n;
        return fm6Var != null ? (rr2) b(fm6Var, rr2Var) : rr2Var;
    }

    @hya
    public static <T> zv9<? super T> onSubscribe(@hya gr9<T> gr9Var, @hya zv9<? super T> zv9Var) {
        fz0<? super gr9, ? super zv9, ? extends zv9> fz0Var = t;
        return fz0Var != null ? (zv9) a(fz0Var, gr9Var, zv9Var) : zv9Var;
    }

    @hya
    public static <T> pxe<T> onAssembly(@hya pxe<T> pxeVar) {
        fm6<? super pxe, ? extends pxe> fm6Var = p;
        return fm6Var != null ? (pxe) b(fm6Var, pxeVar) : pxeVar;
    }

    @hya
    public static ie2 onAssembly(@hya ie2 ie2Var) {
        fm6<? super ie2, ? extends ie2> fm6Var = q;
        return fm6Var != null ? (ie2) b(fm6Var, ie2Var) : ie2Var;
    }

    @hya
    public static <T> mxb<T> onAssembly(@hya mxb<T> mxbVar) {
        fm6<? super mxb, ? extends mxb> fm6Var = r;
        return fm6Var != null ? (mxb) b(fm6Var, mxbVar) : mxbVar;
    }
}
