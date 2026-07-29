package okhttp3;

import defpackage.bkd;
import defpackage.dza;
import defpackage.fb8;
import defpackage.g32;
import defpackage.gm6;
import defpackage.k1b;
import defpackage.lb8;
import defpackage.oo3;
import defpackage.qz3;
import defpackage.t08;
import defpackage.tu1;
import defpackage.u1h;
import defpackage.uz3;
import defpackage.w9a;
import defpackage.wp7;
import java.io.Closeable;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.Reader;
import java.nio.charset.Charset;
import okhttp3.internal.Util;
import okio.Buffer;
import okio.BufferedSource;
import okio.ByteString;

/* JADX INFO: loaded from: classes7.dex */
public abstract class ResponseBody implements Closeable {

    @dza
    public static final Companion Companion = new Companion(null);

    @k1b
    private Reader reader;

    public static final class BomAwareReader extends Reader {

        @dza
        private final Charset charset;
        private boolean closed;

        @k1b
        private Reader delegate;

        @dza
        private final BufferedSource source;

        public BomAwareReader(@dza BufferedSource bufferedSource, @dza Charset charset) {
            t08.checkNotNullParameter(bufferedSource, "source");
            t08.checkNotNullParameter(charset, w9a.g);
            this.source = bufferedSource;
            this.charset = charset;
        }

        @Override // java.io.Reader, java.io.Closeable, java.lang.AutoCloseable
        public void close() throws IOException {
            u1h u1hVar;
            this.closed = true;
            Reader reader = this.delegate;
            if (reader == null) {
                u1hVar = null;
            } else {
                reader.close();
                u1hVar = u1h.a;
            }
            if (u1hVar == null) {
                this.source.close();
            }
        }

        @Override // java.io.Reader
        public int read(@dza char[] cArr, int i, int i2) throws IOException {
            t08.checkNotNullParameter(cArr, "cbuf");
            if (this.closed) {
                throw new IOException("Stream closed");
            }
            Reader inputStreamReader = this.delegate;
            if (inputStreamReader == null) {
                inputStreamReader = new InputStreamReader(this.source.inputStream(), Util.readBomAsCharset(this.source, this.charset));
                this.delegate = inputStreamReader;
            }
            return inputStreamReader.read(cArr, i, i2);
        }
    }

    public static final class Companion {
        public /* synthetic */ Companion(oo3 oo3Var) {
            this();
        }

        public static /* synthetic */ ResponseBody create$default(Companion companion, String str, MediaType mediaType, int i, Object obj) {
            if ((i & 1) != 0) {
                mediaType = null;
            }
            return companion.create(str, mediaType);
        }

        @lb8
        @fb8(name = "create")
        @dza
        public final ResponseBody create(@dza String str, @k1b MediaType mediaType) {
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
            Buffer bufferWriteString = new Buffer().writeString(str, charset);
            return create(bufferWriteString, mediaType, bufferWriteString.size());
        }

        private Companion() {
        }

        public static /* synthetic */ ResponseBody create$default(Companion companion, byte[] bArr, MediaType mediaType, int i, Object obj) {
            if ((i & 1) != 0) {
                mediaType = null;
            }
            return companion.create(bArr, mediaType);
        }

        public static /* synthetic */ ResponseBody create$default(Companion companion, ByteString byteString, MediaType mediaType, int i, Object obj) {
            if ((i & 1) != 0) {
                mediaType = null;
            }
            return companion.create(byteString, mediaType);
        }

        public static /* synthetic */ ResponseBody create$default(Companion companion, BufferedSource bufferedSource, MediaType mediaType, long j, int i, Object obj) {
            if ((i & 1) != 0) {
                mediaType = null;
            }
            if ((i & 2) != 0) {
                j = -1;
            }
            return companion.create(bufferedSource, mediaType, j);
        }

        @lb8
        @fb8(name = "create")
        @dza
        public final ResponseBody create(@dza byte[] bArr, @k1b MediaType mediaType) {
            t08.checkNotNullParameter(bArr, "<this>");
            return create(new Buffer().write(bArr), mediaType, bArr.length);
        }

        @lb8
        @fb8(name = "create")
        @dza
        public final ResponseBody create(@dza ByteString byteString, @k1b MediaType mediaType) {
            t08.checkNotNullParameter(byteString, "<this>");
            return create(new Buffer().write(byteString), mediaType, byteString.size());
        }

        @lb8
        @fb8(name = "create")
        @dza
        public final ResponseBody create(@dza final BufferedSource bufferedSource, @k1b final MediaType mediaType, final long j) {
            t08.checkNotNullParameter(bufferedSource, "<this>");
            return new ResponseBody() { // from class: okhttp3.ResponseBody$Companion$asResponseBody$1
                @Override // okhttp3.ResponseBody
                public long contentLength() {
                    return j;
                }

                @Override // okhttp3.ResponseBody
                @k1b
                public MediaType contentType() {
                    return mediaType;
                }

                @Override // okhttp3.ResponseBody
                @dza
                public BufferedSource source() {
                    return bufferedSource;
                }
            };
        }

        @lb8
        @qz3(level = uz3.WARNING, message = "Moved to extension function. Put the 'content' argument first to fix Java", replaceWith = @bkd(expression = "content.toResponseBody(contentType)", imports = {"okhttp3.ResponseBody.Companion.toResponseBody"}))
        @dza
        public final ResponseBody create(@k1b MediaType mediaType, @dza String str) {
            t08.checkNotNullParameter(str, "content");
            return create(str, mediaType);
        }

        @lb8
        @qz3(level = uz3.WARNING, message = "Moved to extension function. Put the 'content' argument first to fix Java", replaceWith = @bkd(expression = "content.toResponseBody(contentType)", imports = {"okhttp3.ResponseBody.Companion.toResponseBody"}))
        @dza
        public final ResponseBody create(@k1b MediaType mediaType, @dza byte[] bArr) {
            t08.checkNotNullParameter(bArr, "content");
            return create(bArr, mediaType);
        }

        @lb8
        @qz3(level = uz3.WARNING, message = "Moved to extension function. Put the 'content' argument first to fix Java", replaceWith = @bkd(expression = "content.toResponseBody(contentType)", imports = {"okhttp3.ResponseBody.Companion.toResponseBody"}))
        @dza
        public final ResponseBody create(@k1b MediaType mediaType, @dza ByteString byteString) {
            t08.checkNotNullParameter(byteString, "content");
            return create(byteString, mediaType);
        }

        @lb8
        @qz3(level = uz3.WARNING, message = "Moved to extension function. Put the 'content' argument first to fix Java", replaceWith = @bkd(expression = "content.asResponseBody(contentType, contentLength)", imports = {"okhttp3.ResponseBody.Companion.asResponseBody"}))
        @dza
        public final ResponseBody create(@k1b MediaType mediaType, long j, @dza BufferedSource bufferedSource) {
            t08.checkNotNullParameter(bufferedSource, "content");
            return create(bufferedSource, mediaType, j);
        }
    }

    private final Charset charset() {
        MediaType mediaTypeContentType = contentType();
        Charset charset = mediaTypeContentType == null ? null : mediaTypeContentType.charset(tu1.b);
        return charset == null ? tu1.b : charset;
    }

    /* JADX WARN: Type inference failed for: r6v3, types: [T, java.lang.Object] */
    private final <T> T consumeSource(gm6<? super BufferedSource, ? extends T> gm6Var, gm6<? super T, Integer> gm6Var2) throws IOException {
        long jContentLength = contentLength();
        if (jContentLength > 2147483647L) {
            throw new IOException(t08.stringPlus("Cannot buffer entire body for content length: ", Long.valueOf(jContentLength)));
        }
        BufferedSource bufferedSourceSource = source();
        try {
            T tInvoke = gm6Var.invoke(bufferedSourceSource);
            wp7.finallyStart(1);
            g32.closeFinally(bufferedSourceSource, null);
            wp7.finallyEnd(1);
            int iIntValue = gm6Var2.invoke(tInvoke).intValue();
            if (jContentLength == -1 || jContentLength == iIntValue) {
                return tInvoke;
            }
            throw new IOException("Content-Length (" + jContentLength + ") and stream length (" + iIntValue + ") disagree");
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                wp7.finallyStart(1);
                g32.closeFinally(bufferedSourceSource, th);
                wp7.finallyEnd(1);
                throw th2;
            }
        }
    }

    @lb8
    @fb8(name = "create")
    @dza
    public static final ResponseBody create(@dza String str, @k1b MediaType mediaType) {
        return Companion.create(str, mediaType);
    }

    @dza
    public final InputStream byteStream() {
        return source().inputStream();
    }

    @dza
    public final ByteString byteString() throws IOException {
        long jContentLength = contentLength();
        if (jContentLength > 2147483647L) {
            throw new IOException(t08.stringPlus("Cannot buffer entire body for content length: ", Long.valueOf(jContentLength)));
        }
        BufferedSource bufferedSourceSource = source();
        try {
            ByteString byteString = bufferedSourceSource.readByteString();
            g32.closeFinally(bufferedSourceSource, null);
            int size = byteString.size();
            if (jContentLength == -1 || jContentLength == size) {
                return byteString;
            }
            throw new IOException("Content-Length (" + jContentLength + ") and stream length (" + size + ") disagree");
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                g32.closeFinally(bufferedSourceSource, th);
                throw th2;
            }
        }
    }

    @dza
    public final byte[] bytes() throws IOException {
        long jContentLength = contentLength();
        if (jContentLength > 2147483647L) {
            throw new IOException(t08.stringPlus("Cannot buffer entire body for content length: ", Long.valueOf(jContentLength)));
        }
        BufferedSource bufferedSourceSource = source();
        try {
            byte[] byteArray = bufferedSourceSource.readByteArray();
            g32.closeFinally(bufferedSourceSource, null);
            int length = byteArray.length;
            if (jContentLength == -1 || jContentLength == length) {
                return byteArray;
            }
            throw new IOException("Content-Length (" + jContentLength + ") and stream length (" + length + ") disagree");
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                g32.closeFinally(bufferedSourceSource, th);
                throw th2;
            }
        }
    }

    @dza
    public final Reader charStream() {
        Reader reader = this.reader;
        if (reader != null) {
            return reader;
        }
        BomAwareReader bomAwareReader = new BomAwareReader(source(), charset());
        this.reader = bomAwareReader;
        return bomAwareReader;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        Util.closeQuietly(source());
    }

    public abstract long contentLength();

    @k1b
    public abstract MediaType contentType();

    @dza
    public abstract BufferedSource source();

    @dza
    public final String string() throws IOException {
        BufferedSource bufferedSourceSource = source();
        try {
            String string = bufferedSourceSource.readString(Util.readBomAsCharset(bufferedSourceSource, charset()));
            g32.closeFinally(bufferedSourceSource, null);
            return string;
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                g32.closeFinally(bufferedSourceSource, th);
                throw th2;
            }
        }
    }

    @lb8
    @qz3(level = uz3.WARNING, message = "Moved to extension function. Put the 'content' argument first to fix Java", replaceWith = @bkd(expression = "content.asResponseBody(contentType, contentLength)", imports = {"okhttp3.ResponseBody.Companion.asResponseBody"}))
    @dza
    public static final ResponseBody create(@k1b MediaType mediaType, long j, @dza BufferedSource bufferedSource) {
        return Companion.create(mediaType, j, bufferedSource);
    }

    @lb8
    @qz3(level = uz3.WARNING, message = "Moved to extension function. Put the 'content' argument first to fix Java", replaceWith = @bkd(expression = "content.toResponseBody(contentType)", imports = {"okhttp3.ResponseBody.Companion.toResponseBody"}))
    @dza
    public static final ResponseBody create(@k1b MediaType mediaType, @dza String str) {
        return Companion.create(mediaType, str);
    }

    @lb8
    @qz3(level = uz3.WARNING, message = "Moved to extension function. Put the 'content' argument first to fix Java", replaceWith = @bkd(expression = "content.toResponseBody(contentType)", imports = {"okhttp3.ResponseBody.Companion.toResponseBody"}))
    @dza
    public static final ResponseBody create(@k1b MediaType mediaType, @dza ByteString byteString) {
        return Companion.create(mediaType, byteString);
    }

    @lb8
    @qz3(level = uz3.WARNING, message = "Moved to extension function. Put the 'content' argument first to fix Java", replaceWith = @bkd(expression = "content.toResponseBody(contentType)", imports = {"okhttp3.ResponseBody.Companion.toResponseBody"}))
    @dza
    public static final ResponseBody create(@k1b MediaType mediaType, @dza byte[] bArr) {
        return Companion.create(mediaType, bArr);
    }

    @lb8
    @fb8(name = "create")
    @dza
    public static final ResponseBody create(@dza BufferedSource bufferedSource, @k1b MediaType mediaType, long j) {
        return Companion.create(bufferedSource, mediaType, j);
    }

    @lb8
    @fb8(name = "create")
    @dza
    public static final ResponseBody create(@dza ByteString byteString, @k1b MediaType mediaType) {
        return Companion.create(byteString, mediaType);
    }

    @lb8
    @fb8(name = "create")
    @dza
    public static final ResponseBody create(@dza byte[] bArr, @k1b MediaType mediaType) {
        return Companion.create(bArr, mediaType);
    }
}
