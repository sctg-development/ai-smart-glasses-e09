package defpackage;

import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes3.dex */
public final class u6e {

    @iya
    public static final e6e a = dxd.initSingleScheduler(new h());

    @iya
    public static final e6e b = dxd.initComputationScheduler(new b());

    @iya
    public static final e6e c = dxd.initIoScheduler(new c());

    @iya
    public static final e6e d = lhg.instance();

    @iya
    public static final e6e e = dxd.initNewThreadScheduler(new f());

    public static final class a {
        public static final e6e a = new yo2();
    }

    public static final class b implements sqf<e6e> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // defpackage.sqf
        public e6e get() {
            return a.a;
        }
    }

    public static final class c implements sqf<e6e> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // defpackage.sqf
        public e6e get() {
            return d.a;
        }
    }

    public static final class d {
        public static final e6e a = new i28();
    }

    public static final class e {
        public static final e6e a = new bwa();
    }

    public static final class f implements sqf<e6e> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // defpackage.sqf
        public e6e get() {
            return e.a;
        }
    }

    public static final class g {
        public static final e6e a = new k2f();
    }

    public static final class h implements sqf<e6e> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // defpackage.sqf
        public e6e get() {
            return g.a;
        }
    }

    private u6e() {
        throw new IllegalStateException("No instances!");
    }

    @iya
    public static e6e computation() {
        return dxd.onComputationScheduler(b);
    }

    @iya
    public static e6e from(@iya Executor executor) {
        return from(executor, false, false);
    }

    @iya
    public static e6e io() {
        return dxd.onIoScheduler(c);
    }

    @iya
    public static e6e newThread() {
        return dxd.onNewThreadScheduler(e);
    }

    public static void shutdown() {
        computation().shutdown();
        io().shutdown();
        newThread().shutdown();
        single().shutdown();
        trampoline().shutdown();
    }

    @iya
    public static e6e single() {
        return dxd.onSingleScheduler(a);
    }

    public static void start() {
        computation().start();
        io().start();
        newThread().start();
        single().start();
        trampoline().start();
    }

    @iya
    public static e6e trampoline() {
        return d;
    }

    @iya
    public static e6e from(@iya Executor executor, boolean interruptibleWorker) {
        return from(executor, interruptibleWorker, false);
    }

    @iya
    public static e6e from(@iya Executor executor, boolean interruptibleWorker, boolean fair) {
        return dxd.createExecutorScheduler(executor, interruptibleWorker, fair);
    }
}
