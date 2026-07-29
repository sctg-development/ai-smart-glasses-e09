package defpackage;

import java.io.Serializable;

/* JADX INFO: loaded from: classes5.dex */
@rp4
public abstract class b57 {
    public static final char[] a = i77.a.toCharArray();

    public static final class a extends b57 implements Serializable {
        private static final long serialVersionUID = 0;
        public final byte[] b;

        public a(byte[] bytes) {
            this.b = (byte[]) bqc.checkNotNull(bytes);
        }

        @Override // defpackage.b57
        public boolean a(b57 that) {
            if (this.b.length != that.c().length) {
                return false;
            }
            boolean z = true;
            int i = 0;
            while (true) {
                byte[] bArr = this.b;
                if (i >= bArr.length) {
                    return z;
                }
                z &= bArr[i] == that.c()[i];
                i++;
            }
        }

        @Override // defpackage.b57
        public byte[] asBytes() {
            return (byte[]) this.b.clone();
        }

        @Override // defpackage.b57
        public int asInt() {
            byte[] bArr = this.b;
            bqc.checkState(bArr.length >= 4, "HashCode#asInt() requires >= 4 bytes (it only has %s bytes).", bArr.length);
            byte[] bArr2 = this.b;
            return ((bArr2[3] & 255) << 24) | (bArr2[0] & 255) | ((bArr2[1] & 255) << 8) | ((bArr2[2] & 255) << 16);
        }

        @Override // defpackage.b57
        public long asLong() {
            byte[] bArr = this.b;
            bqc.checkState(bArr.length >= 8, "HashCode#asLong() requires >= 8 bytes (it only has %s bytes).", bArr.length);
            return padToLong();
        }

        @Override // defpackage.b57
        public int bits() {
            return this.b.length * 8;
        }

        @Override // defpackage.b57
        public byte[] c() {
            return this.b;
        }

        @Override // defpackage.b57
        public void d(byte[] dest, int offset, int maxLength) {
            System.arraycopy(this.b, 0, dest, offset, maxLength);
        }

        @Override // defpackage.b57
        public long padToLong() {
            long j = this.b[0] & 255;
            for (int i = 1; i < Math.min(this.b.length, 8); i++) {
                j |= (((long) this.b[i]) & 255) << (i * 8);
            }
            return j;
        }
    }

    public static final class b extends b57 implements Serializable {
        private static final long serialVersionUID = 0;
        public final int b;

        public b(int hash) {
            this.b = hash;
        }

        @Override // defpackage.b57
        public boolean a(b57 that) {
            return this.b == that.asInt();
        }

        @Override // defpackage.b57
        public byte[] asBytes() {
            int i = this.b;
            return new byte[]{(byte) i, (byte) (i >> 8), (byte) (i >> 16), (byte) (i >> 24)};
        }

        @Override // defpackage.b57
        public int asInt() {
            return this.b;
        }

        @Override // defpackage.b57
        public long asLong() {
            throw new IllegalStateException("this HashCode only has 32 bits; cannot create a long");
        }

        @Override // defpackage.b57
        public int bits() {
            return 32;
        }

        @Override // defpackage.b57
        public void d(byte[] dest, int offset, int maxLength) {
            for (int i = 0; i < maxLength; i++) {
                dest[offset + i] = (byte) (this.b >> (i * 8));
            }
        }

        @Override // defpackage.b57
        public long padToLong() {
            return a4h.toLong(this.b);
        }
    }

    public static final class c extends b57 implements Serializable {
        private static final long serialVersionUID = 0;
        public final long b;

        public c(long hash) {
            this.b = hash;
        }

        @Override // defpackage.b57
        public boolean a(b57 that) {
            return this.b == that.asLong();
        }

        @Override // defpackage.b57
        public byte[] asBytes() {
            long j = this.b;
            return new byte[]{(byte) j, (byte) (j >> 8), (byte) (j >> 16), (byte) (j >> 24), (byte) (j >> 32), (byte) (j >> 40), (byte) (j >> 48), (byte) (j >> 56)};
        }

        @Override // defpackage.b57
        public int asInt() {
            return (int) this.b;
        }

        @Override // defpackage.b57
        public long asLong() {
            return this.b;
        }

        @Override // defpackage.b57
        public int bits() {
            return 64;
        }

        @Override // defpackage.b57
        public void d(byte[] dest, int offset, int maxLength) {
            for (int i = 0; i < maxLength; i++) {
                dest[offset + i] = (byte) (this.b >> (i * 8));
            }
        }

        @Override // defpackage.b57
        public long padToLong() {
            return this.b;
        }
    }

    public static b57 b(byte[] bytes) {
        return new a(bytes);
    }

    private static int decode(char ch) {
        if (ch >= '0' && ch <= '9') {
            return ch - '0';
        }
        if (ch >= 'a' && ch <= 'f') {
            return ch - 'W';
        }
        throw new IllegalArgumentException("Illegal hexadecimal character: " + ch);
    }

    public static b57 fromBytes(byte[] bytes) {
        bqc.checkArgument(bytes.length >= 1, "A HashCode must contain at least 1 byte.");
        return b((byte[]) bytes.clone());
    }

    public static b57 fromInt(int hash) {
        return new b(hash);
    }

    public static b57 fromLong(long hash) {
        return new c(hash);
    }

    public static b57 fromString(String string) {
        bqc.checkArgument(string.length() >= 2, "input string (%s) must have at least 2 characters", string);
        bqc.checkArgument(string.length() % 2 == 0, "input string (%s) must have an even number of characters", string);
        byte[] bArr = new byte[string.length() / 2];
        for (int i = 0; i < string.length(); i += 2) {
            bArr[i / 2] = (byte) ((decode(string.charAt(i)) << 4) + decode(string.charAt(i + 1)));
        }
        return b(bArr);
    }

    public abstract boolean a(b57 that);

    public abstract byte[] asBytes();

    public abstract int asInt();

    public abstract long asLong();

    public abstract int bits();

    public byte[] c() {
        return asBytes();
    }

    public abstract void d(byte[] dest, int offset, int maxLength);

    public final boolean equals(@tv1 Object object) {
        if (!(object instanceof b57)) {
            return false;
        }
        b57 b57Var = (b57) object;
        return bits() == b57Var.bits() && a(b57Var);
    }

    public final int hashCode() {
        if (bits() >= 32) {
            return asInt();
        }
        byte[] bArrC = c();
        int i = bArrC[0] & 255;
        for (int i2 = 1; i2 < bArrC.length; i2++) {
            i |= (bArrC[i2] & 255) << (i2 * 8);
        }
        return i;
    }

    public abstract long padToLong();

    public final String toString() {
        byte[] bArrC = c();
        StringBuilder sb = new StringBuilder(bArrC.length * 2);
        for (byte b2 : bArrC) {
            char[] cArr = a;
            sb.append(cArr[(b2 >> 4) & 15]);
            sb.append(cArr[b2 & 15]);
        }
        return sb.toString();
    }

    @vn1
    public int writeBytesTo(byte[] dest, int offset, int maxLength) {
        int iMin = y08.min(maxLength, bits() / 8);
        bqc.checkPositionIndexes(offset, offset + iMin, dest.length);
        d(dest, offset, iMin);
        return iMin;
    }
}
