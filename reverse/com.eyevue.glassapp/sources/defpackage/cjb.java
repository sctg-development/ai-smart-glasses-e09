package defpackage;

import com.squareup.okhttp.ConnectionSpec;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.net.InetSocketAddress;
import java.net.SocketAddress;
import java.security.GeneralSecurityException;
import java.security.KeyStore;
import java.security.PrivateKey;
import java.security.cert.X509Certificate;
import java.util.Collection;
import java.util.Collections;
import java.util.EnumSet;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.net.SocketFactory;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.KeyManager;
import javax.net.ssl.KeyManagerFactory;
import javax.net.ssl.SSLContext;
import javax.net.ssl.SSLSocketFactory;
import javax.net.ssl.TrustManager;
import javax.net.ssl.TrustManagerFactory;

/* JADX INFO: loaded from: classes6.dex */
@h55("https://github.com/grpc/grpc-java/issues/1785")
public final class cjb extends hf6<cjb> {
    public static final int s = 65535;
    public static final dre.d<Executor> v;
    public static final m3b<Executor> w;
    public static final EnumSet<mdg.c> x;
    public final ke9 a;
    public brg.b b;
    public m3b<Executor> c;
    public m3b<ScheduledExecutorService> d;
    public SocketFactory e;
    public SSLSocketFactory f;
    public final boolean g;
    public HostnameVerifier h;
    public ns2 i;
    public c j;
    public long k;
    public long l;
    public int m;
    public boolean n;
    public int o;
    public int p;
    public final boolean q;
    public static final Logger r = Logger.getLogger(cjb.class.getName());
    public static final ns2 t = new ns2.b(ns2.f).cipherSuites(kx1.TLS_ECDHE_ECDSA_WITH_AES_128_GCM_SHA256, kx1.TLS_ECDHE_RSA_WITH_AES_128_GCM_SHA256, kx1.TLS_ECDHE_ECDSA_WITH_AES_256_GCM_SHA384, kx1.TLS_ECDHE_RSA_WITH_AES_256_GCM_SHA384, kx1.TLS_ECDHE_ECDSA_WITH_CHACHA20_POLY1305_SHA256, kx1.TLS_ECDHE_RSA_WITH_CHACHA20_POLY1305_SHA256).tlsVersions(pdg.TLS_1_2).supportsTlsExtensions(true).build();
    public static final long u = TimeUnit.DAYS.toNanos(1000);

    public class a implements dre.d<Executor> {
        @Override // dre.d
        public void close(Executor executor) {
            ((ExecutorService) executor).shutdown();
        }

        @Override // dre.d
        public Executor create() {
            return Executors.newCachedThreadPool(b07.getThreadFactory("grpc-okhttp-%d", true));
        }
    }

    public static /* synthetic */ class b {
        public static final /* synthetic */ int[] a;
        public static final /* synthetic */ int[] b;

        static {
            int[] iArr = new int[c.values().length];
            b = iArr;
            try {
                iArr[c.PLAINTEXT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                b[c.TLS.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            int[] iArr2 = new int[kta.values().length];
            a = iArr2;
            try {
                iArr2[kta.TLS.ordinal()] = 1;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                a[kta.PLAINTEXT.ordinal()] = 2;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    public enum c {
        TLS,
        PLAINTEXT
    }

    public final class d implements ke9.b {
        private d() {
        }

        @Override // ke9.b
        public int getDefaultPort() {
            return cjb.this.h();
        }

        public /* synthetic */ d(cjb cjbVar, a aVar) {
            this();
        }
    }

    public final class e implements ke9.c {
        private e() {
        }

        @Override // ke9.c
        public h22 buildClientTransportFactory() {
            return cjb.this.b();
        }

        public /* synthetic */ e(cjb cjbVar, a aVar) {
            this();
        }
    }

    @ex7
    public static final class f implements h22 {

        @i1b
        public final HostnameVerifier C;
        public final ns2 F;
        public final int H;
        public final boolean L;
        public final long M;
        public final xa0 N;
        public final long Q;
        public final int X;
        public final boolean Y;
        public final int Z;
        public final m3b<Executor> a;
        public final Executor b;
        public final m3b<ScheduledExecutorService> c;
        public final ScheduledExecutorService d;
        public final brg.b e;
        public final SocketFactory f;
        public final boolean g1;
        public boolean h1;

        @i1b
        public final SSLSocketFactory m;

        public class a implements Runnable {
            public final /* synthetic */ xa0.b a;

            public a(xa0.b bVar) {
                this.a = bVar;
            }

            @Override // java.lang.Runnable
            public void run() {
                this.a.backoff();
            }
        }

        public /* synthetic */ f(m3b m3bVar, m3b m3bVar2, SocketFactory socketFactory, SSLSocketFactory sSLSocketFactory, HostnameVerifier hostnameVerifier, ns2 ns2Var, int i, boolean z, long j, long j2, int i2, boolean z2, int i3, brg.b bVar, boolean z3, a aVar) {
            this(m3bVar, m3bVar2, socketFactory, sSLSocketFactory, hostnameVerifier, ns2Var, i, z, j, j2, i2, z2, i3, bVar, z3);
        }

        @Override // defpackage.h22, java.io.Closeable, java.lang.AutoCloseable
        public void close() {
            if (this.h1) {
                return;
            }
            this.h1 = true;
            this.a.returnObject(this.b);
            this.c.returnObject(this.d);
        }

        @Override // defpackage.h22
        public ScheduledExecutorService getScheduledExecutorService() {
            return this.d;
        }

        @Override // defpackage.h22
        public Collection<Class<? extends SocketAddress>> getSupportedSocketAddressTypes() {
            return cjb.i();
        }

        @Override // defpackage.h22
        public sr2 newClientTransport(SocketAddress socketAddress, h22.a aVar, os1 os1Var) {
            if (this.h1) {
                throw new IllegalStateException("The transport factory is closed.");
            }
            xa0.b state = this.N.getState();
            fjb fjbVar = new fjb(this, (InetSocketAddress) socketAddress, aVar.getAuthority(), aVar.getUserAgent(), aVar.getEagAttributes(), aVar.getHttpConnectProxiedSocketAddress(), new a(state));
            if (this.L) {
                fjbVar.I(true, state.get(), this.Q, this.Y);
            }
            return fjbVar;
        }

        @Override // defpackage.h22
        @aw1
        @i1b
        public h22.b swapChannelCredentials(ds1 ds1Var) {
            g gVarK = cjb.k(ds1Var);
            if (gVarK.c != null) {
                return null;
            }
            return new h22.b(new f(this.a, this.c, this.f, gVarK.a, this.C, this.F, this.H, this.L, this.M, this.Q, this.X, this.Y, this.Z, this.e, this.g1), gVarK.b);
        }

        private f(m3b<Executor> m3bVar, m3b<ScheduledExecutorService> m3bVar2, @i1b SocketFactory socketFactory, @i1b SSLSocketFactory sSLSocketFactory, @i1b HostnameVerifier hostnameVerifier, ns2 ns2Var, int i, boolean z, long j, long j2, int i2, boolean z2, int i3, brg.b bVar, boolean z3) {
            this.a = m3bVar;
            this.b = m3bVar.getObject();
            this.c = m3bVar2;
            this.d = m3bVar2.getObject();
            this.f = socketFactory;
            this.m = sSLSocketFactory;
            this.C = hostnameVerifier;
            this.F = ns2Var;
            this.H = i;
            this.L = z;
            this.M = j;
            this.N = new xa0("keepalive time nanos", j);
            this.Q = j2;
            this.X = i2;
            this.Y = z2;
            this.Z = i3;
            this.g1 = z3;
            this.e = (brg.b) bqc.checkNotNull(bVar, "transportTracerFactory");
        }
    }

    public static final class g {
        public final SSLSocketFactory a;
        public final zl1 b;
        public final String c;

        private g(SSLSocketFactory sSLSocketFactory, zl1 zl1Var, String str) {
            this.a = sSLSocketFactory;
            this.b = zl1Var;
            this.c = str;
        }

        public static g error(String str) {
            return new g(null, null, (String) bqc.checkNotNull(str, "error"));
        }

        public static g factory(SSLSocketFactory sSLSocketFactory) {
            return new g((SSLSocketFactory) bqc.checkNotNull(sSLSocketFactory, "factory"), null, null);
        }

        public static g plaintext() {
            return new g(null, null, null);
        }

        public g withCallCredentials(zl1 zl1Var) {
            bqc.checkNotNull(zl1Var, "callCreds");
            if (this.c != null) {
                return this;
            }
            zl1 zl1Var2 = this.b;
            if (zl1Var2 != null) {
                zl1Var = new tm2(zl1Var2, zl1Var);
            }
            return new g(this.a, zl1Var, null);
        }
    }

    static {
        a aVar = new a();
        v = aVar;
        w = ere.forResource(aVar);
        x = EnumSet.of(mdg.c.MTLS, mdg.c.CUSTOM_MANAGERS);
    }

    private cjb(String str, int i) {
        this(b07.authorityFromHostAndPort(str, i));
    }

    public static KeyManager[] c(byte[] bArr, byte[] bArr2) throws GeneralSecurityException {
        ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(bArr);
        try {
            X509Certificate[] x509Certificates = or1.getX509Certificates(byteArrayInputStream);
            b07.closeQuietly(byteArrayInputStream);
            ByteArrayInputStream byteArrayInputStream2 = new ByteArrayInputStream(bArr2);
            try {
                try {
                    PrivateKey privateKey = or1.getPrivateKey(byteArrayInputStream2);
                    b07.closeQuietly(byteArrayInputStream2);
                    KeyStore keyStore = KeyStore.getInstance(KeyStore.getDefaultType());
                    try {
                        keyStore.load(null, null);
                        keyStore.setKeyEntry("key", privateKey, new char[0], x509Certificates);
                        KeyManagerFactory keyManagerFactory = KeyManagerFactory.getInstance(KeyManagerFactory.getDefaultAlgorithm());
                        keyManagerFactory.init(keyStore, new char[0]);
                        return keyManagerFactory.getKeyManagers();
                    } catch (IOException e2) {
                        throw new GeneralSecurityException(e2);
                    }
                } catch (IOException e3) {
                    throw new GeneralSecurityException("Unable to decode private key", e3);
                }
            } catch (Throwable th) {
                b07.closeQuietly(byteArrayInputStream2);
                throw th;
            }
        } catch (Throwable th2) {
            b07.closeQuietly(byteArrayInputStream);
            throw th2;
        }
    }

    public static TrustManager[] e(byte[] bArr) throws GeneralSecurityException {
        KeyStore keyStore = KeyStore.getInstance(KeyStore.getDefaultType());
        try {
            keyStore.load(null, null);
            ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(bArr);
            try {
                X509Certificate[] x509Certificates = or1.getX509Certificates(byteArrayInputStream);
                b07.closeQuietly(byteArrayInputStream);
                for (X509Certificate x509Certificate : x509Certificates) {
                    keyStore.setCertificateEntry(x509Certificate.getSubjectX500Principal().getName("RFC2253"), x509Certificate);
                }
                TrustManagerFactory trustManagerFactory = TrustManagerFactory.getInstance(TrustManagerFactory.getDefaultAlgorithm());
                trustManagerFactory.init(keyStore);
                return trustManagerFactory.getTrustManagers();
            } catch (Throwable th) {
                b07.closeQuietly(byteArrayInputStream);
                throw th;
            }
        } catch (IOException e2) {
            throw new GeneralSecurityException(e2);
        }
    }

    public static cjb forAddress(String str, int i) {
        return new cjb(str, i);
    }

    public static cjb forTarget(String str) {
        return new cjb(str);
    }

    public static Collection<Class<? extends SocketAddress>> i() {
        return Collections.singleton(InetSocketAddress.class);
    }

    public static g k(ds1 ds1Var) {
        KeyManager[] keyManagerArrC;
        TrustManager[] trustManagerArrE;
        if (!(ds1Var instanceof mdg)) {
            if (ds1Var instanceof ur7) {
                return g.plaintext();
            }
            if (ds1Var instanceof um2) {
                um2 um2Var = (um2) ds1Var;
                return k(um2Var.getChannelCredentials()).withCallCredentials(um2Var.getCallCredentials());
            }
            if (ds1Var instanceof bdf.b) {
                return g.factory(((bdf.b) ds1Var).getFactory());
            }
            if (!(ds1Var instanceof yw1)) {
                return g.error("Unsupported credential type: " + ds1Var.getClass().getName());
            }
            StringBuilder sb = new StringBuilder();
            Iterator<ds1> it = ((yw1) ds1Var).getCredentialsList().iterator();
            while (it.hasNext()) {
                g gVarK = k(it.next());
                if (gVarK.c == null) {
                    return gVarK;
                }
                sb.append(", ");
                sb.append(gVarK.c);
            }
            return g.error(sb.substring(2));
        }
        mdg mdgVar = (mdg) ds1Var;
        Set<mdg.c> setIncomprehensible = mdgVar.incomprehensible(x);
        if (!setIncomprehensible.isEmpty()) {
            return g.error("TLS features not understood: " + setIncomprehensible);
        }
        if (mdgVar.getKeyManagers() != null) {
            keyManagerArrC = (KeyManager[]) mdgVar.getKeyManagers().toArray(new KeyManager[0]);
        } else if (mdgVar.getPrivateKey() == null) {
            keyManagerArrC = null;
        } else {
            if (mdgVar.getPrivateKeyPassword() != null) {
                return g.error("byte[]-based private key with password unsupported. Use unencrypted file or KeyManager");
            }
            try {
                keyManagerArrC = c(mdgVar.getCertificateChain(), mdgVar.getPrivateKey());
            } catch (GeneralSecurityException e2) {
                r.log(Level.FINE, "Exception loading private key from credential", (Throwable) e2);
                return g.error("Unable to load private key: " + e2.getMessage());
            }
        }
        if (mdgVar.getTrustManagers() != null) {
            trustManagerArrE = (TrustManager[]) mdgVar.getTrustManagers().toArray(new TrustManager[0]);
        } else if (mdgVar.getRootCertificates() != null) {
            try {
                trustManagerArrE = e(mdgVar.getRootCertificates());
            } catch (GeneralSecurityException e3) {
                r.log(Level.FINE, "Exception loading root certificates from credential", (Throwable) e3);
                return g.error("Unable to load root certificates: " + e3.getMessage());
            }
        } else {
            trustManagerArrE = null;
        }
        try {
            SSLContext sSLContext = SSLContext.getInstance("TLS", ofc.get().getProvider());
            sSLContext.init(keyManagerArrC, trustManagerArrE, null);
            return g.factory(sSLContext.getSocketFactory());
        } catch (GeneralSecurityException e4) {
            throw new RuntimeException("TLS Provider failure", e4);
        }
    }

    @Override // defpackage.hf6
    @ex7
    public ie9<?> a() {
        return this.a;
    }

    public f b() {
        return new f(this.c, this.d, this.e, d(), this.h, this.i, this.o, this.k != Long.MAX_VALUE, this.k, this.l, this.m, this.n, this.p, this.b, false, null);
    }

    public cjb connectionSpec(ConnectionSpec connectionSpec) {
        bqc.checkState(!this.g, "Cannot change security when using ChannelCredentials");
        bqc.checkArgument(connectionSpec.isTls(), "plaintext ConnectionSpec is not accepted");
        this.i = k9h.a(connectionSpec);
        return this;
    }

    @i1b
    @nkh
    public SSLSocketFactory d() {
        int i = b.b[this.j.ordinal()];
        if (i == 1) {
            return null;
        }
        if (i != 2) {
            throw new RuntimeException("Unknown negotiation type: " + this.j);
        }
        try {
            if (this.f == null) {
                this.f = SSLContext.getInstance("Default", ofc.get().getProvider()).getSocketFactory();
            }
            return this.f;
        } catch (GeneralSecurityException e2) {
            throw new RuntimeException("TLS Provider failure", e2);
        }
    }

    public cjb f() {
        this.a.disableCheckAuthority();
        return this;
    }

    public cjb flowControlWindow(int i) {
        bqc.checkState(i > 0, "flowControlWindow must be positive");
        this.m = i;
        return this;
    }

    public cjb g() {
        this.a.enableCheckAuthority();
        return this;
    }

    public int h() {
        int i = b.b[this.j.ordinal()];
        if (i == 1) {
            return 80;
        }
        if (i == 2) {
            return 443;
        }
        throw new AssertionError(this.j + " not handled");
    }

    public cjb hostnameVerifier(@i1b HostnameVerifier hostnameVerifier) {
        bqc.checkState(!this.g, "Cannot change security when using ChannelCredentials");
        this.h = hostnameVerifier;
        return this;
    }

    @nkh
    public cjb j(brg.b bVar) {
        this.b = bVar;
        return this;
    }

    @Deprecated
    public cjb negotiationType(kta ktaVar) {
        bqc.checkState(!this.g, "Cannot change security when using ChannelCredentials");
        bqc.checkNotNull(ktaVar, "type");
        int i = b.a[ktaVar.ordinal()];
        if (i == 1) {
            this.j = c.TLS;
        } else {
            if (i != 2) {
                throw new AssertionError("Unknown negotiation type: " + ktaVar);
            }
            this.j = c.PLAINTEXT;
        }
        return this;
    }

    public cjb scheduledExecutorService(ScheduledExecutorService scheduledExecutorService) {
        this.d = new zq5((ScheduledExecutorService) bqc.checkNotNull(scheduledExecutorService, "scheduledExecutorService"));
        return this;
    }

    public void setStatsEnabled(boolean z) {
        this.a.setStatsEnabled(z);
    }

    public cjb socketFactory(@i1b SocketFactory socketFactory) {
        this.e = socketFactory;
        return this;
    }

    public cjb sslSocketFactory(SSLSocketFactory sSLSocketFactory) {
        bqc.checkState(!this.g, "Cannot change security when using ChannelCredentials");
        this.f = sSLSocketFactory;
        this.j = c.TLS;
        return this;
    }

    public cjb tlsConnectionSpec(String[] strArr, String[] strArr2) {
        bqc.checkState(!this.g, "Cannot change security when using ChannelCredentials");
        bqc.checkNotNull(strArr, "tls versions must not null");
        bqc.checkNotNull(strArr2, "ciphers must not null");
        this.i = new ns2.b(true).supportsTlsExtensions(true).tlsVersions(strArr).cipherSuites(strArr2).build();
        return this;
    }

    public cjb transportExecutor(@i1b Executor executor) {
        if (executor == null) {
            this.c = w;
        } else {
            this.c = new zq5(executor);
        }
        return this;
    }

    private cjb(String str) {
        this.b = brg.getDefaultFactory();
        this.c = w;
        this.d = ere.forResource(b07.L);
        this.i = t;
        this.j = c.TLS;
        this.k = Long.MAX_VALUE;
        this.l = b07.A;
        this.m = 65535;
        this.o = 4194304;
        this.p = Integer.MAX_VALUE;
        this.q = false;
        a aVar = null;
        this.a = new ke9(str, new e(this, aVar), new d(this, aVar));
        this.g = false;
    }

    public static cjb forAddress(String str, int i, ds1 ds1Var) {
        return forTarget(b07.authorityFromHostAndPort(str, i), ds1Var);
    }

    public static cjb forTarget(String str, ds1 ds1Var) {
        g gVarK = k(ds1Var);
        if (gVarK.c == null) {
            return new cjb(str, ds1Var, gVarK.b, gVarK.a);
        }
        throw new IllegalArgumentException(gVarK.c);
    }

    @Override // defpackage.hf6, defpackage.ie9
    public cjb keepAliveTime(long j, TimeUnit timeUnit) {
        bqc.checkArgument(j > 0, "keepalive time must be positive");
        long nanos = timeUnit.toNanos(j);
        this.k = nanos;
        long jClampKeepAliveTimeInNanos = dd8.clampKeepAliveTimeInNanos(nanos);
        this.k = jClampKeepAliveTimeInNanos;
        if (jClampKeepAliveTimeInNanos >= u) {
            this.k = Long.MAX_VALUE;
        }
        return this;
    }

    @Override // defpackage.hf6, defpackage.ie9
    public cjb keepAliveTimeout(long j, TimeUnit timeUnit) {
        bqc.checkArgument(j > 0, "keepalive timeout must be positive");
        long nanos = timeUnit.toNanos(j);
        this.l = nanos;
        this.l = dd8.clampKeepAliveTimeoutInNanos(nanos);
        return this;
    }

    @Override // defpackage.hf6, defpackage.ie9
    public cjb keepAliveWithoutCalls(boolean z) {
        this.n = z;
        return this;
    }

    @Override // defpackage.hf6, defpackage.ie9
    public cjb maxInboundMessageSize(int i) {
        bqc.checkArgument(i >= 0, "negative max");
        this.o = i;
        return this;
    }

    @Override // defpackage.hf6, defpackage.ie9
    public cjb maxInboundMetadataSize(int i) {
        bqc.checkArgument(i > 0, "maxInboundMetadataSize must be > 0");
        this.p = i;
        return this;
    }

    @Override // defpackage.hf6, defpackage.ie9
    public cjb usePlaintext() {
        bqc.checkState(!this.g, "Cannot change security when using ChannelCredentials");
        this.j = c.PLAINTEXT;
        return this;
    }

    @Override // defpackage.hf6, defpackage.ie9
    public cjb useTransportSecurity() {
        bqc.checkState(!this.g, "Cannot change security when using ChannelCredentials");
        this.j = c.TLS;
        return this;
    }

    public cjb(String str, ds1 ds1Var, zl1 zl1Var, SSLSocketFactory sSLSocketFactory) {
        this.b = brg.getDefaultFactory();
        this.c = w;
        this.d = ere.forResource(b07.L);
        this.i = t;
        c cVar = c.TLS;
        this.j = cVar;
        this.k = Long.MAX_VALUE;
        this.l = b07.A;
        this.m = 65535;
        this.o = 4194304;
        this.p = Integer.MAX_VALUE;
        this.q = false;
        a aVar = null;
        this.a = new ke9(str, ds1Var, zl1Var, new e(this, aVar), new d(this, aVar));
        this.f = sSLSocketFactory;
        this.j = sSLSocketFactory == null ? c.PLAINTEXT : cVar;
        this.g = true;
    }
}
