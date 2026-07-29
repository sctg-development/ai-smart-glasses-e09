package defpackage;

import java.io.Closeable;
import java.io.FilterInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.Locale;
import java.util.zip.DataFormatException;

/* JADX INFO: loaded from: classes6.dex */
@kza
public class cca implements Closeable, nw3 {
    public static final int i1 = 5;
    public static final int j1 = 1;
    public static final int k1 = 254;
    public static final int l1 = 2097152;
    public int C;
    public boolean L;
    public en2 M;
    public long Q;
    public int Z;
    public b a;
    public int b;
    public final chf c;
    public final brg d;
    public fk3 e;
    public j17 f;
    public byte[] m;
    public e F = e.HEADER;
    public int H = 5;
    public en2 N = new en2();
    public boolean X = false;
    public int Y = -1;
    public boolean g1 = false;
    public volatile boolean h1 = false;

    public static /* synthetic */ class a {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[e.values().length];
            a = iArr;
            try {
                iArr[e.HEADER.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[e.BODY.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    public interface b {
        void bytesRead(int i);

        void deframeFailed(Throwable th);

        void deframerClosed(boolean z);

        void messagesAvailable(pif.a aVar);
    }

    public static class c implements pif.a {
        public InputStream a;

        public /* synthetic */ c(InputStream inputStream, a aVar) {
            this(inputStream);
        }

        @Override // pif.a
        @i1b
        public InputStream next() {
            InputStream inputStream = this.a;
            this.a = null;
            return inputStream;
        }

        private c(InputStream inputStream) {
            this.a = inputStream;
        }
    }

    public enum e {
        HEADER,
        BODY
    }

    public cca(b bVar, fk3 fk3Var, int i, chf chfVar, brg brgVar) {
        this.a = (b) bqc.checkNotNull(bVar, "sink");
        this.e = (fk3) bqc.checkNotNull(fk3Var, "decompressor");
        this.b = i;
        this.c = (chf) bqc.checkNotNull(chfVar, "statsTraceCtx");
        this.d = (brg) bqc.checkNotNull(brgVar, "transportTracer");
    }

    private void deliver() {
        if (this.X) {
            return;
        }
        this.X = true;
        while (!this.h1 && this.Q > 0 && readRequiredBytes()) {
            try {
                int i = a.a[this.F.ordinal()];
                if (i == 1) {
                    processHeader();
                } else {
                    if (i != 2) {
                        throw new AssertionError("Invalid state: " + this.F);
                    }
                    processBody();
                    this.Q--;
                }
            } catch (Throwable th) {
                this.X = false;
                throw th;
            }
        }
        if (this.h1) {
            close();
            this.X = false;
        } else {
            if (this.g1 && isStalled()) {
                close();
            }
            this.X = false;
        }
    }

    private InputStream getCompressedBody() {
        fk3 fk3Var = this.e;
        if (fk3Var == l42.b.a) {
            throw fhf.s.withDescription("Can't decode compressed gRPC message as compression not configured").asRuntimeException();
        }
        try {
            return new d(fk3Var.decompress(a9d.openStream(this.M, true)), this.b, this.c);
        } catch (IOException e2) {
            throw new RuntimeException(e2);
        }
    }

    private InputStream getUncompressedBody() {
        this.c.inboundUncompressedSize(this.M.readableBytes());
        return a9d.openStream(this.M, true);
    }

    private boolean isClosedOrScheduledToClose() {
        return isClosed() || this.g1;
    }

    private boolean isStalled() {
        j17 j17Var = this.f;
        if (j17Var != null) {
            return j17Var.m();
        }
        return this.N.readableBytes() == 0;
    }

    private void processBody() {
        this.c.inboundMessageRead(this.Y, this.Z, -1L);
        this.Z = 0;
        InputStream compressedBody = this.L ? getCompressedBody() : getUncompressedBody();
        this.M.touch();
        this.M = null;
        this.a.messagesAvailable(new c(compressedBody, null));
        this.F = e.HEADER;
        this.H = 5;
    }

    private void processHeader() {
        int unsignedByte = this.M.readUnsignedByte();
        if ((unsignedByte & 254) != 0) {
            throw fhf.s.withDescription("gRPC frame header malformed: reserved bits not zero").asRuntimeException();
        }
        this.L = (unsignedByte & 1) != 0;
        int i = this.M.readInt();
        this.H = i;
        if (i < 0 || i > this.b) {
            throw fhf.n.withDescription(String.format(Locale.US, "gRPC message exceeds maximum size %d: %d", Integer.valueOf(this.b), Integer.valueOf(this.H))).asRuntimeException();
        }
        int i2 = this.Y + 1;
        this.Y = i2;
        this.c.inboundMessage(i2);
        this.d.reportMessageReceived();
        this.F = e.BODY;
    }

    private boolean readRequiredBytes() throws Throwable {
        int iJ;
        int i = 0;
        try {
            if (this.M == null) {
                this.M = new en2();
            }
            int i2 = 0;
            iJ = 0;
            while (true) {
                try {
                    int i3 = this.H - this.M.readableBytes();
                    if (i3 <= 0) {
                        if (i2 <= 0) {
                            return true;
                        }
                        this.a.bytesRead(i2);
                        if (this.F != e.BODY) {
                            return true;
                        }
                        if (this.f != null) {
                            this.c.inboundWireSize(iJ);
                            this.Z += iJ;
                            return true;
                        }
                        this.c.inboundWireSize(i2);
                        this.Z += i2;
                        return true;
                    }
                    if (this.f != null) {
                        try {
                            byte[] bArr = this.m;
                            if (bArr == null || this.C == bArr.length) {
                                this.m = new byte[Math.min(i3, 2097152)];
                                this.C = 0;
                            }
                            int iL = this.f.l(this.m, this.C, Math.min(i3, this.m.length - this.C));
                            i2 += this.f.i();
                            iJ += this.f.j();
                            if (iL == 0) {
                                if (i2 > 0) {
                                    this.a.bytesRead(i2);
                                    if (this.F == e.BODY) {
                                        if (this.f != null) {
                                            this.c.inboundWireSize(iJ);
                                            this.Z += iJ;
                                        } else {
                                            this.c.inboundWireSize(i2);
                                            this.Z += i2;
                                        }
                                    }
                                }
                                return false;
                            }
                            this.M.addBuffer(a9d.wrap(this.m, this.C, iL));
                            this.C += iL;
                        } catch (IOException e2) {
                            throw new RuntimeException(e2);
                        } catch (DataFormatException e3) {
                            throw new RuntimeException(e3);
                        }
                    } else {
                        if (this.N.readableBytes() == 0) {
                            if (i2 > 0) {
                                this.a.bytesRead(i2);
                                if (this.F == e.BODY) {
                                    if (this.f != null) {
                                        this.c.inboundWireSize(iJ);
                                        this.Z += iJ;
                                    } else {
                                        this.c.inboundWireSize(i2);
                                        this.Z += i2;
                                    }
                                }
                            }
                            return false;
                        }
                        int iMin = Math.min(i3, this.N.readableBytes());
                        i2 += iMin;
                        this.M.addBuffer(this.N.readBytes(iMin));
                    }
                } catch (Throwable th) {
                    int i4 = i2;
                    th = th;
                    i = i4;
                    if (i > 0) {
                        this.a.bytesRead(i);
                        if (this.F == e.BODY) {
                            if (this.f != null) {
                                this.c.inboundWireSize(iJ);
                                this.Z += iJ;
                            } else {
                                this.c.inboundWireSize(i);
                                this.Z += i;
                            }
                        }
                    }
                    throw th;
                }
            }
        } catch (Throwable th2) {
            th = th2;
            iJ = 0;
        }
    }

    public boolean a() {
        return this.Q != 0;
    }

    public void b(b bVar) {
        this.a = bVar;
    }

    public void c() {
        this.h1 = true;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable, defpackage.nw3
    public void close() {
        if (isClosed()) {
            return;
        }
        en2 en2Var = this.M;
        boolean z = en2Var != null && en2Var.readableBytes() > 0;
        try {
            j17 j17Var = this.f;
            if (j17Var != null) {
                boolean z2 = z || j17Var.k();
                this.f.close();
                z = z2;
            }
            en2 en2Var2 = this.N;
            if (en2Var2 != null) {
                en2Var2.close();
            }
            en2 en2Var3 = this.M;
            if (en2Var3 != null) {
                en2Var3.close();
            }
            this.f = null;
            this.N = null;
            this.M = null;
            this.a.deframerClosed(z);
        } catch (Throwable th) {
            this.f = null;
            this.N = null;
            this.M = null;
            throw th;
        }
    }

    @Override // defpackage.nw3
    public void closeWhenComplete() {
        if (isClosed()) {
            return;
        }
        if (isStalled()) {
            close();
        } else {
            this.g1 = true;
        }
    }

    @Override // defpackage.nw3
    public void deframe(z8d z8dVar) throws Throwable {
        bqc.checkNotNull(z8dVar, "data");
        boolean z = true;
        try {
            if (isClosedOrScheduledToClose()) {
                z8dVar.close();
                return;
            }
            j17 j17Var = this.f;
            if (j17Var != null) {
                j17Var.h(z8dVar);
            } else {
                this.N.addBuffer(z8dVar);
            }
            try {
                deliver();
            } catch (Throwable th) {
                th = th;
                z = false;
                if (z) {
                    z8dVar.close();
                }
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }

    public boolean isClosed() {
        return this.N == null && this.f == null;
    }

    @Override // defpackage.nw3
    public void request(int i) {
        bqc.checkArgument(i > 0, "numMessages must be > 0");
        if (isClosed()) {
            return;
        }
        this.Q += (long) i;
        deliver();
    }

    @Override // defpackage.nw3
    public void setDecompressor(fk3 fk3Var) {
        bqc.checkState(this.f == null, "Already set full stream decompressor");
        this.e = (fk3) bqc.checkNotNull(fk3Var, "Can't pass an empty decompressor");
    }

    @Override // defpackage.nw3
    public void setFullStreamDecompressor(j17 j17Var) {
        bqc.checkState(this.e == l42.b.a, "per-message decompressor already set");
        bqc.checkState(this.f == null, "full stream decompressor already set");
        this.f = (j17) bqc.checkNotNull(j17Var, "Can't pass a null full stream decompressor");
        this.N = null;
    }

    @Override // defpackage.nw3
    public void setMaxInboundMessageSize(int i) {
        this.b = i;
    }

    @nkh
    public static final class d extends FilterInputStream {
        public final int a;
        public final chf b;
        public long c;
        public long d;
        public long e;

        public d(InputStream inputStream, int i, chf chfVar) {
            super(inputStream);
            this.e = -1L;
            this.a = i;
            this.b = chfVar;
        }

        private void reportCount() {
            long j = this.d;
            long j2 = this.c;
            if (j > j2) {
                this.b.inboundUncompressedSize(j - j2);
                this.c = this.d;
            }
        }

        private void verifySize() {
            if (this.d <= this.a) {
                return;
            }
            throw fhf.n.withDescription("Decompressed gRPC message exceeds maximum size " + this.a).asRuntimeException();
        }

        @Override // java.io.FilterInputStream, java.io.InputStream
        public synchronized void mark(int i) {
            ((FilterInputStream) this).in.mark(i);
            this.e = this.d;
        }

        @Override // java.io.FilterInputStream, java.io.InputStream
        public int read() throws IOException {
            int i = ((FilterInputStream) this).in.read();
            if (i != -1) {
                this.d++;
            }
            verifySize();
            reportCount();
            return i;
        }

        @Override // java.io.FilterInputStream, java.io.InputStream
        public synchronized void reset() throws IOException {
            if (!((FilterInputStream) this).in.markSupported()) {
                throw new IOException("Mark not supported");
            }
            if (this.e == -1) {
                throw new IOException("Mark not set");
            }
            ((FilterInputStream) this).in.reset();
            this.d = this.e;
        }

        @Override // java.io.FilterInputStream, java.io.InputStream
        public long skip(long j) throws IOException {
            long jSkip = ((FilterInputStream) this).in.skip(j);
            this.d += jSkip;
            verifySize();
            reportCount();
            return jSkip;
        }

        @Override // java.io.FilterInputStream, java.io.InputStream
        public int read(byte[] bArr, int i, int i2) throws IOException {
            int i3 = ((FilterInputStream) this).in.read(bArr, i, i2);
            if (i3 != -1) {
                this.d += (long) i3;
            }
            verifySize();
            reportCount();
            return i3;
        }
    }
}
