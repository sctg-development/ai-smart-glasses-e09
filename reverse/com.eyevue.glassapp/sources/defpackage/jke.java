package defpackage;

import java.io.IOException;
import java.io.InputStream;
import java.net.InetSocketAddress;
import java.net.SocketAddress;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.Executor;
import java.util.concurrent.Future;
import java.util.concurrent.FutureTask;
import java.util.concurrent.TimeUnit;
import java.util.logging.Level;
import java.util.logging.Logger;

/* JADX INFO: loaded from: classes6.dex */
public final class jke extends wje implements ey7<kx7.j> {
    public static final Logger A = Logger.getLogger(jke.class.getName());
    public static final wke B = new d();
    public final m3b<? extends Executor> c;
    public Executor d;
    public final e27 e;
    public final e27 f;
    public final List<cle> g;
    public final lke[] h;
    public final long i;

    @i07("lock")
    public boolean j;

    @i07("lock")
    public boolean k;

    @i07("lock")
    public fhf l;

    @i07("lock")
    public boolean m;

    @i07("lock")
    public boolean n;
    public final vy7 o;

    @i07("lock")
    public boolean q;
    public final ax2 s;
    public final gk3 t;
    public final no2 u;
    public final zz0 v;
    public final kx7 w;
    public final fm1 x;
    public final ii3.c y;
    public final zje z;
    public final Object p = new Object();

    @i07("lock")
    public final Set<ble> r = new HashSet();
    public final jy7 b = jy7.allocate(mb7.C0, String.valueOf(getListenSocketsIgnoringLifecycle()));

    @nkh
    public static final class b implements Runnable {
        public final ax2.e a;
        public final Throwable b;

        public b(ax2.e eVar, Throwable th) {
            this.a = eVar;
            this.b = th;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.a.cancel(this.b);
        }
    }

    @nkh
    public static final class c implements wke {
        public final Executor a;
        public final Executor b;
        public final ax2.e c;
        public final vke d;
        public final rwf e;
        public wke f;

        public final class a extends ay2 {
            public final /* synthetic */ du8 b;
            public final /* synthetic */ fhf c;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(du8 du8Var, fhf fhfVar) {
                super(c.this.c);
                this.b = du8Var;
                this.c = fhfVar;
            }

            @Override // defpackage.ay2
            public void runInContext() {
                oyf oyfVarTraceTask = u6c.traceTask("ServerCallListener(app).closed");
                try {
                    u6c.attachTag(c.this.e);
                    u6c.linkIn(this.b);
                    c.this.getListener().closed(this.c);
                    if (oyfVarTraceTask != null) {
                        oyfVarTraceTask.close();
                    }
                } catch (Throwable th) {
                    if (oyfVarTraceTask != null) {
                        try {
                            oyfVarTraceTask.close();
                        } catch (Throwable th2) {
                            th.addSuppressed(th2);
                        }
                    }
                    throw th;
                }
            }
        }

        public final class b extends ay2 {
            public final /* synthetic */ du8 b;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public b(du8 du8Var) {
                super(c.this.c);
                this.b = du8Var;
            }

            @Override // defpackage.ay2
            public void runInContext() {
                try {
                    oyf oyfVarTraceTask = u6c.traceTask("ServerCallListener(app).halfClosed");
                    try {
                        u6c.attachTag(c.this.e);
                        u6c.linkIn(this.b);
                        c.this.getListener().halfClosed();
                        if (oyfVarTraceTask != null) {
                            oyfVarTraceTask.close();
                        }
                    } catch (Throwable th) {
                        if (oyfVarTraceTask != null) {
                            try {
                                oyfVarTraceTask.close();
                            } catch (Throwable th2) {
                                th.addSuppressed(th2);
                            }
                        }
                        throw th;
                    }
                } catch (Throwable th3) {
                    c.this.internalClose(th3);
                    throw th3;
                }
            }
        }

        /* JADX INFO: renamed from: jke$c$c, reason: collision with other inner class name */
        public final class C0449c extends ay2 {
            public final /* synthetic */ du8 b;
            public final /* synthetic */ pif.a c;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C0449c(du8 du8Var, pif.a aVar) {
                super(c.this.c);
                this.b = du8Var;
                this.c = aVar;
            }

            @Override // defpackage.ay2
            public void runInContext() {
                try {
                    oyf oyfVarTraceTask = u6c.traceTask("ServerCallListener(app).messagesAvailable");
                    try {
                        u6c.attachTag(c.this.e);
                        u6c.linkIn(this.b);
                        c.this.getListener().messagesAvailable(this.c);
                        if (oyfVarTraceTask != null) {
                            oyfVarTraceTask.close();
                        }
                    } catch (Throwable th) {
                        if (oyfVarTraceTask != null) {
                            try {
                                oyfVarTraceTask.close();
                            } catch (Throwable th2) {
                                th.addSuppressed(th2);
                            }
                        }
                        throw th;
                    }
                } catch (Throwable th3) {
                    c.this.internalClose(th3);
                    throw th3;
                }
            }
        }

        public final class d extends ay2 {
            public final /* synthetic */ du8 b;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public d(du8 du8Var) {
                super(c.this.c);
                this.b = du8Var;
            }

            @Override // defpackage.ay2
            public void runInContext() {
                try {
                    oyf oyfVarTraceTask = u6c.traceTask("ServerCallListener(app).onReady");
                    try {
                        u6c.attachTag(c.this.e);
                        u6c.linkIn(this.b);
                        c.this.getListener().onReady();
                        if (oyfVarTraceTask != null) {
                            oyfVarTraceTask.close();
                        }
                    } catch (Throwable th) {
                        if (oyfVarTraceTask != null) {
                            try {
                                oyfVarTraceTask.close();
                            } catch (Throwable th2) {
                                th.addSuppressed(th2);
                            }
                        }
                        throw th;
                    }
                } catch (Throwable th3) {
                    c.this.internalClose(th3);
                    throw th3;
                }
            }
        }

        public c(Executor executor, Executor executor2, vke vkeVar, ax2.e eVar, rwf rwfVar) {
            this.a = executor;
            this.b = executor2;
            this.d = vkeVar;
            this.c = eVar;
            this.e = rwfVar;
        }

        private void closedInternal(fhf fhfVar) {
            if (!fhfVar.isOk()) {
                Throwable cause = fhfVar.getCause();
                if (cause == null) {
                    cause = az7.asRuntimeException(fhf.f.withDescription("RPC cancelled"), null, false);
                }
                this.b.execute(new b(this.c, cause));
            }
            this.a.execute(new a(u6c.linkOut(), fhfVar));
        }

        /* JADX INFO: Access modifiers changed from: private */
        public wke getListener() {
            wke wkeVar = this.f;
            if (wkeVar != null) {
                return wkeVar;
            }
            throw new IllegalStateException("listener unset");
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void internalClose(Throwable th) {
            this.d.close(fhf.g.withDescription("Application error processing RPC").withCause(th), new bda());
        }

        @Override // defpackage.wke
        public void closed(fhf fhfVar) {
            oyf oyfVarTraceTask = u6c.traceTask("ServerStreamListener.closed");
            try {
                u6c.attachTag(this.e);
                closedInternal(fhfVar);
                if (oyfVarTraceTask != null) {
                    oyfVarTraceTask.close();
                }
            } catch (Throwable th) {
                if (oyfVarTraceTask != null) {
                    try {
                        oyfVarTraceTask.close();
                    } catch (Throwable th2) {
                        th.addSuppressed(th2);
                    }
                }
                throw th;
            }
        }

        @nkh
        public void e(wke wkeVar) {
            bqc.checkNotNull(wkeVar, "listener must not be null");
            bqc.checkState(this.f == null, "Listener already set");
            this.f = wkeVar;
        }

        @Override // defpackage.wke
        public void halfClosed() {
            oyf oyfVarTraceTask = u6c.traceTask("ServerStreamListener.halfClosed");
            try {
                u6c.attachTag(this.e);
                this.a.execute(new b(u6c.linkOut()));
                if (oyfVarTraceTask != null) {
                    oyfVarTraceTask.close();
                }
            } catch (Throwable th) {
                if (oyfVarTraceTask != null) {
                    try {
                        oyfVarTraceTask.close();
                    } catch (Throwable th2) {
                        th.addSuppressed(th2);
                    }
                }
                throw th;
            }
        }

        @Override // defpackage.pif
        public void messagesAvailable(pif.a aVar) {
            oyf oyfVarTraceTask = u6c.traceTask("ServerStreamListener.messagesAvailable");
            try {
                u6c.attachTag(this.e);
                this.a.execute(new C0449c(u6c.linkOut(), aVar));
                if (oyfVarTraceTask != null) {
                    oyfVarTraceTask.close();
                }
            } catch (Throwable th) {
                if (oyfVarTraceTask != null) {
                    try {
                        oyfVarTraceTask.close();
                    } catch (Throwable th2) {
                        th.addSuppressed(th2);
                    }
                }
                throw th;
            }
        }

        @Override // defpackage.pif
        public void onReady() {
            oyf oyfVarTraceTask = u6c.traceTask("ServerStreamListener.onReady");
            try {
                u6c.attachTag(this.e);
                this.a.execute(new d(u6c.linkOut()));
                if (oyfVarTraceTask != null) {
                    oyfVarTraceTask.close();
                }
            } catch (Throwable th) {
                if (oyfVarTraceTask != null) {
                    try {
                        oyfVarTraceTask.close();
                    } catch (Throwable th2) {
                        th.addSuppressed(th2);
                    }
                }
                throw th;
            }
        }
    }

    public static final class d implements wke {
        private d() {
        }

        @Override // defpackage.wke
        public void closed(fhf fhfVar) {
        }

        @Override // defpackage.wke
        public void halfClosed() {
        }

        @Override // defpackage.pif
        public void messagesAvailable(pif.a aVar) {
            while (true) {
                InputStream next = aVar.next();
                if (next == null) {
                    return;
                }
                try {
                    next.close();
                } catch (IOException e) {
                    while (true) {
                        InputStream next2 = aVar.next();
                        if (next2 == null) {
                            throw new RuntimeException(e);
                        }
                        try {
                            next2.close();
                        } catch (IOException e2) {
                            jke.A.log(Level.WARNING, "Exception closing stream", (Throwable) e2);
                        }
                    }
                }
            }
        }

        @Override // defpackage.pif
        public void onReady() {
        }
    }

    public final class e implements nke {
        private e() {
        }

        @Override // defpackage.nke
        public void serverShutdown() {
            synchronized (jke.this.p) {
                try {
                    if (jke.this.m) {
                        return;
                    }
                    ArrayList<ble> arrayList = new ArrayList(jke.this.r);
                    fhf fhfVar = jke.this.l;
                    jke.this.m = true;
                    for (ble bleVar : arrayList) {
                        if (fhfVar == null) {
                            bleVar.shutdown();
                        } else {
                            bleVar.shutdownNow(fhfVar);
                        }
                    }
                    synchronized (jke.this.p) {
                        jke.this.q = true;
                        jke.this.checkForTermination();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        @Override // defpackage.nke
        public dle transportCreated(ble bleVar) {
            synchronized (jke.this.p) {
                jke.this.r.add(bleVar);
            }
            f fVar = jke.this.new f(bleVar);
            fVar.init();
            return fVar;
        }
    }

    public final class f implements dle {
        public final ble a;
        public Future<?> b;
        public cc0 c;

        public class a implements Runnable {
            public a() {
            }

            @Override // java.lang.Runnable
            public void run() {
            }
        }

        public final class b extends ay2 {
            public final /* synthetic */ vke C;
            public final /* synthetic */ c F;
            public final /* synthetic */ ax2.e b;
            public final /* synthetic */ du8 c;
            public final /* synthetic */ rwf d;
            public final /* synthetic */ xne e;
            public final /* synthetic */ String f;
            public final /* synthetic */ bda m;

            public final class a implements ax2.g {
                public a() {
                }

                @Override // ax2.g
                public void cancelled(ax2 ax2Var) {
                    fhf fhfVarStatusFromCancelled = fy2.statusFromCancelled(ax2Var);
                    if (fhf.i.getCode().equals(fhfVarStatusFromCancelled.getCode())) {
                        b.this.C.cancel(fhfVarStatusFromCancelled);
                    }
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public b(ax2.e eVar, du8 du8Var, rwf rwfVar, xne xneVar, String str, bda bdaVar, vke vkeVar, c cVar) {
                super(eVar);
                this.b = eVar;
                this.c = du8Var;
                this.d = rwfVar;
                this.e = xneVar;
                this.f = str;
                this.m = bdaVar;
                this.C = vkeVar;
                this.F = cVar;
            }

            private void runInternal() {
                wke wkeVar = jke.B;
                if (this.e.isCancelled()) {
                    return;
                }
                try {
                    this.F.e(f.this.startWrappedCall(this.f, (e) np6.getDone(this.e), this.m));
                    this.b.addListener(new a(), sia.directExecutor());
                } catch (Throwable th) {
                    try {
                        this.C.close(fhf.fromThrowable(th), new bda());
                        this.b.cancel(null);
                        throw new IllegalStateException(th);
                    } catch (Throwable th2) {
                        this.F.e(wkeVar);
                        throw th2;
                    }
                }
            }

            @Override // defpackage.ay2
            public void runInContext() {
                oyf oyfVarTraceTask = u6c.traceTask("ServerTransportListener$HandleServerCall.startCall");
                try {
                    u6c.linkIn(this.c);
                    u6c.attachTag(this.d);
                    runInternal();
                    if (oyfVarTraceTask != null) {
                        oyfVarTraceTask.close();
                    }
                } catch (Throwable th) {
                    if (oyfVarTraceTask != null) {
                        try {
                            oyfVarTraceTask.close();
                        } catch (Throwable th2) {
                            th.addSuppressed(th2);
                        }
                    }
                    throw th;
                }
            }
        }

        public final class c extends ay2 {
            public final /* synthetic */ xne C;
            public final /* synthetic */ chf F;
            public final /* synthetic */ bda H;
            public final /* synthetic */ Executor L;
            public final /* synthetic */ ax2.e b;
            public final /* synthetic */ rwf c;
            public final /* synthetic */ du8 d;
            public final /* synthetic */ String e;
            public final /* synthetic */ vke f;
            public final /* synthetic */ c m;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public c(ax2.e eVar, rwf rwfVar, du8 du8Var, String str, vke vkeVar, c cVar, xne xneVar, chf chfVar, bda bdaVar, Executor executor) {
                super(eVar);
                this.b = eVar;
                this.c = rwfVar;
                this.d = du8Var;
                this.e = str;
                this.f = vkeVar;
                this.m = cVar;
                this.C = xneVar;
                this.F = chfVar;
                this.H = bdaVar;
                this.L = executor;
            }

            private <ReqT, RespT> e<ReqT, RespT> maySwitchExecutor(oke<ReqT, RespT> okeVar, vke vkeVar, bda bdaVar, ax2.e eVar, rwf rwfVar) {
                Executor executor;
                bke bkeVar = new bke(vkeVar, okeVar.getMethodDescriptor(), bdaVar, eVar, jke.this.t, jke.this.u, jke.this.x, rwfVar);
                if (jke.this.z != null && (executor = jke.this.z.getExecutor(bkeVar, bdaVar)) != null) {
                    ((vje) this.L).setExecutor(executor);
                }
                return f.this.new e<>(bkeVar, okeVar.getServerCallHandler());
            }

            private void runInternal() {
                try {
                    oke<?, ?> okeVarLookupMethod = jke.this.e.lookupMethod(this.e);
                    if (okeVarLookupMethod == null) {
                        okeVarLookupMethod = jke.this.f.lookupMethod(this.e, this.f.getAuthority());
                    }
                    if (okeVarLookupMethod != null) {
                        this.C.set(maySwitchExecutor(f.this.wrapMethod(this.f, okeVarLookupMethod, this.F), this.f, this.H, this.b, this.c));
                        return;
                    }
                    fhf fhfVarWithDescription = fhf.r.withDescription("Method not found: " + this.e);
                    this.m.e(jke.B);
                    this.f.close(fhfVarWithDescription, new bda());
                    this.b.cancel(null);
                    this.C.cancel(false);
                } catch (Throwable th) {
                    this.m.e(jke.B);
                    this.f.close(fhf.fromThrowable(th), new bda());
                    this.b.cancel(null);
                    this.C.cancel(false);
                    throw th;
                }
            }

            @Override // defpackage.ay2
            public void runInContext() {
                oyf oyfVarTraceTask = u6c.traceTask("ServerTransportListener$MethodLookup.startCall");
                try {
                    u6c.attachTag(this.c);
                    u6c.linkIn(this.d);
                    runInternal();
                    if (oyfVarTraceTask != null) {
                        oyfVarTraceTask.close();
                    }
                } catch (Throwable th) {
                    if (oyfVarTraceTask != null) {
                        try {
                            oyfVarTraceTask.close();
                        } catch (Throwable th2) {
                            th.addSuppressed(th2);
                        }
                    }
                    throw th;
                }
            }
        }

        public class d implements Runnable {
            public d() {
            }

            @Override // java.lang.Runnable
            public void run() {
                f.this.a.shutdownNow(fhf.f.withDescription("Handshake timeout exceeded"));
            }
        }

        public final class e<ReqT, RespT> {
            public bke<ReqT, RespT> a;
            public ake<ReqT, RespT> b;

            public e(bke<ReqT, RespT> bkeVar, ake<ReqT, RespT> akeVar) {
                this.a = bkeVar;
                this.b = akeVar;
            }
        }

        public f(ble bleVar) {
            this.a = bleVar;
        }

        private ax2.e createContext(bda bdaVar, chf chfVar) {
            Long l = (Long) bdaVar.get(b07.d);
            ax2 ax2VarWithValue = chfVar.serverFilterContext(jke.this.s).withValue(wy7.a, jke.this);
            return l == null ? ax2VarWithValue.withCancellation() : ax2VarWithValue.withDeadline(ii3.after(l.longValue(), TimeUnit.NANOSECONDS, jke.this.y), this.a.getScheduledExecutorService());
        }

        /* JADX INFO: Access modifiers changed from: private */
        public <WReqT, WRespT> wke startWrappedCall(String str, e<WReqT, WRespT> eVar, bda bdaVar) {
            yje.a<WReqT> aVarStartCall = eVar.b.startCall(eVar.a, bdaVar);
            if (aVarStartCall != null) {
                return eVar.a.e(aVarStartCall);
            }
            throw new NullPointerException("startCall() returned a null listener for method " + str);
        }

        private void streamCreatedInternal(vke vkeVar, String str, bda bdaVar, rwf rwfVar) {
            Executor vjeVar;
            if (jke.this.z == null && jke.this.d == sia.directExecutor()) {
                vjeVar = new jie();
                vkeVar.optimizeForDirectExecutor();
            } else {
                vjeVar = new vje(jke.this.d);
            }
            Executor executor = vjeVar;
            bda.i<String> iVar = b07.e;
            if (bdaVar.containsKey(iVar)) {
                String str2 = (String) bdaVar.get(iVar);
                fk3 fk3VarLookupDecompressor = jke.this.t.lookupDecompressor(str2);
                if (fk3VarLookupDecompressor == null) {
                    vkeVar.setListener(jke.B);
                    vkeVar.close(fhf.r.withDescription(String.format("Can't find decompressor for %s", str2)), new bda());
                    return;
                }
                vkeVar.setDecompressor(fk3VarLookupDecompressor);
            }
            chf chfVar = (chf) bqc.checkNotNull(vkeVar.statsTraceContext(), "statsTraceCtx not present from stream");
            ax2.e eVarCreateContext = createContext(bdaVar, chfVar);
            du8 du8VarLinkOut = u6c.linkOut();
            c cVar = new c(executor, jke.this.d, vkeVar, eVarCreateContext, rwfVar);
            vkeVar.setListener(cVar);
            xne xneVarCreate = xne.create();
            executor.execute(new c(eVarCreateContext, rwfVar, du8VarLinkOut, str, vkeVar, cVar, xneVarCreate, chfVar, bdaVar, executor));
            executor.execute(new b(eVarCreateContext, du8VarLinkOut, rwfVar, xneVarCreate, str, bdaVar, vkeVar, cVar));
        }

        /* JADX INFO: Access modifiers changed from: private */
        public <ReqT, RespT> oke<?, ?> wrapMethod(vke vkeVar, oke<ReqT, RespT> okeVar, chf chfVar) {
            chfVar.serverCallStarted(new cke(okeVar.getMethodDescriptor(), vkeVar.getAttributes(), vkeVar.getAuthority()));
            ake<ReqT, RespT> serverCallHandler = okeVar.getServerCallHandler();
            for (lke lkeVar : jke.this.h) {
                serverCallHandler = xy7.interceptCallHandlerCreate(lkeVar, serverCallHandler);
            }
            oke<ReqT, RespT> okeVarWithServerCallHandler = okeVar.withServerCallHandler(serverCallHandler);
            return jke.this.v == null ? okeVarWithServerCallHandler : jke.this.v.wrapMethodDefinition(okeVarWithServerCallHandler);
        }

        public void init() {
            if (jke.this.i != Long.MAX_VALUE) {
                this.b = this.a.getScheduledExecutorService().schedule(new d(), jke.this.i, TimeUnit.MILLISECONDS);
            } else {
                this.b = new FutureTask(new a(), null);
            }
            jke.this.w.addServerSocket(jke.this, this.a);
        }

        @Override // defpackage.dle
        public void streamCreated(vke vkeVar, String str, bda bdaVar) {
            rwf rwfVarCreateTag = u6c.createTag(str, vkeVar.streamId());
            oyf oyfVarTraceTask = u6c.traceTask("ServerTransportListener.streamCreated");
            try {
                u6c.attachTag(rwfVarCreateTag);
                streamCreatedInternal(vkeVar, str, bdaVar, rwfVarCreateTag);
                if (oyfVarTraceTask != null) {
                    oyfVarTraceTask.close();
                }
            } catch (Throwable th) {
                if (oyfVarTraceTask != null) {
                    try {
                        oyfVarTraceTask.close();
                    } catch (Throwable th2) {
                        th.addSuppressed(th2);
                    }
                }
                throw th;
            }
        }

        @Override // defpackage.dle
        public cc0 transportReady(cc0 cc0Var) {
            this.b.cancel(false);
            this.b = null;
            for (cle cleVar : jke.this.g) {
                cc0Var = (cc0) bqc.checkNotNull(cleVar.transportReady(cc0Var), "Filter %s returned null", cleVar);
            }
            this.c = cc0Var;
            return cc0Var;
        }

        @Override // defpackage.dle
        public void transportTerminated() {
            Future<?> future = this.b;
            if (future != null) {
                future.cancel(false);
                this.b = null;
            }
            Iterator it = jke.this.g.iterator();
            while (it.hasNext()) {
                ((cle) it.next()).transportTerminated(this.c);
            }
            jke.this.transportClosed(this.a);
        }
    }

    public jke(kke kkeVar, vy7 vy7Var, ax2 ax2Var) {
        this.c = (m3b) bqc.checkNotNull(kkeVar.g, "executorPool");
        this.e = (e27) bqc.checkNotNull(kkeVar.a.b(), "registryBuilder");
        this.f = (e27) bqc.checkNotNull(kkeVar.f, "fallbackRegistry");
        this.o = (vy7) bqc.checkNotNull(vy7Var, "transportServer");
        this.s = ((ax2) bqc.checkNotNull(ax2Var, "rootContext")).fork();
        this.t = kkeVar.h;
        this.u = kkeVar.i;
        this.g = Collections.unmodifiableList(new ArrayList(kkeVar.b));
        List<lke> list = kkeVar.c;
        this.h = (lke[]) list.toArray(new lke[list.size()]);
        this.i = kkeVar.j;
        this.v = kkeVar.q;
        kx7 kx7Var = kkeVar.r;
        this.w = kx7Var;
        this.x = kkeVar.s.create();
        this.y = (ii3.c) bqc.checkNotNull(kkeVar.k, "ticker");
        kx7Var.addServer(this);
        this.z = kkeVar.t;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void checkForTermination() {
        synchronized (this.p) {
            try {
                if (this.k && this.r.isEmpty() && this.q) {
                    if (this.n) {
                        throw new AssertionError("Server already terminated");
                    }
                    this.n = true;
                    this.w.removeServer(this);
                    Executor executor = this.d;
                    if (executor != null) {
                        this.d = this.c.returnObject(executor);
                    }
                    this.p.notifyAll();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private List<SocketAddress> getListenSocketsIgnoringLifecycle() {
        List<SocketAddress> listUnmodifiableList;
        synchronized (this.p) {
            listUnmodifiableList = Collections.unmodifiableList(this.o.getListenSocketAddresses());
        }
        return listUnmodifiableList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void transportClosed(ble bleVar) {
        synchronized (this.p) {
            try {
                if (!this.r.remove(bleVar)) {
                    throw new AssertionError("Transport already removed");
                }
                this.w.removeServerSocket(this, bleVar);
                checkForTermination();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.wje
    public boolean awaitTermination(long j, TimeUnit timeUnit) throws InterruptedException {
        boolean z;
        synchronized (this.p) {
            try {
                long jNanoTime = System.nanoTime() + timeUnit.toNanos(j);
                while (!this.n) {
                    long jNanoTime2 = jNanoTime - System.nanoTime();
                    if (jNanoTime2 <= 0) {
                        break;
                    }
                    TimeUnit.NANOSECONDS.timedWait(this.p, jNanoTime2);
                }
                z = this.n;
            } catch (Throwable th) {
                throw th;
            }
        }
        return z;
    }

    @Override // defpackage.wje
    public List<rke> getImmutableServices() {
        return this.e.getServices();
    }

    @Override // defpackage.wje
    public List<SocketAddress> getListenSockets() {
        List<SocketAddress> listenSocketsIgnoringLifecycle;
        synchronized (this.p) {
            bqc.checkState(this.j, "Not started");
            bqc.checkState(!this.n, "Already terminated");
            listenSocketsIgnoringLifecycle = getListenSocketsIgnoringLifecycle();
        }
        return listenSocketsIgnoringLifecycle;
    }

    @Override // defpackage.hz7
    public jy7 getLogId() {
        return this.b;
    }

    @Override // defpackage.wje
    public List<rke> getMutableServices() {
        return Collections.unmodifiableList(this.f.getServices());
    }

    @Override // defpackage.wje
    public int getPort() {
        synchronized (this.p) {
            try {
                bqc.checkState(this.j, "Not started");
                bqc.checkState(!this.n, "Already terminated");
                for (SocketAddress socketAddress : this.o.getListenSocketAddresses()) {
                    if (socketAddress instanceof InetSocketAddress) {
                        return ((InetSocketAddress) socketAddress).getPort();
                    }
                }
                return -1;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.wje
    public List<rke> getServices() {
        List<rke> services = this.f.getServices();
        if (services.isEmpty()) {
            return this.e.getServices();
        }
        List<rke> services2 = this.e.getServices();
        ArrayList arrayList = new ArrayList(services2.size() + services.size());
        arrayList.addAll(services2);
        arrayList.addAll(services);
        return Collections.unmodifiableList(arrayList);
    }

    @Override // defpackage.ey7
    public lx8<kx7.j> getStats() {
        kx7.j.a aVar = new kx7.j.a();
        List<ey7<kx7.l>> listenSocketStatsList = this.o.getListenSocketStatsList();
        if (listenSocketStatsList != null) {
            aVar.addListenSockets(listenSocketStatsList);
        }
        this.x.b(aVar);
        xne xneVarCreate = xne.create();
        xneVarCreate.set(aVar.build());
        return xneVarCreate;
    }

    @Override // defpackage.wje
    public boolean isShutdown() {
        boolean z;
        synchronized (this.p) {
            z = this.k;
        }
        return z;
    }

    @Override // defpackage.wje
    public boolean isTerminated() {
        boolean z;
        synchronized (this.p) {
            z = this.n;
        }
        return z;
    }

    public String toString() {
        return tia.toStringHelper(this).add("logId", this.b.getId()).add("transportServer", this.o).toString();
    }

    @Override // defpackage.wje
    public jke shutdown() {
        synchronized (this.p) {
            try {
                if (this.k) {
                    return this;
                }
                this.k = true;
                boolean z = this.j;
                if (!z) {
                    this.q = true;
                    checkForTermination();
                }
                if (z) {
                    this.o.shutdown();
                }
                return this;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.wje
    public jke shutdownNow() {
        shutdown();
        fhf fhfVarWithDescription = fhf.t.withDescription("Server shutdownNow invoked");
        synchronized (this.p) {
            try {
                if (this.l != null) {
                    return this;
                }
                this.l = fhfVarWithDescription;
                ArrayList arrayList = new ArrayList(this.r);
                boolean z = this.m;
                if (z) {
                    Iterator it = arrayList.iterator();
                    while (it.hasNext()) {
                        ((ble) it.next()).shutdownNow(fhfVarWithDescription);
                    }
                }
                return this;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.wje
    public jke start() throws IOException {
        synchronized (this.p) {
            bqc.checkState(!this.j, "Already started");
            bqc.checkState(!this.k, "Shutting down");
            this.o.start(new e());
            this.d = (Executor) bqc.checkNotNull(this.c.getObject(), "executor");
            this.j = true;
        }
        return this;
    }

    @Override // defpackage.wje
    public void awaitTermination() throws InterruptedException {
        synchronized (this.p) {
            while (!this.n) {
                try {
                    this.p.wait();
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }
}
