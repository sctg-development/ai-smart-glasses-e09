package defpackage;

import java.io.IOException;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.Socket;
import java.net.SocketAddress;
import java.security.GeneralSecurityException;
import java.util.EnumSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.net.ServerSocketFactory;
import javax.net.ssl.KeyManager;
import javax.net.ssl.SSLContext;
import javax.net.ssl.SSLSocket;
import javax.net.ssl.SSLSocketFactory;
import javax.net.ssl.TrustManager;

/* JADX INFO: loaded from: classes6.dex */
@h55("https://github.com/grpc/grpc-java/issues/1785")
public final class ojb extends ih6<ojb> {
    public static final EnumSet<ndg.d> A;
    public static final Logger r = Logger.getLogger(ojb.class.getName());
    public static final int s = 65535;
    public static final long t = Long.MAX_VALUE;
    public static final long u;
    public static final long v = Long.MAX_VALUE;
    public static final long w = Long.MAX_VALUE;
    public static final long x;
    public static final long y;
    public static final m3b<Executor> z;
    public final SocketAddress b;
    public final o27 c;
    public boolean n;
    public final kke a = new kke(new kke.b() { // from class: njb
        @Override // kke.b
        public final vy7 buildClientTransportServers(List list) {
            return this.a.b(list);
        }
    });
    public brg.b d = brg.getDefaultFactory();
    public m3b<Executor> e = z;
    public m3b<ScheduledExecutorService> f = ere.forResource(b07.L);
    public ServerSocketFactory g = ServerSocketFactory.getDefault();
    public long h = b07.C;
    public long i = b07.D;
    public int j = 65535;
    public int k = 8192;
    public int l = 4194304;
    public long m = Long.MAX_VALUE;
    public long o = TimeUnit.MINUTES.toNanos(5);
    public long p = Long.MAX_VALUE;
    public long q = Long.MAX_VALUE;

    public static /* synthetic */ class a {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[ndg.c.values().length];
            a = iArr;
            try {
                iArr[ndg.c.OPTIONAL.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[ndg.c.REQUIRE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                a[ndg.c.NONE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    public static final class b extends SSLSocketFactory {
        public final SSLSocketFactory a;
        public final boolean b;

        public b(SSLSocketFactory sSLSocketFactory, boolean z) {
            this.a = (SSLSocketFactory) bqc.checkNotNull(sSLSocketFactory, "socketFactory");
            this.b = z;
        }

        private Socket apply(Socket socket) throws IOException {
            if (socket instanceof SSLSocket) {
                SSLSocket sSLSocket = (SSLSocket) socket;
                if (this.b) {
                    sSLSocket.setNeedClientAuth(true);
                } else {
                    sSLSocket.setWantClientAuth(true);
                }
                return sSLSocket;
            }
            throw new IOException("SocketFactory " + this.a + " did not produce an SSLSocket: " + socket.getClass());
        }

        @Override // javax.net.ssl.SSLSocketFactory
        public Socket createSocket(Socket socket, String str, int i, boolean z) throws IOException {
            return apply(this.a.createSocket(socket, str, i, z));
        }

        @Override // javax.net.ssl.SSLSocketFactory
        public String[] getDefaultCipherSuites() {
            return this.a.getDefaultCipherSuites();
        }

        @Override // javax.net.ssl.SSLSocketFactory
        public String[] getSupportedCipherSuites() {
            return this.a.getSupportedCipherSuites();
        }

        @Override // javax.net.SocketFactory
        public Socket createSocket(String str, int i) throws IOException {
            return apply(this.a.createSocket(str, i));
        }

        @Override // javax.net.SocketFactory
        public Socket createSocket(String str, int i, InetAddress inetAddress, int i2) throws IOException {
            return apply(this.a.createSocket(str, i, inetAddress, i2));
        }

        @Override // javax.net.SocketFactory
        public Socket createSocket(InetAddress inetAddress, int i) throws IOException {
            return apply(this.a.createSocket(inetAddress, i));
        }

        @Override // javax.net.SocketFactory
        public Socket createSocket(InetAddress inetAddress, int i, InetAddress inetAddress2, int i2) throws IOException {
            return apply(this.a.createSocket(inetAddress, i, inetAddress2, i2));
        }
    }

    public static final class c {
        public final o27 a;
        public final String b;

        private c(o27 o27Var, String str) {
            this.a = o27Var;
            this.b = str;
        }

        public static c error(String str) {
            return new c(null, (String) bqc.checkNotNull(str, "error"));
        }

        public static c factory(o27 o27Var) {
            return new c((o27) bqc.checkNotNull(o27Var, "factory"), null);
        }
    }

    static {
        TimeUnit timeUnit = TimeUnit.SECONDS;
        u = timeUnit.toNanos(1L);
        x = timeUnit.toNanos(1L);
        y = TimeUnit.DAYS.toNanos(1000L);
        z = cjb.w;
        A = EnumSet.of(ndg.d.MTLS, ndg.d.CUSTOM_MANAGERS);
    }

    public ojb(SocketAddress socketAddress, o27 o27Var) {
        this.b = (SocketAddress) bqc.checkNotNull(socketAddress, brb.c);
        this.c = (o27) bqc.checkNotNull(o27Var, "handshakerSocketFactory");
    }

    public static c c(gke gkeVar) {
        KeyManager[] keyManagerArrC;
        TrustManager[] trustManagerArrE;
        b bVar;
        if (!(gkeVar instanceof ndg)) {
            if (gkeVar instanceof vr7) {
                return c.factory(new nfc());
            }
            if (gkeVar instanceof cdf.a) {
                return c.factory(new odg((cdf.a) gkeVar));
            }
            if (!(gkeVar instanceof zw1)) {
                return c.error("Unsupported credential type: " + gkeVar.getClass().getName());
            }
            StringBuilder sb = new StringBuilder();
            Iterator<gke> it = ((zw1) gkeVar).getCredentialsList().iterator();
            while (it.hasNext()) {
                c cVarC = c(it.next());
                if (cVarC.b == null) {
                    return cVarC;
                }
                sb.append(", ");
                sb.append(cVarC.b);
            }
            return c.error(sb.substring(2));
        }
        ndg ndgVar = (ndg) gkeVar;
        Set<ndg.d> setIncomprehensible = ndgVar.incomprehensible(A);
        if (!setIncomprehensible.isEmpty()) {
            return c.error("TLS features not understood: " + setIncomprehensible);
        }
        if (ndgVar.getKeyManagers() != null) {
            keyManagerArrC = (KeyManager[]) ndgVar.getKeyManagers().toArray(new KeyManager[0]);
        } else if (ndgVar.getPrivateKey() == null) {
            keyManagerArrC = null;
        } else {
            if (ndgVar.getPrivateKeyPassword() != null) {
                return c.error("byte[]-based private key with password unsupported. Use unencrypted file or KeyManager");
            }
            try {
                keyManagerArrC = cjb.c(ndgVar.getCertificateChain(), ndgVar.getPrivateKey());
            } catch (GeneralSecurityException e) {
                r.log(Level.FINE, "Exception loading private key from credential", (Throwable) e);
                return c.error("Unable to load private key: " + e.getMessage());
            }
        }
        if (ndgVar.getTrustManagers() != null) {
            trustManagerArrE = (TrustManager[]) ndgVar.getTrustManagers().toArray(new TrustManager[0]);
        } else if (ndgVar.getRootCertificates() != null) {
            try {
                trustManagerArrE = cjb.e(ndgVar.getRootCertificates());
            } catch (GeneralSecurityException e2) {
                r.log(Level.FINE, "Exception loading root certificates from credential", (Throwable) e2);
                return c.error("Unable to load root certificates: " + e2.getMessage());
            }
        } else {
            trustManagerArrE = null;
        }
        try {
            SSLContext sSLContext = SSLContext.getInstance("TLS", ofc.get().getProvider());
            sSLContext.init(keyManagerArrC, trustManagerArrE, null);
            SSLSocketFactory socketFactory = sSLContext.getSocketFactory();
            int i = a.a[ndgVar.getClientAuth().ordinal()];
            if (i != 1) {
                if (i == 2) {
                    bVar = new b(socketFactory, true);
                } else if (i != 3) {
                    return c.error("Unknown TlsServerCredentials.ClientAuth value: " + ndgVar.getClientAuth());
                }
                return c.factory(new odg(new cdf.a(socketFactory)));
            }
            bVar = new b(socketFactory, false);
            socketFactory = bVar;
            return c.factory(new odg(new cdf.a(socketFactory)));
        } catch (GeneralSecurityException e3) {
            throw new RuntimeException("TLS Provider failure", e3);
        }
    }

    @ka4("Always throws. Use forPort(int, ServerCredentials) instead")
    @Deprecated
    public static ojb forPort(int i) {
        throw new UnsupportedOperationException("Use forPort(int, ServerCredentials) instead");
    }

    @Override // defpackage.ih6
    @ex7
    public xje<?> a() {
        return this.a;
    }

    public vy7 b(List<? extends xke.a> list) {
        return new mjb(this, list, this.a.getChannelz());
    }

    public ojb d(brg.b bVar) {
        this.d = bVar;
        return this;
    }

    public ojb flowControlWindow(int i) {
        bqc.checkState(i > 0, "flowControlWindow must be positive");
        this.j = i;
        return this;
    }

    public ojb scheduledExecutorService(ScheduledExecutorService scheduledExecutorService) {
        this.f = new zq5((ScheduledExecutorService) bqc.checkNotNull(scheduledExecutorService, "scheduledExecutorService"));
        return this;
    }

    public void setStatsEnabled(boolean z2) {
        this.a.setStatsEnabled(z2);
    }

    public ojb socketFactory(ServerSocketFactory serverSocketFactory) {
        if (serverSocketFactory == null) {
            this.g = ServerSocketFactory.getDefault();
        } else {
            this.g = serverSocketFactory;
        }
        return this;
    }

    public ojb transportExecutor(Executor executor) {
        if (executor == null) {
            this.e = z;
        } else {
            this.e = new zq5(executor);
        }
        return this;
    }

    public static ojb forPort(int i, gke gkeVar) {
        return forPort(new InetSocketAddress(i), gkeVar);
    }

    @Override // defpackage.ih6, defpackage.xje
    public ojb keepAliveTime(long j, TimeUnit timeUnit) {
        bqc.checkArgument(j > 0, "keepalive time must be positive");
        long nanos = timeUnit.toNanos(j);
        this.h = nanos;
        long jClampKeepAliveTimeInNanos = dd8.clampKeepAliveTimeInNanos(nanos);
        this.h = jClampKeepAliveTimeInNanos;
        if (jClampKeepAliveTimeInNanos >= y) {
            this.h = Long.MAX_VALUE;
        }
        return this;
    }

    @Override // defpackage.ih6, defpackage.xje
    public ojb keepAliveTimeout(long j, TimeUnit timeUnit) {
        bqc.checkArgument(j > 0, "keepalive timeout must be positive");
        long nanos = timeUnit.toNanos(j);
        this.i = nanos;
        this.i = dd8.clampKeepAliveTimeoutInNanos(nanos);
        return this;
    }

    @Override // defpackage.ih6, defpackage.xje
    public ojb maxConnectionAge(long j, TimeUnit timeUnit) {
        bqc.checkArgument(j > 0, "max connection age must be positive: %s", j);
        long nanos = timeUnit.toNanos(j);
        this.p = nanos;
        if (nanos >= y) {
            this.p = Long.MAX_VALUE;
        }
        long j2 = this.p;
        long j3 = x;
        if (j2 < j3) {
            this.p = j3;
        }
        return this;
    }

    @Override // defpackage.ih6, defpackage.xje
    public ojb maxConnectionAgeGrace(long j, TimeUnit timeUnit) {
        bqc.checkArgument(j >= 0, "max connection age grace must be non-negative: %s", j);
        long nanos = timeUnit.toNanos(j);
        this.q = nanos;
        if (nanos >= y) {
            this.q = Long.MAX_VALUE;
        }
        return this;
    }

    @Override // defpackage.ih6, defpackage.xje
    public ojb maxConnectionIdle(long j, TimeUnit timeUnit) {
        bqc.checkArgument(j > 0, "max connection idle must be positive: %s", j);
        long nanos = timeUnit.toNanos(j);
        this.m = nanos;
        if (nanos >= y) {
            this.m = Long.MAX_VALUE;
        }
        long j2 = this.m;
        long j3 = u;
        if (j2 < j3) {
            this.m = j3;
        }
        return this;
    }

    @Override // defpackage.ih6, defpackage.xje
    public ojb maxInboundMessageSize(int i) {
        bqc.checkArgument(i >= 0, "negative max bytes");
        this.l = i;
        return this;
    }

    @Override // defpackage.ih6, defpackage.xje
    public ojb maxInboundMetadataSize(int i) {
        bqc.checkArgument(i > 0, "maxInboundMetadataSize must be > 0");
        this.k = i;
        return this;
    }

    @Override // defpackage.ih6, defpackage.xje
    @vn1
    public ojb permitKeepAliveTime(long j, TimeUnit timeUnit) {
        bqc.checkArgument(j >= 0, "permit keepalive time must be non-negative: %s", j);
        this.o = timeUnit.toNanos(j);
        return this;
    }

    @Override // defpackage.ih6, defpackage.xje
    @vn1
    public ojb permitKeepAliveWithoutCalls(boolean z2) {
        this.n = z2;
        return this;
    }

    public static ojb forPort(SocketAddress socketAddress, gke gkeVar) {
        c cVarC = c(gkeVar);
        if (cVarC.b == null) {
            return new ojb(socketAddress, cVarC.a);
        }
        throw new IllegalArgumentException(cVarC.b);
    }
}
