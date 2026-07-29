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

/* JADX INFO: loaded from: classes3.dex */
public final class vsd extends vi1 {
    public static final int[] Q = {1, 1, 2, 3, 5, 8, 13, 21, 34, 55, 89, 144, 233, 377, svg.e.z, 987, 1597, 2584, 4181, 6765, 10946, 17711, 28657, 46368, 75025, 121393, 196418, 317811, 514229, 832040, 1346269, 2178309, 3524578, 5702887, 9227465, 14930352, 24157817, 39088169, 63245986, 102334155, 165580141, 267914296, 433494437, 701408733, 1134903170, 1836311903, Integer.MAX_VALUE};
    private static final long serialVersionUID = 1;
    public final int F;
    public final vi1 H;
    public final vi1 L;
    public final int M;
    public final int N;

    public class a extends vi1.c {
        public final c a;
        public vi1.g b = nextPiece();

        public a() {
            this.a = new c(vsd.this, null);
        }

        /* JADX WARN: Type inference failed for: r0v5, types: [vi1$g] */
        private vi1.g nextPiece() {
            if (this.a.hasNext()) {
                return this.a.next().iterator();
            }
            return null;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.b != null;
        }

        @Override // vi1.g
        public byte nextByte() {
            vi1.g gVar = this.b;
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

    public static final class c implements Iterator<vi1.i> {
        public final ArrayDeque<vsd> a;
        public vi1.i b;

        public /* synthetic */ c(vi1 vi1Var, a aVar) {
            this(vi1Var);
        }

        private vi1.i getLeafByLeft(vi1 root) {
            while (root instanceof vsd) {
                vsd vsdVar = (vsd) root;
                this.a.push(vsdVar);
                root = vsdVar.H;
            }
            return (vi1.i) root;
        }

        private vi1.i getNextNonEmptyLeaf() {
            vi1.i leafByLeft;
            do {
                ArrayDeque<vsd> arrayDeque = this.a;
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

        private c(vi1 root) {
            if (!(root instanceof vsd)) {
                this.a = null;
                this.b = (vi1.i) root;
                return;
            }
            vsd vsdVar = (vsd) root;
            ArrayDeque<vsd> arrayDeque = new ArrayDeque<>(vsdVar.e());
            this.a = arrayDeque;
            arrayDeque.push(vsdVar);
            this.b = getLeafByLeft(vsdVar.H);
        }

        @Override // java.util.Iterator
        public vi1.i next() {
            vi1.i iVar = this.b;
            if (iVar == null) {
                throw new NoSuchElementException();
            }
            this.b = getNextNonEmptyLeaf();
            return iVar;
        }
    }

    public /* synthetic */ vsd(vi1 vi1Var, vi1 vi1Var2, a aVar) {
        this(vi1Var, vi1Var2);
    }

    private static vi1 concatenateBytes(vi1 left, vi1 right) {
        int size = left.size();
        int size2 = right.size();
        byte[] bArr = new byte[size + size2];
        left.copyTo(bArr, 0, 0, size);
        right.copyTo(bArr, 0, size, size2);
        return vi1.n(bArr);
    }

    private boolean equalsFragments(vi1 vi1Var) {
        vi1.i next;
        a aVar = null;
        c cVar = new c(this, aVar);
        vi1.i next2 = cVar.next();
        c cVar2 = new c(vi1Var, aVar);
        vi1.i next3 = cVar2.next();
        int i = 0;
        int i2 = 0;
        int i3 = 0;
        while (true) {
            int size = next2.size() - i;
            int size2 = next3.size() - i2;
            int iMin = Math.min(size, size2);
            if (!(i == 0 ? next2.t(next3, i2, iMin) : next3.t(next2, i, iMin))) {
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

    public static vi1 v(vi1 left, vi1 right) {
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
        if (left instanceof vsd) {
            vsd vsdVar = (vsd) left;
            if (vsdVar.L.size() + right.size() < 128) {
                return new vsd(vsdVar.H, concatenateBytes(vsdVar.L, right));
            }
            if (vsdVar.H.e() > vsdVar.L.e() && vsdVar.e() > right.e()) {
                return new vsd(vsdVar.H, new vsd(vsdVar.L, right));
            }
        }
        return size >= w(Math.max(left.e(), right.e()) + 1) ? new vsd(left, right) : new b(null).balance(left, right);
    }

    public static int w(int depth) {
        int[] iArr = Q;
        if (depth >= iArr.length) {
            return Integer.MAX_VALUE;
        }
        return iArr[depth];
    }

    public static vsd x(vi1 left, vi1 right) {
        return new vsd(left, right);
    }

    @Override // defpackage.vi1
    public ByteBuffer asReadOnlyByteBuffer() {
        return ByteBuffer.wrap(toByteArray()).asReadOnlyBuffer();
    }

    @Override // defpackage.vi1
    public List<ByteBuffer> asReadOnlyByteBufferList() {
        ArrayList arrayList = new ArrayList();
        c cVar = new c(this, null);
        while (cVar.hasNext()) {
            arrayList.add(cVar.next().asReadOnlyByteBuffer());
        }
        return arrayList;
    }

    @Override // defpackage.vi1
    public byte byteAt(int index) {
        vi1.b(index, this.F);
        return internalByteAt(index);
    }

    @Override // defpackage.vi1
    public void copyTo(ByteBuffer target) {
        this.H.copyTo(target);
        this.L.copyTo(target);
    }

    @Override // defpackage.vi1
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

    @Override // defpackage.vi1
    public int e() {
        return this.N;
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
        if (this.F != vi1Var.size()) {
            return false;
        }
        if (this.F == 0) {
            return true;
        }
        int iK = k();
        int iK2 = vi1Var.k();
        if (iK == 0 || iK2 == 0 || iK == iK2) {
            return equalsFragments(vi1Var);
        }
        return false;
    }

    @Override // defpackage.vi1
    public boolean f() {
        return this.F >= w(this.N);
    }

    @Override // defpackage.vi1
    public int i(int h, int offset, int length) {
        int i = offset + length;
        int i2 = this.M;
        if (i <= i2) {
            return this.H.i(h, offset, length);
        }
        if (offset >= i2) {
            return this.L.i(h, offset - i2, length);
        }
        int i3 = i2 - offset;
        return this.L.i(this.H.i(h, offset, i3), 0, length - i3);
    }

    @Override // defpackage.vi1
    public byte internalByteAt(int index) {
        int i = this.M;
        return index < i ? this.H.internalByteAt(index) : this.L.internalByteAt(index - i);
    }

    @Override // defpackage.vi1
    public boolean isValidUtf8() {
        int iJ = this.H.j(0, 0, this.M);
        vi1 vi1Var = this.L;
        return vi1Var.j(iJ, 0, vi1Var.size()) == 0;
    }

    @Override // defpackage.vi1
    public int j(int state, int offset, int length) {
        int i = offset + length;
        int i2 = this.M;
        if (i <= i2) {
            return this.H.j(state, offset, length);
        }
        if (offset >= i2) {
            return this.L.j(state, offset - i2, length);
        }
        int i3 = i2 - offset;
        return this.L.j(this.H.j(state, offset, i3), 0, length - i3);
    }

    @Override // defpackage.vi1
    public String l(Charset charset) {
        return new String(toByteArray(), charset);
    }

    @Override // defpackage.vi1
    public n42 newCodedInput() {
        return n42.b(asReadOnlyByteBufferList(), true);
    }

    @Override // defpackage.vi1
    public InputStream newInput() {
        return new d();
    }

    @Override // defpackage.vi1
    public void p(mi1 output) throws IOException {
        this.H.p(output);
        this.L.p(output);
    }

    @Override // defpackage.vi1
    public void r(OutputStream out, int sourceOffset, int numberToWrite) throws IOException {
        int i = sourceOffset + numberToWrite;
        int i2 = this.M;
        if (i <= i2) {
            this.H.r(out, sourceOffset, numberToWrite);
        } else {
            if (sourceOffset >= i2) {
                this.L.r(out, sourceOffset - i2, numberToWrite);
                return;
            }
            int i3 = i2 - sourceOffset;
            this.H.r(out, sourceOffset, i3);
            this.L.r(out, 0, numberToWrite - i3);
        }
    }

    @Override // defpackage.vi1
    public void s(mi1 output) throws IOException {
        this.L.s(output);
        this.H.s(output);
    }

    @Override // defpackage.vi1
    public int size() {
        return this.F;
    }

    @Override // defpackage.vi1
    public vi1 substring(int beginIndex, int endIndex) {
        int iC = vi1.c(beginIndex, endIndex, this.F);
        if (iC == 0) {
            return vi1.e;
        }
        if (iC == this.F) {
            return this;
        }
        int i = this.M;
        if (endIndex <= i) {
            return this.H.substring(beginIndex, endIndex);
        }
        return beginIndex >= i ? this.L.substring(beginIndex - i, endIndex - i) : new vsd(this.H.substring(beginIndex), this.L.substring(0, endIndex - this.M));
    }

    public Object writeReplace() {
        return vi1.n(toByteArray());
    }

    @Override // defpackage.vi1
    public void writeTo(OutputStream outputStream) throws IOException {
        this.H.writeTo(outputStream);
        this.L.writeTo(outputStream);
    }

    public static class b {
        public final ArrayDeque<vi1> a;

        private b() {
            this.a = new ArrayDeque<>();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public vi1 balance(vi1 left, vi1 right) {
            doBalance(left);
            doBalance(right);
            vi1 vi1VarPop = this.a.pop();
            while (!this.a.isEmpty()) {
                vi1VarPop = new vsd(this.a.pop(), vi1VarPop, null);
            }
            return vi1VarPop;
        }

        private void doBalance(vi1 root) {
            if (root.f()) {
                insert(root);
                return;
            }
            if (root instanceof vsd) {
                vsd vsdVar = (vsd) root;
                doBalance(vsdVar.H);
                doBalance(vsdVar.L);
            } else {
                throw new IllegalArgumentException("Has a new type of ByteString been created? Found " + root.getClass());
            }
        }

        private int getDepthBinForLength(int length) {
            int iBinarySearch = Arrays.binarySearch(vsd.Q, length);
            return iBinarySearch < 0 ? (-(iBinarySearch + 1)) - 1 : iBinarySearch;
        }

        private void insert(vi1 byteString) {
            a aVar;
            int depthBinForLength = getDepthBinForLength(byteString.size());
            int iW = vsd.w(depthBinForLength + 1);
            if (this.a.isEmpty() || this.a.peek().size() >= iW) {
                this.a.push(byteString);
                return;
            }
            int iW2 = vsd.w(depthBinForLength);
            vi1 vi1VarPop = this.a.pop();
            while (true) {
                aVar = null;
                if (this.a.isEmpty() || this.a.peek().size() >= iW2) {
                    break;
                } else {
                    vi1VarPop = new vsd(this.a.pop(), vi1VarPop, aVar);
                }
            }
            vsd vsdVar = new vsd(vi1VarPop, byteString, aVar);
            while (!this.a.isEmpty()) {
                if (this.a.peek().size() >= vsd.w(getDepthBinForLength(vsdVar.size()) + 1)) {
                    break;
                } else {
                    vsdVar = new vsd(this.a.pop(), vsdVar, aVar);
                }
            }
            this.a.push(vsdVar);
        }

        public /* synthetic */ b(a aVar) {
            this();
        }
    }

    private vsd(vi1 left, vi1 right) {
        this.H = left;
        this.L = right;
        int size = left.size();
        this.M = size;
        this.F = size + right.size();
        this.N = Math.max(left.e(), right.e()) + 1;
    }

    @Override // defpackage.vi1, java.lang.Iterable
    public Iterator<Byte> iterator() {
        return new a();
    }

    public class d extends InputStream {
        public c a;
        public vi1.i b;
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
                        vi1.i next = this.a.next();
                        this.b = next;
                        this.c = next.size();
                    }
                }
            }
        }

        private int availableInternal() {
            return vsd.this.size() - (this.e + this.d);
        }

        private void initialize() {
            c cVar = new c(vsd.this, null);
            this.a = cVar;
            vi1.i next = cVar.next();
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
            vi1.i iVar = this.b;
            if (iVar == null) {
                return -1;
            }
            int i = this.d;
            this.d = i + 1;
            return iVar.byteAt(i) & 255;
        }
    }
}
