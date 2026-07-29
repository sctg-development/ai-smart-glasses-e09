package defpackage;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.io.OutputStreamWriter;
import java.io.PrintWriter;
import java.nio.ByteBuffer;
import java.nio.CharBuffer;
import java.nio.charset.Charset;
import java.nio.charset.CharsetEncoder;
import java.nio.charset.CodingErrorAction;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: loaded from: classes7.dex */
@p9f({"SMAP\nFileReadWrite.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FileReadWrite.kt\nkotlin/io/FilesKt__FileReadWriteKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,290:1\n1#2:291\n*E\n"})
public class kj5 extends ij5 {
    public static final void appendBytes(@dza File file, @dza byte[] bArr) {
        t08.checkNotNullParameter(file, "<this>");
        t08.checkNotNullParameter(bArr, "array");
        FileOutputStream fileOutputStream = new FileOutputStream(file, true);
        try {
            fileOutputStream.write(bArr);
            u1h u1hVar = u1h.a;
            g32.closeFinally(fileOutputStream, null);
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                g32.closeFinally(fileOutputStream, th);
                throw th2;
            }
        }
    }

    public static final void appendText(@dza File file, @dza String str, @dza Charset charset) {
        t08.checkNotNullParameter(file, "<this>");
        t08.checkNotNullParameter(str, "text");
        t08.checkNotNullParameter(charset, w9a.g);
        FileOutputStream fileOutputStream = new FileOutputStream(file, true);
        try {
            writeTextImpl(fileOutputStream, str, charset);
            u1h u1hVar = u1h.a;
            g32.closeFinally(fileOutputStream, null);
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                g32.closeFinally(fileOutputStream, th);
                throw th2;
            }
        }
    }

    public static /* synthetic */ void appendText$default(File file, String str, Charset charset, int i, Object obj) {
        if ((i & 2) != 0) {
            charset = tu1.b;
        }
        appendText(file, str, charset);
    }

    public static /* synthetic */ BufferedReader b(File file, Charset charset, int i, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            charset = tu1.b;
        }
        if ((i2 & 2) != 0) {
            i = 8192;
        }
        t08.checkNotNullParameter(file, "<this>");
        t08.checkNotNullParameter(charset, w9a.g);
        return new BufferedReader(new InputStreamReader(new FileInputStream(file), charset), i);
    }

    @bq7
    private static final BufferedReader bufferedReader(File file, Charset charset, int i) {
        t08.checkNotNullParameter(file, "<this>");
        t08.checkNotNullParameter(charset, w9a.g);
        return new BufferedReader(new InputStreamReader(new FileInputStream(file), charset), i);
    }

    @bq7
    private static final BufferedWriter bufferedWriter(File file, Charset charset, int i) {
        t08.checkNotNullParameter(file, "<this>");
        t08.checkNotNullParameter(charset, w9a.g);
        return new BufferedWriter(new OutputStreamWriter(new FileOutputStream(file), charset), i);
    }

    @dza
    public static ByteBuffer byteBufferForEncoding(int i, @dza CharsetEncoder charsetEncoder) {
        t08.checkNotNullParameter(charsetEncoder, "encoder");
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(i * ((int) Math.ceil(charsetEncoder.maxBytesPerChar())));
        t08.checkNotNullExpressionValue(byteBufferAllocate, "allocate(...)");
        return byteBufferAllocate;
    }

    public static /* synthetic */ BufferedWriter c(File file, Charset charset, int i, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            charset = tu1.b;
        }
        if ((i2 & 2) != 0) {
            i = 8192;
        }
        t08.checkNotNullParameter(file, "<this>");
        t08.checkNotNullParameter(charset, w9a.g);
        return new BufferedWriter(new OutputStreamWriter(new FileOutputStream(file), charset), i);
    }

    public static /* synthetic */ PrintWriter d(File file, Charset charset, int i, Object obj) {
        if ((i & 1) != 0) {
            charset = tu1.b;
        }
        t08.checkNotNullParameter(file, "<this>");
        t08.checkNotNullParameter(charset, w9a.g);
        return new PrintWriter(new BufferedWriter(new OutputStreamWriter(new FileOutputStream(file), charset), 8192));
    }

    public static /* synthetic */ InputStreamReader e(File file, Charset charset, int i, Object obj) {
        if ((i & 1) != 0) {
            charset = tu1.b;
        }
        t08.checkNotNullParameter(file, "<this>");
        t08.checkNotNullParameter(charset, w9a.g);
        return new InputStreamReader(new FileInputStream(file), charset);
    }

    public static /* synthetic */ OutputStreamWriter f(File file, Charset charset, int i, Object obj) {
        if ((i & 1) != 0) {
            charset = tu1.b;
        }
        t08.checkNotNullParameter(file, "<this>");
        t08.checkNotNullParameter(charset, w9a.g);
        return new OutputStreamWriter(new FileOutputStream(file), charset);
    }

    public static final void forEachBlock(@dza File file, @dza wm6<? super byte[], ? super Integer, u1h> wm6Var) {
        t08.checkNotNullParameter(file, "<this>");
        t08.checkNotNullParameter(wm6Var, "action");
        forEachBlock(file, 4096, wm6Var);
    }

    public static final void forEachLine(@dza File file, @dza Charset charset, @dza gm6<? super String, u1h> gm6Var) {
        t08.checkNotNullParameter(file, "<this>");
        t08.checkNotNullParameter(charset, w9a.g);
        t08.checkNotNullParameter(gm6Var, "action");
        q6g.forEachLine(new BufferedReader(new InputStreamReader(new FileInputStream(file), charset)), gm6Var);
    }

    public static /* synthetic */ void forEachLine$default(File file, Charset charset, gm6 gm6Var, int i, Object obj) {
        if ((i & 1) != 0) {
            charset = tu1.b;
        }
        forEachLine(file, charset, gm6Var);
    }

    @bq7
    private static final FileInputStream inputStream(File file) {
        t08.checkNotNullParameter(file, "<this>");
        return new FileInputStream(file);
    }

    public static CharsetEncoder newReplaceEncoder(@dza Charset charset) {
        t08.checkNotNullParameter(charset, "<this>");
        CharsetEncoder charsetEncoderNewEncoder = charset.newEncoder();
        CodingErrorAction codingErrorAction = CodingErrorAction.REPLACE;
        return charsetEncoderNewEncoder.onMalformedInput(codingErrorAction).onUnmappableCharacter(codingErrorAction);
    }

    @bq7
    private static final FileOutputStream outputStream(File file) {
        t08.checkNotNullParameter(file, "<this>");
        return new FileOutputStream(file);
    }

    @bq7
    private static final PrintWriter printWriter(File file, Charset charset) {
        t08.checkNotNullParameter(file, "<this>");
        t08.checkNotNullParameter(charset, w9a.g);
        return new PrintWriter(new BufferedWriter(new OutputStreamWriter(new FileOutputStream(file), charset), 8192));
    }

    @dza
    public static byte[] readBytes(@dza File file) {
        t08.checkNotNullParameter(file, "<this>");
        FileInputStream fileInputStream = new FileInputStream(file);
        try {
            long length = file.length();
            if (length > 2147483647L) {
                throw new OutOfMemoryError("File " + file + " is too big (" + length + " bytes) to fit in memory.");
            }
            int i = (int) length;
            byte[] bArrCopyInto = new byte[i];
            int i2 = i;
            int i3 = 0;
            while (i2 > 0) {
                int i4 = fileInputStream.read(bArrCopyInto, i3, i2);
                if (i4 < 0) {
                    break;
                }
                i2 -= i4;
                i3 += i4;
            }
            if (i2 > 0) {
                bArrCopyInto = Arrays.copyOf(bArrCopyInto, i3);
                t08.checkNotNullExpressionValue(bArrCopyInto, "copyOf(...)");
            } else {
                int i5 = fileInputStream.read();
                if (i5 != -1) {
                    g75 g75Var = new g75(8193);
                    g75Var.write(i5);
                    ti1.copyTo$default(fileInputStream, g75Var, 0, 2, null);
                    int size = g75Var.size() + i;
                    if (size < 0) {
                        throw new OutOfMemoryError("File " + file + " is too big to fit in memory.");
                    }
                    byte[] buffer = g75Var.getBuffer();
                    byte[] bArrCopyOf = Arrays.copyOf(bArrCopyInto, size);
                    t08.checkNotNullExpressionValue(bArrCopyOf, "copyOf(...)");
                    bArrCopyInto = q70.copyInto(buffer, bArrCopyOf, i, 0, g75Var.size());
                }
            }
            g32.closeFinally(fileInputStream, null);
            return bArrCopyInto;
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                g32.closeFinally(fileInputStream, th);
                throw th2;
            }
        }
    }

    @dza
    public static final List<String> readLines(@dza File file, @dza Charset charset) {
        t08.checkNotNullParameter(file, "<this>");
        t08.checkNotNullParameter(charset, w9a.g);
        final ArrayList arrayList = new ArrayList();
        forEachLine(file, charset, new gm6() { // from class: jj5
            @Override // defpackage.gm6
            public final Object invoke(Object obj) {
                return kj5.readLines$lambda$9$FilesKt__FileReadWriteKt(arrayList, (String) obj);
            }
        });
        return arrayList;
    }

    public static /* synthetic */ List readLines$default(File file, Charset charset, int i, Object obj) {
        if ((i & 1) != 0) {
            charset = tu1.b;
        }
        return readLines(file, charset);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final u1h readLines$lambda$9$FilesKt__FileReadWriteKt(ArrayList arrayList, String str) {
        t08.checkNotNullParameter(str, "it");
        arrayList.add(str);
        return u1h.a;
    }

    @dza
    public static final String readText(@dza File file, @dza Charset charset) {
        t08.checkNotNullParameter(file, "<this>");
        t08.checkNotNullParameter(charset, w9a.g);
        InputStreamReader inputStreamReader = new InputStreamReader(new FileInputStream(file), charset);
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

    public static /* synthetic */ String readText$default(File file, Charset charset, int i, Object obj) {
        if ((i & 1) != 0) {
            charset = tu1.b;
        }
        return readText(file, charset);
    }

    @bq7
    private static final InputStreamReader reader(File file, Charset charset) {
        t08.checkNotNullParameter(file, "<this>");
        t08.checkNotNullParameter(charset, w9a.g);
        return new InputStreamReader(new FileInputStream(file), charset);
    }

    public static final <T> T useLines(@dza File file, @dza Charset charset, @dza gm6<? super yfe<String>, ? extends T> gm6Var) throws IOException {
        t08.checkNotNullParameter(file, "<this>");
        t08.checkNotNullParameter(charset, w9a.g);
        t08.checkNotNullParameter(gm6Var, "block");
        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(new FileInputStream(file), charset), 8192);
        try {
            T tInvoke = gm6Var.invoke(q6g.lineSequence(bufferedReader));
            wp7.finallyStart(1);
            if (bgc.apiVersionIsAtLeast(1, 1, 0)) {
                g32.closeFinally(bufferedReader, null);
            } else {
                bufferedReader.close();
            }
            wp7.finallyEnd(1);
            return tInvoke;
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                wp7.finallyStart(1);
                if (bgc.apiVersionIsAtLeast(1, 1, 0)) {
                    g32.closeFinally(bufferedReader, th);
                } else {
                    try {
                        bufferedReader.close();
                    } catch (Throwable unused) {
                    }
                }
                wp7.finallyEnd(1);
                throw th2;
            }
        }
    }

    public static /* synthetic */ Object useLines$default(File file, Charset charset, gm6 gm6Var, int i, Object obj) throws IOException {
        if ((i & 1) != 0) {
            charset = tu1.b;
        }
        t08.checkNotNullParameter(file, "<this>");
        t08.checkNotNullParameter(charset, w9a.g);
        t08.checkNotNullParameter(gm6Var, "block");
        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(new FileInputStream(file), charset), 8192);
        try {
            Object objInvoke = gm6Var.invoke(q6g.lineSequence(bufferedReader));
            wp7.finallyStart(1);
            if (bgc.apiVersionIsAtLeast(1, 1, 0)) {
                g32.closeFinally(bufferedReader, null);
            } else {
                bufferedReader.close();
            }
            wp7.finallyEnd(1);
            return objInvoke;
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                wp7.finallyStart(1);
                if (bgc.apiVersionIsAtLeast(1, 1, 0)) {
                    g32.closeFinally(bufferedReader, th);
                } else {
                    try {
                        bufferedReader.close();
                    } catch (Throwable unused) {
                    }
                }
                wp7.finallyEnd(1);
                throw th2;
            }
        }
    }

    public static void writeBytes(@dza File file, @dza byte[] bArr) {
        t08.checkNotNullParameter(file, "<this>");
        t08.checkNotNullParameter(bArr, "array");
        FileOutputStream fileOutputStream = new FileOutputStream(file);
        try {
            fileOutputStream.write(bArr);
            u1h u1hVar = u1h.a;
            g32.closeFinally(fileOutputStream, null);
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                g32.closeFinally(fileOutputStream, th);
                throw th2;
            }
        }
    }

    public static final void writeText(@dza File file, @dza String str, @dza Charset charset) {
        t08.checkNotNullParameter(file, "<this>");
        t08.checkNotNullParameter(str, "text");
        t08.checkNotNullParameter(charset, w9a.g);
        FileOutputStream fileOutputStream = new FileOutputStream(file);
        try {
            writeTextImpl(fileOutputStream, str, charset);
            u1h u1hVar = u1h.a;
            g32.closeFinally(fileOutputStream, null);
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                g32.closeFinally(fileOutputStream, th);
                throw th2;
            }
        }
    }

    public static /* synthetic */ void writeText$default(File file, String str, Charset charset, int i, Object obj) {
        if ((i & 2) != 0) {
            charset = tu1.b;
        }
        writeText(file, str, charset);
    }

    public static void writeTextImpl(@dza OutputStream outputStream, @dza String str, @dza Charset charset) throws IOException {
        t08.checkNotNullParameter(outputStream, "<this>");
        t08.checkNotNullParameter(str, "text");
        t08.checkNotNullParameter(charset, w9a.g);
        if (str.length() < 16384) {
            byte[] bytes = str.getBytes(charset);
            t08.checkNotNullExpressionValue(bytes, "getBytes(...)");
            outputStream.write(bytes);
            return;
        }
        CharsetEncoder charsetEncoderNewReplaceEncoder = newReplaceEncoder(charset);
        CharBuffer charBufferAllocate = CharBuffer.allocate(8192);
        t08.checkNotNull(charsetEncoderNewReplaceEncoder);
        ByteBuffer byteBufferByteBufferForEncoding = byteBufferForEncoding(8192, charsetEncoderNewReplaceEncoder);
        int i = 0;
        int i2 = 0;
        while (i < str.length()) {
            int iMin = Math.min(8192 - i2, str.length() - i);
            int i3 = i + iMin;
            char[] cArrArray = charBufferAllocate.array();
            t08.checkNotNullExpressionValue(cArrArray, "array(...)");
            str.getChars(i, i3, cArrArray, i2);
            charBufferAllocate.limit(iMin + i2);
            i2 = 1;
            if (!charsetEncoderNewReplaceEncoder.encode(charBufferAllocate, byteBufferByteBufferForEncoding, i3 == str.length()).isUnderflow()) {
                throw new IllegalStateException("Check failed.");
            }
            outputStream.write(byteBufferByteBufferForEncoding.array(), 0, byteBufferByteBufferForEncoding.position());
            if (charBufferAllocate.position() != charBufferAllocate.limit()) {
                charBufferAllocate.put(0, charBufferAllocate.get());
            } else {
                i2 = 0;
            }
            charBufferAllocate.clear();
            byteBufferByteBufferForEncoding.clear();
            i = i3;
        }
    }

    @bq7
    private static final OutputStreamWriter writer(File file, Charset charset) {
        t08.checkNotNullParameter(file, "<this>");
        t08.checkNotNullParameter(charset, w9a.g);
        return new OutputStreamWriter(new FileOutputStream(file), charset);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v2, types: [byte[], java.lang.Object] */
    public static final void forEachBlock(@dza File file, int i, @dza wm6<? super byte[], ? super Integer, u1h> wm6Var) {
        t08.checkNotNullParameter(file, "<this>");
        t08.checkNotNullParameter(wm6Var, "action");
        ?? r2 = new byte[y6d.coerceAtLeast(i, 512)];
        FileInputStream fileInputStream = new FileInputStream(file);
        while (true) {
            try {
                int i2 = fileInputStream.read(r2);
                if (i2 <= 0) {
                    u1h u1hVar = u1h.a;
                    g32.closeFinally(fileInputStream, null);
                    return;
                }
                wm6Var.invoke(r2, Integer.valueOf(i2));
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    g32.closeFinally(fileInputStream, th);
                    throw th2;
                }
            }
        }
    }
}
