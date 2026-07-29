package defpackage;

import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.logging.Level;
import java.util.logging.Logger;

/* JADX INFO: loaded from: classes6.dex */
@h55("https://github.com/grpc/grpc-java/issues/1771")
@e9g
public final class zy8 {
    public static zy8 d;
    public final LinkedHashSet<yy8> a = new LinkedHashSet<>();
    public final LinkedHashMap<String, yy8> b = new LinkedHashMap<>();
    public static final Logger c = Logger.getLogger(zy8.class.getName());
    public static final Iterable<Class<?>> e = a();

    public static final class a implements vle.b<yy8> {
        @Override // vle.b
        public int getPriority(yy8 yy8Var) {
            return yy8Var.getPriority();
        }

        @Override // vle.b
        public boolean isAvailable(yy8 yy8Var) {
            return yy8Var.isAvailable();
        }
    }

    @nkh
    public static List<Class<?>> a() {
        ArrayList arrayList = new ArrayList();
        try {
            arrayList.add(Class.forName("oec"));
        } catch (ClassNotFoundException e2) {
            c.log(Level.WARNING, "Unable to find pick-first LoadBalancer", (Throwable) e2);
        }
        try {
            arrayList.add(Class.forName("xae$a"));
        } catch (ClassNotFoundException e3) {
            c.log(Level.FINE, "Unable to find round-robin LoadBalancer", (Throwable) e3);
        }
        return Collections.unmodifiableList(arrayList);
    }

    private synchronized void addProvider(yy8 yy8Var) {
        bqc.checkArgument(yy8Var.isAvailable(), "isAvailable() returned false");
        this.a.add(yy8Var);
    }

    public static synchronized zy8 getDefaultRegistry() {
        try {
            if (d == null) {
                List<yy8> listLoadAll = vle.loadAll(yy8.class, e, yy8.class.getClassLoader(), new a());
                d = new zy8();
                for (yy8 yy8Var : listLoadAll) {
                    c.fine("Service loader found " + yy8Var);
                    d.addProvider(yy8Var);
                }
                d.refreshProviderMap();
            }
        } catch (Throwable th) {
            throw th;
        }
        return d;
    }

    private synchronized void refreshProviderMap() {
        try {
            this.b.clear();
            for (yy8 yy8Var : this.a) {
                String policyName = yy8Var.getPolicyName();
                yy8 yy8Var2 = this.b.get(policyName);
                if (yy8Var2 == null || yy8Var2.getPriority() < yy8Var.getPriority()) {
                    this.b.put(policyName, yy8Var);
                }
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    @nkh
    public synchronized Map<String, yy8> b() {
        return new LinkedHashMap(this.b);
    }

    public synchronized void deregister(yy8 yy8Var) {
        this.a.remove(yy8Var);
        refreshProviderMap();
    }

    @i1b
    public synchronized yy8 getProvider(String str) {
        return this.b.get(bqc.checkNotNull(str, "policy"));
    }

    public synchronized void register(yy8 yy8Var) {
        addProvider(yy8Var);
        refreshProviderMap();
    }
}
