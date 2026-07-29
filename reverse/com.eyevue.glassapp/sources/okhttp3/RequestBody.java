package okhttp3;

import defpackage.bkd;
import defpackage.dza;
import defpackage.fb8;
import defpackage.g32;
import defpackage.gb8;
import defpackage.k1b;
import defpackage.lb8;
import defpackage.oo3;
import defpackage.qz3;
import defpackage.t08;
import defpackage.tu1;
import defpackage.uz3;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.nio.charset.Charset;
import okhttp3.internal.Util;
import okio.BufferedSink;
import okio.ByteString;
import okio.Okio;
import okio.Source;

/* JADX INFO: loaded from: classes7.dex */
public abstract class RequestBody {

    @dza
    public static final Companion Companion = new Companion(null);

    public static final class Companion {
        public /* synthetic */ Companion(oo3 oo3Var) {
            this();
        }

        public static /* synthetic */ RequestBody create$default(Companion companion, String str, MediaType mediaType, int i, Object obj) {
            if ((i & 1) != 0) {
                mediaType = null;
            }
            return companion.create(str, mediaType);
        }

        @qz3(level = uz3.WARNING, message = "Moved to extension function. Put the 'content' argument first to fix Java", replaceWith = @bkd(expression = "content.toRequestBody(contentType, offset, byteCount)", imports = {"okhttp3.RequestBody.Companion.toRequestBody"}))
        @dza
        @lb8
        @gb8
        public final RequestBody create(@k1b MediaType mediaType, @dza byte[] bArr) {
            t08.checkNotNullParameter(bArr, "content");
            return create$default(this, mediaType, bArr, 0, 0, 12, (Object) null);
        }

        private Companion() {
        }

        public static /* synthetic */ RequestBody create$default(Companion companion, ByteString byteString, MediaType mediaType, int i, Object obj) {
            if ((i & 1) != 0) {
                mediaType = null;
            }
            return companion.create(byteString, mediaType);
        }

        @qz3(level = uz3.WARNING, message = "Moved to extension function. Put the 'content' argument first to fix Java", replaceWith = @bkd(expression = "content.toRequestBody(contentType, offset, byteCount)", imports = {"okhttp3.RequestBody.Companion.toRequestBody"}))
        @dza
        @lb8
        @gb8
        public final RequestBody create(@k1b MediaType mediaType, @dza byte[] bArr, int i) {
            t08.checkNotNullParameter(bArr, "content");
            return create$default(this, mediaType, bArr, i, 0, 8, (Object) null);
        }

        public static /* synthetic */ RequestBody create$default(Companion companion, byte[] bArr, MediaType mediaType, int i, int i2, int i3, Object obj) {
            if ((i3 & 1) != 0) {
                mediaType = null;
            }
            if ((i3 & 2) != 0) {
                i = 0;
            }
            if ((i3 & 4) != 0) {
                i2 = bArr.length;
            }
            return companion.create(bArr, mediaType, i, i2);
        }

        @dza
        @lb8
        @fb8(name = "create")
        @gb8
        public final RequestBody create(@dza byte[] bArr) {
            t08.checkNotNullParameter(bArr, "<this>");
            return create$default(this, bArr, (MediaType) null, 0, 0, 7, (Object) null);
        }

        @dza
        @lb8
        @fb8(name = "create")
        @gb8
        public final RequestBody create(@dza byte[] bArr, @k1b MediaType mediaType) {
            t08.checkNotNullParameter(bArr, "<this>");
            return create$default(this, bArr, mediaType, 0, 0, 6, (Object) null);
        }

        public static /* synthetic */ RequestBody create$default(Companion companion, File file, MediaType mediaType, int i, Object obj) {
            if ((i & 1) != 0) {
                mediaType = null;
            }
            return companion.create(file, mediaType);
        }

        @dza
        @lb8
        @fb8(name = "create")
        @gb8
        public final RequestBody create(@dza byte[] bArr, @k1b MediaType mediaType, int i) {
            t08.checkNotNullParameter(bArr, "<this>");
            return create$default(this, bArr, mediaType, i, 0, 4, (Object) null);
        }

        public static /* synthetic */ RequestBody create$default(Companion companion, MediaType mediaType, byte[] bArr, int i, int i2, int i3, Object obj) {
            if ((i3 & 4) != 0) {
                i = 0;
            }
            if ((i3 & 8) != 0) {
                i2 = bArr.length;
            }
            return companion.create(mediaType, bArr, i, i2);
        }

        @lb8
        @fb8(name = "create")
        @dza
        public final RequestBody create(@dza String str, @k1b MediaType mediaType) {
            t08.checkNotNullParameter(str, "<this>");
            Charset charset = tu1.b;
            if (mediaType != null) {
                Charset charsetCharset$default = MediaType.charset$default(mediaType, null, 1, null);
                if (charsetCharset$default == null) {
                    mediaType = MediaType.Companion.parse(mediaType + "; charset=utf-8");
                } else {
                    charset = charsetCharset$default;
                }
            }
            byte[] bytes = str.getBytes(charset);
            t08.checkNotNullExpressionValue(bytes, "this as java.lang.String).getBytes(charset)");
            return create(bytes, mediaType, 0, bytes.length);
        }

        @lb8
        @fb8(name = "create")
        @dza
        public final RequestBody create(@dza final ByteString byteString, @k1b final MediaType mediaType) {
            t08.checkNotNullParameter(byteString, "<this>");
            return new RequestBody() { // from class: okhttp3.RequestBody$Companion$toRequestBody$1
                @Override // okhttp3.RequestBody
                public long contentLength() {
                    return byteString.size();
                }

                @Override // okhttp3.RequestBody
                @k1b
                public MediaType contentType() {
                    return mediaType;
                }

                @Override // okhttp3.RequestBody
                public void writeTo(@dza BufferedSink bufferedSink) throws IOException {
                    t08.checkNotNullParameter(bufferedSink, "sink");
                    bufferedSink.write(byteString);
                }
            };
        }

        @dza
        @lb8
        @fb8(name = "create")
        @gb8
        public final RequestBody create(@dza final byte[] bArr, @k1b final MediaType mediaType, final int i, final int i2) {
            t08.checkNotNullParameter(bArr, "<this>");
            Util.checkOffsetAndCount(bArr.length, i, i2);
            return new RequestBody() { // from class: okhttp3.RequestBody$Companion$toRequestBody$2
                @Override // okhttp3.RequestBody
                public long contentLength() {
                    return i2;
                }

                @Override // okhttp3.RequestBody
                @k1b
                public MediaType contentType() {
                    return mediaType;
                }

                @Override // okhttp3.RequestBody
                public void writeTo(@dza BufferedSink bufferedSink) throws IOException {
                    t08.checkNotNullParameter(bufferedSink, "sink");
                    bufferedSink.write(bArr, i, i2);
                }
            };
        }

        @lb8
        @fb8(name = "create")
        @dza
        public final RequestBody create(@dza final File file, @k1b final MediaType mediaType) {
            t08.checkNotNullParameter(file, "<this>");
            return new RequestBody() { // from class: okhttp3.RequestBody$Companion$asRequestBody$1
                @Override // okhttp3.RequestBody
                public long contentLength() {
                    return file.length();
                }

                @Override // okhttp3.RequestBody
                @k1b
                public MediaType contentType() {
                    return mediaType;
                }

                @Override // okhttp3.RequestBody
                public void writeTo(@dza BufferedSink bufferedSink) throws FileNotFoundException {
                    t08.checkNotNullParameter(bufferedSink, "sink");
                    Source source = Okio.source(file);
                    try {
                        bufferedSink.writeAll(source);
                        g32.closeFinally(source, null);
                    } catch (Throwable th) {
                        try {
                            throw th;
                        } catch (Throwable th2) {
                            g32.closeFinally(source, th);
                            throw th2;
                        }
                    }
                }
            };
        }

        @lb8
        @qz3(level = uz3.WARNING, message = "Moved to extension function. Put the 'content' argument first to fix Java", replaceWith = @bkd(expression = "content.toRequestBody(contentType)", imports = {"okhttp3.RequestBody.Companion.toRequestBody"}))
        @dza
        public final RequestBody create(@k1b MediaType mediaType, @dza String str) {
            t08.checkNotNullParameter(str, "content");
            return create(str, mediaType);
        }

        @lb8
        @qz3(level = uz3.WARNING, message = "Moved to extension function. Put the 'content' argument first to fix Java", replaceWith = @bkd(expression = "content.toRequestBody(contentType)", imports = {"okhttp3.RequestBody.Companion.toRequestBody"}))
        @dza
        public final RequestBody create(@k1b MediaType mediaType, @dza ByteString byteString) {
            t08.checkNotNullParameter(byteString, "content");
            return create(byteString, mediaType);
        }

        @qz3(level = uz3.WARNING, message = "Moved to extension function. Put the 'content' argument first to fix Java", replaceWith = @bkd(expression = "content.toRequestBody(contentType, offset, byteCount)", imports = {"okhttp3.RequestBody.Companion.toRequestBody"}))
        @dza
        @lb8
        @gb8
        public final RequestBody create(@k1b MediaType mediaType, @dza byte[] bArr, int i, int i2) {
            t08.checkNotNullParameter(bArr, "content");
            return create(bArr, mediaType, i, i2);
        }

        @lb8
        @qz3(level = uz3.WARNING, message = "Moved to extension function. Put the 'file' argument first to fix Java", replaceWith = @bkd(expression = "file.asRequestBody(contentType)", imports = {"okhttp3.RequestBody.Companion.asRequestBody"}))
        @dza
        public final RequestBody create(@k1b MediaType mediaType, @dza File file) {
            t08.checkNotNullParameter(file, "file");
            return create(file, mediaType);
        }
    }

    @lb8
    @fb8(name = "create")
    @dza
    public static final RequestBody create(@dza File file, @k1b MediaType mediaType) {
        return Companion.create(file, mediaType);
    }

    public long contentLength() throws IOException {
        return -1L;
    }

    @k1b
    public abstract MediaType contentType();

    public boolean isDuplex() {
        return false;
    }

    public boolean isOneShot() {
        return false;
    }

    public abstract void writeTo(@dza BufferedSink bufferedSink) throws IOException;

    @lb8
    @fb8(name = "create")
    @dza
    public static final RequestBody create(@dza String str, @k1b MediaType mediaType) {
        return Companion.create(str, mediaType);
    }

    @lb8
    @qz3(level = uz3.WARNING, message = "Moved to extension function. Put the 'file' argument first to fix Java", replaceWith = @bkd(expression = "file.asRequestBody(contentType)", imports = {"okhttp3.RequestBody.Companion.asRequestBody"}))
    @dza
    public static final RequestBody create(@k1b MediaType mediaType, @dza File file) {
        return Companion.create(mediaType, file);
    }

    @lb8
    @qz3(level = uz3.WARNING, message = "Moved to extension function. Put the 'content' argument first to fix Java", replaceWith = @bkd(expression = "content.toRequestBody(contentType)", imports = {"okhttp3.RequestBody.Companion.toRequestBody"}))
    @dza
    public static final RequestBody create(@k1b MediaType mediaType, @dza String str) {
        return Companion.create(mediaType, str);
    }

    @lb8
    @qz3(level = uz3.WARNING, message = "Moved to extension function. Put the 'content' argument first to fix Java", replaceWith = @bkd(expression = "content.toRequestBody(contentType)", imports = {"okhttp3.RequestBody.Companion.toRequestBody"}))
    @dza
    public static final RequestBody create(@k1b MediaType mediaType, @dza ByteString byteString) {
        return Companion.create(mediaType, byteString);
    }

    @qz3(level = uz3.WARNING, message = "Moved to extension function. Put the 'content' argument first to fix Java", replaceWith = @bkd(expression = "content.toRequestBody(contentType, offset, byteCount)", imports = {"okhttp3.RequestBody.Companion.toRequestBody"}))
    @dza
    @lb8
    @gb8
    public static final RequestBody create(@k1b MediaType mediaType, @dza byte[] bArr) {
        return Companion.create(mediaType, bArr);
    }

    @qz3(level = uz3.WARNING, message = "Moved to extension function. Put the 'content' argument first to fix Java", replaceWith = @bkd(expression = "content.toRequestBody(contentType, offset, byteCount)", imports = {"okhttp3.RequestBody.Companion.toRequestBody"}))
    @dza
    @lb8
    @gb8
    public static final RequestBody create(@k1b MediaType mediaType, @dza byte[] bArr, int i) {
        return Companion.create(mediaType, bArr, i);
    }

    @qz3(level = uz3.WARNING, message = "Moved to extension function. Put the 'content' argument first to fix Java", replaceWith = @bkd(expression = "content.toRequestBody(contentType, offset, byteCount)", imports = {"okhttp3.RequestBody.Companion.toRequestBody"}))
    @dza
    @lb8
    @gb8
    public static final RequestBody create(@k1b MediaType mediaType, @dza byte[] bArr, int i, int i2) {
        return Companion.create(mediaType, bArr, i, i2);
    }

    @lb8
    @fb8(name = "create")
    @dza
    public static final RequestBody create(@dza ByteString byteString, @k1b MediaType mediaType) {
        return Companion.create(byteString, mediaType);
    }

    @dza
    @lb8
    @fb8(name = "create")
    @gb8
    public static final RequestBody create(@dza byte[] bArr) {
        return Companion.create(bArr);
    }

    @dza
    @lb8
    @fb8(name = "create")
    @gb8
    public static final RequestBody create(@dza byte[] bArr, @k1b MediaType mediaType) {
        return Companion.create(bArr, mediaType);
    }

    @dza
    @lb8
    @fb8(name = "create")
    @gb8
    public static final RequestBody create(@dza byte[] bArr, @k1b MediaType mediaType, int i) {
        return Companion.create(bArr, mediaType, i);
    }

    @dza
    @lb8
    @fb8(name = "create")
    @gb8
    public static final RequestBody create(@dza byte[] bArr, @k1b MediaType mediaType, int i, int i2) {
        return Companion.create(bArr, mediaType, i, i2);
    }
}
