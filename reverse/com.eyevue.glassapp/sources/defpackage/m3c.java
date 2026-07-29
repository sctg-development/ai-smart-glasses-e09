package defpackage;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.io.OutputStreamWriter;
import java.nio.ByteBuffer;
import java.nio.CharBuffer;
import java.nio.charset.Charset;
import java.nio.charset.CharsetEncoder;
import java.nio.file.Files;
import java.nio.file.OpenOption;
import java.nio.file.Path;
import java.nio.file.StandardOpenOption;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes7.dex */
@p9f({"SMAP\nPathReadWrite.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PathReadWrite.kt\nkotlin/io/path/PathsKt__PathReadWriteKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 ReadWrite.kt\nkotlin/io/TextStreamsKt\n+ 4 _Sequences.kt\nkotlin/sequences/SequencesKt___SequencesKt\n*L\n1#1,346:1\n1#2:347\n1#2:349\n57#3:348\n1317#4,2:350\n*S KotlinDebug\n*F\n+ 1 PathReadWrite.kt\nkotlin/io/path/PathsKt__PathReadWriteKt\n*L\n219#1:349\n219#1:348\n219#1:350,2\n*E\n"})
public class m3c {
    public static /* synthetic */ Path a(Path path, yfe yfeVar, Charset charset, int i, Object obj) throws IOException {
        if ((i & 2) != 0) {
            charset = tu1.b;
        }
        t08.checkNotNullParameter(path, "<this>");
        t08.checkNotNullParameter(yfeVar, "lines");
        t08.checkNotNullParameter(charset, w9a.g);
        Path pathWrite = Files.write(path, xge.asIterable(yfeVar), charset, StandardOpenOption.APPEND);
        t08.checkNotNullExpressionValue(pathWrite, "write(...)");
        return pathWrite;
    }

    @bq7
    @noh(markerClass = {g65.class})
    @nxe(version = "1.5")
    private static final void appendBytes(Path path, byte[] bArr) throws IOException {
        t08.checkNotNullParameter(path, "<this>");
        t08.checkNotNullParameter(bArr, "array");
        Files.write(path, bArr, StandardOpenOption.APPEND);
    }

    @bq7
    @noh(markerClass = {g65.class})
    @nxe(version = "1.5")
    private static final Path appendLines(Path path, Iterable<? extends CharSequence> iterable, Charset charset) throws IOException {
        t08.checkNotNullParameter(path, "<this>");
        t08.checkNotNullParameter(iterable, "lines");
        t08.checkNotNullParameter(charset, w9a.g);
        Path pathWrite = Files.write(path, iterable, charset, StandardOpenOption.APPEND);
        t08.checkNotNullExpressionValue(pathWrite, "write(...)");
        return pathWrite;
    }

    @noh(markerClass = {g65.class})
    @nxe(version = "1.5")
    public static final void appendText(@dza Path path, @dza CharSequence charSequence, @dza Charset charset) throws IOException {
        t08.checkNotNullParameter(path, "<this>");
        t08.checkNotNullParameter(charSequence, "text");
        t08.checkNotNullParameter(charset, w9a.g);
        writeText(path, charSequence, charset, StandardOpenOption.APPEND);
    }

    public static /* synthetic */ void appendText$default(Path path, CharSequence charSequence, Charset charset, int i, Object obj) throws IOException {
        if ((i & 2) != 0) {
            charset = tu1.b;
        }
        appendText(path, charSequence, charset);
    }

    public static /* synthetic */ Path b(Path path, Iterable iterable, Charset charset, int i, Object obj) throws IOException {
        if ((i & 2) != 0) {
            charset = tu1.b;
        }
        t08.checkNotNullParameter(path, "<this>");
        t08.checkNotNullParameter(iterable, "lines");
        t08.checkNotNullParameter(charset, w9a.g);
        Path pathWrite = Files.write(path, iterable, charset, StandardOpenOption.APPEND);
        t08.checkNotNullExpressionValue(pathWrite, "write(...)");
        return pathWrite;
    }

    @bq7
    @noh(markerClass = {g65.class})
    @nxe(version = "1.5")
    private static final BufferedReader bufferedReader(Path path, Charset charset, int i, OpenOption... openOptionArr) throws IOException {
        t08.checkNotNullParameter(path, "<this>");
        t08.checkNotNullParameter(charset, w9a.g);
        t08.checkNotNullParameter(openOptionArr, "options");
        return new BufferedReader(new InputStreamReader(Files.newInputStream(path, (OpenOption[]) Arrays.copyOf(openOptionArr, openOptionArr.length)), charset), i);
    }

    @bq7
    @noh(markerClass = {g65.class})
    @nxe(version = "1.5")
    private static final BufferedWriter bufferedWriter(Path path, Charset charset, int i, OpenOption... openOptionArr) throws IOException {
        t08.checkNotNullParameter(path, "<this>");
        t08.checkNotNullParameter(charset, w9a.g);
        t08.checkNotNullParameter(openOptionArr, "options");
        return new BufferedWriter(new OutputStreamWriter(Files.newOutputStream(path, (OpenOption[]) Arrays.copyOf(openOptionArr, openOptionArr.length)), charset), i);
    }

    public static /* synthetic */ BufferedReader c(Path path, Charset charset, int i, OpenOption[] openOptionArr, int i2, Object obj) throws IOException {
        if ((i2 & 1) != 0) {
            charset = tu1.b;
        }
        if ((i2 & 2) != 0) {
            i = 8192;
        }
        t08.checkNotNullParameter(path, "<this>");
        t08.checkNotNullParameter(charset, w9a.g);
        t08.checkNotNullParameter(openOptionArr, "options");
        return new BufferedReader(new InputStreamReader(Files.newInputStream(path, (OpenOption[]) Arrays.copyOf(openOptionArr, openOptionArr.length)), charset), i);
    }

    public static /* synthetic */ BufferedWriter d(Path path, Charset charset, int i, OpenOption[] openOptionArr, int i2, Object obj) throws IOException {
        if ((i2 & 1) != 0) {
            charset = tu1.b;
        }
        if ((i2 & 2) != 0) {
            i = 8192;
        }
        t08.checkNotNullParameter(path, "<this>");
        t08.checkNotNullParameter(charset, w9a.g);
        t08.checkNotNullParameter(openOptionArr, "options");
        return new BufferedWriter(new OutputStreamWriter(Files.newOutputStream(path, (OpenOption[]) Arrays.copyOf(openOptionArr, openOptionArr.length)), charset), i);
    }

    public static /* synthetic */ void e(Path path, Charset charset, gm6 gm6Var, int i, Object obj) throws IOException {
        if ((i & 1) != 0) {
            charset = tu1.b;
        }
        t08.checkNotNullParameter(path, "<this>");
        t08.checkNotNullParameter(charset, w9a.g);
        t08.checkNotNullParameter(gm6Var, "action");
        BufferedReader bufferedReaderNewBufferedReader = Files.newBufferedReader(path, charset);
        t08.checkNotNullExpressionValue(bufferedReaderNewBufferedReader, "newBufferedReader(...)");
        try {
            Iterator<String> it = q6g.lineSequence(bufferedReaderNewBufferedReader).iterator();
            while (it.hasNext()) {
                gm6Var.invoke(it.next());
            }
            u1h u1hVar = u1h.a;
            wp7.finallyStart(1);
            if (bgc.apiVersionIsAtLeast(1, 1, 0)) {
                g32.closeFinally(bufferedReaderNewBufferedReader, null);
            } else {
                bufferedReaderNewBufferedReader.close();
            }
            wp7.finallyEnd(1);
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                wp7.finallyStart(1);
                if (bgc.apiVersionIsAtLeast(1, 1, 0)) {
                    g32.closeFinally(bufferedReaderNewBufferedReader, th);
                } else {
                    try {
                        bufferedReaderNewBufferedReader.close();
                    } catch (Throwable unused) {
                    }
                }
                wp7.finallyEnd(1);
                throw th2;
            }
        }
    }

    public static /* synthetic */ List f(Path path, Charset charset, int i, Object obj) throws IOException {
        if ((i & 1) != 0) {
            charset = tu1.b;
        }
        t08.checkNotNullParameter(path, "<this>");
        t08.checkNotNullParameter(charset, w9a.g);
        List<String> allLines = Files.readAllLines(path, charset);
        t08.checkNotNullExpressionValue(allLines, "readAllLines(...)");
        return allLines;
    }

    @bq7
    @noh(markerClass = {g65.class})
    @nxe(version = "1.5")
    private static final void forEachLine(Path path, Charset charset, gm6<? super String, u1h> gm6Var) throws IOException {
        t08.checkNotNullParameter(path, "<this>");
        t08.checkNotNullParameter(charset, w9a.g);
        t08.checkNotNullParameter(gm6Var, "action");
        BufferedReader bufferedReaderNewBufferedReader = Files.newBufferedReader(path, charset);
        t08.checkNotNullExpressionValue(bufferedReaderNewBufferedReader, "newBufferedReader(...)");
        try {
            Iterator<String> it = q6g.lineSequence(bufferedReaderNewBufferedReader).iterator();
            while (it.hasNext()) {
                gm6Var.invoke(it.next());
            }
            u1h u1hVar = u1h.a;
            wp7.finallyStart(1);
            if (bgc.apiVersionIsAtLeast(1, 1, 0)) {
                g32.closeFinally(bufferedReaderNewBufferedReader, null);
            } else {
                bufferedReaderNewBufferedReader.close();
            }
            wp7.finallyEnd(1);
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                wp7.finallyStart(1);
                if (bgc.apiVersionIsAtLeast(1, 1, 0)) {
                    g32.closeFinally(bufferedReaderNewBufferedReader, th);
                } else {
                    try {
                        bufferedReaderNewBufferedReader.close();
                    } catch (Throwable unused) {
                    }
                }
                wp7.finallyEnd(1);
                throw th2;
            }
        }
    }

    public static /* synthetic */ InputStreamReader g(Path path, Charset charset, OpenOption[] openOptionArr, int i, Object obj) throws IOException {
        if ((i & 1) != 0) {
            charset = tu1.b;
        }
        t08.checkNotNullParameter(path, "<this>");
        t08.checkNotNullParameter(charset, w9a.g);
        t08.checkNotNullParameter(openOptionArr, "options");
        return new InputStreamReader(Files.newInputStream(path, (OpenOption[]) Arrays.copyOf(openOptionArr, openOptionArr.length)), charset);
    }

    public static /* synthetic */ Object h(Path path, Charset charset, gm6 gm6Var, int i, Object obj) throws IOException {
        if ((i & 1) != 0) {
            charset = tu1.b;
        }
        t08.checkNotNullParameter(path, "<this>");
        t08.checkNotNullParameter(charset, w9a.g);
        t08.checkNotNullParameter(gm6Var, "block");
        BufferedReader bufferedReaderNewBufferedReader = Files.newBufferedReader(path, charset);
        try {
            t08.checkNotNull(bufferedReaderNewBufferedReader);
            Object objInvoke = gm6Var.invoke(q6g.lineSequence(bufferedReaderNewBufferedReader));
            wp7.finallyStart(1);
            if (bgc.apiVersionIsAtLeast(1, 1, 0)) {
                g32.closeFinally(bufferedReaderNewBufferedReader, null);
            } else if (bufferedReaderNewBufferedReader != null) {
                bufferedReaderNewBufferedReader.close();
            }
            wp7.finallyEnd(1);
            return objInvoke;
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                wp7.finallyStart(1);
                if (bgc.apiVersionIsAtLeast(1, 1, 0)) {
                    g32.closeFinally(bufferedReaderNewBufferedReader, th);
                } else if (bufferedReaderNewBufferedReader != null) {
                    try {
                        bufferedReaderNewBufferedReader.close();
                    } catch (Throwable unused) {
                    }
                }
                wp7.finallyEnd(1);
                throw th2;
            }
        }
    }

    public static /* synthetic */ Path i(Path path, yfe yfeVar, Charset charset, OpenOption[] openOptionArr, int i, Object obj) throws IOException {
        if ((i & 2) != 0) {
            charset = tu1.b;
        }
        t08.checkNotNullParameter(path, "<this>");
        t08.checkNotNullParameter(yfeVar, "lines");
        t08.checkNotNullParameter(charset, w9a.g);
        t08.checkNotNullParameter(openOptionArr, "options");
        Path pathWrite = Files.write(path, xge.asIterable(yfeVar), charset, (OpenOption[]) Arrays.copyOf(openOptionArr, openOptionArr.length));
        t08.checkNotNullExpressionValue(pathWrite, "write(...)");
        return pathWrite;
    }

    @bq7
    @noh(markerClass = {g65.class})
    @nxe(version = "1.5")
    private static final InputStream inputStream(Path path, OpenOption... openOptionArr) throws IOException {
        t08.checkNotNullParameter(path, "<this>");
        t08.checkNotNullParameter(openOptionArr, "options");
        InputStream inputStreamNewInputStream = Files.newInputStream(path, (OpenOption[]) Arrays.copyOf(openOptionArr, openOptionArr.length));
        t08.checkNotNullExpressionValue(inputStreamNewInputStream, "newInputStream(...)");
        return inputStreamNewInputStream;
    }

    public static /* synthetic */ Path j(Path path, Iterable iterable, Charset charset, OpenOption[] openOptionArr, int i, Object obj) throws IOException {
        if ((i & 2) != 0) {
            charset = tu1.b;
        }
        t08.checkNotNullParameter(path, "<this>");
        t08.checkNotNullParameter(iterable, "lines");
        t08.checkNotNullParameter(charset, w9a.g);
        t08.checkNotNullParameter(openOptionArr, "options");
        Path pathWrite = Files.write(path, iterable, charset, (OpenOption[]) Arrays.copyOf(openOptionArr, openOptionArr.length));
        t08.checkNotNullExpressionValue(pathWrite, "write(...)");
        return pathWrite;
    }

    public static /* synthetic */ OutputStreamWriter k(Path path, Charset charset, OpenOption[] openOptionArr, int i, Object obj) throws IOException {
        if ((i & 1) != 0) {
            charset = tu1.b;
        }
        t08.checkNotNullParameter(path, "<this>");
        t08.checkNotNullParameter(charset, w9a.g);
        t08.checkNotNullParameter(openOptionArr, "options");
        return new OutputStreamWriter(Files.newOutputStream(path, (OpenOption[]) Arrays.copyOf(openOptionArr, openOptionArr.length)), charset);
    }

    @bq7
    @noh(markerClass = {g65.class})
    @nxe(version = "1.5")
    private static final OutputStream outputStream(Path path, OpenOption... openOptionArr) throws IOException {
        t08.checkNotNullParameter(path, "<this>");
        t08.checkNotNullParameter(openOptionArr, "options");
        OutputStream outputStreamNewOutputStream = Files.newOutputStream(path, (OpenOption[]) Arrays.copyOf(openOptionArr, openOptionArr.length));
        t08.checkNotNullExpressionValue(outputStreamNewOutputStream, "newOutputStream(...)");
        return outputStreamNewOutputStream;
    }

    @bq7
    @noh(markerClass = {g65.class})
    @nxe(version = "1.5")
    private static final byte[] readBytes(Path path) throws IOException {
        t08.checkNotNullParameter(path, "<this>");
        byte[] allBytes = Files.readAllBytes(path);
        t08.checkNotNullExpressionValue(allBytes, "readAllBytes(...)");
        return allBytes;
    }

    @bq7
    @noh(markerClass = {g65.class})
    @nxe(version = "1.5")
    private static final List<String> readLines(Path path, Charset charset) throws IOException {
        t08.checkNotNullParameter(path, "<this>");
        t08.checkNotNullParameter(charset, w9a.g);
        List<String> allLines = Files.readAllLines(path, charset);
        t08.checkNotNullExpressionValue(allLines, "readAllLines(...)");
        return allLines;
    }

    @dza
    @noh(markerClass = {g65.class})
    @nxe(version = "1.5")
    public static final String readText(@dza Path path, @dza Charset charset) throws IOException {
        t08.checkNotNullParameter(path, "<this>");
        t08.checkNotNullParameter(charset, w9a.g);
        InputStreamReader inputStreamReader = new InputStreamReader(Files.newInputStream(path, (OpenOption[]) Arrays.copyOf(new OpenOption[0], 0)), charset);
        try {
            String text = q6g.readText(inputStreamReader);
            g32.closeFinally(inputStreamReader, null);
            return text;
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                g32.closeFinally(inputStreamReader, th);
                throw th2;
            }
        }
    }

    public static /* synthetic */ String readText$default(Path path, Charset charset, int i, Object obj) throws IOException {
        if ((i & 1) != 0) {
            charset = tu1.b;
        }
        return readText(path, charset);
    }

    @bq7
    @noh(markerClass = {g65.class})
    @nxe(version = "1.5")
    private static final InputStreamReader reader(Path path, Charset charset, OpenOption... openOptionArr) throws IOException {
        t08.checkNotNullParameter(path, "<this>");
        t08.checkNotNullParameter(charset, w9a.g);
        t08.checkNotNullParameter(openOptionArr, "options");
        return new InputStreamReader(Files.newInputStream(path, (OpenOption[]) Arrays.copyOf(openOptionArr, openOptionArr.length)), charset);
    }

    @bq7
    @noh(markerClass = {g65.class})
    @nxe(version = "1.5")
    private static final <T> T useLines(Path path, Charset charset, gm6<? super yfe<String>, ? extends T> gm6Var) throws IOException {
        t08.checkNotNullParameter(path, "<this>");
        t08.checkNotNullParameter(charset, w9a.g);
        t08.checkNotNullParameter(gm6Var, "block");
        BufferedReader bufferedReaderNewBufferedReader = Files.newBufferedReader(path, charset);
        try {
            t08.checkNotNull(bufferedReaderNewBufferedReader);
            T tInvoke = gm6Var.invoke(q6g.lineSequence(bufferedReaderNewBufferedReader));
            wp7.finallyStart(1);
            if (bgc.apiVersionIsAtLeast(1, 1, 0)) {
                g32.closeFinally(bufferedReaderNewBufferedReader, null);
            } else if (bufferedReaderNewBufferedReader != null) {
                bufferedReaderNewBufferedReader.close();
            }
            wp7.finallyEnd(1);
            return tInvoke;
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                wp7.finallyStart(1);
                if (bgc.apiVersionIsAtLeast(1, 1, 0)) {
                    g32.closeFinally(bufferedReaderNewBufferedReader, th);
                } else if (bufferedReaderNewBufferedReader != null) {
                    try {
                        bufferedReaderNewBufferedReader.close();
                    } catch (Throwable unused) {
                    }
                }
                wp7.finallyEnd(1);
                throw th2;
            }
        }
    }

    @bq7
    @noh(markerClass = {g65.class})
    @nxe(version = "1.5")
    private static final void writeBytes(Path path, byte[] bArr, OpenOption... openOptionArr) throws IOException {
        t08.checkNotNullParameter(path, "<this>");
        t08.checkNotNullParameter(bArr, "array");
        t08.checkNotNullParameter(openOptionArr, "options");
        Files.write(path, bArr, (OpenOption[]) Arrays.copyOf(openOptionArr, openOptionArr.length));
    }

    @bq7
    @noh(markerClass = {g65.class})
    @nxe(version = "1.5")
    private static final Path writeLines(Path path, Iterable<? extends CharSequence> iterable, Charset charset, OpenOption... openOptionArr) throws IOException {
        t08.checkNotNullParameter(path, "<this>");
        t08.checkNotNullParameter(iterable, "lines");
        t08.checkNotNullParameter(charset, w9a.g);
        t08.checkNotNullParameter(openOptionArr, "options");
        Path pathWrite = Files.write(path, iterable, charset, (OpenOption[]) Arrays.copyOf(openOptionArr, openOptionArr.length));
        t08.checkNotNullExpressionValue(pathWrite, "write(...)");
        return pathWrite;
    }

    @noh(markerClass = {g65.class})
    @nxe(version = "1.5")
    public static final void writeText(@dza Path path, @dza CharSequence charSequence, @dza Charset charset, @dza OpenOption... openOptionArr) throws IOException {
        t08.checkNotNullParameter(path, "<this>");
        t08.checkNotNullParameter(charSequence, "text");
        t08.checkNotNullParameter(charset, w9a.g);
        t08.checkNotNullParameter(openOptionArr, "options");
        OutputStream outputStreamNewOutputStream = Files.newOutputStream(path, (OpenOption[]) Arrays.copyOf(openOptionArr, openOptionArr.length));
        try {
            if (charSequence instanceof String) {
                t08.checkNotNull(outputStreamNewOutputStream);
                kj5.writeTextImpl(outputStreamNewOutputStream, (String) charSequence, charset);
            } else {
                CharsetEncoder charsetEncoderNewReplaceEncoder = kj5.newReplaceEncoder(charset);
                CharBuffer charBufferAsReadOnlyBuffer = charSequence instanceof CharBuffer ? ((CharBuffer) charSequence).asReadOnlyBuffer() : CharBuffer.wrap(charSequence);
                int iMin = Math.min(charSequence.length(), 8192);
                t08.checkNotNull(charsetEncoderNewReplaceEncoder);
                ByteBuffer byteBufferByteBufferForEncoding = kj5.byteBufferForEncoding(iMin, charsetEncoderNewReplaceEncoder);
                while (charBufferAsReadOnlyBuffer.hasRemaining()) {
                    if (charsetEncoderNewReplaceEncoder.encode(charBufferAsReadOnlyBuffer, byteBufferByteBufferForEncoding, true).isError()) {
                        throw new IllegalStateException("Check failed.");
                    }
                    outputStreamNewOutputStream.write(byteBufferByteBufferForEncoding.array(), 0, byteBufferByteBufferForEncoding.position());
                    byteBufferByteBufferForEncoding.clear();
                }
            }
            u1h u1hVar = u1h.a;
            g32.closeFinally(outputStreamNewOutputStream, null);
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                g32.closeFinally(outputStreamNewOutputStream, th);
                throw th2;
            }
        }
    }

    public static /* synthetic */ void writeText$default(Path path, CharSequence charSequence, Charset charset, OpenOption[] openOptionArr, int i, Object obj) throws IOException {
        if ((i & 2) != 0) {
            charset = tu1.b;
        }
        writeText(path, charSequence, charset, openOptionArr);
    }

    @bq7
    @noh(markerClass = {g65.class})
    @nxe(version = "1.5")
    private static final OutputStreamWriter writer(Path path, Charset charset, OpenOption... openOptionArr) throws IOException {
        t08.checkNotNullParameter(path, "<this>");
        t08.checkNotNullParameter(charset, w9a.g);
        t08.checkNotNullParameter(openOptionArr, "options");
        return new OutputStreamWriter(Files.newOutputStream(path, (OpenOption[]) Arrays.copyOf(openOptionArr, openOptionArr.length)), charset);
    }

    @bq7
    @noh(markerClass = {g65.class})
    @nxe(version = "1.5")
    private static final Path appendLines(Path path, yfe<? extends CharSequence> yfeVar, Charset charset) throws IOException {
        t08.checkNotNullParameter(path, "<this>");
        t08.checkNotNullParameter(yfeVar, "lines");
        t08.checkNotNullParameter(charset, w9a.g);
        Path pathWrite = Files.write(path, xge.asIterable(yfeVar), charset, StandardOpenOption.APPEND);
        t08.checkNotNullExpressionValue(pathWrite, "write(...)");
        return pathWrite;
    }

    @bq7
    @noh(markerClass = {g65.class})
    @nxe(version = "1.5")
    private static final Path writeLines(Path path, yfe<? extends CharSequence> yfeVar, Charset charset, OpenOption... openOptionArr) throws IOException {
        t08.checkNotNullParameter(path, "<this>");
        t08.checkNotNullParameter(yfeVar, "lines");
        t08.checkNotNullParameter(charset, w9a.g);
        t08.checkNotNullParameter(openOptionArr, "options");
        Path pathWrite = Files.write(path, xge.asIterable(yfeVar), charset, (OpenOption[]) Arrays.copyOf(openOptionArr, openOptionArr.length));
        t08.checkNotNullExpressionValue(pathWrite, "write(...)");
        return pathWrite;
    }
}
