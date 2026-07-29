package defpackage;

import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.io.OutputStreamWriter;
import java.nio.charset.Charset;
import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes7.dex */
@fb8(name = "ByteStreamsKt")
public final class ti1 {

    public static final class a extends ki1 {
        public int a = -1;
        public boolean b;
        public boolean c;
        public final /* synthetic */ BufferedInputStream d;

        public a(BufferedInputStream bufferedInputStream) {
            this.d = bufferedInputStream;
        }

        private final void prepareNext() throws IOException {
            if (this.b || this.c) {
                return;
            }
            int i = this.d.read();
            this.a = i;
            this.b = true;
            this.c = i == -1;
        }

        public final boolean getFinished() {
            return this.c;
        }

        public final int getNextByte() {
            return this.a;
        }

        public final boolean getNextPrepared() {
            return this.b;
        }

        @Override // java.util.Iterator
        public boolean hasNext() throws IOException {
            prepareNext();
            return !this.c;
        }

        @Override // defpackage.ki1
        public byte nextByte() throws IOException {
            prepareNext();
            if (this.c) {
                throw new NoSuchElementException("Input stream is over.");
            }
            byte b = (byte) this.a;
            this.b = false;
            return b;
        }

        public final void setFinished(boolean z) {
            this.c = z;
        }

        public final void setNextByte(int i) {
            this.a = i;
        }

        public final void setNextPrepared(boolean z) {
            this.b = z;
        }
    }

    public static /* synthetic */ BufferedInputStream a(InputStream inputStream, int i, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = 8192;
        }
        t08.checkNotNullParameter(inputStream, "<this>");
        return inputStream instanceof BufferedInputStream ? (BufferedInputStream) inputStream : new BufferedInputStream(inputStream, i);
    }

    public static /* synthetic */ BufferedOutputStream b(OutputStream outputStream, int i, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = 8192;
        }
        t08.checkNotNullParameter(outputStream, "<this>");
        return outputStream instanceof BufferedOutputStream ? (BufferedOutputStream) outputStream : new BufferedOutputStream(outputStream, i);
    }

    @bq7
    private static final BufferedInputStream buffered(InputStream inputStream, int i) {
        t08.checkNotNullParameter(inputStream, "<this>");
        return inputStream instanceof BufferedInputStream ? (BufferedInputStream) inputStream : new BufferedInputStream(inputStream, i);
    }

    @bq7
    private static final BufferedReader bufferedReader(InputStream inputStream, Charset charset) {
        t08.checkNotNullParameter(inputStream, "<this>");
        t08.checkNotNullParameter(charset, w9a.g);
        return new BufferedReader(new InputStreamReader(inputStream, charset), 8192);
    }

    @bq7
    private static final BufferedWriter bufferedWriter(OutputStream outputStream, Charset charset) {
        t08.checkNotNullParameter(outputStream, "<this>");
        t08.checkNotNullParameter(charset, w9a.g);
        return new BufferedWriter(new OutputStreamWriter(outputStream, charset), 8192);
    }

    @bq7
    private static final ByteArrayInputStream byteInputStream(String str, Charset charset) {
        t08.checkNotNullParameter(str, "<this>");
        t08.checkNotNullParameter(charset, w9a.g);
        byte[] bytes = str.getBytes(charset);
        t08.checkNotNullExpressionValue(bytes, "getBytes(...)");
        return new ByteArrayInputStream(bytes);
    }

    public static /* synthetic */ BufferedReader c(InputStream inputStream, Charset charset, int i, Object obj) {
        if ((i & 1) != 0) {
            charset = tu1.b;
        }
        t08.checkNotNullParameter(inputStream, "<this>");
        t08.checkNotNullParameter(charset, w9a.g);
        return new BufferedReader(new InputStreamReader(inputStream, charset), 8192);
    }

    public static final long copyTo(@dza InputStream inputStream, @dza OutputStream outputStream, int i) throws IOException {
        t08.checkNotNullParameter(inputStream, "<this>");
        t08.checkNotNullParameter(outputStream, "out");
        byte[] bArr = new byte[i];
        int i2 = inputStream.read(bArr);
        long j = 0;
        while (i2 >= 0) {
            outputStream.write(bArr, 0, i2);
            j += (long) i2;
            i2 = inputStream.read(bArr);
        }
        return j;
    }

    public static /* synthetic */ long copyTo$default(InputStream inputStream, OutputStream outputStream, int i, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            i = 8192;
        }
        return copyTo(inputStream, outputStream, i);
    }

    public static /* synthetic */ BufferedWriter d(OutputStream outputStream, Charset charset, int i, Object obj) {
        if ((i & 1) != 0) {
            charset = tu1.b;
        }
        t08.checkNotNullParameter(outputStream, "<this>");
        t08.checkNotNullParameter(charset, w9a.g);
        return new BufferedWriter(new OutputStreamWriter(outputStream, charset), 8192);
    }

    public static /* synthetic */ ByteArrayInputStream e(String str, Charset charset, int i, Object obj) {
        if ((i & 1) != 0) {
            charset = tu1.b;
        }
        t08.checkNotNullParameter(str, "<this>");
        t08.checkNotNullParameter(charset, w9a.g);
        byte[] bytes = str.getBytes(charset);
        t08.checkNotNullExpressionValue(bytes, "getBytes(...)");
        return new ByteArrayInputStream(bytes);
    }

    public static /* synthetic */ InputStreamReader f(InputStream inputStream, Charset charset, int i, Object obj) {
        if ((i & 1) != 0) {
            charset = tu1.b;
        }
        t08.checkNotNullParameter(inputStream, "<this>");
        t08.checkNotNullParameter(charset, w9a.g);
        return new InputStreamReader(inputStream, charset);
    }

    public static /* synthetic */ OutputStreamWriter g(OutputStream outputStream, Charset charset, int i, Object obj) {
        if ((i & 1) != 0) {
            charset = tu1.b;
        }
        t08.checkNotNullParameter(outputStream, "<this>");
        t08.checkNotNullParameter(charset, w9a.g);
        return new OutputStreamWriter(outputStream, charset);
    }

    @bq7
    private static final ByteArrayInputStream inputStream(byte[] bArr) {
        t08.checkNotNullParameter(bArr, "<this>");
        return new ByteArrayInputStream(bArr);
    }

    @dza
    public static final ki1 iterator(@dza BufferedInputStream bufferedInputStream) {
        t08.checkNotNullParameter(bufferedInputStream, "<this>");
        return new a(bufferedInputStream);
    }

    @qz3(message = "Use readBytes() overload without estimatedSize parameter", replaceWith = @bkd(expression = "readBytes()", imports = {}))
    @dza
    @tz3(errorSince = "1.5", warningSince = "1.3")
    public static final byte[] readBytes(@dza InputStream inputStream, int i) {
        t08.checkNotNullParameter(inputStream, "<this>");
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(Math.max(i, inputStream.available()));
        copyTo$default(inputStream, byteArrayOutputStream, 0, 2, null);
        byte[] byteArray = byteArrayOutputStream.toByteArray();
        t08.checkNotNullExpressionValue(byteArray, "toByteArray(...)");
        return byteArray;
    }

    public static /* synthetic */ byte[] readBytes$default(InputStream inputStream, int i, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = 8192;
        }
        return readBytes(inputStream, i);
    }

    @bq7
    private static final InputStreamReader reader(InputStream inputStream, Charset charset) {
        t08.checkNotNullParameter(inputStream, "<this>");
        t08.checkNotNullParameter(charset, w9a.g);
        return new InputStreamReader(inputStream, charset);
    }

    @bq7
    private static final OutputStreamWriter writer(OutputStream outputStream, Charset charset) {
        t08.checkNotNullParameter(outputStream, "<this>");
        t08.checkNotNullParameter(charset, w9a.g);
        return new OutputStreamWriter(outputStream, charset);
    }

    @bq7
    private static final BufferedOutputStream buffered(OutputStream outputStream, int i) {
        t08.checkNotNullParameter(outputStream, "<this>");
        return outputStream instanceof BufferedOutputStream ? (BufferedOutputStream) outputStream : new BufferedOutputStream(outputStream, i);
    }

    @bq7
    private static final ByteArrayInputStream inputStream(byte[] bArr, int i, int i2) {
        t08.checkNotNullParameter(bArr, "<this>");
        return new ByteArrayInputStream(bArr, i, i2);
    }

    @dza
    @nxe(version = "1.3")
    public static final byte[] readBytes(@dza InputStream inputStream) {
        t08.checkNotNullParameter(inputStream, "<this>");
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(Math.max(8192, inputStream.available()));
        copyTo$default(inputStream, byteArrayOutputStream, 0, 2, null);
        byte[] byteArray = byteArrayOutputStream.toByteArray();
        t08.checkNotNullExpressionValue(byteArray, "toByteArray(...)");
        return byteArray;
    }
}
