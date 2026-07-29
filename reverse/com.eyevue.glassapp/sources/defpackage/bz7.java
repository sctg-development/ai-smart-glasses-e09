package defpackage;

import java.net.SocketAddress;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes6.dex */
@e9g
public final class bz7 implements ey7<kx7.b>, tqg {
    public final jy7 a;
    public final String b;
    public final String c;
    public final sm0.a d;
    public final l e;
    public final h22 f;
    public final ScheduledExecutorService g;
    public final kx7 h;
    public final fm1 i;
    public final vs1 j;
    public final os1 k;
    public final List<i22> l;
    public final xsf m;
    public final m n;
    public volatile List<nw4> o;
    public sm0 p;
    public final vhf q;

    @i1b
    public xsf.d r;

    @i1b
    public xsf.d s;

    @i1b
    public pe9 t;

    @i1b
    public sr2 w;

    @i1b
    public volatile pe9 x;
    public fhf z;
    public final Collection<sr2> u = new ArrayList();
    public final nm7<sr2> v = new a();
    public volatile zs2 y = zs2.forNonError(ys2.IDLE);

    public class a extends nm7<sr2> {
        public a() {
        }

        @Override // defpackage.nm7
        public void a() {
            bz7.this.e.a(bz7.this);
        }

        @Override // defpackage.nm7
        public void b() {
            bz7.this.e.b(bz7.this);
        }
    }

    public class b implements Runnable {
        public b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            bz7.this.r = null;
            bz7.this.k.log(os1.a.INFO, "CONNECTING after backoff");
            bz7.this.gotoNonErrorState(ys2.CONNECTING);
            bz7.this.startNewTransport();
        }
    }

    public class c implements Runnable {
        public c() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (bz7.this.y.getState() == ys2.IDLE) {
                bz7.this.k.log(os1.a.INFO, "CONNECTING as requested");
                bz7.this.gotoNonErrorState(ys2.CONNECTING);
                bz7.this.startNewTransport();
            }
        }
    }

    public class d implements Runnable {
        public d() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (bz7.this.y.getState() != ys2.TRANSIENT_FAILURE) {
                return;
            }
            bz7.this.cancelReconnectTask();
            bz7.this.k.log(os1.a.INFO, "CONNECTING; backoff interrupted");
            bz7.this.gotoNonErrorState(ys2.CONNECTING);
            bz7.this.startNewTransport();
        }
    }

    public class e implements Runnable {
        public final /* synthetic */ List a;

        public class a implements Runnable {
            public a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                pe9 pe9Var = bz7.this.t;
                bz7.this.s = null;
                bz7.this.t = null;
                pe9Var.shutdown(fhf.t.withDescription("InternalSubchannel closed transport due to address change"));
            }
        }

        public e(List list) {
            this.a = list;
        }

        @Override // java.lang.Runnable
        public void run() {
            pe9 pe9Var;
            SocketAddress currentAddress = bz7.this.n.getCurrentAddress();
            bz7.this.n.updateGroups(this.a);
            bz7.this.o = this.a;
            ys2 state = bz7.this.y.getState();
            ys2 ys2Var = ys2.READY;
            if ((state != ys2Var && bz7.this.y.getState() != ys2.CONNECTING) || bz7.this.n.seekTo(currentAddress)) {
                pe9Var = null;
            } else if (bz7.this.y.getState() == ys2Var) {
                pe9Var = bz7.this.x;
                bz7.this.x = null;
                bz7.this.n.reset();
                bz7.this.gotoNonErrorState(ys2.IDLE);
            } else {
                bz7.this.w.shutdown(fhf.t.withDescription("InternalSubchannel closed pending transport due to address change"));
                bz7.this.w = null;
                bz7.this.n.reset();
                bz7.this.startNewTransport();
                pe9Var = null;
            }
            if (pe9Var != null) {
                if (bz7.this.s != null) {
                    bz7.this.t.shutdown(fhf.t.withDescription("InternalSubchannel closed transport early due to address change"));
                    bz7.this.s.cancel();
                    bz7.this.s = null;
                    bz7.this.t = null;
                }
                bz7.this.t = pe9Var;
                bz7 bz7Var = bz7.this;
                bz7Var.s = bz7Var.m.schedule(new a(), 5L, TimeUnit.SECONDS, bz7.this.g);
            }
        }
    }

    public class f implements Runnable {
        public final /* synthetic */ fhf a;

        public f(fhf fhfVar) {
            this.a = fhfVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            ys2 state = bz7.this.y.getState();
            ys2 ys2Var = ys2.SHUTDOWN;
            if (state == ys2Var) {
                return;
            }
            bz7.this.z = this.a;
            pe9 pe9Var = bz7.this.x;
            sr2 sr2Var = bz7.this.w;
            bz7.this.x = null;
            bz7.this.w = null;
            bz7.this.gotoNonErrorState(ys2Var);
            bz7.this.n.reset();
            if (bz7.this.u.isEmpty()) {
                bz7.this.handleTermination();
            }
            bz7.this.cancelReconnectTask();
            if (bz7.this.s != null) {
                bz7.this.s.cancel();
                bz7.this.t.shutdown(this.a);
                bz7.this.s = null;
                bz7.this.t = null;
            }
            if (pe9Var != null) {
                pe9Var.shutdown(this.a);
            }
            if (sr2Var != null) {
                sr2Var.shutdown(this.a);
            }
        }
    }

    public class g implements Runnable {
        public g() {
        }

        @Override // java.lang.Runnable
        public void run() {
            bz7.this.k.log(os1.a.INFO, "Terminated");
            bz7.this.e.d(bz7.this);
        }
    }

    public class h implements Runnable {
        public final /* synthetic */ sr2 a;
        public final /* synthetic */ boolean b;

        public h(sr2 sr2Var, boolean z) {
            this.a = sr2Var;
            this.b = z;
        }

        @Override // java.lang.Runnable
        public void run() {
            bz7.this.v.updateObjectInUse(this.a, this.b);
        }
    }

    public class i implements Runnable {
        public final /* synthetic */ fhf a;

        public i(fhf fhfVar) {
            this.a = fhfVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            Iterator it = new ArrayList(bz7.this.u).iterator();
            while (it.hasNext()) {
                ((pe9) it.next()).shutdownNow(this.a);
            }
        }
    }

    public class j implements Runnable {
        public final /* synthetic */ xne a;

        public j(xne xneVar) {
            this.a = xneVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            kx7.b.a aVar = new kx7.b.a();
            List<nw4> groups = bz7.this.n.getGroups();
            ArrayList arrayList = new ArrayList(bz7.this.u);
            aVar.setTarget(groups.toString()).setState(bz7.this.J());
            aVar.setSockets(arrayList);
            bz7.this.i.a(aVar);
            bz7.this.j.g(aVar);
            this.a.set(aVar.build());
        }
    }

    @nkh
    public static final class k extends sf6 {
        public final sr2 a;
        public final fm1 b;

        public class a extends lf6 {
            public final /* synthetic */ d22 a;

            /* JADX INFO: renamed from: bz7$k$a$a, reason: collision with other inner class name */
            public class C0214a extends mf6 {
                public final /* synthetic */ e22 a;

                public C0214a(e22 e22Var) {
                    this.a = e22Var;
                }

                @Override // defpackage.mf6
                public e22 a() {
                    return this.a;
                }

                @Override // defpackage.mf6, defpackage.e22
                public void closed(fhf fhfVar, e22.a aVar, bda bdaVar) {
                    k.this.b.reportCallEnded(fhfVar.isOk());
                    super.closed(fhfVar, aVar, bdaVar);
                }
            }

            public a(d22 d22Var) {
                this.a = d22Var;
            }

            @Override // defpackage.lf6
            public d22 a() {
                return this.a;
            }

            @Override // defpackage.lf6, defpackage.d22
            public void start(e22 e22Var) {
                k.this.b.reportCallStarted();
                super.start(new C0214a(e22Var));
            }
        }

        public /* synthetic */ k(sr2 sr2Var, fm1 fm1Var, a aVar) {
            this(sr2Var, fm1Var);
        }

        @Override // defpackage.sf6
        public sr2 a() {
            return this.a;
        }

        @Override // defpackage.sf6, defpackage.g22
        public d22 newStream(hea<?, ?> heaVar, bda bdaVar, bm1 bm1Var, f22[] f22VarArr) {
            return new a(super.newStream(heaVar, bdaVar, bm1Var, f22VarArr));
        }

        private k(sr2 sr2Var, fm1 fm1Var) {
            this.a = sr2Var;
            this.b = fm1Var;
        }
    }

    public static abstract class l {
        @de6
        public void a(bz7 bz7Var) {
        }

        @de6
        public void b(bz7 bz7Var) {
        }

        @de6
        public void c(bz7 bz7Var, zs2 zs2Var) {
        }

        @de6
        public void d(bz7 bz7Var) {
        }
    }

    @nkh
    public static final class m {
        public List<nw4> a;
        public int b;
        public int c;

        public m(List<nw4> list) {
            this.a = list;
        }

        public SocketAddress getCurrentAddress() {
            return this.a.get(this.b).getAddresses().get(this.c);
        }

        public cc0 getCurrentEagAttributes() {
            return this.a.get(this.b).getAttributes();
        }

        public List<nw4> getGroups() {
            return this.a;
        }

        public void increment() {
            nw4 nw4Var = this.a.get(this.b);
            int i = this.c + 1;
            this.c = i;
            if (i >= nw4Var.getAddresses().size()) {
                this.b++;
                this.c = 0;
            }
        }

        public boolean isAtBeginning() {
            return this.b == 0 && this.c == 0;
        }

        public boolean isValid() {
            return this.b < this.a.size();
        }

        public void reset() {
            this.b = 0;
            this.c = 0;
        }

        public boolean seekTo(SocketAddress socketAddress) {
            for (int i = 0; i < this.a.size(); i++) {
                int iIndexOf = this.a.get(i).getAddresses().indexOf(socketAddress);
                if (iIndexOf != -1) {
                    this.b = i;
                    this.c = iIndexOf;
                    return true;
                }
            }
            return false;
        }

        public void updateGroups(List<nw4> list) {
            this.a = list;
            reset();
        }
    }

    public class n implements pe9.a {
        public final sr2 a;
        public boolean b = false;

        public class a implements Runnable {
            public a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                bz7.this.p = null;
                if (bz7.this.z != null) {
                    bqc.checkState(bz7.this.x == null, "Unexpected non-null activeTransport");
                    n nVar = n.this;
                    nVar.a.shutdown(bz7.this.z);
                    return;
                }
                sr2 sr2Var = bz7.this.w;
                n nVar2 = n.this;
                sr2 sr2Var2 = nVar2.a;
                if (sr2Var == sr2Var2) {
                    bz7.this.x = sr2Var2;
                    bz7.this.w = null;
                    bz7.this.gotoNonErrorState(ys2.READY);
                }
            }
        }

        public class b implements Runnable {
            public final /* synthetic */ fhf a;

            public b(fhf fhfVar) {
                this.a = fhfVar;
            }

            @Override // java.lang.Runnable
            public void run() {
                if (bz7.this.y.getState() == ys2.SHUTDOWN) {
                    return;
                }
                pe9 pe9Var = bz7.this.x;
                n nVar = n.this;
                if (pe9Var == nVar.a) {
                    bz7.this.x = null;
                    bz7.this.n.reset();
                    bz7.this.gotoNonErrorState(ys2.IDLE);
                    return;
                }
                sr2 sr2Var = bz7.this.w;
                n nVar2 = n.this;
                if (sr2Var == nVar2.a) {
                    bqc.checkState(bz7.this.y.getState() == ys2.CONNECTING, "Expected state is CONNECTING, actual state is %s", bz7.this.y.getState());
                    bz7.this.n.increment();
                    if (bz7.this.n.isValid()) {
                        bz7.this.startNewTransport();
                        return;
                    }
                    bz7.this.w = null;
                    bz7.this.n.reset();
                    bz7.this.scheduleBackoff(this.a);
                }
            }
        }

        public class c implements Runnable {
            public c() {
            }

            @Override // java.lang.Runnable
            public void run() {
                bz7.this.u.remove(n.this.a);
                if (bz7.this.y.getState() == ys2.SHUTDOWN && bz7.this.u.isEmpty()) {
                    bz7.this.handleTermination();
                }
            }
        }

        public n(sr2 sr2Var) {
            this.a = sr2Var;
        }

        @Override // pe9.a
        public cc0 filterTransport(cc0 cc0Var) {
            for (i22 i22Var : bz7.this.l) {
                cc0Var = (cc0) bqc.checkNotNull(i22Var.transportReady(cc0Var), "Filter %s returned null", i22Var);
            }
            return cc0Var;
        }

        @Override // pe9.a
        public void transportInUse(boolean z) {
            bz7.this.handleTransportInUseState(this.a, z);
        }

        @Override // pe9.a
        public void transportReady() {
            bz7.this.k.log(os1.a.INFO, "READY");
            bz7.this.m.execute(new a());
        }

        @Override // pe9.a
        public void transportShutdown(fhf fhfVar) {
            bz7.this.k.log(os1.a.INFO, "{0} SHUTDOWN with {1}", this.a.getLogId(), bz7.this.printShortStatus(fhfVar));
            this.b = true;
            bz7.this.m.execute(new b(fhfVar));
        }

        @Override // pe9.a
        public void transportTerminated() {
            bqc.checkState(this.b, "transportShutdown() must be called before transportTerminated().");
            bz7.this.k.log(os1.a.INFO, "{0} Terminated", this.a.getLogId());
            bz7.this.h.removeClientSocket(this.a);
            bz7.this.handleTransportInUseState(this.a, false);
            Iterator it = bz7.this.l.iterator();
            while (it.hasNext()) {
                ((i22) it.next()).transportTerminated(this.a.getAttributes());
            }
            bz7.this.m.execute(new c());
        }
    }

    @nkh
    public static final class o extends os1 {
        public jy7 a;

        @Override // defpackage.os1
        public void log(os1.a aVar, String str) {
            ps1.a(this.a, aVar, str);
        }

        @Override // defpackage.os1
        public void log(os1.a aVar, String str, Object... objArr) {
            ps1.b(this.a, aVar, str, objArr);
        }
    }

    public bz7(List<nw4> list, String str, String str2, sm0.a aVar, h22 h22Var, ScheduledExecutorService scheduledExecutorService, qqf<vhf> qqfVar, xsf xsfVar, l lVar, kx7 kx7Var, fm1 fm1Var, vs1 vs1Var, jy7 jy7Var, os1 os1Var, List<i22> list2) {
        bqc.checkNotNull(list, "addressGroups");
        bqc.checkArgument(!list.isEmpty(), "addressGroups is empty");
        checkListHasNoNulls(list, "addressGroups contains null entry");
        List<nw4> listUnmodifiableList = Collections.unmodifiableList(new ArrayList(list));
        this.o = listUnmodifiableList;
        this.n = new m(listUnmodifiableList);
        this.b = str;
        this.c = str2;
        this.d = aVar;
        this.f = h22Var;
        this.g = scheduledExecutorService;
        this.q = qqfVar.get();
        this.m = xsfVar;
        this.e = lVar;
        this.h = kx7Var;
        this.i = fm1Var;
        this.j = (vs1) bqc.checkNotNull(vs1Var, "channelTracer");
        this.a = (jy7) bqc.checkNotNull(jy7Var, "logId");
        this.k = (os1) bqc.checkNotNull(os1Var, "channelLogger");
        this.l = list2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void cancelReconnectTask() {
        this.m.throwIfNotInThisSynchronizationContext();
        xsf.d dVar = this.r;
        if (dVar != null) {
            dVar.cancel();
            this.r = null;
            this.p = null;
        }
    }

    private static void checkListHasNoNulls(List<?> list, String str) {
        Iterator<?> it = list.iterator();
        while (it.hasNext()) {
            bqc.checkNotNull(it.next(), str);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void gotoNonErrorState(ys2 ys2Var) {
        this.m.throwIfNotInThisSynchronizationContext();
        gotoState(zs2.forNonError(ys2Var));
    }

    private void gotoState(zs2 zs2Var) {
        this.m.throwIfNotInThisSynchronizationContext();
        if (this.y.getState() != zs2Var.getState()) {
            bqc.checkState(this.y.getState() != ys2.SHUTDOWN, "Cannot transition out of SHUTDOWN to " + zs2Var);
            this.y = zs2Var;
            this.e.c(this, zs2Var);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void handleTermination() {
        this.m.execute(new g());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void handleTransportInUseState(sr2 sr2Var, boolean z) {
        this.m.execute(new h(sr2Var, z));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public String printShortStatus(fhf fhfVar) {
        StringBuilder sb = new StringBuilder();
        sb.append(fhfVar.getCode());
        if (fhfVar.getDescription() != null) {
            sb.append(wja.c);
            sb.append(fhfVar.getDescription());
            sb.append(wja.d);
        }
        if (fhfVar.getCause() != null) {
            sb.append("[");
            sb.append(fhfVar.getCause());
            sb.append("]");
        }
        return sb.toString();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void scheduleBackoff(fhf fhfVar) {
        this.m.throwIfNotInThisSynchronizationContext();
        gotoState(zs2.forTransientFailure(fhfVar));
        if (this.p == null) {
            this.p = this.d.get();
        }
        long jNextBackoffNanos = this.p.nextBackoffNanos();
        vhf vhfVar = this.q;
        TimeUnit timeUnit = TimeUnit.NANOSECONDS;
        long jElapsed = jNextBackoffNanos - vhfVar.elapsed(timeUnit);
        this.k.log(os1.a.INFO, "TRANSIENT_FAILURE ({0}). Will reconnect after {1} ns", printShortStatus(fhfVar), Long.valueOf(jElapsed));
        bqc.checkState(this.r == null, "previous reconnectTask is not done");
        this.r = this.m.schedule(new b(), jElapsed, timeUnit, this.g);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void startNewTransport() {
        SocketAddress targetAddress;
        ia7 ia7Var;
        this.m.throwIfNotInThisSynchronizationContext();
        bqc.checkState(this.r == null, "Should have no reconnectTask scheduled");
        if (this.n.isAtBeginning()) {
            this.q.reset().start();
        }
        SocketAddress currentAddress = this.n.getCurrentAddress();
        a aVar = null;
        if (currentAddress instanceof ia7) {
            ia7Var = (ia7) currentAddress;
            targetAddress = ia7Var.getTargetAddress();
        } else {
            targetAddress = currentAddress;
            ia7Var = null;
        }
        cc0 currentEagAttributes = this.n.getCurrentEagAttributes();
        String str = (String) currentEagAttributes.get(nw4.d);
        h22.a aVar2 = new h22.a();
        if (str == null) {
            str = this.b;
        }
        h22.a httpConnectProxiedSocketAddress = aVar2.setAuthority(str).setEagAttributes(currentEagAttributes).setUserAgent(this.c).setHttpConnectProxiedSocketAddress(ia7Var);
        o oVar = new o();
        oVar.a = getLogId();
        k kVar = new k(this.f.newClientTransport(targetAddress, httpConnectProxiedSocketAddress, oVar), this.i, aVar);
        oVar.a = kVar.getLogId();
        this.h.addClientSocket(kVar);
        this.w = kVar;
        this.u.add(kVar);
        Runnable runnableStart = kVar.start(new n(kVar));
        if (runnableStart != null) {
            this.m.executeLater(runnableStart);
        }
        this.k.log(os1.a.INFO, "Started transport {0}", oVar.a);
    }

    public List<nw4> G() {
        return this.o;
    }

    public String H() {
        return this.b;
    }

    public os1 I() {
        return this.k;
    }

    public ys2 J() {
        return this.y.getState();
    }

    @i1b
    public g22 K() {
        return this.x;
    }

    public void L() {
        this.m.execute(new d());
    }

    @Override // defpackage.hz7
    public jy7 getLogId() {
        return this.a;
    }

    @Override // defpackage.ey7
    public lx8<kx7.b> getStats() {
        xne xneVarCreate = xne.create();
        this.m.execute(new j(xneVarCreate));
        return xneVarCreate;
    }

    @Override // defpackage.tqg
    public g22 obtainActiveTransport() {
        pe9 pe9Var = this.x;
        if (pe9Var != null) {
            return pe9Var;
        }
        this.m.execute(new c());
        return null;
    }

    public void shutdown(fhf fhfVar) {
        this.m.execute(new f(fhfVar));
    }

    public void shutdownNow(fhf fhfVar) {
        shutdown(fhfVar);
        this.m.execute(new i(fhfVar));
    }

    public String toString() {
        return tia.toStringHelper(this).add("logId", this.a.getId()).add("addressGroups", this.o).toString();
    }

    public void updateAddresses(List<nw4> list) {
        bqc.checkNotNull(list, "newAddressGroups");
        checkListHasNoNulls(list, "newAddressGroups contains null entry");
        bqc.checkArgument(!list.isEmpty(), "newAddressGroups is empty");
        this.m.execute(new e(Collections.unmodifiableList(new ArrayList(list))));
    }
}
