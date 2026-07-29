package defpackage;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.io.InputStream;
import java.io.Reader;
import java.io.StringReader;
import java.io.StringWriter;
import java.io.Writer;
import java.net.URL;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes7.dex */
@p9f({"SMAP\nReadWrite.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ReadWrite.kt\nkotlin/io/TextStreamsKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Sequences.kt\nkotlin/sequences/SequencesKt___SequencesKt\n*L\n1#1,157:1\n57#1:158\n1#2:159\n1#2:162\n1317#3,2:160\n*S KotlinDebug\n*F\n+ 1 ReadWrite.kt\nkotlin/io/TextStreamsKt\n*L\n35#1:158\n35#1:159\n35#1:160,2\n*E\n"})
@fb8(name = "TextStreamsKt")
public final class q6g {
    public static /* synthetic */ BufferedReader b(Reader reader, int i, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = 8192;
        }
        t08.checkNotNullParameter(reader, "<this>");
        return reader instanceof BufferedReader ? (BufferedReader) reader : new BufferedReader(reader, i);
    }

    @bq7
    private static final BufferedReader buffered(Reader reader, int i) {
        t08.checkNotNullParameter(reader, "<this>");
        return reader instanceof BufferedReader ? (BufferedReader) reader : new BufferedReader(reader, i);
    }

    public static /* synthetic */ BufferedWriter c(Writer writer, int i, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = 8192;
        }
        t08.checkNotNullParameter(writer, "<this>");
        return writer instanceof BufferedWriter ? (BufferedWriter) writer : new BufferedWriter(writer, i);
    }

    public static final long copyTo(@dza Reader reader, @dza Writer writer, int i) throws IOException {
        t08.checkNotNullParameter(reader, "<this>");
        t08.checkNotNullParameter(writer, "out");
        char[] cArr = new char[i];
        int i2 = reader.read(cArr);
        long j = 0;
        while (i2 >= 0) {
            writer.write(cArr, 0, i2);
            j += (long) i2;
            i2 = reader.read(cArr);
        }
        return j;
    }

    public static /* synthetic */ long copyTo$default(Reader reader, Writer writer, int i, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            i = 8192;
        }
        return copyTo(reader, writer, i);
    }

    public static /* synthetic */ String d(URL url, Charset charset, int i, Object obj) {
        if ((i & 1) != 0) {
            charset = tu1.b;
        }
        t08.checkNotNullParameter(url, "<this>");
        t08.checkNotNullParameter(charset, w9a.g);
        return new String(readBytes(url), charset);
    }

    public static final void forEachLine(@dza Reader reader, @dza gm6<? super String, u1h> gm6Var) {
        t08.checkNotNullParameter(reader, "<this>");
        t08.checkNotNullParameter(gm6Var, "action");
        BufferedReader bufferedReader = reader instanceof BufferedReader ? (BufferedReader) reader : new BufferedReader(reader, 8192);
        try {
            Iterator<String> it = lineSequence(bufferedReader).iterator();
            while (it.hasNext()) {
                gm6Var.invoke(it.next());
            }
            u1h u1hVar = u1h.a;
            g32.closeFinally(bufferedReader, null);
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                g32.closeFinally(bufferedReader, th);
                throw th2;
            }
        }
    }

    @dza
    public static final yfe<String> lineSequence(@dza BufferedReader bufferedReader) {
        t08.checkNotNullParameter(bufferedReader, "<this>");
        return kge.constrainOnce(new bu8(bufferedReader));
    }

    @dza
    public static final byte[] readBytes(@dza URL url) throws IOException {
        t08.checkNotNullParameter(url, "<this>");
        InputStream inputStreamOpenStream = url.openStream();
        try {
            t08.checkNotNull(inputStreamOpenStream);
            byte[] bytes = ti1.readBytes(inputStreamOpenStream);
            g32.closeFinally(inputStreamOpenStream, null);
            return bytes;
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                g32.closeFinally(inputStreamOpenStream, th);
                throw th2;
            }
        }
    }

    @dza
    public static final List<String> readLines(@dza Reader reader) {
        t08.checkNotNullParameter(reader, "<this>");
        final ArrayList arrayList = new ArrayList();
        forEachLine(reader, new gm6() { // from class: p6g
            @Override // defpackage.gm6
            public final Object invoke(Object obj) {
                return q6g.readLines$lambda$1(arrayList, (String) obj);
            }
        });
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final u1h readLines$lambda$1(ArrayList arrayList, String str) {
        t08.checkNotNullParameter(str, "it");
        arrayList.add(str);
        return u1h.a;
    }

    @dza
    public static final String readText(@dza Reader reader) {
        t08.checkNotNullParameter(reader, "<this>");
        StringWriter stringWriter = new StringWriter();
        copyTo$default(reader, stringWriter, 0, 2, null);
        String string = stringWriter.toString();
        t08.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    @bq7
    private static final StringReader reader(String str) {
        t08.checkNotNullParameter(str, "<this>");
        return new StringReader(str);
    }

    public static final <T> T useLines(@dza Reader reader, @dza gm6<? super yfe<String>, ? extends T> gm6Var) throws IOException {
        t08.checkNotNullParameter(reader, "<this>");
        t08.checkNotNullParameter(gm6Var, "block");
        BufferedReader bufferedReader = reader instanceof BufferedReader ? (BufferedReader) reader : new BufferedReader(reader, 8192);
        try {
            T tInvoke = gm6Var.invoke(lineSequence(bufferedReader));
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

    @bq7
    private static final BufferedWriter buffered(Writer writer, int i) {
        t08.checkNotNullParameter(writer, "<this>");
        return writer instanceof BufferedWriter ? (BufferedWriter) writer : new BufferedWriter(writer, i);
    }

    @bq7
    private static final String readText(URL url, Charset charset) {
        t08.checkNotNullParameter(url, "<this>");
        t08.checkNotNullParameter(charset, w9a.g);
        return new String(readBytes(url), charset);
    }
}
