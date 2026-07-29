package defpackage;

import java.nio.ByteBuffer;
import java.nio.charset.StandardCharsets;

/* JADX INFO: loaded from: classes3.dex */
public class xr5 {
    public static final int A = 26;
    public static final int B = 36;
    public static final l8d C = new y60(new byte[]{0}, 1);
    public static final /* synthetic */ boolean D = false;
    public static final int a = 0;
    public static final int b = 1;
    public static final int c = 2;
    public static final int d = 3;
    public static final int e = 4;
    public static final int f = 5;
    public static final int g = 6;
    public static final int h = 7;
    public static final int i = 8;
    public static final int j = 9;
    public static final int k = 10;
    public static final int l = 11;
    public static final int m = 12;
    public static final int n = 13;
    public static final int o = 14;
    public static final int p = 15;
    public static final int q = 16;
    public static final int r = 17;
    public static final int s = 18;
    public static final int t = 19;
    public static final int u = 20;
    public static final int v = 21;
    public static final int w = 22;
    public static final int x = 23;
    public static final int y = 24;
    public static final int z = 25;

    public static class a extends h {
        public static final a e = new a(xr5.C, 1, 1);
        public static final /* synthetic */ boolean f = false;

        public a(l8d l8dVar, int i, int i2) {
            super(l8dVar, i, i2);
        }

        public static a empty() {
            return e;
        }

        public ByteBuffer data() {
            ByteBuffer byteBufferWrap = ByteBuffer.wrap(this.a.data());
            byteBufferWrap.position(this.b);
            byteBufferWrap.limit(this.b + size());
            return byteBufferWrap.asReadOnlyBuffer().slice();
        }

        public byte get(int i) {
            return this.a.get(this.b + i);
        }

        public byte[] getBytes() {
            int size = size();
            byte[] bArr = new byte[size];
            for (int i = 0; i < size; i++) {
                bArr[i] = this.a.get(this.b + i);
            }
            return bArr;
        }

        @Override // xr5.h
        public /* bridge */ /* synthetic */ int size() {
            return super.size();
        }

        @Override // xr5.f
        public String toString() {
            return this.a.getString(this.b, size());
        }

        @Override // xr5.f
        public StringBuilder toString(StringBuilder sb) {
            sb.append('\"');
            sb.append(this.a.getString(this.b, size()));
            sb.append('\"');
            return sb;
        }
    }

    public static class b extends RuntimeException {
        public b(String str) {
            super(str);
        }
    }

    public static class c extends f {
        public static final c d = new c(xr5.C, 0, 0);

        public c(l8d l8dVar, int i, int i2) {
            super(l8dVar, i, i2);
        }

        public static c empty() {
            return d;
        }

        public int b(byte[] bArr) {
            byte b;
            byte b2;
            int i = this.b;
            int i2 = 0;
            do {
                b = this.a.get(i);
                b2 = bArr[i2];
                if (b == 0) {
                    return b - b2;
                }
                i++;
                i2++;
                if (i2 == bArr.length) {
                    return b - b2;
                }
            } while (b == b2);
            return b - b2;
        }

        public boolean equals(Object obj) {
            if (!(obj instanceof c)) {
                return false;
            }
            c cVar = (c) obj;
            return cVar.b == this.b && cVar.c == this.c;
        }

        public int hashCode() {
            return this.b ^ this.c;
        }

        @Override // xr5.f
        public StringBuilder toString(StringBuilder sb) {
            sb.append(toString());
            return sb;
        }

        @Override // xr5.f
        public String toString() {
            int i = this.b;
            while (this.a.get(i) != 0) {
                i++;
            }
            int i2 = this.b;
            return this.a.getString(i2, i - i2);
        }
    }

    public static class d {
        public final i a;

        public d(i iVar) {
            this.a = iVar;
        }

        public c get(int i) {
            if (i >= size()) {
                return c.d;
            }
            i iVar = this.a;
            int i2 = iVar.b + (i * iVar.c);
            i iVar2 = this.a;
            l8d l8dVar = iVar2.a;
            return new c(l8dVar, xr5.indirect(l8dVar, i2, iVar2.c), 1);
        }

        public int size() {
            return this.a.size();
        }

        public String toString() {
            StringBuilder sb = new StringBuilder();
            sb.append(g2.k);
            for (int i = 0; i < this.a.size(); i++) {
                this.a.get(i).b(sb);
                if (i != this.a.size() - 1) {
                    sb.append(", ");
                }
            }
            sb.append("]");
            return sb.toString();
        }
    }

    public static class e extends k {
        public static final e f = new e(xr5.C, 1, 1);

        public e(l8d l8dVar, int i, int i2) {
            super(l8dVar, i, i2);
        }

        private int binarySearch(d dVar, byte[] bArr) {
            int size = dVar.size() - 1;
            int i = 0;
            while (i <= size) {
                int i2 = (i + size) >>> 1;
                int iB = dVar.get(i2).b(bArr);
                if (iB < 0) {
                    i = i2 + 1;
                } else {
                    if (iB <= 0) {
                        return i2;
                    }
                    size = i2 - 1;
                }
            }
            return -(i + 1);
        }

        public static e empty() {
            return f;
        }

        public g get(String str) {
            return get(str.getBytes(StandardCharsets.UTF_8));
        }

        public d keys() {
            int i = this.b - (this.c * 3);
            l8d l8dVar = this.a;
            int iIndirect = xr5.indirect(l8dVar, i, this.c);
            l8d l8dVar2 = this.a;
            int i2 = this.c;
            return new d(new i(l8dVar, iIndirect, xr5.readInt(l8dVar2, i + i2, i2), 4));
        }

        @Override // xr5.k, xr5.f
        public StringBuilder toString(StringBuilder sb) {
            sb.append("{ ");
            d dVarKeys = keys();
            int size = size();
            k kVarValues = values();
            for (int i = 0; i < size; i++) {
                sb.append('\"');
                sb.append(dVarKeys.get(i).toString());
                sb.append("\" : ");
                sb.append(kVarValues.get(i).toString());
                if (i != size - 1) {
                    sb.append(", ");
                }
            }
            sb.append(" }");
            return sb;
        }

        public k values() {
            return new k(this.a, this.b, this.c);
        }

        public g get(byte[] bArr) {
            d dVarKeys = keys();
            int size = dVarKeys.size();
            int iBinarySearch = binarySearch(dVarKeys, bArr);
            return (iBinarySearch < 0 || iBinarySearch >= size) ? g.f : get(iBinarySearch);
        }
    }

    public static abstract class f {
        public l8d a;
        public int b;
        public int c;

        public f(l8d l8dVar, int i, int i2) {
            this.a = l8dVar;
            this.b = i;
            this.c = i2;
        }

        public String toString() {
            return toString(new StringBuilder(128)).toString();
        }

        public abstract StringBuilder toString(StringBuilder sb);
    }

    public static class g {
        public static final g f = new g(xr5.C, 0, 1, 0);
        public l8d a;
        public int b;
        public int c;
        public int d;
        public int e;

        public g(l8d l8dVar, int i, int i2, int i3) {
            this(l8dVar, i, i2, 1 << (i3 & 3), i3 >> 2);
        }

        public a asBlob() {
            if (!isBlob() && !isString()) {
                return a.empty();
            }
            l8d l8dVar = this.a;
            return new a(l8dVar, xr5.indirect(l8dVar, this.b, this.c), this.d);
        }

        public boolean asBoolean() {
            if (isBoolean()) {
                return this.a.get(this.b) != 0;
            }
            return asUInt() != 0;
        }

        public double asFloat() {
            int i = this.e;
            if (i == 3) {
                return xr5.readDouble(this.a, this.b, this.c);
            }
            if (i == 1) {
                return xr5.readInt(this.a, this.b, this.c);
            }
            if (i != 2) {
                if (i == 5) {
                    return Double.parseDouble(asString());
                }
                if (i == 6) {
                    l8d l8dVar = this.a;
                    return xr5.readInt(l8dVar, xr5.indirect(l8dVar, this.b, this.c), this.d);
                }
                if (i == 7) {
                    l8d l8dVar2 = this.a;
                    return xr5.readUInt(l8dVar2, xr5.indirect(l8dVar2, this.b, this.c), this.d);
                }
                if (i == 8) {
                    l8d l8dVar3 = this.a;
                    return xr5.readDouble(l8dVar3, xr5.indirect(l8dVar3, this.b, this.c), this.d);
                }
                if (i == 10) {
                    return asVector().size();
                }
                if (i != 26) {
                    return 0.0d;
                }
            }
            return xr5.readUInt(this.a, this.b, this.c);
        }

        public int asInt() {
            int i = this.e;
            if (i == 1) {
                return xr5.readInt(this.a, this.b, this.c);
            }
            if (i == 2) {
                return (int) xr5.readUInt(this.a, this.b, this.c);
            }
            if (i == 3) {
                return (int) xr5.readDouble(this.a, this.b, this.c);
            }
            if (i == 5) {
                return Integer.parseInt(asString());
            }
            if (i == 6) {
                l8d l8dVar = this.a;
                return xr5.readInt(l8dVar, xr5.indirect(l8dVar, this.b, this.c), this.d);
            }
            if (i == 7) {
                l8d l8dVar2 = this.a;
                return (int) xr5.readUInt(l8dVar2, xr5.indirect(l8dVar2, this.b, this.c), this.c);
            }
            if (i == 8) {
                l8d l8dVar3 = this.a;
                return (int) xr5.readDouble(l8dVar3, xr5.indirect(l8dVar3, this.b, this.c), this.d);
            }
            if (i == 10) {
                return asVector().size();
            }
            if (i != 26) {
                return 0;
            }
            return xr5.readInt(this.a, this.b, this.c);
        }

        public c asKey() {
            if (!isKey()) {
                return c.empty();
            }
            l8d l8dVar = this.a;
            return new c(l8dVar, xr5.indirect(l8dVar, this.b, this.c), this.d);
        }

        public long asLong() {
            int i = this.e;
            if (i == 1) {
                return xr5.readLong(this.a, this.b, this.c);
            }
            if (i == 2) {
                return xr5.readUInt(this.a, this.b, this.c);
            }
            if (i == 3) {
                return (long) xr5.readDouble(this.a, this.b, this.c);
            }
            if (i == 5) {
                try {
                    return Long.parseLong(asString());
                } catch (NumberFormatException unused) {
                    return 0L;
                }
            }
            if (i == 6) {
                l8d l8dVar = this.a;
                return xr5.readLong(l8dVar, xr5.indirect(l8dVar, this.b, this.c), this.d);
            }
            if (i == 7) {
                l8d l8dVar2 = this.a;
                return xr5.readUInt(l8dVar2, xr5.indirect(l8dVar2, this.b, this.c), this.c);
            }
            if (i == 8) {
                l8d l8dVar3 = this.a;
                return (long) xr5.readDouble(l8dVar3, xr5.indirect(l8dVar3, this.b, this.c), this.d);
            }
            if (i == 10) {
                return asVector().size();
            }
            if (i != 26) {
                return 0L;
            }
            return xr5.readInt(this.a, this.b, this.c);
        }

        public e asMap() {
            if (!isMap()) {
                return e.empty();
            }
            l8d l8dVar = this.a;
            return new e(l8dVar, xr5.indirect(l8dVar, this.b, this.c), this.d);
        }

        public String asString() {
            if (isString()) {
                int iIndirect = xr5.indirect(this.a, this.b, this.c);
                l8d l8dVar = this.a;
                int i = this.d;
                return this.a.getString(iIndirect, (int) xr5.readUInt(l8dVar, iIndirect - i, i));
            }
            if (!isKey()) {
                return "";
            }
            int iIndirect2 = xr5.indirect(this.a, this.b, this.d);
            int i2 = iIndirect2;
            while (this.a.get(i2) != 0) {
                i2++;
            }
            return this.a.getString(iIndirect2, i2 - iIndirect2);
        }

        public long asUInt() {
            int i = this.e;
            if (i == 2) {
                return xr5.readUInt(this.a, this.b, this.c);
            }
            if (i == 1) {
                return xr5.readLong(this.a, this.b, this.c);
            }
            if (i == 3) {
                return (long) xr5.readDouble(this.a, this.b, this.c);
            }
            if (i == 10) {
                return asVector().size();
            }
            if (i == 26) {
                return xr5.readInt(this.a, this.b, this.c);
            }
            if (i == 5) {
                return Long.parseLong(asString());
            }
            if (i == 6) {
                l8d l8dVar = this.a;
                return xr5.readLong(l8dVar, xr5.indirect(l8dVar, this.b, this.c), this.d);
            }
            if (i == 7) {
                l8d l8dVar2 = this.a;
                return xr5.readUInt(l8dVar2, xr5.indirect(l8dVar2, this.b, this.c), this.d);
            }
            if (i != 8) {
                return 0L;
            }
            l8d l8dVar3 = this.a;
            return (long) xr5.readDouble(l8dVar3, xr5.indirect(l8dVar3, this.b, this.c), this.c);
        }

        public k asVector() {
            if (isVector()) {
                l8d l8dVar = this.a;
                return new k(l8dVar, xr5.indirect(l8dVar, this.b, this.c), this.d);
            }
            int i = this.e;
            if (i == 15) {
                l8d l8dVar2 = this.a;
                return new i(l8dVar2, xr5.indirect(l8dVar2, this.b, this.c), this.d, 4);
            }
            if (!xr5.h(i)) {
                return k.empty();
            }
            l8d l8dVar3 = this.a;
            return new i(l8dVar3, xr5.indirect(l8dVar3, this.b, this.c), this.d, xr5.k(this.e));
        }

        public StringBuilder b(StringBuilder sb) {
            int i = this.e;
            if (i != 36) {
                switch (i) {
                    case 0:
                        sb.append("null");
                        return sb;
                    case 1:
                    case 6:
                        sb.append(asLong());
                        return sb;
                    case 2:
                    case 7:
                        sb.append(asUInt());
                        return sb;
                    case 3:
                    case 8:
                        sb.append(asFloat());
                        return sb;
                    case 4:
                        c cVarAsKey = asKey();
                        sb.append('\"');
                        StringBuilder string = cVarAsKey.toString(sb);
                        string.append('\"');
                        return string;
                    case 5:
                        sb.append('\"');
                        sb.append(asString());
                        sb.append('\"');
                        return sb;
                    case 9:
                        return asMap().toString(sb);
                    case 10:
                        return asVector().toString(sb);
                    case 11:
                    case 12:
                    case 13:
                    case 14:
                    case 15:
                        break;
                    case 16:
                    case 17:
                    case 18:
                    case 19:
                    case 20:
                    case 21:
                    case 22:
                    case 23:
                    case 24:
                        throw new b("not_implemented:" + this.e);
                    case 25:
                        return asBlob().toString(sb);
                    case 26:
                        sb.append(asBoolean());
                        return sb;
                    default:
                        return sb;
                }
            }
            sb.append(asVector());
            return sb;
        }

        public int getType() {
            return this.e;
        }

        public boolean isBlob() {
            return this.e == 25;
        }

        public boolean isBoolean() {
            return this.e == 26;
        }

        public boolean isFloat() {
            int i = this.e;
            return i == 3 || i == 8;
        }

        public boolean isInt() {
            int i = this.e;
            return i == 1 || i == 6;
        }

        public boolean isIntOrUInt() {
            return isInt() || isUInt();
        }

        public boolean isKey() {
            return this.e == 4;
        }

        public boolean isMap() {
            return this.e == 9;
        }

        public boolean isNull() {
            return this.e == 0;
        }

        public boolean isNumeric() {
            return isIntOrUInt() || isFloat();
        }

        public boolean isString() {
            return this.e == 5;
        }

        public boolean isTypedVector() {
            return xr5.h(this.e);
        }

        public boolean isUInt() {
            int i = this.e;
            return i == 2 || i == 7;
        }

        public boolean isVector() {
            int i = this.e;
            return i == 10 || i == 9;
        }

        public String toString() {
            return b(new StringBuilder(128)).toString();
        }

        public g(l8d l8dVar, int i, int i2, int i3, int i4) {
            this.a = l8dVar;
            this.b = i;
            this.c = i2;
            this.d = i3;
            this.e = i4;
        }
    }

    public static abstract class h extends f {
        public final int d;

        public h(l8d l8dVar, int i, int i2) {
            super(l8dVar, i, i2);
            this.d = xr5.readInt(this.a, i - i2, i2);
        }

        public int size() {
            return this.d;
        }
    }

    public static class i extends k {
        public static final i g = new i(xr5.C, 1, 1, 1);
        public final int f;

        public i(l8d l8dVar, int i, int i2, int i3) {
            super(l8dVar, i, i2);
            this.f = i3;
        }

        public static i empty() {
            return g;
        }

        @Override // xr5.k
        public g get(int i) {
            if (i >= size()) {
                return g.f;
            }
            return new g(this.a, this.b + (i * this.c), this.c, 1, this.f);
        }

        public int getElemType() {
            return this.f;
        }

        public boolean isEmptyVector() {
            return this == g;
        }
    }

    public static class j {
        public static int a(byte b) {
            return b & 255;
        }

        public static long b(int i) {
            return ((long) i) & 4294967295L;
        }

        public static int c(short s) {
            return s & czg.d;
        }
    }

    public static class k extends h {
        public static final k e = new k(xr5.C, 1, 1);

        public k(l8d l8dVar, int i, int i2) {
            super(l8dVar, i, i2);
        }

        public static k empty() {
            return e;
        }

        public g get(int i) {
            long size = size();
            long j = i;
            if (j >= size) {
                return g.f;
            }
            return new g(this.a, this.b + (i * this.c), this.c, j.a(this.a.get((int) (((long) this.b) + (size * ((long) this.c)) + j))));
        }

        public boolean isEmpty() {
            return this == e;
        }

        @Override // xr5.h
        public /* bridge */ /* synthetic */ int size() {
            return super.size();
        }

        @Override // xr5.f
        public /* bridge */ /* synthetic */ String toString() {
            return super.toString();
        }

        @Override // xr5.f
        public StringBuilder toString(StringBuilder sb) {
            sb.append("[ ");
            int size = size();
            for (int i = 0; i < size; i++) {
                get(i).b(sb);
                if (i != size - 1) {
                    sb.append(", ");
                }
            }
            sb.append(" ]");
            return sb;
        }
    }

    public static boolean g(int i2) {
        return i2 <= 3 || i2 == 26;
    }

    @Deprecated
    public static g getRoot(ByteBuffer byteBuffer) {
        return getRoot(byteBuffer.hasArray() ? new y60(byteBuffer.array(), byteBuffer.limit()) : new bi1(byteBuffer));
    }

    public static boolean h(int i2) {
        return (i2 >= 11 && i2 <= 15) || i2 == 36;
    }

    public static boolean i(int i2) {
        return (i2 >= 1 && i2 <= 4) || i2 == 26;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static int indirect(l8d l8dVar, int i2, int i3) {
        return (int) (((long) i2) - readUInt(l8dVar, i2, i3));
    }

    public static int j(int i2, int i3) {
        if (i3 == 0) {
            return i2 + 10;
        }
        if (i3 == 2) {
            return i2 + 15;
        }
        if (i3 == 3) {
            return i2 + 18;
        }
        if (i3 != 4) {
            return 0;
        }
        return i2 + 21;
    }

    public static int k(int i2) {
        return i2 - 10;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static double readDouble(l8d l8dVar, int i2, int i3) {
        if (i3 == 4) {
            return l8dVar.getFloat(i2);
        }
        if (i3 != 8) {
            return -1.0d;
        }
        return l8dVar.getDouble(i2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static int readInt(l8d l8dVar, int i2, int i3) {
        return (int) readLong(l8dVar, i2, i3);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static long readLong(l8d l8dVar, int i2, int i3) {
        int i4;
        if (i3 == 1) {
            i4 = l8dVar.get(i2);
        } else if (i3 == 2) {
            i4 = l8dVar.getShort(i2);
        } else {
            if (i3 != 4) {
                if (i3 != 8) {
                    return -1L;
                }
                return l8dVar.getLong(i2);
            }
            i4 = l8dVar.getInt(i2);
        }
        return i4;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static long readUInt(l8d l8dVar, int i2, int i3) {
        if (i3 == 1) {
            return j.a(l8dVar.get(i2));
        }
        if (i3 == 2) {
            return j.c(l8dVar.getShort(i2));
        }
        if (i3 == 4) {
            return j.b(l8dVar.getInt(i2));
        }
        if (i3 != 8) {
            return -1L;
        }
        return l8dVar.getLong(i2);
    }

    public static g getRoot(l8d l8dVar) {
        int iLimit = l8dVar.limit();
        byte b2 = l8dVar.get(iLimit - 1);
        int i2 = iLimit - 2;
        return new g(l8dVar, i2 - b2, b2, j.a(l8dVar.get(i2)));
    }
}
