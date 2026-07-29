package defpackage;

import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;

/* JADX INFO: loaded from: classes6.dex */
public class fca implements lj6 {
    public static final int n = -1;
    public static final int o = 5;
    public static final byte p = 0;
    public static final byte q = 1;
    public final d a;
    public vyh c;
    public final wyh h;
    public final chf i;
    public boolean j;
    public int k;
    public long m;
    public int b = -1;
    public mo2 d = l42.b.a;
    public boolean e = true;
    public final c f = new c();
    public final ByteBuffer g = ByteBuffer.allocate(5);
    public int l = -1;

    public interface d {
        void deliverFrame(@i1b vyh vyhVar, boolean z, boolean z2, int i);
    }

    public fca(d dVar, wyh wyhVar, chf chfVar) {
        this.a = (d) bqc.checkNotNull(dVar, "sink");
        this.h = (wyh) bqc.checkNotNull(wyhVar, "bufferAllocator");
        this.i = (chf) bqc.checkNotNull(chfVar, "statsTraceCtx");
    }

    private void commitToSink(boolean z, boolean z2) {
        vyh vyhVar = this.c;
        this.c = null;
        this.a.deliverFrame(vyhVar, z, z2, this.k);
        this.k = 0;
    }

    private int getKnownLength(InputStream inputStream) throws IOException {
        if ((inputStream instanceof zf8) || (inputStream instanceof ByteArrayInputStream)) {
            return inputStream.available();
        }
        return -1;
    }

    private void releaseBuffer() {
        vyh vyhVar = this.c;
        if (vyhVar != null) {
            vyhVar.release();
            this.c = null;
        }
    }

    private void verifyNotClosed() {
        if (isClosed()) {
            throw new IllegalStateException("Framer already closed");
        }
    }

    private void writeBufferChain(b bVar, boolean z) {
        int i = bVar.readableBytes();
        int i2 = this.b;
        if (i2 >= 0 && i > i2) {
            throw fhf.n.withDescription(String.format(Locale.US, "message too large %d > %d", Integer.valueOf(i), Integer.valueOf(this.b))).asRuntimeException();
        }
        this.g.clear();
        this.g.put(z ? (byte) 1 : (byte) 0).putInt(i);
        vyh vyhVarAllocate = this.h.allocate(5);
        vyhVarAllocate.write(this.g.array(), 0, this.g.position());
        if (i == 0) {
            this.c = vyhVarAllocate;
            return;
        }
        this.a.deliverFrame(vyhVarAllocate, false, false, this.k - 1);
        this.k = 1;
        List list = bVar.a;
        for (int i3 = 0; i3 < list.size() - 1; i3++) {
            this.a.deliverFrame((vyh) list.get(i3), false, false, 0);
        }
        this.c = (vyh) list.get(list.size() - 1);
        this.m = i;
    }

    private int writeCompressed(InputStream inputStream, int i) throws IOException {
        b bVar = new b();
        OutputStream outputStreamCompress = this.d.compress(bVar);
        try {
            int iWriteToOutputStream = writeToOutputStream(inputStream, outputStreamCompress);
            outputStreamCompress.close();
            int i2 = this.b;
            if (i2 >= 0 && iWriteToOutputStream > i2) {
                throw fhf.n.withDescription(String.format(Locale.US, "message too large %d > %d", Integer.valueOf(iWriteToOutputStream), Integer.valueOf(this.b))).asRuntimeException();
            }
            writeBufferChain(bVar, true);
            return iWriteToOutputStream;
        } catch (Throwable th) {
            outputStreamCompress.close();
            throw th;
        }
    }

    private int writeKnownLengthUncompressed(InputStream inputStream, int i) throws IOException {
        int i2 = this.b;
        if (i2 >= 0 && i > i2) {
            throw fhf.n.withDescription(String.format(Locale.US, "message too large %d > %d", Integer.valueOf(i), Integer.valueOf(this.b))).asRuntimeException();
        }
        this.g.clear();
        this.g.put((byte) 0).putInt(i);
        if (this.c == null) {
            this.c = this.h.allocate(this.g.position() + i);
        }
        writeRaw(this.g.array(), 0, this.g.position());
        return writeToOutputStream(inputStream, this.f);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void writeRaw(byte[] bArr, int i, int i2) {
        while (i2 > 0) {
            vyh vyhVar = this.c;
            if (vyhVar != null && vyhVar.writableBytes() == 0) {
                commitToSink(false, false);
            }
            if (this.c == null) {
                this.c = this.h.allocate(i2);
            }
            int iMin = Math.min(i2, this.c.writableBytes());
            this.c.write(bArr, i, iMin);
            i += iMin;
            i2 -= iMin;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private static int writeToOutputStream(InputStream inputStream, OutputStream outputStream) throws IOException {
        if (inputStream instanceof lh4) {
            return ((lh4) inputStream).drainTo(outputStream);
        }
        long jCopy = si1.copy(inputStream, outputStream);
        bqc.checkArgument(jCopy <= 2147483647L, "Message size overflow: %s", jCopy);
        return (int) jCopy;
    }

    private int writeUncompressed(InputStream inputStream, int i) throws IOException {
        if (i != -1) {
            this.m = i;
            return writeKnownLengthUncompressed(inputStream, i);
        }
        b bVar = new b();
        int iWriteToOutputStream = writeToOutputStream(inputStream, bVar);
        writeBufferChain(bVar, false);
        return iWriteToOutputStream;
    }

    @Override // defpackage.lj6
    public void close() {
        if (isClosed()) {
            return;
        }
        this.j = true;
        vyh vyhVar = this.c;
        if (vyhVar != null && vyhVar.readableBytes() == 0) {
            releaseBuffer();
        }
        commitToSink(true, true);
    }

    @Override // defpackage.lj6
    public void dispose() {
        this.j = true;
        releaseBuffer();
    }

    @Override // defpackage.lj6
    public void flush() {
        vyh vyhVar = this.c;
        if (vyhVar == null || vyhVar.readableBytes() <= 0) {
            return;
        }
        commitToSink(false, true);
    }

    @Override // defpackage.lj6
    public boolean isClosed() {
        return this.j;
    }

    @Override // defpackage.lj6
    public void setMaxOutboundMessageSize(int i) {
        bqc.checkState(this.b == -1, "max size already set");
        this.b = i;
    }

    @Override // defpackage.lj6
    public void writePayload(InputStream inputStream) {
        verifyNotClosed();
        this.k++;
        int i = this.l + 1;
        this.l = i;
        this.m = 0L;
        this.i.outboundMessage(i);
        boolean z = this.e && this.d != l42.b.a;
        try {
            int knownLength = getKnownLength(inputStream);
            int iWriteUncompressed = (knownLength == 0 || !z) ? writeUncompressed(inputStream, knownLength) : writeCompressed(inputStream, knownLength);
            if (knownLength != -1 && iWriteUncompressed != knownLength) {
                throw fhf.s.withDescription(String.format("Message length inaccurate %s != %s", Integer.valueOf(iWriteUncompressed), Integer.valueOf(knownLength))).asRuntimeException();
            }
            long j = iWriteUncompressed;
            this.i.outboundUncompressedSize(j);
            this.i.outboundWireSize(this.m);
            this.i.outboundMessageSent(this.l, this.m, j);
        } catch (IOException e) {
            throw fhf.s.withDescription("Failed to frame message").withCause(e).asRuntimeException();
        } catch (nhf e2) {
            throw e2;
        } catch (RuntimeException e3) {
            throw fhf.s.withDescription("Failed to frame message").withCause(e3).asRuntimeException();
        }
    }

    public class c extends OutputStream {
        private c() {
        }

        @Override // java.io.OutputStream
        public void write(int i) {
            write(new byte[]{(byte) i}, 0, 1);
        }

        @Override // java.io.OutputStream
        public void write(byte[] bArr, int i, int i2) {
            fca.this.writeRaw(bArr, i, i2);
        }
    }

    @Override // defpackage.lj6
    public fca setCompressor(mo2 mo2Var) {
        this.d = (mo2) bqc.checkNotNull(mo2Var, "Can't pass an empty compressor");
        return this;
    }

    @Override // defpackage.lj6
    public fca setMessageCompression(boolean z) {
        this.e = z;
        return this;
    }

    public final class b extends OutputStream {
        public final List<vyh> a;
        public vyh b;

        private b() {
            this.a = new ArrayList();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public int readableBytes() {
            Iterator<vyh> it = this.a.iterator();
            int i = 0;
            while (it.hasNext()) {
                i += it.next().readableBytes();
            }
            return i;
        }

        @Override // java.io.OutputStream
        public void write(int i) throws IOException {
            vyh vyhVar = this.b;
            if (vyhVar == null || vyhVar.writableBytes() <= 0) {
                write(new byte[]{(byte) i}, 0, 1);
            } else {
                this.b.write((byte) i);
            }
        }

        @Override // java.io.OutputStream
        public void write(byte[] bArr, int i, int i2) {
            if (this.b == null) {
                vyh vyhVarAllocate = fca.this.h.allocate(i2);
                this.b = vyhVarAllocate;
                this.a.add(vyhVarAllocate);
            }
            while (i2 > 0) {
                int iMin = Math.min(i2, this.b.writableBytes());
                if (iMin == 0) {
                    vyh vyhVarAllocate2 = fca.this.h.allocate(Math.max(i2, this.b.readableBytes() * 2));
                    this.b = vyhVarAllocate2;
                    this.a.add(vyhVarAllocate2);
                } else {
                    this.b.write(bArr, i, iMin);
                    i += iMin;
                    i2 -= iMin;
                }
            }
        }
    }
}
