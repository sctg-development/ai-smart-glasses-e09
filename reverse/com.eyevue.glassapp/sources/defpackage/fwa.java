package defpackage;

import java.io.IOException;
import java.io.InputStream;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.OutputStream;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.InvalidMarkException;
import java.nio.charset.Charset;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public final class fwa extends ui1.i {
    public final ByteBuffer F;

    public fwa(ByteBuffer buffer) {
        cx7.b(buffer, "buffer");
        this.F = buffer.slice().order(ByteOrder.nativeOrder());
    }

    private void readObject(ObjectInputStream in) throws IOException {
        throw new InvalidObjectException("NioByteString instances are not to be serialized directly");
    }

    private ByteBuffer slice(int beginIndex, int endIndex) {
        if (beginIndex < this.F.position() || endIndex > this.F.limit() || beginIndex > endIndex) {
            throw new IllegalArgumentException(String.format("Invalid indices [%d, %d]", Integer.valueOf(beginIndex), Integer.valueOf(endIndex)));
        }
        ByteBuffer byteBufferSlice = this.F.slice();
        v58.e(byteBufferSlice, beginIndex - this.F.position());
        v58.c(byteBufferSlice, endIndex - this.F.position());
        return byteBufferSlice;
    }

    private Object writeReplace() {
        return ui1.copyFrom(this.F.slice());
    }

    @Override // defpackage.ui1
    public ByteBuffer asReadOnlyByteBuffer() {
        return this.F.asReadOnlyBuffer();
    }

    @Override // defpackage.ui1
    public List<ByteBuffer> asReadOnlyByteBufferList() {
        return Collections.singletonList(asReadOnlyByteBuffer());
    }

    @Override // defpackage.ui1
    public byte byteAt(int index) {
        try {
            return this.F.get(index);
        } catch (ArrayIndexOutOfBoundsException e) {
            throw e;
        } catch (IndexOutOfBoundsException e2) {
            throw new ArrayIndexOutOfBoundsException(e2.getMessage());
        }
    }

    @Override // defpackage.ui1
    public void copyTo(ByteBuffer target) {
        target.put(this.F.slice());
    }

    @Override // defpackage.ui1
    public void d(byte[] target, int sourceOffset, int targetOffset, int numberToCopy) {
        ByteBuffer byteBufferSlice = this.F.slice();
        v58.e(byteBufferSlice, sourceOffset);
        byteBufferSlice.get(target, targetOffset, numberToCopy);
    }

    @Override // defpackage.ui1
    public boolean equals(Object other) {
        if (other == this) {
            return true;
        }
        if (!(other instanceof ui1)) {
            return false;
        }
        ui1 ui1Var = (ui1) other;
        if (size() != ui1Var.size()) {
            return false;
        }
        if (size() == 0) {
            return true;
        }
        if (other instanceof fwa) {
            return this.F.equals(((fwa) other).F);
        }
        return other instanceof usd ? other.equals(this) : this.F.equals(ui1Var.asReadOnlyByteBuffer());
    }

    @Override // defpackage.ui1
    public int h(int h, int offset, int length) {
        for (int i = offset; i < offset + length; i++) {
            h = (h * 31) + this.F.get(i);
        }
        return h;
    }

    @Override // defpackage.ui1
    public int i(int state, int offset, int length) {
        return y7h.o(state, this.F, offset, length + offset);
    }

    @Override // defpackage.ui1
    public byte internalByteAt(int index) {
        return byteAt(index);
    }

    @Override // defpackage.ui1
    public boolean isValidUtf8() {
        return y7h.l(this.F);
    }

    @Override // defpackage.ui1
    public String k(Charset charset) {
        byte[] byteArray;
        int length;
        int iArrayOffset;
        if (this.F.hasArray()) {
            byteArray = this.F.array();
            iArrayOffset = this.F.arrayOffset() + this.F.position();
            length = this.F.remaining();
        } else {
            byteArray = toByteArray();
            length = byteArray.length;
            iArrayOffset = 0;
        }
        return new String(byteArray, iArrayOffset, length, charset);
    }

    @Override // defpackage.ui1
    public o42 newCodedInput() {
        return o42.c(this.F, true);
    }

    @Override // defpackage.ui1
    public InputStream newInput() {
        return new a();
    }

    @Override // defpackage.ui1
    public void o(li1 output) throws IOException {
        output.writeLazy(this.F.slice());
    }

    @Override // defpackage.ui1
    public void q(OutputStream out, int sourceOffset, int numberToWrite) throws IOException {
        if (!this.F.hasArray()) {
            hi1.b(slice(sourceOffset, numberToWrite + sourceOffset), out);
        } else {
            out.write(this.F.array(), this.F.arrayOffset() + this.F.position() + sourceOffset, numberToWrite);
        }
    }

    @Override // ui1.i
    public boolean s(ui1 other, int offset, int length) {
        return substring(0, length).equals(other.substring(offset, length + offset));
    }

    @Override // defpackage.ui1
    public int size() {
        return this.F.remaining();
    }

    @Override // defpackage.ui1
    public ui1 substring(int beginIndex, int endIndex) {
        try {
            return new fwa(slice(beginIndex, endIndex));
        } catch (ArrayIndexOutOfBoundsException e) {
            throw e;
        } catch (IndexOutOfBoundsException e2) {
            throw new ArrayIndexOutOfBoundsException(e2.getMessage());
        }
    }

    @Override // defpackage.ui1
    public void writeTo(OutputStream out) throws IOException {
        out.write(toByteArray());
    }

    public class a extends InputStream {
        public final ByteBuffer a;

        public a() {
            this.a = fwa.this.F.slice();
        }

        @Override // java.io.InputStream
        public int available() throws IOException {
            return this.a.remaining();
        }

        @Override // java.io.InputStream
        public void mark(int readlimit) {
            v58.d(this.a);
        }

        @Override // java.io.InputStream
        public boolean markSupported() {
            return true;
        }

        @Override // java.io.InputStream
        public int read() throws IOException {
            if (this.a.hasRemaining()) {
                return this.a.get() & 255;
            }
            return -1;
        }

        @Override // java.io.InputStream
        public void reset() throws IOException {
            try {
                v58.f(this.a);
            } catch (InvalidMarkException e) {
                throw new IOException(e);
            }
        }

        @Override // java.io.InputStream
        public int read(byte[] bytes, int off, int len) throws IOException {
            if (!this.a.hasRemaining()) {
                return -1;
            }
            int iMin = Math.min(len, this.a.remaining());
            this.a.get(bytes, off, iMin);
            return iMin;
        }
    }
}
