package defpackage;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;

/* JADX INFO: loaded from: classes6.dex */
@e9g
@ex7
public final class qke {
    public static final Logger c = Logger.getLogger(qke.class.getName());
    public static qke d;

    @i07("this")
    public final LinkedHashSet<pke> a = new LinkedHashSet<>();

    @i07("this")
    public List<pke> b = Collections.emptyList();

    public class a implements Comparator<pke> {
        public a() {
        }

        @Override // java.util.Comparator
        public int compare(pke pkeVar, pke pkeVar2) {
            return pkeVar.d() - pkeVar2.d();
        }
    }

    public static final class b extends RuntimeException {
        private static final long serialVersionUID = 1;

        public b(String str) {
            super(str);
        }
    }

    public static final class c implements vle.b<pke> {
        private c() {
        }

        public /* synthetic */ c(a aVar) {
            this();
        }

        @Override // vle.b
        public int getPriority(pke pkeVar) {
            return pkeVar.d();
        }

        @Override // vle.b
        public boolean isAvailable(pke pkeVar) {
            return pkeVar.b();
        }
    }

    @nkh
    public static List<Class<?>> a() {
        ArrayList arrayList = new ArrayList();
        try {
            arrayList.add(pjb.class);
        } catch (ClassNotFoundException e) {
            c.log(Level.FINE, "Unable to find OkHttpServerProvider", (Throwable) e);
        }
        return Collections.unmodifiableList(arrayList);
    }

    private synchronized void addProvider(pke pkeVar) {
        bqc.checkArgument(pkeVar.b(), "isAvailable() returned false");
        this.a.add(pkeVar);
    }

    public static synchronized qke getDefaultRegistry() {
        try {
            if (d == null) {
                List<pke> listLoadAll = vle.loadAll(pke.class, a(), pke.class.getClassLoader(), new c(null));
                d = new qke();
                for (pke pkeVar : listLoadAll) {
                    c.fine("Service loader found " + pkeVar);
                    d.addProvider(pkeVar);
                }
                d.refreshProviders();
            }
        } catch (Throwable th) {
            throw th;
        }
        return d;
    }

    private synchronized void refreshProviders() {
        ArrayList arrayList = new ArrayList(this.a);
        Collections.sort(arrayList, Collections.reverseOrder(new a()));
        this.b = Collections.unmodifiableList(arrayList);
    }

    public xje<?> b(int i, gke gkeVar) {
        if (d().isEmpty()) {
            throw new b("No functional server found. Try adding a dependency on the grpc-netty, grpc-netty-shaded, or grpc-okhttp artifact");
        }
        StringBuilder sb = new StringBuilder();
        for (pke pkeVar : d()) {
            pke.a aVarC = pkeVar.c(i, gkeVar);
            if (aVarC.getServerBuilder() != null) {
                return aVarC.getServerBuilder();
            }
            sb.append("; ");
            sb.append(pkeVar.getClass().getName());
            sb.append(": ");
            sb.append(aVarC.getError());
        }
        throw new b(sb.substring(2));
    }

    public pke c() {
        List<pke> listD = d();
        if (listD.isEmpty()) {
            return null;
        }
        return listD.get(0);
    }

    @nkh
    public synchronized List<pke> d() {
        return this.b;
    }

    public synchronized void deregister(pke pkeVar) {
        this.a.remove(pkeVar);
        refreshProviders();
    }

    public synchronized void register(pke pkeVar) {
        addProvider(pkeVar);
        refreshProviders();
    }
}
