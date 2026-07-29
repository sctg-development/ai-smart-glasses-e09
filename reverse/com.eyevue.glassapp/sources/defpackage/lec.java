package defpackage;

import java.net.SocketAddress;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Random;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.logging.Level;
import java.util.logging.Logger;

/* JADX INFO: loaded from: classes6.dex */
@h55("https://github.com/grpc/grpc-java/issues/10383")
public final class lec extends xy8 {
    public static final Logger p = Logger.getLogger(lec.class.getName());

    @nkh
    public static final int q = 250;
    public static final String r = "GRPC_EXPERIMENTAL_XDS_DUALSTACK_ENDPOINTS";
    public final xy8.f g;
    public d i;

    @i1b
    public xsf.d l;
    public ys2 m;
    public ys2 n;
    public final boolean o;
    public final Map<SocketAddress, h> h = new HashMap();
    public int j = 0;
    public boolean k = true;

    public static /* synthetic */ class a {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[ys2.values().length];
            a = iArr;
            try {
                iArr[ys2.IDLE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[ys2.CONNECTING.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                a[ys2.READY.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                a[ys2.TRANSIENT_FAILURE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                a[ys2.SHUTDOWN.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
        }
    }

    public class b implements Runnable {
        public b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            lec.this.l = null;
            if (lec.this.i.increment()) {
                lec.this.requestConnection();
            }
        }
    }

    @nkh
    public static final class d {
        public List<nw4> a;
        public int b;
        public int c;

        public d(List<nw4> list) {
            this.a = list == null ? Collections.emptyList() : list;
        }

        public SocketAddress getCurrentAddress() {
            if (isValid()) {
                return this.a.get(this.b).getAddresses().get(this.c);
            }
            throw new IllegalStateException("Index is past the end of the address group list");
        }

        public cc0 getCurrentEagAttributes() {
            if (isValid()) {
                return this.a.get(this.b).getAttributes();
            }
            throw new IllegalStateException("Index is off the end of the address group list");
        }

        public boolean increment() {
            if (!isValid()) {
                return false;
            }
            nw4 nw4Var = this.a.get(this.b);
            int i = this.c + 1;
            this.c = i;
            if (i < nw4Var.getAddresses().size()) {
                return true;
            }
            int i2 = this.b + 1;
            this.b = i2;
            this.c = 0;
            return i2 < this.a.size();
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

        public int size() {
            List<nw4> list = this.a;
            if (list != null) {
                return list.size();
            }
            return 0;
        }

        public void updateGroups(qk7<nw4> qk7Var) {
            List<nw4> listEmptyList = qk7Var;
            if (qk7Var == null) {
                listEmptyList = Collections.emptyList();
            }
            this.a = listEmptyList;
            reset();
        }
    }

    public static final class e {

        @i1b
        public final Boolean a;

        @i1b
        public final Long b;

        public e(@i1b Boolean bool) {
            this(bool, null);
        }

        public e(@i1b Boolean bool, @i1b Long l) {
            this.a = bool;
            this.b = l;
        }
    }

    public static final class f extends xy8.k {
        public final xy8.g a;

        public f(xy8.g gVar) {
            this.a = (xy8.g) bqc.checkNotNull(gVar, "result");
        }

        @Override // xy8.k
        public xy8.g pickSubchannel(xy8.h hVar) {
            return this.a;
        }

        public String toString() {
            return tia.toStringHelper((Class<?>) f.class).add("result", this.a).toString();
        }
    }

    public final class g extends xy8.k {
        public final lec a;
        public final AtomicBoolean b = new AtomicBoolean(false);

        public g(lec lecVar) {
            this.a = (lec) bqc.checkNotNull(lecVar, "pickFirstLeafLoadBalancer");
        }

        @Override // xy8.k
        public xy8.g pickSubchannel(xy8.h hVar) {
            if (this.b.compareAndSet(false, true)) {
                xsf synchronizationContext = lec.this.g.getSynchronizationContext();
                final lec lecVar = this.a;
                Objects.requireNonNull(lecVar);
                synchronizationContext.execute(new Runnable() { // from class: mec
                    @Override // java.lang.Runnable
                    public final void run() {
                        lecVar.requestConnection();
                    }
                });
            }
            return xy8.g.withNoResult();
        }
    }

    public static final class h {
        public final xy8.j a;
        public ys2 b;
        public final c c;
        public boolean d = false;

        public h(xy8.j jVar, ys2 ys2Var, c cVar) {
            this.a = jVar;
            this.b = ys2Var;
            this.c = cVar;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public ys2 getHealthState() {
            return this.c.a.getState();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void updateState(ys2 ys2Var) {
            this.b = ys2Var;
            if (ys2Var == ys2.READY || ys2Var == ys2.TRANSIENT_FAILURE) {
                this.d = true;
            } else if (ys2Var == ys2.IDLE) {
                this.d = false;
            }
        }

        public ys2 getState() {
            return this.b;
        }

        public xy8.j getSubchannel() {
            return this.a;
        }

        public boolean isCompletedConnectivityAttempt() {
            return this.d;
        }
    }

    public lec(xy8.f fVar) {
        ys2 ys2Var = ys2.IDLE;
        this.m = ys2Var;
        this.n = ys2Var;
        this.o = b07.getFlag(r, false);
        this.g = (xy8.f) bqc.checkNotNull(fVar, "helper");
    }

    private void cancelScheduleTask() {
        xsf.d dVar = this.l;
        if (dVar != null) {
            dVar.cancel();
            this.l = null;
        }
    }

    private xy8.j createNewSubchannel(SocketAddress socketAddress) {
        c cVar = new c(this, null);
        final xy8.j jVarCreateSubchannel = this.g.createSubchannel(xy8.b.newBuilder().setAddresses(dy8.newArrayList(new nw4(socketAddress))).addOption(xy8.c, cVar).build());
        if (jVarCreateSubchannel == null) {
            p.warning("Was not able to create subchannel for " + socketAddress);
            throw new IllegalStateException("Can't create subchannel");
        }
        h hVar = new h(jVarCreateSubchannel, ys2.IDLE, cVar);
        cVar.b = hVar;
        this.h.put(socketAddress, hVar);
        if (jVarCreateSubchannel.getAttributes().get(xy8.d) == null) {
            cVar.a = zs2.forNonError(ys2.READY);
        }
        jVarCreateSubchannel.start(new xy8.l() { // from class: kec
            @Override // xy8.l
            public final void onSubchannelState(zs2 zs2Var) {
                this.a.lambda$createNewSubchannel$0(jVarCreateSubchannel, zs2Var);
            }
        });
        return jVarCreateSubchannel;
    }

    private SocketAddress getAddress(xy8.j jVar) {
        return jVar.getAddresses().getAddresses().get(0);
    }

    private boolean isPassComplete() {
        d dVar = this.i;
        if (dVar == null || dVar.isValid() || this.h.size() < this.i.size()) {
            return false;
        }
        Iterator<h> it = this.h.values().iterator();
        while (it.hasNext()) {
            if (!it.next().isCompletedConnectivityAttempt()) {
                return false;
            }
        }
        return true;
    }

    private void scheduleNextConnection() {
        if (this.o) {
            xsf.d dVar = this.l;
            if (dVar == null || !dVar.isPending()) {
                this.l = this.g.getSynchronizationContext().schedule(new b(), 250L, TimeUnit.MILLISECONDS, this.g.getScheduledExecutorService());
            }
        }
    }

    private void shutdownRemaining(h hVar) {
        cancelScheduleTask();
        for (h hVar2 : this.h.values()) {
            if (!hVar2.getSubchannel().equals(hVar.a)) {
                hVar2.getSubchannel().shutdown();
            }
        }
        this.h.clear();
        hVar.updateState(ys2.READY);
        this.h.put(getAddress(hVar.a), hVar);
    }

    private void updateBalancingState(ys2 ys2Var, xy8.k kVar) {
        if (ys2Var == this.n && (ys2Var == ys2.IDLE || ys2Var == ys2.CONNECTING)) {
            return;
        }
        this.n = ys2Var;
        this.g.updateBalancingState(ys2Var, kVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void updateHealthCheckedState(h hVar) {
        ys2 ys2Var = hVar.b;
        ys2 ys2Var2 = ys2.READY;
        if (ys2Var != ys2Var2) {
            return;
        }
        if (hVar.getHealthState() == ys2Var2) {
            updateBalancingState(ys2Var2, new xy8.e(xy8.g.withSubchannel(hVar.a)));
            return;
        }
        ys2 healthState = hVar.getHealthState();
        ys2 ys2Var3 = ys2.TRANSIENT_FAILURE;
        if (healthState == ys2Var3) {
            updateBalancingState(ys2Var3, new f(xy8.g.withError(hVar.c.a.getStatus())));
        } else if (this.n != ys2Var3) {
            updateBalancingState(hVar.getHealthState(), new f(xy8.g.withNoResult()));
        }
    }

    @Override // defpackage.xy8
    public fhf acceptResolvedAddresses(xy8.i iVar) {
        ys2 ys2Var;
        e eVar;
        Boolean bool;
        if (this.m == ys2.SHUTDOWN) {
            return fhf.o.withDescription("Already shut down");
        }
        List<nw4> addresses = iVar.getAddresses();
        if (addresses.isEmpty()) {
            fhf fhfVarWithDescription = fhf.t.withDescription("NameResolver returned no usable address. addrs=" + iVar.getAddresses() + ", attrs=" + iVar.getAttributes());
            handleNameResolutionError(fhfVarWithDescription);
            return fhfVarWithDescription;
        }
        Iterator<nw4> it = addresses.iterator();
        while (it.hasNext()) {
            if (it.next() == null) {
                fhf fhfVarWithDescription2 = fhf.t.withDescription("NameResolver returned address list with null endpoint. addrs=" + iVar.getAddresses() + ", attrs=" + iVar.getAttributes());
                handleNameResolutionError(fhfVarWithDescription2);
                return fhfVarWithDescription2;
            }
        }
        this.k = true;
        if ((iVar.getLoadBalancingPolicyConfig() instanceof e) && (bool = (eVar = (e) iVar.getLoadBalancingPolicyConfig()).a) != null && bool.booleanValue()) {
            ArrayList arrayList = new ArrayList(addresses);
            Collections.shuffle(arrayList, eVar.b != null ? new Random(eVar.b.longValue()) : new Random());
            addresses = arrayList;
        }
        qk7<nw4> qk7VarBuild = qk7.builder().addAll((Iterable) addresses).build();
        d dVar = this.i;
        if (dVar == null) {
            this.i = new d(qk7VarBuild);
        } else if (this.m == ys2.READY) {
            SocketAddress currentAddress = dVar.getCurrentAddress();
            this.i.updateGroups(qk7VarBuild);
            if (this.i.seekTo(currentAddress)) {
                return fhf.e;
            }
            this.i.reset();
        } else {
            dVar.updateGroups(qk7VarBuild);
        }
        HashSet<SocketAddress> hashSet = new HashSet(this.h.keySet());
        HashSet hashSet2 = new HashSet();
        i3h<nw4> it2 = qk7VarBuild.iterator();
        while (it2.hasNext()) {
            hashSet2.addAll(it2.next().getAddresses());
        }
        for (SocketAddress socketAddress : hashSet) {
            if (!hashSet2.contains(socketAddress)) {
                this.h.remove(socketAddress).getSubchannel().shutdown();
            }
        }
        if (hashSet.size() == 0 || (ys2Var = this.m) == ys2.CONNECTING || ys2Var == ys2.READY) {
            ys2 ys2Var2 = ys2.CONNECTING;
            this.m = ys2Var2;
            updateBalancingState(ys2Var2, new f(xy8.g.withNoResult()));
            cancelScheduleTask();
            requestConnection();
        } else {
            ys2 ys2Var3 = ys2.IDLE;
            if (ys2Var == ys2Var3) {
                updateBalancingState(ys2Var3, new g(this));
            } else if (ys2Var == ys2.TRANSIENT_FAILURE) {
                cancelScheduleTask();
                requestConnection();
            }
        }
        return fhf.e;
    }

    @nkh
    public ys2 h() {
        return this.n;
    }

    @Override // defpackage.xy8
    public void handleNameResolutionError(fhf fhfVar) {
        Iterator<h> it = this.h.values().iterator();
        while (it.hasNext()) {
            it.next().getSubchannel().shutdown();
        }
        this.h.clear();
        updateBalancingState(ys2.TRANSIENT_FAILURE, new f(xy8.g.withError(fhfVar)));
    }

    /* JADX INFO: renamed from: processSubchannelState, reason: merged with bridge method [inline-methods] */
    public void lambda$createNewSubchannel$0(xy8.j jVar, zs2 zs2Var) {
        ys2 state = zs2Var.getState();
        h hVar = this.h.get(getAddress(jVar));
        if (hVar == null || hVar.getSubchannel() != jVar || state == ys2.SHUTDOWN) {
            return;
        }
        ys2 ys2Var = ys2.IDLE;
        if (state == ys2Var) {
            this.g.refreshNameResolution();
        }
        hVar.updateState(state);
        ys2 ys2Var2 = this.m;
        ys2 ys2Var3 = ys2.TRANSIENT_FAILURE;
        if (ys2Var2 == ys2Var3 || this.n == ys2Var3) {
            if (state == ys2.CONNECTING) {
                return;
            }
            if (state == ys2Var) {
                requestConnection();
                return;
            }
        }
        int i = a.a[state.ordinal()];
        if (i == 1) {
            this.i.reset();
            this.m = ys2Var;
            updateBalancingState(ys2Var, new g(this));
            return;
        }
        if (i == 2) {
            ys2 ys2Var4 = ys2.CONNECTING;
            this.m = ys2Var4;
            updateBalancingState(ys2Var4, new f(xy8.g.withNoResult()));
            return;
        }
        if (i == 3) {
            shutdownRemaining(hVar);
            this.i.seekTo(getAddress(jVar));
            this.m = ys2.READY;
            updateHealthCheckedState(hVar);
            return;
        }
        if (i != 4) {
            throw new IllegalArgumentException("Unsupported state:" + state);
        }
        if (this.i.isValid() && this.h.get(this.i.getCurrentAddress()).getSubchannel() == jVar && this.i.increment()) {
            cancelScheduleTask();
            requestConnection();
        }
        if (isPassComplete()) {
            this.m = ys2Var3;
            updateBalancingState(ys2Var3, new f(xy8.g.withError(zs2Var.getStatus())));
            int i2 = this.j + 1;
            this.j = i2;
            if (i2 >= this.i.size() || this.k) {
                this.k = false;
                this.j = 0;
                this.g.refreshNameResolution();
            }
        }
    }

    @Override // defpackage.xy8
    public void requestConnection() {
        d dVar = this.i;
        if (dVar == null || !dVar.isValid() || this.m == ys2.SHUTDOWN) {
            return;
        }
        SocketAddress currentAddress = this.i.getCurrentAddress();
        xy8.j subchannel = this.h.containsKey(currentAddress) ? this.h.get(currentAddress).getSubchannel() : createNewSubchannel(currentAddress);
        int i = a.a[this.h.get(currentAddress).getState().ordinal()];
        if (i == 1) {
            subchannel.requestConnection();
            this.h.get(currentAddress).updateState(ys2.CONNECTING);
            scheduleNextConnection();
        } else {
            if (i == 2) {
                if (this.o) {
                    scheduleNextConnection();
                    return;
                } else {
                    subchannel.requestConnection();
                    return;
                }
            }
            if (i == 3) {
                p.warning("Requesting a connection even though we have a READY subchannel");
            } else {
                if (i != 4) {
                    return;
                }
                this.i.increment();
                requestConnection();
            }
        }
    }

    @Override // defpackage.xy8
    public void shutdown() {
        p.log(Level.FINE, "Shutting down, currently have {} subchannels created", Integer.valueOf(this.h.size()));
        ys2 ys2Var = ys2.SHUTDOWN;
        this.m = ys2Var;
        this.n = ys2Var;
        cancelScheduleTask();
        Iterator<h> it = this.h.values().iterator();
        while (it.hasNext()) {
            it.next().getSubchannel().shutdown();
        }
        this.h.clear();
    }

    public final class c implements xy8.l {
        public zs2 a;
        public h b;

        private c() {
            this.a = zs2.forNonError(ys2.IDLE);
        }

        @Override // xy8.l
        public void onSubchannelState(zs2 zs2Var) {
            lec.p.log(Level.FINE, "Received health status {0} for subchannel {1}", new Object[]{zs2Var, this.b.a});
            this.a = zs2Var;
            if (lec.this.i.isValid() && ((h) lec.this.h.get(lec.this.i.getCurrentAddress())).c == this) {
                lec.this.updateHealthCheckedState(this.b);
            }
        }

        public /* synthetic */ c(lec lecVar, a aVar) {
            this();
        }
    }
}
