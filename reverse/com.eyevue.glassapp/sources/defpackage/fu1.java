package defpackage;

import java.io.EOFException;
import java.io.IOException;
import java.io.Reader;
import java.io.Writer;
import java.nio.CharBuffer;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
@g17
@i48
@tp4
public final class fu1 {
    public static final int a = 2048;

    public static final class a extends Writer {
        public static final a a = new a();

        private a() {
        }

        @Override // java.io.Writer, java.io.Closeable, java.lang.AutoCloseable
        public void close() {
        }

        @Override // java.io.Writer, java.io.Flushable
        public void flush() {
        }

        public String toString() {
            return "CharStreams.nullWriter()";
        }

        @Override // java.io.Writer
        public void write(int c) {
        }

        @Override // java.io.Writer
        public void write(char[] cbuf) {
            bqc.checkNotNull(cbuf);
        }

        @Override // java.io.Writer
        public void write(char[] cbuf, int off, int len) {
            bqc.checkPositionIndexes(off, len + off, cbuf.length);
        }

        @Override // java.io.Writer, java.lang.Appendable
        public Writer append(@tv1 CharSequence csq) {
            return this;
        }

        @Override // java.io.Writer
        public void write(String str) {
            bqc.checkNotNull(str);
        }

        @Override // java.io.Writer, java.lang.Appendable
        public Writer append(@tv1 CharSequence csq, int start, int end) {
            bqc.checkPositionIndexes(start, end, csq == null ? 4 : csq.length());
            return this;
        }

        @Override // java.io.Writer
        public void write(String str, int off, int len) {
            bqc.checkPositionIndexes(off, len + off, str.length());
        }

        @Override // java.io.Writer, java.lang.Appendable
        public Writer append(char c) {
            return this;
        }
    }

    private fu1() {
    }

    @vn1
    public static long a(Reader from, StringBuilder to) throws IOException {
        bqc.checkNotNull(from);
        bqc.checkNotNull(to);
        char[] cArr = new char[2048];
        long j = 0;
        while (true) {
            int i = from.read(cArr);
            if (i == -1) {
                return j;
            }
            to.append(cArr, 0, i);
            j += (long) i;
        }
    }

    public static Writer asWriter(Appendable target) {
        return target instanceof Writer ? (Writer) target : new f40(target);
    }

    @vn1
    public static long b(Reader from, Writer to) throws IOException {
        bqc.checkNotNull(from);
        bqc.checkNotNull(to);
        char[] cArr = new char[2048];
        long j = 0;
        while (true) {
            int i = from.read(cArr);
            if (i == -1) {
                return j;
            }
            to.write(cArr, 0, i);
            j += (long) i;
        }
    }

    public static CharBuffer c() {
        return CharBuffer.allocate(2048);
    }

    @vn1
    public static long copy(Readable from, Appendable to) throws IOException {
        if (from instanceof Reader) {
            return to instanceof StringBuilder ? a((Reader) from, (StringBuilder) to) : b((Reader) from, asWriter(to));
        }
        bqc.checkNotNull(from);
        bqc.checkNotNull(to);
        CharBuffer charBufferC = c();
        long jRemaining = 0;
        while (from.read(charBufferC) != -1) {
            u58.b(charBufferC);
            to.append(charBufferC);
            jRemaining += (long) charBufferC.remaining();
            u58.a(charBufferC);
        }
        return jRemaining;
    }

    @vn1
    public static long exhaust(Readable readable) throws IOException {
        CharBuffer charBufferC = c();
        long j = 0;
        while (true) {
            long j2 = readable.read(charBufferC);
            if (j2 == -1) {
                return j;
            }
            j += j2;
            u58.a(charBufferC);
        }
    }

    public static Writer nullWriter() {
        return a.a;
    }

    public static List<String> readLines(Readable r) throws IOException {
        ArrayList arrayList = new ArrayList();
        ot8 ot8Var = new ot8(r);
        while (true) {
            String line = ot8Var.readLine();
            if (line == null) {
                return arrayList;
            }
            arrayList.add(line);
        }
    }

    public static void skipFully(Reader reader, long n) throws IOException {
        bqc.checkNotNull(reader);
        while (n > 0) {
            long jSkip = reader.skip(n);
            if (jSkip == 0) {
                throw new EOFException();
            }
            n -= jSkip;
        }
    }

    public static String toString(Readable r) throws IOException {
        return toStringBuilder(r).toString();
    }

    private static StringBuilder toStringBuilder(Readable r) throws IOException {
        StringBuilder sb = new StringBuilder();
        if (r instanceof Reader) {
            a((Reader) r, sb);
        } else {
            copy(r, sb);
        }
        return sb;
    }

    @vn1
    @qzb
    public static <T> T readLines(Readable readable, nt8<T> processor) throws IOException {
        String line;
        bqc.checkNotNull(readable);
        bqc.checkNotNull(processor);
        ot8 ot8Var = new ot8(readable);
        do {
            line = ot8Var.readLine();
            if (line == null) {
                break;
            }
        } while (processor.processLine(line));
        return processor.getResult();
    }
}
