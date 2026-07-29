package defpackage;

import java.io.EOFException;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.util.Arrays;

/* JADX INFO: loaded from: classes3.dex */
public class v2e {
    public static final int h = 32;
    public final gn a;
    public final int b;
    public final o0c c;
    public a d;
    public a e;
    public a f;
    public long g;

    public static final class a implements gn.a {
        public long a;
        public long b;

        @l1b
        public fn c;

        @l1b
        public a d;

        public a(long j, int i) {
            reset(j, i);
        }

        public a clear() {
            this.c = null;
            a aVar = this.d;
            this.d = null;
            return aVar;
        }

        @Override // gn.a
        public fn getAllocation() {
            return (fn) r80.checkNotNull(this.c);
        }

        public void initialize(fn fnVar, a aVar) {
            this.c = fnVar;
            this.d = aVar;
        }

        @Override // gn.a
        @l1b
        public gn.a next() {
            a aVar = this.d;
            if (aVar == null || aVar.c == null) {
                return null;
            }
            return aVar;
        }

        public void reset(long j, int i) {
            r80.checkState(this.c == null);
            this.a = j;
            this.b = j + ((long) i);
        }

        public int translateOffset(long j) {
            return ((int) (j - this.a)) + this.c.b;
        }
    }

    public v2e(gn gnVar) {
        this.a = gnVar;
        int individualAllocationLength = gnVar.getIndividualAllocationLength();
        this.b = individualAllocationLength;
        this.c = new o0c(32);
        a aVar = new a(0L, individualAllocationLength);
        this.d = aVar;
        this.e = aVar;
        this.f = aVar;
    }

    private void clearAllocationNodes(a aVar) {
        if (aVar.c == null) {
            return;
        }
        this.a.release(aVar);
        aVar.clear();
    }

    private static a getNodeContainingPosition(a aVar, long j) {
        while (j >= aVar.b) {
            aVar = aVar.d;
        }
        return aVar;
    }

    private void postAppend(int i) {
        long j = this.g + ((long) i);
        this.g = j;
        a aVar = this.f;
        if (j == aVar.b) {
            this.f = aVar.d;
        }
    }

    private int preAppend(int i) {
        a aVar = this.f;
        if (aVar.c == null) {
            aVar.initialize(this.a.allocate(), new a(this.f.b, this.b));
        }
        return Math.min(i, (int) (this.f.b - this.g));
    }

    private static a readData(a aVar, long j, ByteBuffer byteBuffer, int i) {
        a nodeContainingPosition = getNodeContainingPosition(aVar, j);
        while (i > 0) {
            int iMin = Math.min(i, (int) (nodeContainingPosition.b - j));
            byteBuffer.put(nodeContainingPosition.c.a, nodeContainingPosition.translateOffset(j), iMin);
            i -= iMin;
            j += (long) iMin;
            if (j == nodeContainingPosition.b) {
                nodeContainingPosition = nodeContainingPosition.d;
            }
        }
        return nodeContainingPosition;
    }

    private static a readEncryptionData(a aVar, ak3 ak3Var, x2e.b bVar, o0c o0cVar) {
        long j = bVar.b;
        int unsignedShort = 1;
        o0cVar.reset(1);
        a data = readData(aVar, j, o0cVar.getData(), 1);
        long j2 = j + 1;
        byte b = o0cVar.getData()[0];
        boolean z = (b & 128) != 0;
        int i = b & 127;
        x83 x83Var = ak3Var.c;
        byte[] bArr = x83Var.a;
        if (bArr == null) {
            x83Var.a = new byte[16];
        } else {
            Arrays.fill(bArr, (byte) 0);
        }
        a data2 = readData(data, j2, x83Var.a, i);
        long j3 = j2 + ((long) i);
        if (z) {
            o0cVar.reset(2);
            data2 = readData(data2, j3, o0cVar.getData(), 2);
            j3 += 2;
            unsignedShort = o0cVar.readUnsignedShort();
        }
        int i2 = unsignedShort;
        int[] iArr = x83Var.d;
        if (iArr == null || iArr.length < i2) {
            iArr = new int[i2];
        }
        int[] iArr2 = iArr;
        int[] iArr3 = x83Var.e;
        if (iArr3 == null || iArr3.length < i2) {
            iArr3 = new int[i2];
        }
        int[] iArr4 = iArr3;
        if (z) {
            int i3 = i2 * 6;
            o0cVar.reset(i3);
            data2 = readData(data2, j3, o0cVar.getData(), i3);
            j3 += (long) i3;
            o0cVar.setPosition(0);
            for (int i4 = 0; i4 < i2; i4++) {
                iArr2[i4] = o0cVar.readUnsignedShort();
                iArr4[i4] = o0cVar.readUnsignedIntToInt();
            }
        } else {
            iArr2[0] = 0;
            iArr4[0] = bVar.a - ((int) (j3 - bVar.b));
        }
        rgg.a aVar2 = (rgg.a) x8h.castNonNull(bVar.c);
        x83Var.set(i2, iArr2, iArr4, aVar2.b, x83Var.a, aVar2.a, aVar2.c, aVar2.d);
        long j4 = bVar.b;
        int i5 = (int) (j3 - j4);
        bVar.b = j4 + ((long) i5);
        bVar.a -= i5;
        return data2;
    }

    private static a readSampleData(a aVar, ak3 ak3Var, x2e.b bVar, o0c o0cVar) {
        if (ak3Var.isEncrypted()) {
            aVar = readEncryptionData(aVar, ak3Var, bVar, o0cVar);
        }
        if (!ak3Var.hasSupplementalData()) {
            ak3Var.ensureSpaceForWrite(bVar.a);
            return readData(aVar, bVar.b, ak3Var.d, bVar.a);
        }
        o0cVar.reset(4);
        a data = readData(aVar, bVar.b, o0cVar.getData(), 4);
        int unsignedIntToInt = o0cVar.readUnsignedIntToInt();
        bVar.b += 4;
        bVar.a -= 4;
        ak3Var.ensureSpaceForWrite(unsignedIntToInt);
        a data2 = readData(data, bVar.b, ak3Var.d, unsignedIntToInt);
        bVar.b += (long) unsignedIntToInt;
        int i = bVar.a - unsignedIntToInt;
        bVar.a = i;
        ak3Var.resetSupplementalData(i);
        return readData(data2, bVar.b, ak3Var.m, bVar.a);
    }

    public void discardDownstreamTo(long j) {
        a aVar;
        if (j == -1) {
            return;
        }
        while (true) {
            aVar = this.d;
            if (j < aVar.b) {
                break;
            }
            this.a.release(aVar.c);
            this.d = this.d.clear();
        }
        if (this.e.a < aVar.a) {
            this.e = aVar;
        }
    }

    public void discardUpstreamSampleBytes(long j) {
        r80.checkArgument(j <= this.g);
        this.g = j;
        if (j != 0) {
            a aVar = this.d;
            if (j != aVar.a) {
                while (this.g > aVar.b) {
                    aVar = aVar.d;
                }
                a aVar2 = (a) r80.checkNotNull(aVar.d);
                clearAllocationNodes(aVar2);
                a aVar3 = new a(aVar.b, this.b);
                aVar.d = aVar3;
                if (this.g == aVar.b) {
                    aVar = aVar3;
                }
                this.f = aVar;
                if (this.e == aVar2) {
                    this.e = aVar3;
                    return;
                }
                return;
            }
        }
        clearAllocationNodes(this.d);
        a aVar4 = new a(this.g, this.b);
        this.d = aVar4;
        this.e = aVar4;
        this.f = aVar4;
    }

    public long getTotalBytesWritten() {
        return this.g;
    }

    public void peekToBuffer(ak3 ak3Var, x2e.b bVar) {
        readSampleData(this.e, ak3Var, bVar, this.c);
    }

    public void readToBuffer(ak3 ak3Var, x2e.b bVar) {
        this.e = readSampleData(this.e, ak3Var, bVar, this.c);
    }

    public void reset() {
        clearAllocationNodes(this.d);
        this.d.reset(0L, this.b);
        a aVar = this.d;
        this.e = aVar;
        this.f = aVar;
        this.g = 0L;
        this.a.trim();
    }

    public void rewind() {
        this.e = this.d;
    }

    public int sampleData(eg3 eg3Var, int i, boolean z) throws IOException {
        int iPreAppend = preAppend(i);
        a aVar = this.f;
        int i2 = eg3Var.read(aVar.c.a, aVar.translateOffset(this.g), iPreAppend);
        if (i2 != -1) {
            postAppend(i2);
            return i2;
        }
        if (z) {
            return -1;
        }
        throw new EOFException();
    }

    private static a readData(a aVar, long j, byte[] bArr, int i) {
        a nodeContainingPosition = getNodeContainingPosition(aVar, j);
        int i2 = i;
        while (i2 > 0) {
            int iMin = Math.min(i2, (int) (nodeContainingPosition.b - j));
            System.arraycopy(nodeContainingPosition.c.a, nodeContainingPosition.translateOffset(j), bArr, i - i2, iMin);
            i2 -= iMin;
            j += (long) iMin;
            if (j == nodeContainingPosition.b) {
                nodeContainingPosition = nodeContainingPosition.d;
            }
        }
        return nodeContainingPosition;
    }

    public void sampleData(o0c o0cVar, int i) {
        while (i > 0) {
            int iPreAppend = preAppend(i);
            a aVar = this.f;
            o0cVar.readBytes(aVar.c.a, aVar.translateOffset(this.g), iPreAppend);
            i -= iPreAppend;
            postAppend(iPreAppend);
        }
    }
}
