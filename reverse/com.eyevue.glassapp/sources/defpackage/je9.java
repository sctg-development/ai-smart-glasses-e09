package defpackage;

import java.net.SocketAddress;
import java.net.URI;
import java.net.URISyntaxException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.Callable;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.Future;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;
import java.util.logging.Level;
import java.util.logging.Logger;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes6.dex */
@e9g
public final class je9 extends he9 implements ey7<kx7.b> {

    @nkh
    public static final Logger n0 = Logger.getLogger(je9.class.getName());

    @nkh
    public static final Pattern o0 = Pattern.compile("[a-zA-Z][a-zA-Z0-9+.-]*:/.*");
    public static final long p0 = -1;
    public static final long q0 = 5;

    @nkh
    public static final fhf r0;

    @nkh
    public static final fhf s0;

    @nkh
    public static final fhf t0;
    public static final oe9 u0;
    public static final qx7 v0;
    public static final l02<Object, Object> w0;
    public final as1 A;
    public final List<i22> B;

    @i1b
    public final String C;
    public yra D;
    public boolean E;

    @i1b
    public u F;

    @i1b
    public volatile xy8.k G;
    public boolean H;
    public final Set<bz7> I;

    @i1b
    public Collection<w.g<?, ?>> J;
    public final Object K;
    public final Set<nob> L;
    public final tw3 M;
    public final a0 N;
    public final AtomicBoolean O;
    public boolean P;
    public boolean Q;
    public volatile boolean R;
    public final CountDownLatch S;
    public final fm1.b T;
    public final fm1 U;
    public final vs1 V;
    public final os1 W;
    public final kx7 X;
    public final w Y;
    public x Z;
    public final jy7 a;
    public oe9 a0;
    public final String b;

    @i1b
    public final oe9 b0;

    @i1b
    public final String c;
    public boolean c0;
    public final bsa d;
    public final boolean d0;
    public final yra.b e;
    public final bqd.u e0;
    public final gh0 f;
    public final long f0;
    public final h22 g;
    public final long g0;

    @i1b
    public final ds1 h;
    public final boolean h0;
    public final h22 i;
    public final ii3.c i0;
    public final h22 j;
    public final pe9.a j0;
    public final y k;

    @nkh
    public final nm7<Object> k0;
    public final Executor l;
    public final o l0;
    public final m3b<? extends Executor> m;
    public final cnd m0;
    public final m3b<? extends Executor> n;
    public final r o;
    public final r p;
    public final jbg q;
    public final int r;

    @nkh
    public final xsf s;
    public boolean t;
    public final gk3 u;
    public final no2 v;
    public final qqf<vhf> w;
    public final long x;
    public final at2 y;
    public final sm0.a z;

    public class a extends qx7 {
        @Override // defpackage.qx7
        public qx7.b selectConfig(xy8.h hVar) {
            throw new IllegalStateException("Resolution is pending");
        }
    }

    public final class b implements Runnable {
        public b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            je9.this.cancelIdleTimer(true);
        }
    }

    public final class c implements fm1.b {
        public final /* synthetic */ jbg a;

        public c(jbg jbgVar) {
            this.a = jbgVar;
        }

        @Override // fm1.b
        public fm1 create() {
            return new fm1(this.a);
        }
    }

    public final class d implements Runnable {
        public final /* synthetic */ Runnable a;
        public final /* synthetic */ ys2 b;

        public d(Runnable runnable, ys2 ys2Var) {
            this.a = runnable;
            this.b = ys2Var;
        }

        @Override // java.lang.Runnable
        public void run() {
            je9.this.y.c(this.a, je9.this.l, this.b);
        }
    }

    public final class e extends xy8.k {
        public final xy8.g a;
        public final /* synthetic */ Throwable b;

        public e(Throwable th) {
            this.b = th;
            this.a = xy8.g.withDrop(fhf.s.withDescription("Panic! This is a bug!").withCause(th));
        }

        @Override // xy8.k
        public xy8.g pickSubchannel(xy8.h hVar) {
            return this.a;
        }

        public String toString() {
            return tia.toStringHelper((Class<?>) e.class).add("panicPickResult", this.a).toString();
        }
    }

    public final class f implements Runnable {
        public f() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (je9.this.O.get() || je9.this.F == null) {
                return;
            }
            je9.this.cancelIdleTimer(false);
            je9.this.enterIdleMode();
        }
    }

    public final class g implements Runnable {
        public g() {
        }

        @Override // java.lang.Runnable
        public void run() {
            je9.this.v0();
            if (je9.this.G != null) {
                je9.this.G.requestConnection();
            }
            if (je9.this.F != null) {
                je9.this.F.a.d();
            }
        }
    }

    public final class h implements Runnable {
        public h() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (je9.this.O.get()) {
                return;
            }
            if (je9.this.E) {
                je9.this.refreshNameResolution();
            }
            Iterator it = je9.this.I.iterator();
            while (it.hasNext()) {
                ((bz7) it.next()).L();
            }
            Iterator it2 = je9.this.L.iterator();
            while (it2.hasNext()) {
                ((nob) it2.next()).resetConnectBackoff();
            }
        }
    }

    public final class i implements Runnable {
        public i() {
        }

        @Override // java.lang.Runnable
        public void run() {
            je9.this.W.log(os1.a.INFO, "Entering SHUTDOWN state");
            je9.this.y.b(ys2.SHUTDOWN);
        }
    }

    public final class j implements Runnable {
        public j() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (je9.this.P) {
                return;
            }
            je9.this.P = true;
            je9.this.maybeShutdownNowSubchannels();
        }
    }

    public final class k implements Runnable {
        public final /* synthetic */ xne a;

        public k(xne xneVar) {
            this.a = xneVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            kx7.b.a aVar = new kx7.b.a();
            je9.this.U.a(aVar);
            je9.this.V.g(aVar);
            aVar.setTarget(je9.this.b).setState(je9.this.y.a());
            ArrayList arrayList = new ArrayList();
            arrayList.addAll(je9.this.I);
            arrayList.addAll(je9.this.L);
            aVar.setSubchannels(arrayList);
            this.a.set(aVar.build());
        }
    }

    public class l implements Thread.UncaughtExceptionHandler {
        public l() {
        }

        @Override // java.lang.Thread.UncaughtExceptionHandler
        public void uncaughtException(Thread thread, Throwable th) {
            je9.n0.log(Level.SEVERE, "[" + je9.this.getLogId() + "] Uncaught exception in the SynchronizationContext. Panic!", th);
            je9.this.z0(th);
        }
    }

    public class m extends yg6 {
        public final /* synthetic */ String b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public m(yra yraVar, String str) {
            super(yraVar);
            this.b = str;
        }

        @Override // defpackage.yg6, defpackage.yra
        public String getServiceAuthority() {
            return this.b;
        }
    }

    public class n extends l02<Object, Object> {
        @Override // defpackage.l02
        public void cancel(String str, Throwable th) {
        }

        @Override // defpackage.l02
        public void halfClose() {
        }

        @Override // defpackage.l02
        public boolean isReady() {
            return false;
        }

        @Override // defpackage.l02
        public void request(int i) {
        }

        @Override // defpackage.l02
        public void sendMessage(Object obj) {
        }

        @Override // defpackage.l02
        public void start(l02.a<Object> aVar, bda bdaVar) {
        }
    }

    public final class o implements m02.e {
        public volatile bqd.e0 a;

        public final class a implements Runnable {
            public a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                je9.this.v0();
            }
        }

        public final class b<ReqT> extends bqd<ReqT> {
            public final /* synthetic */ hea E;
            public final /* synthetic */ bda F;
            public final /* synthetic */ bm1 G;
            public final /* synthetic */ mqd H;
            public final /* synthetic */ y67 I;
            public final /* synthetic */ ax2 J;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public b(hea heaVar, bda bdaVar, bm1 bm1Var, mqd mqdVar, y67 y67Var, ax2 ax2Var) {
                super(heaVar, bdaVar, je9.this.e0, je9.this.f0, je9.this.g0, je9.this.getCallExecutor(bm1Var), je9.this.i.getScheduledExecutorService(), mqdVar, y67Var, o.this.a);
                this.E = heaVar;
                this.F = bdaVar;
                this.G = bm1Var;
                this.H = mqdVar;
                this.I = y67Var;
                this.J = ax2Var;
            }

            @Override // defpackage.bqd
            public d22 M(bda bdaVar, f22.a aVar, int i, boolean z) {
                bm1 bm1VarWithStreamTracerFactory = this.G.withStreamTracerFactory(aVar);
                f22[] clientStreamTracers = b07.getClientStreamTracers(bm1VarWithStreamTracerFactory, bdaVar, i, z);
                g22 transport = o.this.getTransport(new pec(this.E, bdaVar, bm1VarWithStreamTracerFactory));
                ax2 ax2VarAttach = this.J.attach();
                try {
                    return transport.newStream(this.E, bdaVar, bm1VarWithStreamTracerFactory, clientStreamTracers);
                } finally {
                    this.J.detach(ax2VarAttach);
                }
            }

            @Override // defpackage.bqd
            public void N() {
                je9.this.N.d(this);
            }

            @Override // defpackage.bqd
            public fhf O() {
                return je9.this.N.a(this);
            }
        }

        private o() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public g22 getTransport(xy8.h hVar) {
            xy8.k kVar = je9.this.G;
            if (je9.this.O.get()) {
                return je9.this.M;
            }
            if (kVar == null) {
                je9.this.s.execute(new a());
                return je9.this.M;
            }
            g22 g22VarC = b07.c(kVar.pickSubchannel(hVar), hVar.getCallOptions().isWaitForReady());
            return g22VarC != null ? g22VarC : je9.this.M;
        }

        @Override // m02.e
        public d22 newStream(hea<?, ?> heaVar, bm1 bm1Var, bda bdaVar, ax2 ax2Var) {
            if (je9.this.h0) {
                oe9.b bVar = (oe9.b) bm1Var.getOption(oe9.b.g);
                return new b(heaVar, bdaVar, bm1Var, bVar == null ? null : bVar.e, bVar != null ? bVar.f : null, ax2Var);
            }
            g22 transport = getTransport(new pec(heaVar, bdaVar, bm1Var));
            ax2 ax2VarAttach = ax2Var.attach();
            try {
                return transport.newStream(heaVar, bdaVar, bm1Var, b07.getClientStreamTracers(bm1Var, bdaVar, 0, false));
            } finally {
                ax2Var.detach(ax2VarAttach);
            }
        }

        public /* synthetic */ o(je9 je9Var, a aVar) {
            this();
        }
    }

    public static final class p<ReqT, RespT> extends jf6<ReqT, RespT> {
        public final qx7 a;
        public final as1 b;
        public final Executor c;
        public final hea<ReqT, RespT> d;
        public final ax2 e;
        public bm1 f;
        public l02<ReqT, RespT> g;

        public class a extends ay2 {
            public final /* synthetic */ l02.a b;
            public final /* synthetic */ fhf c;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(l02.a aVar, fhf fhfVar) {
                super(p.this.e);
                this.b = aVar;
                this.c = fhfVar;
            }

            @Override // defpackage.ay2
            public void runInContext() {
                this.b.onClose(this.c, new bda());
            }
        }

        public p(qx7 qx7Var, as1 as1Var, Executor executor, hea<ReqT, RespT> heaVar, bm1 bm1Var) {
            this.a = qx7Var;
            this.b = as1Var;
            this.d = heaVar;
            executor = bm1Var.getExecutor() != null ? bm1Var.getExecutor() : executor;
            this.c = executor;
            this.f = bm1Var.withExecutor(executor);
            this.e = ax2.current();
        }

        private void executeCloseObserverInContext(l02.a<RespT> aVar, fhf fhfVar) {
            this.c.execute(new a(aVar, fhfVar));
        }

        @Override // defpackage.jf6, defpackage.g1c
        public l02<ReqT, RespT> a() {
            return this.g;
        }

        @Override // defpackage.jf6, defpackage.g1c, defpackage.l02
        public void cancel(@i1b String str, @i1b Throwable th) {
            l02<ReqT, RespT> l02Var = this.g;
            if (l02Var != null) {
                l02Var.cancel(str, th);
            }
        }

        @Override // defpackage.jf6, defpackage.l02
        public void start(l02.a<RespT> aVar, bda bdaVar) {
            qx7.b bVarSelectConfig = this.a.selectConfig(new pec(this.d, bdaVar, this.f));
            fhf status = bVarSelectConfig.getStatus();
            if (!status.isOk()) {
                executeCloseObserverInContext(aVar, b07.replaceInappropriateControlPlaneStatus(status));
                this.g = je9.w0;
                return;
            }
            s12 interceptor = bVarSelectConfig.getInterceptor();
            oe9.b bVarF = ((oe9) bVarSelectConfig.getConfig()).f(this.d);
            if (bVarF != null) {
                this.f = this.f.withOption(oe9.b.g, bVarF);
            }
            if (interceptor != null) {
                this.g = interceptor.interceptCall(this.d, this.f, this.b);
            } else {
                this.g = this.b.newCall(this.d, this.f);
            }
            this.g.start(aVar, bdaVar);
        }
    }

    public final class q implements pe9.a {
        private q() {
        }

        @Override // pe9.a
        public cc0 filterTransport(cc0 cc0Var) {
            return cc0Var;
        }

        @Override // pe9.a
        public void transportInUse(boolean z) {
            je9 je9Var = je9.this;
            je9Var.k0.updateObjectInUse(je9Var.M, z);
        }

        @Override // pe9.a
        public void transportReady() {
        }

        @Override // pe9.a
        public void transportShutdown(fhf fhfVar) {
            bqc.checkState(je9.this.O.get(), "Channel must have been shut down");
        }

        @Override // pe9.a
        public void transportTerminated() {
            bqc.checkState(je9.this.O.get(), "Channel must have been shut down");
            je9.this.Q = true;
            je9.this.shutdownNameResolverAndLoadBalancer(false);
            je9.this.maybeShutdownNowSubchannels();
            je9.this.maybeTerminateChannel();
        }

        public /* synthetic */ q(je9 je9Var, a aVar) {
            this();
        }
    }

    @nkh
    public static final class r implements Executor {
        public final m3b<? extends Executor> a;
        public Executor b;

        public r(m3b<? extends Executor> m3bVar) {
            this.a = (m3b) bqc.checkNotNull(m3bVar, "executorPool");
        }

        public synchronized Executor a() {
            try {
                if (this.b == null) {
                    this.b = (Executor) bqc.checkNotNull(this.a.getObject(), "%s.getObject()", this.b);
                }
            } catch (Throwable th) {
                throw th;
            }
            return this.b;
        }

        @Override // java.util.concurrent.Executor
        public void execute(Runnable runnable) {
            a().execute(runnable);
        }

        public synchronized void release() {
            Executor executor = this.b;
            if (executor != null) {
                this.b = this.a.returnObject(executor);
            }
        }
    }

    public final class s extends nm7<Object> {
        private s() {
        }

        @Override // defpackage.nm7
        public void a() {
            je9.this.v0();
        }

        @Override // defpackage.nm7
        public void b() {
            if (je9.this.O.get()) {
                return;
            }
            je9.this.rescheduleIdleTimer();
        }

        public /* synthetic */ s(je9 je9Var, a aVar) {
            this();
        }
    }

    public class t implements Runnable {
        private t() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (je9.this.F == null) {
                return;
            }
            je9.this.enterIdleMode();
        }

        public /* synthetic */ t(je9 je9Var, a aVar) {
            this();
        }
    }

    public final class u extends xy8.f {
        public gh0.b a;

        public final class a implements Runnable {
            public final /* synthetic */ nob a;

            public a(nob nobVar) {
                this.a = nobVar;
            }

            @Override // java.lang.Runnable
            public void run() {
                if (je9.this.Q) {
                    this.a.shutdown();
                }
                if (je9.this.R) {
                    return;
                }
                je9.this.L.add(this.a);
            }
        }

        public final class b implements Runnable {
            public b() {
            }

            @Override // java.lang.Runnable
            public void run() {
                je9.this.refreshNameResolution();
            }
        }

        public final class c extends bz7.l {
            public final /* synthetic */ nob a;

            public c(nob nobVar) {
                this.a = nobVar;
            }

            @Override // bz7.l
            public void c(bz7 bz7Var, zs2 zs2Var) {
                je9.this.handleInternalSubchannelState(zs2Var);
                this.a.e(zs2Var);
            }

            @Override // bz7.l
            public void d(bz7 bz7Var) {
                je9.this.L.remove(this.a);
                je9.this.X.removeSubchannel(bz7Var);
                this.a.f();
                je9.this.maybeTerminateChannel();
            }
        }

        public final class d extends hf6<d> {
            public final ie9<?> a;
            public final /* synthetic */ ds1 b;
            public final /* synthetic */ String c;

            public class a implements ke9.c {
                public final /* synthetic */ u a;
                public final /* synthetic */ h22 b;

                public a(u uVar, h22 h22Var) {
                    this.a = uVar;
                    this.b = h22Var;
                }

                @Override // ke9.c
                public h22 buildClientTransportFactory() {
                    return this.b;
                }
            }

            public d(ds1 ds1Var, String str) {
                zl1 zl1Var;
                h22 h22Var;
                this.b = ds1Var;
                this.c = str;
                if (ds1Var instanceof f) {
                    h22Var = je9.this.g;
                    zl1Var = null;
                } else {
                    h22.b bVarSwapChannelCredentials = je9.this.g.swapChannelCredentials(ds1Var);
                    if (bVarSwapChannelCredentials == null) {
                        this.a = pz6.newChannelBuilder(str, ds1Var);
                        return;
                    } else {
                        h22 h22Var2 = bVarSwapChannelCredentials.a;
                        zl1Var = bVarSwapChannelCredentials.b;
                        h22Var = h22Var2;
                    }
                }
                this.a = new ke9(str, ds1Var, zl1Var, new a(u.this, h22Var), new ke9.e(je9.this.e.getDefaultPort())).e(je9.this.d);
            }

            @Override // defpackage.hf6
            public ie9<?> a() {
                return this.a;
            }
        }

        public final class e implements Runnable {
            public final /* synthetic */ xy8.k a;
            public final /* synthetic */ ys2 b;

            public e(xy8.k kVar, ys2 ys2Var) {
                this.a = kVar;
                this.b = ys2Var;
            }

            @Override // java.lang.Runnable
            public void run() {
                u uVar = u.this;
                if (uVar != je9.this.F) {
                    return;
                }
                je9.this.updateSubchannelPicker(this.a);
                if (this.b != ys2.SHUTDOWN) {
                    je9.this.W.log(os1.a.INFO, "Entering {0} state with picker: {1}", this.b, this.a);
                    je9.this.y.b(this.b);
                }
            }
        }

        public final class f extends ds1 {
            public f() {
            }

            @Override // defpackage.ds1
            public ds1 withoutBearerTokens() {
                return this;
            }
        }

        private u() {
        }

        @Override // xy8.f
        public he9 createOobChannel(nw4 nw4Var, String str) {
            return createOobChannel(Collections.singletonList(nw4Var), str);
        }

        @Override // xy8.f
        @Deprecated
        public ie9<?> createResolvingOobChannelBuilder(String str) {
            return createResolvingOobChannelBuilder(str, new f()).overrideAuthority(getAuthority());
        }

        @Override // xy8.f
        public String getAuthority() {
            return je9.this.authority();
        }

        @Override // xy8.f
        public os1 getChannelLogger() {
            return je9.this.W;
        }

        @Override // xy8.f
        public yra.b getNameResolverArgs() {
            return je9.this.e;
        }

        @Override // xy8.f
        public bsa getNameResolverRegistry() {
            return je9.this.d;
        }

        @Override // xy8.f
        public ScheduledExecutorService getScheduledExecutorService() {
            return je9.this.k;
        }

        @Override // xy8.f
        public xsf getSynchronizationContext() {
            return je9.this.s;
        }

        @Override // xy8.f
        public ds1 getUnsafeChannelCredentials() {
            return je9.this.h == null ? new f() : je9.this.h;
        }

        @Override // xy8.f
        public void refreshNameResolution() {
            je9.this.s.throwIfNotInThisSynchronizationContext();
            je9.this.s.execute(new b());
        }

        @Override // xy8.f
        public void updateBalancingState(ys2 ys2Var, xy8.k kVar) {
            je9.this.s.throwIfNotInThisSynchronizationContext();
            bqc.checkNotNull(ys2Var, "newState");
            bqc.checkNotNull(kVar, "newPicker");
            je9.this.s.execute(new e(kVar, ys2Var));
        }

        @Override // xy8.f
        public void updateOobChannelAddresses(he9 he9Var, nw4 nw4Var) {
            updateOobChannelAddresses(he9Var, Collections.singletonList(nw4Var));
        }

        public /* synthetic */ u(je9 je9Var, a aVar) {
            this();
        }

        @Override // xy8.f
        public he9 createOobChannel(List<nw4> list, String str) {
            bqc.checkState(!je9.this.R, "Channel is terminated");
            long jCurrentTimeNanos = je9.this.q.currentTimeNanos();
            jy7 jy7VarAllocate = jy7.allocate("OobChannel", (String) null);
            jy7 jy7VarAllocate2 = jy7.allocate("Subchannel-OOB", str);
            vs1 vs1Var = new vs1(jy7VarAllocate, je9.this.r, jCurrentTimeNanos, "OobChannel for " + list);
            m3b m3bVar = je9.this.n;
            ScheduledExecutorService scheduledExecutorService = je9.this.j.getScheduledExecutorService();
            je9 je9Var = je9.this;
            nob nobVar = new nob(str, m3bVar, scheduledExecutorService, je9Var.s, je9Var.T.create(), vs1Var, je9.this.X, je9.this.q);
            vs1 vs1Var2 = je9.this.V;
            kx7.c.b.a description = new kx7.c.b.a().setDescription("Child OobChannel created");
            kx7.c.b.EnumC0479b enumC0479b = kx7.c.b.EnumC0479b.CT_INFO;
            vs1Var2.e(description.setSeverity(enumC0479b).setTimestampNanos(jCurrentTimeNanos).setChannelRef(nobVar).build());
            vs1 vs1Var3 = new vs1(jy7VarAllocate2, je9.this.r, jCurrentTimeNanos, "Subchannel for " + list);
            bz7 bz7Var = new bz7(list, str, je9.this.C, je9.this.z, je9.this.j, je9.this.j.getScheduledExecutorService(), je9.this.w, je9.this.s, new c(nobVar), je9.this.X, je9.this.T.create(), vs1Var3, jy7VarAllocate2, new ps1(vs1Var3, je9.this.q), je9.this.B);
            vs1Var.e(new kx7.c.b.a().setDescription("Child Subchannel created").setSeverity(enumC0479b).setTimestampNanos(jCurrentTimeNanos).setSubchannelRef(bz7Var).build());
            je9.this.X.addSubchannel(nobVar);
            je9.this.X.addSubchannel(bz7Var);
            nobVar.g(bz7Var);
            je9.this.s.execute(new a(nobVar));
            return nobVar;
        }

        @Override // xy8.f
        public j5 createSubchannel(xy8.b bVar) {
            je9.this.s.throwIfNotInThisSynchronizationContext();
            bqc.checkState(!je9.this.Q, "Channel is being terminated");
            return je9.this.new z(bVar);
        }

        @Override // xy8.f
        public void updateOobChannelAddresses(he9 he9Var, List<nw4> list) {
            bqc.checkArgument(he9Var instanceof nob, "channel must have been returned from createOobChannel");
            ((nob) he9Var).h(list);
        }

        @Override // xy8.f
        public ie9<?> createResolvingOobChannelBuilder(String str, ds1 ds1Var) {
            bqc.checkNotNull(ds1Var, "channelCreds");
            bqc.checkState(!je9.this.R, "Channel is terminated");
            return new d(ds1Var, str).executor(je9.this.l).offloadExecutor(je9.this.p.a()).maxTraceEvents(je9.this.r).proxyDetector(je9.this.e.getProxyDetector()).userAgent(je9.this.C);
        }
    }

    public final class v extends yra.e {
        public final u a;
        public final yra b;

        public final class a implements Runnable {
            public final /* synthetic */ fhf a;

            public a(fhf fhfVar) {
                this.a = fhfVar;
            }

            @Override // java.lang.Runnable
            public void run() {
                v.this.handleErrorInSyncContext(this.a);
            }
        }

        public final class b implements Runnable {
            public final /* synthetic */ yra.g a;

            public b(yra.g gVar) {
                this.a = gVar;
            }

            @Override // java.lang.Runnable
            public void run() {
                oe9 oe9Var;
                if (je9.this.D != v.this.b) {
                    return;
                }
                List<nw4> addresses = this.a.getAddresses();
                os1 os1Var = je9.this.W;
                os1.a aVar = os1.a.DEBUG;
                os1Var.log(aVar, "Resolved address: {0}, config={1}", addresses, this.a.getAttributes());
                x xVar = je9.this.Z;
                x xVar2 = x.SUCCESS;
                if (xVar != xVar2) {
                    je9.this.W.log(os1.a.INFO, "Address resolved: {0}", addresses);
                    je9.this.Z = xVar2;
                }
                yra.c serviceConfig = this.a.getServiceConfig();
                pqd.b bVar = (pqd.b) this.a.getAttributes().get(pqd.e);
                qx7 qx7Var = (qx7) this.a.getAttributes().get(qx7.a);
                oe9 oe9Var2 = (serviceConfig == null || serviceConfig.getConfig() == null) ? null : (oe9) serviceConfig.getConfig();
                fhf error = serviceConfig != null ? serviceConfig.getError() : null;
                if (je9.this.d0) {
                    if (oe9Var2 != null) {
                        if (qx7Var != null) {
                            je9.this.Y.f(qx7Var);
                            if (oe9Var2.c() != null) {
                                je9.this.W.log(aVar, "Method configs in service config will be discarded due to presence ofconfig-selector");
                            }
                        } else {
                            je9.this.Y.f(oe9Var2.c());
                        }
                    } else if (je9.this.b0 != null) {
                        oe9Var2 = je9.this.b0;
                        je9.this.Y.f(oe9Var2.c());
                        je9.this.W.log(os1.a.INFO, "Received no service config, using default service config");
                    } else if (error == null) {
                        oe9Var2 = je9.u0;
                        je9.this.Y.f(null);
                    } else {
                        if (!je9.this.c0) {
                            je9.this.W.log(os1.a.INFO, "Fallback to error due to invalid first service config without default config");
                            v.this.onError(serviceConfig.getError());
                            if (bVar != null) {
                                bVar.resolutionAttempted(serviceConfig.getError());
                                return;
                            }
                            return;
                        }
                        oe9Var2 = je9.this.a0;
                    }
                    if (!oe9Var2.equals(je9.this.a0)) {
                        je9.this.W.log(os1.a.INFO, "Service config changed{0}", oe9Var2 == je9.u0 ? " to empty" : "");
                        je9.this.a0 = oe9Var2;
                        je9.this.l0.a = oe9Var2.g();
                    }
                    try {
                        je9.this.c0 = true;
                    } catch (RuntimeException e) {
                        je9.n0.log(Level.WARNING, "[" + je9.this.getLogId() + "] Unexpected exception from parsing service config", (Throwable) e);
                    }
                    oe9Var = oe9Var2;
                } else {
                    if (oe9Var2 != null) {
                        je9.this.W.log(os1.a.INFO, "Service config from name resolver discarded by channel settings");
                    }
                    oe9Var = je9.this.b0 == null ? je9.u0 : je9.this.b0;
                    if (qx7Var != null) {
                        je9.this.W.log(os1.a.INFO, "Config selector from name resolver discarded by channel settings");
                    }
                    je9.this.Y.f(oe9Var.c());
                }
                cc0 attributes = this.a.getAttributes();
                v vVar = v.this;
                if (vVar.a == je9.this.F) {
                    cc0.b bVarDiscard = attributes.toBuilder().discard(qx7.a);
                    Map<String, ?> mapD = oe9Var.d();
                    if (mapD != null) {
                        bVarDiscard.set(xy8.b, mapD).build();
                    }
                    fhf fhfVarG = v.this.a.a.g(xy8.i.newBuilder().setAddresses(addresses).setAttributes(bVarDiscard.build()).setLoadBalancingPolicyConfig(oe9Var.e()).build());
                    if (bVar != null) {
                        bVar.resolutionAttempted(fhfVarG);
                    }
                }
            }
        }

        public v(u uVar, yra yraVar) {
            this.a = (u) bqc.checkNotNull(uVar, "helperImpl");
            this.b = (yra) bqc.checkNotNull(yraVar, "resolver");
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void handleErrorInSyncContext(fhf fhfVar) {
            je9.n0.log(Level.WARNING, "[{0}] Failed to resolve name. status={1}", new Object[]{je9.this.getLogId(), fhfVar});
            je9.this.Y.d();
            x xVar = je9.this.Z;
            x xVar2 = x.ERROR;
            if (xVar != xVar2) {
                je9.this.W.log(os1.a.WARNING, "Failed to resolve name: {0}", fhfVar);
                je9.this.Z = xVar2;
            }
            if (this.a != je9.this.F) {
                return;
            }
            this.a.a.b(fhfVar);
        }

        @Override // yra.e, yra.f
        public void onError(fhf fhfVar) {
            bqc.checkArgument(!fhfVar.isOk(), "the error status must not be OK");
            je9.this.s.execute(new a(fhfVar));
        }

        @Override // yra.e
        public void onResult(yra.g gVar) {
            je9.this.s.execute(new b(gVar));
        }
    }

    public class w extends as1 {
        public final AtomicReference<qx7> a;
        public final String b;
        public final as1 c;

        public class a extends as1 {
            public a() {
            }

            @Override // defpackage.as1
            public String authority() {
                return w.this.b;
            }

            @Override // defpackage.as1
            public <RequestT, ResponseT> l02<RequestT, ResponseT> newCall(hea<RequestT, ResponseT> heaVar, bm1 bm1Var) {
                return new m02(heaVar, je9.this.getCallExecutor(bm1Var), bm1Var, je9.this.l0, je9.this.R ? null : je9.this.i.getScheduledExecutorService(), je9.this.U, null).p(je9.this.t).o(je9.this.u).n(je9.this.v);
            }
        }

        public final class b implements Runnable {
            public b() {
            }

            @Override // java.lang.Runnable
            public void run() {
                if (je9.this.J == null) {
                    if (w.this.a.get() == je9.v0) {
                        w.this.a.set(null);
                    }
                    je9.this.N.b(je9.s0);
                }
            }
        }

        public final class c implements Runnable {
            public c() {
            }

            @Override // java.lang.Runnable
            public void run() {
                if (w.this.a.get() == je9.v0) {
                    w.this.a.set(null);
                }
                if (je9.this.J != null) {
                    Iterator it = je9.this.J.iterator();
                    while (it.hasNext()) {
                        ((g) it.next()).cancel("Channel is forcefully shutdown", (Throwable) null);
                    }
                }
                je9.this.N.c(je9.r0);
            }
        }

        public class d implements Runnable {
            public d() {
            }

            @Override // java.lang.Runnable
            public void run() {
                je9.this.v0();
            }
        }

        /* JADX INFO: Add missing generic type declarations: [ReqT, RespT] */
        public class e<ReqT, RespT> extends l02<ReqT, RespT> {
            public e() {
            }

            @Override // defpackage.l02
            public void cancel(@i1b String str, @i1b Throwable th) {
            }

            @Override // defpackage.l02
            public void halfClose() {
            }

            @Override // defpackage.l02
            public void request(int i) {
            }

            @Override // defpackage.l02
            public void sendMessage(ReqT reqt) {
            }

            @Override // defpackage.l02
            public void start(l02.a<RespT> aVar, bda bdaVar) {
                aVar.onClose(je9.s0, new bda());
            }
        }

        public class f implements Runnable {
            public final /* synthetic */ g a;

            public f(g gVar) {
                this.a = gVar;
            }

            @Override // java.lang.Runnable
            public void run() {
                if (w.this.a.get() != je9.v0) {
                    this.a.g();
                    return;
                }
                if (je9.this.J == null) {
                    je9.this.J = new LinkedHashSet();
                    je9 je9Var = je9.this;
                    je9Var.k0.updateObjectInUse(je9Var.K, true);
                }
                je9.this.J.add(this.a);
            }
        }

        public final class g<ReqT, RespT> extends sw3<ReqT, RespT> {
            public final ax2 m;
            public final hea<ReqT, RespT> n;
            public final bm1 o;
            public final long p;

            public class a implements Runnable {
                public final /* synthetic */ Runnable a;

                public a(Runnable runnable) {
                    this.a = runnable;
                }

                @Override // java.lang.Runnable
                public void run() {
                    this.a.run();
                    g gVar = g.this;
                    je9.this.s.execute(new b());
                }
            }

            public final class b implements Runnable {
                public b() {
                }

                @Override // java.lang.Runnable
                public void run() {
                    if (je9.this.J != null) {
                        je9.this.J.remove(g.this);
                        if (je9.this.J.isEmpty()) {
                            je9 je9Var = je9.this;
                            je9Var.k0.updateObjectInUse(je9Var.K, false);
                            je9.this.J = null;
                            if (je9.this.O.get()) {
                                je9.this.N.b(je9.s0);
                            }
                        }
                    }
                }
            }

            public g(ax2 ax2Var, hea<ReqT, RespT> heaVar, bm1 bm1Var) {
                super(je9.this.getCallExecutor(bm1Var), je9.this.k, bm1Var.getDeadline());
                this.m = ax2Var;
                this.n = heaVar;
                this.o = bm1Var;
                this.p = je9.this.i0.nanoTime();
            }

            @Override // defpackage.sw3
            public void e() {
                super.e();
                je9.this.s.execute(new b());
            }

            public void g() {
                ax2 ax2VarAttach = this.m.attach();
                try {
                    l02<ReqT, RespT> l02VarNewClientCall = w.this.newClientCall(this.n, this.o.withOption(f22.a, Long.valueOf(je9.this.i0.nanoTime() - this.p)));
                    this.m.detach(ax2VarAttach);
                    Runnable call = setCall(l02VarNewClientCall);
                    if (call == null) {
                        je9.this.s.execute(new b());
                    } else {
                        je9.this.getCallExecutor(this.o).execute(new a(call));
                    }
                } catch (Throwable th) {
                    this.m.detach(ax2VarAttach);
                    throw th;
                }
            }
        }

        public /* synthetic */ w(je9 je9Var, String str, a aVar) {
            this(str);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public <ReqT, RespT> l02<ReqT, RespT> newClientCall(hea<ReqT, RespT> heaVar, bm1 bm1Var) {
            qx7 qx7Var = this.a.get();
            if (qx7Var == null) {
                return this.c.newCall(heaVar, bm1Var);
            }
            if (!(qx7Var instanceof oe9.c)) {
                return new p(qx7Var, this.c, je9.this.l, heaVar, bm1Var);
            }
            oe9.b bVarF = ((oe9.c) qx7Var).b.f(heaVar);
            if (bVarF != null) {
                bm1Var = bm1Var.withOption(oe9.b.g, bVarF);
            }
            return this.c.newCall(heaVar, bm1Var);
        }

        @Override // defpackage.as1
        public String authority() {
            return this.b;
        }

        public void d() {
            if (this.a.get() == je9.v0) {
                f(null);
            }
        }

        public void e() {
            je9.this.s.execute(new c());
        }

        public void f(@i1b qx7 qx7Var) {
            qx7 qx7Var2 = this.a.get();
            this.a.set(qx7Var);
            if (qx7Var2 != je9.v0 || je9.this.J == null) {
                return;
            }
            Iterator it = je9.this.J.iterator();
            while (it.hasNext()) {
                ((g) it.next()).g();
            }
        }

        @Override // defpackage.as1
        public <ReqT, RespT> l02<ReqT, RespT> newCall(hea<ReqT, RespT> heaVar, bm1 bm1Var) {
            if (this.a.get() != je9.v0) {
                return newClientCall(heaVar, bm1Var);
            }
            je9.this.s.execute(new d());
            if (this.a.get() != je9.v0) {
                return newClientCall(heaVar, bm1Var);
            }
            if (je9.this.O.get()) {
                return new e();
            }
            g gVar = new g(ax2.current(), heaVar, bm1Var);
            je9.this.s.execute(new f(gVar));
            return gVar;
        }

        public void shutdown() {
            je9.this.s.execute(new b());
        }

        private w(String str) {
            this.a = new AtomicReference<>(je9.v0);
            this.c = new a();
            this.b = (String) bqc.checkNotNull(str, "authority");
        }
    }

    public enum x {
        NO_RESOLUTION,
        SUCCESS,
        ERROR
    }

    public static final class y implements ScheduledExecutorService {
        public final ScheduledExecutorService a;

        public /* synthetic */ y(ScheduledExecutorService scheduledExecutorService, a aVar) {
            this(scheduledExecutorService);
        }

        @Override // java.util.concurrent.ExecutorService
        public boolean awaitTermination(long j, TimeUnit timeUnit) throws InterruptedException {
            return this.a.awaitTermination(j, timeUnit);
        }

        @Override // java.util.concurrent.Executor
        public void execute(Runnable runnable) {
            this.a.execute(runnable);
        }

        @Override // java.util.concurrent.ExecutorService
        public <T> List<Future<T>> invokeAll(Collection<? extends Callable<T>> collection) throws InterruptedException {
            return this.a.invokeAll(collection);
        }

        @Override // java.util.concurrent.ExecutorService
        public <T> T invokeAny(Collection<? extends Callable<T>> collection) throws ExecutionException, InterruptedException {
            return (T) this.a.invokeAny(collection);
        }

        @Override // java.util.concurrent.ExecutorService
        public boolean isShutdown() {
            return this.a.isShutdown();
        }

        @Override // java.util.concurrent.ExecutorService
        public boolean isTerminated() {
            return this.a.isTerminated();
        }

        @Override // java.util.concurrent.ScheduledExecutorService
        public <V> ScheduledFuture<V> schedule(Callable<V> callable, long j, TimeUnit timeUnit) {
            return this.a.schedule(callable, j, timeUnit);
        }

        @Override // java.util.concurrent.ScheduledExecutorService
        public ScheduledFuture<?> scheduleAtFixedRate(Runnable runnable, long j, long j2, TimeUnit timeUnit) {
            return this.a.scheduleAtFixedRate(runnable, j, j2, timeUnit);
        }

        @Override // java.util.concurrent.ScheduledExecutorService
        public ScheduledFuture<?> scheduleWithFixedDelay(Runnable runnable, long j, long j2, TimeUnit timeUnit) {
            return this.a.scheduleWithFixedDelay(runnable, j, j2, timeUnit);
        }

        @Override // java.util.concurrent.ExecutorService
        public void shutdown() {
            throw new UnsupportedOperationException("Restricted: shutdown() is not allowed");
        }

        @Override // java.util.concurrent.ExecutorService
        public List<Runnable> shutdownNow() {
            throw new UnsupportedOperationException("Restricted: shutdownNow() is not allowed");
        }

        @Override // java.util.concurrent.ExecutorService
        public <T> Future<T> submit(Callable<T> callable) {
            return this.a.submit(callable);
        }

        private y(ScheduledExecutorService scheduledExecutorService) {
            this.a = (ScheduledExecutorService) bqc.checkNotNull(scheduledExecutorService, "delegate");
        }

        @Override // java.util.concurrent.ExecutorService
        public <T> List<Future<T>> invokeAll(Collection<? extends Callable<T>> collection, long j, TimeUnit timeUnit) throws InterruptedException {
            return this.a.invokeAll(collection, j, timeUnit);
        }

        @Override // java.util.concurrent.ExecutorService
        public <T> T invokeAny(Collection<? extends Callable<T>> collection, long j, TimeUnit timeUnit) throws ExecutionException, InterruptedException, TimeoutException {
            return (T) this.a.invokeAny(collection, j, timeUnit);
        }

        @Override // java.util.concurrent.ScheduledExecutorService
        public ScheduledFuture<?> schedule(Runnable runnable, long j, TimeUnit timeUnit) {
            return this.a.schedule(runnable, j, timeUnit);
        }

        @Override // java.util.concurrent.ExecutorService
        public Future<?> submit(Runnable runnable) {
            return this.a.submit(runnable);
        }

        @Override // java.util.concurrent.ExecutorService
        public <T> Future<T> submit(Runnable runnable, T t) {
            return this.a.submit(runnable, t);
        }
    }

    public final class z extends j5 {
        public final xy8.b a;
        public final jy7 b;
        public final ps1 c;
        public final vs1 d;
        public List<nw4> e;
        public bz7 f;
        public boolean g;
        public boolean h;
        public xsf.d i;

        public final class a extends bz7.l {
            public final /* synthetic */ xy8.l a;

            public a(xy8.l lVar) {
                this.a = lVar;
            }

            @Override // bz7.l
            public void a(bz7 bz7Var) {
                je9.this.k0.updateObjectInUse(bz7Var, true);
            }

            @Override // bz7.l
            public void b(bz7 bz7Var) {
                je9.this.k0.updateObjectInUse(bz7Var, false);
            }

            @Override // bz7.l
            public void c(bz7 bz7Var, zs2 zs2Var) {
                bqc.checkState(this.a != null, "listener is null");
                this.a.onSubchannelState(zs2Var);
            }

            @Override // bz7.l
            public void d(bz7 bz7Var) {
                je9.this.I.remove(bz7Var);
                je9.this.X.removeSubchannel(bz7Var);
                je9.this.maybeTerminateChannel();
            }
        }

        public final class b implements Runnable {
            public b() {
            }

            @Override // java.lang.Runnable
            public void run() {
                z.this.f.shutdown(je9.t0);
            }
        }

        public z(xy8.b bVar) {
            bqc.checkNotNull(bVar, com.blankj.utilcode.util.f.y);
            this.e = bVar.getAddresses();
            if (je9.this.c != null) {
                bVar = bVar.toBuilder().setAddresses(stripOverrideAuthorityAttributes(bVar.getAddresses())).build();
            }
            this.a = bVar;
            jy7 jy7VarAllocate = jy7.allocate("Subchannel", je9.this.authority());
            this.b = jy7VarAllocate;
            vs1 vs1Var = new vs1(jy7VarAllocate, je9.this.r, je9.this.q.currentTimeNanos(), "Subchannel for " + bVar.getAddresses());
            this.d = vs1Var;
            this.c = new ps1(vs1Var, je9.this.q);
        }

        private List<nw4> stripOverrideAuthorityAttributes(List<nw4> list) {
            ArrayList arrayList = new ArrayList();
            for (nw4 nw4Var : list) {
                arrayList.add(new nw4(nw4Var.getAddresses(), nw4Var.getAttributes().toBuilder().discard(nw4.d).build()));
            }
            return Collections.unmodifiableList(arrayList);
        }

        @Override // defpackage.j5
        public ey7<kx7.b> a() {
            bqc.checkState(this.g, "not started");
            return this.f;
        }

        @Override // xy8.j
        public as1 asChannel() {
            bqc.checkState(this.g, "not started");
            return new aof(this.f, je9.this.o.a(), je9.this.i.getScheduledExecutorService(), je9.this.T.create(), new AtomicReference(null));
        }

        @Override // xy8.j
        public List<nw4> getAllAddresses() {
            je9.this.s.throwIfNotInThisSynchronizationContext();
            bqc.checkState(this.g, "not started");
            return this.e;
        }

        @Override // xy8.j
        public cc0 getAttributes() {
            return this.a.getAttributes();
        }

        @Override // xy8.j
        public os1 getChannelLogger() {
            return this.c;
        }

        @Override // xy8.j
        public Object getInternalSubchannel() {
            bqc.checkState(this.g, "Subchannel is not started");
            return this.f;
        }

        @Override // xy8.j
        public void requestConnection() {
            je9.this.s.throwIfNotInThisSynchronizationContext();
            bqc.checkState(this.g, "not started");
            this.f.obtainActiveTransport();
        }

        @Override // xy8.j
        public void shutdown() {
            xsf.d dVar;
            je9.this.s.throwIfNotInThisSynchronizationContext();
            if (this.f == null) {
                this.h = true;
                return;
            }
            if (!this.h) {
                this.h = true;
            } else {
                if (!je9.this.Q || (dVar = this.i) == null) {
                    return;
                }
                dVar.cancel();
                this.i = null;
            }
            if (je9.this.Q) {
                this.f.shutdown(je9.s0);
            } else {
                this.i = je9.this.s.schedule(new x49(new b()), 5L, TimeUnit.SECONDS, je9.this.i.getScheduledExecutorService());
            }
        }

        @Override // xy8.j
        public void start(xy8.l lVar) {
            je9.this.s.throwIfNotInThisSynchronizationContext();
            bqc.checkState(!this.g, "already started");
            bqc.checkState(!this.h, "already shutdown");
            bqc.checkState(!je9.this.Q, "Channel is being terminated");
            this.g = true;
            bz7 bz7Var = new bz7(this.a.getAddresses(), je9.this.authority(), je9.this.C, je9.this.z, je9.this.i, je9.this.i.getScheduledExecutorService(), je9.this.w, je9.this.s, new a(lVar), je9.this.X, je9.this.T.create(), this.d, this.b, this.c, je9.this.B);
            je9.this.V.e(new kx7.c.b.a().setDescription("Child Subchannel started").setSeverity(kx7.c.b.EnumC0479b.CT_INFO).setTimestampNanos(je9.this.q.currentTimeNanos()).setSubchannelRef(bz7Var).build());
            this.f = bz7Var;
            je9.this.X.addSubchannel(bz7Var);
            je9.this.I.add(bz7Var);
        }

        public String toString() {
            return this.b.toString();
        }

        @Override // xy8.j
        public void updateAddresses(List<nw4> list) {
            je9.this.s.throwIfNotInThisSynchronizationContext();
            this.e = list;
            if (je9.this.c != null) {
                list = stripOverrideAuthorityAttributes(list);
            }
            this.f.updateAddresses(list);
        }
    }

    static {
        fhf fhfVar = fhf.t;
        r0 = fhfVar.withDescription("Channel shutdownNow invoked");
        s0 = fhfVar.withDescription("Channel shutdown invoked");
        t0 = fhfVar.withDescription("Subchannel shutdown invoked");
        u0 = oe9.a();
        v0 = new a();
        w0 = new n();
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public je9(ke9 ke9Var, h22 h22Var, sm0.a aVar, m3b<? extends Executor> m3bVar, qqf<vhf> qqfVar, List<s12> list, jbg jbgVar) {
        a aVar2;
        xsf xsfVar = new xsf(new l());
        this.s = xsfVar;
        this.y = new at2();
        this.I = new HashSet(16, 0.75f);
        this.K = new Object();
        this.L = new HashSet(1, 0.75f);
        a aVar3 = null;
        this.N = new a0(this, aVar3);
        this.O = new AtomicBoolean(false);
        this.S = new CountDownLatch(1);
        this.Z = x.NO_RESOLUTION;
        this.a0 = u0;
        this.c0 = false;
        this.e0 = new bqd.u();
        this.i0 = ii3.getSystemTicker();
        q qVar = new q(this, aVar3);
        this.j0 = qVar;
        this.k0 = new s(this, aVar3);
        this.l0 = new o(this, aVar3);
        String str = (String) bqc.checkNotNull(ke9Var.f, "target");
        this.b = str;
        jy7 jy7VarAllocate = jy7.allocate("Channel", str);
        this.a = jy7VarAllocate;
        this.q = (jbg) bqc.checkNotNull(jbgVar, "timeProvider");
        m3b<? extends Executor> m3bVar2 = (m3b) bqc.checkNotNull(ke9Var.a, "executorPool");
        this.m = m3bVar2;
        Executor executor = (Executor) bqc.checkNotNull(m3bVar2.getObject(), "executor");
        this.l = executor;
        this.h = ke9Var.g;
        this.g = h22Var;
        r rVar = new r((m3b) bqc.checkNotNull(ke9Var.b, "offloadExecutorPool"));
        this.p = rVar;
        am1 am1Var = new am1(h22Var, ke9Var.h, rVar);
        this.i = am1Var;
        this.j = new am1(h22Var, null, rVar);
        y yVar = new y(am1Var.getScheduledExecutorService(), aVar3);
        this.k = yVar;
        this.r = ke9Var.w;
        vs1 vs1Var = new vs1(jy7VarAllocate, ke9Var.w, jbgVar.currentTimeNanos(), "Channel for '" + str + "'");
        this.V = vs1Var;
        ps1 ps1Var = new ps1(vs1Var, jbgVar);
        this.W = ps1Var;
        m0d m0dVar = ke9Var.A;
        m0dVar = m0dVar == null ? b07.F : m0dVar;
        boolean z2 = ke9Var.u;
        this.h0 = z2;
        gh0 gh0Var = new gh0(ke9Var.l);
        this.f = gh0Var;
        bsa bsaVar = ke9Var.d;
        this.d = bsaVar;
        s3e s3eVar = new s3e(z2, ke9Var.q, ke9Var.r, gh0Var);
        String str2 = ke9Var.k;
        this.c = str2;
        yra.b bVarBuild = yra.b.newBuilder().setDefaultPort(ke9Var.b()).setProxyDetector(m0dVar).setSynchronizationContext(xsfVar).setScheduledExecutorService(yVar).setServiceConfigParser(s3eVar).setChannelLogger(ps1Var).setOffloadExecutor(rVar).setOverrideAuthority(str2).build();
        this.e = bVarBuild;
        this.D = x0(str, str2, bsaVar, bVarBuild, am1Var.getSupportedSocketAddressTypes());
        this.n = (m3b) bqc.checkNotNull(m3bVar, "balancerRpcExecutorPool");
        this.o = new r(m3bVar);
        tw3 tw3Var = new tw3(executor, xsfVar);
        this.M = tw3Var;
        tw3Var.start(qVar);
        this.z = aVar;
        Map<String, ?> map = ke9Var.x;
        if (map != null) {
            yra.c serviceConfig = s3eVar.parseServiceConfig(map);
            bqc.checkState(serviceConfig.getError() == null, "Default config is invalid: %s", serviceConfig.getError());
            oe9 oe9Var = (oe9) serviceConfig.getConfig();
            this.b0 = oe9Var;
            this.a0 = oe9Var;
            aVar2 = null;
        } else {
            aVar2 = null;
            this.b0 = null;
        }
        boolean z3 = ke9Var.y;
        this.d0 = z3;
        w wVar = new w(this, this.D.getServiceAuthority(), aVar2);
        this.Y = wVar;
        zz0 zz0Var = ke9Var.z;
        this.A = t12.intercept(zz0Var != null ? zz0Var.wrapChannel(wVar) : wVar, list);
        this.B = new ArrayList(ke9Var.e);
        this.w = (qqf) bqc.checkNotNull(qqfVar, "stopwatchSupplier");
        long j2 = ke9Var.p;
        if (j2 == -1) {
            this.x = j2;
        } else {
            bqc.checkArgument(j2 >= ke9.O, "invalid idleTimeoutMillis %s", j2);
            this.x = ke9Var.p;
        }
        this.m0 = new cnd(new t(this, null), xsfVar, am1Var.getScheduledExecutorService(), qqfVar.get());
        this.t = ke9Var.m;
        this.u = (gk3) bqc.checkNotNull(ke9Var.n, "decompressorRegistry");
        this.v = (no2) bqc.checkNotNull(ke9Var.o, "compressorRegistry");
        this.C = ke9Var.j;
        this.g0 = ke9Var.s;
        this.f0 = ke9Var.t;
        c cVar = new c(jbgVar);
        this.T = cVar;
        this.U = cVar.create();
        kx7 kx7Var = (kx7) bqc.checkNotNull(ke9Var.v);
        this.X = kx7Var;
        kx7Var.addRootChannel(this);
        if (z3) {
            return;
        }
        if (this.b0 != null) {
            ps1Var.log(os1.a.INFO, "Service config look-up disabled, using default service config");
        }
        this.c0 = true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void cancelIdleTimer(boolean z2) {
        this.m0.i(z2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void enterIdleMode() {
        shutdownNameResolverAndLoadBalancer(true);
        this.M.j(null);
        this.W.log(os1.a.INFO, "Entering IDLE state");
        this.y.b(ys2.IDLE);
        if (this.k0.anyObjectInUse(this.K, this.M)) {
            v0();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Executor getCallExecutor(bm1 bm1Var) {
        Executor executor = bm1Var.getExecutor();
        return executor == null ? this.l : executor;
    }

    private static yra getNameResolver(String str, bsa bsaVar, yra.b bVar, Collection<Class<? extends SocketAddress>> collection) {
        URI uri;
        StringBuilder sb = new StringBuilder();
        try {
            uri = new URI(str);
        } catch (URISyntaxException e2) {
            sb.append(e2.getMessage());
            uri = null;
        }
        asa providerForScheme = uri != null ? bsaVar.getProviderForScheme(uri.getScheme()) : null;
        String str2 = "";
        if (providerForScheme == null && !o0.matcher(str).matches()) {
            try {
                uri = new URI(bsaVar.getDefaultScheme(), "", rc4.b + str, null);
                providerForScheme = bsaVar.getProviderForScheme(uri.getScheme());
            } catch (URISyntaxException e3) {
                throw new IllegalArgumentException(e3);
            }
        }
        if (providerForScheme == null) {
            if (sb.length() > 0) {
                str2 = " (" + ((Object) sb) + wja.d;
            }
            throw new IllegalArgumentException(String.format("Could not find a NameResolverProvider for %s%s", str, str2));
        }
        if (collection != null && !collection.containsAll(providerForScheme.getProducedSocketAddressTypes())) {
            throw new IllegalArgumentException(String.format("Address types of NameResolver '%s' for '%s' not supported by transport", uri.getScheme(), str));
        }
        yra yraVarNewNameResolver = providerForScheme.newNameResolver(uri, bVar);
        if (yraVarNewNameResolver != null) {
            return yraVarNewNameResolver;
        }
        if (sb.length() > 0) {
            str2 = " (" + ((Object) sb) + wja.d;
        }
        throw new IllegalArgumentException(String.format("cannot create a NameResolver for %s%s", str, str2));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void handleInternalSubchannelState(zs2 zs2Var) {
        if (zs2Var.getState() == ys2.TRANSIENT_FAILURE || zs2Var.getState() == ys2.IDLE) {
            refreshNameResolution();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void maybeShutdownNowSubchannels() {
        if (this.P) {
            Iterator<bz7> it = this.I.iterator();
            while (it.hasNext()) {
                it.next().shutdownNow(r0);
            }
            Iterator<nob> it2 = this.L.iterator();
            while (it2.hasNext()) {
                it2.next().c().shutdownNow(r0);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void maybeTerminateChannel() {
        if (!this.R && this.O.get() && this.I.isEmpty() && this.L.isEmpty()) {
            this.W.log(os1.a.INFO, "Terminated");
            this.X.removeRootChannel(this);
            this.m.returnObject(this.l);
            this.o.release();
            this.p.release();
            this.i.close();
            this.R = true;
            this.S.countDown();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void refreshNameResolution() {
        this.s.throwIfNotInThisSynchronizationContext();
        if (this.E) {
            this.D.refresh();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void rescheduleIdleTimer() {
        long j2 = this.x;
        if (j2 == -1) {
            return;
        }
        this.m0.k(j2, TimeUnit.MILLISECONDS);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void shutdownNameResolverAndLoadBalancer(boolean z2) {
        this.s.throwIfNotInThisSynchronizationContext();
        if (z2) {
            bqc.checkState(this.E, "nameResolver is not started");
            bqc.checkState(this.F != null, "lbHelper is null");
        }
        yra yraVar = this.D;
        if (yraVar != null) {
            yraVar.shutdown();
            this.E = false;
            if (z2) {
                this.D = x0(this.b, this.c, this.d, this.e, this.i.getSupportedSocketAddressTypes());
            } else {
                this.D = null;
            }
        }
        u uVar = this.F;
        if (uVar != null) {
            uVar.a.f();
            this.F = null;
        }
        this.G = null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void updateSubchannelPicker(xy8.k kVar) {
        this.G = kVar;
        this.M.j(kVar);
    }

    @nkh
    public static yra x0(String str, @i1b String str2, bsa bsaVar, yra.b bVar, Collection<Class<? extends SocketAddress>> collection) {
        pqd pqdVar = new pqd(getNameResolver(str, bsaVar, bVar, collection), new vm0(new c75.a(), bVar.getScheduledExecutorService(), bVar.getSynchronizationContext()), bVar.getSynchronizationContext());
        return str2 == null ? pqdVar : new m(pqdVar, str2);
    }

    @Override // defpackage.as1
    public String authority() {
        return this.A.authority();
    }

    @Override // defpackage.he9
    public boolean awaitTermination(long j2, TimeUnit timeUnit) throws InterruptedException {
        return this.S.await(j2, timeUnit);
    }

    @Override // defpackage.he9
    public void enterIdle() {
        this.s.execute(new f());
    }

    @Override // defpackage.hz7
    public jy7 getLogId() {
        return this.a;
    }

    @Override // defpackage.he9
    public ys2 getState(boolean z2) {
        ys2 ys2VarA = this.y.a();
        if (z2 && ys2VarA == ys2.IDLE) {
            this.s.execute(new g());
        }
        return ys2VarA;
    }

    @Override // defpackage.ey7
    public lx8<kx7.b> getStats() {
        xne xneVarCreate = xne.create();
        this.s.execute(new k(xneVarCreate));
        return xneVarCreate;
    }

    @Override // defpackage.he9
    public boolean isShutdown() {
        return this.O.get();
    }

    @Override // defpackage.he9
    public boolean isTerminated() {
        return this.R;
    }

    @Override // defpackage.as1
    public <ReqT, RespT> l02<ReqT, RespT> newCall(hea<ReqT, RespT> heaVar, bm1 bm1Var) {
        return this.A.newCall(heaVar, bm1Var);
    }

    @Override // defpackage.he9
    public void notifyWhenStateChanged(ys2 ys2Var, Runnable runnable) {
        this.s.execute(new d(runnable, ys2Var));
    }

    @Override // defpackage.he9
    public void resetConnectBackoff() {
        this.s.execute(new h());
    }

    public String toString() {
        return tia.toStringHelper(this).add("logId", this.a.getId()).add("target", this.b).toString();
    }

    @nkh
    public void v0() {
        this.s.throwIfNotInThisSynchronizationContext();
        if (this.O.get() || this.H) {
            return;
        }
        if (this.k0.isInUse()) {
            cancelIdleTimer(false);
        } else {
            rescheduleIdleTimer();
        }
        if (this.F != null) {
            return;
        }
        this.W.log(os1.a.INFO, "Exiting idle mode");
        u uVar = new u(this, null);
        uVar.a = this.f.newLoadBalancer(uVar);
        this.F = uVar;
        this.D.start((yra.e) new v(uVar, this.D));
        this.E = true;
    }

    @nkh
    public qx7 w0() {
        return (qx7) this.Y.a.get();
    }

    @nkh
    public boolean y0() {
        return this.H;
    }

    @nkh
    public void z0(Throwable th) {
        if (this.H) {
            return;
        }
        this.H = true;
        cancelIdleTimer(true);
        shutdownNameResolverAndLoadBalancer(false);
        updateSubchannelPicker(new e(th));
        this.Y.f(null);
        this.W.log(os1.a.ERROR, "PANIC! Entering TRANSIENT_FAILURE");
        this.y.b(ys2.TRANSIENT_FAILURE);
    }

    @Override // defpackage.he9
    public je9 shutdown() {
        this.W.log(os1.a.DEBUG, "shutdown() called");
        if (!this.O.compareAndSet(false, true)) {
            return this;
        }
        this.s.execute(new i());
        this.Y.shutdown();
        this.s.execute(new b());
        return this;
    }

    @Override // defpackage.he9
    public je9 shutdownNow() {
        this.W.log(os1.a.DEBUG, "shutdownNow() called");
        shutdown();
        this.Y.e();
        this.s.execute(new j());
        return this;
    }

    public final class a0 {
        public final Object a;

        @i07("lock")
        public Collection<d22> b;

        @i07("lock")
        public fhf c;

        private a0() {
            this.a = new Object();
            this.b = new HashSet();
        }

        @i1b
        public fhf a(bqd<?> bqdVar) {
            synchronized (this.a) {
                try {
                    fhf fhfVar = this.c;
                    if (fhfVar != null) {
                        return fhfVar;
                    }
                    this.b.add(bqdVar);
                    return null;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        public void b(fhf fhfVar) {
            synchronized (this.a) {
                try {
                    if (this.c != null) {
                        return;
                    }
                    this.c = fhfVar;
                    boolean zIsEmpty = this.b.isEmpty();
                    if (zIsEmpty) {
                        je9.this.M.shutdown(fhfVar);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        public void c(fhf fhfVar) {
            ArrayList arrayList;
            b(fhfVar);
            synchronized (this.a) {
                arrayList = new ArrayList(this.b);
            }
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                ((d22) it.next()).cancel(fhfVar);
            }
            je9.this.M.shutdownNow(fhfVar);
        }

        public void d(bqd<?> bqdVar) {
            fhf fhfVar;
            synchronized (this.a) {
                try {
                    this.b.remove(bqdVar);
                    if (this.b.isEmpty()) {
                        fhfVar = this.c;
                        this.b = new HashSet();
                    } else {
                        fhfVar = null;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            if (fhfVar != null) {
                je9.this.M.shutdown(fhfVar);
            }
        }

        public /* synthetic */ a0(je9 je9Var, a aVar) {
            this();
        }
    }
}
