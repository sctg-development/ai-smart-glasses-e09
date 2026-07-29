package defpackage;

import java.security.Key;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.zip.Adler32;
import java.util.zip.CRC32;
import java.util.zip.Checksum;
import javax.crypto.spec.SecretKeySpec;

/* JADX INFO: loaded from: classes5.dex */
@rp4
public final class p57 {
    public static final int a = (int) System.currentTimeMillis();

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    @zj7
    public static abstract class b implements dm7<Checksum> {
        public static final b b = new a("CRC_32", 0, "Hashing.crc32()");
        public static final b c = new C0591b("ADLER_32", 1, "Hashing.adler32()");
        public static final /* synthetic */ b[] d = $values();
        public final d57 a;

        public final enum a extends b {
            public a(String $enum$name, int $enum$ordinal, String toString) {
                super($enum$name, $enum$ordinal, toString);
            }

            @Override // defpackage.qqf
            public Checksum get() {
                return new CRC32();
            }
        }

        /* JADX INFO: renamed from: p57$b$b, reason: collision with other inner class name */
        public final enum C0591b extends b {
            public C0591b(String $enum$name, int $enum$ordinal, String toString) {
                super($enum$name, $enum$ordinal, toString);
            }

            @Override // defpackage.qqf
            public Checksum get() {
                return new Adler32();
            }
        }

        private static /* synthetic */ b[] $values() {
            return new b[]{b, c};
        }

        public static b valueOf(String name) {
            return (b) Enum.valueOf(b.class, name);
        }

        public static b[] values() {
            return (b[]) d.clone();
        }

        private b(String $enum$name, int $enum$ordinal, String toString) {
            super($enum$name, $enum$ordinal);
            this.a = new pw1(this, 32, toString);
        }
    }

    public static final class c extends u0 {
        @Override // defpackage.u0
        public b57 a(o57[] hashers) {
            byte[] bArr = new byte[bits() / 8];
            int iWriteBytesTo = 0;
            for (o57 o57Var : hashers) {
                b57 b57VarHash = o57Var.hash();
                iWriteBytesTo += b57VarHash.writeBytesTo(bArr, iWriteBytesTo, b57VarHash.bits() / 8);
            }
            return b57.b(bArr);
        }

        @Override // defpackage.d57
        public int bits() {
            int iBits = 0;
            for (d57 d57Var : this.a) {
                iBits += d57Var.bits();
            }
            return iBits;
        }

        public boolean equals(@tv1 Object object) {
            if (object instanceof c) {
                return Arrays.equals(this.a, ((c) object).a);
            }
            return false;
        }

        public int hashCode() {
            return Arrays.hashCode(this.a);
        }

        private c(d57... functions) {
            super(functions);
            for (d57 d57Var : functions) {
                bqc.checkArgument(d57Var.bits() % 8 == 0, "the number of bits (%s) in hashFunction (%s) must be divisible by 8", d57Var.bits(), (Object) d57Var);
            }
        }
    }

    public static final class d {
        public long a;

        public d(long seed) {
            this.a = seed;
        }

        public double nextDouble() {
            long j = (this.a * 2862933555777941757L) + 1;
            this.a = j;
            return ((double) (((int) (j >>> 33)) + 1)) / 2.147483648E9d;
        }
    }

    public static class e {
        public static final d57 a = new dca("MD5", "Hashing.md5()");

        private e() {
        }
    }

    public static class f {
        public static final d57 a = new dca(pc2.a, "Hashing.sha1()");

        private f() {
        }
    }

    public static class g {
        public static final d57 a = new dca("SHA-256", "Hashing.sha256()");

        private g() {
        }
    }

    public static class h {
        public static final d57 a = new dca("SHA-384", "Hashing.sha384()");

        private h() {
        }
    }

    public static class i {
        public static final d57 a = new dca("SHA-512", "Hashing.sha512()");

        private i() {
        }
    }

    private p57() {
    }

    public static int a(int bits) {
        bqc.checkArgument(bits > 0, "Number of bits must be positive");
        return (bits + 31) & (-32);
    }

    public static d57 adler32() {
        return b.c.a;
    }

    public static b57 combineOrdered(Iterable<b57> hashCodes) {
        Iterator<b57> it = hashCodes.iterator();
        bqc.checkArgument(it.hasNext(), "Must be at least 1 hash code to combine.");
        int iBits = it.next().bits() / 8;
        byte[] bArr = new byte[iBits];
        Iterator<b57> it2 = hashCodes.iterator();
        while (it2.hasNext()) {
            byte[] bArrAsBytes = it2.next().asBytes();
            bqc.checkArgument(bArrAsBytes.length == iBits, "All hashcodes must have the same bit length.");
            for (int i2 = 0; i2 < bArrAsBytes.length; i2++) {
                bArr[i2] = (byte) ((bArr[i2] * 37) ^ bArrAsBytes[i2]);
            }
        }
        return b57.b(bArr);
    }

    public static b57 combineUnordered(Iterable<b57> hashCodes) {
        Iterator<b57> it = hashCodes.iterator();
        bqc.checkArgument(it.hasNext(), "Must be at least 1 hash code to combine.");
        int iBits = it.next().bits() / 8;
        byte[] bArr = new byte[iBits];
        Iterator<b57> it2 = hashCodes.iterator();
        while (it2.hasNext()) {
            byte[] bArrAsBytes = it2.next().asBytes();
            bqc.checkArgument(bArrAsBytes.length == iBits, "All hashcodes must have the same bit length.");
            for (int i2 = 0; i2 < bArrAsBytes.length; i2++) {
                bArr[i2] = (byte) (bArr[i2] + bArrAsBytes[i2]);
            }
        }
        return b57.b(bArr);
    }

    public static d57 concatenating(d57 first, d57 second, d57... rest) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(first);
        arrayList.add(second);
        Collections.addAll(arrayList, rest);
        return new c((d57[]) arrayList.toArray(new d57[0]));
    }

    public static int consistentHash(b57 hashCode, int buckets) {
        return consistentHash(hashCode.padToLong(), buckets);
    }

    public static d57 crc32() {
        return b.b.a;
    }

    public static d57 crc32c() {
        return c53.a;
    }

    public static d57 farmHashFingerprint64() {
        return le5.a;
    }

    public static d57 fingerprint2011() {
        return al5.a;
    }

    public static d57 goodFastHash(int minimumBits) {
        int iA = a(minimumBits);
        if (iA == 32) {
            return qna.e;
        }
        if (iA <= 128) {
            return pna.c;
        }
        int i2 = (iA + 127) / 128;
        d57[] d57VarArr = new d57[i2];
        d57VarArr[0] = pna.c;
        int i3 = a;
        for (int i4 = 1; i4 < i2; i4++) {
            i3 += 1500450271;
            d57VarArr[i4] = murmur3_128(i3);
        }
        return new c(d57VarArr);
    }

    public static d57 hmacMd5(Key key) {
        return new jd9("HmacMD5", key, hmacToString("hmacMd5", key));
    }

    public static d57 hmacSha1(Key key) {
        return new jd9("HmacSHA1", key, hmacToString("hmacSha1", key));
    }

    public static d57 hmacSha256(Key key) {
        return new jd9("HmacSHA256", key, hmacToString("hmacSha256", key));
    }

    public static d57 hmacSha512(Key key) {
        return new jd9("HmacSHA512", key, hmacToString("hmacSha512", key));
    }

    private static String hmacToString(String methodName, Key key) {
        return "Hashing." + methodName + "(Key[algorithm=" + key.getAlgorithm() + ", format=" + key.getFormat() + "])";
    }

    @Deprecated
    public static d57 md5() {
        return e.a;
    }

    public static d57 murmur3_128(int seed) {
        return new pna(seed);
    }

    @Deprecated
    public static d57 murmur3_32(int seed) {
        return new qna(seed, false);
    }

    public static d57 murmur3_32_fixed(int seed) {
        return new qna(seed, true);
    }

    @Deprecated
    public static d57 sha1() {
        return f.a;
    }

    public static d57 sha256() {
        return g.a;
    }

    public static d57 sha384() {
        return h.a;
    }

    public static d57 sha512() {
        return i.a;
    }

    public static d57 sipHash24() {
        return u3f.e;
    }

    public static int consistentHash(long input, int buckets) {
        int i2 = 0;
        bqc.checkArgument(buckets > 0, "buckets must be positive: %s", buckets);
        d dVar = new d(input);
        while (true) {
            int iNextDouble = (int) (((double) (i2 + 1)) / dVar.nextDouble());
            if (iNextDouble < 0 || iNextDouble >= buckets) {
                break;
            }
            i2 = iNextDouble;
        }
        return i2;
    }

    public static d57 hmacMd5(byte[] key) {
        return hmacMd5(new SecretKeySpec((byte[]) bqc.checkNotNull(key), "HmacMD5"));
    }

    public static d57 hmacSha1(byte[] key) {
        return hmacSha1(new SecretKeySpec((byte[]) bqc.checkNotNull(key), "HmacSHA1"));
    }

    public static d57 hmacSha256(byte[] key) {
        return hmacSha256(new SecretKeySpec((byte[]) bqc.checkNotNull(key), "HmacSHA256"));
    }

    public static d57 hmacSha512(byte[] key) {
        return hmacSha512(new SecretKeySpec((byte[]) bqc.checkNotNull(key), "HmacSHA512"));
    }

    public static d57 murmur3_128() {
        return pna.b;
    }

    @Deprecated
    public static d57 murmur3_32() {
        return qna.c;
    }

    public static d57 murmur3_32_fixed() {
        return qna.d;
    }

    public static d57 sipHash24(long k0, long k1) {
        return new u3f(2, 4, k0, k1);
    }

    public static d57 concatenating(Iterable<d57> hashFunctions) {
        bqc.checkNotNull(hashFunctions);
        ArrayList arrayList = new ArrayList();
        Iterator<d57> it = hashFunctions.iterator();
        while (it.hasNext()) {
            arrayList.add(it.next());
        }
        bqc.checkArgument(!arrayList.isEmpty(), "number of hash functions (%s) must be > 0", arrayList.size());
        return new c((d57[]) arrayList.toArray(new d57[0]));
    }
}
