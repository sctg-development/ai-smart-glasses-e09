package defpackage;

import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.OutputStream;
import java.io.Serializable;
import java.io.UnsupportedEncodingException;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.InvalidMarkException;
import java.nio.charset.Charset;
import java.nio.charset.UnsupportedCharsetException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes3.dex */
@bw1
public abstract class vi1 implements Iterable<Byte>, Serializable {
    public static final Comparator<vi1> C;
    public static final int b = 128;
    public static final int c = 256;
    public static final int d = 8192;
    public static final vi1 e = new j(bx7.e);
    public static final f f;
    public static final int m = 255;
    private static final long serialVersionUID = 1;
    public int a = 0;

    public class a extends c {
        public int a = 0;
        public final int b;

        public a() {
            this.b = vi1.this.size();
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.a < this.b;
        }

        @Override // vi1.g
        public byte nextByte() {
            int i = this.a;
            if (i >= this.b) {
                throw new NoSuchElementException();
            }
            this.a = i + 1;
            return vi1.this.internalByteAt(i);
        }
    }

    public class b implements Comparator<vi1> {
        /* JADX WARN: Type inference failed for: r0v0, types: [java.util.Iterator, vi1$g] */
        /* JADX WARN: Type inference failed for: r1v0, types: [java.util.Iterator, vi1$g] */
        @Override // java.util.Comparator
        public int compare(vi1 former, vi1 latter) {
            ?? it = former.iterator();
            ?? it2 = latter.iterator();
            while (it.hasNext() && it2.hasNext()) {
                int iCompareTo = Integer.valueOf(vi1.toInt(it.nextByte())).compareTo(Integer.valueOf(vi1.toInt(it2.nextByte())));
                if (iCompareTo != 0) {
                    return iCompareTo;
                }
            }
            return Integer.valueOf(former.size()).compareTo(Integer.valueOf(latter.size()));
        }
    }

    public static abstract class c implements g {
        @Override // java.util.Iterator
        public final void remove() {
            throw new UnsupportedOperationException();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // java.util.Iterator
        public final Byte next() {
            return Byte.valueOf(nextByte());
        }
    }

    public static final class d implements f {
        private d() {
        }

        @Override // vi1.f
        public byte[] copyFrom(byte[] bytes, int offset, int size) {
            return Arrays.copyOfRange(bytes, offset, size + offset);
        }

        public /* synthetic */ d(a aVar) {
            this();
        }
    }

    public static final class e extends j {
        private static final long serialVersionUID = 1;
        public final int H;
        public final int L;

        public e(byte[] bytes, int offset, int length) {
            super(bytes);
            vi1.c(offset, offset + length, bytes.length);
            this.H = offset;
            this.L = length;
        }

        private void readObject(ObjectInputStream in) throws IOException {
            throw new InvalidObjectException("BoundedByteStream instances are not to be serialized directly");
        }

        @Override // vi1.j, defpackage.vi1
        public byte byteAt(int index) {
            vi1.b(index, size());
            return this.F[this.H + index];
        }

        @Override // vi1.j, defpackage.vi1
        public void d(byte[] target, int sourceOffset, int targetOffset, int numberToCopy) {
            System.arraycopy(this.F, u() + sourceOffset, target, targetOffset, numberToCopy);
        }

        @Override // vi1.j, defpackage.vi1
        public byte internalByteAt(int index) {
            return this.F[this.H + index];
        }

        @Override // vi1.j, defpackage.vi1
        public int size() {
            return this.L;
        }

        @Override // vi1.j
        public int u() {
            return this.H;
        }

        public Object writeReplace() {
            return vi1.n(toByteArray());
        }
    }

    public interface f {
        byte[] copyFrom(byte[] bytes, int offset, int size);
    }

    public interface g extends Iterator<Byte> {
        byte nextByte();
    }

    public static final class h {
        public final r42 a;
        public final byte[] b;

        public /* synthetic */ h(int i, a aVar) {
            this(i);
        }

        public vi1 build() {
            this.a.checkNoSpaceLeft();
            return new j(this.b);
        }

        public r42 getCodedOutput() {
            return this.a;
        }

        private h(int size) {
            byte[] bArr = new byte[size];
            this.b = bArr;
            this.a = r42.newInstance(bArr);
        }
    }

    public static abstract class i extends vi1 {
        private static final long serialVersionUID = 1;

        public /* synthetic */ i(a aVar) {
            this();
        }

        @Override // defpackage.vi1
        public final int e() {
            return 0;
        }

        @Override // defpackage.vi1
        public final boolean f() {
            return true;
        }

        @Override // defpackage.vi1, java.lang.Iterable
        public /* bridge */ /* synthetic */ Iterator<Byte> iterator() {
            return super.iterator();
        }

        @Override // defpackage.vi1
        public void s(mi1 byteOutput) throws IOException {
            p(byteOutput);
        }

        public abstract boolean t(vi1 other, int offset, int length);

        private i() {
        }
    }

    public static class j extends i {
        private static final long serialVersionUID = 1;
        public final byte[] F;

        public j(byte[] bytes) {
            super(null);
            bytes.getClass();
            this.F = bytes;
        }

        @Override // defpackage.vi1
        public final ByteBuffer asReadOnlyByteBuffer() {
            return ByteBuffer.wrap(this.F, u(), size()).asReadOnlyBuffer();
        }

        @Override // defpackage.vi1
        public final List<ByteBuffer> asReadOnlyByteBufferList() {
            return Collections.singletonList(asReadOnlyByteBuffer());
        }

        @Override // defpackage.vi1
        public byte byteAt(int index) {
            return this.F[index];
        }

        @Override // defpackage.vi1
        public final void copyTo(ByteBuffer target) {
            target.put(this.F, u(), size());
        }

        @Override // defpackage.vi1
        public void d(byte[] target, int sourceOffset, int targetOffset, int numberToCopy) {
            System.arraycopy(this.F, sourceOffset, target, targetOffset, numberToCopy);
        }

        @Override // defpackage.vi1
        public final boolean equals(Object other) {
            if (other == this) {
                return true;
            }
            if (!(other instanceof vi1) || size() != ((vi1) other).size()) {
                return false;
            }
            if (size() == 0) {
                return true;
            }
            if (!(other instanceof j)) {
                return other.equals(this);
            }
            j jVar = (j) other;
            int iK = k();
            int iK2 = jVar.k();
            if (iK == 0 || iK2 == 0 || iK == iK2) {
                return t(jVar, 0, size());
            }
            return false;
        }

        @Override // defpackage.vi1
        public final int i(int h, int offset, int length) {
            return bx7.e(h, this.F, u() + offset, length);
        }

        @Override // defpackage.vi1
        public byte internalByteAt(int index) {
            return this.F[index];
        }

        @Override // defpackage.vi1
        public final boolean isValidUtf8() {
            int iU = u();
            return u7h.n(this.F, iU, size() + iU);
        }

        @Override // defpackage.vi1
        public final int j(int state, int offset, int length) {
            int iU = u() + offset;
            return u7h.p(state, this.F, iU, length + iU);
        }

        @Override // defpackage.vi1
        public final String l(Charset charset) {
            return new String(this.F, u(), size(), charset);
        }

        @Override // defpackage.vi1
        public final n42 newCodedInput() {
            return n42.d(this.F, u(), size(), true);
        }

        @Override // defpackage.vi1
        public final InputStream newInput() {
            return new ByteArrayInputStream(this.F, u(), size());
        }

        @Override // defpackage.vi1
        public final void p(mi1 output) throws IOException {
            output.writeLazy(this.F, u(), size());
        }

        @Override // defpackage.vi1
        public final void r(OutputStream outputStream, int sourceOffset, int numberToWrite) throws IOException {
            outputStream.write(this.F, u() + sourceOffset, numberToWrite);
        }

        @Override // defpackage.vi1
        public int size() {
            return this.F.length;
        }

        @Override // defpackage.vi1
        public final vi1 substring(int beginIndex, int endIndex) {
            int iC = vi1.c(beginIndex, endIndex, size());
            return iC == 0 ? vi1.e : new e(this.F, u() + beginIndex, iC);
        }

        @Override // vi1.i
        public final boolean t(vi1 other, int offset, int length) {
            if (length > other.size()) {
                throw new IllegalArgumentException("Length too large: " + length + size());
            }
            int i = offset + length;
            if (i > other.size()) {
                throw new IllegalArgumentException("Ran off end of other: " + offset + ", " + length + ", " + other.size());
            }
            if (!(other instanceof j)) {
                return other.substring(offset, i).equals(substring(0, length));
            }
            j jVar = (j) other;
            byte[] bArr = this.F;
            byte[] bArr2 = jVar.F;
            int iU = u() + length;
            int iU2 = u();
            int iU3 = jVar.u() + offset;
            while (iU2 < iU) {
                if (bArr[iU2] != bArr2[iU3]) {
                    return false;
                }
                iU2++;
                iU3++;
            }
            return true;
        }

        public int u() {
            return 0;
        }

        @Override // defpackage.vi1
        public final void writeTo(OutputStream outputStream) throws IOException {
            outputStream.write(toByteArray());
        }
    }

    public static final class k extends i {
        public final ByteBuffer F;

        public k(ByteBuffer buffer) {
            super(null);
            bx7.b(buffer, "buffer");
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
            w58.e(byteBufferSlice, beginIndex - this.F.position());
            w58.c(byteBufferSlice, endIndex - this.F.position());
            return byteBufferSlice;
        }

        private Object writeReplace() {
            return vi1.copyFrom(this.F.slice());
        }

        @Override // defpackage.vi1
        public ByteBuffer asReadOnlyByteBuffer() {
            return this.F.asReadOnlyBuffer();
        }

        @Override // defpackage.vi1
        public List<ByteBuffer> asReadOnlyByteBufferList() {
            return Collections.singletonList(asReadOnlyByteBuffer());
        }

        @Override // defpackage.vi1
        public byte byteAt(int index) {
            try {
                return this.F.get(index);
            } catch (ArrayIndexOutOfBoundsException e) {
                throw e;
            } catch (IndexOutOfBoundsException e2) {
                throw new ArrayIndexOutOfBoundsException(e2.getMessage());
            }
        }

        @Override // defpackage.vi1
        public void copyTo(ByteBuffer target) {
            target.put(this.F.slice());
        }

        @Override // defpackage.vi1
        public void d(byte[] target, int sourceOffset, int targetOffset, int numberToCopy) {
            ByteBuffer byteBufferSlice = this.F.slice();
            w58.e(byteBufferSlice, sourceOffset);
            byteBufferSlice.get(target, targetOffset, numberToCopy);
        }

        @Override // defpackage.vi1
        public boolean equals(Object other) {
            if (other == this) {
                return true;
            }
            if (!(other instanceof vi1)) {
                return false;
            }
            vi1 vi1Var = (vi1) other;
            if (size() != vi1Var.size()) {
                return false;
            }
            if (size() == 0) {
                return true;
            }
            if (other instanceof k) {
                return this.F.equals(((k) other).F);
            }
            return other instanceof vsd ? other.equals(this) : this.F.equals(vi1Var.asReadOnlyByteBuffer());
        }

        @Override // defpackage.vi1
        public int i(int h, int offset, int length) {
            for (int i = offset; i < offset + length; i++) {
                h = (h * 31) + this.F.get(i);
            }
            return h;
        }

        @Override // defpackage.vi1
        public byte internalByteAt(int index) {
            return byteAt(index);
        }

        @Override // defpackage.vi1
        public boolean isValidUtf8() {
            return u7h.l(this.F);
        }

        @Override // defpackage.vi1
        public int j(int state, int offset, int length) {
            return u7h.o(state, this.F, offset, length + offset);
        }

        @Override // defpackage.vi1
        public String l(Charset charset) {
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

        @Override // defpackage.vi1
        public n42 newCodedInput() {
            return n42.c(this.F, true);
        }

        @Override // defpackage.vi1
        public InputStream newInput() {
            return new a();
        }

        @Override // defpackage.vi1
        public void p(mi1 output) throws IOException {
            output.writeLazy(this.F.slice());
        }

        @Override // defpackage.vi1
        public void r(OutputStream out, int sourceOffset, int numberToWrite) throws IOException {
            if (!this.F.hasArray()) {
                ii1.b(slice(sourceOffset, numberToWrite + sourceOffset), out);
            } else {
                out.write(this.F.array(), this.F.arrayOffset() + this.F.position() + sourceOffset, numberToWrite);
            }
        }

        @Override // defpackage.vi1
        public int size() {
            return this.F.remaining();
        }

        @Override // defpackage.vi1
        public vi1 substring(int beginIndex, int endIndex) {
            try {
                return new k(slice(beginIndex, endIndex));
            } catch (ArrayIndexOutOfBoundsException e) {
                throw e;
            } catch (IndexOutOfBoundsException e2) {
                throw new ArrayIndexOutOfBoundsException(e2.getMessage());
            }
        }

        @Override // vi1.i
        public boolean t(vi1 other, int offset, int length) {
            return substring(0, length).equals(other.substring(offset, length + offset));
        }

        @Override // defpackage.vi1
        public void writeTo(OutputStream out) throws IOException {
            out.write(toByteArray());
        }

        public class a extends InputStream {
            public final ByteBuffer a;

            public a() {
                this.a = k.this.F.slice();
            }

            @Override // java.io.InputStream
            public int available() throws IOException {
                return this.a.remaining();
            }

            @Override // java.io.InputStream
            public void mark(int readlimit) {
                w58.d(this.a);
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
                    w58.f(this.a);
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

    public static final class m implements f {
        private m() {
        }

        @Override // vi1.f
        public byte[] copyFrom(byte[] bytes, int offset, int size) {
            byte[] bArr = new byte[size];
            System.arraycopy(bytes, offset, bArr, 0, size);
            return bArr;
        }

        public /* synthetic */ m(a aVar) {
            this();
        }
    }

    static {
        a aVar = null;
        f = jo.b() ? new m(aVar) : new d(aVar);
        C = new b();
    }

    public static void b(int index, int size) {
        if (((size - (index + 1)) | index) < 0) {
            if (index < 0) {
                throw new ArrayIndexOutOfBoundsException("Index < 0: " + index);
            }
            throw new ArrayIndexOutOfBoundsException("Index > length: " + index + ", " + size);
        }
    }

    private static vi1 balancedConcat(Iterator<vi1> iterator, int length) {
        if (length < 1) {
            throw new IllegalArgumentException(String.format("length (%s) must be >= 1", Integer.valueOf(length)));
        }
        if (length == 1) {
            return iterator.next();
        }
        int i2 = length >>> 1;
        return balancedConcat(iterator, i2).concat(balancedConcat(iterator, length - i2));
    }

    @xn1
    public static int c(int startIndex, int endIndex, int size) {
        int i2 = endIndex - startIndex;
        if ((startIndex | endIndex | i2 | (size - endIndex)) >= 0) {
            return i2;
        }
        if (startIndex < 0) {
            throw new IndexOutOfBoundsException("Beginning index: " + startIndex + " < 0");
        }
        if (endIndex < startIndex) {
            throw new IndexOutOfBoundsException("Beginning index larger than ending index: " + startIndex + ", " + endIndex);
        }
        throw new IndexOutOfBoundsException("End index: " + endIndex + " >= " + size);
    }

    public static vi1 copyFrom(byte[] bytes, int offset, int size) {
        c(offset, offset + size, bytes.length);
        return new j(f.copyFrom(bytes, offset, size));
    }

    public static vi1 copyFromUtf8(String text) {
        return new j(text.getBytes(bx7.b));
    }

    public static final vi1 empty() {
        return e;
    }

    private static int extractHexDigit(String hexString, int index) {
        int iHexDigit = hexDigit(hexString.charAt(index));
        if (iHexDigit != -1) {
            return iHexDigit;
        }
        throw new NumberFormatException("Invalid hexString " + hexString + " must only contain [0-9a-fA-F] but contained " + hexString.charAt(index) + " at index " + index);
    }

    public static vi1 fromHex(@ee2 String hexString) {
        if (hexString.length() % 2 != 0) {
            throw new NumberFormatException("Invalid hexString " + hexString + " of length " + hexString.length() + " must be even.");
        }
        int length = hexString.length() / 2;
        byte[] bArr = new byte[length];
        for (int i2 = 0; i2 < length; i2++) {
            int i3 = i2 * 2;
            bArr[i2] = (byte) (extractHexDigit(hexString, i3 + 1) | (extractHexDigit(hexString, i3) << 4));
        }
        return new j(bArr);
    }

    public static h g(int size) {
        return new h(size, null);
    }

    public static vi1 h(ByteBuffer buffer) {
        return new k(buffer);
    }

    private static int hexDigit(char c2) {
        if (c2 >= '0' && c2 <= '9') {
            return c2 - '0';
        }
        if (c2 >= 'A' && c2 <= 'F') {
            return c2 - '7';
        }
        if (c2 < 'a' || c2 > 'f') {
            return -1;
        }
        return c2 - 'W';
    }

    public static vi1 m(ByteBuffer buffer) {
        if (!buffer.hasArray()) {
            return new k(buffer);
        }
        return o(buffer.array(), buffer.arrayOffset() + buffer.position(), buffer.remaining());
    }

    public static vi1 n(byte[] bytes) {
        return new j(bytes);
    }

    public static l newOutput(int initialCapacity) {
        return new l(initialCapacity);
    }

    public static vi1 o(byte[] bytes, int offset, int length) {
        return new e(bytes, offset, length);
    }

    private static vi1 readChunk(InputStream in, final int chunkSize) throws IOException {
        byte[] bArr = new byte[chunkSize];
        int i2 = 0;
        while (i2 < chunkSize) {
            int i3 = in.read(bArr, i2, chunkSize - i2);
            if (i3 == -1) {
                break;
            }
            i2 += i3;
        }
        if (i2 == 0) {
            return null;
        }
        return copyFrom(bArr, 0, i2);
    }

    public static vi1 readFrom(InputStream streamToDrain) throws IOException {
        return readFrom(streamToDrain, 256, 8192);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static int toInt(byte value) {
        return value & 255;
    }

    private String truncateAndEscapeForDisplay() {
        if (size() <= 50) {
            return z3g.a(this);
        }
        return z3g.a(substring(0, 47)) + "...";
    }

    public static Comparator<vi1> unsignedLexicographicalComparator() {
        return C;
    }

    public abstract ByteBuffer asReadOnlyByteBuffer();

    public abstract List<ByteBuffer> asReadOnlyByteBufferList();

    public abstract byte byteAt(int index);

    public final vi1 concat(vi1 other) {
        if (Integer.MAX_VALUE - size() >= other.size()) {
            return vsd.v(this, other);
        }
        throw new IllegalArgumentException("ByteString would be too long: " + size() + "+" + other.size());
    }

    public abstract void copyTo(ByteBuffer target);

    public void copyTo(byte[] target, int offset) {
        copyTo(target, 0, offset, size());
    }

    public abstract void d(byte[] target, int sourceOffset, int targetOffset, int numberToCopy);

    public abstract int e();

    public final boolean endsWith(vi1 suffix) {
        return size() >= suffix.size() && substring(size() - suffix.size()).equals(suffix);
    }

    public abstract boolean equals(Object o);

    public abstract boolean f();

    public final int hashCode() {
        int i2 = this.a;
        if (i2 == 0) {
            int size = size();
            i2 = i(size, 0, size);
            if (i2 == 0) {
                i2 = 1;
            }
            this.a = i2;
        }
        return i2;
    }

    public abstract int i(int h2, int offset, int length);

    public abstract byte internalByteAt(int index);

    public final boolean isEmpty() {
        return size() == 0;
    }

    public abstract boolean isValidUtf8();

    public abstract int j(int state, int offset, int length);

    public final int k() {
        return this.a;
    }

    public abstract String l(Charset charset);

    public abstract n42 newCodedInput();

    public abstract InputStream newInput();

    public abstract void p(mi1 byteOutput) throws IOException;

    public final void q(OutputStream out, int sourceOffset, int numberToWrite) throws IOException {
        c(sourceOffset, sourceOffset + numberToWrite, size());
        if (numberToWrite > 0) {
            r(out, sourceOffset, numberToWrite);
        }
    }

    public abstract void r(OutputStream out, int sourceOffset, int numberToWrite) throws IOException;

    public abstract void s(mi1 byteOutput) throws IOException;

    public abstract int size();

    public final boolean startsWith(vi1 prefix) {
        return size() >= prefix.size() && substring(0, prefix.size()).equals(prefix);
    }

    public final vi1 substring(int beginIndex) {
        return substring(beginIndex, size());
    }

    public abstract vi1 substring(int beginIndex, int endIndex);

    public final byte[] toByteArray() {
        int size = size();
        if (size == 0) {
            return bx7.e;
        }
        byte[] bArr = new byte[size];
        d(bArr, 0, 0, size);
        return bArr;
    }

    public final String toString(String charsetName) throws UnsupportedEncodingException {
        try {
            return toString(Charset.forName(charsetName));
        } catch (UnsupportedCharsetException e2) {
            UnsupportedEncodingException unsupportedEncodingException = new UnsupportedEncodingException(charsetName);
            unsupportedEncodingException.initCause(e2);
            throw unsupportedEncodingException;
        }
    }

    public final String toStringUtf8() {
        return toString(bx7.b);
    }

    public abstract void writeTo(OutputStream out) throws IOException;

    public static l newOutput() {
        return new l(128);
    }

    public static vi1 readFrom(InputStream streamToDrain, int chunkSize) throws IOException {
        return readFrom(streamToDrain, chunkSize, chunkSize);
    }

    @Deprecated
    public final void copyTo(byte[] target, int sourceOffset, int targetOffset, int numberToCopy) {
        c(sourceOffset, sourceOffset + numberToCopy, size());
        c(targetOffset, targetOffset + numberToCopy, target.length);
        if (numberToCopy > 0) {
            d(target, sourceOffset, targetOffset, numberToCopy);
        }
    }

    @Override // java.lang.Iterable
    public Iterator<Byte> iterator() {
        return new a();
    }

    public static vi1 copyFrom(byte[] bytes) {
        return copyFrom(bytes, 0, bytes.length);
    }

    public static vi1 readFrom(InputStream streamToDrain, int minChunkSize, int maxChunkSize) throws IOException {
        ArrayList arrayList = new ArrayList();
        while (true) {
            vi1 chunk = readChunk(streamToDrain, minChunkSize);
            if (chunk == null) {
                return copyFrom(arrayList);
            }
            arrayList.add(chunk);
            minChunkSize = Math.min(minChunkSize * 2, maxChunkSize);
        }
    }

    public static final class l extends OutputStream {
        public static final byte[] f = new byte[0];
        public final int a;
        public final ArrayList<vi1> b;
        public int c;
        public byte[] d;
        public int e;

        public l(int initialCapacity) {
            if (initialCapacity < 0) {
                throw new IllegalArgumentException("Buffer size < 0");
            }
            this.a = initialCapacity;
            this.b = new ArrayList<>();
            this.d = new byte[initialCapacity];
        }

        private void flushFullBuffer(int minSize) {
            this.b.add(new j(this.d));
            int length = this.c + this.d.length;
            this.c = length;
            this.d = new byte[Math.max(this.a, Math.max(minSize, length >>> 1))];
            this.e = 0;
        }

        private void flushLastBuffer() {
            int i = this.e;
            byte[] bArr = this.d;
            if (i >= bArr.length) {
                this.b.add(new j(this.d));
                this.d = f;
            } else if (i > 0) {
                this.b.add(new j(Arrays.copyOf(bArr, i)));
            }
            this.c += this.e;
            this.e = 0;
        }

        public synchronized void reset() {
            this.b.clear();
            this.c = 0;
            this.e = 0;
        }

        public synchronized int size() {
            return this.c + this.e;
        }

        public synchronized vi1 toByteString() {
            flushLastBuffer();
            return vi1.copyFrom(this.b);
        }

        public String toString() {
            return String.format("<ByteString.Output@%s size=%d>", Integer.toHexString(System.identityHashCode(this)), Integer.valueOf(size()));
        }

        @Override // java.io.OutputStream
        public synchronized void write(int b) {
            try {
                if (this.e == this.d.length) {
                    flushFullBuffer(1);
                }
                byte[] bArr = this.d;
                int i = this.e;
                this.e = i + 1;
                bArr[i] = (byte) b;
            } catch (Throwable th) {
                throw th;
            }
        }

        public void writeTo(OutputStream out) throws IOException {
            int i;
            vi1[] vi1VarArr;
            byte[] bArr;
            int i2;
            synchronized (this) {
                vi1VarArr = (vi1[]) this.b.toArray(new vi1[0]);
                bArr = this.d;
                i2 = this.e;
            }
            for (vi1 vi1Var : vi1VarArr) {
                vi1Var.writeTo(out);
            }
            out.write(Arrays.copyOf(bArr, i2));
        }

        @Override // java.io.OutputStream
        public synchronized void write(byte[] b, int offset, int length) {
            try {
                byte[] bArr = this.d;
                int length2 = bArr.length;
                int i = this.e;
                if (length <= length2 - i) {
                    System.arraycopy(b, offset, bArr, i, length);
                    this.e += length;
                } else {
                    int length3 = bArr.length - i;
                    System.arraycopy(b, offset, bArr, i, length3);
                    int i2 = length - length3;
                    flushFullBuffer(i2);
                    System.arraycopy(b, offset + length3, this.d, 0, i2);
                    this.e = i2;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static vi1 copyFrom(ByteBuffer bytes, int size) {
        c(0, size, bytes.remaining());
        byte[] bArr = new byte[size];
        bytes.get(bArr);
        return new j(bArr);
    }

    public final String toString(Charset charset) {
        return size() == 0 ? "" : l(charset);
    }

    public final String toString() {
        return String.format(Locale.ROOT, "<ByteString@%s size=%d contents=\"%s\">", Integer.toHexString(System.identityHashCode(this)), Integer.valueOf(size()), truncateAndEscapeForDisplay());
    }

    public static vi1 copyFrom(ByteBuffer bytes) {
        return copyFrom(bytes, bytes.remaining());
    }

    public static vi1 copyFrom(String text, String charsetName) throws UnsupportedEncodingException {
        return new j(text.getBytes(charsetName));
    }

    public static vi1 copyFrom(String text, Charset charset) {
        return new j(text.getBytes(charset));
    }

    public static vi1 copyFrom(Iterable<vi1> byteStrings) {
        int size;
        if (!(byteStrings instanceof Collection)) {
            Iterator<vi1> it = byteStrings.iterator();
            size = 0;
            while (it.hasNext()) {
                it.next();
                size++;
            }
        } else {
            size = ((Collection) byteStrings).size();
        }
        if (size == 0) {
            return e;
        }
        return balancedConcat(byteStrings.iterator(), size);
    }
}
