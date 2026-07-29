package defpackage;

import java.util.concurrent.Callable;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes5.dex */
public final class v6e {

    @hya
    public static final d6e a = exd.initSingleScheduler(new h());

    @hya
    public static final d6e b = exd.initComputationScheduler(new b());

    @hya
    public static final d6e c = exd.initIoScheduler(new c());

    @hya
    public static final d6e d = khg.instance();

    @hya
    public static final d6e e = exd.initNewThreadScheduler(new f());

    public static final class a {
        public static final d6e a = new xo2();
    }

    public static final class b implements Callable<d6e> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // java.util.concurrent.Callable
        public d6e call() throws Exception {
            return a.a;
        }
    }

    public static final class c implements Callable<d6e> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // java.util.concurrent.Callable
        public d6e call() throws Exception {
            return d.a;
        }
    }

    public static final class d {
        public static final d6e a = new h28();
    }

    public static final class e {
        public static final d6e a = new cwa();
    }

    public static final class f implements Callable<d6e> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // java.util.concurrent.Callable
        public d6e call() throws Exception {
            return e.a;
        }
    }

    public static final class g {
        public static final d6e a = new j2f();
    }

    public static final class h implements Callable<d6e> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // java.util.concurrent.Callable
        public d6e call() throws Exception {
            return g.a;
        }
    }

    private v6e() {
        throw new IllegalStateException("No instances!");
    }

    @hya
    public static d6e computation() {
        return exd.onComputationScheduler(b);
    }

    @hya
    public static d6e from(@hya Executor executor) {
        return new m05(executor, false);
    }

    @hya
    public static d6e io() {
        return exd.onIoScheduler(c);
    }

    @hya
    public static d6e newThread() {
        return exd.onNewThreadScheduler(e);
    }

    public static void shutdown() {
        computation().shutdown();
        io().shutdown();
        newThread().shutdown();
        single().shutdown();
        trampoline().shutdown();
        k6e.shutdown();
    }

    @hya
    public static d6e single() {
        return exd.onSingleScheduler(a);
    }

    public static void start() {
        computation().start();
        io().start();
        newThread().start();
        single().start();
        trampoline().start();
        k6e.start();
    }

    @hya
    public static d6e trampoline() {
        return d;
    }

    @b55
    @hya
    public static d6e from(@hya Executor executor, boolean z) {
        return new m05(executor, z);
    }
}
