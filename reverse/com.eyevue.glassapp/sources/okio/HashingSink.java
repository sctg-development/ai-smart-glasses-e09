package okio;

import defpackage.bkd;
import defpackage.dza;
import defpackage.fb8;
import defpackage.k1b;
import defpackage.lb8;
import defpackage.oo3;
import defpackage.p9f;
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
@p9f({"SMAP\nHashingSink.kt\nKotlin\n*S Kotlin\n*F\n+ 1 HashingSink.kt\nokio/HashingSink\n+ 2 Util.kt\nokio/-SegmentedByteString\n*L\n1#1,148:1\n86#2:149\n*S KotlinDebug\n*F\n+ 1 HashingSink.kt\nokio/HashingSink\n*L\n75#1:149\n*E\n"})
public final class HashingSink extends ForwardingSink implements Sink {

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
        public final HashingSink hmacSha1(@dza Sink sink, @dza ByteString byteString) {
            t08.checkNotNullParameter(sink, "sink");
            t08.checkNotNullParameter(byteString, "key");
            return new HashingSink(sink, byteString, "HmacSHA1");
        }

        @lb8
        @dza
        public final HashingSink hmacSha256(@dza Sink sink, @dza ByteString byteString) {
            t08.checkNotNullParameter(sink, "sink");
            t08.checkNotNullParameter(byteString, "key");
            return new HashingSink(sink, byteString, "HmacSHA256");
        }

        @lb8
        @dza
        public final HashingSink hmacSha512(@dza Sink sink, @dza ByteString byteString) {
            t08.checkNotNullParameter(sink, "sink");
            t08.checkNotNullParameter(byteString, "key");
            return new HashingSink(sink, byteString, "HmacSHA512");
        }

        @lb8
        @dza
        public final HashingSink md5(@dza Sink sink) {
            t08.checkNotNullParameter(sink, "sink");
            return new HashingSink(sink, "MD5");
        }

        @lb8
        @dza
        public final HashingSink sha1(@dza Sink sink) {
            t08.checkNotNullParameter(sink, "sink");
            return new HashingSink(sink, pc2.a);
        }

        @lb8
        @dza
        public final HashingSink sha256(@dza Sink sink) {
            t08.checkNotNullParameter(sink, "sink");
            return new HashingSink(sink, "SHA-256");
        }

        @lb8
        @dza
        public final HashingSink sha512(@dza Sink sink) {
            t08.checkNotNullParameter(sink, "sink");
            return new HashingSink(sink, "SHA-512");
        }

        private Companion() {
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HashingSink(@dza Sink sink, @dza MessageDigest messageDigest) {
        super(sink);
        t08.checkNotNullParameter(sink, "sink");
        t08.checkNotNullParameter(messageDigest, "digest");
        this.messageDigest = messageDigest;
        this.mac = null;
    }

    @lb8
    @dza
    public static final HashingSink hmacSha1(@dza Sink sink, @dza ByteString byteString) {
        return Companion.hmacSha1(sink, byteString);
    }

    @lb8
    @dza
    public static final HashingSink hmacSha256(@dza Sink sink, @dza ByteString byteString) {
        return Companion.hmacSha256(sink, byteString);
    }

    @lb8
    @dza
    public static final HashingSink hmacSha512(@dza Sink sink, @dza ByteString byteString) {
        return Companion.hmacSha512(sink, byteString);
    }

    @lb8
    @dza
    public static final HashingSink md5(@dza Sink sink) {
        return Companion.md5(sink);
    }

    @lb8
    @dza
    public static final HashingSink sha1(@dza Sink sink) {
        return Companion.sha1(sink);
    }

    @lb8
    @dza
    public static final HashingSink sha256(@dza Sink sink) {
        return Companion.sha256(sink);
    }

    @lb8
    @dza
    public static final HashingSink sha512(@dza Sink sink) {
        return Companion.sha512(sink);
    }

    @fb8(name = "-deprecated_hash")
    @qz3(level = uz3.ERROR, message = "moved to val", replaceWith = @bkd(expression = "hash", imports = {}))
    @dza
    /* JADX INFO: renamed from: -deprecated_hash, reason: not valid java name */
    public final ByteString m3769deprecated_hash() {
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

    @Override // okio.ForwardingSink, okio.Sink
    public void write(@dza Buffer buffer, long j) throws IOException {
        t08.checkNotNullParameter(buffer, "source");
        SegmentedByteString.checkOffsetAndCount(buffer.size(), 0L, j);
        Segment segment = buffer.head;
        t08.checkNotNull(segment);
        long j2 = 0;
        while (j2 < j) {
            int iMin = (int) Math.min(j - j2, segment.limit - segment.pos);
            MessageDigest messageDigest = this.messageDigest;
            if (messageDigest != null) {
                messageDigest.update(segment.data, segment.pos, iMin);
            } else {
                Mac mac = this.mac;
                t08.checkNotNull(mac);
                mac.update(segment.data, segment.pos, iMin);
            }
            j2 += (long) iMin;
            segment = segment.next;
            t08.checkNotNull(segment);
        }
        super.write(buffer, j);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public HashingSink(@dza Sink sink, @dza String str) throws NoSuchAlgorithmException {
        t08.checkNotNullParameter(sink, "sink");
        t08.checkNotNullParameter(str, "algorithm");
        MessageDigest messageDigest = MessageDigest.getInstance(str);
        t08.checkNotNullExpressionValue(messageDigest, "getInstance(algorithm)");
        this(sink, messageDigest);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HashingSink(@dza Sink sink, @dza Mac mac) {
        super(sink);
        t08.checkNotNullParameter(sink, "sink");
        t08.checkNotNullParameter(mac, "mac");
        this.mac = mac;
        this.messageDigest = null;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public HashingSink(@dza Sink sink, @dza ByteString byteString, @dza String str) throws NoSuchAlgorithmException {
        t08.checkNotNullParameter(sink, "sink");
        t08.checkNotNullParameter(byteString, "key");
        t08.checkNotNullParameter(str, "algorithm");
        try {
            Mac mac = Mac.getInstance(str);
            mac.init(new SecretKeySpec(byteString.toByteArray(), str));
            u1h u1hVar = u1h.a;
            t08.checkNotNullExpressionValue(mac, "try {\n      Mac.getInsta…rgumentException(e)\n    }");
            this(sink, mac);
        } catch (InvalidKeyException e) {
            throw new IllegalArgumentException(e);
        }
    }
}
