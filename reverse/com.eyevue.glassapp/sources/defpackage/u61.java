package defpackage;

import android.util.Base64;
import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;

/* JADX INFO: loaded from: classes5.dex */
public final class u61 {
    public final int a;
    public final ui1 b;
    public final int c;
    public final MessageDigest d;

    public static final class a extends Exception {
        public a(String str) {
            super(str);
        }
    }

    public u61(@kya ui1 ui1Var, int i, int i2) {
        if (i < 0 || i >= 8) {
            throw new IllegalArgumentException("Invalid padding: " + i);
        }
        if (i2 < 0) {
            throw new IllegalArgumentException("Invalid hash count: " + i2);
        }
        if (ui1Var.size() > 0 && i2 == 0) {
            throw new IllegalArgumentException("Invalid hash count: " + i2);
        }
        if (ui1Var.size() == 0 && i != 0) {
            throw new IllegalArgumentException("Expected padding of 0 when bitmap length is 0, but got " + i);
        }
        this.b = ui1Var;
        this.c = i2;
        this.a = (ui1Var.size() * 8) - i;
        this.d = createMd5HashMessageDigest();
    }

    public static u61 create(@kya ui1 ui1Var, int i, int i2) throws a {
        if (i < 0 || i >= 8) {
            throw new a("Invalid padding: " + i);
        }
        if (i2 < 0) {
            throw new a("Invalid hash count: " + i2);
        }
        if (ui1Var.size() > 0 && i2 == 0) {
            throw new a("Invalid hash count: " + i2);
        }
        if (ui1Var.size() != 0 || i == 0) {
            return new u61(ui1Var, i, i2);
        }
        throw new a("Expected padding of 0 when bitmap length is 0, but got " + i);
    }

    @kya
    private static MessageDigest createMd5HashMessageDigest() {
        try {
            return MessageDigest.getInstance("MD5");
        } catch (NoSuchAlgorithmException e) {
            throw new RuntimeException("Missing MD5 MessageDigest provider: ", e);
        }
    }

    private int getBitIndex(long j, long j2, int i) {
        return (int) unsignedRemainder(j + (j2 * ((long) i)), this.a);
    }

    private static long getLongLittleEndian(@kya byte[] bArr, int i) {
        long j = 0;
        for (int i2 = 0; i2 < 8; i2++) {
            j |= (((long) bArr[i + i2]) & 255) << (i2 * 8);
        }
        return j;
    }

    private boolean isBitSet(int i) {
        return ((1 << (i % 8)) & this.b.byteAt(i / 8)) != 0;
    }

    @kya
    private byte[] md5HashDigest(@kya String str) {
        return this.d.digest(str.getBytes(StandardCharsets.UTF_8));
    }

    private static long unsignedRemainder(long j, long j2) {
        long j3 = j - ((((j >>> 1) / j2) << 1) * j2);
        if (j3 < j2) {
            j2 = 0;
        }
        return j3 - j2;
    }

    public int a() {
        return this.a;
    }

    public boolean mightContain(@kya String str) {
        if (this.a == 0) {
            return false;
        }
        byte[] bArrMd5HashDigest = md5HashDigest(str);
        if (bArrMd5HashDigest.length != 16) {
            throw new RuntimeException("Invalid md5 hash array length: " + bArrMd5HashDigest.length + " (expected 16)");
        }
        long longLittleEndian = getLongLittleEndian(bArrMd5HashDigest, 0);
        long longLittleEndian2 = getLongLittleEndian(bArrMd5HashDigest, 8);
        for (int i = 0; i < this.c; i++) {
            if (!isBitSet(getBitIndex(longLittleEndian, longLittleEndian2, i))) {
                return false;
            }
        }
        return true;
    }

    public String toString() {
        return "BloomFilter{hashCount=" + this.c + ", size=" + this.a + ", bitmap=\"" + Base64.encodeToString(this.b.toByteArray(), 2) + "\"}";
    }
}
