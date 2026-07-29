package defpackage;

import java.io.IOException;
import java.net.InetSocketAddress;
import java.nio.ByteBuffer;
import java.nio.channels.ByteChannel;
import java.nio.channels.SelectionKey;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.LinkedBlockingQueue;
import javax.net.ssl.SSLSession;

/* JADX INFO: loaded from: classes7.dex */
public class nph implements jph {
    public static final int k1 = 80;
    public static final int l1 = 443;
    public static final int m1 = 16384;
    public static final /* synthetic */ boolean n1 = false;
    public boolean C;
    public volatile l9d F;
    public List<eg4> H;
    public eg4 L;
    public bsd M;
    public ByteBuffer N;
    public o12 Q;
    public String X;
    public Integer Y;
    public Boolean Z;
    public final b69 a;
    public final BlockingQueue<ByteBuffer> b;
    public final BlockingQueue<ByteBuffer> c;
    public final oph d;
    public SelectionKey e;
    public ByteChannel f;
    public String g1;
    public long h1;
    public final Object i1;
    public Object j1;
    public pph.a m;

    public nph(oph ophVar, List<eg4> list) {
        this(ophVar, (eg4) null);
        this.M = bsd.SERVER;
        if (list != null && !list.isEmpty()) {
            this.H = list;
            return;
        }
        ArrayList arrayList = new ArrayList();
        this.H = arrayList;
        arrayList.add(new fg4());
    }

    private void closeConnectionDueToInternalServerError(RuntimeException runtimeException) {
        write(generateHttpResponseDueToError(500));
        flushAndClose(-1, runtimeException.getMessage(), false);
    }

    private void closeConnectionDueToWrongHandshake(b18 b18Var) {
        write(generateHttpResponseDueToError(404));
        flushAndClose(b18Var.getCloseCode(), b18Var.getMessage(), false);
    }

    private void decodeFrames(ByteBuffer byteBuffer) {
        try {
            for (jj6 jj6Var : this.L.translateFrame(byteBuffer)) {
                this.a.trace("matched frame: {}", jj6Var);
                this.L.processFrame(this, jj6Var);
            }
        } catch (ws8 e) {
            if (e.getLimit() == Integer.MAX_VALUE) {
                this.a.error("Closing due to invalid size of frame", (Throwable) e);
                this.d.onWebsocketError(this, e);
            }
            close(e);
        } catch (b18 e2) {
            this.a.error("Closing due to invalid data in frame", (Throwable) e2);
            this.d.onWebsocketError(this, e2);
            close(e2);
        }
    }

    private boolean decodeHandshake(ByteBuffer byteBuffer) {
        ByteBuffer byteBuffer2;
        if (this.N.capacity() == 0) {
            byteBuffer2 = byteBuffer;
        } else {
            if (this.N.remaining() < byteBuffer.remaining()) {
                ByteBuffer byteBufferAllocate = ByteBuffer.allocate(this.N.capacity() + byteBuffer.remaining());
                this.N.flip();
                byteBufferAllocate.put(this.N);
                this.N = byteBufferAllocate;
            }
            this.N.put(byteBuffer);
            this.N.flip();
            byteBuffer2 = this.N;
        }
        byteBuffer2.mark();
        try {
            try {
                bsd bsdVar = this.M;
                if (bsdVar != bsd.SERVER) {
                    if (bsdVar == bsd.CLIENT) {
                        this.L.setParseMode(bsdVar);
                        m27 m27VarTranslateHandshake = this.L.translateHandshake(byteBuffer2);
                        if (!(m27VarTranslateHandshake instanceof hke)) {
                            this.a.trace("Closing due to protocol error: wrong http function");
                            flushAndClose(1002, "wrong http function", false);
                            return false;
                        }
                        hke hkeVar = (hke) m27VarTranslateHandshake;
                        if (this.L.acceptHandshakeAsClient(this.Q, hkeVar) == l27.MATCHED) {
                            try {
                                this.d.onWebsocketHandshakeReceivedAsClient(this, this.Q, hkeVar);
                                open(hkeVar);
                                return true;
                            } catch (b18 e) {
                                this.a.trace("Closing due to invalid data exception. Possible handshake rejection", (Throwable) e);
                                flushAndClose(e.getCloseCode(), e.getMessage(), false);
                                return false;
                            } catch (RuntimeException e2) {
                                this.a.error("Closing since client was never connected", (Throwable) e2);
                                this.d.onWebsocketError(this, e2);
                                flushAndClose(-1, e2.getMessage(), false);
                                return false;
                            }
                        }
                        this.a.trace("Closing due to protocol error: draft {} refuses handshake", this.L);
                        close(1002, "draft " + this.L + " refuses handshake");
                    }
                    return false;
                }
                eg4 eg4Var = this.L;
                if (eg4Var != null) {
                    m27 m27VarTranslateHandshake2 = eg4Var.translateHandshake(byteBuffer2);
                    if (!(m27VarTranslateHandshake2 instanceof o12)) {
                        this.a.trace("Closing due to protocol error: wrong http function");
                        flushAndClose(1002, "wrong http function", false);
                        return false;
                    }
                    o12 o12Var = (o12) m27VarTranslateHandshake2;
                    if (this.L.acceptHandshakeAsServer(o12Var) == l27.MATCHED) {
                        open(o12Var);
                        return true;
                    }
                    this.a.trace("Closing due to protocol error: the handshake did finally not match");
                    close(1002, "the handshake did finally not match");
                    return false;
                }
                Iterator<eg4> it = this.H.iterator();
                while (it.hasNext()) {
                    eg4 eg4VarCopyInstance = it.next().copyInstance();
                    try {
                        eg4VarCopyInstance.setParseMode(this.M);
                        byteBuffer2.reset();
                        m27 m27VarTranslateHandshake3 = eg4VarCopyInstance.translateHandshake(byteBuffer2);
                        if (!(m27VarTranslateHandshake3 instanceof o12)) {
                            this.a.trace("Closing due to wrong handshake");
                            closeConnectionDueToWrongHandshake(new b18(1002, "wrong http function"));
                            return false;
                        }
                        o12 o12Var2 = (o12) m27VarTranslateHandshake3;
                        if (eg4VarCopyInstance.acceptHandshakeAsServer(o12Var2) == l27.MATCHED) {
                            this.g1 = o12Var2.getResourceDescriptor();
                            try {
                                write(eg4VarCopyInstance.createHandshake(eg4VarCopyInstance.postProcessHandshakeResponseAsServer(o12Var2, this.d.onWebsocketHandshakeReceivedAsServer(this, eg4VarCopyInstance, o12Var2))));
                                this.L = eg4VarCopyInstance;
                                open(o12Var2);
                                return true;
                            } catch (b18 e3) {
                                this.a.trace("Closing due to wrong handshake. Possible handshake rejection", (Throwable) e3);
                                closeConnectionDueToWrongHandshake(e3);
                                return false;
                            } catch (RuntimeException e4) {
                                this.a.error("Closing due to internal server error", (Throwable) e4);
                                this.d.onWebsocketError(this, e4);
                                closeConnectionDueToInternalServerError(e4);
                                return false;
                            }
                        }
                    } catch (f18 unused) {
                    }
                }
                if (this.L == null) {
                    this.a.trace("Closing due to protocol error: no draft matches");
                    closeConnectionDueToWrongHandshake(new b18(1002, "no draft matches"));
                }
                return false;
            } catch (f18 e5) {
                this.a.trace("Closing due to invalid handshake", (Throwable) e5);
                close(e5);
            }
        } catch (vm7 e6) {
            if (this.N.capacity() == 0) {
                byteBuffer2.reset();
                int preferredSize = e6.getPreferredSize();
                if (preferredSize == 0) {
                    preferredSize = byteBuffer2.capacity() + 16;
                }
                ByteBuffer byteBufferAllocate2 = ByteBuffer.allocate(preferredSize);
                this.N = byteBufferAllocate2;
                byteBufferAllocate2.put(byteBuffer);
            } else {
                ByteBuffer byteBuffer3 = this.N;
                byteBuffer3.position(byteBuffer3.limit());
                ByteBuffer byteBuffer4 = this.N;
                byteBuffer4.limit(byteBuffer4.capacity());
            }
        }
    }

    private ByteBuffer generateHttpResponseDueToError(int i) {
        String str = i != 404 ? "500 Internal Server Error" : "404 WebSocket Upgrade Failure";
        return ByteBuffer.wrap(su1.asciiBytes("HTTP/1.1 " + str + "\r\nContent-Type: text/html\nServer: TooTallNate Java-WebSocket\r\nContent-Length: " + (str.length() + 48) + "\r\n\r\n<html><head></head><body><h1>" + str + "</h1></body></html>"));
    }

    private void open(m27 m27Var) {
        this.a.trace("open using draft: {}", this.L);
        this.F = l9d.OPEN;
        try {
            this.d.onWebsocketOpen(this, m27Var);
        } catch (RuntimeException e) {
            this.d.onWebsocketError(this, e);
        }
    }

    private void write(ByteBuffer byteBuffer) {
        this.a.trace("write({}): {}", Integer.valueOf(byteBuffer.remaining()), byteBuffer.remaining() > 1000 ? "too big to display" : new String(byteBuffer.array()));
        this.b.add(byteBuffer);
        this.d.onWriteDemand(this);
    }

    public void a(int i, boolean z) {
        closeConnection(i, "", z);
    }

    public long b() {
        return this.h1;
    }

    /* JADX WARN: Code duplicated, block: B:27:0x0041 A[Catch: all -> 0x001f, b18 -> 0x0033, TRY_LEAVE, TryCatch #1 {b18 -> 0x0033, blocks: (B:19:0x002d, B:25:0x003b, B:27:0x0041, B:24:0x0036), top: B:45:0x002d, outer: #2 }] */
    public synchronized void close(int i, String str, boolean z) {
        l9d l9dVar = this.F;
        l9d l9dVar2 = l9d.CLOSING;
        if (l9dVar == l9dVar2 || this.F == l9d.CLOSED) {
            return;
        }
        if (this.F == l9d.OPEN) {
            if (i == 1006) {
                this.F = l9dVar2;
                flushAndClose(i, str, false);
                return;
            }
            if (this.L.getCloseHandshakeType() != y22.NONE) {
                if (!z) {
                    try {
                        try {
                            this.d.onWebsocketCloseInitiated(this, i, str);
                        } catch (RuntimeException e) {
                            this.d.onWebsocketError(this, e);
                        }
                        if (isOpen()) {
                            x22 x22Var = new x22();
                            x22Var.setReason(str);
                            x22Var.setCode(i);
                            x22Var.isValid();
                            sendFrame(x22Var);
                        }
                    } catch (b18 e2) {
                        this.a.error("generated frame is invalid", (Throwable) e2);
                        this.d.onWebsocketError(this, e2);
                        flushAndClose(1006, "generated frame is invalid", false);
                    }
                } else if (isOpen()) {
                    x22 x22Var2 = new x22();
                    x22Var2.setReason(str);
                    x22Var2.setCode(i);
                    x22Var2.isValid();
                    sendFrame(x22Var2);
                }
            }
            flushAndClose(i, str, z);
        } else if (i == -3) {
            flushAndClose(-3, str, true);
        } else if (i == 1002) {
            flushAndClose(i, str, z);
        } else {
            flushAndClose(-1, str, false);
        }
        this.F = l9d.CLOSING;
        this.N = null;
    }

    public synchronized void closeConnection(int i, String str, boolean z) {
        try {
            if (this.F == l9d.CLOSED) {
                return;
            }
            if (this.F == l9d.OPEN && i == 1006) {
                this.F = l9d.CLOSING;
            }
            SelectionKey selectionKey = this.e;
            if (selectionKey != null) {
                selectionKey.cancel();
            }
            ByteChannel byteChannel = this.f;
            if (byteChannel != null) {
                try {
                    byteChannel.close();
                } catch (IOException e) {
                    if (e.getMessage() == null || !e.getMessage().equals("Broken pipe")) {
                        this.a.error("Exception during channel.close()", (Throwable) e);
                        this.d.onWebsocketError(this, e);
                    } else {
                        this.a.trace("Caught IOException: Broken pipe during closeConnection()", (Throwable) e);
                    }
                }
            }
            try {
                this.d.onWebsocketClose(this, i, str, z);
            } catch (RuntimeException e2) {
                this.d.onWebsocketError(this, e2);
            }
            eg4 eg4Var = this.L;
            if (eg4Var != null) {
                eg4Var.reset();
            }
            this.Q = null;
            this.F = l9d.CLOSED;
        } catch (Throwable th) {
            throw th;
        }
    }

    public void decode(ByteBuffer byteBuffer) {
        this.a.trace("process({}): ({})", Integer.valueOf(byteBuffer.remaining()), byteBuffer.remaining() > 1000 ? "too big to display" : new String(byteBuffer.array(), byteBuffer.position(), byteBuffer.remaining()));
        if (this.F != l9d.NOT_YET_CONNECTED) {
            if (this.F == l9d.OPEN) {
                decodeFrames(byteBuffer);
            }
        } else {
            if (!decodeHandshake(byteBuffer) || isClosing() || isClosed()) {
                return;
            }
            if (byteBuffer.hasRemaining()) {
                decodeFrames(byteBuffer);
            } else if (this.N.hasRemaining()) {
                decodeFrames(this.N);
            }
        }
    }

    public void eot() {
        if (this.F == l9d.NOT_YET_CONNECTED) {
            a(-1, true);
            return;
        }
        if (this.C) {
            closeConnection(this.Y.intValue(), this.X, this.Z.booleanValue());
            return;
        }
        if (this.L.getCloseHandshakeType() == y22.NONE) {
            a(1000, true);
            return;
        }
        if (this.L.getCloseHandshakeType() != y22.ONEWAY) {
            a(1006, true);
        } else if (this.M == bsd.SERVER) {
            a(1006, true);
        } else {
            a(1000, true);
        }
    }

    public synchronized void flushAndClose(int i, String str, boolean z) {
        if (this.C) {
            return;
        }
        this.Y = Integer.valueOf(i);
        this.X = str;
        this.Z = Boolean.valueOf(z);
        this.C = true;
        this.d.onWriteDemand(this);
        try {
            this.d.onWebsocketClosing(this, i, str, z);
        } catch (RuntimeException e) {
            this.a.error("Exception in onWebsocketClosing", (Throwable) e);
            this.d.onWebsocketError(this, e);
        }
        eg4 eg4Var = this.L;
        if (eg4Var != null) {
            eg4Var.reset();
        }
        this.Q = null;
    }

    @Override // defpackage.jph
    public <T> T getAttachment() {
        return (T) this.j1;
    }

    public ByteChannel getChannel() {
        return this.f;
    }

    @Override // defpackage.jph
    public eg4 getDraft() {
        return this.L;
    }

    @Override // defpackage.jph
    public InetSocketAddress getLocalSocketAddress() {
        return this.d.getLocalSocketAddress(this);
    }

    @Override // defpackage.jph
    public l9d getReadyState() {
        return this.F;
    }

    @Override // defpackage.jph
    public InetSocketAddress getRemoteSocketAddress() {
        return this.d.getRemoteSocketAddress(this);
    }

    @Override // defpackage.jph
    public String getResourceDescriptor() {
        return this.g1;
    }

    @Override // defpackage.jph
    public SSLSession getSSLSession() {
        if (hasSSLSupport()) {
            return ((qd7) this.f).getSSLEngine().getSession();
        }
        throw new IllegalArgumentException("This websocket uses ws instead of wss. No SSLSession available.");
    }

    public SelectionKey getSelectionKey() {
        return this.e;
    }

    public oph getWebSocketListener() {
        return this.d;
    }

    public pph.a getWorkerThread() {
        return this.m;
    }

    @Override // defpackage.jph
    public boolean hasBufferedData() {
        return !this.b.isEmpty();
    }

    @Override // defpackage.jph
    public boolean hasSSLSupport() {
        return this.f instanceof qd7;
    }

    @Override // defpackage.jph
    public boolean isClosed() {
        return this.F == l9d.CLOSED;
    }

    @Override // defpackage.jph
    public boolean isClosing() {
        return this.F == l9d.CLOSING;
    }

    @Override // defpackage.jph
    public boolean isFlushAndClose() {
        return this.C;
    }

    @Override // defpackage.jph
    public boolean isOpen() {
        return this.F == l9d.OPEN;
    }

    @Override // defpackage.jph
    public void send(String str) {
        if (str == null) {
            throw new IllegalArgumentException("Cannot send 'null' data to a WebSocketImpl.");
        }
        send(this.L.createFrames(str, this.M == bsd.CLIENT));
    }

    @Override // defpackage.jph
    public void sendFragmentedFrame(qob qobVar, ByteBuffer byteBuffer, boolean z) {
        send(this.L.continuousFrame(qobVar, byteBuffer, z));
    }

    @Override // defpackage.jph
    public void sendFrame(Collection<jj6> collection) {
        send(collection);
    }

    @Override // defpackage.jph
    public void sendPing() throws NullPointerException {
        uec uecVarOnPreparePing = this.d.onPreparePing(this);
        if (uecVarOnPreparePing == null) {
            throw new NullPointerException("onPreparePing(WebSocket) returned null. PingFrame to sent can't be null.");
        }
        sendFrame(uecVarOnPreparePing);
    }

    @Override // defpackage.jph
    public <T> void setAttachment(T t) {
        this.j1 = t;
    }

    public void setChannel(ByteChannel byteChannel) {
        this.f = byteChannel;
    }

    public void setSelectionKey(SelectionKey selectionKey) {
        this.e = selectionKey;
    }

    public void setWorkerThread(pph.a aVar) {
        this.m = aVar;
    }

    public void startHandshake(p12 p12Var) throws f18 {
        this.Q = this.L.postProcessHandshakeRequestAsClient(p12Var);
        this.g1 = p12Var.getResourceDescriptor();
        try {
            this.d.onWebsocketHandshakeSentAsClient(this, this.Q);
            write(this.L.createHandshake(this.Q));
        } catch (b18 unused) {
            throw new f18("Handshake data rejected by client.");
        } catch (RuntimeException e) {
            this.a.error("Exception in startHandshake", (Throwable) e);
            this.d.onWebsocketError(this, e);
            throw new f18("rejected because of " + e);
        }
    }

    public String toString() {
        return super.toString();
    }

    public void updateLastPong() {
        this.h1 = System.nanoTime();
    }

    @Override // defpackage.jph
    public void sendFrame(jj6 jj6Var) {
        send(Collections.singletonList(jj6Var));
    }

    @Override // defpackage.jph
    public void send(ByteBuffer byteBuffer) {
        if (byteBuffer == null) {
            throw new IllegalArgumentException("Cannot send 'null' data to a WebSocketImpl.");
        }
        send(this.L.createFrames(byteBuffer, this.M == bsd.CLIENT));
    }

    private void write(List<ByteBuffer> list) {
        synchronized (this.i1) {
            try {
                Iterator<ByteBuffer> it = list.iterator();
                while (it.hasNext()) {
                    write(it.next());
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.jph
    public void send(byte[] bArr) {
        send(ByteBuffer.wrap(bArr));
    }

    private void send(Collection<jj6> collection) {
        if (!isOpen()) {
            throw new pqh();
        }
        if (collection != null) {
            ArrayList arrayList = new ArrayList();
            for (jj6 jj6Var : collection) {
                this.a.trace("send frame: {}", jj6Var);
                arrayList.add(this.L.createBinaryFrame(jj6Var));
            }
            write(arrayList);
            return;
        }
        throw new IllegalArgumentException();
    }

    public nph(oph ophVar, eg4 eg4Var) {
        this.a = c69.getLogger((Class<?>) nph.class);
        this.C = false;
        this.F = l9d.NOT_YET_CONNECTED;
        this.L = null;
        this.N = ByteBuffer.allocate(0);
        this.Q = null;
        this.X = null;
        this.Y = null;
        this.Z = null;
        this.g1 = null;
        this.h1 = System.nanoTime();
        this.i1 = new Object();
        if (ophVar != null && (eg4Var != null || this.M != bsd.SERVER)) {
            this.b = new LinkedBlockingQueue();
            this.c = new LinkedBlockingQueue();
            this.d = ophVar;
            this.M = bsd.CLIENT;
            if (eg4Var != null) {
                this.L = eg4Var.copyInstance();
                return;
            }
            return;
        }
        throw new IllegalArgumentException("parameters must not be null");
    }

    public void closeConnection() {
        if (this.Z != null) {
            closeConnection(this.Y.intValue(), this.X, this.Z.booleanValue());
            return;
        }
        throw new IllegalStateException("this method must be used in conjunction with flushAndClose");
    }

    @Override // defpackage.jph
    public void closeConnection(int i, String str) {
        closeConnection(i, str, false);
    }

    @Override // defpackage.jph
    public void close(int i, String str) {
        close(i, str, false);
    }

    @Override // defpackage.jph
    public void close(int i) {
        close(i, "", false);
    }

    public void close(b18 b18Var) {
        close(b18Var.getCloseCode(), b18Var.getMessage(), false);
    }

    @Override // defpackage.jph
    public void close() {
        close(1000);
    }
}
