package defpackage;

import java.util.Objects;
import java.util.concurrent.Executor;
import java.util.concurrent.ThreadFactory;

/* JADX INFO: loaded from: classes.dex */
public final class dxd {
    public static volatile boolean A;

    @h1b
    public static volatile tu2<? super Throwable> a;

    @h1b
    public static volatile im6<? super Runnable, ? extends Runnable> b;

    @h1b
    public static volatile im6<? super sqf<e6e>, ? extends e6e> c;

    @h1b
    public static volatile im6<? super sqf<e6e>, ? extends e6e> d;

    @h1b
    public static volatile im6<? super sqf<e6e>, ? extends e6e> e;

    @h1b
    public static volatile im6<? super sqf<e6e>, ? extends e6e> f;

    @h1b
    public static volatile im6<? super e6e, ? extends e6e> g;

    @h1b
    public static volatile im6<? super e6e, ? extends e6e> h;

    @h1b
    public static volatile im6<? super e6e, ? extends e6e> i;

    @h1b
    public static volatile im6<? super e6e, ? extends e6e> j;

    @h1b
    public static volatile im6<? super vw5, ? extends vw5> k;

    @h1b
    public static volatile im6<? super or2, ? extends or2> l;

    @h1b
    public static volatile im6<? super c4b, ? extends c4b> m;

    @h1b
    public static volatile im6<? super qr2, ? extends qr2> n;

    @h1b
    public static volatile im6<? super fr9, ? extends fr9> o;

    @h1b
    public static volatile im6<? super oxe, ? extends oxe> p;

    @h1b
    public static volatile im6<? super he2, ? extends he2> q;

    @h1b
    public static volatile im6<? super lxb, ? extends lxb> r;

    @h1b
    public static volatile ez0<? super vw5, ? super oof, ? extends oof> s;

    @h1b
    public static volatile ez0<? super fr9, ? super yv9, ? extends yv9> t;

    @h1b
    public static volatile ez0<? super c4b, ? super wgb, ? extends wgb> u;

    @h1b
    public static volatile ez0<? super oxe, ? super l1f, ? extends l1f> v;

    @h1b
    public static volatile ez0<? super he2, ? super mh2, ? extends mh2> w;

    @h1b
    public static volatile ez0<? super lxb, ? super oof[], ? extends oof[]> x;

    @h1b
    public static volatile j91 y;
    public static volatile boolean z;

    private dxd() {
        throw new IllegalStateException("No instances!");
    }

    @iya
    public static <T, U, R> R a(@iya ez0<T, U, R> f2, @iya T t2, @iya U u2) {
        try {
            return f2.apply(t2, u2);
        } catch (Throwable th) {
            throw bz4.wrapOrThrow(th);
        }
    }

    @iya
    public static <T, R> R b(@iya im6<T, R> f2, @iya T t2) {
        try {
            return f2.apply(t2);
        } catch (Throwable th) {
            throw bz4.wrapOrThrow(th);
        }
    }

    @iya
    public static e6e c(@iya im6<? super sqf<e6e>, ? extends e6e> f2, sqf<e6e> s2) {
        Object objB = b(f2, s2);
        Objects.requireNonNull(objB, "Scheduler Supplier result can't be null");
        return (e6e) objB;
    }

    @iya
    public static e6e createComputationScheduler(@iya ThreadFactory threadFactory) {
        Objects.requireNonNull(threadFactory, "threadFactory is null");
        return new yo2(threadFactory);
    }

    @iya
    public static e6e createExecutorScheduler(@iya Executor executor, boolean interruptibleWorker, boolean fair) {
        return new n05(executor, interruptibleWorker, fair);
    }

    @iya
    public static e6e createIoScheduler(@iya ThreadFactory threadFactory) {
        Objects.requireNonNull(threadFactory, "threadFactory is null");
        return new i28(threadFactory);
    }

    @iya
    public static e6e createNewThreadScheduler(@iya ThreadFactory threadFactory) {
        Objects.requireNonNull(threadFactory, "threadFactory is null");
        return new bwa(threadFactory);
    }

    @iya
    public static e6e createSingleScheduler(@iya ThreadFactory threadFactory) {
        Objects.requireNonNull(threadFactory, "threadFactory is null");
        return new k2f(threadFactory);
    }

    @iya
    public static e6e d(@iya sqf<e6e> s2) {
        try {
            e6e e6eVar = s2.get();
            Objects.requireNonNull(e6eVar, "Scheduler Supplier result can't be null");
            return e6eVar;
        } catch (Throwable th) {
            throw bz4.wrapOrThrow(th);
        }
    }

    public static boolean e(Throwable error) {
        return (error instanceof rlb) || (error instanceof qfa) || (error instanceof IllegalStateException) || (error instanceof NullPointerException) || (error instanceof IllegalArgumentException) || (error instanceof an2);
    }

    public static void f(@iya Throwable error) {
        Thread threadCurrentThread = Thread.currentThread();
        threadCurrentThread.getUncaughtExceptionHandler().uncaughtException(threadCurrentThread, error);
    }

    public static void g() {
        z = false;
    }

    @h1b
    public static im6<? super e6e, ? extends e6e> getComputationSchedulerHandler() {
        return g;
    }

    @h1b
    public static tu2<? super Throwable> getErrorHandler() {
        return a;
    }

    @h1b
    public static im6<? super sqf<e6e>, ? extends e6e> getInitComputationSchedulerHandler() {
        return c;
    }

    @h1b
    public static im6<? super sqf<e6e>, ? extends e6e> getInitIoSchedulerHandler() {
        return e;
    }

    @h1b
    public static im6<? super sqf<e6e>, ? extends e6e> getInitNewThreadSchedulerHandler() {
        return f;
    }

    @h1b
    public static im6<? super sqf<e6e>, ? extends e6e> getInitSingleSchedulerHandler() {
        return d;
    }

    @h1b
    public static im6<? super e6e, ? extends e6e> getIoSchedulerHandler() {
        return i;
    }

    @h1b
    public static im6<? super e6e, ? extends e6e> getNewThreadSchedulerHandler() {
        return j;
    }

    @h1b
    public static j91 getOnBeforeBlocking() {
        return y;
    }

    @h1b
    public static im6<? super he2, ? extends he2> getOnCompletableAssembly() {
        return q;
    }

    @h1b
    public static ez0<? super he2, ? super mh2, ? extends mh2> getOnCompletableSubscribe() {
        return w;
    }

    @h1b
    public static im6<? super or2, ? extends or2> getOnConnectableFlowableAssembly() {
        return l;
    }

    @h1b
    public static im6<? super qr2, ? extends qr2> getOnConnectableObservableAssembly() {
        return n;
    }

    @h1b
    public static im6<? super vw5, ? extends vw5> getOnFlowableAssembly() {
        return k;
    }

    @h1b
    public static ez0<? super vw5, ? super oof, ? extends oof> getOnFlowableSubscribe() {
        return s;
    }

    @h1b
    public static im6<? super fr9, ? extends fr9> getOnMaybeAssembly() {
        return o;
    }

    @h1b
    public static ez0<? super fr9, ? super yv9, ? extends yv9> getOnMaybeSubscribe() {
        return t;
    }

    @h1b
    public static im6<? super c4b, ? extends c4b> getOnObservableAssembly() {
        return m;
    }

    @h1b
    public static ez0<? super c4b, ? super wgb, ? extends wgb> getOnObservableSubscribe() {
        return u;
    }

    @h1b
    public static im6<? super lxb, ? extends lxb> getOnParallelAssembly() {
        return r;
    }

    @h1b
    public static ez0<? super lxb, ? super oof[], ? extends oof[]> getOnParallelSubscribe() {
        return x;
    }

    @h1b
    public static im6<? super oxe, ? extends oxe> getOnSingleAssembly() {
        return p;
    }

    @h1b
    public static ez0<? super oxe, ? super l1f, ? extends l1f> getOnSingleSubscribe() {
        return v;
    }

    @h1b
    public static im6<? super Runnable, ? extends Runnable> getScheduleHandler() {
        return b;
    }

    @h1b
    public static im6<? super e6e, ? extends e6e> getSingleSchedulerHandler() {
        return h;
    }

    @iya
    public static e6e initComputationScheduler(@iya sqf<e6e> defaultScheduler) {
        Objects.requireNonNull(defaultScheduler, "Scheduler Supplier can't be null");
        im6<? super sqf<e6e>, ? extends e6e> im6Var = c;
        return im6Var == null ? d(defaultScheduler) : c(im6Var, defaultScheduler);
    }

    @iya
    public static e6e initIoScheduler(@iya sqf<e6e> defaultScheduler) {
        Objects.requireNonNull(defaultScheduler, "Scheduler Supplier can't be null");
        im6<? super sqf<e6e>, ? extends e6e> im6Var = e;
        return im6Var == null ? d(defaultScheduler) : c(im6Var, defaultScheduler);
    }

    @iya
    public static e6e initNewThreadScheduler(@iya sqf<e6e> defaultScheduler) {
        Objects.requireNonNull(defaultScheduler, "Scheduler Supplier can't be null");
        im6<? super sqf<e6e>, ? extends e6e> im6Var = f;
        return im6Var == null ? d(defaultScheduler) : c(im6Var, defaultScheduler);
    }

    @iya
    public static e6e initSingleScheduler(@iya sqf<e6e> defaultScheduler) {
        Objects.requireNonNull(defaultScheduler, "Scheduler Supplier can't be null");
        im6<? super sqf<e6e>, ? extends e6e> im6Var = d;
        return im6Var == null ? d(defaultScheduler) : c(im6Var, defaultScheduler);
    }

    public static boolean isFailOnNonBlockingScheduler() {
        return A;
    }

    public static boolean isLockdown() {
        return z;
    }

    public static void lockdown() {
        z = true;
    }

    @iya
    public static <T> fr9<T> onAssembly(@iya fr9<T> source) {
        im6<? super fr9, ? extends fr9> im6Var = o;
        return im6Var != null ? (fr9) b(im6Var, source) : source;
    }

    public static boolean onBeforeBlocking() {
        j91 j91Var = y;
        if (j91Var == null) {
            return false;
        }
        try {
            return j91Var.getAsBoolean();
        } catch (Throwable th) {
            throw bz4.wrapOrThrow(th);
        }
    }

    @iya
    public static e6e onComputationScheduler(@iya e6e defaultScheduler) {
        im6<? super e6e, ? extends e6e> im6Var = g;
        return im6Var == null ? defaultScheduler : (e6e) b(im6Var, defaultScheduler);
    }

    public static void onError(@iya Throwable error) {
        tu2<? super Throwable> tu2Var = a;
        if (error == null) {
            error = bz4.createNullPointerException("onError called with a null Throwable.");
        } else if (!e(error)) {
            error = new m0h(error);
        }
        if (tu2Var != null) {
            try {
                tu2Var.accept(error);
                return;
            } catch (Throwable th) {
                th.printStackTrace();
                f(th);
            }
        }
        error.printStackTrace();
        f(error);
    }

    @iya
    public static e6e onIoScheduler(@iya e6e defaultScheduler) {
        im6<? super e6e, ? extends e6e> im6Var = i;
        return im6Var == null ? defaultScheduler : (e6e) b(im6Var, defaultScheduler);
    }

    @iya
    public static e6e onNewThreadScheduler(@iya e6e defaultScheduler) {
        im6<? super e6e, ? extends e6e> im6Var = j;
        return im6Var == null ? defaultScheduler : (e6e) b(im6Var, defaultScheduler);
    }

    @iya
    public static Runnable onSchedule(@iya Runnable run) {
        Objects.requireNonNull(run, "run is null");
        im6<? super Runnable, ? extends Runnable> im6Var = b;
        return im6Var == null ? run : (Runnable) b(im6Var, run);
    }

    @iya
    public static e6e onSingleScheduler(@iya e6e defaultScheduler) {
        im6<? super e6e, ? extends e6e> im6Var = h;
        return im6Var == null ? defaultScheduler : (e6e) b(im6Var, defaultScheduler);
    }

    @iya
    public static <T> oof<? super T> onSubscribe(@iya vw5<T> source, @iya oof<? super T> subscriber) {
        ez0<? super vw5, ? super oof, ? extends oof> ez0Var = s;
        return ez0Var != null ? (oof) a(ez0Var, source, subscriber) : subscriber;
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
        setOnParallelSubscribe(null);
        setFailOnNonBlockingScheduler(false);
        setOnBeforeBlocking(null);
    }

    public static void setComputationSchedulerHandler(@h1b im6<? super e6e, ? extends e6e> handler) {
        if (z) {
            throw new IllegalStateException("Plugins can't be changed anymore");
        }
        g = handler;
    }

    public static void setErrorHandler(@h1b tu2<? super Throwable> handler) {
        if (z) {
            throw new IllegalStateException("Plugins can't be changed anymore");
        }
        a = handler;
    }

    public static void setFailOnNonBlockingScheduler(boolean enable) {
        if (z) {
            throw new IllegalStateException("Plugins can't be changed anymore");
        }
        A = enable;
    }

    public static void setInitComputationSchedulerHandler(@h1b im6<? super sqf<e6e>, ? extends e6e> handler) {
        if (z) {
            throw new IllegalStateException("Plugins can't be changed anymore");
        }
        c = handler;
    }

    public static void setInitIoSchedulerHandler(@h1b im6<? super sqf<e6e>, ? extends e6e> handler) {
        if (z) {
            throw new IllegalStateException("Plugins can't be changed anymore");
        }
        e = handler;
    }

    public static void setInitNewThreadSchedulerHandler(@h1b im6<? super sqf<e6e>, ? extends e6e> handler) {
        if (z) {
            throw new IllegalStateException("Plugins can't be changed anymore");
        }
        f = handler;
    }

    public static void setInitSingleSchedulerHandler(@h1b im6<? super sqf<e6e>, ? extends e6e> handler) {
        if (z) {
            throw new IllegalStateException("Plugins can't be changed anymore");
        }
        d = handler;
    }

    public static void setIoSchedulerHandler(@h1b im6<? super e6e, ? extends e6e> handler) {
        if (z) {
            throw new IllegalStateException("Plugins can't be changed anymore");
        }
        i = handler;
    }

    public static void setNewThreadSchedulerHandler(@h1b im6<? super e6e, ? extends e6e> handler) {
        if (z) {
            throw new IllegalStateException("Plugins can't be changed anymore");
        }
        j = handler;
    }

    public static void setOnBeforeBlocking(@h1b j91 handler) {
        if (z) {
            throw new IllegalStateException("Plugins can't be changed anymore");
        }
        y = handler;
    }

    public static void setOnCompletableAssembly(@h1b im6<? super he2, ? extends he2> onCompletableAssembly) {
        if (z) {
            throw new IllegalStateException("Plugins can't be changed anymore");
        }
        q = onCompletableAssembly;
    }

    public static void setOnCompletableSubscribe(@h1b ez0<? super he2, ? super mh2, ? extends mh2> onCompletableSubscribe) {
        if (z) {
            throw new IllegalStateException("Plugins can't be changed anymore");
        }
        w = onCompletableSubscribe;
    }

    public static void setOnConnectableFlowableAssembly(@h1b im6<? super or2, ? extends or2> onConnectableFlowableAssembly) {
        if (z) {
            throw new IllegalStateException("Plugins can't be changed anymore");
        }
        l = onConnectableFlowableAssembly;
    }

    public static void setOnConnectableObservableAssembly(@h1b im6<? super qr2, ? extends qr2> onConnectableObservableAssembly) {
        if (z) {
            throw new IllegalStateException("Plugins can't be changed anymore");
        }
        n = onConnectableObservableAssembly;
    }

    public static void setOnFlowableAssembly(@h1b im6<? super vw5, ? extends vw5> onFlowableAssembly) {
        if (z) {
            throw new IllegalStateException("Plugins can't be changed anymore");
        }
        k = onFlowableAssembly;
    }

    public static void setOnFlowableSubscribe(@h1b ez0<? super vw5, ? super oof, ? extends oof> onFlowableSubscribe) {
        if (z) {
            throw new IllegalStateException("Plugins can't be changed anymore");
        }
        s = onFlowableSubscribe;
    }

    public static void setOnMaybeAssembly(@h1b im6<? super fr9, ? extends fr9> onMaybeAssembly) {
        if (z) {
            throw new IllegalStateException("Plugins can't be changed anymore");
        }
        o = onMaybeAssembly;
    }

    public static void setOnMaybeSubscribe(@h1b ez0<? super fr9, yv9, ? extends yv9> onMaybeSubscribe) {
        if (z) {
            throw new IllegalStateException("Plugins can't be changed anymore");
        }
        t = onMaybeSubscribe;
    }

    public static void setOnObservableAssembly(@h1b im6<? super c4b, ? extends c4b> onObservableAssembly) {
        if (z) {
            throw new IllegalStateException("Plugins can't be changed anymore");
        }
        m = onObservableAssembly;
    }

    public static void setOnObservableSubscribe(@h1b ez0<? super c4b, ? super wgb, ? extends wgb> onObservableSubscribe) {
        if (z) {
            throw new IllegalStateException("Plugins can't be changed anymore");
        }
        u = onObservableSubscribe;
    }

    public static void setOnParallelAssembly(@h1b im6<? super lxb, ? extends lxb> handler) {
        if (z) {
            throw new IllegalStateException("Plugins can't be changed anymore");
        }
        r = handler;
    }

    public static void setOnParallelSubscribe(@h1b ez0<? super lxb, ? super oof[], ? extends oof[]> handler) {
        if (z) {
            throw new IllegalStateException("Plugins can't be changed anymore");
        }
        x = handler;
    }

    public static void setOnSingleAssembly(@h1b im6<? super oxe, ? extends oxe> onSingleAssembly) {
        if (z) {
            throw new IllegalStateException("Plugins can't be changed anymore");
        }
        p = onSingleAssembly;
    }

    public static void setOnSingleSubscribe(@h1b ez0<? super oxe, ? super l1f, ? extends l1f> onSingleSubscribe) {
        if (z) {
            throw new IllegalStateException("Plugins can't be changed anymore");
        }
        v = onSingleSubscribe;
    }

    public static void setScheduleHandler(@h1b im6<? super Runnable, ? extends Runnable> handler) {
        if (z) {
            throw new IllegalStateException("Plugins can't be changed anymore");
        }
        b = handler;
    }

    public static void setSingleSchedulerHandler(@h1b im6<? super e6e, ? extends e6e> handler) {
        if (z) {
            throw new IllegalStateException("Plugins can't be changed anymore");
        }
        h = handler;
    }

    @iya
    public static <T> vw5<T> onAssembly(@iya vw5<T> source) {
        im6<? super vw5, ? extends vw5> im6Var = k;
        return im6Var != null ? (vw5) b(im6Var, source) : source;
    }

    @iya
    public static <T> wgb<? super T> onSubscribe(@iya c4b<T> source, @iya wgb<? super T> observer) {
        ez0<? super c4b, ? super wgb, ? extends wgb> ez0Var = u;
        return ez0Var != null ? (wgb) a(ez0Var, source, observer) : observer;
    }

    @iya
    public static <T> or2<T> onAssembly(@iya or2<T> source) {
        im6<? super or2, ? extends or2> im6Var = l;
        return im6Var != null ? (or2) b(im6Var, source) : source;
    }

    @iya
    public static <T> l1f<? super T> onSubscribe(@iya oxe<T> source, @iya l1f<? super T> observer) {
        ez0<? super oxe, ? super l1f, ? extends l1f> ez0Var = v;
        return ez0Var != null ? (l1f) a(ez0Var, source, observer) : observer;
    }

    @iya
    public static <T> c4b<T> onAssembly(@iya c4b<T> source) {
        im6<? super c4b, ? extends c4b> im6Var = m;
        return im6Var != null ? (c4b) b(im6Var, source) : source;
    }

    @iya
    public static mh2 onSubscribe(@iya he2 source, @iya mh2 observer) {
        ez0<? super he2, ? super mh2, ? extends mh2> ez0Var = w;
        return ez0Var != null ? (mh2) a(ez0Var, source, observer) : observer;
    }

    @iya
    public static <T> qr2<T> onAssembly(@iya qr2<T> source) {
        im6<? super qr2, ? extends qr2> im6Var = n;
        return im6Var != null ? (qr2) b(im6Var, source) : source;
    }

    @iya
    public static <T> yv9<? super T> onSubscribe(@iya fr9<T> source, @iya yv9<? super T> observer) {
        ez0<? super fr9, ? super yv9, ? extends yv9> ez0Var = t;
        return ez0Var != null ? (yv9) a(ez0Var, source, observer) : observer;
    }

    @iya
    public static <T> oxe<T> onAssembly(@iya oxe<T> source) {
        im6<? super oxe, ? extends oxe> im6Var = p;
        return im6Var != null ? (oxe) b(im6Var, source) : source;
    }

    @iya
    public static <T> oof<? super T>[] onSubscribe(@iya lxb<T> source, @iya oof<? super T>[] subscribers) {
        ez0<? super lxb, ? super oof[], ? extends oof[]> ez0Var = x;
        return ez0Var != null ? (oof[]) a(ez0Var, source, subscribers) : subscribers;
    }

    @iya
    public static he2 onAssembly(@iya he2 source) {
        im6<? super he2, ? extends he2> im6Var = q;
        return im6Var != null ? (he2) b(im6Var, source) : source;
    }

    @iya
    public static <T> lxb<T> onAssembly(@iya lxb<T> source) {
        im6<? super lxb, ? extends lxb> im6Var = r;
        return im6Var != null ? (lxb) b(im6Var, source) : source;
    }
}
