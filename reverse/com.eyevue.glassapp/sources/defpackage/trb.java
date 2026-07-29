package defpackage;

import java.net.SocketAddress;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Random;
import java.util.Set;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicLong;
import okhttp3.internal.connection.RealConnection;

/* JADX INFO: loaded from: classes6.dex */
@ex7
public final class trb extends xy8 {
    public static final cc0.c<b> p = cc0.c.create("addressTrackerKey");

    @nkh
    public final c g;
    public final xsf h;
    public final xy8.f i;
    public final hw6 j;
    public jbg k;
    public final ScheduledExecutorService l;
    public xsf.d m;
    public Long n;
    public final os1 o;

    public static class b {
        public g a;
        public volatile a b;
        public a c;
        public Long d;
        public int e;
        public final Set<i> f = new HashSet();

        public static class a {
            public AtomicLong a;
            public AtomicLong b;

            private a() {
                this.a = new AtomicLong();
                this.b = new AtomicLong();
            }

            public void a() {
                this.a.set(0L);
                this.b.set(0L);
            }
        }

        public b(g gVar) {
            this.b = new a();
            this.c = new a();
            this.a = gVar;
        }

        @nkh
        public long b() {
            return this.b.a.get() + this.b.b.get();
        }

        public boolean c(i iVar) {
            if (o() && !iVar.e()) {
                iVar.d();
            } else if (!o() && iVar.e()) {
                iVar.g();
            }
            iVar.f(this);
            return this.f.add(iVar);
        }

        public boolean d(i iVar) {
            return this.f.contains(iVar);
        }

        public void e() {
            int i = this.e;
            this.e = i == 0 ? 0 : i - 1;
        }

        public void f(long j) {
            this.d = Long.valueOf(j);
            this.e++;
            Iterator<i> it = this.f.iterator();
            while (it.hasNext()) {
                it.next().d();
            }
        }

        public double g() {
            return this.c.b.get() / i();
        }

        @nkh
        public Set<i> h() {
            return ml7.copyOf((Collection) this.f);
        }

        public long i() {
            return this.c.a.get() + this.c.b.get();
        }

        public void j(boolean z) {
            g gVar = this.a;
            if (gVar.e == null && gVar.f == null) {
                return;
            }
            if (z) {
                this.b.a.getAndIncrement();
            } else {
                this.b.b.getAndIncrement();
            }
        }

        public boolean k(i iVar) {
            iVar.c();
            return this.f.remove(iVar);
        }

        public void l() {
            this.b.a();
            this.c.a();
        }

        public void m() {
            this.e = 0;
        }

        public boolean maxEjectionTimeElapsed(long j) {
            return j > this.d.longValue() + Math.min(this.a.b.longValue() * ((long) this.e), Math.max(this.a.b.longValue(), this.a.c.longValue()));
        }

        public void n(g gVar) {
            this.a = gVar;
        }

        public boolean o() {
            return this.d != null;
        }

        public double p() {
            return this.c.a.get() / i();
        }

        public void q() {
            this.c.a();
            a aVar = this.b;
            this.b = this.c;
            this.c = aVar;
        }

        public void r() {
            bqc.checkState(this.d != null, "not currently ejected");
            this.d = null;
            Iterator<i> it = this.f.iterator();
            while (it.hasNext()) {
                it.next().g();
            }
        }

        public String toString() {
            return "AddressTracker{subchannels=" + this.f + '}';
        }
    }

    public static class c extends tg6<SocketAddress, b> {
        public final Map<SocketAddress, b> a = new HashMap();

        @Override // defpackage.tg6, defpackage.ch6
        /* JADX INFO: renamed from: a */
        public Map<SocketAddress, b> m() {
            return this.a;
        }

        public void k() {
            for (b bVar : this.a.values()) {
                if (bVar.o()) {
                    bVar.r();
                }
                bVar.m();
            }
        }

        public double l() {
            if (this.a.isEmpty()) {
                return 0.0d;
            }
            Iterator<b> it = this.a.values().iterator();
            int i = 0;
            int i2 = 0;
            while (it.hasNext()) {
                i2++;
                if (it.next().o()) {
                    i++;
                }
            }
            return (((double) i) / ((double) i2)) * 100.0d;
        }

        public void m(Long l) {
            for (b bVar : this.a.values()) {
                if (!bVar.o()) {
                    bVar.e();
                }
                if (bVar.o() && bVar.maxEjectionTimeElapsed(l.longValue())) {
                    bVar.r();
                }
            }
        }

        public void n(g gVar, Collection<SocketAddress> collection) {
            for (SocketAddress socketAddress : collection) {
                if (!this.a.containsKey(socketAddress)) {
                    this.a.put(socketAddress, new b(gVar));
                }
            }
        }

        public void o() {
            Iterator<b> it = this.a.values().iterator();
            while (it.hasNext()) {
                it.next().l();
            }
        }

        public void p() {
            Iterator<b> it = this.a.values().iterator();
            while (it.hasNext()) {
                it.next().q();
            }
        }

        public void q(g gVar) {
            Iterator<b> it = this.a.values().iterator();
            while (it.hasNext()) {
                it.next().n(gVar);
            }
        }
    }

    public class d extends pg6 {
        public xy8.f a;

        public d(xy8.f fVar) {
            this.a = new k67(fVar);
        }

        @Override // defpackage.pg6
        public xy8.f a() {
            return this.a;
        }

        @Override // defpackage.pg6, xy8.f
        public xy8.j createSubchannel(xy8.b bVar) {
            i iVar = trb.this.new i(bVar, this.a);
            List<nw4> addresses = bVar.getAddresses();
            if (trb.hasSingleAddress(addresses) && trb.this.g.containsKey(addresses.get(0).getAddresses().get(0))) {
                b bVar2 = trb.this.g.get(addresses.get(0).getAddresses().get(0));
                bVar2.c(iVar);
                if (bVar2.d != null) {
                    iVar.d();
                }
            }
            return iVar;
        }

        @Override // defpackage.pg6, xy8.f
        public void updateBalancingState(ys2 ys2Var, xy8.k kVar) {
            this.a.updateBalancingState(ys2Var, trb.this.new h(kVar));
        }
    }

    public class e implements Runnable {
        public g a;
        public os1 b;

        public e(g gVar, os1 os1Var) {
            this.a = gVar;
            this.b = os1Var;
        }

        @Override // java.lang.Runnable
        public void run() {
            trb trbVar = trb.this;
            trbVar.n = Long.valueOf(trbVar.k.currentTimeNanos());
            trb.this.g.p();
            for (j jVar : j.forConfig(this.a, this.b)) {
                trb trbVar2 = trb.this;
                jVar.ejectOutliers(trbVar2.g, trbVar2.n.longValue());
            }
            trb trbVar3 = trb.this;
            trbVar3.g.m(trbVar3.n);
        }
    }

    public static class f implements j {
        public final g a;
        public final os1 b;

        public f(g gVar, os1 os1Var) {
            this.a = gVar;
            this.b = os1Var;
        }

        @Override // trb.j
        public void ejectOutliers(c cVar, long j) {
            List<b> listTrackersWithVolume = trb.trackersWithVolume(cVar, this.a.f.d.intValue());
            if (listTrackersWithVolume.size() < this.a.f.c.intValue() || listTrackersWithVolume.size() == 0) {
                return;
            }
            for (b bVar : listTrackersWithVolume) {
                if (cVar.l() >= this.a.d.intValue()) {
                    return;
                }
                if (bVar.i() >= this.a.f.d.intValue()) {
                    if (bVar.g() > ((double) this.a.f.a.intValue()) / 100.0d) {
                        this.b.log(os1.a.DEBUG, "FailurePercentage algorithm detected outlier: {0}, failureRate={1}", bVar, Double.valueOf(bVar.g()));
                        if (new Random().nextInt(100) < this.a.f.b.intValue()) {
                            bVar.f(j);
                        }
                    }
                }
            }
        }
    }

    public static final class g {
        public final Long a;
        public final Long b;
        public final Long c;
        public final Integer d;
        public final c e;
        public final b f;
        public final hle.b g;

        public static class a {
            public Long a = Long.valueOf(RealConnection.IDLE_CONNECTION_HEALTHY_NS);
            public Long b = 30000000000L;
            public Long c = 300000000000L;
            public Integer d = 10;
            public c e;
            public b f;
            public hle.b g;

            public g build() {
                bqc.checkState(this.g != null);
                return new g(this.a, this.b, this.c, this.d, this.e, this.f, this.g);
            }

            public a setBaseEjectionTimeNanos(Long l) {
                bqc.checkArgument(l != null);
                this.b = l;
                return this;
            }

            public a setChildPolicy(hle.b bVar) {
                bqc.checkState(bVar != null);
                this.g = bVar;
                return this;
            }

            public a setFailurePercentageEjection(b bVar) {
                this.f = bVar;
                return this;
            }

            public a setIntervalNanos(Long l) {
                bqc.checkArgument(l != null);
                this.a = l;
                return this;
            }

            public a setMaxEjectionPercent(Integer num) {
                bqc.checkArgument(num != null);
                this.d = num;
                return this;
            }

            public a setMaxEjectionTimeNanos(Long l) {
                bqc.checkArgument(l != null);
                this.c = l;
                return this;
            }

            public a setSuccessRateEjection(c cVar) {
                this.e = cVar;
                return this;
            }
        }

        public static class b {
            public final Integer a;
            public final Integer b;
            public final Integer c;
            public final Integer d;

            public static class a {
                public Integer a = 85;
                public Integer b = 100;
                public Integer c = 5;
                public Integer d = 50;

                public b build() {
                    return new b(this.a, this.b, this.c, this.d);
                }

                public a setEnforcementPercentage(Integer num) {
                    boolean z = false;
                    bqc.checkArgument(num != null);
                    if (num.intValue() >= 0 && num.intValue() <= 100) {
                        z = true;
                    }
                    bqc.checkArgument(z);
                    this.b = num;
                    return this;
                }

                public a setMinimumHosts(Integer num) {
                    bqc.checkArgument(num != null);
                    bqc.checkArgument(num.intValue() >= 0);
                    this.c = num;
                    return this;
                }

                public a setRequestVolume(Integer num) {
                    bqc.checkArgument(num != null);
                    bqc.checkArgument(num.intValue() >= 0);
                    this.d = num;
                    return this;
                }

                public a setThreshold(Integer num) {
                    boolean z = false;
                    bqc.checkArgument(num != null);
                    if (num.intValue() >= 0 && num.intValue() <= 100) {
                        z = true;
                    }
                    bqc.checkArgument(z);
                    this.a = num;
                    return this;
                }
            }

            public b(Integer num, Integer num2, Integer num3, Integer num4) {
                this.a = num;
                this.b = num2;
                this.c = num3;
                this.d = num4;
            }
        }

        public static class c {
            public final Integer a;
            public final Integer b;
            public final Integer c;
            public final Integer d;

            public static final class a {
                public Integer a = Integer.valueOf(com.haibin.calendarview.b.T0);
                public Integer b = 100;
                public Integer c = 5;
                public Integer d = 100;

                public c build() {
                    return new c(this.a, this.b, this.c, this.d);
                }

                public a setEnforcementPercentage(Integer num) {
                    boolean z = false;
                    bqc.checkArgument(num != null);
                    if (num.intValue() >= 0 && num.intValue() <= 100) {
                        z = true;
                    }
                    bqc.checkArgument(z);
                    this.b = num;
                    return this;
                }

                public a setMinimumHosts(Integer num) {
                    bqc.checkArgument(num != null);
                    bqc.checkArgument(num.intValue() >= 0);
                    this.c = num;
                    return this;
                }

                public a setRequestVolume(Integer num) {
                    bqc.checkArgument(num != null);
                    bqc.checkArgument(num.intValue() >= 0);
                    this.d = num;
                    return this;
                }

                public a setStdevFactor(Integer num) {
                    bqc.checkArgument(num != null);
                    this.a = num;
                    return this;
                }
            }

            public c(Integer num, Integer num2, Integer num3, Integer num4) {
                this.a = num;
                this.b = num2;
                this.c = num3;
                this.d = num4;
            }
        }

        public boolean a() {
            return (this.e == null && this.f == null) ? false : true;
        }

        private g(Long l, Long l2, Long l3, Integer num, c cVar, b bVar, hle.b bVar2) {
            this.a = l;
            this.b = l2;
            this.c = l3;
            this.d = num;
            this.e = cVar;
            this.f = bVar;
            this.g = bVar2;
        }
    }

    public class h extends xy8.k {
        public final xy8.k a;

        public class a extends f22.a {
            public final b a;

            @i1b
            public final f22.a b;

            /* JADX INFO: renamed from: trb$h$a$a, reason: collision with other inner class name */
            public class C0698a extends nf6 {
                public final /* synthetic */ f22 b;

                public C0698a(f22 f22Var) {
                    this.b = f22Var;
                }

                @Override // defpackage.nf6
                public f22 a() {
                    return this.b;
                }

                @Override // defpackage.nf6, defpackage.vif
                public void streamClosed(fhf fhfVar) {
                    a.this.a.j(fhfVar.isOk());
                    a().streamClosed(fhfVar);
                }
            }

            public class b extends f22 {
                public b() {
                }

                @Override // defpackage.vif
                public void streamClosed(fhf fhfVar) {
                    a.this.a.j(fhfVar.isOk());
                }
            }

            public a(@i1b b bVar, f22.a aVar) {
                this.a = bVar;
                this.b = aVar;
            }

            @Override // f22.a
            public f22 newClientStreamTracer(f22.b bVar, bda bdaVar) {
                f22.a aVar = this.b;
                return aVar != null ? new C0698a(aVar.newClientStreamTracer(bVar, bdaVar)) : new b();
            }
        }

        public h(xy8.k kVar) {
            this.a = kVar;
        }

        @Override // xy8.k
        public xy8.g pickSubchannel(xy8.h hVar) {
            xy8.g gVarPickSubchannel = this.a.pickSubchannel(hVar);
            xy8.j subchannel = gVarPickSubchannel.getSubchannel();
            return subchannel != null ? xy8.g.withSubchannel(subchannel, new a((b) subchannel.getAttributes().get(trb.p), gVarPickSubchannel.getStreamTracerFactory())) : gVarPickSubchannel;
        }
    }

    public class i extends xh6 {
        public final xy8.j a;
        public b b;
        public boolean c;
        public zs2 d;
        public xy8.l e;
        public final os1 f;

        public class a implements xy8.l {
            public final xy8.l a;

            public a(xy8.l lVar) {
                this.a = lVar;
            }

            @Override // xy8.l
            public void onSubchannelState(zs2 zs2Var) {
                i.this.d = zs2Var;
                if (i.this.c) {
                    return;
                }
                this.a.onSubchannelState(zs2Var);
            }
        }

        public i(xy8.b bVar, xy8.f fVar) {
            xy8.b.C0784b<xy8.l> c0784b = xy8.c;
            xy8.l lVar = (xy8.l) bVar.getOption(c0784b);
            if (lVar != null) {
                this.e = lVar;
                this.a = fVar.createSubchannel(bVar.toBuilder().addOption(c0784b, new a(lVar)).build());
            } else {
                this.a = fVar.createSubchannel(bVar);
            }
            this.f = this.a.getChannelLogger();
        }

        public void c() {
            this.b = null;
        }

        public void d() {
            this.c = true;
            this.e.onSubchannelState(zs2.forTransientFailure(fhf.t));
            this.f.log(os1.a.INFO, "Subchannel ejected: {0}", this);
        }

        @Override // defpackage.xh6
        public xy8.j delegate() {
            return this.a;
        }

        public boolean e() {
            return this.c;
        }

        public void f(b bVar) {
            this.b = bVar;
        }

        public void g() {
            this.c = false;
            zs2 zs2Var = this.d;
            if (zs2Var != null) {
                this.e.onSubchannelState(zs2Var);
                this.f.log(os1.a.INFO, "Subchannel unejected: {0}", this);
            }
        }

        @Override // defpackage.xh6, xy8.j
        public cc0 getAttributes() {
            return this.b != null ? this.a.getAttributes().toBuilder().set(trb.p, this.b).build() : this.a.getAttributes();
        }

        @Override // defpackage.xh6, xy8.j
        public void shutdown() {
            b bVar = this.b;
            if (bVar != null) {
                bVar.k(this);
            }
            super.shutdown();
        }

        @Override // defpackage.xh6, xy8.j
        public void start(xy8.l lVar) {
            if (this.e != null) {
                super.start(lVar);
            } else {
                this.e = lVar;
                super.start(new a(lVar));
            }
        }

        @Override // defpackage.xh6
        public String toString() {
            return "OutlierDetectionSubchannel{addresses=" + this.a.getAllAddresses() + '}';
        }

        @Override // defpackage.xh6, xy8.j
        public void updateAddresses(List<nw4> list) {
            if (trb.hasSingleAddress(getAllAddresses()) && trb.hasSingleAddress(list)) {
                if (trb.this.g.containsValue(this.b)) {
                    this.b.k(this);
                }
                SocketAddress socketAddress = list.get(0).getAddresses().get(0);
                if (trb.this.g.containsKey(socketAddress)) {
                    trb.this.g.get(socketAddress).c(this);
                }
            } else if (!trb.hasSingleAddress(getAllAddresses()) || trb.hasSingleAddress(list)) {
                if (!trb.hasSingleAddress(getAllAddresses()) && trb.hasSingleAddress(list)) {
                    SocketAddress socketAddress2 = list.get(0).getAddresses().get(0);
                    if (trb.this.g.containsKey(socketAddress2)) {
                        trb.this.g.get(socketAddress2).c(this);
                    }
                }
            } else if (trb.this.g.containsKey(getAddresses().getAddresses().get(0))) {
                b bVar = trb.this.g.get(getAddresses().getAddresses().get(0));
                bVar.k(this);
                bVar.l();
            }
            this.a.updateAddresses(list);
        }
    }

    public interface j {
        @i1b
        static List<j> forConfig(g gVar, os1 os1Var) {
            qk7.a aVarBuilder = qk7.builder();
            if (gVar.e != null) {
                aVarBuilder.add(new k(gVar, os1Var));
            }
            if (gVar.f != null) {
                aVarBuilder.add(new f(gVar, os1Var));
            }
            return aVarBuilder.build();
        }

        void ejectOutliers(c cVar, long j);
    }

    public static class k implements j {
        public final g a;
        public final os1 b;

        public k(g gVar, os1 os1Var) {
            bqc.checkArgument(gVar.e != null, "success rate ejection config is null");
            this.a = gVar;
            this.b = os1Var;
        }

        @nkh
        public static double a(Collection<Double> collection) {
            Iterator<Double> it = collection.iterator();
            double dDoubleValue = 0.0d;
            while (it.hasNext()) {
                dDoubleValue += it.next().doubleValue();
            }
            return dDoubleValue / ((double) collection.size());
        }

        @nkh
        public static double b(Collection<Double> collection, double d) {
            Iterator<Double> it = collection.iterator();
            double d2 = 0.0d;
            while (it.hasNext()) {
                double dDoubleValue = it.next().doubleValue() - d;
                d2 += dDoubleValue * dDoubleValue;
            }
            return Math.sqrt(d2 / ((double) collection.size()));
        }

        @Override // trb.j
        public void ejectOutliers(c cVar, long j) {
            List<b> listTrackersWithVolume = trb.trackersWithVolume(cVar, this.a.e.d.intValue());
            if (listTrackersWithVolume.size() < this.a.e.c.intValue() || listTrackersWithVolume.size() == 0) {
                return;
            }
            ArrayList arrayList = new ArrayList();
            Iterator it = listTrackersWithVolume.iterator();
            while (it.hasNext()) {
                arrayList.add(Double.valueOf(((b) it.next()).p()));
            }
            double dA = a(arrayList);
            double dB = b(arrayList, dA);
            double dIntValue = dA - (((double) (this.a.e.a.intValue() / 1000.0f)) * dB);
            for (b bVar : listTrackersWithVolume) {
                if (cVar.l() >= this.a.d.intValue()) {
                    return;
                }
                if (bVar.p() < dIntValue) {
                    this.b.log(os1.a.DEBUG, "SuccessRate algorithm detected outlier: {0}. Parameters: successRate={1}, mean={2}, stdev={3}, requiredSuccessRate={4}", bVar, Double.valueOf(bVar.p()), Double.valueOf(dA), Double.valueOf(dB), Double.valueOf(dIntValue));
                    if (new Random().nextInt(100) < this.a.e.b.intValue()) {
                        bVar.f(j);
                    }
                }
            }
        }
    }

    public trb(xy8.f fVar, jbg jbgVar) {
        os1 channelLogger = fVar.getChannelLogger();
        this.o = channelLogger;
        d dVar = new d((xy8.f) bqc.checkNotNull(fVar, "helper"));
        this.i = dVar;
        this.j = new hw6(dVar);
        this.g = new c();
        this.h = (xsf) bqc.checkNotNull(fVar.getSynchronizationContext(), "syncContext");
        this.l = (ScheduledExecutorService) bqc.checkNotNull(fVar.getScheduledExecutorService(), "timeService");
        this.k = jbgVar;
        channelLogger.log(os1.a.DEBUG, "OutlierDetection lb created.");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static boolean hasSingleAddress(List<nw4> list) {
        Iterator<nw4> it = list.iterator();
        int size = 0;
        while (it.hasNext()) {
            size += it.next().getAddresses().size();
            if (size > 1) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static List<b> trackersWithVolume(c cVar, int i2) {
        ArrayList arrayList = new ArrayList();
        for (b bVar : cVar.values()) {
            if (bVar.i() >= i2) {
                arrayList.add(bVar);
            }
        }
        return arrayList;
    }

    @Override // defpackage.xy8
    public fhf acceptResolvedAddresses(xy8.i iVar) {
        this.o.log(os1.a.DEBUG, "Received resolution result: {0}", iVar);
        g gVar = (g) iVar.getLoadBalancingPolicyConfig();
        ArrayList arrayList = new ArrayList();
        Iterator<nw4> it = iVar.getAddresses().iterator();
        while (it.hasNext()) {
            arrayList.addAll(it.next().getAddresses());
        }
        this.g.keySet().retainAll(arrayList);
        this.g.q(gVar);
        this.g.n(gVar, arrayList);
        this.j.switchTo(gVar.g.getProvider());
        if (gVar.a()) {
            Long lValueOf = this.n == null ? gVar.a : Long.valueOf(Math.max(0L, gVar.a.longValue() - (this.k.currentTimeNanos() - this.n.longValue())));
            xsf.d dVar = this.m;
            if (dVar != null) {
                dVar.cancel();
                this.g.o();
            }
            this.m = this.h.scheduleWithFixedDelay(new e(gVar, this.o), lValueOf.longValue(), gVar.a.longValue(), TimeUnit.NANOSECONDS, this.l);
        } else {
            xsf.d dVar2 = this.m;
            if (dVar2 != null) {
                dVar2.cancel();
                this.n = null;
                this.g.k();
            }
        }
        this.j.handleResolvedAddresses(iVar.toBuilder().setLoadBalancingPolicyConfig(gVar.g.getConfig()).build());
        return fhf.e;
    }

    @Override // defpackage.xy8
    public void handleNameResolutionError(fhf fhfVar) {
        this.j.handleNameResolutionError(fhfVar);
    }

    @Override // defpackage.xy8
    public void shutdown() {
        this.j.shutdown();
    }
}
