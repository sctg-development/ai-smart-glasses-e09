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

/* JADX INFO: loaded from: classes5.dex */
@xv1
public abstract class ui1 implements Iterable<Byte>, Serializable {
    public static final Comparator<ui1> C;
    public static final int b = 128;
    public static final int c = 256;
    public static final int d = 8192;
    public static final ui1 e = new j(cx7.e);
    public static final f f;
    public static final int m = 255;
    private static final long serialVersionUID = 1;
    public int a = 0;

    public class a extends c {
        public int a = 0;
        public final int b;

        public a() {
            this.b = ui1.this.size();
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.a < this.b;
        }

        @Override // ui1.g
        public byte nextByte() {
            int i = this.a;
            if (i >= this.b) {
                throw new NoSuchElementException();
            }
            this.a = i + 1;
            return ui1.this.internalByteAt(i);
        }
    }

    public class b implements Comparator<ui1> {
        /* JADX WARN: Type inference failed for: r0v0, types: [java.util.Iterator, ui1$g] */
        /* JADX WARN: Type inference failed for: r1v0, types: [java.util.Iterator, ui1$g] */
        @Override // java.util.Comparator
        public int compare(ui1 former, ui1 latter) {
            ?? it = former.iterator();
            ?? it2 = latter.iterator();
            while (it.hasNext() && it2.hasNext()) {
                int iCompareTo = Integer.valueOf(ui1.toInt(it.nextByte())).compareTo(Integer.valueOf(ui1.toInt(it2.nextByte())));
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

        @Override // ui1.f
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
            ui1.c(offset, offset + length, bytes.length);
            this.H = offset;
            this.L = length;
        }

        private void readObject(ObjectInputStream in) throws IOException {
            throw new InvalidObjectException("BoundedByteStream instances are not to be serialized directly");
        }

        @Override // ui1.j, defpackage.ui1
        public byte byteAt(int index) {
            ui1.b(index, size());
            return this.F[this.H + index];
        }

        @Override // ui1.j, defpackage.ui1
        public void d(byte[] target, int sourceOffset, int targetOffset, int numberToCopy) {
            System.arraycopy(this.F, t() + sourceOffset, target, targetOffset, numberToCopy);
        }

        @Override // ui1.j, defpackage.ui1
        public byte internalByteAt(int index) {
            return this.F[this.H + index];
        }

        @Override // ui1.j, defpackage.ui1
        public int size() {
            return this.L;
        }

        @Override // ui1.j
        public int t() {
            return this.H;
        }

        public Object writeReplace() {
            return ui1.m(toByteArray());
        }
    }

    public interface f {
        byte[] copyFrom(byte[] bytes, int offset, int size);
    }

    public interface g extends Iterator<Byte> {
        byte nextByte();
    }

    public static final class h {
        public final s42 a;
        public final byte[] b;

        public /* synthetic */ h(int i, a aVar) {
            this(i);
        }

        public ui1 build() {
            this.a.checkNoSpaceLeft();
            return new j(this.b);
        }

        public s42 getCodedOutput() {
            return this.a;
        }

        private h(int size) {
            byte[] bArr = new byte[size];
            this.b = bArr;
            this.a = s42.newInstance(bArr);
        }
    }

    public static abstract class i extends ui1 {
        private static final long serialVersionUID = 1;

        @Override // defpackage.ui1
        public final int e() {
            return 0;
        }

        @Override // defpackage.ui1
        public final boolean f() {
            return true;
        }

        @Override // defpackage.ui1, java.lang.Iterable
        public /* bridge */ /* synthetic */ Iterator<Byte> iterator() {
            return super.iterator();
        }

        @Override // defpackage.ui1
        public void r(li1 byteOutput) throws IOException {
            o(byteOutput);
        }

        public abstract boolean s(ui1 other, int offset, int length);
    }

    public static class j extends i {
        private static final long serialVersionUID = 1;
        public final byte[] F;

        public j(byte[] bytes) {
            bytes.getClass();
            this.F = bytes;
        }

        @Override // defpackage.ui1
        public final ByteBuffer asReadOnlyByteBuffer() {
            return ByteBuffer.wrap(this.F, t(), size()).asReadOnlyBuffer();
        }

        @Override // defpackage.ui1
        public final List<ByteBuffer> asReadOnlyByteBufferList() {
            return Collections.singletonList(asReadOnlyByteBuffer());
        }

        @Override // defpackage.ui1
        public byte byteAt(int index) {
            return this.F[index];
        }

        @Override // defpackage.ui1
        public final void copyTo(ByteBuffer target) {
            target.put(this.F, t(), size());
        }

        @Override // defpackage.ui1
        public void d(byte[] target, int sourceOffset, int targetOffset, int numberToCopy) {
            System.arraycopy(this.F, sourceOffset, target, targetOffset, numberToCopy);
        }

        @Override // defpackage.ui1
        public final boolean equals(Object other) {
            if (other == this) {
                return true;
            }
            if (!(other instanceof ui1) || size() != ((ui1) other).size()) {
                return false;
            }
            if (size() == 0) {
                return true;
            }
            if (!(other instanceof j)) {
                return other.equals(this);
            }
            j jVar = (j) other;
            int iJ = j();
            int iJ2 = jVar.j();
            if (iJ == 0 || iJ2 == 0 || iJ == iJ2) {
                return s(jVar, 0, size());
            }
            return false;
        }

        @Override // defpackage.ui1
        public final int h(int h, int offset, int length) {
            return cx7.e(h, this.F, t() + offset, length);
        }

        @Override // defpackage.ui1
        public final int i(int state, int offset, int length) {
            int iT = t() + offset;
            return y7h.p(state, this.F, iT, length + iT);
        }

        @Override // defpackage.ui1
        public byte internalByteAt(int index) {
            return this.F[index];
        }

        @Override // defpackage.ui1
        public final boolean isValidUtf8() {
            int iT = t();
            return y7h.n(this.F, iT, size() + iT);
        }

        @Override // defpackage.ui1
        public final String k(Charset charset) {
            return new String(this.F, t(), size(), charset);
        }

        @Override // defpackage.ui1
        public final o42 newCodedInput() {
            return o42.d(this.F, t(), size(), true);
        }

        @Override // defpackage.ui1
        public final InputStream newInput() {
            return new ByteArrayInputStream(this.F, t(), size());
        }

        @Override // defpackage.ui1
        public final void o(li1 output) throws IOException {
            output.writeLazy(this.F, t(), size());
        }

        @Override // defpackage.ui1
        public final void q(OutputStream outputStream, int sourceOffset, int numberToWrite) throws IOException {
            outputStream.write(this.F, t() + sourceOffset, numberToWrite);
        }

        @Override // ui1.i
        public final boolean s(ui1 other, int offset, int length) {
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
            int iT = t() + length;
            int iT2 = t();
            int iT3 = jVar.t() + offset;
            while (iT2 < iT) {
                if (bArr[iT2] != bArr2[iT3]) {
                    return false;
                }
                iT2++;
                iT3++;
            }
            return true;
        }

        @Override // defpackage.ui1
        public int size() {
            return this.F.length;
        }

        @Override // defpackage.ui1
        public final ui1 substring(int beginIndex, int endIndex) {
            int iC = ui1.c(beginIndex, endIndex, size());
            return iC == 0 ? ui1.e : new e(this.F, t() + beginIndex, iC);
        }

        public int t() {
            return 0;
        }

        @Override // defpackage.ui1
        public final void writeTo(OutputStream outputStream) throws IOException {
            outputStream.write(toByteArray());
        }
    }

    public static final class l implements f {
        private l() {
        }

        @Override // ui1.f
        public byte[] copyFrom(byte[] bytes, int offset, int size) {
            byte[] bArr = new byte[size];
            System.arraycopy(bytes, offset, bArr, 0, size);
            return bArr;
        }

        public /* synthetic */ l(a aVar) {
            this();
        }
    }

    static {
        a aVar = null;
        f = io.b() ? new l(aVar) : new d(aVar);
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

    private static ui1 balancedConcat(Iterator<ui1> iterator, int length) {
        if (length < 1) {
            throw new IllegalArgumentException(String.format("length (%s) must be >= 1", Integer.valueOf(length)));
        }
        if (length == 1) {
            return iterator.next();
        }
        int i2 = length >>> 1;
        return balancedConcat(iterator, i2).concat(balancedConcat(iterator, length - i2));
    }

    @wn1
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

    public static ui1 copyFrom(byte[] bytes, int offset, int size) {
        c(offset, offset + size, bytes.length);
        return new j(f.copyFrom(bytes, offset, size));
    }

    public static ui1 copyFromUtf8(String text) {
        return new j(text.getBytes(cx7.b));
    }

    public static final ui1 empty() {
        return e;
    }

    private static int extractHexDigit(String hexString, int index) {
        int iHexDigit = hexDigit(hexString.charAt(index));
        if (iHexDigit != -1) {
            return iHexDigit;
        }
        throw new NumberFormatException("Invalid hexString " + hexString + " must only contain [0-9a-fA-F] but contained " + hexString.charAt(index) + " at index " + index);
    }

    public static ui1 fromHex(@de2 String hexString) {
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

    public static ui1 l(ByteBuffer buffer) {
        if (!buffer.hasArray()) {
            return new fwa(buffer);
        }
        return n(buffer.array(), buffer.arrayOffset() + buffer.position(), buffer.remaining());
    }

    public static ui1 m(byte[] bytes) {
        return new j(bytes);
    }

    public static ui1 n(byte[] bytes, int offset, int length) {
        return new e(bytes, offset, length);
    }

    public static k newOutput(int initialCapacity) {
        return new k(initialCapacity);
    }

    private static ui1 readChunk(InputStream in, final int chunkSize) throws IOException {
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

    public static ui1 readFrom(InputStream streamToDrain) throws IOException {
        return readFrom(streamToDrain, 256, 8192);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static int toInt(byte value) {
        return value & 255;
    }

    private String truncateAndEscapeForDisplay() {
        if (size() <= 50) {
            return y3g.a(this);
        }
        return y3g.a(substring(0, 47)) + "...";
    }

    public static Comparator<ui1> unsignedLexicographicalComparator() {
        return C;
    }

    public abstract ByteBuffer asReadOnlyByteBuffer();

    public abstract List<ByteBuffer> asReadOnlyByteBufferList();

    public abstract byte byteAt(int index);

    public final ui1 concat(ui1 other) {
        if (Integer.MAX_VALUE - size() >= other.size()) {
            return usd.u(this, other);
        }
        throw new IllegalArgumentException("ByteString would be too long: " + size() + "+" + other.size());
    }

    public abstract void copyTo(ByteBuffer target);

    public void copyTo(byte[] target, int offset) {
        copyTo(target, 0, offset, size());
    }

    public abstract void d(byte[] target, int sourceOffset, int targetOffset, int numberToCopy);

    public abstract int e();

    public final boolean endsWith(ui1 suffix) {
        return size() >= suffix.size() && substring(size() - suffix.size()).equals(suffix);
    }

    public abstract boolean equals(Object o);

    public abstract boolean f();

    public abstract int h(int h2, int offset, int length);

    public final int hashCode() {
        int iH = this.a;
        if (iH == 0) {
            int size = size();
            iH = h(size, 0, size);
            if (iH == 0) {
                iH = 1;
            }
            this.a = iH;
        }
        return iH;
    }

    public abstract int i(int state, int offset, int length);

    public abstract byte internalByteAt(int index);

    public final boolean isEmpty() {
        return size() == 0;
    }

    public abstract boolean isValidUtf8();

    public final int j() {
        return this.a;
    }

    public abstract String k(Charset charset);

    public abstract o42 newCodedInput();

    public abstract InputStream newInput();

    public abstract void o(li1 byteOutput) throws IOException;

    public final void p(OutputStream out, int sourceOffset, int numberToWrite) throws IOException {
        c(sourceOffset, sourceOffset + numberToWrite, size());
        if (numberToWrite > 0) {
            q(out, sourceOffset, numberToWrite);
        }
    }

    public abstract void q(OutputStream out, int sourceOffset, int numberToWrite) throws IOException;

    public abstract void r(li1 byteOutput) throws IOException;

    public abstract int size();

    public final boolean startsWith(ui1 prefix) {
        return size() >= prefix.size() && substring(0, prefix.size()).equals(prefix);
    }

    public final ui1 substring(int beginIndex) {
        return substring(beginIndex, size());
    }

    public abstract ui1 substring(int beginIndex, int endIndex);

    public final byte[] toByteArray() {
        int size = size();
        if (size == 0) {
            return cx7.e;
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
        return toString(cx7.b);
    }

    public abstract void writeTo(OutputStream out) throws IOException;

    public static k newOutput() {
        return new k(128);
    }

    public static ui1 readFrom(InputStream streamToDrain, int chunkSize) throws IOException {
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

    public static ui1 copyFrom(byte[] bytes) {
        return copyFrom(bytes, 0, bytes.length);
    }

    public static ui1 readFrom(InputStream streamToDrain, int minChunkSize, int maxChunkSize) throws IOException {
        ArrayList arrayList = new ArrayList();
        while (true) {
            ui1 chunk = readChunk(streamToDrain, minChunkSize);
            if (chunk == null) {
                return copyFrom(arrayList);
            }
            arrayList.add(chunk);
            minChunkSize = Math.min(minChunkSize * 2, maxChunkSize);
        }
    }

    public static final class k extends OutputStream {
        public static final byte[] f = new byte[0];
        public final int a;
        public final ArrayList<ui1> b;
        public int c;
        public byte[] d;
        public int e;

        public k(int initialCapacity) {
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

        public synchronized ui1 toByteString() {
            flushLastBuffer();
            return ui1.copyFrom(this.b);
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
            ui1[] ui1VarArr;
            byte[] bArr;
            int i2;
            synchronized (this) {
                ui1VarArr = (ui1[]) this.b.toArray(new ui1[0]);
                bArr = this.d;
                i2 = this.e;
            }
            for (ui1 ui1Var : ui1VarArr) {
                ui1Var.writeTo(out);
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

    public static ui1 copyFrom(ByteBuffer bytes, int size) {
        c(0, size, bytes.remaining());
        byte[] bArr = new byte[size];
        bytes.get(bArr);
        return new j(bArr);
    }

    public final String toString(Charset charset) {
        return size() == 0 ? "" : k(charset);
    }

    public final String toString() {
        return String.format(Locale.ROOT, "<ByteString@%s size=%d contents=\"%s\">", Integer.toHexString(System.identityHashCode(this)), Integer.valueOf(size()), truncateAndEscapeForDisplay());
    }

    public static ui1 copyFrom(ByteBuffer bytes) {
        return copyFrom(bytes, bytes.remaining());
    }

    public static ui1 copyFrom(String text, String charsetName) throws UnsupportedEncodingException {
        return new j(text.getBytes(charsetName));
    }

    public static ui1 copyFrom(String text, Charset charset) {
        return new j(text.getBytes(charset));
    }

    public static ui1 copyFrom(Iterable<ui1> byteStrings) {
        int size;
        if (!(byteStrings instanceof Collection)) {
            Iterator<ui1> it = byteStrings.iterator();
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
