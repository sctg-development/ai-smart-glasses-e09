package defpackage;

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.lang.reflect.InvocationTargetException;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.Proxy;
import java.net.Socket;
import java.net.URI;
import java.net.UnknownHostException;
import java.nio.ByteBuffer;
import java.util.Collection;
import java.util.Collections;
import java.util.Map;
import java.util.TreeMap;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import javax.net.SocketFactory;
import javax.net.ssl.SSLContext;
import javax.net.ssl.SSLException;
import javax.net.ssl.SSLParameters;
import javax.net.ssl.SSLSession;
import javax.net.ssl.SSLSocket;

/* JADX INFO: loaded from: classes7.dex */
public abstract class lph extends s5 implements Runnable, jph {
    private CountDownLatch closeLatch;
    private CountDownLatch connectLatch;
    private Thread connectReadThread;
    private int connectTimeout;
    private ja4 dnsResolver;
    private eg4 draft;
    private nph engine;
    private Map<String, String> headers;
    private OutputStream ostream;
    private Proxy proxy;
    private Socket socket;
    private SocketFactory socketFactory;
    protected URI uri;
    private Thread writeThread;

    public class a implements ja4 {
        public a() {
        }

        @Override // defpackage.ja4
        public InetAddress resolve(URI uri) throws UnknownHostException {
            return InetAddress.getByName(uri.getHost());
        }
    }

    public class b implements Runnable {
        public final lph a;

        public b(lph lphVar) {
            this.a = lphVar;
        }

        private void closeSocket() {
            try {
                if (lph.this.socket != null) {
                    lph.this.socket.close();
                }
            } catch (IOException e) {
                lph.this.onWebsocketError(this.a, e);
            }
        }

        private void runWriteData() throws IOException {
            while (!Thread.interrupted()) {
                try {
                    ByteBuffer byteBufferTake = lph.this.engine.b.take();
                    lph.this.ostream.write(byteBufferTake.array(), 0, byteBufferTake.limit());
                    lph.this.ostream.flush();
                } catch (InterruptedException unused) {
                    for (ByteBuffer byteBuffer : lph.this.engine.b) {
                        lph.this.ostream.write(byteBuffer.array(), 0, byteBuffer.limit());
                        lph.this.ostream.flush();
                    }
                    Thread.currentThread().interrupt();
                    return;
                }
            }
        }

        @Override // java.lang.Runnable
        public void run() {
            Thread.currentThread().setName("WebSocketWriteThread-" + Thread.currentThread().getId());
            try {
                try {
                    runWriteData();
                } catch (IOException e) {
                    lph.this.handleIOException(e);
                }
            } finally {
                closeSocket();
                lph.this.writeThread = null;
            }
        }
    }

    public lph(URI uri) {
        this(uri, new fg4());
    }

    private int getPort() {
        int port = this.uri.getPort();
        if (port != -1) {
            return port;
        }
        String scheme = this.uri.getScheme();
        if ("wss".equals(scheme)) {
            return 443;
        }
        if ("ws".equals(scheme)) {
            return 80;
        }
        throw new IllegalArgumentException("unknown scheme: " + scheme);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void handleIOException(IOException iOException) {
        if (iOException instanceof SSLException) {
            onError(iOException);
        }
        this.engine.eot();
    }

    private void reset() {
        Thread threadCurrentThread = Thread.currentThread();
        if (threadCurrentThread == this.writeThread || threadCurrentThread == this.connectReadThread) {
            throw new IllegalStateException("You cannot initialize a reconnect out of the websocket thread. Use reconnect in another thread to insure a successful cleanup.");
        }
        try {
            closeBlocking();
            Thread thread = this.writeThread;
            if (thread != null) {
                thread.interrupt();
                this.writeThread = null;
            }
            Thread thread2 = this.connectReadThread;
            if (thread2 != null) {
                thread2.interrupt();
                this.connectReadThread = null;
            }
            this.draft.reset();
            Socket socket = this.socket;
            if (socket != null) {
                socket.close();
                this.socket = null;
            }
            this.connectLatch = new CountDownLatch(1);
            this.closeLatch = new CountDownLatch(1);
            this.engine = new nph(this, this.draft);
        } catch (Exception e) {
            onError(e);
            this.engine.closeConnection(1006, e.getMessage());
        }
    }

    private void sendHandshake() throws f18 {
        String rawPath = this.uri.getRawPath();
        String rawQuery = this.uri.getRawQuery();
        if (rawPath == null || rawPath.length() == 0) {
            rawPath = rc4.b;
        }
        if (rawQuery != null) {
            rawPath = rawPath + '?' + rawQuery;
        }
        int port = getPort();
        StringBuilder sb = new StringBuilder();
        sb.append(this.uri.getHost());
        sb.append((port == 80 || port == 443) ? "" : j9h.c + port);
        String string = sb.toString();
        j27 j27Var = new j27();
        j27Var.setResourceDescriptor(rawPath);
        j27Var.put(mb7.w, string);
        Map<String, String> map = this.headers;
        if (map != null) {
            for (Map.Entry<String, String> entry : map.entrySet()) {
                j27Var.put(entry.getKey(), entry.getValue());
            }
        }
        this.engine.startHandshake(j27Var);
    }

    public void addHeader(String str, String str2) {
        if (this.headers == null) {
            this.headers = new TreeMap(String.CASE_INSENSITIVE_ORDER);
        }
        this.headers.put(str, str2);
    }

    public void clearHeaders() {
        this.headers = null;
    }

    @Override // defpackage.jph
    public void close() {
        if (this.writeThread != null) {
            this.engine.close(1000);
        }
    }

    public void closeBlocking() throws InterruptedException {
        close();
        this.closeLatch.await();
    }

    @Override // defpackage.jph
    public void closeConnection(int i, String str) {
        this.engine.closeConnection(i, str);
    }

    public void connect() {
        if (this.connectReadThread != null) {
            throw new IllegalStateException("WebSocketClient objects are not reuseable");
        }
        Thread thread = new Thread(this);
        this.connectReadThread = thread;
        thread.setName("WebSocketConnectReadThread-" + this.connectReadThread.getId());
        this.connectReadThread.start();
    }

    public boolean connectBlocking() throws InterruptedException {
        connect();
        this.connectLatch.await();
        return this.engine.isOpen();
    }

    @Override // defpackage.jph
    public <T> T getAttachment() {
        return (T) this.engine.getAttachment();
    }

    public jph getConnection() {
        return this.engine;
    }

    @Override // defpackage.s5
    public Collection<jph> getConnections() {
        return Collections.singletonList(this.engine);
    }

    @Override // defpackage.jph
    public eg4 getDraft() {
        return this.draft;
    }

    @Override // defpackage.oph
    public InetSocketAddress getLocalSocketAddress(jph jphVar) {
        Socket socket = this.socket;
        if (socket != null) {
            return (InetSocketAddress) socket.getLocalSocketAddress();
        }
        return null;
    }

    @Override // defpackage.jph
    public l9d getReadyState() {
        return this.engine.getReadyState();
    }

    @Override // defpackage.oph
    public InetSocketAddress getRemoteSocketAddress(jph jphVar) {
        Socket socket = this.socket;
        if (socket != null) {
            return (InetSocketAddress) socket.getRemoteSocketAddress();
        }
        return null;
    }

    @Override // defpackage.jph
    public String getResourceDescriptor() {
        return this.uri.getPath();
    }

    @Override // defpackage.jph
    public SSLSession getSSLSession() {
        return this.engine.getSSLSession();
    }

    public Socket getSocket() {
        return this.socket;
    }

    public URI getURI() {
        return this.uri;
    }

    @Override // defpackage.jph
    public boolean hasBufferedData() {
        return this.engine.hasBufferedData();
    }

    @Override // defpackage.jph
    public boolean hasSSLSupport() {
        return this.engine.hasSSLSupport();
    }

    @Override // defpackage.jph
    public boolean isClosed() {
        return this.engine.isClosed();
    }

    @Override // defpackage.jph
    public boolean isClosing() {
        return this.engine.isClosing();
    }

    @Override // defpackage.jph
    public boolean isFlushAndClose() {
        return this.engine.isFlushAndClose();
    }

    @Override // defpackage.jph
    public boolean isOpen() {
        return this.engine.isOpen();
    }

    public abstract void onClose(int i, String str, boolean z);

    public void onCloseInitiated(int i, String str) {
    }

    public void onClosing(int i, String str, boolean z) {
    }

    public abstract void onError(Exception exc);

    public abstract void onMessage(String str);

    public void onMessage(ByteBuffer byteBuffer) {
    }

    public abstract void onOpen(hke hkeVar);

    public void onSetSSLParameters(SSLParameters sSLParameters) {
        sSLParameters.setEndpointIdentificationAlgorithm("HTTPS");
    }

    @Override // defpackage.oph
    public final void onWebsocketClose(jph jphVar, int i, String str, boolean z) {
        stopConnectionLostTimer();
        Thread thread = this.writeThread;
        if (thread != null) {
            thread.interrupt();
        }
        onClose(i, str, z);
        this.connectLatch.countDown();
        this.closeLatch.countDown();
    }

    @Override // defpackage.oph
    public void onWebsocketCloseInitiated(jph jphVar, int i, String str) {
        onCloseInitiated(i, str);
    }

    @Override // defpackage.oph
    public void onWebsocketClosing(jph jphVar, int i, String str, boolean z) {
        onClosing(i, str, z);
    }

    @Override // defpackage.oph
    public final void onWebsocketError(jph jphVar, Exception exc) {
        onError(exc);
    }

    @Override // defpackage.oph
    public final void onWebsocketMessage(jph jphVar, String str) {
        onMessage(str);
    }

    @Override // defpackage.oph
    public final void onWebsocketOpen(jph jphVar, m27 m27Var) {
        startConnectionLostTimer();
        onOpen((hke) m27Var);
        this.connectLatch.countDown();
    }

    @Override // defpackage.oph
    public final void onWriteDemand(jph jphVar) {
    }

    public void reconnect() {
        reset();
        connect();
    }

    public boolean reconnectBlocking() throws InterruptedException {
        reset();
        return connectBlocking();
    }

    public String removeHeader(String str) {
        Map<String, String> map = this.headers;
        if (map == null) {
            return null;
        }
        return map.remove(str);
    }

    /* JADX WARN: Code duplicated, block: B:18:0x0044 A[Catch: InternalError -> 0x000e, Exception -> 0x0011, TryCatch #4 {Exception -> 0x0011, InternalError -> 0x000e, blocks: (B:3:0x0001, B:5:0x0007, B:16:0x002a, B:18:0x0044, B:21:0x005f, B:23:0x006d, B:24:0x008c, B:26:0x0092, B:27:0x009e, B:10:0x0014, B:12:0x0018, B:13:0x0023, B:46:0x00fd, B:47:0x0102), top: B:57:0x0001 }] */
    /* JADX WARN: Code duplicated, block: B:26:0x0092 A[Catch: InternalError -> 0x000e, Exception -> 0x0011, TryCatch #4 {Exception -> 0x0011, InternalError -> 0x000e, blocks: (B:3:0x0001, B:5:0x0007, B:16:0x002a, B:18:0x0044, B:21:0x005f, B:23:0x006d, B:24:0x008c, B:26:0x0092, B:27:0x009e, B:10:0x0014, B:12:0x0018, B:13:0x0023, B:46:0x00fd, B:47:0x0102), top: B:57:0x0001 }] */
    @Override // java.lang.Runnable
    public void run() {
        boolean z;
        Socket socket;
        byte[] bArr;
        int i;
        try {
            SocketFactory socketFactory = this.socketFactory;
            if (socketFactory == null) {
                Socket socket2 = this.socket;
                if (socket2 == null) {
                    this.socket = new Socket(this.proxy);
                    z = true;
                } else if (socket2.isClosed()) {
                    throw new IOException();
                }
                this.socket.setTcpNoDelay(isTcpNoDelay());
                this.socket.setReuseAddress(isReuseAddr());
                if (!this.socket.isConnected()) {
                    this.socket.connect(new InetSocketAddress(this.dnsResolver.resolve(this.uri), getPort()), this.connectTimeout);
                }
                if (z && "wss".equals(this.uri.getScheme())) {
                    SSLContext sSLContext = SSLContext.getInstance("TLSv1.2");
                    sSLContext.init(null, null, null);
                    this.socket = sSLContext.getSocketFactory().createSocket(this.socket, this.uri.getHost(), getPort(), true);
                }
                socket = this.socket;
                if (socket instanceof SSLSocket) {
                    SSLSocket sSLSocket = (SSLSocket) socket;
                    SSLParameters sSLParameters = sSLSocket.getSSLParameters();
                    onSetSSLParameters(sSLParameters);
                    sSLSocket.setSSLParameters(sSLParameters);
                }
                InputStream inputStream = this.socket.getInputStream();
                this.ostream = this.socket.getOutputStream();
                sendHandshake();
                Thread thread = new Thread(new b(this));
                this.writeThread = thread;
                thread.start();
                bArr = new byte[16384];
                while (!isClosing() && !isClosed() && (i = inputStream.read(bArr)) != -1) {
                    try {
                        this.engine.decode(ByteBuffer.wrap(bArr, 0, i));
                    } catch (IOException e) {
                        handleIOException(e);
                    } catch (RuntimeException e2) {
                        onError(e2);
                        this.engine.closeConnection(1006, e2.getMessage());
                    }
                }
                this.engine.eot();
                this.connectReadThread = null;
            }
            this.socket = socketFactory.createSocket();
            z = false;
            this.socket.setTcpNoDelay(isTcpNoDelay());
            this.socket.setReuseAddress(isReuseAddr());
            if (!this.socket.isConnected()) {
                this.socket.connect(new InetSocketAddress(this.dnsResolver.resolve(this.uri), getPort()), this.connectTimeout);
            }
            if (z) {
                SSLContext sSLContext2 = SSLContext.getInstance("TLSv1.2");
                sSLContext2.init(null, null, null);
                this.socket = sSLContext2.getSocketFactory().createSocket(this.socket, this.uri.getHost(), getPort(), true);
            }
            socket = this.socket;
            if (socket instanceof SSLSocket) {
                SSLSocket sSLSocket2 = (SSLSocket) socket;
                SSLParameters sSLParameters2 = sSLSocket2.getSSLParameters();
                onSetSSLParameters(sSLParameters2);
                sSLSocket2.setSSLParameters(sSLParameters2);
            }
            InputStream inputStream2 = this.socket.getInputStream();
            this.ostream = this.socket.getOutputStream();
            sendHandshake();
            Thread thread2 = new Thread(new b(this));
            this.writeThread = thread2;
            thread2.start();
            bArr = new byte[16384];
            while (!isClosing()) {
                this.engine.decode(ByteBuffer.wrap(bArr, 0, i));
            }
            this.engine.eot();
            this.connectReadThread = null;
        } catch (Exception e3) {
            onWebsocketError(this.engine, e3);
            this.engine.closeConnection(-1, e3.getMessage());
        } catch (InternalError e4) {
            if (!(e4.getCause() instanceof InvocationTargetException) || !(e4.getCause().getCause() instanceof IOException)) {
                throw e4;
            }
            IOException iOException = (IOException) e4.getCause().getCause();
            onWebsocketError(this.engine, iOException);
            this.engine.closeConnection(-1, iOException.getMessage());
        }
    }

    @Override // defpackage.jph
    public void send(String str) {
        this.engine.send(str);
    }

    @Override // defpackage.jph
    public void sendFragmentedFrame(qob qobVar, ByteBuffer byteBuffer, boolean z) {
        this.engine.sendFragmentedFrame(qobVar, byteBuffer, z);
    }

    @Override // defpackage.jph
    public void sendFrame(jj6 jj6Var) {
        this.engine.sendFrame(jj6Var);
    }

    @Override // defpackage.jph
    public void sendPing() {
        this.engine.sendPing();
    }

    @Override // defpackage.jph
    public <T> void setAttachment(T t) {
        this.engine.setAttachment(t);
    }

    public void setDnsResolver(ja4 ja4Var) {
        this.dnsResolver = ja4Var;
    }

    public void setProxy(Proxy proxy) {
        if (proxy == null) {
            throw new IllegalArgumentException();
        }
        this.proxy = proxy;
    }

    @Deprecated
    public void setSocket(Socket socket) {
        if (this.socket != null) {
            throw new IllegalStateException("socket has already been set");
        }
        this.socket = socket;
    }

    public void setSocketFactory(SocketFactory socketFactory) {
        this.socketFactory = socketFactory;
    }

    public lph(URI uri, eg4 eg4Var) {
        this(uri, eg4Var, null, 0);
    }

    @Override // defpackage.oph
    public final void onWebsocketMessage(jph jphVar, ByteBuffer byteBuffer) {
        onMessage(byteBuffer);
    }

    @Override // defpackage.jph
    public void send(byte[] bArr) {
        this.engine.send(bArr);
    }

    @Override // defpackage.jph
    public void sendFrame(Collection<jj6> collection) {
        this.engine.sendFrame(collection);
    }

    public lph(URI uri, Map<String, String> map) {
        this(uri, new fg4(), map);
    }

    @Override // defpackage.jph
    public void close(int i) {
        this.engine.close(i);
    }

    @Override // defpackage.jph
    public InetSocketAddress getLocalSocketAddress() {
        return this.engine.getLocalSocketAddress();
    }

    @Override // defpackage.jph
    public InetSocketAddress getRemoteSocketAddress() {
        return this.engine.getRemoteSocketAddress();
    }

    @Override // defpackage.jph
    public void send(ByteBuffer byteBuffer) {
        this.engine.send(byteBuffer);
    }

    public lph(URI uri, eg4 eg4Var, Map<String, String> map) {
        this(uri, eg4Var, map, 0);
    }

    @Override // defpackage.jph
    public void close(int i, String str) {
        this.engine.close(i, str);
    }

    public boolean connectBlocking(long j, TimeUnit timeUnit) throws InterruptedException {
        connect();
        return this.connectLatch.await(j, timeUnit) && this.engine.isOpen();
    }

    public lph(URI uri, eg4 eg4Var, Map<String, String> map, int i) {
        this.uri = null;
        this.engine = null;
        this.socket = null;
        this.socketFactory = null;
        this.proxy = Proxy.NO_PROXY;
        this.connectLatch = new CountDownLatch(1);
        this.closeLatch = new CountDownLatch(1);
        this.connectTimeout = 0;
        this.dnsResolver = null;
        if (uri == null) {
            throw new IllegalArgumentException();
        }
        if (eg4Var != null) {
            this.uri = uri;
            this.draft = eg4Var;
            this.dnsResolver = new a();
            if (map != null) {
                TreeMap treeMap = new TreeMap(String.CASE_INSENSITIVE_ORDER);
                this.headers = treeMap;
                treeMap.putAll(map);
            }
            this.connectTimeout = i;
            setTcpNoDelay(false);
            setReuseAddr(false);
            this.engine = new nph(this, eg4Var);
            return;
        }
        throw new IllegalArgumentException("null as draft is permitted for `WebSocketServer` only!");
    }
}
