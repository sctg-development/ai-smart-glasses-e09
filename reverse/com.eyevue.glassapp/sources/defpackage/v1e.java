package defpackage;

import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.channels.ByteChannel;
import java.nio.channels.SelectionKey;
import java.nio.channels.SocketChannel;
import java.util.concurrent.ExecutorService;
import javax.net.ssl.SSLEngine;
import javax.net.ssl.SSLEngineResult;
import javax.net.ssl.SSLException;

/* JADX INFO: loaded from: classes7.dex */
public class v1e implements eyh, ByteChannel, qd7 {
    public ExecutorService C;
    public final b69 a = c69.getLogger((Class<?>) v1e.class);
    public final SocketChannel b;
    public final SSLEngine c;
    public ByteBuffer d;
    public ByteBuffer e;
    public ByteBuffer f;
    public ByteBuffer m;

    public static /* synthetic */ class a {
        public static final /* synthetic */ int[] a;
        public static final /* synthetic */ int[] b;

        static {
            int[] iArr = new int[SSLEngineResult.HandshakeStatus.values().length];
            b = iArr;
            try {
                iArr[SSLEngineResult.HandshakeStatus.FINISHED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                b[SSLEngineResult.HandshakeStatus.NEED_UNWRAP.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                b[SSLEngineResult.HandshakeStatus.NEED_WRAP.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                b[SSLEngineResult.HandshakeStatus.NEED_TASK.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                b[SSLEngineResult.HandshakeStatus.NOT_HANDSHAKING.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            int[] iArr2 = new int[SSLEngineResult.Status.values().length];
            a = iArr2;
            try {
                iArr2[SSLEngineResult.Status.OK.ordinal()] = 1;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                a[SSLEngineResult.Status.BUFFER_UNDERFLOW.ordinal()] = 2;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                a[SSLEngineResult.Status.BUFFER_OVERFLOW.ordinal()] = 3;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                a[SSLEngineResult.Status.CLOSED.ordinal()] = 4;
            } catch (NoSuchFieldError unused9) {
            }
        }
    }

    public v1e(SocketChannel socketChannel, SSLEngine sSLEngine, ExecutorService executorService, SelectionKey selectionKey) throws IOException {
        if (socketChannel == null || sSLEngine == null || this.C == executorService) {
            throw new IllegalArgumentException("parameter must not be null");
        }
        this.b = socketChannel;
        this.c = sSLEngine;
        this.C = executorService;
        this.e = ByteBuffer.allocate(sSLEngine.getSession().getPacketBufferSize());
        this.m = ByteBuffer.allocate(sSLEngine.getSession().getPacketBufferSize());
        sSLEngine.beginHandshake();
        if (doHandshake()) {
            if (selectionKey != null) {
                selectionKey.interestOps(selectionKey.interestOps() | 4);
            }
        } else {
            try {
                socketChannel.close();
            } catch (IOException e) {
                this.a.error("Exception during the closing of the channel", (Throwable) e);
            }
        }
    }

    private void closeConnection() throws IOException {
        this.c.closeOutbound();
        try {
            doHandshake();
        } catch (IOException unused) {
        }
        this.b.close();
    }

    private boolean doHandshake() throws IOException {
        SSLEngineResult.HandshakeStatus handshakeStatus;
        int applicationBufferSize = this.c.getSession().getApplicationBufferSize();
        this.d = ByteBuffer.allocate(applicationBufferSize);
        this.f = ByteBuffer.allocate(applicationBufferSize);
        this.e.clear();
        this.m.clear();
        SSLEngineResult.HandshakeStatus handshakeStatus2 = this.c.getHandshakeStatus();
        boolean z = false;
        while (!z) {
            int i = a.b[handshakeStatus2.ordinal()];
            if (i == 1) {
                boolean zHasRemaining = this.m.hasRemaining();
                boolean z2 = !zHasRemaining;
                if (!zHasRemaining) {
                    return true;
                }
                this.b.write(this.m);
                z = z2;
            } else if (i != 2) {
                if (i == 3) {
                    this.e.clear();
                    try {
                        SSLEngineResult sSLEngineResultWrap = this.c.wrap(this.d, this.e);
                        handshakeStatus = sSLEngineResultWrap.getHandshakeStatus();
                        int i2 = a.a[sSLEngineResultWrap.getStatus().ordinal()];
                        if (i2 == 1) {
                            this.e.flip();
                            while (this.e.hasRemaining()) {
                                this.b.write(this.e);
                            }
                        } else {
                            if (i2 == 2) {
                                throw new SSLException("Buffer underflow occured after a wrap. I don't think we should ever get here.");
                            }
                            if (i2 == 3) {
                                this.e = enlargePacketBuffer(this.e);
                            } else {
                                if (i2 != 4) {
                                    throw new IllegalStateException("Invalid SSL status: " + sSLEngineResultWrap.getStatus());
                                }
                                try {
                                    this.e.flip();
                                    while (this.e.hasRemaining()) {
                                        this.b.write(this.e);
                                    }
                                    this.m.clear();
                                } catch (Exception unused) {
                                    handshakeStatus2 = this.c.getHandshakeStatus();
                                }
                            }
                        }
                        handshakeStatus2 = handshakeStatus;
                    } catch (SSLException unused2) {
                        this.c.closeOutbound();
                        handshakeStatus2 = this.c.getHandshakeStatus();
                    }
                } else if (i == 4) {
                    while (true) {
                        Runnable delegatedTask = this.c.getDelegatedTask();
                        if (delegatedTask == null) {
                            break;
                        }
                        this.C.execute(delegatedTask);
                    }
                    handshakeStatus2 = this.c.getHandshakeStatus();
                } else if (i != 5) {
                    throw new IllegalStateException("Invalid SSL status: " + handshakeStatus2);
                }
            } else if (this.b.read(this.m) >= 0) {
                this.m.flip();
                try {
                    SSLEngineResult sSLEngineResultUnwrap = this.c.unwrap(this.m, this.f);
                    this.m.compact();
                    handshakeStatus = sSLEngineResultUnwrap.getHandshakeStatus();
                    int i3 = a.a[sSLEngineResultUnwrap.getStatus().ordinal()];
                    if (i3 != 1) {
                        if (i3 == 2) {
                            this.m = handleBufferUnderflow(this.m);
                        } else if (i3 == 3) {
                            this.f = enlargeApplicationBuffer(this.f);
                        } else {
                            if (i3 != 4) {
                                throw new IllegalStateException("Invalid SSL status: " + sSLEngineResultUnwrap.getStatus());
                            }
                            if (this.c.isOutboundDone()) {
                                return false;
                            }
                            this.c.closeOutbound();
                            handshakeStatus2 = this.c.getHandshakeStatus();
                        }
                    }
                    handshakeStatus2 = handshakeStatus;
                } catch (SSLException unused3) {
                    this.c.closeOutbound();
                    handshakeStatus2 = this.c.getHandshakeStatus();
                }
            } else {
                if (this.c.isInboundDone() && this.c.isOutboundDone()) {
                    return false;
                }
                try {
                    this.c.closeInbound();
                } catch (SSLException unused4) {
                }
                this.c.closeOutbound();
                handshakeStatus2 = this.c.getHandshakeStatus();
            }
        }
        return true;
    }

    private ByteBuffer enlargeApplicationBuffer(ByteBuffer byteBuffer) {
        return enlargeBuffer(byteBuffer, this.c.getSession().getApplicationBufferSize());
    }

    private ByteBuffer enlargeBuffer(ByteBuffer byteBuffer, int i) {
        return i > byteBuffer.capacity() ? ByteBuffer.allocate(i) : ByteBuffer.allocate(byteBuffer.capacity() * 2);
    }

    private ByteBuffer enlargePacketBuffer(ByteBuffer byteBuffer) {
        return enlargeBuffer(byteBuffer, this.c.getSession().getPacketBufferSize());
    }

    private ByteBuffer handleBufferUnderflow(ByteBuffer byteBuffer) {
        if (this.c.getSession().getPacketBufferSize() < byteBuffer.limit()) {
            return byteBuffer;
        }
        ByteBuffer byteBufferEnlargePacketBuffer = enlargePacketBuffer(byteBuffer);
        byteBuffer.flip();
        byteBufferEnlargePacketBuffer.put(byteBuffer);
        return byteBufferEnlargePacketBuffer;
    }

    private void handleEndOfStream() throws IOException {
        try {
            this.c.closeInbound();
        } catch (Exception unused) {
            this.a.error("This engine was forced to close inbound, without having received the proper SSL/TLS close notification message from the peer, due to end of stream.");
        }
        closeConnection();
    }

    @Override // java.nio.channels.Channel, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        closeConnection();
    }

    @Override // defpackage.qd7
    public SSLEngine getSSLEngine() {
        return this.c;
    }

    @Override // defpackage.eyh
    public boolean isBlocking() {
        return this.b.isBlocking();
    }

    @Override // defpackage.eyh
    public boolean isNeedRead() {
        return this.m.hasRemaining() || this.f.hasRemaining();
    }

    @Override // defpackage.eyh
    public boolean isNeedWrite() {
        return false;
    }

    @Override // java.nio.channels.Channel
    public boolean isOpen() {
        return this.b.isOpen();
    }

    @Override // java.nio.channels.ReadableByteChannel
    public synchronized int read(ByteBuffer byteBuffer) throws IOException {
        if (!byteBuffer.hasRemaining()) {
            return 0;
        }
        if (this.f.hasRemaining()) {
            this.f.flip();
            return gi1.transferByteBuffer(this.f, byteBuffer);
        }
        this.m.compact();
        int i = this.b.read(this.m);
        if (i > 0 || this.m.hasRemaining()) {
            this.m.flip();
            if (this.m.hasRemaining()) {
                this.f.compact();
                try {
                    SSLEngineResult sSLEngineResultUnwrap = this.c.unwrap(this.m, this.f);
                    int i2 = a.a[sSLEngineResultUnwrap.getStatus().ordinal()];
                    if (i2 == 1) {
                        this.f.flip();
                        return gi1.transferByteBuffer(this.f, byteBuffer);
                    }
                    if (i2 == 2) {
                        this.f.flip();
                        return gi1.transferByteBuffer(this.f, byteBuffer);
                    }
                    if (i2 == 3) {
                        this.f = enlargeApplicationBuffer(this.f);
                        return read(byteBuffer);
                    }
                    if (i2 == 4) {
                        closeConnection();
                        byteBuffer.clear();
                        return -1;
                    }
                    throw new IllegalStateException("Invalid SSL status: " + sSLEngineResultUnwrap.getStatus());
                } catch (SSLException e) {
                    this.a.error("SSLExcpetion during unwrap", (Throwable) e);
                    throw e;
                }
            }
        } else if (i < 0) {
            handleEndOfStream();
        }
        gi1.transferByteBuffer(this.f, byteBuffer);
        return i;
    }

    @Override // defpackage.eyh
    public int readMore(ByteBuffer byteBuffer) throws IOException {
        return read(byteBuffer);
    }

    @Override // java.nio.channels.WritableByteChannel
    public synchronized int write(ByteBuffer byteBuffer) throws IOException {
        int iWrite = 0;
        while (byteBuffer.hasRemaining()) {
            this.e.clear();
            SSLEngineResult sSLEngineResultWrap = this.c.wrap(byteBuffer, this.e);
            int i = a.a[sSLEngineResultWrap.getStatus().ordinal()];
            if (i == 1) {
                this.e.flip();
                while (this.e.hasRemaining()) {
                    iWrite += this.b.write(this.e);
                }
            } else {
                if (i == 2) {
                    throw new SSLException("Buffer underflow occured after a wrap. I don't think we should ever get here.");
                }
                if (i != 3) {
                    if (i == 4) {
                        closeConnection();
                        return 0;
                    }
                    throw new IllegalStateException("Invalid SSL status: " + sSLEngineResultWrap.getStatus());
                }
                this.e = enlargePacketBuffer(this.e);
            }
        }
        return iWrite;
    }

    @Override // defpackage.eyh
    public void writeMore() throws IOException {
    }
}
