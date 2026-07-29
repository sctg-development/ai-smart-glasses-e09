package defpackage;

import java.net.URI;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.logging.Level;
import java.util.logging.Logger;

/* JADX INFO: loaded from: classes6.dex */
@h55("https://github.com/grpc/grpc-java/issues/4159")
@e9g
public final class bsa {
    public static final Logger e = Logger.getLogger(bsa.class.getName());
    public static bsa f = null;
    public static final String g = "unknown";
    public final yra.d a = new b();

    @i07("this")
    public String b = "unknown";

    @i07("this")
    public final LinkedHashSet<asa> c = new LinkedHashSet<>();

    @i07("this")
    public uk7<String, asa> d = uk7.of();

    public final class b extends yra.d {
        private b() {
        }

        @Override // yra.d
        public String getDefaultScheme() {
            return bsa.this.getDefaultScheme();
        }

        @Override // yra.d
        @i1b
        public yra newNameResolver(URI uri, yra.b bVar) {
            asa providerForScheme = bsa.this.getProviderForScheme(uri.getScheme());
            if (providerForScheme == null) {
                return null;
            }
            return providerForScheme.newNameResolver(uri, bVar);
        }
    }

    public static final class c implements vle.b<asa> {
        private c() {
        }

        @Override // vle.b
        public int getPriority(asa asaVar) {
            return asaVar.priority();
        }

        @Override // vle.b
        public boolean isAvailable(asa asaVar) {
            return asaVar.b();
        }
    }

    @nkh
    public static List<Class<?>> a() {
        ArrayList arrayList = new ArrayList();
        try {
            arrayList.add(Class.forName("ia4"));
        } catch (ClassNotFoundException e2) {
            e.log(Level.FINE, "Unable to find DNS NameResolver", (Throwable) e2);
        }
        return Collections.unmodifiableList(arrayList);
    }

    private synchronized void addProvider(asa asaVar) {
        bqc.checkArgument(asaVar.b(), "isAvailable() returned false");
        this.c.add(asaVar);
    }

    public static synchronized bsa getDefaultRegistry() {
        try {
            if (f == null) {
                List<asa> listLoadAll = vle.loadAll(asa.class, a(), asa.class.getClassLoader(), new c());
                if (listLoadAll.isEmpty()) {
                    e.warning("No NameResolverProviders found via ServiceLoader, including for DNS. This is probably due to a broken build. If using ProGuard, check your configuration");
                }
                f = new bsa();
                for (asa asaVar : listLoadAll) {
                    e.fine("Service loader found " + asaVar);
                    f.addProvider(asaVar);
                }
                f.refreshProviders();
            }
        } catch (Throwable th) {
            throw th;
        }
        return f;
    }

    private synchronized void refreshProviders() {
        try {
            HashMap map = new HashMap();
            String strA = "unknown";
            int iPriority = Integer.MIN_VALUE;
            for (asa asaVar : this.c) {
                String strA2 = asaVar.a();
                asa asaVar2 = (asa) map.get(strA2);
                if (asaVar2 == null || asaVar2.priority() < asaVar.priority()) {
                    map.put(strA2, asaVar);
                }
                if (iPriority < asaVar.priority()) {
                    iPriority = asaVar.priority();
                    strA = asaVar.a();
                }
            }
            this.d = uk7.copyOf((Map) map);
            this.b = strA;
        } catch (Throwable th) {
            throw th;
        }
    }

    public yra.d asFactory() {
        return this.a;
    }

    @nkh
    public synchronized Map<String, asa> b() {
        return this.d;
    }

    public synchronized void deregister(asa asaVar) {
        this.c.remove(asaVar);
        refreshProviders();
    }

    public synchronized String getDefaultScheme() {
        return this.b;
    }

    public asa getProviderForScheme(String str) {
        if (str == null) {
            return null;
        }
        return b().get(str.toLowerCase(Locale.US));
    }

    public synchronized void register(asa asaVar) {
        addProvider(asaVar);
        refreshProviders();
    }
}
