package defpackage;

import java.io.IOException;
import java.io.InputStream;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.OutputStream;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes5.dex */
public final class usd extends ui1 {
    public static final int[] Q = {1, 1, 2, 3, 5, 8, 13, 21, 34, 55, 89, 144, 233, 377, svg.e.z, 987, 1597, 2584, 4181, 6765, 10946, 17711, 28657, 46368, 75025, 121393, 196418, 317811, 514229, 832040, 1346269, 2178309, 3524578, 5702887, 9227465, 14930352, 24157817, 39088169, 63245986, 102334155, 165580141, 267914296, 433494437, 701408733, 1134903170, 1836311903, Integer.MAX_VALUE};
    private static final long serialVersionUID = 1;
    public final int F;
    public final ui1 H;
    public final ui1 L;
    public final int M;
    public final int N;

    public class a extends ui1.c {
        public final c a;
        public ui1.g b = nextPiece();

        public a() {
            this.a = new c(usd.this, null);
        }

        /* JADX WARN: Type inference failed for: r0v5, types: [ui1$g] */
        private ui1.g nextPiece() {
            if (this.a.hasNext()) {
                return this.a.next().iterator();
            }
            return null;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.b != null;
        }

        @Override // ui1.g
        public byte nextByte() {
            ui1.g gVar = this.b;
            if (gVar == null) {
                throw new NoSuchElementException();
            }
            byte bNextByte = gVar.nextByte();
            if (!this.b.hasNext()) {
                this.b = nextPiece();
            }
            return bNextByte;
        }
    }

    public static final class c implements Iterator<ui1.i> {
        public final ArrayDeque<usd> a;
        public ui1.i b;

        public /* synthetic */ c(ui1 ui1Var, a aVar) {
            this(ui1Var);
        }

        private ui1.i getLeafByLeft(ui1 root) {
            while (root instanceof usd) {
                usd usdVar = (usd) root;
                this.a.push(usdVar);
                root = usdVar.H;
            }
            return (ui1.i) root;
        }

        private ui1.i getNextNonEmptyLeaf() {
            ui1.i leafByLeft;
            do {
                ArrayDeque<usd> arrayDeque = this.a;
                if (arrayDeque == null || arrayDeque.isEmpty()) {
                    return null;
                }
                leafByLeft = getLeafByLeft(this.a.pop().L);
            } while (leafByLeft.isEmpty());
            return leafByLeft;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.b != null;
        }

        @Override // java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException();
        }

        private c(ui1 root) {
            if (!(root instanceof usd)) {
                this.a = null;
                this.b = (ui1.i) root;
                return;
            }
            usd usdVar = (usd) root;
            ArrayDeque<usd> arrayDeque = new ArrayDeque<>(usdVar.e());
            this.a = arrayDeque;
            arrayDeque.push(usdVar);
            this.b = getLeafByLeft(usdVar.H);
        }

        @Override // java.util.Iterator
        public ui1.i next() {
            ui1.i iVar = this.b;
            if (iVar == null) {
                throw new NoSuchElementException();
            }
            this.b = getNextNonEmptyLeaf();
            return iVar;
        }
    }

    public /* synthetic */ usd(ui1 ui1Var, ui1 ui1Var2, a aVar) {
        this(ui1Var, ui1Var2);
    }

    private static ui1 concatenateBytes(ui1 left, ui1 right) {
        int size = left.size();
        int size2 = right.size();
        byte[] bArr = new byte[size + size2];
        left.copyTo(bArr, 0, 0, size);
        right.copyTo(bArr, 0, size, size2);
        return ui1.m(bArr);
    }

    private boolean equalsFragments(ui1 ui1Var) {
        ui1.i next;
        a aVar = null;
        c cVar = new c(this, aVar);
        ui1.i next2 = cVar.next();
        c cVar2 = new c(ui1Var, aVar);
        ui1.i next3 = cVar2.next();
        int i = 0;
        int i2 = 0;
        int i3 = 0;
        while (true) {
            int size = next2.size() - i;
            int size2 = next3.size() - i2;
            int iMin = Math.min(size, size2);
            if (!(i == 0 ? next2.s(next3, i2, iMin) : next3.s(next2, i, iMin))) {
                return false;
            }
            i3 += iMin;
            int i4 = this.F;
            if (i3 >= i4) {
                if (i3 == i4) {
                    return true;
                }
                throw new IllegalStateException();
            }
            if (iMin == size) {
                next = cVar.next();
                i = 0;
            } else {
                i += iMin;
            }
            if (iMin == size2) {
                next2 = next2;
                next2 = next;
                next3 = cVar2.next();
                i2 = 0;
            } else {
                next2 = next2;
                next2 = next;
                i2 += iMin;
            }
        }
    }

    private void readObject(ObjectInputStream in) throws IOException {
        throw new InvalidObjectException("RopeByteStream instances are not to be serialized directly");
    }

    public static ui1 u(ui1 left, ui1 right) {
        if (right.size() == 0) {
            return left;
        }
        if (left.size() == 0) {
            return right;
        }
        int size = left.size() + right.size();
        if (size < 128) {
            return concatenateBytes(left, right);
        }
        if (left instanceof usd) {
            usd usdVar = (usd) left;
            if (usdVar.L.size() + right.size() < 128) {
                return new usd(usdVar.H, concatenateBytes(usdVar.L, right));
            }
            if (usdVar.H.e() > usdVar.L.e() && usdVar.e() > right.e()) {
                return new usd(usdVar.H, new usd(usdVar.L, right));
            }
        }
        return size >= v(Math.max(left.e(), right.e()) + 1) ? new usd(left, right) : new b(null).balance(left, right);
    }

    public static int v(int depth) {
        int[] iArr = Q;
        if (depth >= iArr.length) {
            return Integer.MAX_VALUE;
        }
        return iArr[depth];
    }

    public static usd w(ui1 left, ui1 right) {
        return new usd(left, right);
    }

    @Override // defpackage.ui1
    public ByteBuffer asReadOnlyByteBuffer() {
        return ByteBuffer.wrap(toByteArray()).asReadOnlyBuffer();
    }

    @Override // defpackage.ui1
    public List<ByteBuffer> asReadOnlyByteBufferList() {
        ArrayList arrayList = new ArrayList();
        c cVar = new c(this, null);
        while (cVar.hasNext()) {
            arrayList.add(cVar.next().asReadOnlyByteBuffer());
        }
        return arrayList;
    }

    @Override // defpackage.ui1
    public byte byteAt(int index) {
        ui1.b(index, this.F);
        return internalByteAt(index);
    }

    @Override // defpackage.ui1
    public void copyTo(ByteBuffer target) {
        this.H.copyTo(target);
        this.L.copyTo(target);
    }

    @Override // defpackage.ui1
    public void d(byte[] target, int sourceOffset, int targetOffset, int numberToCopy) {
        int i = sourceOffset + numberToCopy;
        int i2 = this.M;
        if (i <= i2) {
            this.H.d(target, sourceOffset, targetOffset, numberToCopy);
        } else {
            if (sourceOffset >= i2) {
                this.L.d(target, sourceOffset - i2, targetOffset, numberToCopy);
                return;
            }
            int i3 = i2 - sourceOffset;
            this.H.d(target, sourceOffset, targetOffset, i3);
            this.L.d(target, 0, targetOffset + i3, numberToCopy - i3);
        }
    }

    @Override // defpackage.ui1
    public int e() {
        return this.N;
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
        if (this.F != ui1Var.size()) {
            return false;
        }
        if (this.F == 0) {
            return true;
        }
        int iJ = j();
        int iJ2 = ui1Var.j();
        if (iJ == 0 || iJ2 == 0 || iJ == iJ2) {
            return equalsFragments(ui1Var);
        }
        return false;
    }

    @Override // defpackage.ui1
    public boolean f() {
        return this.F >= v(this.N);
    }

    @Override // defpackage.ui1
    public int h(int h, int offset, int length) {
        int i = offset + length;
        int i2 = this.M;
        if (i <= i2) {
            return this.H.h(h, offset, length);
        }
        if (offset >= i2) {
            return this.L.h(h, offset - i2, length);
        }
        int i3 = i2 - offset;
        return this.L.h(this.H.h(h, offset, i3), 0, length - i3);
    }

    @Override // defpackage.ui1
    public int i(int state, int offset, int length) {
        int i = offset + length;
        int i2 = this.M;
        if (i <= i2) {
            return this.H.i(state, offset, length);
        }
        if (offset >= i2) {
            return this.L.i(state, offset - i2, length);
        }
        int i3 = i2 - offset;
        return this.L.i(this.H.i(state, offset, i3), 0, length - i3);
    }

    @Override // defpackage.ui1
    public byte internalByteAt(int index) {
        int i = this.M;
        return index < i ? this.H.internalByteAt(index) : this.L.internalByteAt(index - i);
    }

    @Override // defpackage.ui1
    public boolean isValidUtf8() {
        int i = this.H.i(0, 0, this.M);
        ui1 ui1Var = this.L;
        return ui1Var.i(i, 0, ui1Var.size()) == 0;
    }

    @Override // defpackage.ui1
    public String k(Charset charset) {
        return new String(toByteArray(), charset);
    }

    @Override // defpackage.ui1
    public o42 newCodedInput() {
        return o42.b(asReadOnlyByteBufferList(), true);
    }

    @Override // defpackage.ui1
    public InputStream newInput() {
        return new d();
    }

    @Override // defpackage.ui1
    public void o(li1 output) throws IOException {
        this.H.o(output);
        this.L.o(output);
    }

    @Override // defpackage.ui1
    public void q(OutputStream out, int sourceOffset, int numberToWrite) throws IOException {
        int i = sourceOffset + numberToWrite;
        int i2 = this.M;
        if (i <= i2) {
            this.H.q(out, sourceOffset, numberToWrite);
        } else {
            if (sourceOffset >= i2) {
                this.L.q(out, sourceOffset - i2, numberToWrite);
                return;
            }
            int i3 = i2 - sourceOffset;
            this.H.q(out, sourceOffset, i3);
            this.L.q(out, 0, numberToWrite - i3);
        }
    }

    @Override // defpackage.ui1
    public void r(li1 output) throws IOException {
        this.L.r(output);
        this.H.r(output);
    }

    @Override // defpackage.ui1
    public int size() {
        return this.F;
    }

    @Override // defpackage.ui1
    public ui1 substring(int beginIndex, int endIndex) {
        int iC = ui1.c(beginIndex, endIndex, this.F);
        if (iC == 0) {
            return ui1.e;
        }
        if (iC == this.F) {
            return this;
        }
        int i = this.M;
        if (endIndex <= i) {
            return this.H.substring(beginIndex, endIndex);
        }
        return beginIndex >= i ? this.L.substring(beginIndex - i, endIndex - i) : new usd(this.H.substring(beginIndex), this.L.substring(0, endIndex - this.M));
    }

    public Object writeReplace() {
        return ui1.m(toByteArray());
    }

    @Override // defpackage.ui1
    public void writeTo(OutputStream outputStream) throws IOException {
        this.H.writeTo(outputStream);
        this.L.writeTo(outputStream);
    }

    public static class b {
        public final ArrayDeque<ui1> a;

        private b() {
            this.a = new ArrayDeque<>();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public ui1 balance(ui1 left, ui1 right) {
            doBalance(left);
            doBalance(right);
            ui1 ui1VarPop = this.a.pop();
            while (!this.a.isEmpty()) {
                ui1VarPop = new usd(this.a.pop(), ui1VarPop, null);
            }
            return ui1VarPop;
        }

        private void doBalance(ui1 root) {
            if (root.f()) {
                insert(root);
                return;
            }
            if (root instanceof usd) {
                usd usdVar = (usd) root;
                doBalance(usdVar.H);
                doBalance(usdVar.L);
            } else {
                throw new IllegalArgumentException("Has a new type of ByteString been created? Found " + root.getClass());
            }
        }

        private int getDepthBinForLength(int length) {
            int iBinarySearch = Arrays.binarySearch(usd.Q, length);
            return iBinarySearch < 0 ? (-(iBinarySearch + 1)) - 1 : iBinarySearch;
        }

        private void insert(ui1 byteString) {
            a aVar;
            int depthBinForLength = getDepthBinForLength(byteString.size());
            int iV = usd.v(depthBinForLength + 1);
            if (this.a.isEmpty() || this.a.peek().size() >= iV) {
                this.a.push(byteString);
                return;
            }
            int iV2 = usd.v(depthBinForLength);
            ui1 ui1VarPop = this.a.pop();
            while (true) {
                aVar = null;
                if (this.a.isEmpty() || this.a.peek().size() >= iV2) {
                    break;
                } else {
                    ui1VarPop = new usd(this.a.pop(), ui1VarPop, aVar);
                }
            }
            usd usdVar = new usd(ui1VarPop, byteString, aVar);
            while (!this.a.isEmpty()) {
                if (this.a.peek().size() >= usd.v(getDepthBinForLength(usdVar.size()) + 1)) {
                    break;
                } else {
                    usdVar = new usd(this.a.pop(), usdVar, aVar);
                }
            }
            this.a.push(usdVar);
        }

        public /* synthetic */ b(a aVar) {
            this();
        }
    }

    private usd(ui1 left, ui1 right) {
        this.H = left;
        this.L = right;
        int size = left.size();
        this.M = size;
        this.F = size + right.size();
        this.N = Math.max(left.e(), right.e()) + 1;
    }

    @Override // defpackage.ui1, java.lang.Iterable
    public Iterator<Byte> iterator() {
        return new a();
    }

    public class d extends InputStream {
        public c a;
        public ui1.i b;
        public int c;
        public int d;
        public int e;
        public int f;

        public d() {
            initialize();
        }

        private void advanceIfCurrentPieceFullyRead() {
            if (this.b != null) {
                int i = this.d;
                int i2 = this.c;
                if (i == i2) {
                    this.e += i2;
                    this.d = 0;
                    if (!this.a.hasNext()) {
                        this.b = null;
                        this.c = 0;
                    } else {
                        ui1.i next = this.a.next();
                        this.b = next;
                        this.c = next.size();
                    }
                }
            }
        }

        private int availableInternal() {
            return usd.this.size() - (this.e + this.d);
        }

        private void initialize() {
            c cVar = new c(usd.this, null);
            this.a = cVar;
            ui1.i next = cVar.next();
            this.b = next;
            this.c = next.size();
            this.d = 0;
            this.e = 0;
        }

        private int readSkipInternal(byte[] b, int offset, int length) {
            int i = length;
            while (i > 0) {
                advanceIfCurrentPieceFullyRead();
                if (this.b == null) {
                    break;
                }
                int iMin = Math.min(this.c - this.d, i);
                if (b != null) {
                    this.b.copyTo(b, this.d, offset, iMin);
                    offset += iMin;
                }
                this.d += iMin;
                i -= iMin;
            }
            return length - i;
        }

        @Override // java.io.InputStream
        public int available() throws IOException {
            return availableInternal();
        }

        @Override // java.io.InputStream
        public void mark(int readAheadLimit) {
            this.f = this.e + this.d;
        }

        @Override // java.io.InputStream
        public boolean markSupported() {
            return true;
        }

        @Override // java.io.InputStream
        public int read(byte[] b, int offset, int length) {
            b.getClass();
            if (offset < 0 || length < 0 || length > b.length - offset) {
                throw new IndexOutOfBoundsException();
            }
            int skipInternal = readSkipInternal(b, offset, length);
            if (skipInternal != 0) {
                return skipInternal;
            }
            if (length > 0 || availableInternal() == 0) {
                return -1;
            }
            return skipInternal;
        }

        @Override // java.io.InputStream
        public synchronized void reset() {
            initialize();
            readSkipInternal(null, 0, this.f);
        }

        @Override // java.io.InputStream
        public long skip(long length) {
            if (length < 0) {
                throw new IndexOutOfBoundsException();
            }
            if (length > 2147483647L) {
                length = 2147483647L;
            }
            return readSkipInternal(null, 0, (int) length);
        }

        @Override // java.io.InputStream
        public int read() throws IOException {
            advanceIfCurrentPieceFullyRead();
            ui1.i iVar = this.b;
            if (iVar == null) {
                return -1;
            }
            int i = this.d;
            this.d = i + 1;
            return iVar.byteAt(i) & 255;
        }
    }
}
