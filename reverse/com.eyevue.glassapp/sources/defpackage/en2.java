package defpackage;

import java.io.IOException;
import java.io.OutputStream;
import java.nio.ByteBuffer;
import java.nio.InvalidMarkException;
import java.util.ArrayDeque;
import java.util.Deque;
import java.util.Iterator;
import java.util.Queue;

/* JADX INFO: loaded from: classes6.dex */
public class en2 extends h4 {
    public final Deque<z8d> a;
    public Deque<z8d> b;
    public int c;
    public final Queue<z8d> d;
    public boolean e;
    public static final f<Void> f = new a();
    public static final f<Void> m = new b();
    public static final f<byte[]> C = new c();
    public static final f<ByteBuffer> F = new d();
    public static final g<OutputStream> H = new e();

    public class a implements f<Void> {
        @Override // en2.f, en2.g
        public int read(z8d z8dVar, int i, Void r3, int i2) {
            return z8dVar.readUnsignedByte();
        }
    }

    public class b implements f<Void> {
        @Override // en2.f, en2.g
        public int read(z8d z8dVar, int i, Void r3, int i2) {
            z8dVar.skipBytes(i);
            return 0;
        }
    }

    public class c implements f<byte[]> {
        @Override // en2.f, en2.g
        public int read(z8d z8dVar, int i, byte[] bArr, int i2) {
            z8dVar.readBytes(bArr, i2, i);
            return i2 + i;
        }
    }

    public class d implements f<ByteBuffer> {
        @Override // en2.f, en2.g
        public int read(z8d z8dVar, int i, ByteBuffer byteBuffer, int i2) {
            int iLimit = byteBuffer.limit();
            byteBuffer.limit(byteBuffer.position() + i);
            z8dVar.readBytes(byteBuffer);
            byteBuffer.limit(iLimit);
            return 0;
        }
    }

    public class e implements g<OutputStream> {
        @Override // en2.g
        public int read(z8d z8dVar, int i, OutputStream outputStream, int i2) throws IOException {
            z8dVar.readBytes(outputStream, i);
            return 0;
        }
    }

    public interface f<T> extends g<T> {
        @Override // en2.g
        int read(z8d z8dVar, int i, T t, int i2);
    }

    public interface g<T> {
        int read(z8d z8dVar, int i, T t, int i2) throws IOException;
    }

    public en2(int i) {
        this.d = new ArrayDeque(2);
        this.a = new ArrayDeque(i);
    }

    private void advanceBuffer() {
        if (!this.e) {
            this.a.remove().close();
            return;
        }
        this.b.add(this.a.remove());
        z8d z8dVarPeek = this.a.peek();
        if (z8dVarPeek != null) {
            z8dVarPeek.mark();
        }
    }

    private void advanceBufferIfNecessary() {
        if (this.a.peek().readableBytes() == 0) {
            advanceBuffer();
        }
    }

    private void enqueueBuffer(z8d z8dVar) {
        if (!(z8dVar instanceof en2)) {
            this.a.add(z8dVar);
            this.c += z8dVar.readableBytes();
            return;
        }
        en2 en2Var = (en2) z8dVar;
        while (!en2Var.a.isEmpty()) {
            this.a.add(en2Var.a.remove());
        }
        this.c += en2Var.c;
        en2Var.c = 0;
        en2Var.close();
    }

    private <T> int execute(g<T> gVar, int i, T t, int i2) throws IOException {
        a(i);
        if (!this.a.isEmpty()) {
            advanceBufferIfNecessary();
        }
        while (i > 0 && !this.a.isEmpty()) {
            z8d z8dVarPeek = this.a.peek();
            int iMin = Math.min(i, z8dVarPeek.readableBytes());
            i2 = gVar.read(z8dVarPeek, iMin, t, i2);
            i -= iMin;
            this.c -= iMin;
            advanceBufferIfNecessary();
        }
        if (i <= 0) {
            return i2;
        }
        throw new AssertionError("Failed executing read operation");
    }

    private <T> int executeNoThrow(f<T> fVar, int i, T t, int i2) {
        try {
            return execute(fVar, i, t, i2);
        } catch (IOException e2) {
            throw new AssertionError(e2);
        }
    }

    public void addBuffer(z8d z8dVar) {
        boolean z = this.e && this.a.isEmpty();
        enqueueBuffer(z8dVar);
        if (z) {
            this.a.peek().mark();
        }
    }

    @Override // defpackage.h4, defpackage.z8d
    public boolean byteBufferSupported() {
        Iterator<z8d> it = this.a.iterator();
        while (it.hasNext()) {
            if (!it.next().byteBufferSupported()) {
                return false;
            }
        }
        return true;
    }

    @Override // defpackage.h4, defpackage.z8d, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        while (!this.a.isEmpty()) {
            this.a.remove().close();
        }
        if (this.b != null) {
            while (!this.b.isEmpty()) {
                this.b.remove().close();
            }
        }
    }

    @Override // defpackage.h4, defpackage.z8d
    @i1b
    public ByteBuffer getByteBuffer() {
        if (this.a.isEmpty()) {
            return null;
        }
        return this.a.peek().getByteBuffer();
    }

    @Override // defpackage.h4, defpackage.z8d
    public void mark() {
        if (this.b == null) {
            this.b = new ArrayDeque(Math.min(this.a.size(), 16));
        }
        while (!this.b.isEmpty()) {
            this.b.remove().close();
        }
        this.e = true;
        z8d z8dVarPeek = this.a.peek();
        if (z8dVarPeek != null) {
            z8dVarPeek.mark();
        }
    }

    @Override // defpackage.h4, defpackage.z8d
    public boolean markSupported() {
        Iterator<z8d> it = this.a.iterator();
        while (it.hasNext()) {
            if (!it.next().markSupported()) {
                return false;
            }
        }
        return true;
    }

    @Override // defpackage.z8d
    public void readBytes(byte[] bArr, int i, int i2) {
        executeNoThrow(C, i2, bArr, i);
    }

    @Override // defpackage.z8d
    public int readUnsignedByte() {
        return executeNoThrow(f, 1, null, 0);
    }

    @Override // defpackage.z8d
    public int readableBytes() {
        return this.c;
    }

    @Override // defpackage.h4, defpackage.z8d
    public void reset() {
        if (!this.e) {
            throw new InvalidMarkException();
        }
        z8d z8dVarPeek = this.a.peek();
        if (z8dVarPeek != null) {
            int i = z8dVarPeek.readableBytes();
            z8dVarPeek.reset();
            this.c += z8dVarPeek.readableBytes() - i;
        }
        while (true) {
            z8d z8dVarPollLast = this.b.pollLast();
            if (z8dVarPollLast == null) {
                return;
            }
            z8dVarPollLast.reset();
            this.a.addFirst(z8dVarPollLast);
            this.c += z8dVarPollLast.readableBytes();
        }
    }

    @Override // defpackage.z8d
    public void skipBytes(int i) {
        executeNoThrow(m, i, null, 0);
    }

    @Override // defpackage.z8d
    public void readBytes(ByteBuffer byteBuffer) {
        executeNoThrow(F, byteBuffer.remaining(), byteBuffer, 0);
    }

    @Override // defpackage.z8d
    public void readBytes(OutputStream outputStream, int i) throws IOException {
        execute(H, i, outputStream, 0);
    }

    public en2() {
        this.d = new ArrayDeque(2);
        this.a = new ArrayDeque();
    }

    public void readBytes(en2 en2Var, int i) {
        a(i);
        this.c -= i;
        while (i > 0) {
            z8d z8dVarPeek = this.d.peek();
            if (z8dVarPeek.readableBytes() > i) {
                en2Var.addBuffer(z8dVarPeek.readBytes(i));
                i = 0;
            } else {
                en2Var.addBuffer(this.d.poll());
                i -= z8dVarPeek.readableBytes();
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:26:0x0062, code lost:
    
        r1 = r1;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v2 */
    /* JADX WARN: Type inference failed for: r0v3, types: [z8d] */
    /* JADX WARN: Type inference failed for: r0v4 */
    /* JADX WARN: Type inference failed for: r0v5 */
    /* JADX WARN: Type inference failed for: r0v6, types: [z8d] */
    /* JADX WARN: Type inference failed for: r0v7 */
    /* JADX WARN: Type inference failed for: r0v8 */
    /* JADX WARN: Type inference failed for: r0v9 */
    /* JADX WARN: Type inference failed for: r1v0 */
    /* JADX WARN: Type inference failed for: r1v1 */
    /* JADX WARN: Type inference failed for: r1v2, types: [en2] */
    /* JADX WARN: Type inference failed for: r1v3, types: [en2] */
    /* JADX WARN: Type inference failed for: r1v4 */
    /* JADX WARN: Type inference failed for: r1v5 */
    /* JADX WARN: Type inference failed for: r1v6 */
    /* JADX WARN: Type inference failed for: r1v7 */
    @Override // defpackage.z8d
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public defpackage.z8d readBytes(int r7) {
        /*
            r6 = this;
            if (r7 > 0) goto L7
            z8d r7 = defpackage.a9d.empty()
            return r7
        L7:
            r6.a(r7)
            int r0 = r6.c
            int r0 = r0 - r7
            r6.c = r0
            r0 = 0
            r1 = r0
        L11:
            java.util.Deque<z8d> r2 = r6.a
            java.lang.Object r2 = r2.peek()
            z8d r2 = (defpackage.z8d) r2
            int r3 = r2.readableBytes()
            if (r3 <= r7) goto L25
            z8d r7 = r2.readBytes(r7)
            r2 = 0
            goto L3d
        L25:
            boolean r4 = r6.e
            if (r4 == 0) goto L31
            z8d r2 = r2.readBytes(r3)
            r6.advanceBuffer()
            goto L39
        L31:
            java.util.Deque<z8d> r2 = r6.a
            java.lang.Object r2 = r2.poll()
            z8d r2 = (defpackage.z8d) r2
        L39:
            int r7 = r7 - r3
            r5 = r2
            r2 = r7
            r7 = r5
        L3d:
            if (r0 != 0) goto L41
            r0 = r7
            goto L60
        L41:
            if (r1 != 0) goto L5d
            en2 r1 = new en2
            r3 = 2
            if (r2 != 0) goto L49
            goto L56
        L49:
            java.util.Deque<z8d> r4 = r6.a
            int r4 = r4.size()
            int r4 = r4 + r3
            r3 = 16
            int r3 = java.lang.Math.min(r4, r3)
        L56:
            r1.<init>(r3)
            r1.addBuffer(r0)
            r0 = r1
        L5d:
            r1.addBuffer(r7)
        L60:
            if (r2 > 0) goto L63
            return r0
        L63:
            r7 = r2
            goto L11
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.en2.readBytes(int):z8d");
    }
}
