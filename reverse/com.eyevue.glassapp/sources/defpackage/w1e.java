package defpackage;

import java.io.EOFException;
import java.io.IOException;
import java.net.Socket;
import java.net.SocketAddress;
import java.nio.ByteBuffer;
import java.nio.channels.ByteChannel;
import java.nio.channels.SelectableChannel;
import java.nio.channels.SelectionKey;
import java.nio.channels.SocketChannel;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Future;
import javax.net.ssl.SSLEngine;
import javax.net.ssl.SSLEngineResult;
import javax.net.ssl.SSLException;
import javax.net.ssl.SSLSession;

/* JADX INFO: loaded from: classes7.dex */
public class w1e implements ByteChannel, eyh, qd7 {
    public static ByteBuffer Q = ByteBuffer.allocate(0);
    public static final /* synthetic */ boolean X = false;
    public SelectionKey C;
    public SSLEngine F;
    public SSLEngineResult H;
    public SSLEngineResult L;
    public ExecutorService b;
    public List<Future<?>> c;
    public ByteBuffer d;
    public ByteBuffer e;
    public ByteBuffer f;
    public SocketChannel m;
    public final b69 a = c69.getLogger((Class<?>) w1e.class);
    public int M = 0;
    public byte[] N = null;

    public w1e(SocketChannel socketChannel, SSLEngine sSLEngine, ExecutorService executorService, SelectionKey selectionKey) throws IOException {
        if (socketChannel == null || sSLEngine == null || executorService == null) {
            throw new IllegalArgumentException("parameter must not be null");
        }
        this.m = socketChannel;
        this.F = sSLEngine;
        this.b = executorService;
        SSLEngineResult sSLEngineResult = new SSLEngineResult(SSLEngineResult.Status.BUFFER_UNDERFLOW, sSLEngine.getHandshakeStatus(), 0, 0);
        this.L = sSLEngineResult;
        this.H = sSLEngineResult;
        this.c = new ArrayList(3);
        if (selectionKey != null) {
            selectionKey.interestOps(selectionKey.interestOps() | 4);
            this.C = selectionKey;
        }
        b(sSLEngine.getSession());
        this.m.write(wrap(Q));
        processHandshake();
    }

    private void consumeFutureUninterruptible(Future<?> future) {
        while (true) {
            try {
                try {
                    future.get();
                    return;
                } catch (InterruptedException unused) {
                    Thread.currentThread().interrupt();
                }
            } catch (ExecutionException e) {
                throw new RuntimeException(e);
            }
        }
    }

    private boolean isHandShakeComplete() {
        SSLEngineResult.HandshakeStatus handshakeStatus = this.F.getHandshakeStatus();
        return handshakeStatus == SSLEngineResult.HandshakeStatus.FINISHED || handshakeStatus == SSLEngineResult.HandshakeStatus.NOT_HANDSHAKING;
    }

    private synchronized void processHandshake() throws IOException {
        try {
            if (this.F.getHandshakeStatus() == SSLEngineResult.HandshakeStatus.NOT_HANDSHAKING) {
                return;
            }
            if (!this.c.isEmpty()) {
                Iterator<Future<?>> it = this.c.iterator();
                while (it.hasNext()) {
                    Future<?> next = it.next();
                    if (!next.isDone()) {
                        if (isBlocking()) {
                            consumeFutureUninterruptible(next);
                        }
                        return;
                    }
                    it.remove();
                }
            }
            if (this.F.getHandshakeStatus() == SSLEngineResult.HandshakeStatus.NEED_UNWRAP) {
                if (!isBlocking() || this.H.getStatus() == SSLEngineResult.Status.BUFFER_UNDERFLOW) {
                    this.f.compact();
                    if (this.m.read(this.f) == -1) {
                        throw new IOException("connection closed unexpectedly by peer");
                    }
                    this.f.flip();
                }
                this.d.compact();
                unwrap();
                if (this.H.getHandshakeStatus() == SSLEngineResult.HandshakeStatus.FINISHED) {
                    b(this.F.getSession());
                    return;
                }
            }
            a();
            if (this.c.isEmpty() || this.F.getHandshakeStatus() == SSLEngineResult.HandshakeStatus.NEED_WRAP) {
                this.m.write(wrap(Q));
                if (this.L.getHandshakeStatus() == SSLEngineResult.HandshakeStatus.FINISHED) {
                    b(this.F.getSession());
                    return;
                }
            }
            this.M = 1;
        } catch (Throwable th) {
            throw th;
        }
    }

    private int readRemaining(ByteBuffer byteBuffer) throws SSLException {
        if (this.d.hasRemaining()) {
            return transfereTo(this.d, byteBuffer);
        }
        if (!this.d.hasRemaining()) {
            this.d.clear();
        }
        tryRestoreCryptedData();
        if (!this.f.hasRemaining()) {
            return 0;
        }
        unwrap();
        int iTransfereTo = transfereTo(this.d, byteBuffer);
        if (this.H.getStatus() == SSLEngineResult.Status.CLOSED) {
            return -1;
        }
        if (iTransfereTo > 0) {
            return iTransfereTo;
        }
        return 0;
    }

    private void saveCryptedData() {
        ByteBuffer byteBuffer = this.f;
        if (byteBuffer == null || byteBuffer.remaining() <= 0) {
            return;
        }
        byte[] bArr = new byte[this.f.remaining()];
        this.N = bArr;
        this.f.get(bArr);
    }

    private int transfereTo(ByteBuffer byteBuffer, ByteBuffer byteBuffer2) {
        int iRemaining = byteBuffer.remaining();
        int iRemaining2 = byteBuffer2.remaining();
        if (iRemaining <= iRemaining2) {
            byteBuffer2.put(byteBuffer);
            return iRemaining;
        }
        int iMin = Math.min(iRemaining, iRemaining2);
        for (int i = 0; i < iMin; i++) {
            byteBuffer2.put(byteBuffer.get());
        }
        return iMin;
    }

    private void tryRestoreCryptedData() {
        if (this.N != null) {
            this.f.clear();
            this.f.put(this.N);
            this.f.flip();
            this.N = null;
        }
    }

    private synchronized ByteBuffer unwrap() throws SSLException {
        if (this.H.getStatus() == SSLEngineResult.Status.CLOSED && this.F.getHandshakeStatus() == SSLEngineResult.HandshakeStatus.NOT_HANDSHAKING) {
            try {
                close();
            } catch (IOException unused) {
            }
        }
        while (true) {
            int iRemaining = this.d.remaining();
            SSLEngineResult sSLEngineResultUnwrap = this.F.unwrap(this.f, this.d);
            this.H = sSLEngineResultUnwrap;
            if (sSLEngineResultUnwrap.getStatus() != SSLEngineResult.Status.OK || (iRemaining == this.d.remaining() && this.F.getHandshakeStatus() != SSLEngineResult.HandshakeStatus.NEED_UNWRAP)) {
                break;
            }
        }
        this.d.flip();
        return this.d;
    }

    private synchronized ByteBuffer wrap(ByteBuffer byteBuffer) throws SSLException {
        this.e.compact();
        this.L = this.F.wrap(byteBuffer, this.e);
        this.e.flip();
        return this.e;
    }

    public void a() {
        while (true) {
            Runnable delegatedTask = this.F.getDelegatedTask();
            if (delegatedTask == null) {
                return;
            } else {
                this.c.add(this.b.submit(delegatedTask));
            }
        }
    }

    public void b(SSLSession sSLSession) {
        saveCryptedData();
        int packetBufferSize = sSLSession.getPacketBufferSize();
        int iMax = Math.max(sSLSession.getApplicationBufferSize(), packetBufferSize);
        ByteBuffer byteBuffer = this.d;
        if (byteBuffer == null) {
            this.d = ByteBuffer.allocate(iMax);
            this.e = ByteBuffer.allocate(packetBufferSize);
            this.f = ByteBuffer.allocate(packetBufferSize);
        } else {
            if (byteBuffer.capacity() != iMax) {
                this.d = ByteBuffer.allocate(iMax);
            }
            if (this.e.capacity() != packetBufferSize) {
                this.e = ByteBuffer.allocate(packetBufferSize);
            }
            if (this.f.capacity() != packetBufferSize) {
                this.f = ByteBuffer.allocate(packetBufferSize);
            }
        }
        if (this.d.remaining() != 0 && this.a.isTraceEnabled()) {
            this.a.trace(new String(this.d.array(), this.d.position(), this.d.remaining()));
        }
        this.d.rewind();
        this.d.flip();
        if (this.f.remaining() != 0 && this.a.isTraceEnabled()) {
            this.a.trace(new String(this.f.array(), this.f.position(), this.f.remaining()));
        }
        this.f.rewind();
        this.f.flip();
        this.e.rewind();
        this.e.flip();
        this.M++;
    }

    @Override // java.nio.channels.Channel, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.F.closeOutbound();
        this.F.getSession().invalidate();
        if (this.m.isOpen()) {
            this.m.write(wrap(Q));
        }
        this.m.close();
    }

    public SelectableChannel configureBlocking(boolean z) throws IOException {
        return this.m.configureBlocking(z);
    }

    public boolean connect(SocketAddress socketAddress) throws IOException {
        return this.m.connect(socketAddress);
    }

    public boolean finishConnect() throws IOException {
        return this.m.finishConnect();
    }

    @Override // defpackage.qd7
    public SSLEngine getSSLEngine() {
        return this.F;
    }

    @Override // defpackage.eyh
    public boolean isBlocking() {
        return this.m.isBlocking();
    }

    public boolean isConnected() {
        return this.m.isConnected();
    }

    public boolean isInboundDone() {
        return this.F.isInboundDone();
    }

    @Override // defpackage.eyh
    public boolean isNeedRead() {
        return (this.N == null && !this.d.hasRemaining() && (!this.f.hasRemaining() || this.H.getStatus() == SSLEngineResult.Status.BUFFER_UNDERFLOW || this.H.getStatus() == SSLEngineResult.Status.CLOSED)) ? false : true;
    }

    @Override // defpackage.eyh
    public boolean isNeedWrite() {
        return this.e.hasRemaining() || !isHandShakeComplete();
    }

    @Override // java.nio.channels.Channel
    public boolean isOpen() {
        return this.m.isOpen();
    }

    @Override // java.nio.channels.ReadableByteChannel
    public int read(ByteBuffer byteBuffer) throws IOException {
        tryRestoreCryptedData();
        while (byteBuffer.hasRemaining()) {
            if (!isHandShakeComplete()) {
                if (isBlocking()) {
                    while (!isHandShakeComplete()) {
                        processHandshake();
                    }
                } else {
                    processHandshake();
                    if (!isHandShakeComplete()) {
                        return 0;
                    }
                }
            }
            int remaining = readRemaining(byteBuffer);
            if (remaining != 0) {
                return remaining;
            }
            this.d.clear();
            if (this.f.hasRemaining()) {
                this.f.compact();
            } else {
                this.f.clear();
            }
            if ((isBlocking() || this.H.getStatus() == SSLEngineResult.Status.BUFFER_UNDERFLOW) && this.m.read(this.f) == -1) {
                return -1;
            }
            this.f.flip();
            unwrap();
            int iTransfereTo = transfereTo(this.d, byteBuffer);
            if (iTransfereTo != 0 || !isBlocking()) {
                return iTransfereTo;
            }
        }
        return 0;
    }

    @Override // defpackage.eyh
    public int readMore(ByteBuffer byteBuffer) throws SSLException {
        return readRemaining(byteBuffer);
    }

    public Socket socket() {
        return this.m.socket();
    }

    @Override // java.nio.channels.WritableByteChannel
    public int write(ByteBuffer byteBuffer) throws IOException {
        if (!isHandShakeComplete()) {
            processHandshake();
            return 0;
        }
        int iWrite = this.m.write(wrap(byteBuffer));
        if (this.L.getStatus() != SSLEngineResult.Status.CLOSED) {
            return iWrite;
        }
        throw new EOFException("Connection is closed");
    }

    @Override // defpackage.eyh
    public void writeMore() throws IOException {
        write(this.e);
    }
}
