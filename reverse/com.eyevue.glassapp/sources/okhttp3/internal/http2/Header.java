package okhttp3.internal.http2;

import defpackage.cb8;
import defpackage.dza;
import defpackage.j9h;
import defpackage.k1b;
import defpackage.oo3;
import defpackage.t08;
import okio.ByteString;

/* JADX INFO: loaded from: classes7.dex */
public final class Header {

    @dza
    public static final Companion Companion = new Companion(null);

    @dza
    @cb8
    public static final ByteString PSEUDO_PREFIX;

    @dza
    @cb8
    public static final ByteString RESPONSE_STATUS;

    @dza
    public static final String RESPONSE_STATUS_UTF8 = ":status";

    @dza
    @cb8
    public static final ByteString TARGET_AUTHORITY;

    @dza
    public static final String TARGET_AUTHORITY_UTF8 = ":authority";

    @dza
    @cb8
    public static final ByteString TARGET_METHOD;

    @dza
    public static final String TARGET_METHOD_UTF8 = ":method";

    @dza
    @cb8
    public static final ByteString TARGET_PATH;

    @dza
    public static final String TARGET_PATH_UTF8 = ":path";

    @dza
    @cb8
    public static final ByteString TARGET_SCHEME;

    @dza
    public static final String TARGET_SCHEME_UTF8 = ":scheme";

    @cb8
    public final int hpackSize;

    @dza
    @cb8
    public final ByteString name;

    @dza
    @cb8
    public final ByteString value;

    public static final class Companion {
        public /* synthetic */ Companion(oo3 oo3Var) {
            this();
        }

        private Companion() {
        }
    }

    static {
        ByteString.Companion companion = ByteString.Companion;
        PSEUDO_PREFIX = companion.encodeUtf8(j9h.c);
        RESPONSE_STATUS = companion.encodeUtf8(RESPONSE_STATUS_UTF8);
        TARGET_METHOD = companion.encodeUtf8(TARGET_METHOD_UTF8);
        TARGET_PATH = companion.encodeUtf8(TARGET_PATH_UTF8);
        TARGET_SCHEME = companion.encodeUtf8(TARGET_SCHEME_UTF8);
        TARGET_AUTHORITY = companion.encodeUtf8(TARGET_AUTHORITY_UTF8);
    }

    public Header(@dza ByteString byteString, @dza ByteString byteString2) {
        t08.checkNotNullParameter(byteString, "name");
        t08.checkNotNullParameter(byteString2, "value");
        this.name = byteString;
        this.value = byteString2;
        this.hpackSize = byteString.size() + 32 + byteString2.size();
    }

    public static /* synthetic */ Header copy$default(Header header, ByteString byteString, ByteString byteString2, int i, Object obj) {
        if ((i & 1) != 0) {
            byteString = header.name;
        }
        if ((i & 2) != 0) {
            byteString2 = header.value;
        }
        return header.copy(byteString, byteString2);
    }

    @dza
    public final ByteString component1() {
        return this.name;
    }

    @dza
    public final ByteString component2() {
        return this.value;
    }

    @dza
    public final Header copy(@dza ByteString byteString, @dza ByteString byteString2) {
        t08.checkNotNullParameter(byteString, "name");
        t08.checkNotNullParameter(byteString2, "value");
        return new Header(byteString, byteString2);
    }

    public boolean equals(@k1b Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Header)) {
            return false;
        }
        Header header = (Header) obj;
        return t08.areEqual(this.name, header.name) && t08.areEqual(this.value, header.value);
    }

    public int hashCode() {
        return (this.name.hashCode() * 31) + this.value.hashCode();
    }

    @dza
    public String toString() {
        return this.name.utf8() + ": " + this.value.utf8();
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public Header(@dza String str, @dza String str2) {
        t08.checkNotNullParameter(str, "name");
        t08.checkNotNullParameter(str2, "value");
        ByteString.Companion companion = ByteString.Companion;
        this(companion.encodeUtf8(str), companion.encodeUtf8(str2));
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public Header(@dza ByteString byteString, @dza String str) {
        this(byteString, ByteString.Companion.encodeUtf8(str));
        t08.checkNotNullParameter(byteString, "name");
        t08.checkNotNullParameter(str, "value");
    }
}
