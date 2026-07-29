package defpackage;

import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.google.firebase.analytics.FirebaseAnalytics;
import java.io.EOFException;
import java.io.IOException;
import java.net.InetSocketAddress;
import java.net.Socket;
import java.net.URI;
import java.util.Collections;
import java.util.Deque;
import java.util.EnumMap;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Random;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledExecutorService;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.net.SocketFactory;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.SSLSession;
import javax.net.ssl.SSLSocket;
import javax.net.ssl.SSLSocketFactory;
import okio.Buffer;
import okio.BufferedSink;
import okio.BufferedSource;
import okio.ByteString;
import okio.Okio;
import okio.Source;
import okio.Timeout;

/* JADX INFO: loaded from: classes6.dex */
public class fjb implements sr2, zy4.a, qrb.d {
    public static final Map<rw4, fhf> W = buildErrorCodeToStatusMap();
    public static final Logger X = Logger.getLogger(fjb.class.getName());
    public final SocketFactory A;
    public SSLSocketFactory B;
    public HostnameVerifier C;
    public Socket D;

    @i07("lock")
    public int E;

    @i07("lock")
    public final Deque<ejb> F;
    public final ns2 G;
    public dd8 H;
    public boolean I;
    public long J;
    public long K;
    public boolean L;
    public final Runnable M;
    public final int N;
    public final boolean O;

    @i07("lock")
    public final brg P;

    @i07("lock")
    public final nm7<ejb> Q;

    @i07("lock")
    public kx7.f R;

    @i1b
    @nkh
    public final ia7 S;

    @nkh
    public int T;
    public Runnable U;
    public xne<Void> V;
    public final InetSocketAddress a;
    public final String b;
    public final String c;
    public final Random d;
    public final qqf<vhf> e;
    public final int f;
    public final zah g;
    public pe9.a h;

    @i07("lock")
    public zy4 i;
    public qrb j;
    public final Object k;
    public final jy7 l;

    @i07("lock")
    public int m;

    @i07("lock")
    public final Map<Integer, ejb> n;
    public final Executor o;
    public final vje p;
    public final ScheduledExecutorService q;
    public final int r;
    public int s;
    public e t;
    public cc0 u;

    @i07("lock")
    public fhf v;

    @i07("lock")
    public boolean w;

    @i07("lock")
    public ea7 x;

    @i07("lock")
    public boolean y;

    @i07("lock")
    public boolean z;

    public class a extends nm7<ejb> {
        public a() {
        }

        @Override // defpackage.nm7
        public void a() {
            fjb.this.h.transportInUse(true);
        }

        @Override // defpackage.nm7
        public void b() {
            fjb.this.h.transportInUse(false);
        }
    }

    public class b implements brg.c {
        public b() {
        }

        @Override // brg.c
        public brg.d read() {
            brg.d dVar;
            synchronized (fjb.this.k) {
                dVar = new brg.d(fjb.this.j == null ? -1L : fjb.this.j.windowUpdate(null, 0), (long) (fjb.this.f * 0.5f));
            }
            return dVar;
        }
    }

    public class c implements Runnable {
        public final /* synthetic */ CountDownLatch a;
        public final /* synthetic */ ga0 b;

        public class a implements Source {
            public a() {
            }

            @Override // okio.Source, java.io.Closeable, java.lang.AutoCloseable
            public void close() {
            }

            @Override // okio.Source
            public long read(Buffer buffer, long j) {
                return -1L;
            }

            @Override // okio.Source
            public Timeout timeout() {
                return Timeout.NONE;
            }
        }

        public c(CountDownLatch countDownLatch, ga0 ga0Var) {
            this.a = countDownLatch;
            this.b = ga0Var;
        }

        /* JADX WARN: Type inference fix 'apply assigned field type' failed
        java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
        	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
        	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
        	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
         */
        @Override // java.lang.Runnable
        public void run() {
            fjb fjbVar;
            e eVar;
            Socket socketCreateHttpProxySocket;
            SSLSession session;
            Socket socket;
            try {
                this.a.await();
            } catch (InterruptedException unused) {
                Thread.currentThread().interrupt();
            }
            BufferedSource bufferedSourceBuffer = Okio.buffer(new a());
            try {
                try {
                    fjb fjbVar2 = fjb.this;
                    ia7 ia7Var = fjbVar2.S;
                    if (ia7Var == null) {
                        socketCreateHttpProxySocket = fjbVar2.A.createSocket(fjb.this.a.getAddress(), fjb.this.a.getPort());
                    } else {
                        if (!(ia7Var.getProxyAddress() instanceof InetSocketAddress)) {
                            throw fhf.s.withDescription("Unsupported SocketAddress implementation " + fjb.this.S.getProxyAddress().getClass()).asException();
                        }
                        fjb fjbVar3 = fjb.this;
                        socketCreateHttpProxySocket = fjbVar3.createHttpProxySocket(fjbVar3.S.getTargetAddress(), (InetSocketAddress) fjb.this.S.getProxyAddress(), fjb.this.S.getUsername(), fjb.this.S.getPassword());
                    }
                    Socket socket2 = socketCreateHttpProxySocket;
                    if (fjb.this.B != null) {
                        SSLSocket sSLSocketUpgrade = bkb.upgrade(fjb.this.B, fjb.this.C, socket2, fjb.this.L(), fjb.this.M(), fjb.this.G);
                        session = sSLSocketUpgrade.getSession();
                        socket = sSLSocketUpgrade;
                    } else {
                        session = null;
                        socket = socket2;
                    }
                    socket.setTcpNoDelay(true);
                    BufferedSource bufferedSourceBuffer2 = Okio.buffer(Okio.source(socket));
                    this.b.k(Okio.sink(socket), socket);
                    fjb fjbVar4 = fjb.this;
                    fjbVar4.u = fjbVar4.u.toBuilder().set(pz6.a, socket.getRemoteSocketAddress()).set(pz6.b, socket.getLocalSocketAddress()).set(pz6.c, session).set(qz6.a, session == null ? jbe.NONE : jbe.PRIVACY_AND_INTEGRITY).build();
                    fjb fjbVar5 = fjb.this;
                    fjbVar5.t = fjbVar5.new e(fjbVar5.g.newReader(bufferedSourceBuffer2, true));
                    synchronized (fjb.this.k) {
                        try {
                            fjb.this.D = (Socket) bqc.checkNotNull(socket, "socket");
                            if (session != null) {
                                fjb.this.R = new kx7.f(new kx7.n(session));
                            }
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                } catch (ihf e) {
                    fjb.this.startGoAway(0, rw4.INTERNAL_ERROR, e.getStatus());
                    fjbVar = fjb.this;
                    eVar = fjbVar.new e(fjbVar.g.newReader(bufferedSourceBuffer, true));
                    fjbVar.t = eVar;
                } catch (Exception e2) {
                    fjb.this.onException(e2);
                    fjbVar = fjb.this;
                    eVar = fjbVar.new e(fjbVar.g.newReader(bufferedSourceBuffer, true));
                    fjbVar.t = eVar;
                }
            } catch (Throwable th2) {
                fjb fjbVar6 = fjb.this;
                fjbVar6.t = fjbVar6.new e(fjbVar6.g.newReader(bufferedSourceBuffer, true));
                throw th2;
            }
        }
    }

    public class d implements Runnable {
        public d() {
        }

        @Override // java.lang.Runnable
        public void run() {
            Runnable runnable = fjb.this.U;
            if (runnable != null) {
                runnable.run();
            }
            fjb.this.o.execute(fjb.this.t);
            synchronized (fjb.this.k) {
                fjb.this.E = Integer.MAX_VALUE;
                fjb.this.startPendingStreams();
            }
            xne<Void> xneVar = fjb.this.V;
            if (xneVar != null) {
                xneVar.set(null);
            }
        }
    }

    public class e implements dj6.a, Runnable {
        public dj6 b;
        public final gjb a = new gjb(Level.FINE, (Class<?>) fjb.class);
        public boolean c = true;

        public e(dj6 dj6Var) {
            this.b = dj6Var;
        }

        private int headerBlockSize(List<w57> list) {
            long size = 0;
            for (int i = 0; i < list.size(); i++) {
                w57 w57Var = list.get(i);
                size += (long) (w57Var.a.size() + 32 + w57Var.b.size());
            }
            return (int) Math.min(size, 2147483647L);
        }

        @Override // dj6.a
        public void ackSettings() {
        }

        @Override // dj6.a
        public void alternateService(int i, String str, ByteString byteString, String str2, int i2, long j) {
        }

        @Override // dj6.a
        public void data(boolean z, int i, BufferedSource bufferedSource, int i2, int i3) throws IOException {
            this.a.a(gjb.a.INBOUND, i, bufferedSource.getBuffer(), i2, z);
            ejb ejbVarP = fjb.this.P(i);
            if (ejbVarP != null) {
                long j = i2;
                bufferedSource.require(j);
                Buffer buffer = new Buffer();
                buffer.write(bufferedSource.getBuffer(), j);
                u6c.event("OkHttpClientTransport$ClientFrameHandler.data", ejbVarP.d().F());
                synchronized (fjb.this.k) {
                    ejbVarP.d().transportDataReceived(buffer, z, i3 - i2);
                }
            } else {
                if (!fjb.this.R(i)) {
                    fjb.this.onError(rw4.PROTOCOL_ERROR, "Received data for unknown stream: " + i);
                    return;
                }
                synchronized (fjb.this.k) {
                    fjb.this.i.rstStream(i, rw4.STREAM_CLOSED);
                }
                bufferedSource.skip(i2);
            }
            fjb.v(fjb.this, i3);
            if (fjb.this.s >= fjb.this.f * 0.5f) {
                synchronized (fjb.this.k) {
                    fjb.this.i.windowUpdate(0, fjb.this.s);
                }
                fjb.this.s = 0;
            }
        }

        @Override // dj6.a
        public void goAway(int i, rw4 rw4Var, ByteString byteString) {
            this.a.b(gjb.a.INBOUND, i, rw4Var, byteString);
            if (rw4Var == rw4.ENHANCE_YOUR_CALM) {
                String strUtf8 = byteString.utf8();
                fjb.X.log(Level.WARNING, String.format("%s: Received GOAWAY with ENHANCE_YOUR_CALM. Debug data: %s", this, strUtf8));
                if ("too_many_pings".equals(strUtf8)) {
                    fjb.this.M.run();
                }
            }
            fhf fhfVarAugmentDescription = b07.j.statusForCode(rw4Var.a).augmentDescription("Received Goaway");
            if (byteString.size() > 0) {
                fhfVarAugmentDescription = fhfVarAugmentDescription.augmentDescription(byteString.utf8());
            }
            fjb.this.startGoAway(i, null, fhfVarAugmentDescription);
        }

        @Override // dj6.a
        public void headers(boolean z, boolean z2, int i, int i2, List<w57> list, d67 d67Var) {
            fhf fhfVarWithDescription;
            boolean z3;
            int iHeaderBlockSize;
            this.a.c(gjb.a.INBOUND, i, list, z2);
            if (fjb.this.N == Integer.MAX_VALUE || (iHeaderBlockSize = headerBlockSize(list)) <= fjb.this.N) {
                fhfVarWithDescription = null;
            } else {
                fhfVarWithDescription = fhf.n.withDescription(String.format(Locale.US, "Response %s metadata larger than %d: %d", z2 ? "trailer" : "header", Integer.valueOf(fjb.this.N), Integer.valueOf(iHeaderBlockSize)));
            }
            synchronized (fjb.this.k) {
                try {
                    ejb ejbVar = (ejb) fjb.this.n.get(Integer.valueOf(i));
                    z3 = false;
                    if (ejbVar == null) {
                        if (fjb.this.R(i)) {
                            fjb.this.i.rstStream(i, rw4.STREAM_CLOSED);
                        } else {
                            z3 = true;
                        }
                    } else if (fhfVarWithDescription == null) {
                        u6c.event("OkHttpClientTransport$ClientFrameHandler.headers", ejbVar.d().F());
                        ejbVar.d().transportHeadersReceived(list, z2);
                    } else {
                        if (!z2) {
                            fjb.this.i.rstStream(i, rw4.CANCEL);
                        }
                        ejbVar.d().transportReportStatus(fhfVarWithDescription, false, new bda());
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            if (z3) {
                fjb.this.onError(rw4.PROTOCOL_ERROR, "Received header for unknown stream: " + i);
            }
        }

        @Override // dj6.a
        public void ping(boolean z, int i, int i2) {
            ea7 ea7Var;
            long j = (((long) i) << 32) | (((long) i2) & 4294967295L);
            this.a.d(gjb.a.INBOUND, j);
            if (!z) {
                synchronized (fjb.this.k) {
                    fjb.this.i.ping(true, i, i2);
                }
                return;
            }
            synchronized (fjb.this.k) {
                try {
                    ea7Var = null;
                    if (fjb.this.x == null) {
                        fjb.X.warning("Received unexpected ping ack. No ping outstanding");
                    } else if (fjb.this.x.payload() == j) {
                        ea7 ea7Var2 = fjb.this.x;
                        fjb.this.x = null;
                        ea7Var = ea7Var2;
                    } else {
                        fjb.X.log(Level.WARNING, String.format(Locale.US, "Received unexpected ping ack. Expecting %d, got %d", Long.valueOf(fjb.this.x.payload()), Long.valueOf(j)));
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            if (ea7Var != null) {
                ea7Var.complete();
            }
        }

        @Override // dj6.a
        public void priority(int i, int i2, int i3, boolean z) {
        }

        @Override // dj6.a
        public void pushPromise(int i, int i2, List<w57> list) throws IOException {
            this.a.f(gjb.a.INBOUND, i, i2, list);
            synchronized (fjb.this.k) {
                fjb.this.i.rstStream(i, rw4.PROTOCOL_ERROR);
            }
        }

        @Override // dj6.a
        public void rstStream(int i, rw4 rw4Var) {
            this.a.g(gjb.a.INBOUND, i, rw4Var);
            fhf fhfVarAugmentDescription = fjb.V(rw4Var).augmentDescription("Rst Stream");
            boolean z = fhfVarAugmentDescription.getCode() == fhf.b.CANCELLED || fhfVarAugmentDescription.getCode() == fhf.b.DEADLINE_EXCEEDED;
            synchronized (fjb.this.k) {
                try {
                    ejb ejbVar = (ejb) fjb.this.n.get(Integer.valueOf(i));
                    if (ejbVar != null) {
                        u6c.event("OkHttpClientTransport$ClientFrameHandler.rstStream", ejbVar.d().F());
                        fjb.this.J(i, fhfVarAugmentDescription, rw4Var == rw4.REFUSED_STREAM ? e22.a.REFUSED : e22.a.PROCESSED, z, null, null);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        @Override // java.lang.Runnable
        public void run() {
            fhf fhfVarWithDescription;
            String name = Thread.currentThread().getName();
            Thread.currentThread().setName("OkHttpClientTransport");
            while (this.b.nextFrame(this)) {
                try {
                    if (fjb.this.H != null) {
                        fjb.this.H.onDataReceived();
                    }
                } catch (Throwable th) {
                    try {
                        fjb.this.startGoAway(0, rw4.PROTOCOL_ERROR, fhf.s.withDescription("error in frame handler").withCause(th));
                        try {
                            this.b.close();
                        } catch (IOException e) {
                            e = e;
                            fjb.X.log(Level.INFO, "Exception closing frame reader", (Throwable) e);
                        } catch (RuntimeException e2) {
                            if (!"bio == null".equals(e2.getMessage())) {
                                throw e2;
                            }
                        }
                    } catch (Throwable th2) {
                        try {
                            this.b.close();
                        } catch (IOException e3) {
                            fjb.X.log(Level.INFO, "Exception closing frame reader", (Throwable) e3);
                        } catch (RuntimeException e4) {
                            if (!"bio == null".equals(e4.getMessage())) {
                                throw e4;
                            }
                        }
                        fjb.this.h.transportTerminated();
                        Thread.currentThread().setName(name);
                        throw th2;
                    }
                }
            }
            synchronized (fjb.this.k) {
                fhfVarWithDescription = fjb.this.v;
            }
            if (fhfVarWithDescription == null) {
                fhfVarWithDescription = fhf.t.withDescription("End of stream or IOException");
            }
            fjb.this.startGoAway(0, rw4.INTERNAL_ERROR, fhfVarWithDescription);
            try {
                this.b.close();
            } catch (IOException e5) {
                e = e5;
                fjb.X.log(Level.INFO, "Exception closing frame reader", (Throwable) e);
            } catch (RuntimeException e6) {
                if (!"bio == null".equals(e6.getMessage())) {
                    throw e6;
                }
            }
            fjb.this.h.transportTerminated();
            Thread.currentThread().setName(name);
        }

        @Override // dj6.a
        public void settings(boolean z, aoe aoeVar) {
            boolean zInitialOutboundWindowSize;
            this.a.h(gjb.a.INBOUND, aoeVar);
            synchronized (fjb.this.k) {
                try {
                    if (akb.isSet(aoeVar, 4)) {
                        fjb.this.E = akb.get(aoeVar, 4);
                    }
                    if (akb.isSet(aoeVar, 7)) {
                        zInitialOutboundWindowSize = fjb.this.j.initialOutboundWindowSize(akb.get(aoeVar, 7));
                    } else {
                        zInitialOutboundWindowSize = false;
                    }
                    if (this.c) {
                        fjb fjbVar = fjb.this;
                        fjbVar.u = fjbVar.h.filterTransport(fjb.this.u);
                        fjb.this.h.transportReady();
                        this.c = false;
                    }
                    fjb.this.i.ackSettings(aoeVar);
                    if (zInitialOutboundWindowSize) {
                        fjb.this.j.writeStreams();
                    }
                    fjb.this.startPendingStreams();
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        /* JADX WARN: Code duplicated, block: B:26:0x0077  */
        /* JADX WARN: Code duplicated, block: B:32:? A[RETURN, SYNTHETIC] */
        /* JADX WARN: Instruction removed from duplicated block: B:26:0x0077, please report this as an issue */
        @Override // dj6.a
        public void windowUpdate(int i, long j) {
            boolean z;
            this.a.j(gjb.a.INBOUND, i, j);
            if (j == 0) {
                if (i == 0) {
                    fjb.this.onError(rw4.PROTOCOL_ERROR, "Received 0 flow control window increment.");
                    return;
                } else {
                    fjb.this.J(i, fhf.s.withDescription("Received 0 flow control window increment."), e22.a.PROCESSED, false, rw4.PROTOCOL_ERROR, null);
                    return;
                }
            }
            synchronized (fjb.this.k) {
                try {
                    if (i == 0) {
                        fjb.this.j.windowUpdate(null, (int) j);
                        return;
                    }
                    ejb ejbVar = (ejb) fjb.this.n.get(Integer.valueOf(i));
                    if (ejbVar == null) {
                        z = fjb.this.R(i) ? false : true;
                        if (z) {
                            fjb.this.onError(rw4.PROTOCOL_ERROR, "Received window_update for unknown stream: " + i);
                        }
                    }
                    fjb.this.j.windowUpdate(ejbVar.d().getOutboundFlowState(), (int) j);
                    if (z) {
                        fjb.this.onError(rw4.PROTOCOL_ERROR, "Received window_update for unknown stream: " + i);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    public fjb(cjb.f fVar, InetSocketAddress inetSocketAddress, String str, @i1b String str2, cc0 cc0Var, @i1b ia7 ia7Var, Runnable runnable) {
        this(fVar, inetSocketAddress, str, str2, cc0Var, b07.M, new ca7(), ia7Var, runnable);
    }

    @nkh
    public static fhf V(rw4 rw4Var) {
        fhf fhfVar = W.get(rw4Var);
        if (fhfVar != null) {
            return fhfVar;
        }
        return fhf.g.withDescription("Unknown http2 error code: " + rw4Var.a);
    }

    private static Map<rw4, fhf> buildErrorCodeToStatusMap() {
        EnumMap enumMap = new EnumMap(rw4.class);
        rw4 rw4Var = rw4.NO_ERROR;
        fhf fhfVar = fhf.s;
        enumMap.put(rw4Var, fhfVar.withDescription("No error: A GRPC status of OK should have been sent"));
        enumMap.put(rw4.PROTOCOL_ERROR, fhfVar.withDescription("Protocol error"));
        enumMap.put(rw4.INTERNAL_ERROR, fhfVar.withDescription("Internal error"));
        enumMap.put(rw4.FLOW_CONTROL_ERROR, fhfVar.withDescription("Flow control error"));
        enumMap.put(rw4.STREAM_CLOSED, fhfVar.withDescription("Stream closed"));
        enumMap.put(rw4.FRAME_TOO_LARGE, fhfVar.withDescription("Frame too large"));
        enumMap.put(rw4.REFUSED_STREAM, fhf.t.withDescription("Refused stream"));
        enumMap.put(rw4.CANCEL, fhf.f.withDescription("Cancelled"));
        enumMap.put(rw4.COMPRESSION_ERROR, fhfVar.withDescription("Compression error"));
        enumMap.put(rw4.CONNECT_ERROR, fhfVar.withDescription("Connect error"));
        enumMap.put(rw4.ENHANCE_YOUR_CALM, fhf.n.withDescription("Enhance your calm"));
        enumMap.put(rw4.INADEQUATE_SECURITY, fhf.l.withDescription("Inadequate security"));
        return Collections.unmodifiableMap(enumMap);
    }

    private ild createHttpProxyRequest(InetSocketAddress inetSocketAddress, String str, String str2) {
        yb7 yb7VarBuild = new yb7.b().scheme("https").host(inetSocketAddress.getHostName()).port(inetSocketAddress.getPort()).build();
        ild.b bVarHeader = new ild.b().url(yb7VarBuild).header(mb7.w, yb7VarBuild.host() + j9h.c + yb7VarBuild.port()).header("User-Agent", this.c);
        if (str != null && str2 != null) {
            bVarHeader.header(mb7.H, m83.basic(str, str2));
        }
        return bVarHeader.build();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Socket createHttpProxySocket(InetSocketAddress inetSocketAddress, InetSocketAddress inetSocketAddress2, String str, String str2) throws ihf {
        Socket socketCreateSocket = null;
        try {
            socketCreateSocket = inetSocketAddress2.getAddress() != null ? this.A.createSocket(inetSocketAddress2.getAddress(), inetSocketAddress2.getPort()) : this.A.createSocket(inetSocketAddress2.getHostName(), inetSocketAddress2.getPort());
            socketCreateSocket.setTcpNoDelay(true);
            socketCreateSocket.setSoTimeout(this.T);
            Source source = Okio.source(socketCreateSocket);
            BufferedSink bufferedSinkBuffer = Okio.buffer(Okio.sink(socketCreateSocket));
            ild ildVarCreateHttpProxyRequest = createHttpProxyRequest(inetSocketAddress, str, str2);
            yb7 yb7VarHttpUrl = ildVarCreateHttpProxyRequest.httpUrl();
            bufferedSinkBuffer.writeUtf8(String.format(Locale.US, "CONNECT %s:%d HTTP/1.1", yb7VarHttpUrl.host(), Integer.valueOf(yb7VarHttpUrl.port()))).writeUtf8("\r\n");
            int size = ildVarCreateHttpProxyRequest.headers().size();
            for (int i = 0; i < size; i++) {
                bufferedSinkBuffer.writeUtf8(ildVarCreateHttpProxyRequest.headers().name(i)).writeUtf8(": ").writeUtf8(ildVarCreateHttpProxyRequest.headers().value(i)).writeUtf8("\r\n");
            }
            bufferedSinkBuffer.writeUtf8("\r\n");
            bufferedSinkBuffer.flush();
            jhf jhfVar = jhf.parse(readUtf8LineStrictUnbuffered(source));
            while (!readUtf8LineStrictUnbuffered(source).equals("")) {
            }
            int i2 = jhfVar.b;
            if (i2 >= 200 && i2 < 300) {
                socketCreateSocket.setSoTimeout(0);
                return socketCreateSocket;
            }
            Buffer buffer = new Buffer();
            try {
                socketCreateSocket.shutdownOutput();
                source.read(buffer, 1024L);
            } catch (IOException e2) {
                buffer.writeUtf8("Unable to read body: " + e2.toString());
            }
            try {
                socketCreateSocket.close();
            } catch (IOException unused) {
            }
            throw fhf.t.withDescription(String.format(Locale.US, "Response returned from proxy was not successful (expected 2xx, got %d %s). Response body:\n%s", Integer.valueOf(jhfVar.b), jhfVar.c, buffer.readUtf8())).asException();
        } catch (IOException e3) {
            if (socketCreateSocket != null) {
                b07.closeQuietly(socketCreateSocket);
            }
            throw fhf.t.withDescription("Failed trying to connect with proxy").withCause(e3).asException();
        }
    }

    private Throwable getPingFailure() {
        synchronized (this.k) {
            try {
                fhf fhfVar = this.v;
                if (fhfVar != null) {
                    return fhfVar.asException();
                }
                return fhf.t.withDescription("Connection closed").asException();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private void initTransportTracer() {
        synchronized (this.k) {
            this.P.setFlowControlWindowReader(new b());
        }
    }

    @i07("lock")
    private void maybeClearInUse(ejb ejbVar) {
        if (this.z && this.F.isEmpty() && this.n.isEmpty()) {
            this.z = false;
            dd8 dd8Var = this.H;
            if (dd8Var != null) {
                dd8Var.onTransportIdle();
            }
        }
        if (ejbVar.shouldBeCountedForInUse()) {
            this.Q.updateObjectInUse(ejbVar, false);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void onError(rw4 rw4Var, String str) {
        startGoAway(0, rw4Var, V(rw4Var).augmentDescription(str));
    }

    private static String readUtf8LineStrictUnbuffered(Source source) throws IOException {
        Buffer buffer = new Buffer();
        while (source.read(buffer, 1L) != -1) {
            if (buffer.getByte(buffer.size() - 1) == 10) {
                return buffer.readUtf8LineStrict();
            }
        }
        throw new EOFException("\\n not found: " + buffer.readByteString().hex());
    }

    private void sendConnectionPrefaceAndSettings() {
        synchronized (this.k) {
            try {
                this.i.connectionPreface();
                aoe aoeVar = new aoe();
                akb.set(aoeVar, 7, this.f);
                this.i.settings(aoeVar);
                int i = this.f;
                if (i > 65535) {
                    this.i.windowUpdate(0, i - 65535);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @i07("lock")
    private void setInUse(ejb ejbVar) {
        if (!this.z) {
            this.z = true;
            dd8 dd8Var = this.H;
            if (dd8Var != null) {
                dd8Var.onTransportActive();
            }
        }
        if (ejbVar.shouldBeCountedForInUse()) {
            this.Q.updateObjectInUse(ejbVar, true);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void startGoAway(int i, rw4 rw4Var, fhf fhfVar) {
        synchronized (this.k) {
            try {
                if (this.v == null) {
                    this.v = fhfVar;
                    this.h.transportShutdown(fhfVar);
                }
                if (rw4Var != null && !this.w) {
                    this.w = true;
                    this.i.goAway(0, rw4Var, new byte[0]);
                }
                Iterator<Map.Entry<Integer, ejb>> it = this.n.entrySet().iterator();
                while (it.hasNext()) {
                    Map.Entry<Integer, ejb> next = it.next();
                    if (next.getKey().intValue() > i) {
                        it.remove();
                        next.getValue().d().transportReportStatus(fhfVar, e22.a.REFUSED, false, new bda());
                        maybeClearInUse(next.getValue());
                    }
                }
                for (ejb ejbVar : this.F) {
                    ejbVar.d().transportReportStatus(fhfVar, e22.a.MISCARRIED, true, new bda());
                    maybeClearInUse(ejbVar);
                }
                this.F.clear();
                stopIfNecessary();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    @i07("lock")
    public boolean startPendingStreams() {
        boolean z = false;
        while (!this.F.isEmpty() && this.n.size() < this.E) {
            startStream(this.F.poll());
            z = true;
        }
        return z;
    }

    @i07("lock")
    private void startStream(ejb ejbVar) {
        bqc.checkState(ejbVar.d().E() == -1, "StreamId already assigned");
        this.n.put(Integer.valueOf(this.m), ejbVar);
        setInUse(ejbVar);
        ejbVar.d().start(this.m);
        if ((ejbVar.getType() != hea.d.UNARY && ejbVar.getType() != hea.d.SERVER_STREAMING) || ejbVar.v()) {
            this.i.flush();
        }
        int i = this.m;
        if (i < 2147483645) {
            this.m = i + 2;
        } else {
            this.m = Integer.MAX_VALUE;
            startGoAway(Integer.MAX_VALUE, rw4.NO_ERROR, fhf.t.withDescription("Stream ids exhausted"));
        }
    }

    @i07("lock")
    private void stopIfNecessary() {
        if (this.v == null || !this.n.isEmpty() || !this.F.isEmpty() || this.y) {
            return;
        }
        this.y = true;
        dd8 dd8Var = this.H;
        if (dd8Var != null) {
            dd8Var.onTransportTermination();
        }
        ea7 ea7Var = this.x;
        if (ea7Var != null) {
            ea7Var.failed(getPingFailure());
            this.x = null;
        }
        if (!this.w) {
            this.w = true;
            this.i.goAway(0, rw4.NO_ERROR, new byte[0]);
        }
        this.i.close();
    }

    public static /* synthetic */ int v(fjb fjbVar, int i) {
        int i2 = fjbVar.s + i;
        fjbVar.s = i2;
        return i2;
    }

    public void I(boolean z, long j, long j2, boolean z2) {
        this.I = z;
        this.J = j;
        this.K = j2;
        this.L = z2;
    }

    public void J(int i, @i1b fhf fhfVar, e22.a aVar, boolean z, @i1b rw4 rw4Var, @i1b bda bdaVar) {
        synchronized (this.k) {
            try {
                ejb ejbVarRemove = this.n.remove(Integer.valueOf(i));
                if (ejbVarRemove != null) {
                    if (rw4Var != null) {
                        this.i.rstStream(i, rw4.CANCEL);
                    }
                    if (fhfVar != null) {
                        ejb.b bVarU = ejbVarRemove.d();
                        if (bdaVar == null) {
                            bdaVar = new bda();
                        }
                        bVarU.transportReportStatus(fhfVar, aVar, z, bdaVar);
                    }
                    if (!startPendingStreams()) {
                        stopIfNecessary();
                        maybeClearInUse(ejbVarRemove);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @nkh
    public e K() {
        return this.t;
    }

    @nkh
    public String L() {
        URI uriAuthorityToUri = b07.authorityToUri(this.b);
        return uriAuthorityToUri.getHost() != null ? uriAuthorityToUri.getHost() : this.b;
    }

    @nkh
    public int M() {
        URI uriAuthorityToUri = b07.authorityToUri(this.b);
        return uriAuthorityToUri.getPort() != -1 ? uriAuthorityToUri.getPort() : this.a.getPort();
    }

    @nkh
    public int N() {
        int size;
        synchronized (this.k) {
            size = this.F.size();
        }
        return size;
    }

    @nkh
    public SocketFactory O() {
        return this.A;
    }

    public ejb P(int i) {
        ejb ejbVar;
        synchronized (this.k) {
            ejbVar = this.n.get(Integer.valueOf(i));
        }
        return ejbVar;
    }

    public boolean Q() {
        return this.B == null;
    }

    /* JADX WARN: Code duplicated, block: B:9:0x000c  */
    public boolean R(int i) {
        boolean z;
        synchronized (this.k) {
            if (i < this.m) {
                z = true;
                if ((i & 1) != 1) {
                    z = false;
                }
            } else {
                z = false;
            }
        }
        return z;
    }

    @i07("lock")
    public void S(ejb ejbVar) {
        this.F.remove(ejbVar);
        maybeClearInUse(ejbVar);
    }

    @nkh
    public void T(int i) {
        synchronized (this.k) {
            this.m = i;
        }
    }

    @i07("lock")
    public void U(ejb ejbVar) {
        if (this.v != null) {
            ejbVar.d().transportReportStatus(this.v, e22.a.MISCARRIED, true, new bda());
        } else if (this.n.size() < this.E) {
            startStream(ejbVar);
        } else {
            this.F.add(ejbVar);
            setInUse(ejbVar);
        }
    }

    @Override // qrb.d
    public qrb.c[] getActiveStreams() {
        qrb.c[] cVarArr;
        synchronized (this.k) {
            try {
                cVarArr = new qrb.c[this.n.size()];
                Iterator<ejb> it = this.n.values().iterator();
                int i = 0;
                while (it.hasNext()) {
                    cVarArr[i] = it.next().d().getOutboundFlowState();
                    i++;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return cVarArr;
    }

    @Override // defpackage.sr2
    public cc0 getAttributes() {
        return this.u;
    }

    @Override // defpackage.hz7
    public jy7 getLogId() {
        return this.l;
    }

    @Override // defpackage.ey7
    public lx8<kx7.l> getStats() {
        xne xneVarCreate = xne.create();
        synchronized (this.k) {
            try {
                if (this.D == null) {
                    xneVarCreate.set(new kx7.l(this.P.getStats(), null, null, new kx7.k.a().build(), null));
                } else {
                    xneVarCreate.set(new kx7.l(this.P.getStats(), this.D.getLocalSocketAddress(), this.D.getRemoteSocketAddress(), k9h.b(this.D), this.R));
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return xneVarCreate;
    }

    @Override // defpackage.g22
    public /* bridge */ /* synthetic */ d22 newStream(hea heaVar, bda bdaVar, bm1 bm1Var, f22[] f22VarArr) {
        return newStream((hea<?, ?>) heaVar, bdaVar, bm1Var, f22VarArr);
    }

    @Override // zy4.a
    public void onException(Throwable th) {
        bqc.checkNotNull(th, "failureCause");
        startGoAway(0, rw4.INTERNAL_ERROR, fhf.t.withCause(th));
    }

    @Override // defpackage.g22
    public void ping(g22.a aVar, Executor executor) {
        long jNextLong;
        synchronized (this.k) {
            try {
                boolean z = true;
                bqc.checkState(this.i != null);
                if (this.y) {
                    ea7.notifyFailed(aVar, executor, getPingFailure());
                    return;
                }
                ea7 ea7Var = this.x;
                if (ea7Var != null) {
                    jNextLong = 0;
                    z = false;
                } else {
                    jNextLong = this.d.nextLong();
                    vhf vhfVar = this.e.get();
                    vhfVar.start();
                    ea7 ea7Var2 = new ea7(jNextLong, vhfVar);
                    this.x = ea7Var2;
                    this.P.reportKeepAliveSent();
                    ea7Var = ea7Var2;
                }
                if (z) {
                    this.i.ping(false, (int) (jNextLong >>> 32), (int) jNextLong);
                }
                ea7Var.addCallback(aVar, executor);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.pe9
    public void shutdown(fhf fhfVar) {
        synchronized (this.k) {
            try {
                if (this.v != null) {
                    return;
                }
                this.v = fhfVar;
                this.h.transportShutdown(fhfVar);
                stopIfNecessary();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.pe9
    public void shutdownNow(fhf fhfVar) {
        shutdown(fhfVar);
        synchronized (this.k) {
            try {
                Iterator<Map.Entry<Integer, ejb>> it = this.n.entrySet().iterator();
                while (it.hasNext()) {
                    Map.Entry<Integer, ejb> next = it.next();
                    it.remove();
                    next.getValue().d().transportReportStatus(fhfVar, false, new bda());
                    maybeClearInUse(next.getValue());
                }
                for (ejb ejbVar : this.F) {
                    ejbVar.d().transportReportStatus(fhfVar, e22.a.MISCARRIED, true, new bda());
                    maybeClearInUse(ejbVar);
                }
                this.F.clear();
                stopIfNecessary();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.pe9
    public Runnable start(pe9.a aVar) {
        this.h = (pe9.a) bqc.checkNotNull(aVar, ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
        if (this.I) {
            dd8 dd8Var = new dd8(new dd8.c(this), this.q, this.J, this.K, this.L);
            this.H = dd8Var;
            dd8Var.onTransportStarted();
        }
        ga0 ga0VarM = ga0.m(this.p, this, 10000);
        gj6 gj6VarL = ga0VarM.l(this.g.newWriter(Okio.buffer(ga0VarM), true));
        synchronized (this.k) {
            zy4 zy4Var = new zy4(this, gj6VarL);
            this.i = zy4Var;
            this.j = new qrb(this, zy4Var);
        }
        CountDownLatch countDownLatch = new CountDownLatch(1);
        this.p.execute(new c(countDownLatch, ga0VarM));
        try {
            sendConnectionPrefaceAndSettings();
            countDownLatch.countDown();
            this.p.execute(new d());
            return null;
        } catch (Throwable th) {
            countDownLatch.countDown();
            throw th;
        }
    }

    public String toString() {
        return tia.toStringHelper(this).add("logId", this.l.getId()).add(brb.c, this.a).toString();
    }

    private fjb(cjb.f fVar, InetSocketAddress inetSocketAddress, String str, @i1b String str2, cc0 cc0Var, qqf<vhf> qqfVar, zah zahVar, @i1b ia7 ia7Var, Runnable runnable) {
        this.d = new Random();
        this.k = new Object();
        this.n = new HashMap();
        this.E = 0;
        this.F = new LinkedList();
        this.Q = new a();
        this.T = 30000;
        this.a = (InetSocketAddress) bqc.checkNotNull(inetSocketAddress, brb.c);
        this.b = str;
        this.r = fVar.H;
        this.f = fVar.X;
        this.o = (Executor) bqc.checkNotNull(fVar.b, "executor");
        this.p = new vje(fVar.b);
        this.q = (ScheduledExecutorService) bqc.checkNotNull(fVar.d, "scheduledExecutorService");
        this.m = 3;
        SocketFactory socketFactory = fVar.f;
        this.A = socketFactory == null ? SocketFactory.getDefault() : socketFactory;
        this.B = fVar.m;
        this.C = fVar.C;
        this.G = (ns2) bqc.checkNotNull(fVar.F, "connectionSpec");
        this.e = (qqf) bqc.checkNotNull(qqfVar, "stopwatchFactory");
        this.g = (zah) bqc.checkNotNull(zahVar, "variant");
        this.c = b07.getGrpcUserAgent("okhttp", str2);
        this.S = ia7Var;
        this.M = (Runnable) bqc.checkNotNull(runnable, "tooManyPingsRunnable");
        this.N = fVar.Z;
        this.P = fVar.e.create();
        this.l = jy7.allocate(getClass(), inetSocketAddress.toString());
        this.u = cc0.newBuilder().set(qz6.b, cc0Var).build();
        this.O = fVar.g1;
        initTransportTracer();
    }

    @Override // defpackage.g22
    public ejb newStream(hea<?, ?> heaVar, bda bdaVar, bm1 bm1Var, f22[] f22VarArr) throws Throwable {
        bqc.checkNotNull(heaVar, FirebaseAnalytics.d.v);
        bqc.checkNotNull(bdaVar, "headers");
        chf chfVarNewClientContext = chf.newClientContext(f22VarArr, getAttributes(), bdaVar);
        synchronized (this.k) {
            try {
                try {
                    return new ejb(heaVar, bdaVar, this.i, this, this.j, this.k, this.r, this.f, this.b, this.c, chfVarNewClientContext, this.P, bm1Var, this.O);
                } catch (Throwable th) {
                    th = th;
                    throw th;
                }
            } catch (Throwable th2) {
                th = th2;
                throw th;
            }
        }
    }

    @nkh
    public fjb(cjb.f fVar, String str, qqf<vhf> qqfVar, zah zahVar, @i1b Runnable runnable, xne<Void> xneVar, Runnable runnable2) {
        this(fVar, new InetSocketAddress("127.0.0.1", 80), "notarealauthority:80", str, cc0.c, qqfVar, zahVar, null, runnable2);
        this.U = runnable;
        this.V = (xne) bqc.checkNotNull(xneVar, "connectedFuture");
    }
}
