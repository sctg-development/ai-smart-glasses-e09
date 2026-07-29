package okhttp3;

import com.arthenica.ffmpegkit.MediaInformation;
import defpackage.bkd;
import defpackage.cb8;
import defpackage.dza;
import defpackage.fb8;
import defpackage.gb8;
import defpackage.jqe;
import defpackage.k1b;
import defpackage.lb8;
import defpackage.oo3;
import defpackage.qz3;
import defpackage.t08;
import defpackage.uz3;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;
import okhttp3.internal.Util;
import okio.Buffer;
import okio.BufferedSink;
import okio.ByteString;
import org.tensorflow.lite.schema.BuiltinOptions;

/* JADX INFO: loaded from: classes7.dex */
public final class MultipartBody extends RequestBody {

    @dza
    @cb8
    public static final MediaType ALTERNATIVE;

    @dza
    private static final byte[] COLONSPACE;

    @dza
    private static final byte[] CRLF;

    @dza
    public static final Companion Companion = new Companion(null);

    @dza
    private static final byte[] DASHDASH;

    @dza
    @cb8
    public static final MediaType DIGEST;

    @dza
    @cb8
    public static final MediaType FORM;

    @dza
    @cb8
    public static final MediaType MIXED;

    @dza
    @cb8
    public static final MediaType PARALLEL;

    @dza
    private final ByteString boundaryByteString;
    private long contentLength;

    @dza
    private final MediaType contentType;

    @dza
    private final List<Part> parts;

    @dza
    private final MediaType type;

    public static final class Builder {

        @dza
        private final ByteString boundary;

        @dza
        private final List<Part> parts;

        @dza
        private MediaType type;

        /* JADX WARN: Multi-variable type inference failed */
        @gb8
        public Builder() {
            this(null, 1, 0 == true ? 1 : 0);
        }

        @dza
        public final Builder addFormDataPart(@dza String str, @dza String str2) {
            t08.checkNotNullParameter(str, "name");
            t08.checkNotNullParameter(str2, "value");
            addPart(Part.Companion.createFormData(str, str2));
            return this;
        }

        @dza
        public final Builder addPart(@dza RequestBody requestBody) {
            t08.checkNotNullParameter(requestBody, "body");
            addPart(Part.Companion.create(requestBody));
            return this;
        }

        @dza
        public final MultipartBody build() {
            if (this.parts.isEmpty()) {
                throw new IllegalStateException("Multipart body must have at least one part.");
            }
            return new MultipartBody(this.boundary, this.type, Util.toImmutableList(this.parts));
        }

        @dza
        public final Builder setType(@dza MediaType mediaType) {
            t08.checkNotNullParameter(mediaType, "type");
            if (!t08.areEqual(mediaType.type(), "multipart")) {
                throw new IllegalArgumentException(t08.stringPlus("multipart != ", mediaType).toString());
            }
            this.type = mediaType;
            return this;
        }

        @gb8
        public Builder(@dza String str) {
            t08.checkNotNullParameter(str, "boundary");
            this.boundary = ByteString.Companion.encodeUtf8(str);
            this.type = MultipartBody.MIXED;
            this.parts = new ArrayList();
        }

        @dza
        public final Builder addFormDataPart(@dza String str, @k1b String str2, @dza RequestBody requestBody) {
            t08.checkNotNullParameter(str, "name");
            t08.checkNotNullParameter(requestBody, "body");
            addPart(Part.Companion.createFormData(str, str2, requestBody));
            return this;
        }

        @dza
        public final Builder addPart(@k1b Headers headers, @dza RequestBody requestBody) {
            t08.checkNotNullParameter(requestBody, "body");
            addPart(Part.Companion.create(headers, requestBody));
            return this;
        }

        @dza
        public final Builder addPart(@dza Part part) {
            t08.checkNotNullParameter(part, "part");
            this.parts.add(part);
            return this;
        }

        /* JADX WARN: Illegal instructions before constructor call */
        public /* synthetic */ Builder(String str, int i, oo3 oo3Var) {
            if ((i & 1) != 0) {
                str = UUID.randomUUID().toString();
                t08.checkNotNullExpressionValue(str, "randomUUID().toString()");
            }
            this(str);
        }
    }

    public static final class Companion {
        public /* synthetic */ Companion(oo3 oo3Var) {
            this();
        }

        public final void appendQuotedString$okhttp(@dza StringBuilder sb, @dza String str) {
            t08.checkNotNullParameter(sb, "<this>");
            t08.checkNotNullParameter(str, "key");
            sb.append('\"');
            int length = str.length();
            int i = 0;
            while (i < length) {
                int i2 = i + 1;
                char cCharAt = str.charAt(i);
                if (cCharAt == '\n') {
                    sb.append("%0A");
                } else if (cCharAt == '\r') {
                    sb.append("%0D");
                } else if (cCharAt == '\"') {
                    sb.append("%22");
                } else {
                    sb.append(cCharAt);
                }
                i = i2;
            }
            sb.append('\"');
        }

        private Companion() {
        }
    }

    public static final class Part {

        @dza
        public static final Companion Companion = new Companion(null);

        @dza
        private final RequestBody body;

        @k1b
        private final Headers headers;

        public static final class Companion {
            public /* synthetic */ Companion(oo3 oo3Var) {
                this();
            }

            @lb8
            @dza
            public final Part create(@dza RequestBody requestBody) {
                t08.checkNotNullParameter(requestBody, "body");
                return create(null, requestBody);
            }

            @lb8
            @dza
            public final Part createFormData(@dza String str, @dza String str2) {
                t08.checkNotNullParameter(str, "name");
                t08.checkNotNullParameter(str2, "value");
                return createFormData(str, null, RequestBody.Companion.create$default(RequestBody.Companion, str2, (MediaType) null, 1, (Object) null));
            }

            private Companion() {
            }

            @lb8
            @dza
            public final Part create(@k1b Headers headers, @dza RequestBody requestBody) {
                t08.checkNotNullParameter(requestBody, "body");
                oo3 oo3Var = null;
                if ((headers == null ? null : headers.get("Content-Type")) != null) {
                    throw new IllegalArgumentException("Unexpected header: Content-Type");
                }
                if ((headers == null ? null : headers.get("Content-Length")) == null) {
                    return new Part(headers, requestBody, oo3Var);
                }
                throw new IllegalArgumentException("Unexpected header: Content-Length");
            }

            @lb8
            @dza
            public final Part createFormData(@dza String str, @k1b String str2, @dza RequestBody requestBody) {
                t08.checkNotNullParameter(str, "name");
                t08.checkNotNullParameter(requestBody, "body");
                StringBuilder sb = new StringBuilder();
                sb.append("form-data; name=");
                Companion companion = MultipartBody.Companion;
                companion.appendQuotedString$okhttp(sb, str);
                if (str2 != null) {
                    sb.append("; filename=");
                    companion.appendQuotedString$okhttp(sb, str2);
                }
                String string = sb.toString();
                t08.checkNotNullExpressionValue(string, "StringBuilder().apply(builderAction).toString()");
                return create(new Headers.Builder().addUnsafeNonAscii("Content-Disposition", string).build(), requestBody);
            }
        }

        public /* synthetic */ Part(Headers headers, RequestBody requestBody, oo3 oo3Var) {
            this(headers, requestBody);
        }

        @lb8
        @dza
        public static final Part create(@k1b Headers headers, @dza RequestBody requestBody) {
            return Companion.create(headers, requestBody);
        }

        @lb8
        @dza
        public static final Part createFormData(@dza String str, @dza String str2) {
            return Companion.createFormData(str, str2);
        }

        @fb8(name = "-deprecated_body")
        @qz3(level = uz3.ERROR, message = "moved to val", replaceWith = @bkd(expression = "body", imports = {}))
        @dza
        /* JADX INFO: renamed from: -deprecated_body, reason: not valid java name */
        public final RequestBody m3693deprecated_body() {
            return this.body;
        }

        @fb8(name = "-deprecated_headers")
        @qz3(level = uz3.ERROR, message = "moved to val", replaceWith = @bkd(expression = "headers", imports = {}))
        @k1b
        /* JADX INFO: renamed from: -deprecated_headers, reason: not valid java name */
        public final Headers m3694deprecated_headers() {
            return this.headers;
        }

        @fb8(name = "body")
        @dza
        public final RequestBody body() {
            return this.body;
        }

        @fb8(name = "headers")
        @k1b
        public final Headers headers() {
            return this.headers;
        }

        private Part(Headers headers, RequestBody requestBody) {
            this.headers = headers;
            this.body = requestBody;
        }

        @lb8
        @dza
        public static final Part create(@dza RequestBody requestBody) {
            return Companion.create(requestBody);
        }

        @lb8
        @dza
        public static final Part createFormData(@dza String str, @k1b String str2, @dza RequestBody requestBody) {
            return Companion.createFormData(str, str2, requestBody);
        }
    }

    static {
        MediaType.Companion companion = MediaType.Companion;
        MIXED = companion.get("multipart/mixed");
        ALTERNATIVE = companion.get("multipart/alternative");
        DIGEST = companion.get("multipart/digest");
        PARALLEL = companion.get("multipart/parallel");
        FORM = companion.get(jqe.l);
        COLONSPACE = new byte[]{BuiltinOptions.FakeQuantOptions, 32};
        CRLF = new byte[]{13, 10};
        DASHDASH = new byte[]{45, 45};
    }

    public MultipartBody(@dza ByteString byteString, @dza MediaType mediaType, @dza List<Part> list) {
        t08.checkNotNullParameter(byteString, "boundaryByteString");
        t08.checkNotNullParameter(mediaType, "type");
        t08.checkNotNullParameter(list, "parts");
        this.boundaryByteString = byteString;
        this.type = mediaType;
        this.parts = list;
        this.contentType = MediaType.Companion.get(mediaType + "; boundary=" + boundary());
        this.contentLength = -1L;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final long writeOrCountBytes(BufferedSink bufferedSink, boolean z) throws IOException {
        Buffer buffer;
        if (z) {
            bufferedSink = new Buffer();
            buffer = bufferedSink;
        } else {
            buffer = 0;
        }
        int size = this.parts.size();
        long j = 0;
        int i = 0;
        while (i < size) {
            int i2 = i + 1;
            Part part = this.parts.get(i);
            Headers headers = part.headers();
            RequestBody requestBodyBody = part.body();
            t08.checkNotNull(bufferedSink);
            bufferedSink.write(DASHDASH);
            bufferedSink.write(this.boundaryByteString);
            bufferedSink.write(CRLF);
            if (headers != null) {
                int size2 = headers.size();
                for (int i3 = 0; i3 < size2; i3++) {
                    bufferedSink.writeUtf8(headers.name(i3)).write(COLONSPACE).writeUtf8(headers.value(i3)).write(CRLF);
                }
            }
            MediaType mediaTypeContentType = requestBodyBody.contentType();
            if (mediaTypeContentType != null) {
                bufferedSink.writeUtf8("Content-Type: ").writeUtf8(mediaTypeContentType.toString()).write(CRLF);
            }
            long jContentLength = requestBodyBody.contentLength();
            if (jContentLength != -1) {
                bufferedSink.writeUtf8("Content-Length: ").writeDecimalLong(jContentLength).write(CRLF);
            } else if (z) {
                t08.checkNotNull(buffer);
                buffer.clear();
                return -1L;
            }
            byte[] bArr = CRLF;
            bufferedSink.write(bArr);
            if (z) {
                j += jContentLength;
            } else {
                requestBodyBody.writeTo(bufferedSink);
            }
            bufferedSink.write(bArr);
            i = i2;
        }
        t08.checkNotNull(bufferedSink);
        byte[] bArr2 = DASHDASH;
        bufferedSink.write(bArr2);
        bufferedSink.write(this.boundaryByteString);
        bufferedSink.write(bArr2);
        bufferedSink.write(CRLF);
        if (!z) {
            return j;
        }
        t08.checkNotNull(buffer);
        long size3 = j + buffer.size();
        buffer.clear();
        return size3;
    }

    @fb8(name = "-deprecated_boundary")
    @qz3(level = uz3.ERROR, message = "moved to val", replaceWith = @bkd(expression = "boundary", imports = {}))
    @dza
    /* JADX INFO: renamed from: -deprecated_boundary, reason: not valid java name */
    public final String m3689deprecated_boundary() {
        return boundary();
    }

    @fb8(name = "-deprecated_parts")
    @qz3(level = uz3.ERROR, message = "moved to val", replaceWith = @bkd(expression = "parts", imports = {}))
    @dza
    /* JADX INFO: renamed from: -deprecated_parts, reason: not valid java name */
    public final List<Part> m3690deprecated_parts() {
        return this.parts;
    }

    @fb8(name = "-deprecated_size")
    @qz3(level = uz3.ERROR, message = "moved to val", replaceWith = @bkd(expression = MediaInformation.KEY_SIZE, imports = {}))
    /* JADX INFO: renamed from: -deprecated_size, reason: not valid java name */
    public final int m3691deprecated_size() {
        return size();
    }

    @fb8(name = "-deprecated_type")
    @qz3(level = uz3.ERROR, message = "moved to val", replaceWith = @bkd(expression = "type", imports = {}))
    @dza
    /* JADX INFO: renamed from: -deprecated_type, reason: not valid java name */
    public final MediaType m3692deprecated_type() {
        return this.type;
    }

    @fb8(name = "boundary")
    @dza
    public final String boundary() {
        return this.boundaryByteString.utf8();
    }

    @Override // okhttp3.RequestBody
    public long contentLength() throws IOException {
        long j = this.contentLength;
        if (j != -1) {
            return j;
        }
        long jWriteOrCountBytes = writeOrCountBytes(null, true);
        this.contentLength = jWriteOrCountBytes;
        return jWriteOrCountBytes;
    }

    @Override // okhttp3.RequestBody
    @dza
    public MediaType contentType() {
        return this.contentType;
    }

    @dza
    public final Part part(int i) {
        return this.parts.get(i);
    }

    @fb8(name = "parts")
    @dza
    public final List<Part> parts() {
        return this.parts;
    }

    @fb8(name = MediaInformation.KEY_SIZE)
    public final int size() {
        return this.parts.size();
    }

    @fb8(name = "type")
    @dza
    public final MediaType type() {
        return this.type;
    }

    @Override // okhttp3.RequestBody
    public void writeTo(@dza BufferedSink bufferedSink) throws IOException {
        t08.checkNotNullParameter(bufferedSink, "sink");
        writeOrCountBytes(bufferedSink, false);
    }
}
