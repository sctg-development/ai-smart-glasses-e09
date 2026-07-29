package defpackage;

import java.net.SocketAddress;
import java.security.cert.Certificate;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import java.util.concurrent.ConcurrentNavigableMap;
import java.util.concurrent.ConcurrentSkipListMap;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.net.ssl.SSLPeerUnverifiedException;
import javax.net.ssl.SSLSession;

/* JADX INFO: loaded from: classes6.dex */
@ex7
public final class kx7 {
    public static final Logger f = Logger.getLogger(kx7.class.getName());
    public static final kx7 g = new kx7();
    public static final /* synthetic */ boolean h = false;
    public final ConcurrentNavigableMap<Long, ey7<j>> a = new ConcurrentSkipListMap();
    public final ConcurrentNavigableMap<Long, ey7<b>> b = new ConcurrentSkipListMap();
    public final ConcurrentMap<Long, ey7<b>> c = new ConcurrentHashMap();
    public final ConcurrentMap<Long, ey7<l>> d = new ConcurrentHashMap();
    public final ConcurrentMap<Long, h> e = new ConcurrentHashMap();

    @ak7
    public static final class b {
        public final String a;
        public final ys2 b;

        @i1b
        public final c c;
        public final long d;
        public final long e;
        public final long f;
        public final long g;
        public final List<hz7> h;
        public final List<hz7> i;

        public static final class a {
            public String a;
            public ys2 b;
            public c c;
            public long d;
            public long e;
            public long f;
            public long g;
            public List<hz7> h = Collections.emptyList();
            public List<hz7> i = Collections.emptyList();

            public b build() {
                return new b(this.a, this.b, this.c, this.d, this.e, this.f, this.g, this.h, this.i);
            }

            public a setCallsFailed(long j) {
                this.f = j;
                return this;
            }

            public a setCallsStarted(long j) {
                this.d = j;
                return this;
            }

            public a setCallsSucceeded(long j) {
                this.e = j;
                return this;
            }

            public a setChannelTrace(c cVar) {
                this.c = cVar;
                return this;
            }

            public a setLastCallStartedNanos(long j) {
                this.g = j;
                return this;
            }

            public a setSockets(List<hz7> list) {
                bqc.checkState(this.h.isEmpty());
                this.i = Collections.unmodifiableList((List) bqc.checkNotNull(list));
                return this;
            }

            public a setState(ys2 ys2Var) {
                this.b = ys2Var;
                return this;
            }

            public a setSubchannels(List<hz7> list) {
                bqc.checkState(this.i.isEmpty());
                this.h = Collections.unmodifiableList((List) bqc.checkNotNull(list));
                return this;
            }

            public a setTarget(String str) {
                this.a = str;
                return this;
            }
        }

        private b(String str, ys2 ys2Var, @i1b c cVar, long j, long j2, long j3, long j4, List<hz7> list, List<hz7> list2) {
            bqc.checkState(list.isEmpty() || list2.isEmpty(), "channels can have subchannels only, subchannels can have either sockets OR subchannels, neither can have both");
            this.a = str;
            this.b = ys2Var;
            this.c = cVar;
            this.d = j;
            this.e = j2;
            this.f = j3;
            this.g = j4;
            this.h = (List) bqc.checkNotNull(list);
            this.i = (List) bqc.checkNotNull(list2);
        }
    }

    @ak7
    public static final class c {
        public final long a;
        public final long b;
        public final List<b> c;

        public static final class a {
            public Long a;
            public Long b;
            public List<b> c = Collections.emptyList();

            public c build() {
                bqc.checkNotNull(this.a, "numEventsLogged");
                bqc.checkNotNull(this.b, "creationTimeNanos");
                return new c(this.a.longValue(), this.b.longValue(), this.c);
            }

            public a setCreationTimeNanos(long j) {
                this.b = Long.valueOf(j);
                return this;
            }

            public a setEvents(List<b> list) {
                this.c = Collections.unmodifiableList(new ArrayList(list));
                return this;
            }

            public a setNumEventsLogged(long j) {
                this.a = Long.valueOf(j);
                return this;
            }
        }

        @ak7
        public static final class b {
            public final String a;
            public final EnumC0479b b;
            public final long c;

            @i1b
            public final hz7 d;

            @i1b
            public final hz7 e;

            public static final class a {
                public String a;
                public EnumC0479b b;
                public Long c;
                public hz7 d;
                public hz7 e;

                public b build() {
                    bqc.checkNotNull(this.a, "description");
                    bqc.checkNotNull(this.b, "severity");
                    bqc.checkNotNull(this.c, "timestampNanos");
                    bqc.checkState(this.d == null || this.e == null, "at least one of channelRef and subchannelRef must be null");
                    return new b(this.a, this.b, this.c.longValue(), this.d, this.e);
                }

                public a setChannelRef(hz7 hz7Var) {
                    this.d = hz7Var;
                    return this;
                }

                public a setDescription(String str) {
                    this.a = str;
                    return this;
                }

                public a setSeverity(EnumC0479b enumC0479b) {
                    this.b = enumC0479b;
                    return this;
                }

                public a setSubchannelRef(hz7 hz7Var) {
                    this.e = hz7Var;
                    return this;
                }

                public a setTimestampNanos(long j) {
                    this.c = Long.valueOf(j);
                    return this;
                }
            }

            /* JADX INFO: renamed from: kx7$c$b$b, reason: collision with other inner class name */
            public enum EnumC0479b {
                CT_UNKNOWN,
                CT_INFO,
                CT_WARNING,
                CT_ERROR
            }

            public boolean equals(Object obj) {
                if (!(obj instanceof b)) {
                    return false;
                }
                b bVar = (b) obj;
                return v3b.equal(this.a, bVar.a) && v3b.equal(this.b, bVar.b) && this.c == bVar.c && v3b.equal(this.d, bVar.d) && v3b.equal(this.e, bVar.e);
            }

            public int hashCode() {
                return v3b.hashCode(this.a, this.b, Long.valueOf(this.c), this.d, this.e);
            }

            public String toString() {
                return tia.toStringHelper(this).add("description", this.a).add("severity", this.b).add("timestampNanos", this.c).add("channelRef", this.d).add("subchannelRef", this.e).toString();
            }

            private b(String str, EnumC0479b enumC0479b, long j, @i1b hz7 hz7Var, @i1b hz7 hz7Var2) {
                this.a = str;
                this.b = (EnumC0479b) bqc.checkNotNull(enumC0479b, "severity");
                this.c = j;
                this.d = hz7Var;
                this.e = hz7Var2;
            }
        }

        private c(long j, long j2, List<b> list) {
            this.a = j;
            this.b = j2;
            this.c = list;
        }
    }

    public static final class d {
        public final String a;

        @i1b
        public final Object b;

        public d(String str, @i1b Object obj) {
            this.a = (String) bqc.checkNotNull(str);
            bqc.checkState(obj == null || obj.getClass().getName().endsWith("com.google.protobuf.Any"), "the 'any' object must be of type com.google.protobuf.Any");
            this.b = obj;
        }
    }

    public static final class e {
        public final List<ey7<b>> a;
        public final boolean b;

        public e(List<ey7<b>> list, boolean z) {
            this.a = (List) bqc.checkNotNull(list);
            this.b = z;
        }
    }

    public static final class g {
        public final List<ey7<j>> a;
        public final boolean b;

        public g(List<ey7<j>> list, boolean z) {
            this.a = (List) bqc.checkNotNull(list);
            this.b = z;
        }
    }

    public static final class h extends ConcurrentSkipListMap<Long, ey7<l>> {
        private static final long serialVersionUID = -7883772124944661414L;

        private h() {
        }
    }

    public static final class i {
        public final List<hz7> a;
        public final boolean b;

        public i(List<hz7> list, boolean z) {
            this.a = list;
            this.b = z;
        }
    }

    @ak7
    public static final class j {
        public final long a;
        public final long b;
        public final long c;
        public final long d;
        public final List<ey7<l>> e;

        public static final class a {
            public long a;
            public long b;
            public long c;
            public long d;
            public List<ey7<l>> e = new ArrayList();

            public a addListenSockets(List<ey7<l>> list) {
                bqc.checkNotNull(list, "listenSockets");
                Iterator<ey7<l>> it = list.iterator();
                while (it.hasNext()) {
                    this.e.add((ey7) bqc.checkNotNull(it.next(), "null listen socket"));
                }
                return this;
            }

            public j build() {
                return new j(this.a, this.b, this.c, this.d, this.e);
            }

            public a setCallsFailed(long j) {
                this.c = j;
                return this;
            }

            public a setCallsStarted(long j) {
                this.a = j;
                return this;
            }

            public a setCallsSucceeded(long j) {
                this.b = j;
                return this;
            }

            public a setLastCallStartedNanos(long j) {
                this.d = j;
                return this;
            }
        }

        public j(long j, long j2, long j3, long j4, List<ey7<l>> list) {
            this.a = j;
            this.b = j2;
            this.c = j3;
            this.d = j4;
            this.e = (List) bqc.checkNotNull(list);
        }
    }

    public static final class k {
        public final Map<String, String> a;

        @i1b
        public final Integer b;

        @i1b
        public final Integer c;

        @i1b
        public final m d;

        public static final class a {
            public final Map<String, String> a = new HashMap();
            public m b;
            public Integer c;
            public Integer d;

            public a addOption(String str, String str2) {
                this.a.put(str, (String) bqc.checkNotNull(str2));
                return this;
            }

            public k build() {
                return new k(this.c, this.d, this.b, this.a);
            }

            public a setSocketOptionLingerSeconds(Integer num) {
                this.d = num;
                return this;
            }

            public a setSocketOptionTimeoutMillis(Integer num) {
                this.c = num;
                return this;
            }

            public a setTcpInfo(m mVar) {
                this.b = mVar;
                return this;
            }

            public a addOption(String str, int i) {
                this.a.put(str, Integer.toString(i));
                return this;
            }

            public a addOption(String str, boolean z) {
                this.a.put(str, Boolean.toString(z));
                return this;
            }
        }

        public k(@i1b Integer num, @i1b Integer num2, @i1b m mVar, Map<String, String> map) {
            bqc.checkNotNull(map);
            this.b = num;
            this.c = num2;
            this.d = mVar;
            this.a = Collections.unmodifiableMap(new HashMap(map));
        }
    }

    public static final class l {

        @i1b
        public final o a;

        @i1b
        public final SocketAddress b;

        @i1b
        public final SocketAddress c;
        public final k d;

        @i1b
        public final f e;

        public l(o oVar, @i1b SocketAddress socketAddress, @i1b SocketAddress socketAddress2, k kVar, f fVar) {
            this.a = oVar;
            this.b = (SocketAddress) bqc.checkNotNull(socketAddress, "local socket");
            this.c = socketAddress2;
            this.d = (k) bqc.checkNotNull(kVar);
            this.e = fVar;
        }
    }

    public static final class m {
        public final int A;
        public final int B;
        public final int C;
        public final int a;
        public final int b;
        public final int c;
        public final int d;
        public final int e;
        public final int f;
        public final int g;
        public final int h;
        public final int i;
        public final int j;
        public final int k;
        public final int l;
        public final int m;
        public final int n;
        public final int o;
        public final int p;
        public final int q;
        public final int r;
        public final int s;
        public final int t;
        public final int u;
        public final int v;
        public final int w;
        public final int x;
        public final int y;
        public final int z;

        public static final class a {
            public int A;
            public int B;
            public int C;
            public int a;
            public int b;
            public int c;
            public int d;
            public int e;
            public int f;
            public int g;
            public int h;
            public int i;
            public int j;
            public int k;
            public int l;
            public int m;
            public int n;
            public int o;
            public int p;
            public int q;
            public int r;
            public int s;
            public int t;
            public int u;
            public int v;
            public int w;
            public int x;
            public int y;
            public int z;

            public m build() {
                return new m(this.a, this.b, this.c, this.d, this.e, this.f, this.g, this.h, this.i, this.j, this.k, this.l, this.m, this.n, this.o, this.p, this.q, this.r, this.s, this.t, this.u, this.v, this.w, this.x, this.y, this.z, this.A, this.B, this.C);
            }

            public a setAdvmss(int i) {
                this.B = i;
                return this;
            }

            public a setAto(int i) {
                this.j = i;
                return this;
            }

            public a setBackoff(int i) {
                this.e = i;
                return this;
            }

            public a setCaState(int i) {
                this.b = i;
                return this;
            }

            public a setFackets(int i) {
                this.q = i;
                return this;
            }

            public a setLastAckRecv(int i) {
                this.u = i;
                return this;
            }

            public a setLastAckSent(int i) {
                this.s = i;
                return this;
            }

            public a setLastDataRecv(int i) {
                this.t = i;
                return this;
            }

            public a setLastDataSent(int i) {
                this.r = i;
                return this;
            }

            public a setLost(int i) {
                this.o = i;
                return this;
            }

            public a setOptions(int i) {
                this.f = i;
                return this;
            }

            public a setPmtu(int i) {
                this.v = i;
                return this;
            }

            public a setProbes(int i) {
                this.d = i;
                return this;
            }

            public a setRcvMss(int i) {
                this.l = i;
                return this;
            }

            public a setRcvSsthresh(int i) {
                this.w = i;
                return this;
            }

            public a setRcvWscale(int i) {
                this.h = i;
                return this;
            }

            public a setReordering(int i) {
                this.C = i;
                return this;
            }

            public a setRetrans(int i) {
                this.p = i;
                return this;
            }

            public a setRetransmits(int i) {
                this.c = i;
                return this;
            }

            public a setRto(int i) {
                this.i = i;
                return this;
            }

            public a setRtt(int i) {
                this.x = i;
                return this;
            }

            public a setRttvar(int i) {
                this.y = i;
                return this;
            }

            public a setSacked(int i) {
                this.n = i;
                return this;
            }

            public a setSndCwnd(int i) {
                this.A = i;
                return this;
            }

            public a setSndMss(int i) {
                this.k = i;
                return this;
            }

            public a setSndSsthresh(int i) {
                this.z = i;
                return this;
            }

            public a setSndWscale(int i) {
                this.g = i;
                return this;
            }

            public a setState(int i) {
                this.a = i;
                return this;
            }

            public a setUnacked(int i) {
                this.m = i;
                return this;
            }
        }

        public m(int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9, int i10, int i11, int i12, int i13, int i14, int i15, int i16, int i17, int i18, int i19, int i20, int i21, int i22, int i23, int i24, int i25, int i26, int i27, int i28, int i29) {
            this.a = i;
            this.b = i2;
            this.c = i3;
            this.d = i4;
            this.e = i5;
            this.f = i6;
            this.g = i7;
            this.h = i8;
            this.i = i9;
            this.j = i10;
            this.k = i11;
            this.l = i12;
            this.m = i13;
            this.n = i14;
            this.o = i15;
            this.p = i16;
            this.q = i17;
            this.r = i18;
            this.s = i19;
            this.t = i20;
            this.u = i21;
            this.v = i22;
            this.w = i23;
            this.x = i24;
            this.y = i25;
            this.z = i26;
            this.A = i27;
            this.B = i28;
            this.C = i29;
        }
    }

    @ak7
    public static final class o {
        public final long a;
        public final long b;
        public final long c;
        public final long d;
        public final long e;
        public final long f;
        public final long g;
        public final long h;
        public final long i;
        public final long j;
        public final long k;
        public final long l;

        public o(long j, long j2, long j3, long j4, long j5, long j6, long j7, long j8, long j9, long j10, long j11, long j12) {
            this.a = j;
            this.b = j2;
            this.c = j3;
            this.d = j4;
            this.e = j5;
            this.f = j6;
            this.g = j7;
            this.h = j8;
            this.i = j9;
            this.j = j10;
            this.k = j11;
            this.l = j12;
        }
    }

    @nkh
    public kx7() {
    }

    private static <T extends ey7<?>> void add(Map<Long, T> map, T t) {
        map.put(Long.valueOf(t.getLogId().getId()), t);
    }

    private static <T extends ey7<?>> boolean contains(Map<Long, T> map, jy7 jy7Var) {
        return map.containsKey(Long.valueOf(jy7Var.getId()));
    }

    private ey7<l> getServerSocket(long j2) {
        Iterator<h> it = this.e.values().iterator();
        while (it.hasNext()) {
            ey7<l> ey7Var = it.next().get(Long.valueOf(j2));
            if (ey7Var != null) {
                return ey7Var;
            }
        }
        return null;
    }

    public static long id(hz7 hz7Var) {
        return hz7Var.getLogId().getId();
    }

    public static kx7 instance() {
        return g;
    }

    private static <T extends ey7<?>> void remove(Map<Long, T> map, T t) {
        map.remove(Long.valueOf(id(t)));
    }

    public void addClientSocket(ey7<l> ey7Var) {
        add(this.d, ey7Var);
    }

    public void addListenSocket(ey7<l> ey7Var) {
        add(this.d, ey7Var);
    }

    public void addRootChannel(ey7<b> ey7Var) {
        add(this.b, ey7Var);
    }

    public void addServer(ey7<j> ey7Var) {
        this.e.put(Long.valueOf(id(ey7Var)), new h());
        add(this.a, ey7Var);
    }

    public void addServerSocket(ey7<j> ey7Var, ey7<l> ey7Var2) {
        add(this.e.get(Long.valueOf(id(ey7Var))), ey7Var2);
    }

    public void addSubchannel(ey7<b> ey7Var) {
        add(this.c, ey7Var);
    }

    @nkh
    public boolean containsClientSocket(jy7 jy7Var) {
        return contains(this.d, jy7Var);
    }

    @nkh
    public boolean containsServer(jy7 jy7Var) {
        return contains(this.a, jy7Var);
    }

    @nkh
    public boolean containsSubchannel(jy7 jy7Var) {
        return contains(this.c, jy7Var);
    }

    @i1b
    public ey7<b> getChannel(long j2) {
        return this.b.get(Long.valueOf(j2));
    }

    public ey7<b> getRootChannel(long j2) {
        return this.b.get(Long.valueOf(j2));
    }

    public e getRootChannels(long j2, int i2) {
        ArrayList arrayList = new ArrayList();
        Iterator<ey7<b>> it = this.b.tailMap(Long.valueOf(j2)).values().iterator();
        while (it.hasNext() && arrayList.size() < i2) {
            arrayList.add(it.next());
        }
        return new e(arrayList, !it.hasNext());
    }

    @i1b
    public ey7<j> getServer(long j2) {
        return this.a.get(Long.valueOf(j2));
    }

    @i1b
    public i getServerSockets(long j2, long j3, int i2) {
        h hVar = this.e.get(Long.valueOf(j2));
        if (hVar == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList(i2);
        Iterator<ey7<l>> it = hVar.tailMap(Long.valueOf(j3)).values().iterator();
        while (arrayList.size() < i2 && it.hasNext()) {
            arrayList.add(it.next());
        }
        return new i(arrayList, !it.hasNext());
    }

    public g getServers(long j2, int i2) {
        ArrayList arrayList = new ArrayList(i2);
        Iterator<ey7<j>> it = this.a.tailMap(Long.valueOf(j2)).values().iterator();
        while (it.hasNext() && arrayList.size() < i2) {
            arrayList.add(it.next());
        }
        return new g(arrayList, !it.hasNext());
    }

    @i1b
    public ey7<l> getSocket(long j2) {
        ey7<l> ey7Var = this.d.get(Long.valueOf(j2));
        return ey7Var != null ? ey7Var : getServerSocket(j2);
    }

    @i1b
    public ey7<b> getSubchannel(long j2) {
        return this.c.get(Long.valueOf(j2));
    }

    public void removeClientSocket(ey7<l> ey7Var) {
        remove(this.d, ey7Var);
    }

    public void removeListenSocket(ey7<l> ey7Var) {
        remove(this.d, ey7Var);
    }

    public void removeRootChannel(ey7<b> ey7Var) {
        remove(this.b, ey7Var);
    }

    public void removeServer(ey7<j> ey7Var) {
        remove(this.a, ey7Var);
        this.e.remove(Long.valueOf(id(ey7Var)));
    }

    public void removeServerSocket(ey7<j> ey7Var, ey7<l> ey7Var2) {
        remove(this.e.get(Long.valueOf(id(ey7Var))), ey7Var2);
    }

    public void removeSubchannel(ey7<b> ey7Var) {
        remove(this.c, ey7Var);
    }

    public static final class f {

        @i1b
        public final n a;

        @i1b
        public final d b;

        public f(n nVar) {
            this.a = (n) bqc.checkNotNull(nVar);
            this.b = null;
        }

        public f(d dVar) {
            this.a = null;
            this.b = (d) bqc.checkNotNull(dVar);
        }
    }

    @ak7
    public static final class n {
        public final String a;

        @i1b
        public final Certificate b;

        @i1b
        public final Certificate c;

        public n(String str, Certificate certificate, Certificate certificate2) {
            this.a = str;
            this.b = certificate;
            this.c = certificate2;
        }

        public n(SSLSession sSLSession) {
            String cipherSuite = sSLSession.getCipherSuite();
            Certificate[] localCertificates = sSLSession.getLocalCertificates();
            Certificate certificate = null;
            Certificate certificate2 = localCertificates != null ? localCertificates[0] : null;
            try {
                Certificate[] peerCertificates = sSLSession.getPeerCertificates();
                if (peerCertificates != null) {
                    certificate = peerCertificates[0];
                }
            } catch (SSLPeerUnverifiedException e) {
                kx7.f.log(Level.FINE, String.format("Peer cert not available for peerHost=%s", sSLSession.getPeerHost()), (Throwable) e);
            }
            this.a = cipherSuite;
            this.b = certificate2;
            this.c = certificate;
        }
    }
}
