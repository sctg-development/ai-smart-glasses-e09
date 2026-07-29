package defpackage;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.net.SocketAddress;
import java.net.URI;
import java.net.URISyntaxException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;
import java.util.logging.Level;
import java.util.logging.Logger;

/* JADX INFO: loaded from: classes6.dex */
public final class ke9 extends ie9<ke9> {
    public static final String K = "directaddress";

    @nkh
    public static final long M = 30;
    public static final long S = 16777216;
    public static final long T = 1048576;
    public static final Method U;

    @i1b
    public m0d A;
    public boolean B;
    public boolean C;
    public boolean D;
    public boolean E;
    public boolean F;
    public boolean G;
    public boolean H;
    public final c I;
    public final b J;
    public m3b<? extends Executor> a;
    public m3b<? extends Executor> b;
    public final List<s12> c;
    public bsa d;
    public final List<i22> e;
    public final String f;

    @i1b
    public final ds1 g;

    @i1b
    public final zl1 h;

    @i1b
    public final SocketAddress i;

    @i1b
    public String j;

    @i1b
    public String k;
    public String l;
    public boolean m;
    public gk3 n;
    public no2 o;
    public long p;
    public int q;
    public int r;
    public long s;
    public long t;
    public boolean u;
    public kx7 v;
    public int w;

    @i1b
    public Map<String, ?> x;
    public boolean y;

    @i1b
    public zz0 z;
    public static final Logger L = Logger.getLogger(ke9.class.getName());

    @nkh
    public static final long N = TimeUnit.MINUTES.toMillis(30);
    public static final long O = TimeUnit.SECONDS.toMillis(1);
    public static final m3b<? extends Executor> P = ere.forResource(b07.K);
    public static final gk3 Q = gk3.getDefaultInstance();
    public static final no2 R = no2.getDefaultInstance();

    public interface b {
        int getDefaultPort();
    }

    public interface c {
        h22 buildClientTransportFactory();
    }

    public static class d extends asa {
        public final SocketAddress a;
        public final String b;
        public final Collection<Class<? extends SocketAddress>> c;

        public class a extends yra {
            public a() {
            }

            @Override // defpackage.yra
            public String getServiceAuthority() {
                return d.this.b;
            }

            @Override // defpackage.yra
            public void shutdown() {
            }

            @Override // defpackage.yra
            public void start(yra.e eVar) {
                eVar.onResult(yra.g.newBuilder().setAddresses(Collections.singletonList(new nw4(d.this.a))).setAttributes(cc0.c).build());
            }
        }

        public d(SocketAddress socketAddress, String str) {
            this.a = socketAddress;
            this.b = str;
            this.c = Collections.singleton(socketAddress.getClass());
        }

        @Override // defpackage.asa
        public boolean b() {
            return true;
        }

        @Override // yra.d
        public String getDefaultScheme() {
            return ke9.K;
        }

        @Override // defpackage.asa
        public Collection<Class<? extends SocketAddress>> getProducedSocketAddressTypes() {
            return this.c;
        }

        @Override // yra.d
        public yra newNameResolver(URI uri, yra.b bVar) {
            return new a();
        }

        @Override // defpackage.asa
        public int priority() {
            return 5;
        }
    }

    public static final class e implements b {
        public final int a;

        public e(int i) {
            this.a = i;
        }

        @Override // ke9.b
        public int getDefaultPort() {
            return this.a;
        }
    }

    public static final class f implements b {
        private f() {
        }

        @Override // ke9.b
        public int getDefaultPort() {
            return 443;
        }
    }

    public static class g implements c {
        @Override // ke9.c
        public h22 buildClientTransportFactory() {
            throw new UnsupportedOperationException();
        }
    }

    static {
        Method declaredMethod;
        try {
            Class<?> cls = Class.forName("io.grpc.census.InternalCensusStatsAccessor");
            Class cls2 = Boolean.TYPE;
            declaredMethod = cls.getDeclaredMethod("getClientInterceptor", cls2, cls2, cls2, cls2);
        } catch (ClassNotFoundException e2) {
            L.log(Level.FINE, "Unable to apply census stats", (Throwable) e2);
            declaredMethod = null;
        } catch (NoSuchMethodException e3) {
            L.log(Level.FINE, "Unable to apply census stats", (Throwable) e3);
            declaredMethod = null;
        }
        U = declaredMethod;
    }

    public ke9(String str, c cVar, @i1b b bVar) {
        this(str, null, null, cVar, bVar);
    }

    private static List<?> checkListEntryTypes(List<?> list) {
        ArrayList arrayList = new ArrayList(list.size());
        for (Object obj : list) {
            if (obj == null) {
                arrayList.add(null);
            } else if (obj instanceof Map) {
                arrayList.add(checkMapEntryTypes((Map) obj));
            } else if (obj instanceof List) {
                arrayList.add(checkListEntryTypes((List) obj));
            } else if (obj instanceof String) {
                arrayList.add(obj);
            } else if (obj instanceof Double) {
                arrayList.add(obj);
            } else {
                if (!(obj instanceof Boolean)) {
                    throw new IllegalArgumentException("The entry '" + obj + "' is of type '" + obj.getClass() + "', which is not supported");
                }
                arrayList.add(obj);
            }
        }
        return Collections.unmodifiableList(arrayList);
    }

    @i1b
    private static Map<String, ?> checkMapEntryTypes(@i1b Map<?, ?> map) {
        if (map == null) {
            return null;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry<?, ?> entry : map.entrySet()) {
            bqc.checkArgument(entry.getKey() instanceof String, "The key of the entry '%s' is not of String type", entry);
            String str = (String) entry.getKey();
            Object value = entry.getValue();
            if (value == null) {
                linkedHashMap.put(str, null);
            } else if (value instanceof Map) {
                linkedHashMap.put(str, checkMapEntryTypes((Map) value));
            } else if (value instanceof List) {
                linkedHashMap.put(str, checkListEntryTypes((List) value));
            } else if (value instanceof String) {
                linkedHashMap.put(str, value);
            } else if (value instanceof Double) {
                linkedHashMap.put(str, value);
            } else {
                if (!(value instanceof Boolean)) {
                    throw new IllegalArgumentException("The value of the map entry '" + entry + "' is of type '" + value.getClass() + "', which is not supported");
                }
                linkedHashMap.put(str, value);
            }
        }
        return Collections.unmodifiableMap(linkedHashMap);
    }

    @nkh
    public static String d(SocketAddress socketAddress) {
        try {
            return new URI(K, "", rc4.b + socketAddress, null).toString();
        } catch (URISyntaxException e2) {
            throw new RuntimeException(e2);
        }
    }

    @ka4("ClientTransportFactoryBuilder is required, use a constructor")
    public static ie9<?> forAddress(String str, int i) {
        throw new UnsupportedOperationException("ClientTransportFactoryBuilder is required, use a constructor");
    }

    @ka4("ClientTransportFactoryBuilder is required, use a constructor")
    public static ie9<?> forTarget(String str) {
        throw new UnsupportedOperationException("ClientTransportFactoryBuilder is required, use a constructor");
    }

    @nkh
    public String a(String str) {
        return this.B ? str : b07.checkAuthority(str);
    }

    public int b() {
        return this.J.getDefaultPort();
    }

    @Override // defpackage.ie9
    public he9 build() {
        return new le9(new je9(this, this.I.buildClientTransportFactory(), new c75.a(), ere.forResource(b07.K), b07.M, c(), jbg.a));
    }

    @nkh
    public List<s12> c() {
        boolean z;
        s12 s12Var;
        ArrayList arrayList = new ArrayList(this.c);
        List<s12> clientInterceptors = by7.getClientInterceptors();
        if (clientInterceptors != null) {
            arrayList.addAll(clientInterceptors);
            z = true;
        } else {
            z = false;
        }
        s12 s12Var2 = null;
        if (!z && this.C) {
            Method method = U;
            if (method != null) {
                try {
                    s12Var = (s12) method.invoke(null, Boolean.valueOf(this.D), Boolean.valueOf(this.E), Boolean.valueOf(this.F), Boolean.valueOf(this.G));
                } catch (IllegalAccessException e2) {
                    L.log(Level.FINE, "Unable to apply census stats", (Throwable) e2);
                    s12Var = null;
                } catch (InvocationTargetException e3) {
                    L.log(Level.FINE, "Unable to apply census stats", (Throwable) e3);
                    s12Var = null;
                }
            } else {
                s12Var = null;
            }
            if (s12Var != null) {
                arrayList.add(0, s12Var);
            }
        }
        if (!z && this.H) {
            try {
                s12Var2 = (s12) Class.forName("io.grpc.census.InternalCensusTracingAccessor").getDeclaredMethod("getClientInterceptor", null).invoke(null, null);
            } catch (ClassNotFoundException e4) {
                L.log(Level.FINE, "Unable to apply census stats", (Throwable) e4);
            } catch (IllegalAccessException e5) {
                L.log(Level.FINE, "Unable to apply census stats", (Throwable) e5);
            } catch (NoSuchMethodException e6) {
                L.log(Level.FINE, "Unable to apply census stats", (Throwable) e6);
            } catch (InvocationTargetException e7) {
                L.log(Level.FINE, "Unable to apply census stats", (Throwable) e7);
            }
            if (s12Var2 != null) {
                arrayList.add(0, s12Var2);
            }
        }
        return arrayList;
    }

    @Override // defpackage.ie9
    public /* bridge */ /* synthetic */ ie9 defaultServiceConfig(@i1b Map map) {
        return defaultServiceConfig((Map<String, ?>) map);
    }

    public ke9 disableCheckAuthority() {
        this.B = true;
        return this;
    }

    public ke9 e(bsa bsaVar) {
        this.d = bsaVar;
        return this;
    }

    public ke9 enableCheckAuthority() {
        this.B = false;
        return this;
    }

    public m3b<? extends Executor> getOffloadExecutorPool() {
        return this.b;
    }

    @Override // defpackage.ie9
    public /* bridge */ /* synthetic */ ie9 intercept(List list) {
        return intercept((List<s12>) list);
    }

    public void setStatsEnabled(boolean z) {
        this.C = z;
    }

    public void setStatsRecordFinishedRpcs(boolean z) {
        this.E = z;
    }

    public void setStatsRecordRealTimeMetrics(boolean z) {
        this.F = z;
    }

    public void setStatsRecordRetryMetrics(boolean z) {
        this.G = z;
    }

    public void setStatsRecordStartedRpcs(boolean z) {
        this.D = z;
    }

    public void setTracingEnabled(boolean z) {
        this.H = z;
    }

    public ke9(String str, @i1b ds1 ds1Var, @i1b zl1 zl1Var, c cVar, @i1b b bVar) {
        m3b<? extends Executor> m3bVar = P;
        this.a = m3bVar;
        this.b = m3bVar;
        this.c = new ArrayList();
        this.d = bsa.getDefaultRegistry();
        this.e = new ArrayList();
        this.l = b07.H;
        this.n = Q;
        this.o = R;
        this.p = N;
        this.q = 5;
        this.r = 5;
        this.s = S;
        this.t = 1048576L;
        this.u = true;
        this.v = kx7.instance();
        this.y = true;
        this.C = true;
        this.D = true;
        this.E = true;
        this.F = false;
        this.G = true;
        this.H = true;
        this.f = (String) bqc.checkNotNull(str, "target");
        this.g = ds1Var;
        this.h = zl1Var;
        this.I = (c) bqc.checkNotNull(cVar, "clientTransportFactoryBuilder");
        this.i = null;
        if (bVar != null) {
            this.J = bVar;
        } else {
            this.J = new f();
        }
    }

    @Override // defpackage.ie9
    public ke9 addTransportFilter(i22 i22Var) {
        this.e.add((i22) bqc.checkNotNull(i22Var, "transport filter"));
        return this;
    }

    @Override // defpackage.ie9
    public ke9 compressorRegistry(no2 no2Var) {
        if (no2Var != null) {
            this.o = no2Var;
        } else {
            this.o = R;
        }
        return this;
    }

    @Override // defpackage.ie9
    public ke9 decompressorRegistry(gk3 gk3Var) {
        if (gk3Var != null) {
            this.n = gk3Var;
        } else {
            this.n = Q;
        }
        return this;
    }

    @Override // defpackage.ie9
    public ke9 defaultLoadBalancingPolicy(String str) {
        SocketAddress socketAddress = this.i;
        bqc.checkState(socketAddress == null, "directServerAddress is set (%s), which forbids the use of load-balancing policy", socketAddress);
        bqc.checkArgument(str != null, "policy cannot be null");
        this.l = str;
        return this;
    }

    @Override // defpackage.ie9
    public ke9 defaultServiceConfig(@i1b Map<String, ?> map) {
        this.x = checkMapEntryTypes(map);
        return this;
    }

    @Override // defpackage.ie9
    public ke9 directExecutor() {
        return executor(sia.directExecutor());
    }

    @Override // defpackage.ie9
    public ke9 disableRetry() {
        this.u = false;
        return this;
    }

    @Override // defpackage.ie9
    public ke9 disableServiceConfigLookUp() {
        this.y = false;
        return this;
    }

    @Override // defpackage.ie9
    public ke9 enableRetry() {
        this.u = true;
        return this;
    }

    @Override // defpackage.ie9
    public ke9 executor(Executor executor) {
        if (executor != null) {
            this.a = new zq5(executor);
        } else {
            this.a = P;
        }
        return this;
    }

    @Override // defpackage.ie9
    public ke9 idleTimeout(long j, TimeUnit timeUnit) {
        bqc.checkArgument(j > 0, "idle timeout is %s, but must be positive", j);
        if (timeUnit.toDays(j) >= 30) {
            this.p = -1L;
        } else {
            this.p = Math.max(timeUnit.toMillis(j), O);
        }
        return this;
    }

    @Override // defpackage.ie9
    public ke9 maxHedgedAttempts(int i) {
        this.r = i;
        return this;
    }

    @Override // defpackage.ie9
    public ke9 maxRetryAttempts(int i) {
        this.q = i;
        return this;
    }

    @Override // defpackage.ie9
    public ke9 maxTraceEvents(int i) {
        bqc.checkArgument(i >= 0, "maxTraceEvents must be non-negative");
        this.w = i;
        return this;
    }

    @Override // defpackage.ie9
    @Deprecated
    public ke9 nameResolverFactory(yra.d dVar) {
        SocketAddress socketAddress = this.i;
        bqc.checkState(socketAddress == null, "directServerAddress is set (%s), which forbids the use of NameResolverFactory", socketAddress);
        if (dVar != null) {
            bsa bsaVar = new bsa();
            if (dVar instanceof asa) {
                bsaVar.register((asa) dVar);
            } else {
                bsaVar.register(new zra(dVar));
            }
            this.d = bsaVar;
        } else {
            this.d = bsa.getDefaultRegistry();
        }
        return this;
    }

    @Override // defpackage.ie9
    public ke9 offloadExecutor(Executor executor) {
        if (executor != null) {
            this.b = new zq5(executor);
        } else {
            this.b = P;
        }
        return this;
    }

    @Override // defpackage.ie9
    public ke9 overrideAuthority(String str) {
        this.k = a(str);
        return this;
    }

    @Override // defpackage.ie9
    public ke9 perRpcBufferLimit(long j) {
        bqc.checkArgument(j > 0, "per RPC buffer limit must be positive");
        this.t = j;
        return this;
    }

    @Override // defpackage.ie9
    public ke9 proxyDetector(@i1b m0d m0dVar) {
        this.A = m0dVar;
        return this;
    }

    @Override // defpackage.ie9
    public ke9 retryBufferSize(long j) {
        bqc.checkArgument(j > 0, "retry buffer size must be positive");
        this.s = j;
        return this;
    }

    @Override // defpackage.ie9
    public ke9 setBinaryLog(zz0 zz0Var) {
        this.z = zz0Var;
        return this;
    }

    @Override // defpackage.ie9
    public ke9 userAgent(@i1b String str) {
        this.j = str;
        return this;
    }

    @Override // defpackage.ie9
    public ke9 intercept(List<s12> list) {
        this.c.addAll(list);
        return this;
    }

    @Override // defpackage.ie9
    public ke9 intercept(s12... s12VarArr) {
        return intercept(Arrays.asList(s12VarArr));
    }

    public ke9(SocketAddress socketAddress, String str, c cVar, @i1b b bVar) {
        this(socketAddress, str, null, null, cVar, bVar);
    }

    public ke9(SocketAddress socketAddress, String str, @i1b ds1 ds1Var, @i1b zl1 zl1Var, c cVar, @i1b b bVar) {
        m3b<? extends Executor> m3bVar = P;
        this.a = m3bVar;
        this.b = m3bVar;
        this.c = new ArrayList();
        this.d = bsa.getDefaultRegistry();
        this.e = new ArrayList();
        this.l = b07.H;
        this.n = Q;
        this.o = R;
        this.p = N;
        this.q = 5;
        this.r = 5;
        this.s = S;
        this.t = 1048576L;
        this.u = true;
        this.v = kx7.instance();
        this.y = true;
        this.C = true;
        this.D = true;
        this.E = true;
        this.F = false;
        this.G = true;
        this.H = true;
        this.f = d(socketAddress);
        this.g = ds1Var;
        this.h = zl1Var;
        this.I = (c) bqc.checkNotNull(cVar, "clientTransportFactoryBuilder");
        this.i = socketAddress;
        bsa bsaVar = new bsa();
        bsaVar.register(new d(socketAddress, str));
        this.d = bsaVar;
        if (bVar != null) {
            this.J = bVar;
        } else {
            this.J = new f();
        }
    }
}
