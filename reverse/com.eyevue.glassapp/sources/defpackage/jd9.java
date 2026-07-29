package defpackage;

import java.nio.ByteBuffer;
import java.security.InvalidKeyException;
import java.security.Key;
import java.security.NoSuchAlgorithmException;
import javax.crypto.Mac;

/* JADX INFO: loaded from: classes5.dex */
@zj7
@rp4
public final class jd9 extends u1 {
    public final Mac a;
    public final Key b;
    public final String c;
    public final int d;
    public final boolean e;

    public static final class b extends m0 {
        public final Mac b;
        public boolean c;

        private void checkNotDone() {
            bqc.checkState(!this.c, "Cannot re-use a Hasher after calling hash() on it");
        }

        @Override // defpackage.m0
        public void a(byte b) {
            checkNotDone();
            this.b.update(b);
        }

        @Override // defpackage.m0
        public void b(ByteBuffer bytes) {
            checkNotDone();
            bqc.checkNotNull(bytes);
            this.b.update(bytes);
        }

        @Override // defpackage.m0
        public void c(byte[] b) {
            checkNotDone();
            this.b.update(b);
        }

        @Override // defpackage.m0
        public void d(byte[] b, int off, int len) {
            checkNotDone();
            this.b.update(b, off, len);
        }

        @Override // defpackage.o57
        public b57 hash() {
            checkNotDone();
            this.c = true;
            return b57.b(this.b.doFinal());
        }

        private b(Mac mac) {
            this.b = mac;
        }
    }

    public jd9(String algorithmName, Key key, String toString) {
        Mac mac = getMac(algorithmName, key);
        this.a = mac;
        this.b = (Key) bqc.checkNotNull(key);
        this.c = (String) bqc.checkNotNull(toString);
        this.d = mac.getMacLength() * 8;
        this.e = supportsClone(mac);
    }

    private static Mac getMac(String algorithmName, Key key) {
        try {
            Mac mac = Mac.getInstance(algorithmName);
            mac.init(key);
            return mac;
        } catch (InvalidKeyException e) {
            throw new IllegalArgumentException(e);
        } catch (NoSuchAlgorithmException e2) {
            throw new IllegalStateException(e2);
        }
    }

    private static boolean supportsClone(Mac mac) {
        try {
            mac.clone();
            return true;
        } catch (CloneNotSupportedException unused) {
            return false;
        }
    }

    @Override // defpackage.d57
    public int bits() {
        return this.d;
    }

    @Override // defpackage.d57
    public o57 newHasher() {
        if (this.e) {
            try {
                return new b((Mac) this.a.clone());
            } catch (CloneNotSupportedException unused) {
            }
        }
        return new b(getMac(this.a.getAlgorithm(), this.b));
    }

    public String toString() {
        return this.c;
    }
}
