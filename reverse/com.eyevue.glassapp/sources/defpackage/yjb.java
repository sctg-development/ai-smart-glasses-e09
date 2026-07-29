package defpackage;

import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import java.io.IOException;
import java.io.InputStream;
import java.net.Socket;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.TreeMap;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import java.util.logging.Level;
import java.util.logging.Logger;
import okhttp3.internal.http2.Header;
import okio.Buffer;
import okio.BufferedSource;
import okio.ByteString;
import okio.Okio;

/* JADX INFO: loaded from: classes6.dex */
public final class yjb implements ble, zy4.a, qrb.d {
    public static final int C = 4369;
    public static final int E = 57005;
    public final b a;
    public final brg c;
    public final jy7 d;
    public Socket e;
    public dle f;
    public Executor g;
    public ScheduledExecutorService h;
    public cc0 i;
    public dd8 j;
    public vq9 k;
    public ScheduledFuture<?> l;
    public final cd8 m;

    @i07("lock")
    public boolean o;

    @i07("lock")
    public boolean p;

    @i07("lock")
    public boolean q;

    @i07("lock")
    public kx7.f r;

    @i07("lock")
    public zy4 s;

    @i07("lock")
    public qrb t;

    @i07("lock")
    public int v;

    @i07("lock")
    public fhf x;

    @i07("lock")
    public ScheduledFuture<?> y;

    @i07("lock")
    public ScheduledFuture<?> z;
    public static final Logger B = Logger.getLogger(yjb.class.getName());
    public static final long D = TimeUnit.SECONDS.toNanos(1);
    public static final ByteString F = ByteString.encodeUtf8(Header.TARGET_METHOD_UTF8);
    public static final ByteString G = ByteString.encodeUtf8("CONNECT");
    public static final ByteString H = ByteString.encodeUtf8("POST");
    public static final ByteString I = ByteString.encodeUtf8(Header.TARGET_SCHEME_UTF8);
    public static final ByteString J = ByteString.encodeUtf8(Header.TARGET_PATH_UTF8);
    public static final ByteString K = ByteString.encodeUtf8(Header.TARGET_AUTHORITY_UTF8);
    public static final ByteString L = ByteString.encodeUtf8("connection");
    public static final ByteString M = ByteString.encodeUtf8("host");
    public static final ByteString N = ByteString.encodeUtf8("te");
    public static final ByteString O = ByteString.encodeUtf8(b07.q);
    public static final ByteString P = ByteString.encodeUtf8("content-type");
    public static final ByteString Q = ByteString.encodeUtf8("content-length");
    public final zah b = new ca7();
    public final Object n = new Object();

    @i07("lock")
    public final Map<Integer, f> u = new TreeMap();

    @i07("lock")
    public int w = Integer.MAX_VALUE;

    @i07("lock")
    public Long A = null;

    public class a extends ag6 {
        public a(gj6 gj6Var) {
            super(gj6Var);
        }

        @Override // defpackage.ag6, defpackage.gj6
        public void data(boolean z, int i, Buffer buffer, int i2) throws IOException {
            yjb.this.m.resetCounters();
            super.data(z, i, buffer, i2);
        }

        @Override // defpackage.ag6, defpackage.gj6
        public void headers(int i, List<w57> list) throws IOException {
            yjb.this.m.resetCounters();
            super.headers(i, list);
        }

        @Override // defpackage.ag6, defpackage.gj6
        public void synReply(boolean z, int i, List<w57> list) throws IOException {
            yjb.this.m.resetCounters();
            super.synReply(z, i, list);
        }
    }

    public static final class b {
        public final List<? extends xke.a> a;
        public final m3b<Executor> b;
        public final m3b<ScheduledExecutorService> c;
        public final brg.b d;
        public final o27 e;
        public final long f;
        public final long g;
        public final int h;
        public final int i;
        public final int j;
        public final long k;
        public final boolean l;
        public final long m;
        public final long n;
        public final long o;

        public b(ojb ojbVar, List<? extends xke.a> list) {
            this.a = (List) bqc.checkNotNull(list, "streamTracerFactories");
            this.b = (m3b) bqc.checkNotNull(ojbVar.e, "transportExecutorPool");
            this.c = (m3b) bqc.checkNotNull(ojbVar.f, "scheduledExecutorServicePool");
            this.d = (brg.b) bqc.checkNotNull(ojbVar.d, "transportTracerFactory");
            this.e = (o27) bqc.checkNotNull(ojbVar.c, "handshakerSocketFactory");
            this.f = ojbVar.h;
            this.g = ojbVar.i;
            this.h = ojbVar.j;
            this.i = ojbVar.l;
            this.j = ojbVar.k;
            this.k = ojbVar.m;
            this.l = ojbVar.n;
            this.m = ojbVar.o;
            this.n = ojbVar.p;
            this.o = ojbVar.q;
        }
    }

    public class c implements dj6.a, Runnable {
        public final gjb a = new gjb(Level.FINE, (Class<?>) yjb.class);
        public final dj6 b;
        public boolean c;
        public int d;

        public c(dj6 dj6Var) {
            this.b = dj6Var;
        }

        private void connectionError(rw4 rw4Var, String str) {
            yjb.this.abruptShutdown(rw4Var, str, b07.j.statusForCode(rw4Var.a).withDescription(String.format("HTTP2 connection error: %s '%s'", rw4Var, str)), false);
        }

        private int headerBlockSize(List<w57> list) {
            long size = 0;
            for (int i = 0; i < list.size(); i++) {
                w57 w57Var = list.get(i);
                size += (long) (w57Var.a.size() + 32 + w57Var.b.size());
            }
            return (int) Math.min(size, 2147483647L);
        }

        private void respondWithGrpcError(int i, boolean z, fhf.b bVar, String str) {
            bda bdaVar = new bda();
            bdaVar.put(az7.b, bVar.toStatus());
            bdaVar.put(az7.a, str);
            List<w57> listCreateResponseTrailers = b67.createResponseTrailers(bdaVar, false);
            synchronized (yjb.this.n) {
                try {
                    yjb.this.s.synReply(true, i, listCreateResponseTrailers);
                    if (!z) {
                        yjb.this.s.rstStream(i, rw4.NO_ERROR);
                    }
                    yjb.this.s.flush();
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        private void respondWithHttpError(int i, boolean z, int i2, fhf.b bVar, String str) {
            bda bdaVar = new bda();
            bdaVar.put(az7.b, bVar.toStatus());
            bdaVar.put(az7.a, str);
            List<w57> listCreateHttpResponseHeaders = b67.createHttpResponseHeaders(i2, "text/plain; charset=utf-8", bdaVar);
            Buffer bufferWriteUtf8 = new Buffer().writeUtf8(str);
            synchronized (yjb.this.n) {
                try {
                    final d dVar = new d(i, yjb.this.n, yjb.this.t, yjb.this.a.h);
                    if (yjb.this.u.isEmpty()) {
                        yjb.this.m.onTransportActive();
                        if (yjb.this.k != null) {
                            yjb.this.k.onTransportActive();
                        }
                    }
                    yjb.this.u.put(Integer.valueOf(i), dVar);
                    if (z) {
                        dVar.inboundDataReceived(new Buffer(), 0, 0, true);
                    }
                    yjb.this.s.headers(i, listCreateHttpResponseHeaders);
                    yjb.this.t.data(true, dVar.getOutboundFlowState(), bufferWriteUtf8, true);
                    yjb.this.t.notifyWhenNoPendingData(dVar.getOutboundFlowState(), new Runnable() { // from class: zjb
                        @Override // java.lang.Runnable
                        public final void run() {
                            this.a.lambda$respondWithHttpError$0(dVar);
                        }
                    });
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: rstOkAtEndOfHttpError, reason: merged with bridge method [inline-methods] */
        public void lambda$respondWithHttpError$0(d dVar) {
            synchronized (yjb.this.n) {
                try {
                    if (!dVar.hasReceivedEndOfStream()) {
                        yjb.this.s.rstStream(dVar.a, rw4.NO_ERROR);
                    }
                    yjb.this.S(dVar.a, true);
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        private void streamError(int i, rw4 rw4Var, String str) {
            if (rw4Var == rw4.PROTOCOL_ERROR) {
                yjb.B.log(Level.FINE, "Responding with RST_STREAM {0}: {1}", new Object[]{rw4Var, str});
            }
            synchronized (yjb.this.n) {
                try {
                    yjb.this.s.rstStream(i, rw4Var);
                    yjb.this.s.flush();
                    f fVar = (f) yjb.this.u.get(Integer.valueOf(i));
                    if (fVar != null) {
                        fVar.transportReportStatus(fhf.s.withDescription(String.format("Responded with RST_STREAM %s: %s", rw4Var, str)));
                        yjb.this.S(i, false);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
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
            if (i == 0) {
                connectionError(rw4.PROTOCOL_ERROR, "Stream 0 is reserved for control messages. RFC7540 section 5.1.1");
                return;
            }
            if ((i & 1) == 0) {
                connectionError(rw4.PROTOCOL_ERROR, "Clients cannot open even numbered streams. RFC7540 section 5.1.1");
                return;
            }
            long j = i2;
            bufferedSource.require(j);
            synchronized (yjb.this.n) {
                try {
                    f fVar = (f) yjb.this.u.get(Integer.valueOf(i));
                    if (fVar == null) {
                        bufferedSource.skip(j);
                        streamError(i, rw4.STREAM_CLOSED, "Received data for closed stream");
                        return;
                    }
                    if (fVar.hasReceivedEndOfStream()) {
                        bufferedSource.skip(j);
                        streamError(i, rw4.STREAM_CLOSED, "Received DATA for half-closed (remote) stream. RFC7540 section 5.1");
                        return;
                    }
                    if (fVar.inboundWindowAvailable() < i3) {
                        bufferedSource.skip(j);
                        streamError(i, rw4.FLOW_CONTROL_ERROR, "Received DATA size exceeded window size. RFC7540 section 6.9");
                        return;
                    }
                    Buffer buffer = new Buffer();
                    buffer.write(bufferedSource.getBuffer(), j);
                    fVar.inboundDataReceived(buffer, i2, i3 - i2, z);
                    int i4 = this.d + i3;
                    this.d = i4;
                    if (i4 >= yjb.this.a.h * 0.5f) {
                        synchronized (yjb.this.n) {
                            yjb.this.s.windowUpdate(0, this.d);
                            yjb.this.s.flush();
                        }
                        this.d = 0;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        @Override // dj6.a
        public void goAway(int i, rw4 rw4Var, ByteString byteString) {
            this.a.b(gjb.a.INBOUND, i, rw4Var, byteString);
            fhf fhfVarWithDescription = b07.j.statusForCode(rw4Var.a).withDescription(String.format("Received GOAWAY: %s '%s'", rw4Var, byteString.utf8()));
            if (!rw4.NO_ERROR.equals(rw4Var)) {
                yjb.B.log(Level.WARNING, "Received GOAWAY: {0} {1}", new Object[]{rw4Var, byteString.utf8()});
            }
            synchronized (yjb.this.n) {
                yjb.this.x = fhfVarWithDescription;
            }
        }

        @Override // dj6.a
        public void headers(boolean z, boolean z2, int i, int i2, List<w57> list, d67 d67Var) {
            int iHeaderFind;
            this.a.c(gjb.a.INBOUND, i, list, z2);
            if ((i & 1) == 0) {
                connectionError(rw4.PROTOCOL_ERROR, "Clients cannot open even numbered streams. RFC7540 section 5.1.1");
                return;
            }
            synchronized (yjb.this.n) {
                try {
                    if (i > yjb.this.w) {
                        return;
                    }
                    boolean z3 = i > yjb.this.v;
                    if (z3) {
                        yjb.this.v = i;
                    }
                    int iHeaderBlockSize = headerBlockSize(list);
                    if (iHeaderBlockSize > yjb.this.a.j) {
                        respondWithHttpError(i, z2, 431, fhf.b.RESOURCE_EXHAUSTED, String.format(Locale.US, "Request metadata larger than %d: %d", Integer.valueOf(yjb.this.a.j), Integer.valueOf(iHeaderBlockSize)));
                        return;
                    }
                    yjb.headerRemove(list, ByteString.EMPTY);
                    ByteString byteString = null;
                    ByteString byteString2 = null;
                    ByteString byteString3 = null;
                    ByteString byteString4 = null;
                    while (list.size() > 0 && list.get(0).a.getByte(0) == 58) {
                        w57 w57VarRemove = list.remove(0);
                        if (yjb.F.equals(w57VarRemove.a) && byteString == null) {
                            byteString = w57VarRemove.b;
                        } else if (yjb.I.equals(w57VarRemove.a) && byteString2 == null) {
                            byteString2 = w57VarRemove.b;
                        } else if (yjb.J.equals(w57VarRemove.a) && byteString3 == null) {
                            byteString3 = w57VarRemove.b;
                        } else {
                            if (!yjb.K.equals(w57VarRemove.a) || byteString4 != null) {
                                streamError(i, rw4.PROTOCOL_ERROR, "Unexpected pseudo header. RFC7540 section 8.1.2.1");
                                return;
                            }
                            byteString4 = w57VarRemove.b;
                        }
                    }
                    for (int i3 = 0; i3 < list.size(); i3++) {
                        if (list.get(i3).a.getByte(0) == 58) {
                            streamError(i, rw4.PROTOCOL_ERROR, "Pseudo header not before regular headers. RFC7540 section 8.1.2.1");
                            return;
                        }
                    }
                    if (!yjb.G.equals(byteString) && z3 && (byteString == null || byteString2 == null || byteString3 == null)) {
                        streamError(i, rw4.PROTOCOL_ERROR, "Missing required pseudo header. RFC7540 section 8.1.2.3");
                        return;
                    }
                    if (yjb.headerContains(list, yjb.L)) {
                        streamError(i, rw4.PROTOCOL_ERROR, "Connection-specific headers not permitted. RFC7540 section 8.1.2.2");
                        return;
                    }
                    if (!z3) {
                        if (!z2) {
                            streamError(i, rw4.PROTOCOL_ERROR, "Headers disallowed in the middle of the stream. RFC7540 section 8.1");
                            return;
                        }
                        synchronized (yjb.this.n) {
                            try {
                                f fVar = (f) yjb.this.u.get(Integer.valueOf(i));
                                if (fVar == null) {
                                    streamError(i, rw4.STREAM_CLOSED, "Received headers for closed stream");
                                    return;
                                } else if (fVar.hasReceivedEndOfStream()) {
                                    streamError(i, rw4.STREAM_CLOSED, "Received HEADERS for half-closed (remote) stream. RFC7540 section 5.1");
                                    return;
                                } else {
                                    fVar.inboundDataReceived(new Buffer(), 0, 0, true);
                                    return;
                                }
                            } catch (Throwable th) {
                                throw th;
                            }
                        }
                    }
                    if (byteString4 == null && (iHeaderFind = yjb.headerFind(list, yjb.M, 0)) != -1) {
                        if (yjb.headerFind(list, yjb.M, iHeaderFind + 1) != -1) {
                            respondWithHttpError(i, z2, 400, fhf.b.INTERNAL, "Multiple host headers disallowed. RFC7230 section 5.4");
                            return;
                        }
                        byteString4 = list.get(iHeaderFind).b;
                    }
                    ByteString byteString5 = byteString4;
                    yjb.headerRemove(list, yjb.M);
                    if (byteString3.size() == 0 || byteString3.getByte(0) != 47) {
                        respondWithHttpError(i, z2, 404, fhf.b.UNIMPLEMENTED, "Expected path to start with /: " + yjb.asciiString(byteString3));
                        return;
                    }
                    String strSubstring = yjb.asciiString(byteString3).substring(1);
                    ByteString byteStringHeaderGetRequiredSingle = yjb.headerGetRequiredSingle(list, yjb.P);
                    if (byteStringHeaderGetRequiredSingle == null) {
                        respondWithHttpError(i, z2, 415, fhf.b.INTERNAL, "Content-Type is missing or duplicated");
                        return;
                    }
                    String strAsciiString = yjb.asciiString(byteStringHeaderGetRequiredSingle);
                    if (!b07.isGrpcContentType(strAsciiString)) {
                        respondWithHttpError(i, z2, 415, fhf.b.INTERNAL, "Content-Type is not supported: " + strAsciiString);
                        return;
                    }
                    if (!yjb.H.equals(byteString)) {
                        respondWithHttpError(i, z2, 405, fhf.b.INTERNAL, "HTTP Method is not supported: " + yjb.asciiString(byteString));
                        return;
                    }
                    ByteString byteStringHeaderGetRequiredSingle2 = yjb.headerGetRequiredSingle(list, yjb.N);
                    if (!yjb.O.equals(byteStringHeaderGetRequiredSingle2)) {
                        respondWithGrpcError(i, z2, fhf.b.INTERNAL, String.format("Expected header TE: %s, but %s is received. Some intermediate proxy may not support trailers", yjb.asciiString(yjb.O), byteStringHeaderGetRequiredSingle2 == null ? "<missing>" : yjb.asciiString(byteStringHeaderGetRequiredSingle2)));
                        return;
                    }
                    yjb.headerRemove(list, yjb.Q);
                    bda bdaVarConvertHeaders = k9h.convertHeaders(list);
                    chf chfVarNewServerContext = chf.newServerContext(yjb.this.a.a, strSubstring, bdaVarConvertHeaders);
                    synchronized (yjb.this.n) {
                        try {
                            yjb yjbVar = yjb.this;
                            qjb.b bVar = new qjb.b(yjbVar, i, yjbVar.a.i, chfVarNewServerContext, yjb.this.n, yjb.this.s, yjb.this.t, yjb.this.a.h, yjb.this.c, strSubstring);
                            qjb qjbVar = new qjb(bVar, yjb.this.i, byteString5 != null ? yjb.asciiString(byteString5) : null, chfVarNewServerContext, yjb.this.c);
                            if (yjb.this.u.isEmpty()) {
                                yjb.this.m.onTransportActive();
                                if (yjb.this.k != null) {
                                    yjb.this.k.onTransportActive();
                                }
                            }
                            yjb.this.u.put(Integer.valueOf(i), bVar);
                            yjb.this.f.streamCreated(qjbVar, strSubstring, bdaVarConvertHeaders);
                            bVar.onStreamAllocated();
                            if (z2) {
                                bVar.inboundDataReceived(new Buffer(), 0, 0, z2);
                            }
                        } catch (Throwable th2) {
                            throw th2;
                        }
                    }
                } catch (Throwable th3) {
                    throw th3;
                }
            }
        }

        @Override // dj6.a
        public void ping(boolean z, int i, int i2) {
            if (!yjb.this.m.pingAcceptable()) {
                yjb.this.abruptShutdown(rw4.ENHANCE_YOUR_CALM, "too_many_pings", fhf.n.withDescription("Too many pings from client"), false);
                return;
            }
            long j = (((long) i) << 32) | (((long) i2) & 4294967295L);
            if (!z) {
                this.a.d(gjb.a.INBOUND, j);
                synchronized (yjb.this.n) {
                    yjb.this.s.ping(true, i, i2);
                    yjb.this.s.flush();
                }
                return;
            }
            this.a.e(gjb.a.INBOUND, j);
            if (57005 == j) {
                return;
            }
            if (4369 == j) {
                yjb.this.triggerGracefulSecondGoaway();
                return;
            }
            yjb.B.log(Level.INFO, "Received unexpected ping ack: " + j);
        }

        @Override // dj6.a
        public void priority(int i, int i2, int i3, boolean z) {
            this.a.logPriority(gjb.a.INBOUND, i, i2, i3, z);
        }

        @Override // dj6.a
        public void pushPromise(int i, int i2, List<w57> list) throws IOException {
            this.a.f(gjb.a.INBOUND, i, i2, list);
            connectionError(rw4.PROTOCOL_ERROR, "PUSH_PROMISE only allowed on peer-initiated streams. RFC7540 section 6.6");
        }

        @Override // dj6.a
        public void rstStream(int i, rw4 rw4Var) {
            this.a.g(gjb.a.INBOUND, i, rw4Var);
            if (!rw4.NO_ERROR.equals(rw4Var) && !rw4.CANCEL.equals(rw4Var) && !rw4.STREAM_CLOSED.equals(rw4Var)) {
                yjb.B.log(Level.INFO, "Received RST_STREAM: " + rw4Var);
            }
            fhf fhfVarWithDescription = b07.j.statusForCode(rw4Var.a).withDescription("RST_STREAM");
            synchronized (yjb.this.n) {
                try {
                    f fVar = (f) yjb.this.u.get(Integer.valueOf(i));
                    if (fVar != null) {
                        fVar.inboundRstReceived(fhfVarWithDescription);
                        yjb.this.S(i, false);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        @Override // java.lang.Runnable
        public void run() {
            InputStream inputStream;
            fhf fhfVarWithDescription;
            InputStream inputStream2;
            String name = Thread.currentThread().getName();
            Thread.currentThread().setName("OkHttpServerTransport");
            try {
                try {
                    this.b.readConnectionPreface();
                    try {
                        if (this.b.nextFrame(this)) {
                            if (this.c) {
                                while (this.b.nextFrame(this)) {
                                    if (yjb.this.j != null) {
                                        yjb.this.j.onDataReceived();
                                    }
                                }
                                synchronized (yjb.this.n) {
                                    fhfVarWithDescription = yjb.this.x;
                                }
                                if (fhfVarWithDescription == null) {
                                    fhfVarWithDescription = fhf.t.withDescription("TCP connection closed or IOException");
                                }
                                yjb.this.abruptShutdown(rw4.INTERNAL_ERROR, "I/O failure", fhfVarWithDescription, false);
                                inputStream = yjb.this.e.getInputStream();
                                b07.exhaust(inputStream);
                            } else {
                                connectionError(rw4.PROTOCOL_ERROR, "First HTTP/2 frame must be SETTINGS. RFC7540 section 3.5");
                                inputStream2 = yjb.this.e.getInputStream();
                            }
                            return;
                        }
                        connectionError(rw4.INTERNAL_ERROR, "Failed to read initial SETTINGS");
                        inputStream2 = yjb.this.e.getInputStream();
                        b07.exhaust(inputStream2);
                    } catch (IOException unused) {
                    }
                    b07.closeQuietly(yjb.this.e);
                    yjb.this.terminated();
                    Thread.currentThread().setName(name);
                } catch (IOException unused2) {
                }
            } catch (Throwable th) {
                try {
                    yjb.B.log(Level.WARNING, "Error decoding HTTP/2 frames", th);
                    yjb.this.abruptShutdown(rw4.INTERNAL_ERROR, "Error in frame decoder", fhf.s.withDescription("Error decoding HTTP/2 frames").withCause(th), false);
                    inputStream = yjb.this.e.getInputStream();
                } finally {
                    try {
                        b07.exhaust(yjb.this.e.getInputStream());
                    } catch (IOException unused3) {
                    }
                    b07.closeQuietly(yjb.this.e);
                    yjb.this.terminated();
                    Thread.currentThread().setName(name);
                }
            }
        }

        @Override // dj6.a
        public void settings(boolean z, aoe aoeVar) {
            boolean zInitialOutboundWindowSize;
            this.a.h(gjb.a.INBOUND, aoeVar);
            synchronized (yjb.this.n) {
                try {
                    if (akb.isSet(aoeVar, 7)) {
                        zInitialOutboundWindowSize = yjb.this.t.initialOutboundWindowSize(akb.get(aoeVar, 7));
                    } else {
                        zInitialOutboundWindowSize = false;
                    }
                    yjb.this.s.ackSettings(aoeVar);
                    yjb.this.s.flush();
                    if (!this.c) {
                        this.c = true;
                        yjb yjbVar = yjb.this;
                        yjbVar.i = yjbVar.f.transportReady(yjb.this.i);
                    }
                    if (zInitialOutboundWindowSize) {
                        yjb.this.t.writeStreams();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        @Override // dj6.a
        public void windowUpdate(int i, long j) {
            this.a.j(gjb.a.INBOUND, i, j);
            synchronized (yjb.this.n) {
                try {
                    if (i == 0) {
                        yjb.this.t.windowUpdate(null, (int) j);
                    } else {
                        f fVar = (f) yjb.this.u.get(Integer.valueOf(i));
                        if (fVar != null) {
                            yjb.this.t.windowUpdate(fVar.getOutboundFlowState(), (int) j);
                        }
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    public static class d implements f, qrb.b {
        public final int a;
        public final Object b;
        public final qrb.c c;

        @i07("lock")
        public int d;

        @i07("lock")
        public boolean e;

        public d(int i, Object obj, qrb qrbVar, int i2) {
            this.a = i;
            this.b = obj;
            this.c = qrbVar.createState(this, i);
            this.d = i2;
        }

        @Override // yjb.f
        public qrb.c getOutboundFlowState() {
            qrb.c cVar;
            synchronized (this.b) {
                cVar = this.c;
            }
            return cVar;
        }

        @Override // yjb.f
        public boolean hasReceivedEndOfStream() {
            boolean z;
            synchronized (this.b) {
                z = this.e;
            }
            return z;
        }

        @Override // yjb.f
        public void inboundDataReceived(Buffer buffer, int i, int i2, boolean z) {
            synchronized (this.b) {
                if (z) {
                    try {
                        this.e = true;
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                this.d -= i + i2;
                try {
                    buffer.skip(buffer.size());
                } catch (IOException e) {
                    throw new AssertionError(e);
                }
            }
        }

        @Override // yjb.f
        public void inboundRstReceived(fhf fhfVar) {
        }

        @Override // yjb.f
        public int inboundWindowAvailable() {
            int i;
            synchronized (this.b) {
                i = this.d;
            }
            return i;
        }

        @Override // qrb.b
        public void onSentBytes(int i) {
        }

        @Override // yjb.f
        public void transportReportStatus(fhf fhfVar) {
        }
    }

    public final class e implements dd8.d {
        private e() {
        }

        @Override // dd8.d
        public void onPingTimeout() {
            synchronized (yjb.this.n) {
                yjb.this.x = fhf.t.withDescription("Keepalive failed. Considering connection dead");
                b07.closeQuietly(yjb.this.e);
            }
        }

        @Override // dd8.d
        public void ping() {
            synchronized (yjb.this.n) {
                yjb.this.s.ping(false, 0, yjb.E);
                yjb.this.s.flush();
            }
            yjb.this.c.reportKeepAliveSent();
        }

        public /* synthetic */ e(yjb yjbVar, a aVar) {
            this();
        }
    }

    public interface f {
        qrb.c getOutboundFlowState();

        boolean hasReceivedEndOfStream();

        void inboundDataReceived(Buffer buffer, int i, int i2, boolean z);

        void inboundRstReceived(fhf fhfVar);

        int inboundWindowAvailable();

        void transportReportStatus(fhf fhfVar);
    }

    public yjb(b bVar, Socket socket) {
        this.a = (b) bqc.checkNotNull(bVar, "config");
        this.e = (Socket) bqc.checkNotNull(socket, "bareSocket");
        brg brgVarCreate = bVar.d.create();
        this.c = brgVarCreate;
        brgVarCreate.setFlowControlWindowReader(new brg.c() { // from class: wjb
            @Override // brg.c
            public final brg.d read() {
                return this.a.readFlowControlWindow();
            }
        });
        this.d = jy7.allocate((Class<?>) yjb.class, this.e.getRemoteSocketAddress().toString());
        this.g = bVar.b.getObject();
        this.h = bVar.c.getObject();
        this.m = new cd8(bVar.l, bVar.m, TimeUnit.NANOSECONDS);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void abruptShutdown(rw4 rw4Var, String str, fhf fhfVar, boolean z) {
        synchronized (this.n) {
            try {
                if (this.o) {
                    return;
                }
                this.o = true;
                this.x = fhfVar;
                ScheduledFuture<?> scheduledFuture = this.y;
                if (scheduledFuture != null) {
                    scheduledFuture.cancel(false);
                    this.y = null;
                }
                for (Map.Entry<Integer, f> entry : this.u.entrySet()) {
                    if (z) {
                        this.s.rstStream(entry.getKey().intValue(), rw4.CANCEL);
                    }
                    entry.getValue().transportReportStatus(fhfVar);
                }
                this.u.clear();
                this.s.goAway(this.v, rw4Var, str.getBytes(b07.c));
                this.w = this.v;
                this.s.close();
                this.z = this.h.schedule(new sjb(this), 1L, TimeUnit.SECONDS);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static String asciiString(ByteString byteString) {
        for (int i = 0; i < byteString.size(); i++) {
            if (byteString.getByte(i) < 0) {
                return byteString.string(b07.c);
            }
        }
        return byteString.utf8();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static boolean headerContains(List<w57> list, ByteString byteString) {
        return headerFind(list, byteString, 0) != -1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static int headerFind(List<w57> list, ByteString byteString, int i) {
        while (i < list.size()) {
            if (list.get(i).a.equals(byteString)) {
                return i;
            }
            i++;
        }
        return -1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static ByteString headerGetRequiredSingle(List<w57> list, ByteString byteString) {
        int iHeaderFind = headerFind(list, byteString, 0);
        if (iHeaderFind != -1 && headerFind(list, byteString, iHeaderFind + 1) == -1) {
            return list.get(iHeaderFind).b;
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void headerRemove(List<w57> list, ByteString byteString) {
        int iHeaderFind = 0;
        while (true) {
            iHeaderFind = headerFind(list, byteString, iHeaderFind);
            if (iHeaderFind == -1) {
                return;
            } else {
                list.remove(iHeaderFind);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$startIo$1() {
        shutdown(Long.valueOf(this.a.o));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public brg.d readFlowControlWindow() {
        brg.d dVar;
        synchronized (this.n) {
            qrb qrbVar = this.t;
            dVar = new brg.d(qrbVar == null ? -1L : qrbVar.windowUpdate(null, 0), (long) (this.a.h * 0.5f));
        }
        return dVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:48:0x013e A[Catch: all -> 0x0148, TryCatch #2 {all -> 0x0148, blocks: (B:46:0x013a, B:48:0x013e, B:51:0x014a), top: B:60:0x013a }] */
    /* JADX WARN: Code duplicated, block: B:60:0x013a A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX INFO: renamed from: startIo, reason: merged with bridge method [inline-methods] */
    public void lambda$start$0(vje vjeVar) {
        try {
            synchronized (this.n) {
                this.e.setTcpNoDelay(true);
            }
            o27.a aVarHandshake = this.a.e.handshake(this.e, cc0.c);
            synchronized (this.n) {
                this.e = aVarHandshake.a;
            }
            this.i = aVarHandshake.b;
            ga0 ga0VarM = ga0.m(vjeVar, this, 10000);
            ga0VarM.k(Okio.sink(this.e), this.e);
            a aVar = new a(ga0VarM.l(this.b.newWriter(Okio.buffer(ga0VarM), false)));
            synchronized (this.n) {
                try {
                    this.r = aVarHandshake.c;
                    zy4 zy4Var = new zy4(this, aVar);
                    this.s = zy4Var;
                    this.t = new qrb(this, zy4Var);
                    this.s.connectionPreface();
                    aoe aoeVar = new aoe();
                    akb.set(aoeVar, 7, this.a.h);
                    akb.set(aoeVar, 6, this.a.j);
                    this.s.settings(aoeVar);
                    int i = this.a.h;
                    if (i > 65535) {
                        this.s.windowUpdate(0, i - 65535);
                    }
                    this.s.flush();
                } catch (Throwable th) {
                    throw th;
                }
            }
            if (this.a.f != Long.MAX_VALUE) {
                e eVar = new e(this, null);
                ScheduledExecutorService scheduledExecutorService = this.h;
                b bVar = this.a;
                dd8 dd8Var = new dd8(eVar, scheduledExecutorService, bVar.f, bVar.g, true);
                this.j = dd8Var;
                dd8Var.onTransportStarted();
            }
            if (this.a.k != Long.MAX_VALUE) {
                vq9 vq9Var = new vq9(this.a.k);
                this.k = vq9Var;
                vq9Var.start(new Runnable() { // from class: tjb
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.a.shutdown();
                    }
                }, this.h);
            }
            if (this.a.n != Long.MAX_VALUE) {
                this.l = this.h.schedule(new x49(new Runnable() { // from class: ujb
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.a.lambda$startIo$1();
                    }
                }), (long) (((Math.random() * 0.2d) + 0.9d) * this.a.n), TimeUnit.NANOSECONDS);
            }
            this.g.execute(new c(this.b.newReader(Okio.buffer(Okio.source(this.e)), false)));
        } catch (IOException e2) {
            e = e2;
            synchronized (this.n) {
                try {
                    if (!this.q) {
                        B.log(Level.INFO, "Socket failed to handshake", e);
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            b07.closeQuietly(this.e);
            terminated();
        } catch (Error e3) {
            e = e3;
            synchronized (this.n) {
                if (!this.q) {
                    B.log(Level.INFO, "Socket failed to handshake", e);
                }
                b07.closeQuietly(this.e);
                terminated();
            }
        } catch (RuntimeException e4) {
            e = e4;
            synchronized (this.n) {
                if (!this.q) {
                    B.log(Level.INFO, "Socket failed to handshake", e);
                }
                b07.closeQuietly(this.e);
                terminated();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void terminated() {
        synchronized (this.n) {
            try {
                ScheduledFuture<?> scheduledFuture = this.z;
                if (scheduledFuture != null) {
                    scheduledFuture.cancel(false);
                    this.z = null;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        dd8 dd8Var = this.j;
        if (dd8Var != null) {
            dd8Var.onTransportTermination();
        }
        vq9 vq9Var = this.k;
        if (vq9Var != null) {
            vq9Var.onTransportTermination();
        }
        ScheduledFuture<?> scheduledFuture2 = this.l;
        if (scheduledFuture2 != null) {
            scheduledFuture2.cancel(false);
        }
        this.g = this.a.b.returnObject(this.g);
        this.h = this.a.c.returnObject(this.h);
        this.f.transportTerminated();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void triggerForcefulClose() {
        b07.closeQuietly(this.e);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void triggerGracefulSecondGoaway() {
        synchronized (this.n) {
            try {
                ScheduledFuture<?> scheduledFuture = this.y;
                if (scheduledFuture == null) {
                    return;
                }
                scheduledFuture.cancel(false);
                this.y = null;
                this.s.goAway(this.v, rw4.NO_ERROR, new byte[0]);
                this.w = this.v;
                if (this.u.isEmpty()) {
                    this.s.close();
                } else {
                    this.s.flush();
                }
                if (this.A != null) {
                    this.z = this.h.schedule(new sjb(this), this.A.longValue(), TimeUnit.NANOSECONDS);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void S(int i, boolean z) {
        synchronized (this.n) {
            try {
                this.u.remove(Integer.valueOf(i));
                if (this.u.isEmpty()) {
                    this.m.onTransportIdle();
                    vq9 vq9Var = this.k;
                    if (vq9Var != null) {
                        vq9Var.onTransportIdle();
                    }
                }
                if (this.p && this.u.isEmpty()) {
                    this.s.close();
                } else if (z) {
                    this.s.flush();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // qrb.d
    public qrb.c[] getActiveStreams() {
        qrb.c[] cVarArr;
        synchronized (this.n) {
            try {
                cVarArr = new qrb.c[this.u.size()];
                Iterator<f> it = this.u.values().iterator();
                int i = 0;
                while (it.hasNext()) {
                    cVarArr[i] = it.next().getOutboundFlowState();
                    i++;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return cVarArr;
    }

    @Override // defpackage.hz7
    public jy7 getLogId() {
        return this.d;
    }

    @Override // defpackage.ble
    public ScheduledExecutorService getScheduledExecutorService() {
        return this.h;
    }

    @Override // defpackage.ey7
    public lx8<kx7.l> getStats() {
        lx8<kx7.l> lx8VarImmediateFuture;
        synchronized (this.n) {
            lx8VarImmediateFuture = np6.immediateFuture(new kx7.l(this.c.getStats(), this.e.getLocalSocketAddress(), this.e.getRemoteSocketAddress(), k9h.b(this.e), this.r));
        }
        return lx8VarImmediateFuture;
    }

    @Override // zy4.a
    public void onException(Throwable th) {
        bqc.checkNotNull(th, "failureCause");
        abruptShutdown(rw4.INTERNAL_ERROR, "I/O failure", fhf.t.withCause(th), false);
    }

    @Override // defpackage.ble
    public void shutdown() {
        shutdown(null);
    }

    @Override // defpackage.ble
    public void shutdownNow(fhf fhfVar) {
        synchronized (this.n) {
            try {
                if (this.s != null) {
                    abruptShutdown(rw4.NO_ERROR, "", fhfVar, true);
                } else {
                    this.q = true;
                    b07.closeQuietly(this.e);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void start(dle dleVar) {
        this.f = (dle) bqc.checkNotNull(dleVar, ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
        final vje vjeVar = new vje(this.g);
        vjeVar.execute(new Runnable() { // from class: xjb
            @Override // java.lang.Runnable
            public final void run() {
                this.a.lambda$start$0(vjeVar);
            }
        });
    }

    private void shutdown(@i1b Long l) {
        synchronized (this.n) {
            try {
                if (!this.p && !this.o) {
                    this.p = true;
                    this.A = l;
                    if (this.s == null) {
                        this.q = true;
                        b07.closeQuietly(this.e);
                    } else {
                        this.y = this.h.schedule(new Runnable() { // from class: vjb
                            @Override // java.lang.Runnable
                            public final void run() {
                                this.a.triggerGracefulSecondGoaway();
                            }
                        }, D, TimeUnit.NANOSECONDS);
                        this.s.goAway(Integer.MAX_VALUE, rw4.NO_ERROR, new byte[0]);
                        this.s.ping(false, 0, C);
                        this.s.flush();
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
