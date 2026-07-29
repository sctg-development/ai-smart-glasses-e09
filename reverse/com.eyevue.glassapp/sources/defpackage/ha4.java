package defpackage;

import androidx.core.app.NotificationCompat;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import java.io.IOException;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.URI;
import java.net.UnknownHostException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Random;
import java.util.Set;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;
import java.util.logging.Level;
import java.util.logging.Logger;

/* JADX INFO: loaded from: classes6.dex */
public class ha4 extends yra {
    public static final String A;
    public static final String B;
    public static final String C;

    @nkh
    public static final String D = "networkaddress.cache.ttl";

    @nkh
    public static final long E = 30;

    @nkh
    public static boolean F = false;

    @nkh
    public static boolean G = false;

    @nkh
    public static boolean H = false;
    public static final g I;
    public static String J = null;
    public static final /* synthetic */ boolean K = false;
    public static final String x = "grpc_config=";
    public static final String z = "_grpc_config.";

    @nkh
    public final m0d a;
    public final Random b = new Random();
    public volatile b c = d.INSTANCE;
    public final AtomicReference<f> d = new AtomicReference<>();
    public final String e;
    public final String f;
    public final int g;
    public final dre.d<Executor> h;
    public final long i;
    public final xsf j;
    public final vhf k;
    public boolean l;
    public boolean m;
    public Executor n;
    public final boolean o;
    public final yra.i p;
    public boolean q;
    public yra.e r;
    public static final Logger s = Logger.getLogger(ha4.class.getName());
    public static final String t = "clientLanguage";
    public static final String u = "percentage";
    public static final String v = "clientHostname";
    public static final String w = "serviceConfig";
    public static final Set<String> y = Collections.unmodifiableSet(new HashSet(Arrays.asList(t, u, v, w)));

    @nkh
    public interface b {
        List<InetAddress> resolveAddress(String str) throws Exception;
    }

    public static final class c {
        public fhf a;
        public List<nw4> b;
        public yra.c c;
        public cc0 d;

        private c() {
        }
    }

    public enum d implements b {
        INSTANCE;

        @Override // ha4.b
        public List<InetAddress> resolveAddress(String str) throws UnknownHostException {
            return Collections.unmodifiableList(Arrays.asList(InetAddress.getAllByName(str)));
        }
    }

    public final class e implements Runnable {
        public final yra.e a;

        public class a implements Runnable {
            public final /* synthetic */ boolean a;

            public a(boolean z) {
                this.a = z;
            }

            @Override // java.lang.Runnable
            public void run() {
                if (this.a) {
                    ha4 ha4Var = ha4.this;
                    ha4Var.l = true;
                    if (ha4Var.i > 0) {
                        ha4.this.k.reset().start();
                    }
                }
                ha4.this.q = false;
            }
        }

        public e(yra.e eVar) {
            this.a = (yra.e) bqc.checkNotNull(eVar, "savedListener");
        }

        @Override // java.lang.Runnable
        public void run() {
            boolean z;
            xsf xsfVar;
            a aVar;
            Logger logger = ha4.s;
            Level level = Level.FINER;
            if (logger.isLoggable(level)) {
                ha4.s.finer("Attempting DNS resolution of " + ha4.this.f);
            }
            c cVarH = null;
            try {
                try {
                    nw4 nw4VarDetectProxy = ha4.this.detectProxy();
                    yra.g.a aVarNewBuilder = yra.g.newBuilder();
                    if (nw4VarDetectProxy != null) {
                        if (ha4.s.isLoggable(level)) {
                            ha4.s.finer("Using proxy address " + nw4VarDetectProxy);
                        }
                        aVarNewBuilder.setAddresses(Collections.singletonList(nw4VarDetectProxy));
                    } else {
                        cVarH = ha4.this.h(false);
                        if (cVarH.a != null) {
                            this.a.onError(cVarH.a);
                            ha4.this.j.execute(new a(cVarH != null && cVarH.a == null));
                            return;
                        }
                        if (cVarH.b != null) {
                            aVarNewBuilder.setAddresses(cVarH.b);
                        }
                        if (cVarH.c != null) {
                            aVarNewBuilder.setServiceConfig(cVarH.c);
                        }
                        cc0 cc0Var = cVarH.d;
                        if (cc0Var != null) {
                            aVarNewBuilder.setAttributes(cc0Var);
                        }
                    }
                    this.a.onResult(aVarNewBuilder.build());
                    z = cVarH != null && cVarH.a == null;
                    xsfVar = ha4.this.j;
                    aVar = new a(z);
                } catch (IOException e) {
                    this.a.onError(fhf.t.withDescription("Unable to resolve host " + ha4.this.f).withCause(e));
                    z = 0 != 0 && null.a == null;
                    xsfVar = ha4.this.j;
                    aVar = new a(z);
                }
                xsfVar.execute(aVar);
            } catch (Throwable th) {
                ha4.this.j.execute(new a(0 != 0 && null.a == null));
                throw th;
            }
        }
    }

    @nkh
    public interface f {
        List<h> resolveSrv(String str) throws Exception;

        List<String> resolveTxt(String str) throws Exception;
    }

    public interface g {
        @i1b
        f newResourceResolver();

        @i1b
        Throwable unavailabilityCause();
    }

    @nkh
    public static final class h {
        public final String a;
        public final int b;

        public h(String str, int i) {
            this.a = str;
            this.b = i;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || h.class != obj.getClass()) {
                return false;
            }
            h hVar = (h) obj;
            return this.b == hVar.b && this.a.equals(hVar.a);
        }

        public int hashCode() {
            return v3b.hashCode(this.a, Integer.valueOf(this.b));
        }

        public String toString() {
            return tia.toStringHelper(this).add("host", this.a).add("port", this.b).toString();
        }
    }

    static {
        String property = System.getProperty("io.grpc.internal.DnsNameResolverProvider.enable_jndi", "true");
        A = property;
        String property2 = System.getProperty("io.grpc.internal.DnsNameResolverProvider.enable_jndi_localhost", "false");
        B = property2;
        String property3 = System.getProperty("io.grpc.internal.DnsNameResolverProvider.enable_service_config", "false");
        C = property3;
        F = Boolean.parseBoolean(property);
        G = Boolean.parseBoolean(property2);
        H = Boolean.parseBoolean(property3);
        I = l(ha4.class.getClassLoader());
    }

    public ha4(@i1b String str, String str2, yra.b bVar, dre.d<Executor> dVar, vhf vhfVar, boolean z2) {
        bqc.checkNotNull(bVar, com.blankj.utilcode.util.f.y);
        this.h = dVar;
        URI uriCreate = URI.create("//" + ((String) bqc.checkNotNull(str2, "name")));
        bqc.checkArgument(uriCreate.getHost() != null, "Invalid DNS name: %s", str2);
        this.e = (String) bqc.checkNotNull(uriCreate.getAuthority(), "nameUri (%s) doesn't have an authority", uriCreate);
        this.f = uriCreate.getHost();
        if (uriCreate.getPort() == -1) {
            this.g = bVar.getDefaultPort();
        } else {
            this.g = uriCreate.getPort();
        }
        this.a = (m0d) bqc.checkNotNull(bVar.getProxyDetector(), "proxyDetector");
        this.i = getNetworkAddressCacheTtlNanos(z2);
        this.k = (vhf) bqc.checkNotNull(vhfVar, NotificationCompat.CATEGORY_STOPWATCH);
        this.j = (xsf) bqc.checkNotNull(bVar.getSynchronizationContext(), "syncContext");
        Executor offloadExecutor = bVar.getOffloadExecutor();
        this.n = offloadExecutor;
        this.o = offloadExecutor == null;
        this.p = (yra.i) bqc.checkNotNull(bVar.getServiceConfigParser(), "serviceConfigParser");
    }

    private boolean cacheRefreshRequired() {
        if (this.l) {
            long j = this.i;
            if (j != 0 && (j <= 0 || this.k.elapsed(TimeUnit.NANOSECONDS) <= this.i)) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    @i1b
    public nw4 detectProxy() throws IOException {
        l0d l0dVarProxyFor = this.a.proxyFor(InetSocketAddress.createUnresolved(this.f, this.g));
        if (l0dVarProxyFor != null) {
            return new nw4(l0dVarProxyFor);
        }
        return null;
    }

    @i1b
    private static final List<String> getClientLanguagesFromChoice(Map<String, ?> map) {
        return ga8.getListOfStrings(map, t);
    }

    @i1b
    private static final List<String> getHostnamesFromChoice(Map<String, ?> map) {
        return ga8.getListOfStrings(map, v);
    }

    private static String getLocalHostname() {
        if (J == null) {
            try {
                J = InetAddress.getLocalHost().getHostName();
            } catch (UnknownHostException e2) {
                throw new RuntimeException(e2);
            }
        }
        return J;
    }

    private static long getNetworkAddressCacheTtlNanos(boolean z2) {
        if (z2) {
            return 0L;
        }
        String property = System.getProperty(D);
        long j = 30;
        if (property != null) {
            try {
                j = Long.parseLong(property);
            } catch (NumberFormatException unused) {
                s.log(Level.WARNING, "Property({0}) valid is not valid number format({1}), fall back to default({2})", new Object[]{D, property, 30L});
            }
        }
        return j > 0 ? TimeUnit.SECONDS.toNanos(j) : j;
    }

    @i1b
    private static final Double getPercentageFromChoice(Map<String, ?> map) {
        return ga8.getNumberAsDouble(map, u);
    }

    @i1b
    @nkh
    public static g l(ClassLoader classLoader) {
        try {
            try {
                try {
                    g gVar = (g) Class.forName("r68", true, classLoader).asSubclass(g.class).getConstructor(null).newInstance(null);
                    if (gVar.unavailabilityCause() == null) {
                        return gVar;
                    }
                    s.log(Level.FINE, "JndiResourceResolverFactory not available, skipping.", gVar.unavailabilityCause());
                    return null;
                } catch (Exception e2) {
                    s.log(Level.FINE, "Can't construct JndiResourceResolverFactory, skipping.", (Throwable) e2);
                    return null;
                }
            } catch (Exception e3) {
                s.log(Level.FINE, "Can't find JndiResourceResolverFactory ctor, skipping.", (Throwable) e3);
                return null;
            }
        } catch (ClassCastException e4) {
            s.log(Level.FINE, "Unable to cast JndiResourceResolverFactory, skipping.", (Throwable) e4);
            return null;
        } catch (ClassNotFoundException e5) {
            s.log(Level.FINE, "Unable to find JndiResourceResolverFactory, skipping.", (Throwable) e5);
            return null;
        }
    }

    @i1b
    @nkh
    public static Map<String, ?> m(Map<String, ?> map, Random random, String str) {
        for (Map.Entry<String, ?> entry : map.entrySet()) {
            uch.verify(y.contains(entry.getKey()), "Bad key: %s", entry);
        }
        List<String> clientLanguagesFromChoice = getClientLanguagesFromChoice(map);
        if (clientLanguagesFromChoice != null && !clientLanguagesFromChoice.isEmpty()) {
            Iterator<String> it = clientLanguagesFromChoice.iterator();
            while (it.hasNext()) {
                if ("java".equalsIgnoreCase(it.next())) {
                }
            }
            return null;
        }
        Double percentageFromChoice = getPercentageFromChoice(map);
        if (percentageFromChoice != null) {
            int iIntValue = percentageFromChoice.intValue();
            uch.verify(iIntValue >= 0 && iIntValue <= 100, "Bad percentage: %s", percentageFromChoice);
            if (random.nextInt(100) >= iIntValue) {
                return null;
            }
        }
        List<String> hostnamesFromChoice = getHostnamesFromChoice(map);
        if (hostnamesFromChoice != null && !hostnamesFromChoice.isEmpty()) {
            Iterator<String> it2 = hostnamesFromChoice.iterator();
            while (it2.hasNext()) {
                if (it2.next().equals(str)) {
                }
            }
            return null;
        }
        Map<String, ?> object = ga8.getObject(map, w);
        if (object != null) {
            return object;
        }
        throw new vch(String.format("key '%s' missing in '%s'", map, w));
    }

    @i1b
    public static yra.c n(List<String> list, Random random, String str) {
        try {
            Iterator<Map<String, ?>> it = o(list).iterator();
            Map<String, ?> mapM = null;
            while (it.hasNext()) {
                try {
                    mapM = m(it.next(), random, str);
                    if (mapM != null) {
                        break;
                    }
                } catch (RuntimeException e2) {
                    return yra.c.fromError(fhf.g.withDescription("failed to pick service config choice").withCause(e2));
                }
            }
            if (mapM == null) {
                return null;
            }
            return yra.c.fromConfig(mapM);
        } catch (IOException | RuntimeException e3) {
            return yra.c.fromError(fhf.g.withDescription("failed to parse TXT records").withCause(e3));
        }
    }

    @nkh
    public static List<Map<String, ?>> o(List<String> list) throws IOException {
        ArrayList arrayList = new ArrayList();
        for (String str : list) {
            if (str.startsWith(x)) {
                Object obj = l98.parse(str.substring(12));
                if (!(obj instanceof List)) {
                    throw new ClassCastException("wrong type " + obj);
                }
                arrayList.addAll(ga8.checkObjectList((List) obj));
            } else {
                s.log(Level.FINE, "Ignoring non service config {0}", new Object[]{str});
            }
        }
        return arrayList;
    }

    @nkh
    public static boolean r(boolean z2, boolean z3, String str) {
        if (!z2) {
            return false;
        }
        if ("localhost".equalsIgnoreCase(str)) {
            return z3;
        }
        if (str.contains(j9h.c)) {
            return false;
        }
        boolean z4 = true;
        for (int i = 0; i < str.length(); i++) {
            char cCharAt = str.charAt(i);
            if (cCharAt != '.') {
                z4 &= cCharAt >= '0' && cCharAt <= '9';
            }
        }
        return true ^ z4;
    }

    private void resolve() {
        if (this.q || this.m || !cacheRefreshRequired()) {
            return;
        }
        this.q = true;
        this.n.execute(new e(this.r));
    }

    private List<nw4> resolveAddresses() {
        Exception e2 = null;
        try {
            try {
                List<InetAddress> listResolveAddress = this.c.resolveAddress(this.f);
                ArrayList arrayList = new ArrayList(listResolveAddress.size());
                Iterator<InetAddress> it = listResolveAddress.iterator();
                while (it.hasNext()) {
                    arrayList.add(new nw4(new InetSocketAddress(it.next(), this.g)));
                }
                return Collections.unmodifiableList(arrayList);
            } catch (Exception e3) {
                e2 = e3;
                w9g.throwIfUnchecked(e2);
                throw new RuntimeException(e2);
            }
        } catch (Throwable th) {
            if (e2 != null) {
                s.log(Level.FINE, "Address resolution failure", (Throwable) e2);
            }
            throw th;
        }
    }

    @i1b
    private yra.c resolveServiceConfig() {
        List<String> listEmptyList = Collections.emptyList();
        f fVarK = k();
        if (fVarK != null) {
            try {
                listEmptyList = fVarK.resolveTxt(z + this.f);
            } catch (Exception e2) {
                s.log(Level.FINE, "ServiceConfig resolution failure", (Throwable) e2);
            }
        }
        if (listEmptyList.isEmpty()) {
            s.log(Level.FINE, "No TXT records found for {0}", new Object[]{this.f});
            return null;
        }
        yra.c cVarN = n(listEmptyList, this.b, getLocalHostname());
        if (cVarN == null) {
            return null;
        }
        if (cVarN.getError() != null) {
            return yra.c.fromError(cVarN.getError());
        }
        return this.p.parseServiceConfig((Map) cVarN.getConfig());
    }

    @Override // defpackage.yra
    public String getServiceAuthority() {
        return this.e;
    }

    public c h(boolean z2) {
        c cVar = new c();
        try {
            cVar.b = resolveAddresses();
        } catch (Exception e2) {
            if (!z2) {
                cVar.a = fhf.t.withDescription("Unable to resolve host " + this.f).withCause(e2);
                return cVar;
            }
        }
        if (H) {
            cVar.c = resolveServiceConfig();
        }
        return cVar;
    }

    @nkh
    public String i() {
        return this.f;
    }

    public final int j() {
        return this.g;
    }

    @i1b
    public f k() {
        g gVar;
        if (!r(F, G, this.f)) {
            return null;
        }
        f fVar = this.d.get();
        return (fVar != null || (gVar = I) == null) ? fVar : gVar.newResourceResolver();
    }

    @nkh
    public void p(b bVar) {
        this.c = bVar;
    }

    @nkh
    public void q(f fVar) {
        this.d.set(fVar);
    }

    @Override // defpackage.yra
    public void refresh() {
        bqc.checkState(this.r != null, "not started");
        resolve();
    }

    @Override // defpackage.yra
    public void shutdown() {
        if (this.m) {
            return;
        }
        this.m = true;
        Executor executor = this.n;
        if (executor == null || !this.o) {
            return;
        }
        this.n = (Executor) dre.release(this.h, executor);
    }

    @Override // defpackage.yra
    public void start(yra.e eVar) {
        bqc.checkState(this.r == null, "already started");
        if (this.o) {
            this.n = (Executor) dre.get(this.h);
        }
        this.r = (yra.e) bqc.checkNotNull(eVar, ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
        resolve();
    }
}
