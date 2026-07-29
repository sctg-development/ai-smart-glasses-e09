package okhttp3.mockwebserver;

import com.blankj.utilcode.util.f;
import defpackage.f85;
import defpackage.gga;
import defpackage.mb7;
import defpackage.rc4;
import defpackage.u8h;
import java.io.Closeable;
import java.io.IOException;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.ProtocolException;
import java.net.Proxy;
import java.net.ServerSocket;
import java.net.Socket;
import java.net.SocketException;
import java.security.SecureRandom;
import java.security.cert.CertificateException;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.net.ServerSocketFactory;
import javax.net.ssl.SSLContext;
import javax.net.ssl.SSLSocket;
import javax.net.ssl.SSLSocketFactory;
import javax.net.ssl.TrustManager;
import javax.net.ssl.X509TrustManager;
import okhttp3.Headers;
import okhttp3.HttpUrl;
import okhttp3.Protocol;
import okhttp3.Request;
import okhttp3.Response;
import okhttp3.internal.Internal;
import okhttp3.internal.NamedRunnable;
import okhttp3.internal.Util;
import okhttp3.internal.http.HttpMethod;
import okhttp3.internal.http2.ErrorCode;
import okhttp3.internal.http2.Header;
import okhttp3.internal.http2.Http2Connection;
import okhttp3.internal.http2.Http2Stream;
import okhttp3.internal.http2.Settings;
import okhttp3.internal.platform.Platform;
import okhttp3.internal.ws.RealWebSocket;
import okio.Buffer;
import okio.BufferedSink;
import okio.BufferedSource;
import okio.ByteString;
import okio.Okio;
import okio.Sink;
import okio.Timeout;

/* JADX INFO: loaded from: classes7.dex */
public final class MockWebServer extends f85 implements Closeable {
    private static final int CLIENT_AUTH_NONE = 0;
    private static final int CLIENT_AUTH_REQUESTED = 1;
    private static final int CLIENT_AUTH_REQUIRED = 2;
    private static final X509TrustManager UNTRUSTED_TRUST_MANAGER;
    private static final Logger logger;
    private ExecutorService executor;
    private InetSocketAddress inetSocketAddress;
    private ServerSocket serverSocket;
    private SSLSocketFactory sslSocketFactory;
    private boolean started;
    private boolean tunnelProxy;
    private final BlockingQueue<RecordedRequest> requestQueue = new LinkedBlockingQueue();
    private final Set<Socket> openClientSockets = Collections.newSetFromMap(new ConcurrentHashMap());
    private final Set<Http2Connection> openConnections = Collections.newSetFromMap(new ConcurrentHashMap());
    private final AtomicInteger requestCount = new AtomicInteger();
    private long bodyLimit = Long.MAX_VALUE;
    private ServerSocketFactory serverSocketFactory = ServerSocketFactory.getDefault();
    private int clientAuth = 0;
    private Dispatcher dispatcher = new QueueDispatcher();
    private int port = -1;
    private boolean protocolNegotiationEnabled = true;
    private List<Protocol> protocols = Util.immutableList(new Protocol[]{Protocol.HTTP_2, Protocol.HTTP_1_1});

    public class Http2SocketHandler extends Http2Connection.Listener {
        private final Protocol protocol;
        private final AtomicInteger sequenceNumber;
        private final Socket socket;

        private void pushPromises(Http2Stream http2Stream, List<PushPromise> list) throws IOException {
            for (PushPromise pushPromise : list) {
                ArrayList arrayList = new ArrayList();
                arrayList.add(new Header(Header.TARGET_AUTHORITY, MockWebServer.this.url(pushPromise.path()).host()));
                arrayList.add(new Header(Header.TARGET_METHOD, pushPromise.method()));
                arrayList.add(new Header(Header.TARGET_PATH, pushPromise.path()));
                Headers headers = pushPromise.headers();
                int size = headers.size();
                boolean z = false;
                for (int i = 0; i < size; i++) {
                    arrayList.add(new Header(headers.name(i), headers.value(i)));
                }
                MockWebServer.this.requestQueue.add(new RecordedRequest(pushPromise.method() + ' ' + pushPromise.path() + " HTTP/1.1", pushPromise.headers(), Collections.emptyList(), 0L, new Buffer(), this.sequenceNumber.getAndIncrement(), this.socket));
                if (pushPromise.response().getBody() != null) {
                    z = true;
                }
                writeResponse(http2Stream.getConnection().pushStream(http2Stream.getId(), arrayList, z), pushPromise.response());
            }
        }

        private RecordedRequest readRequest(Http2Stream http2Stream) throws IOException {
            List requestHeaders = http2Stream.getRequestHeaders();
            Headers.Builder builder = new Headers.Builder();
            int size = requestHeaders.size();
            String str = "<:method omitted>";
            String str2 = "<:path omitted>";
            boolean z = true;
            boolean z2 = true;
            for (int i = 0; i < size; i++) {
                ByteString byteString = ((Header) requestHeaders.get(i)).name;
                String strUtf8 = ((Header) requestHeaders.get(i)).value.utf8();
                if (byteString.equals(Header.TARGET_METHOD)) {
                    str = strUtf8;
                } else if (byteString.equals(Header.TARGET_PATH)) {
                    str2 = strUtf8;
                } else {
                    Protocol protocol = this.protocol;
                    if (protocol != Protocol.HTTP_2 && protocol != Protocol.H2_PRIOR_KNOWLEDGE) {
                        throw new IllegalStateException();
                    }
                    builder.add(byteString.utf8(), strUtf8);
                }
                if (byteString.utf8().equals("expect") && strUtf8.equalsIgnoreCase("100-continue")) {
                    z2 = false;
                }
            }
            Headers headersBuild = builder.build();
            MockResponse mockResponsePeek = MockWebServer.this.dispatcher.peek();
            if (z2 || mockResponsePeek.getSocketPolicy() != SocketPolicy.EXPECT_CONTINUE) {
                z = z2;
            } else {
                http2Stream.sendResponseHeaders(Collections.singletonList(new Header(Header.RESPONSE_STATUS, ByteString.encodeUtf8("100 Continue"))), true);
                http2Stream.getConnection().flush();
            }
            Buffer buffer = new Buffer();
            if (z) {
                String str3 = headersBuild.get("content-length");
                MockWebServer.this.throttledTransfer(mockResponsePeek, this.socket, Okio.buffer(http2Stream.getSource()), buffer, str3 != null ? Long.parseLong(str3) : Long.MAX_VALUE, true);
            }
            return new RecordedRequest(str + ' ' + str2 + " HTTP/1.1", headersBuild, Collections.emptyList(), buffer.size(), buffer, this.sequenceNumber.getAndIncrement(), this.socket);
        }

        private void writeResponse(Http2Stream http2Stream, MockResponse mockResponse) throws IOException {
            Settings settings = mockResponse.getSettings();
            if (settings != null) {
                http2Stream.getConnection().setSettings(settings);
            }
            if (mockResponse.getSocketPolicy() == SocketPolicy.NO_RESPONSE) {
                return;
            }
            ArrayList arrayList = new ArrayList();
            String[] strArrSplit = mockResponse.getStatus().split(f.z, 3);
            if (strArrSplit.length < 2) {
                throw new AssertionError("Unexpected status: " + mockResponse.getStatus());
            }
            boolean z = true;
            arrayList.add(new Header(Header.RESPONSE_STATUS, strArrSplit[1]));
            Headers headers = mockResponse.getHeaders();
            int size = headers.size();
            for (int i = 0; i < size; i++) {
                arrayList.add(new Header(headers.name(i), headers.value(i)));
            }
            MockWebServer mockWebServer = MockWebServer.this;
            TimeUnit timeUnit = TimeUnit.MILLISECONDS;
            mockWebServer.sleepIfDelayed(mockResponse.getHeadersDelay(timeUnit));
            Buffer body = mockResponse.getBody();
            if (body == null && mockResponse.getPushPromises().isEmpty()) {
                z = false;
            }
            http2Stream.sendResponseHeaders(arrayList, z);
            pushPromises(http2Stream, mockResponse.getPushPromises());
            if (body == null) {
                if (z) {
                    http2Stream.close(ErrorCode.NO_ERROR);
                }
            } else {
                BufferedSink bufferedSinkBuffer = Okio.buffer(http2Stream.getSink());
                MockWebServer.this.sleepIfDelayed(mockResponse.getBodyDelay(timeUnit));
                MockWebServer.this.throttledTransfer(mockResponse, this.socket, body, bufferedSinkBuffer, body.size(), false);
                bufferedSinkBuffer.close();
            }
        }

        @Override // okhttp3.internal.http2.Http2Connection.Listener
        public void onStream(Http2Stream http2Stream) throws IOException {
            MockResponse mockResponsePeek = MockWebServer.this.dispatcher.peek();
            if (mockResponsePeek.getSocketPolicy() == SocketPolicy.RESET_STREAM_AT_START) {
                try {
                    MockWebServer.this.dispatchBookkeepingRequest(this.sequenceNumber.getAndIncrement(), this.socket);
                    http2Stream.close(ErrorCode.fromHttp2(mockResponsePeek.getHttp2ErrorCode()));
                    return;
                } catch (InterruptedException e) {
                    throw new AssertionError(e);
                }
            }
            RecordedRequest request = readRequest(http2Stream);
            MockWebServer.this.requestCount.incrementAndGet();
            MockWebServer.this.requestQueue.add(request);
            try {
                MockResponse mockResponseDispatch = MockWebServer.this.dispatcher.dispatch(request);
                if (mockResponseDispatch.getSocketPolicy() == SocketPolicy.DISCONNECT_AFTER_REQUEST) {
                    this.socket.close();
                    return;
                }
                writeResponse(http2Stream, mockResponseDispatch);
                if (MockWebServer.logger.isLoggable(Level.INFO)) {
                    MockWebServer.logger.info(MockWebServer.this + " received request: " + request + " and responded: " + mockResponseDispatch + " protocol is " + this.protocol.toString());
                }
                if (mockResponseDispatch.getSocketPolicy() == SocketPolicy.DISCONNECT_AT_END) {
                    http2Stream.getConnection().shutdown(ErrorCode.NO_ERROR);
                }
            } catch (InterruptedException e2) {
                throw new AssertionError(e2);
            }
        }

        private Http2SocketHandler(Socket socket, Protocol protocol) {
            this.sequenceNumber = new AtomicInteger();
            this.socket = socket;
            this.protocol = protocol;
        }
    }

    public static class TruncatingBuffer implements Sink {
        private final Buffer buffer = new Buffer();
        private long receivedByteCount;
        private long remainingByteCount;

        public TruncatingBuffer(long j) {
            this.remainingByteCount = j;
        }

        @Override // okio.Sink, java.io.Closeable, java.lang.AutoCloseable
        public void close() throws IOException {
        }

        @Override // okio.Sink, java.io.Flushable
        public void flush() throws IOException {
        }

        @Override // okio.Sink
        public Timeout timeout() {
            return Timeout.NONE;
        }

        @Override // okio.Sink
        public void write(Buffer buffer, long j) throws IOException {
            long jMin = Math.min(this.remainingByteCount, j);
            if (jMin > 0) {
                buffer.read(this.buffer, jMin);
            }
            long j2 = j - jMin;
            if (j2 > 0) {
                buffer.skip(j2);
            }
            this.remainingByteCount -= jMin;
            this.receivedByteCount += j;
        }
    }

    static {
        Internal.initializeInstanceForTests();
        UNTRUSTED_TRUST_MANAGER = new X509TrustManager() { // from class: okhttp3.mockwebserver.MockWebServer.1
            @Override // javax.net.ssl.X509TrustManager
            public void checkClientTrusted(X509Certificate[] x509CertificateArr, String str) throws CertificateException {
                throw new CertificateException();
            }

            @Override // javax.net.ssl.X509TrustManager
            public void checkServerTrusted(X509Certificate[] x509CertificateArr, String str) {
                throw new AssertionError();
            }

            @Override // javax.net.ssl.X509TrustManager
            public X509Certificate[] getAcceptedIssuers() {
                throw new AssertionError();
            }
        };
        logger = Logger.getLogger(MockWebServer.class.getName());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void dispatchBookkeepingRequest(int i, Socket socket) throws InterruptedException {
        RecordedRequest recordedRequest = new RecordedRequest(null, null, null, -1L, null, i, socket);
        this.requestCount.incrementAndGet();
        this.requestQueue.add(recordedRequest);
        this.dispatcher.dispatch(recordedRequest);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void handleWebSocketUpgrade(Socket socket, BufferedSource bufferedSource, BufferedSink bufferedSink, RecordedRequest recordedRequest, MockResponse mockResponse) throws IOException {
        recordedRequest.getHeader("Sec-WebSocket-Key");
        gga.a();
        mockResponse.setHeader("Sec-WebSocket-Accept", null);
        writeHttpResponse(socket, bufferedSink, mockResponse);
        String str = recordedRequest.getTlsVersion() != null ? "https" : "http";
        String header = recordedRequest.getHeader(mb7.w);
        Request requestBuild = new Request.Builder().url(str + "://" + header + rc4.b).headers(recordedRequest.getHeaders()).build();
        Response responseBuild = new Response.Builder().code(Integer.parseInt(mockResponse.getStatus().split(f.z)[1])).message(mockResponse.getStatus().split(f.z, 3)[2]).headers(mockResponse.getHeaders()).request(requestBuild).protocol(Protocol.HTTP_1_1).build();
        final CountDownLatch countDownLatch = new CountDownLatch(1);
        RealWebSocket.Streams streams = new RealWebSocket.Streams(false, bufferedSource, bufferedSink) { // from class: okhttp3.mockwebserver.MockWebServer.4
            @Override // java.io.Closeable, java.lang.AutoCloseable
            public void close() {
                countDownLatch.countDown();
            }
        };
        RealWebSocket realWebSocket = new RealWebSocket(requestBuild, mockResponse.getWebSocketListener(), new SecureRandom(), 0L);
        mockResponse.getWebSocketListener().onOpen(realWebSocket, responseBuild);
        realWebSocket.initReaderAndWriter("MockWebServer WebSocket " + recordedRequest.getPath(), streams);
        try {
            try {
                realWebSocket.loopReader();
                try {
                    countDownLatch.await();
                } catch (InterruptedException e) {
                    throw new AssertionError(e);
                }
            } catch (IOException e2) {
                realWebSocket.failWebSocket(e2, null);
            }
            Util.closeQuietly(bufferedSource);
        } catch (Throwable th) {
            Util.closeQuietly(bufferedSource);
            throw th;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void processHandshakeFailure(Socket socket) throws Exception {
        SSLContext sSLContext = SSLContext.getInstance("TLS");
        sSLContext.init(null, new TrustManager[]{UNTRUSTED_TRUST_MANAGER}, new SecureRandom());
        SSLSocket sSLSocket = (SSLSocket) sSLContext.getSocketFactory().createSocket(socket, socket.getInetAddress().getHostAddress(), socket.getPort(), true);
        try {
            sSLSocket.startHandshake();
            throw new AssertionError();
        } catch (IOException unused) {
            sSLSocket.close();
        }
    }

    private void readEmptyLine(BufferedSource bufferedSource) throws IOException {
        String utf8LineStrict = bufferedSource.readUtf8LineStrict();
        if (utf8LineStrict.length() == 0) {
            return;
        }
        throw new IllegalStateException("Expected empty but was: " + utf8LineStrict);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public RecordedRequest readRequest(Socket socket, BufferedSource bufferedSource, BufferedSink bufferedSink, int i) throws IOException {
        boolean z;
        try {
            String utf8LineStrict = bufferedSource.readUtf8LineStrict();
            if (utf8LineStrict.length() == 0) {
                return null;
            }
            Headers.Builder builder = new Headers.Builder();
            long j = -1;
            boolean z2 = false;
            boolean z3 = false;
            while (true) {
                String utf8LineStrict2 = bufferedSource.readUtf8LineStrict();
                if (utf8LineStrict2.length() == 0) {
                    break;
                }
                Internal.instance.addLenient(builder, utf8LineStrict2);
                String lowerCase = utf8LineStrict2.toLowerCase(Locale.US);
                if (j == -1 && lowerCase.startsWith("content-length:")) {
                    j = Long.parseLong(utf8LineStrict2.substring(15).trim());
                }
                if (lowerCase.startsWith("transfer-encoding:") && lowerCase.substring(18).trim().equals(u8h.k)) {
                    z3 = true;
                }
                if (lowerCase.startsWith("expect:") && lowerCase.substring(7).trim().equalsIgnoreCase("100-continue")) {
                    z2 = true;
                }
            }
            SocketPolicy socketPolicy = this.dispatcher.peek().getSocketPolicy();
            if ((z2 && socketPolicy == SocketPolicy.EXPECT_CONTINUE) || socketPolicy == SocketPolicy.CONTINUE_ALWAYS) {
                bufferedSink.writeUtf8("HTTP/1.1 100 Continue\r\n");
                bufferedSink.writeUtf8("Content-Length: 0\r\n");
                bufferedSink.writeUtf8("\r\n");
                bufferedSink.flush();
            }
            TruncatingBuffer truncatingBuffer = new TruncatingBuffer(this.bodyLimit);
            ArrayList arrayList = new ArrayList();
            MockResponse mockResponsePeek = this.dispatcher.peek();
            if (j != -1) {
                z = j > 0;
                throttledTransfer(mockResponsePeek, socket, bufferedSource, Okio.buffer(truncatingBuffer), j, true);
            } else if (z3) {
                while (true) {
                    int i2 = Integer.parseInt(bufferedSource.readUtf8LineStrict().trim(), 16);
                    if (i2 == 0) {
                        break;
                    }
                    arrayList.add(Integer.valueOf(i2));
                    throttledTransfer(mockResponsePeek, socket, bufferedSource, Okio.buffer(truncatingBuffer), i2, true);
                    readEmptyLine(bufferedSource);
                }
                readEmptyLine(bufferedSource);
                z = true;
            } else {
                z = false;
            }
            String strSubstring = utf8LineStrict.substring(0, utf8LineStrict.indexOf(32));
            if (!z || HttpMethod.permitsRequestBody(strSubstring)) {
                return new RecordedRequest(utf8LineStrict, builder.build(), arrayList, truncatingBuffer.receivedByteCount, truncatingBuffer.buffer, i, socket);
            }
            throw new IllegalArgumentException("Request must not have a body: " + utf8LineStrict);
        } catch (IOException unused) {
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void serveConnection(final Socket socket) {
        this.executor.execute(new NamedRunnable("MockWebServer %s", new Object[]{socket.getRemoteSocketAddress()}) { // from class: okhttp3.mockwebserver.MockWebServer.3
            int sequenceNumber = 0;

            private void createTunnel() throws InterruptedException, IOException {
                SocketPolicy socketPolicy;
                BufferedSource bufferedSourceBuffer = Okio.buffer(Okio.source(socket));
                BufferedSink bufferedSinkBuffer = Okio.buffer(Okio.sink(socket));
                do {
                    socketPolicy = MockWebServer.this.dispatcher.peek().getSocketPolicy();
                    if (!processOneRequest(socket, bufferedSourceBuffer, bufferedSinkBuffer)) {
                        throw new IllegalStateException("Tunnel without any CONNECT!");
                    }
                } while (socketPolicy != SocketPolicy.UPGRADE_TO_SSL_AT_END);
            }

            private boolean processOneRequest(Socket socket2, BufferedSource bufferedSource, BufferedSink bufferedSink) throws InterruptedException, IOException {
                boolean z;
                RecordedRequest request = MockWebServer.this.readRequest(socket2, bufferedSource, bufferedSink, this.sequenceNumber);
                if (request == null) {
                    return false;
                }
                MockWebServer.this.requestCount.incrementAndGet();
                MockWebServer.this.requestQueue.add(request);
                MockResponse mockResponseDispatch = MockWebServer.this.dispatcher.dispatch(request);
                if (mockResponseDispatch.getSocketPolicy() == SocketPolicy.DISCONNECT_AFTER_REQUEST) {
                    socket2.close();
                    return false;
                }
                if (mockResponseDispatch.getSocketPolicy() == SocketPolicy.NO_RESPONSE) {
                    if (bufferedSource.exhausted()) {
                        return false;
                    }
                    throw new ProtocolException("unexpected data");
                }
                boolean z2 = "Upgrade".equalsIgnoreCase(request.getHeader("Connection")) && "websocket".equalsIgnoreCase(request.getHeader("Upgrade"));
                boolean z3 = mockResponseDispatch.getWebSocketListener() != null;
                if (z2 && z3) {
                    MockWebServer.this.handleWebSocketUpgrade(socket2, bufferedSource, bufferedSink, request, mockResponseDispatch);
                    z = false;
                } else {
                    MockWebServer.this.writeHttpResponse(socket2, bufferedSink, mockResponseDispatch);
                    z = true;
                }
                if (MockWebServer.logger.isLoggable(Level.INFO)) {
                    MockWebServer.logger.info(MockWebServer.this + " received request: " + request + " and responded: " + mockResponseDispatch);
                }
                if (mockResponseDispatch.getSocketPolicy() == SocketPolicy.DISCONNECT_AT_END) {
                    socket2.close();
                    return false;
                }
                if (mockResponseDispatch.getSocketPolicy() == SocketPolicy.SHUTDOWN_INPUT_AT_END) {
                    socket2.shutdownInput();
                } else if (mockResponseDispatch.getSocketPolicy() == SocketPolicy.SHUTDOWN_OUTPUT_AT_END) {
                    socket2.shutdownOutput();
                }
                this.sequenceNumber++;
                return z;
            }

            public void execute() {
                try {
                    processConnection();
                } catch (IOException e) {
                    MockWebServer.logger.info(MockWebServer.this + " connection from " + socket.getInetAddress() + " failed: " + e);
                } catch (Exception e2) {
                    MockWebServer.logger.log(Level.SEVERE, MockWebServer.this + " connection from " + socket.getInetAddress() + " crashed", (Throwable) e2);
                }
            }

            public void processConnection() throws Exception {
                Protocol protocol;
                Socket socketCreateSocket;
                String selectedProtocol;
                SocketPolicy socketPolicy = MockWebServer.this.dispatcher.peek().getSocketPolicy();
                Protocol protocol2 = Protocol.HTTP_1_1;
                if (MockWebServer.this.sslSocketFactory != null) {
                    if (MockWebServer.this.tunnelProxy) {
                        createTunnel();
                    }
                    if (socketPolicy == SocketPolicy.FAIL_HANDSHAKE) {
                        MockWebServer.this.dispatchBookkeepingRequest(this.sequenceNumber, socket);
                        MockWebServer.this.processHandshakeFailure(socket);
                        return;
                    }
                    SSLSocketFactory sSLSocketFactory = MockWebServer.this.sslSocketFactory;
                    Socket socket2 = socket;
                    socketCreateSocket = sSLSocketFactory.createSocket(socket2, socket2.getInetAddress().getHostAddress(), socket.getPort(), true);
                    SSLSocket sSLSocket = (SSLSocket) socketCreateSocket;
                    sSLSocket.setUseClientMode(false);
                    if (MockWebServer.this.clientAuth == 2) {
                        sSLSocket.setNeedClientAuth(true);
                    } else if (MockWebServer.this.clientAuth == 1) {
                        sSLSocket.setWantClientAuth(true);
                    }
                    MockWebServer.this.openClientSockets.add(socketCreateSocket);
                    if (MockWebServer.this.protocolNegotiationEnabled) {
                        Platform.get().configureTlsExtensions(sSLSocket, null, MockWebServer.this.protocols);
                    }
                    sSLSocket.startHandshake();
                    protocol = (!MockWebServer.this.protocolNegotiationEnabled || (selectedProtocol = Platform.get().getSelectedProtocol(sSLSocket)) == null) ? protocol2 : Protocol.get(selectedProtocol);
                    MockWebServer.this.openClientSockets.remove(socket);
                } else {
                    List list = MockWebServer.this.protocols;
                    protocol = Protocol.H2_PRIOR_KNOWLEDGE;
                    if (list.contains(protocol)) {
                        socketCreateSocket = socket;
                    } else {
                        socketCreateSocket = socket;
                        protocol = protocol2;
                    }
                }
                if (socketPolicy == SocketPolicy.STALL_SOCKET_AT_START) {
                    return;
                }
                if (protocol == Protocol.HTTP_2 || protocol == Protocol.H2_PRIOR_KNOWLEDGE) {
                    Http2Connection http2ConnectionBuild = new Http2Connection.Builder(false).socket(socketCreateSocket).listener(new Http2SocketHandler(socketCreateSocket, protocol)).build();
                    http2ConnectionBuild.start();
                    MockWebServer.this.openConnections.add(http2ConnectionBuild);
                    MockWebServer.this.openClientSockets.remove(socketCreateSocket);
                    return;
                }
                if (protocol != protocol2) {
                    throw new AssertionError();
                }
                while (processOneRequest(socketCreateSocket, Okio.buffer(Okio.source(socketCreateSocket)), Okio.buffer(Okio.sink(socketCreateSocket)))) {
                }
                if (this.sequenceNumber == 0) {
                    MockWebServer.logger.warning(MockWebServer.this + " connection from " + socket.getInetAddress() + " didn't make a request");
                }
                socketCreateSocket.close();
                MockWebServer.this.openClientSockets.remove(socketCreateSocket);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void sleepIfDelayed(long j) {
        if (j != 0) {
            try {
                Thread.sleep(j);
            } catch (InterruptedException e) {
                throw new AssertionError(e);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void throttledTransfer(MockResponse mockResponse, Socket socket, BufferedSource bufferedSource, BufferedSink bufferedSink, long j, boolean z) throws IOException {
        long j2 = 0;
        if (j == 0) {
            return;
        }
        Buffer buffer = new Buffer();
        long throttleBytesPerPeriod = mockResponse.getThrottleBytesPerPeriod();
        long throttlePeriod = mockResponse.getThrottlePeriod(TimeUnit.MILLISECONDS);
        long j3 = j / 2;
        boolean z2 = true;
        if (!z ? mockResponse.getSocketPolicy() != SocketPolicy.DISCONNECT_DURING_RESPONSE_BODY : mockResponse.getSocketPolicy() != SocketPolicy.DISCONNECT_DURING_REQUEST_BODY) {
            z2 = false;
        }
        long j4 = j;
        while (!socket.isClosed()) {
            int i = 0;
            while (true) {
                long j5 = i;
                if (j5 < throttleBytesPerPeriod) {
                    long jMin = Math.min(j4, throttleBytesPerPeriod - j5);
                    long j6 = throttleBytesPerPeriod;
                    if (z2) {
                        jMin = Math.min(jMin, j4 - j3);
                    }
                    long j7 = bufferedSource.read(buffer, jMin);
                    if (j7 == -1) {
                        return;
                    }
                    bufferedSink.write(buffer, j7);
                    bufferedSink.flush();
                    i = (int) (j5 + j7);
                    j4 -= j7;
                    if (z2 && j4 == j3) {
                        socket.close();
                        return;
                    }
                    j2 = 0;
                    if (j4 == 0) {
                        return;
                    } else {
                        throttleBytesPerPeriod = j6;
                    }
                }
            }
            long j8 = throttleBytesPerPeriod;
            if (throttlePeriod != j2) {
                try {
                    Thread.sleep(throttlePeriod);
                } catch (InterruptedException e) {
                    throw new AssertionError(e);
                }
            }
            throttleBytesPerPeriod = j8;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void writeHttpResponse(Socket socket, BufferedSink bufferedSink, MockResponse mockResponse) throws IOException {
        sleepIfDelayed(mockResponse.getHeadersDelay(TimeUnit.MILLISECONDS));
        bufferedSink.writeUtf8(mockResponse.getStatus());
        bufferedSink.writeUtf8("\r\n");
        Headers headers = mockResponse.getHeaders();
        int size = headers.size();
        for (int i = 0; i < size; i++) {
            bufferedSink.writeUtf8(headers.name(i));
            bufferedSink.writeUtf8(": ");
            bufferedSink.writeUtf8(headers.value(i));
            bufferedSink.writeUtf8("\r\n");
        }
        bufferedSink.writeUtf8("\r\n");
        bufferedSink.flush();
        Buffer body = mockResponse.getBody();
        if (body == null) {
            return;
        }
        sleepIfDelayed(mockResponse.getBodyDelay(TimeUnit.MILLISECONDS));
        throttledTransfer(mockResponse, socket, body, bufferedSink, body.size(), false);
    }

    @Override // defpackage.f85
    public synchronized void after() {
        try {
            shutdown();
        } catch (IOException e) {
            logger.log(Level.WARNING, "MockWebServer shutdown failed", (Throwable) e);
        }
    }

    @Override // defpackage.f85
    public synchronized void before() {
        if (this.started) {
            return;
        }
        try {
            start();
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        shutdown();
    }

    public void enqueue(MockResponse mockResponse) {
        ((QueueDispatcher) this.dispatcher).enqueueResponse(mockResponse.clone());
    }

    public String getHostName() {
        before();
        return this.inetSocketAddress.getAddress().getCanonicalHostName();
    }

    public int getPort() {
        before();
        return this.port;
    }

    public int getRequestCount() {
        return this.requestCount.get();
    }

    public void noClientAuth() {
        this.clientAuth = 0;
    }

    public List<Protocol> protocols() {
        return this.protocols;
    }

    public void requestClientAuth() {
        this.clientAuth = 1;
    }

    public void requireClientAuth() {
        this.clientAuth = 2;
    }

    public void setBodyLimit(long j) {
        this.bodyLimit = j;
    }

    public void setDispatcher(Dispatcher dispatcher) {
        dispatcher.getClass();
        this.dispatcher = dispatcher;
    }

    public void setProtocolNegotiationEnabled(boolean z) {
        this.protocolNegotiationEnabled = z;
    }

    public void setProtocols(List<Protocol> list) {
        List<Protocol> listImmutableList = Util.immutableList(list);
        Protocol protocol = Protocol.H2_PRIOR_KNOWLEDGE;
        if (listImmutableList.contains(protocol) && listImmutableList.size() > 1) {
            throw new IllegalArgumentException("protocols containing h2_prior_knowledge cannot use other protocols: " + listImmutableList);
        }
        if (listImmutableList.contains(protocol) || listImmutableList.contains(Protocol.HTTP_1_1)) {
            if (listImmutableList.contains(null)) {
                throw new IllegalArgumentException("protocols must not contain null");
            }
            this.protocols = listImmutableList;
        } else {
            throw new IllegalArgumentException("protocols doesn't contain http/1.1: " + listImmutableList);
        }
    }

    public void setServerSocketFactory(ServerSocketFactory serverSocketFactory) {
        if (this.executor != null) {
            throw new IllegalStateException("setServerSocketFactory() must be called before start()");
        }
        this.serverSocketFactory = serverSocketFactory;
    }

    public synchronized void shutdown() throws IOException {
        if (this.started) {
            ServerSocket serverSocket = this.serverSocket;
            if (serverSocket == null) {
                throw new IllegalStateException("shutdown() before start()");
            }
            serverSocket.close();
            try {
                if (this.executor.awaitTermination(5L, TimeUnit.SECONDS)) {
                } else {
                    throw new IOException("Gave up waiting for executor to shut down");
                }
            } catch (InterruptedException unused) {
                throw new AssertionError();
            }
        }
    }

    public void start() throws IOException {
        start(0);
    }

    public RecordedRequest takeRequest() throws InterruptedException {
        return this.requestQueue.take();
    }

    public Proxy toProxyAddress() {
        before();
        return new Proxy(Proxy.Type.HTTP, new InetSocketAddress(this.inetSocketAddress.getAddress().getCanonicalHostName(), getPort()));
    }

    public String toString() {
        return "MockWebServer[" + this.port + "]";
    }

    public HttpUrl url(String str) {
        return new HttpUrl.Builder().scheme(this.sslSocketFactory != null ? "https" : "http").host(getHostName()).port(getPort()).build().resolve(str);
    }

    public void useHttps(SSLSocketFactory sSLSocketFactory, boolean z) {
        this.sslSocketFactory = sSLSocketFactory;
        this.tunnelProxy = z;
    }

    public void start(int i) throws IOException {
        start(InetAddress.getByName("localhost"), i);
    }

    public RecordedRequest takeRequest(long j, TimeUnit timeUnit) throws InterruptedException {
        return this.requestQueue.poll(j, timeUnit);
    }

    public void start(InetAddress inetAddress, int i) throws IOException {
        start(new InetSocketAddress(inetAddress, i));
    }

    private synchronized void start(InetSocketAddress inetSocketAddress) throws IOException {
        if (!this.started) {
            boolean z = true;
            this.started = true;
            this.executor = Executors.newCachedThreadPool(Util.threadFactory("MockWebServer", false));
            this.inetSocketAddress = inetSocketAddress;
            ServerSocket serverSocketCreateServerSocket = this.serverSocketFactory.createServerSocket();
            this.serverSocket = serverSocketCreateServerSocket;
            if (inetSocketAddress.getPort() == 0) {
                z = false;
            }
            serverSocketCreateServerSocket.setReuseAddress(z);
            this.serverSocket.bind(inetSocketAddress, 50);
            this.port = this.serverSocket.getLocalPort();
            this.executor.execute(new NamedRunnable("MockWebServer %s", Integer.valueOf(this.port)) { // from class: okhttp3.mockwebserver.MockWebServer.2
                private void acceptConnections() throws Exception {
                    while (true) {
                        try {
                            Socket socketAccept = MockWebServer.this.serverSocket.accept();
                            if (MockWebServer.this.dispatcher.peek().getSocketPolicy() == SocketPolicy.DISCONNECT_AT_START) {
                                MockWebServer.this.dispatchBookkeepingRequest(0, socketAccept);
                                socketAccept.close();
                            } else {
                                MockWebServer.this.openClientSockets.add(socketAccept);
                                MockWebServer.this.serveConnection(socketAccept);
                            }
                        } catch (SocketException e) {
                            MockWebServer.logger.info(MockWebServer.this + " done accepting connections: " + e.getMessage());
                            return;
                        }
                    }
                }

                public void execute() {
                    try {
                        MockWebServer.logger.info(MockWebServer.this + " starting to accept connections");
                        acceptConnections();
                    } catch (Throwable th) {
                        MockWebServer.logger.log(Level.WARNING, MockWebServer.this + " failed unexpectedly", th);
                    }
                    Util.closeQuietly(MockWebServer.this.serverSocket);
                    Iterator it = MockWebServer.this.openClientSockets.iterator();
                    while (it.hasNext()) {
                        Util.closeQuietly((Socket) it.next());
                        it.remove();
                    }
                    Iterator it2 = MockWebServer.this.openConnections.iterator();
                    while (it2.hasNext()) {
                        Util.closeQuietly((Closeable) it2.next());
                        it2.remove();
                    }
                    MockWebServer.this.dispatcher.shutdown();
                    MockWebServer.this.executor.shutdown();
                }
            });
        } else {
            throw new IllegalStateException("start() already called");
        }
    }
}
