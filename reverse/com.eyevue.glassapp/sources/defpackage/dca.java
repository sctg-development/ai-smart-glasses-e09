package defpackage;

import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.Serializable;
import java.nio.ByteBuffer;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.Arrays;

/* JADX INFO: loaded from: classes5.dex */
@zj7
@rp4
public final class dca extends u1 implements Serializable {
    public final MessageDigest a;
    public final int b;
    public final boolean c;
    public final String d;

    public static final class b extends m0 {
        public final MessageDigest b;
        public final int c;
        public boolean d;

        private void checkNotDone() {
            bqc.checkState(!this.d, "Cannot re-use a Hasher after calling hash() on it");
        }

        @Override // defpackage.m0
        public void a(byte b) {
            checkNotDone();
            this.b.update(b);
        }

        @Override // defpackage.m0
        public void b(ByteBuffer bytes) {
            checkNotDone();
            this.b.update(bytes);
        }

        @Override // defpackage.m0
        public void d(byte[] b, int off, int len) {
            checkNotDone();
            this.b.update(b, off, len);
        }

        @Override // defpackage.o57
        public b57 hash() {
            checkNotDone();
            this.d = true;
            return this.c == this.b.getDigestLength() ? b57.b(this.b.digest()) : b57.b(Arrays.copyOf(this.b.digest(), this.c));
        }

        private b(MessageDigest digest, int bytes) {
            this.b = digest;
            this.c = bytes;
        }
    }

    public static final class c implements Serializable {
        private static final long serialVersionUID = 0;
        public final String a;
        public final int b;
        public final String c;

        private Object readResolve() {
            return new dca(this.a, this.b, this.c);
        }

        private c(String algorithmName, int bytes, String toString) {
            this.a = algorithmName;
            this.b = bytes;
            this.c = toString;
        }
    }

    public dca(String algorithmName, String toString) {
        MessageDigest messageDigest = getMessageDigest(algorithmName);
        this.a = messageDigest;
        this.b = messageDigest.getDigestLength();
        this.d = (String) bqc.checkNotNull(toString);
        this.c = supportsClone(messageDigest);
    }

    private static MessageDigest getMessageDigest(String algorithmName) {
        try {
            return MessageDigest.getInstance(algorithmName);
        } catch (NoSuchAlgorithmException e) {
            throw new AssertionError(e);
        }
    }

    private void readObject(ObjectInputStream stream) throws InvalidObjectException {
        throw new InvalidObjectException("Use SerializedForm");
    }

    private static boolean supportsClone(MessageDigest digest) {
        try {
            digest.clone();
            return true;
        } catch (CloneNotSupportedException unused) {
            return false;
        }
    }

    @Override // defpackage.d57
    public int bits() {
        return this.b * 8;
    }

    @Override // defpackage.d57
    public o57 newHasher() {
        if (this.c) {
            try {
                return new b((MessageDigest) this.a.clone(), this.b);
            } catch (CloneNotSupportedException unused) {
            }
        }
        return new b(getMessageDigest(this.a.getAlgorithm()), this.b);
    }

    public String toString() {
        return this.d;
    }

    public Object writeReplace() {
        return new c(this.a.getAlgorithm(), this.b, this.d);
    }

    public dca(String algorithmName, int bytes, String toString) {
        this.d = (String) bqc.checkNotNull(toString);
        MessageDigest messageDigest = getMessageDigest(algorithmName);
        this.a = messageDigest;
        int digestLength = messageDigest.getDigestLength();
        bqc.checkArgument(bytes >= 4 && bytes <= digestLength, "bytes (%s) must be >= 4 and < %s", bytes, digestLength);
        this.b = bytes;
        this.c = supportsClone(messageDigest);
    }
}
