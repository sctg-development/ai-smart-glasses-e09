package defpackage;

import java.math.BigInteger;
import java.nio.ByteBuffer;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;

/* JADX INFO: loaded from: classes5.dex */
public class as5 {
    public static final int h = 0;
    public static final int i = 1;
    public static final int j = 2;
    public static final int k = 3;
    public static final int l = 4;
    public static final int m = 7;
    public static final int n = 0;
    public static final int o = 1;
    public static final int p = 2;
    public static final int q = 3;
    public static final /* synthetic */ boolean r = false;
    public final w8d a;
    public final ArrayList<b> b;
    public final HashMap<String, Integer> c;
    public final HashMap<String, Integer> d;
    public final int e;
    public boolean f;
    public Comparator<b> g;

    public class a implements Comparator<b> {
        public a() {
        }

        @Override // java.util.Comparator
        public int compare(b bVar, b bVar2) {
            byte b;
            byte b2;
            int i = bVar.e;
            int i2 = bVar2.e;
            do {
                b = as5.this.a.get(i);
                b2 = as5.this.a.get(i2);
                if (b == 0) {
                    return b - b2;
                }
                i++;
                i2++;
            } while (b == b2);
            return b - b2;
        }
    }

    public static class b {
        public static final /* synthetic */ boolean f = false;
        public final int a;
        public final int b;
        public final double c;
        public long d;
        public int e;

        public b(int i, int i2, int i3, long j) {
            this.e = i;
            this.a = i2;
            this.b = i3;
            this.d = j;
            this.c = Double.MIN_VALUE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public int elemWidth(int i, int i2) {
            return elemWidth(this.a, this.b, this.d, i, i2);
        }

        public static b f(int i, int i2, int i3, int i4) {
            return new b(i, i3, i4, i2);
        }

        public static b g(int i, boolean z) {
            return new b(i, 26, 0, z ? 1L : 0L);
        }

        public static b h(int i, float f2) {
            return new b(i, 3, 2, f2);
        }

        public static b i(int i, double d) {
            return new b(i, 3, 3, d);
        }

        public static b j(int i, int i2) {
            return new b(i, 1, 1, i2);
        }

        public static b k(int i, int i2) {
            return new b(i, 1, 2, i2);
        }

        public static b l(int i, long j) {
            return new b(i, 1, 3, j);
        }

        public static b m(int i, int i2) {
            return new b(i, 1, 0, i2);
        }

        public static b n(int i, int i2) {
            return new b(i, 2, 1, i2);
        }

        public static b o(int i, int i2) {
            return new b(i, 2, 2, i2);
        }

        public static b p(int i, long j) {
            return new b(i, 2, 3, j);
        }

        private static byte packedType(int i, int i2) {
            return (byte) (i | (i2 << 2));
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static int paddingBytes(int i, int i2) {
            return ((~i) + 1) & (i2 - 1);
        }

        public static b q(int i, int i2) {
            return new b(i, 2, 0, i2);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public byte storedPackedType() {
            return storedPackedType(0);
        }

        private int storedWidth(int i) {
            return yr5.g(this.a) ? Math.max(this.b, i) : this.b;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static int elemWidth(int i, int i2, long j, int i3, int i4) {
            if (yr5.g(i)) {
                return i2;
            }
            for (int i5 = 1; i5 <= 32; i5 *= 2) {
                int iB = as5.b((int) (((long) ((paddingBytes(i3, i5) + i3) + (i4 * i5))) - j));
                if ((1 << iB) == i5) {
                    return iB;
                }
            }
            return 3;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public byte storedPackedType(int i) {
            return packedType(storedWidth(i), this.a);
        }

        public b(int i, int i2, int i3, double d) {
            this.e = i;
            this.a = i2;
            this.b = i3;
            this.c = d;
            this.d = Long.MIN_VALUE;
        }
    }

    public as5(int i2) {
        this(new x60(i2), 1);
    }

    private int align(int i2) {
        int i3 = 1 << i2;
        int iPaddingBytes = b.paddingBytes(this.a.writePosition(), i3);
        while (true) {
            int i4 = iPaddingBytes - 1;
            if (iPaddingBytes == 0) {
                return i3;
            }
            this.a.put((byte) 0);
            iPaddingBytes = i4;
        }
    }

    public static int b(long j2) {
        if (j2 <= yr5.j.a((byte) -1)) {
            return 0;
        }
        if (j2 <= yr5.j.c((short) -1)) {
            return 1;
        }
        return j2 <= yr5.j.b(-1) ? 2 : 3;
    }

    private b createKeyVector(int i2, int i3) {
        long j2 = i3;
        int iMax = Math.max(0, b(j2));
        int i4 = i2;
        while (i4 < this.b.size()) {
            i4++;
            iMax = Math.max(iMax, b.elemWidth(4, 0, this.b.get(i4).e, this.a.writePosition(), i4));
        }
        int iAlign = align(iMax);
        writeInt(j2, iAlign);
        int iWritePosition = this.a.writePosition();
        while (i2 < this.b.size()) {
            int i5 = this.b.get(i2).e;
            writeOffset(this.b.get(i2).e, iAlign);
            i2++;
        }
        return new b(-1, yr5.j(4, 0), iMax, iWritePosition);
    }

    private b createVector(int i2, int i3, int i4, boolean z, boolean z2, b bVar) {
        int i5;
        int iJ;
        int i6 = i4;
        long j2 = i6;
        int iMax = Math.max(0, b(j2));
        if (bVar != null) {
            iMax = Math.max(iMax, bVar.elemWidth(this.a.writePosition(), 0));
            i5 = 3;
        } else {
            i5 = 1;
        }
        int i7 = 4;
        int iMax2 = iMax;
        for (int i8 = i3; i8 < this.b.size(); i8++) {
            iMax2 = Math.max(iMax2, this.b.get(i8).elemWidth(this.a.writePosition(), i8 + i5));
            if (z && i8 == i3) {
                i7 = this.b.get(i8).a;
                if (!yr5.i(i7)) {
                    throw new yr5.b("TypedVector does not support this element type");
                }
            }
        }
        int i9 = i3;
        int iAlign = align(iMax2);
        if (bVar != null) {
            writeOffset(bVar.d, iAlign);
            writeInt(1 << bVar.b, iAlign);
        }
        if (!z2) {
            writeInt(j2, iAlign);
        }
        int iWritePosition = this.a.writePosition();
        for (int i10 = i9; i10 < this.b.size(); i10++) {
            writeAny(this.b.get(i10), iAlign);
        }
        if (!z) {
            while (i9 < this.b.size()) {
                this.a.put(this.b.get(i9).storedPackedType(iMax2));
                i9++;
            }
        }
        if (bVar != null) {
            iJ = 9;
        } else if (z) {
            if (!z2) {
                i6 = 0;
            }
            iJ = yr5.j(i7, i6);
        } else {
            iJ = 10;
        }
        return new b(i2, iJ, iMax2, iWritePosition);
    }

    private int putKey(String str) {
        if (str == null) {
            return -1;
        }
        int iWritePosition = this.a.writePosition();
        if ((this.e & 1) == 0) {
            byte[] bytes = str.getBytes(StandardCharsets.UTF_8);
            this.a.put(bytes, 0, bytes.length);
            this.a.put((byte) 0);
            this.c.put(str, Integer.valueOf(iWritePosition));
            return iWritePosition;
        }
        Integer num = this.c.get(str);
        if (num != null) {
            return num.intValue();
        }
        byte[] bytes2 = str.getBytes(StandardCharsets.UTF_8);
        this.a.put(bytes2, 0, bytes2.length);
        this.a.put((byte) 0);
        this.c.put(str, Integer.valueOf(iWritePosition));
        return iWritePosition;
    }

    private void writeAny(b bVar, int i2) {
        int i3 = bVar.a;
        if (i3 != 0 && i3 != 1 && i3 != 2) {
            if (i3 == 3) {
                writeDouble(bVar.c, i2);
                return;
            } else if (i3 != 26) {
                writeOffset(bVar.d, i2);
                return;
            }
        }
        writeInt(bVar.d, i2);
    }

    private b writeBlob(int i2, byte[] bArr, int i3, boolean z) {
        int iB = b(bArr.length);
        writeInt(bArr.length, align(iB));
        int iWritePosition = this.a.writePosition();
        this.a.put(bArr, 0, bArr.length);
        if (z) {
            this.a.put((byte) 0);
        }
        return b.f(i2, iWritePosition, i3, iB);
    }

    private void writeDouble(double d, int i2) {
        if (i2 == 4) {
            this.a.putFloat((float) d);
        } else if (i2 == 8) {
            this.a.putDouble(d);
        }
    }

    private void writeInt(long j2, int i2) {
        if (i2 == 1) {
            this.a.put((byte) j2);
            return;
        }
        if (i2 == 2) {
            this.a.putShort((short) j2);
        } else if (i2 == 4) {
            this.a.putInt((int) j2);
        } else {
            if (i2 != 8) {
                return;
            }
            this.a.putLong(j2);
        }
    }

    private void writeOffset(long j2, int i2) {
        writeInt((int) (((long) this.a.writePosition()) - j2), i2);
    }

    private b writeString(int i2, String str) {
        return writeBlob(i2, str.getBytes(StandardCharsets.UTF_8), 5, true);
    }

    public int endMap(String str, int i2) {
        int iPutKey = putKey(str);
        ArrayList<b> arrayList = this.b;
        Collections.sort(arrayList.subList(i2, arrayList.size()), this.g);
        b bVarCreateVector = createVector(iPutKey, i2, this.b.size() - i2, false, false, createKeyVector(i2, this.b.size() - i2));
        while (this.b.size() > i2) {
            ArrayList<b> arrayList2 = this.b;
            arrayList2.remove(arrayList2.size() - 1);
        }
        this.b.add(bVarCreateVector);
        return (int) bVarCreateVector.d;
    }

    public int endVector(String str, int i2, boolean z, boolean z2) {
        b bVarCreateVector = createVector(putKey(str), i2, this.b.size() - i2, z, z2, null);
        while (this.b.size() > i2) {
            ArrayList<b> arrayList = this.b;
            arrayList.remove(arrayList.size() - 1);
        }
        this.b.add(bVarCreateVector);
        return (int) bVarCreateVector.d;
    }

    public ByteBuffer finish() {
        int iAlign = align(this.b.get(0).elemWidth(this.a.writePosition(), 0));
        writeAny(this.b.get(0), iAlign);
        this.a.put(this.b.get(0).storedPackedType());
        this.a.put((byte) iAlign);
        this.f = true;
        return ByteBuffer.wrap(this.a.data(), 0, this.a.writePosition());
    }

    public w8d getBuffer() {
        return this.a;
    }

    public int putBlob(byte[] bArr) {
        return putBlob(null, bArr);
    }

    public void putBoolean(boolean z) {
        putBoolean(null, z);
    }

    public void putFloat(float f) {
        putFloat((String) null, f);
    }

    public void putInt(int i2) {
        putInt((String) null, i2);
    }

    public int putString(String str) {
        return putString(null, str);
    }

    public void putUInt(int i2) {
        putUInt(null, i2);
    }

    public void putUInt64(BigInteger bigInteger) {
        putUInt64(null, bigInteger.longValue());
    }

    public int startMap() {
        return this.b.size();
    }

    public int startVector() {
        return this.b.size();
    }

    public as5() {
        this(256);
    }

    private void putUInt64(String str, long j2) {
        this.b.add(b.p(putKey(str), j2));
    }

    public int putBlob(String str, byte[] bArr) {
        b bVarWriteBlob = writeBlob(putKey(str), bArr, 25, false);
        this.b.add(bVarWriteBlob);
        return (int) bVarWriteBlob.d;
    }

    public void putBoolean(String str, boolean z) {
        this.b.add(b.g(putKey(str), z));
    }

    public void putFloat(String str, float f) {
        this.b.add(b.h(putKey(str), f));
    }

    public void putInt(String str, int i2) {
        putInt(str, i2);
    }

    public int putString(String str, String str2) {
        int iPutKey = putKey(str);
        if ((this.e & 2) == 0) {
            b bVarWriteString = writeString(iPutKey, str2);
            this.b.add(bVarWriteString);
            return (int) bVarWriteString.d;
        }
        Integer num = this.d.get(str2);
        if (num != null) {
            this.b.add(b.f(iPutKey, num.intValue(), 5, b(str2.length())));
            return num.intValue();
        }
        b bVarWriteString2 = writeString(iPutKey, str2);
        this.d.put(str2, Integer.valueOf((int) bVarWriteString2.d));
        this.b.add(bVarWriteString2);
        return (int) bVarWriteString2.d;
    }

    public void putUInt(long j2) {
        putUInt(null, j2);
    }

    @Deprecated
    public as5(ByteBuffer byteBuffer, int i2) {
        this(new x60(byteBuffer.array()), i2);
    }

    private void putUInt(String str, long j2) {
        b bVarP;
        int iPutKey = putKey(str);
        int iB = b(j2);
        if (iB == 0) {
            bVarP = b.q(iPutKey, (int) j2);
        } else if (iB == 1) {
            bVarP = b.n(iPutKey, (int) j2);
        } else if (iB == 2) {
            bVarP = b.o(iPutKey, (int) j2);
        } else {
            bVarP = b.p(iPutKey, j2);
        }
        this.b.add(bVarP);
    }

    public void putFloat(double d) {
        putFloat((String) null, d);
    }

    public void putInt(String str, long j2) {
        int iPutKey = putKey(str);
        if (-128 <= j2 && j2 <= 127) {
            this.b.add(b.m(iPutKey, (int) j2));
            return;
        }
        if (-32768 <= j2 && j2 <= 32767) {
            this.b.add(b.j(iPutKey, (int) j2));
        } else if (-2147483648L <= j2 && j2 <= 2147483647L) {
            this.b.add(b.k(iPutKey, (int) j2));
        } else {
            this.b.add(b.l(iPutKey, j2));
        }
    }

    public as5(w8d w8dVar, int i2) {
        this.b = new ArrayList<>();
        this.c = new HashMap<>();
        this.d = new HashMap<>();
        this.f = false;
        this.g = new a();
        this.a = w8dVar;
        this.e = i2;
    }

    public void putFloat(String str, double d) {
        this.b.add(b.i(putKey(str), d));
    }

    public void putInt(long j2) {
        putInt((String) null, j2);
    }

    public as5(ByteBuffer byteBuffer) {
        this(byteBuffer, 1);
    }
}
