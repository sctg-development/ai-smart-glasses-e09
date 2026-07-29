package defpackage;

import java.net.SocketAddress;
import java.net.URI;
import java.net.URISyntaxException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;

/* JADX INFO: loaded from: classes6.dex */
@e9g
@ex7
public final class ne9 {
    public static final Logger c = Logger.getLogger(ne9.class.getName());
    public static ne9 d;

    @i07("this")
    public final LinkedHashSet<me9> a = new LinkedHashSet<>();

    @i07("this")
    public List<me9> b = Collections.emptyList();

    public class a implements Comparator<me9> {
        public a() {
        }

        @Override // java.util.Comparator
        public int compare(me9 me9Var, me9 me9Var2) {
            return me9Var.priority() - me9Var2.priority();
        }
    }

    public static final class b implements vle.b<me9> {
        private b() {
        }

        public /* synthetic */ b(a aVar) {
            this();
        }

        @Override // vle.b
        public int getPriority(me9 me9Var) {
            return me9Var.priority();
        }

        @Override // vle.b
        public boolean isAvailable(me9 me9Var) {
            return me9Var.isAvailable();
        }
    }

    public static final class c extends RuntimeException {
        private static final long serialVersionUID = 1;

        public c(String str) {
            super(str);
        }
    }

    @nkh
    public static List<Class<?>> a() {
        ArrayList arrayList = new ArrayList();
        try {
            arrayList.add(djb.class);
        } catch (ClassNotFoundException e) {
            c.log(Level.FINE, "Unable to find OkHttpChannelProvider", (Throwable) e);
        }
        try {
            arrayList.add(Class.forName("io.grpc.netty.NettyChannelProvider"));
        } catch (ClassNotFoundException e2) {
            c.log(Level.FINE, "Unable to find NettyChannelProvider", (Throwable) e2);
        }
        try {
            arrayList.add(Class.forName("io.grpc.netty.UdsNettyChannelProvider"));
        } catch (ClassNotFoundException e3) {
            c.log(Level.FINE, "Unable to find UdsNettyChannelProvider", (Throwable) e3);
        }
        return Collections.unmodifiableList(arrayList);
    }

    private synchronized void addProvider(me9 me9Var) {
        bqc.checkArgument(me9Var.isAvailable(), "isAvailable() returned false");
        this.a.add(me9Var);
    }

    public static synchronized ne9 getDefaultRegistry() {
        try {
            if (d == null) {
                List<me9> listLoadAll = vle.loadAll(me9.class, a(), me9.class.getClassLoader(), new b(null));
                d = new ne9();
                for (me9 me9Var : listLoadAll) {
                    c.fine("Service loader found " + me9Var);
                    d.addProvider(me9Var);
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

    @nkh
    public ie9<?> b(bsa bsaVar, String str, ds1 ds1Var) {
        asa providerForScheme;
        try {
            providerForScheme = bsaVar.getProviderForScheme(new URI(str).getScheme());
        } catch (URISyntaxException unused) {
            providerForScheme = null;
        }
        if (providerForScheme == null) {
            providerForScheme = bsaVar.getProviderForScheme(bsaVar.getDefaultScheme());
        }
        Collection<Class<? extends SocketAddress>> producedSocketAddressTypes = providerForScheme != null ? providerForScheme.getProducedSocketAddressTypes() : Collections.emptySet();
        if (e().isEmpty()) {
            throw new c("No functional channel service provider found. Try adding a dependency on the grpc-okhttp, grpc-netty, or grpc-netty-shaded artifact");
        }
        StringBuilder sb = new StringBuilder();
        for (me9 me9Var : e()) {
            if (me9Var.a().containsAll(producedSocketAddressTypes)) {
                me9.a aVarNewChannelBuilder = me9Var.newChannelBuilder(str, ds1Var);
                if (aVarNewChannelBuilder.getChannelBuilder() != null) {
                    return aVarNewChannelBuilder.getChannelBuilder();
                }
                sb.append("; ");
                sb.append(me9Var.getClass().getName());
                sb.append(": ");
                sb.append(aVarNewChannelBuilder.getError());
            } else {
                sb.append("; ");
                sb.append(me9Var.getClass().getName());
                sb.append(": does not support 1 or more of ");
                sb.append(Arrays.toString(producedSocketAddressTypes.toArray()));
            }
        }
        throw new c(sb.substring(2));
    }

    public ie9<?> c(String str, ds1 ds1Var) {
        return b(bsa.getDefaultRegistry(), str, ds1Var);
    }

    public me9 d() {
        List<me9> listE = e();
        if (listE.isEmpty()) {
            return null;
        }
        return listE.get(0);
    }

    public synchronized void deregister(me9 me9Var) {
        this.a.remove(me9Var);
        refreshProviders();
    }

    @nkh
    public synchronized List<me9> e() {
        return this.b;
    }

    public synchronized void register(me9 me9Var) {
        addProvider(me9Var);
        refreshProviders();
    }
}
