package defpackage;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.Reader;
import java.io.StringReader;
import java.io.Writer;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;

/* JADX INFO: loaded from: classes5.dex */
@g17
@i48
@tp4
public abstract class du1 {

    public final class a extends qi1 {
        public final Charset a;

        public a(Charset charset) {
            this.a = (Charset) bqc.checkNotNull(charset);
        }

        @Override // defpackage.qi1
        public du1 asCharSource(Charset charset) {
            return charset.equals(this.a) ? du1.this : super.asCharSource(charset);
        }

        @Override // defpackage.qi1
        public InputStream openStream() throws IOException {
            return new d9d(du1.this.openStream(), this.a, 8192);
        }

        public String toString() {
            return du1.this.toString() + ".asByteSource(" + this.a + wja.d;
        }
    }

    public static class b extends du1 {
        public static final dcf b = dcf.onPattern("\r\n|\n|\r");
        public final CharSequence a;

        public class a extends d2<String> {
            public Iterator<String> c;

            public a() {
                this.c = b.b.split(b.this.a).iterator();
            }

            @Override // defpackage.d2
            @tv1
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public String computeNext() {
                if (this.c.hasNext()) {
                    String next = this.c.next();
                    if (this.c.hasNext() || !next.isEmpty()) {
                        return next;
                    }
                }
                return a();
            }
        }

        public b(CharSequence seq) {
            this.a = (CharSequence) bqc.checkNotNull(seq);
        }

        private Iterator<String> linesIterator() {
            return new a();
        }

        @Override // defpackage.du1
        public boolean isEmpty() {
            return this.a.length() == 0;
        }

        @Override // defpackage.du1
        public long length() {
            return this.a.length();
        }

        @Override // defpackage.du1
        public cqb<Long> lengthIfKnown() {
            return cqb.of(Long.valueOf(this.a.length()));
        }

        @Override // defpackage.du1
        public Reader openStream() {
            return new au1(this.a);
        }

        @Override // defpackage.du1
        public String read() {
            return this.a.toString();
        }

        @Override // defpackage.du1
        @tv1
        public String readFirstLine() {
            Iterator<String> itLinesIterator = linesIterator();
            if (itLinesIterator.hasNext()) {
                return itLinesIterator.next();
            }
            return null;
        }

        @Override // defpackage.du1
        public qk7<String> readLines() {
            return qk7.copyOf(linesIterator());
        }

        public String toString() {
            return "CharSource.wrap(" + e80.truncate(this.a, 30, "...") + wja.d;
        }

        @Override // defpackage.du1
        @qzb
        public <T> T readLines(nt8<T> processor) throws IOException {
            Iterator<String> itLinesIterator = linesIterator();
            while (itLinesIterator.hasNext() && processor.processLine(itLinesIterator.next())) {
            }
            return processor.getResult();
        }
    }

    public static final class c extends du1 {
        public final Iterable<? extends du1> a;

        public c(Iterable<? extends du1> sources) {
            this.a = (Iterable) bqc.checkNotNull(sources);
        }

        @Override // defpackage.du1
        public boolean isEmpty() throws IOException {
            Iterator<? extends du1> it = this.a.iterator();
            while (it.hasNext()) {
                if (!it.next().isEmpty()) {
                    return false;
                }
            }
            return true;
        }

        @Override // defpackage.du1
        public long length() throws IOException {
            Iterator<? extends du1> it = this.a.iterator();
            long length = 0;
            while (it.hasNext()) {
                length += it.next().length();
            }
            return length;
        }

        @Override // defpackage.du1
        public cqb<Long> lengthIfKnown() {
            Iterator<? extends du1> it = this.a.iterator();
            long jLongValue = 0;
            while (it.hasNext()) {
                cqb<Long> cqbVarLengthIfKnown = it.next().lengthIfKnown();
                if (!cqbVarLengthIfKnown.isPresent()) {
                    return cqb.absent();
                }
                jLongValue += cqbVarLengthIfKnown.get().longValue();
            }
            return cqb.of(Long.valueOf(jLongValue));
        }

        @Override // defpackage.du1
        public Reader openStream() throws IOException {
            return new oma(this.a.iterator());
        }

        public String toString() {
            return "CharSource.concat(" + this.a + wja.d;
        }
    }

    public static final class d extends e {
        public static final d c = new d();

        private d() {
            super("");
        }

        @Override // du1.b
        public String toString() {
            return "CharSource.empty()";
        }
    }

    public static du1 concat(Iterable<? extends du1> sources) {
        return new c(sources);
    }

    private long countBySkipping(Reader reader) throws IOException {
        long j = 0;
        while (true) {
            long jSkip = reader.skip(Long.MAX_VALUE);
            if (jSkip == 0) {
                return j;
            }
            j += jSkip;
        }
    }

    public static du1 empty() {
        return d.c;
    }

    public static du1 wrap(CharSequence charSequence) {
        return charSequence instanceof String ? new e((String) charSequence) : new b(charSequence);
    }

    public qi1 asByteSource(Charset charset) {
        return new a(charset);
    }

    @vn1
    public long copyTo(Appendable appendable) throws IOException {
        bqc.checkNotNull(appendable);
        q32 q32VarCreate = q32.create();
        try {
            long jCopy = fu1.copy((Reader) q32VarCreate.register(openStream()), appendable);
            q32VarCreate.close();
            return jCopy;
        } catch (Throwable th) {
            try {
                throw q32VarCreate.rethrow(th);
            } catch (Throwable th2) {
                q32VarCreate.close();
                throw th2;
            }
        }
    }

    public boolean isEmpty() throws IOException {
        cqb<Long> cqbVarLengthIfKnown = lengthIfKnown();
        if (cqbVarLengthIfKnown.isPresent()) {
            return cqbVarLengthIfKnown.get().longValue() == 0;
        }
        q32 q32VarCreate = q32.create();
        try {
            boolean z = ((Reader) q32VarCreate.register(openStream())).read() == -1;
            q32VarCreate.close();
            return z;
        } catch (Throwable th) {
            try {
                throw q32VarCreate.rethrow(th);
            } catch (Throwable th2) {
                q32VarCreate.close();
                throw th2;
            }
        }
    }

    public long length() throws IOException {
        cqb<Long> cqbVarLengthIfKnown = lengthIfKnown();
        if (cqbVarLengthIfKnown.isPresent()) {
            return cqbVarLengthIfKnown.get().longValue();
        }
        q32 q32VarCreate = q32.create();
        try {
            long jCountBySkipping = countBySkipping((Reader) q32VarCreate.register(openStream()));
            q32VarCreate.close();
            return jCountBySkipping;
        } catch (Throwable th) {
            try {
                throw q32VarCreate.rethrow(th);
            } catch (Throwable th2) {
                q32VarCreate.close();
                throw th2;
            }
        }
    }

    public cqb<Long> lengthIfKnown() {
        return cqb.absent();
    }

    public BufferedReader openBufferedStream() throws IOException {
        Reader readerOpenStream = openStream();
        return readerOpenStream instanceof BufferedReader ? (BufferedReader) readerOpenStream : new BufferedReader(readerOpenStream);
    }

    public abstract Reader openStream() throws IOException;

    public String read() throws IOException {
        q32 q32VarCreate = q32.create();
        try {
            String string = fu1.toString((Reader) q32VarCreate.register(openStream()));
            q32VarCreate.close();
            return string;
        } catch (Throwable th) {
            try {
                throw q32VarCreate.rethrow(th);
            } catch (Throwable th2) {
                q32VarCreate.close();
                throw th2;
            }
        }
    }

    @tv1
    public String readFirstLine() throws IOException {
        q32 q32VarCreate = q32.create();
        try {
            String line = ((BufferedReader) q32VarCreate.register(openBufferedStream())).readLine();
            q32VarCreate.close();
            return line;
        } catch (Throwable th) {
            try {
                throw q32VarCreate.rethrow(th);
            } catch (Throwable th2) {
                q32VarCreate.close();
                throw th2;
            }
        }
    }

    public qk7<String> readLines() throws IOException {
        q32 q32VarCreate = q32.create();
        try {
            BufferedReader bufferedReader = (BufferedReader) q32VarCreate.register(openBufferedStream());
            ArrayList arrayListNewArrayList = dy8.newArrayList();
            while (true) {
                String line = bufferedReader.readLine();
                if (line == null) {
                    qk7<String> qk7VarCopyOf = qk7.copyOf((Collection) arrayListNewArrayList);
                    q32VarCreate.close();
                    return qk7VarCopyOf;
                }
                arrayListNewArrayList.add(line);
            }
        } catch (Throwable th) {
            try {
                throw q32VarCreate.rethrow(th);
            } catch (Throwable th2) {
                q32VarCreate.close();
                throw th2;
            }
        }
    }

    public static class e extends b {
        public e(String seq) {
            super(seq);
        }

        @Override // defpackage.du1
        public long copyTo(Appendable appendable) throws IOException {
            appendable.append(this.a);
            return this.a.length();
        }

        @Override // du1.b, defpackage.du1
        public Reader openStream() {
            return new StringReader((String) this.a);
        }

        @Override // defpackage.du1
        public long copyTo(cu1 sink) throws IOException {
            bqc.checkNotNull(sink);
            q32 q32VarCreate = q32.create();
            try {
                ((Writer) q32VarCreate.register(sink.openStream())).write((String) this.a);
                long length = this.a.length();
                q32VarCreate.close();
                return length;
            } catch (Throwable th) {
                try {
                    throw q32VarCreate.rethrow(th);
                } catch (Throwable th2) {
                    q32VarCreate.close();
                    throw th2;
                }
            }
        }
    }

    public static du1 concat(Iterator<? extends du1> sources) {
        return concat(qk7.copyOf(sources));
    }

    public static du1 concat(du1... sources) {
        return concat(qk7.copyOf(sources));
    }

    @vn1
    public long copyTo(cu1 sink) throws IOException {
        bqc.checkNotNull(sink);
        q32 q32VarCreate = q32.create();
        try {
            long jCopy = fu1.copy((Reader) q32VarCreate.register(openStream()), (Writer) q32VarCreate.register(sink.openStream()));
            q32VarCreate.close();
            return jCopy;
        } catch (Throwable th) {
            try {
                throw q32VarCreate.rethrow(th);
            } catch (Throwable th2) {
                q32VarCreate.close();
                throw th2;
            }
        }
    }

    @vn1
    @qzb
    public <T> T readLines(nt8<T> nt8Var) throws IOException {
        bqc.checkNotNull(nt8Var);
        q32 q32VarCreate = q32.create();
        try {
            T t = (T) fu1.readLines((Reader) q32VarCreate.register(openStream()), nt8Var);
            q32VarCreate.close();
            return t;
        } catch (Throwable th) {
            try {
                throw q32VarCreate.rethrow(th);
            } catch (Throwable th2) {
                q32VarCreate.close();
                throw th2;
            }
        }
    }
}
