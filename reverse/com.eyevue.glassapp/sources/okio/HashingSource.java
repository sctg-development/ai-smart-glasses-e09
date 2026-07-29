package okio;

import defpackage.bkd;
import defpackage.dza;
import defpackage.fb8;
import defpackage.k1b;
import defpackage.lb8;
import defpackage.oo3;
import defpackage.pc2;
import defpackage.qz3;
import defpackage.t08;
import defpackage.u1h;
import defpackage.uz3;
import java.io.IOException;
import java.security.InvalidKeyException;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import javax.crypto.Mac;
import javax.crypto.spec.SecretKeySpec;

/* JADX INFO: loaded from: classes7.dex */
public final class HashingSource extends ForwardingSource implements Source {

    @dza
    public static final Companion Companion = new Companion(null);

    @k1b
    private final Mac mac;

    @k1b
    private final MessageDigest messageDigest;

    public static final class Companion {
        public /* synthetic */ Companion(oo3 oo3Var) {
            this();
        }

        @lb8
        @dza
        public final HashingSource hmacSha1(@dza Source source, @dza ByteString byteString) {
            t08.checkNotNullParameter(source, "source");
            t08.checkNotNullParameter(byteString, "key");
            return new HashingSource(source, byteString, "HmacSHA1");
        }

        @lb8
        @dza
        public final HashingSource hmacSha256(@dza Source source, @dza ByteString byteString) {
            t08.checkNotNullParameter(source, "source");
            t08.checkNotNullParameter(byteString, "key");
            return new HashingSource(source, byteString, "HmacSHA256");
        }

        @lb8
        @dza
        public final HashingSource hmacSha512(@dza Source source, @dza ByteString byteString) {
            t08.checkNotNullParameter(source, "source");
            t08.checkNotNullParameter(byteString, "key");
            return new HashingSource(source, byteString, "HmacSHA512");
        }

        @lb8
        @dza
        public final HashingSource md5(@dza Source source) {
            t08.checkNotNullParameter(source, "source");
            return new HashingSource(source, "MD5");
        }

        @lb8
        @dza
        public final HashingSource sha1(@dza Source source) {
            t08.checkNotNullParameter(source, "source");
            return new HashingSource(source, pc2.a);
        }

        @lb8
        @dza
        public final HashingSource sha256(@dza Source source) {
            t08.checkNotNullParameter(source, "source");
            return new HashingSource(source, "SHA-256");
        }

        @lb8
        @dza
        public final HashingSource sha512(@dza Source source) {
            t08.checkNotNullParameter(source, "source");
            return new HashingSource(source, "SHA-512");
        }

        private Companion() {
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HashingSource(@dza Source source, @dza MessageDigest messageDigest) {
        super(source);
        t08.checkNotNullParameter(source, "source");
        t08.checkNotNullParameter(messageDigest, "digest");
        this.messageDigest = messageDigest;
        this.mac = null;
    }

    @lb8
    @dza
    public static final HashingSource hmacSha1(@dza Source source, @dza ByteString byteString) {
        return Companion.hmacSha1(source, byteString);
    }

    @lb8
    @dza
    public static final HashingSource hmacSha256(@dza Source source, @dza ByteString byteString) {
        return Companion.hmacSha256(source, byteString);
    }

    @lb8
    @dza
    public static final HashingSource hmacSha512(@dza Source source, @dza ByteString byteString) {
        return Companion.hmacSha512(source, byteString);
    }

    @lb8
    @dza
    public static final HashingSource md5(@dza Source source) {
        return Companion.md5(source);
    }

    @lb8
    @dza
    public static final HashingSource sha1(@dza Source source) {
        return Companion.sha1(source);
    }

    @lb8
    @dza
    public static final HashingSource sha256(@dza Source source) {
        return Companion.sha256(source);
    }

    @lb8
    @dza
    public static final HashingSource sha512(@dza Source source) {
        return Companion.sha512(source);
    }

    @fb8(name = "-deprecated_hash")
    @qz3(level = uz3.ERROR, message = "moved to val", replaceWith = @bkd(expression = "hash", imports = {}))
    @dza
    /* JADX INFO: renamed from: -deprecated_hash, reason: not valid java name */
    public final ByteString m3770deprecated_hash() {
        return hash();
    }

    @fb8(name = "hash")
    @dza
    public final ByteString hash() {
        byte[] bArrDoFinal;
        MessageDigest messageDigest = this.messageDigest;
        if (messageDigest != null) {
            bArrDoFinal = messageDigest.digest();
        } else {
            Mac mac = this.mac;
            t08.checkNotNull(mac);
            bArrDoFinal = mac.doFinal();
        }
        t08.checkNotNullExpressionValue(bArrDoFinal, "result");
        return new ByteString(bArrDoFinal);
    }

    @Override // okio.ForwardingSource, okio.Source
    public long read(@dza Buffer buffer, long j) throws IOException {
        t08.checkNotNullParameter(buffer, "sink");
        long j2 = super.read(buffer, j);
        if (j2 != -1) {
            long size = buffer.size() - j2;
            long size2 = buffer.size();
            Segment segment = buffer.head;
            t08.checkNotNull(segment);
            while (size2 > size) {
                segment = segment.prev;
                t08.checkNotNull(segment);
                size2 -= (long) (segment.limit - segment.pos);
            }
            while (size2 < buffer.size()) {
                int i = (int) ((((long) segment.pos) + size) - size2);
                MessageDigest messageDigest = this.messageDigest;
                if (messageDigest != null) {
                    messageDigest.update(segment.data, i, segment.limit - i);
                } else {
                    Mac mac = this.mac;
                    t08.checkNotNull(mac);
                    mac.update(segment.data, i, segment.limit - i);
                }
                size2 += (long) (segment.limit - segment.pos);
                segment = segment.next;
                t08.checkNotNull(segment);
                size = size2;
            }
        }
        return j2;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public HashingSource(@dza Source source, @dza String str) throws NoSuchAlgorithmException {
        t08.checkNotNullParameter(source, "source");
        t08.checkNotNullParameter(str, "algorithm");
        MessageDigest messageDigest = MessageDigest.getInstance(str);
        t08.checkNotNullExpressionValue(messageDigest, "getInstance(algorithm)");
        this(source, messageDigest);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HashingSource(@dza Source source, @dza Mac mac) {
        super(source);
        t08.checkNotNullParameter(source, "source");
        t08.checkNotNullParameter(mac, "mac");
        this.mac = mac;
        this.messageDigest = null;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public HashingSource(@dza Source source, @dza ByteString byteString, @dza String str) throws NoSuchAlgorithmException {
        t08.checkNotNullParameter(source, "source");
        t08.checkNotNullParameter(byteString, "key");
        t08.checkNotNullParameter(str, "algorithm");
        try {
            Mac mac = Mac.getInstance(str);
            mac.init(new SecretKeySpec(byteString.toByteArray(), str));
            u1h u1hVar = u1h.a;
            t08.checkNotNullExpressionValue(mac, "try {\n      Mac.getInsta…rgumentException(e)\n    }");
            this(source, mac);
        } catch (InvalidKeyException e) {
            throw new IllegalArgumentException(e);
        }
    }
}
