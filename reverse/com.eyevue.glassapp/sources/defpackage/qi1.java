package defpackage;

import java.io.BufferedInputStream;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.io.Reader;
import java.nio.charset.Charset;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;

/* JADX INFO: loaded from: classes5.dex */
@g17
@i48
@tp4
public abstract class qi1 {

    public class a extends du1 {
        public final Charset a;

        public a(Charset charset) {
            this.a = (Charset) bqc.checkNotNull(charset);
        }

        @Override // defpackage.du1
        public qi1 asByteSource(Charset charset) {
            return charset.equals(this.a) ? qi1.this : super.asByteSource(charset);
        }

        @Override // defpackage.du1
        public Reader openStream() throws IOException {
            return new InputStreamReader(qi1.this.openStream(), this.a);
        }

        @Override // defpackage.du1
        public String read() throws IOException {
            return new String(qi1.this.read(), this.a);
        }

        public String toString() {
            return qi1.this.toString() + ".asCharSource(" + this.a + wja.d;
        }
    }

    public static class b extends qi1 {
        public final byte[] a;
        public final int b;
        public final int c;

        public b(byte[] bytes) {
            this(bytes, 0, bytes.length);
        }

        @Override // defpackage.qi1
        public long copyTo(OutputStream output) throws IOException {
            output.write(this.a, this.b, this.c);
            return this.c;
        }

        @Override // defpackage.qi1
        public b57 hash(d57 hashFunction) throws IOException {
            return hashFunction.hashBytes(this.a, this.b, this.c);
        }

        @Override // defpackage.qi1
        public boolean isEmpty() {
            return this.c == 0;
        }

        @Override // defpackage.qi1
        public InputStream openBufferedStream() {
            return openStream();
        }

        @Override // defpackage.qi1
        public InputStream openStream() {
            return new ByteArrayInputStream(this.a, this.b, this.c);
        }

        @Override // defpackage.qi1
        public byte[] read() {
            byte[] bArr = this.a;
            int i = this.b;
            return Arrays.copyOfRange(bArr, i, this.c + i);
        }

        @Override // defpackage.qi1
        public long size() {
            return this.c;
        }

        @Override // defpackage.qi1
        public cqb<Long> sizeIfKnown() {
            return cqb.of(Long.valueOf(this.c));
        }

        @Override // defpackage.qi1
        public qi1 slice(long offset, long length) {
            bqc.checkArgument(offset >= 0, "offset (%s) may not be negative", offset);
            bqc.checkArgument(length >= 0, "length (%s) may not be negative", length);
            long jMin = Math.min(offset, this.c);
            return new b(this.a, this.b + ((int) jMin), (int) Math.min(length, ((long) this.c) - jMin));
        }

        public String toString() {
            return "ByteSource.wrap(" + e80.truncate(dp0.base16().encode(this.a, this.b, this.c), 30, "...") + wja.d;
        }

        public b(byte[] bytes, int offset, int length) {
            this.a = bytes;
            this.b = offset;
            this.c = length;
        }

        @Override // defpackage.qi1
        @qzb
        public <T> T read(ni1<T> processor) throws IOException {
            processor.processBytes(this.a, this.b, this.c);
            return processor.getResult();
        }
    }

    public static final class c extends qi1 {
        public final Iterable<? extends qi1> a;

        public c(Iterable<? extends qi1> sources) {
            this.a = (Iterable) bqc.checkNotNull(sources);
        }

        @Override // defpackage.qi1
        public boolean isEmpty() throws IOException {
            Iterator<? extends qi1> it = this.a.iterator();
            while (it.hasNext()) {
                if (!it.next().isEmpty()) {
                    return false;
                }
            }
            return true;
        }

        @Override // defpackage.qi1
        public InputStream openStream() throws IOException {
            return new vla(this.a.iterator());
        }

        @Override // defpackage.qi1
        public long size() throws IOException {
            Iterator<? extends qi1> it = this.a.iterator();
            long size = 0;
            while (it.hasNext()) {
                size += it.next().size();
                if (size < 0) {
                    return Long.MAX_VALUE;
                }
            }
            return size;
        }

        @Override // defpackage.qi1
        public cqb<Long> sizeIfKnown() {
            Iterable<? extends qi1> iterable = this.a;
            if (!(iterable instanceof Collection)) {
                return cqb.absent();
            }
            Iterator<? extends qi1> it = iterable.iterator();
            long jLongValue = 0;
            while (it.hasNext()) {
                cqb<Long> cqbVarSizeIfKnown = it.next().sizeIfKnown();
                if (!cqbVarSizeIfKnown.isPresent()) {
                    return cqb.absent();
                }
                jLongValue += cqbVarSizeIfKnown.get().longValue();
                if (jLongValue < 0) {
                    return cqb.of(Long.MAX_VALUE);
                }
            }
            return cqb.of(Long.valueOf(jLongValue));
        }

        public String toString() {
            return "ByteSource.concat(" + this.a + wja.d;
        }
    }

    public static final class d extends b {
        public static final d d = new d();

        public d() {
            super(new byte[0]);
        }

        @Override // defpackage.qi1
        public du1 asCharSource(Charset charset) {
            bqc.checkNotNull(charset);
            return du1.empty();
        }

        @Override // qi1.b, defpackage.qi1
        public byte[] read() {
            return this.a;
        }

        @Override // qi1.b
        public String toString() {
            return "ByteSource.empty()";
        }
    }

    public final class e extends qi1 {
        public final long a;
        public final long b;

        public e(long offset, long length) {
            bqc.checkArgument(offset >= 0, "offset (%s) may not be negative", offset);
            bqc.checkArgument(length >= 0, "length (%s) may not be negative", length);
            this.a = offset;
            this.b = length;
        }

        private InputStream sliceStream(InputStream in) throws IOException {
            long j = this.a;
            if (j > 0) {
                try {
                    if (si1.b(in, j) < this.a) {
                        in.close();
                        return new ByteArrayInputStream(new byte[0]);
                    }
                } catch (Throwable th) {
                    q32 q32VarCreate = q32.create();
                    q32VarCreate.register(in);
                    try {
                        throw q32VarCreate.rethrow(th);
                    } catch (Throwable th2) {
                        q32VarCreate.close();
                        throw th2;
                    }
                }
            }
            return si1.limit(in, this.b);
        }

        @Override // defpackage.qi1
        public boolean isEmpty() throws IOException {
            return this.b == 0 || super.isEmpty();
        }

        @Override // defpackage.qi1
        public InputStream openBufferedStream() throws IOException {
            return sliceStream(qi1.this.openBufferedStream());
        }

        @Override // defpackage.qi1
        public InputStream openStream() throws IOException {
            return sliceStream(qi1.this.openStream());
        }

        @Override // defpackage.qi1
        public cqb<Long> sizeIfKnown() {
            cqb<Long> cqbVarSizeIfKnown = qi1.this.sizeIfKnown();
            if (!cqbVarSizeIfKnown.isPresent()) {
                return cqb.absent();
            }
            long jLongValue = cqbVarSizeIfKnown.get().longValue();
            return cqb.of(Long.valueOf(Math.min(this.b, jLongValue - Math.min(this.a, jLongValue))));
        }

        @Override // defpackage.qi1
        public qi1 slice(long offset, long length) {
            bqc.checkArgument(offset >= 0, "offset (%s) may not be negative", offset);
            bqc.checkArgument(length >= 0, "length (%s) may not be negative", length);
            long j = this.b - offset;
            return j <= 0 ? qi1.empty() : qi1.this.slice(this.a + offset, Math.min(length, j));
        }

        public String toString() {
            return qi1.this.toString() + ".slice(" + this.a + ", " + this.b + wja.d;
        }
    }

    public static qi1 concat(Iterable<? extends qi1> sources) {
        return new c(sources);
    }

    private long countBySkipping(InputStream in) throws IOException {
        long j = 0;
        while (true) {
            long jB = si1.b(in, 2147483647L);
            if (jB <= 0) {
                return j;
            }
            j += jB;
        }
    }

    public static qi1 empty() {
        return d.d;
    }

    public static qi1 wrap(byte[] b2) {
        return new b(b2);
    }

    public du1 asCharSource(Charset charset) {
        return new a(charset);
    }

    public boolean contentEquals(qi1 other) throws IOException {
        int i;
        bqc.checkNotNull(other);
        byte[] bArrA = si1.a();
        byte[] bArrA2 = si1.a();
        q32 q32VarCreate = q32.create();
        try {
            InputStream inputStream = (InputStream) q32VarCreate.register(openStream());
            InputStream inputStream2 = (InputStream) q32VarCreate.register(other.openStream());
            do {
                i = si1.read(inputStream, bArrA, 0, bArrA.length);
                if (i == si1.read(inputStream2, bArrA2, 0, bArrA2.length) && Arrays.equals(bArrA, bArrA2)) {
                }
                q32VarCreate.close();
                return false;
            } while (i == bArrA.length);
            q32VarCreate.close();
            return true;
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
    public long copyTo(OutputStream output) throws IOException {
        bqc.checkNotNull(output);
        q32 q32VarCreate = q32.create();
        try {
            long jCopy = si1.copy((InputStream) q32VarCreate.register(openStream()), output);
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

    public b57 hash(d57 hashFunction) throws IOException {
        o57 o57VarNewHasher = hashFunction.newHasher();
        copyTo(ko6.asOutputStream(o57VarNewHasher));
        return o57VarNewHasher.hash();
    }

    public boolean isEmpty() throws IOException {
        cqb<Long> cqbVarSizeIfKnown = sizeIfKnown();
        if (cqbVarSizeIfKnown.isPresent()) {
            return cqbVarSizeIfKnown.get().longValue() == 0;
        }
        q32 q32VarCreate = q32.create();
        try {
            boolean z = ((InputStream) q32VarCreate.register(openStream())).read() == -1;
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

    public InputStream openBufferedStream() throws IOException {
        InputStream inputStreamOpenStream = openStream();
        return inputStreamOpenStream instanceof BufferedInputStream ? (BufferedInputStream) inputStreamOpenStream : new BufferedInputStream(inputStreamOpenStream);
    }

    public abstract InputStream openStream() throws IOException;

    public byte[] read() throws IOException {
        q32 q32VarCreate = q32.create();
        try {
            InputStream inputStream = (InputStream) q32VarCreate.register(openStream());
            cqb<Long> cqbVarSizeIfKnown = sizeIfKnown();
            byte[] bArrC = cqbVarSizeIfKnown.isPresent() ? si1.c(inputStream, cqbVarSizeIfKnown.get().longValue()) : si1.toByteArray(inputStream);
            q32VarCreate.close();
            return bArrC;
        } catch (Throwable th) {
            try {
                throw q32VarCreate.rethrow(th);
            } catch (Throwable th2) {
                q32VarCreate.close();
                throw th2;
            }
        }
    }

    public long size() throws IOException {
        cqb<Long> cqbVarSizeIfKnown = sizeIfKnown();
        if (cqbVarSizeIfKnown.isPresent()) {
            return cqbVarSizeIfKnown.get().longValue();
        }
        q32 q32VarCreate = q32.create();
        try {
            long jCountBySkipping = countBySkipping((InputStream) q32VarCreate.register(openStream()));
            q32VarCreate.close();
            return jCountBySkipping;
        } catch (IOException unused) {
            q32VarCreate.close();
            q32 q32VarCreate2 = q32.create();
            try {
                long jExhaust = si1.exhaust((InputStream) q32VarCreate2.register(openStream()));
                q32VarCreate2.close();
                return jExhaust;
            } catch (Throwable th) {
                try {
                    throw q32VarCreate2.rethrow(th);
                } catch (Throwable th2) {
                    q32VarCreate2.close();
                    throw th2;
                }
            }
        } catch (Throwable th3) {
            q32VarCreate.close();
            throw th3;
        }
    }

    public cqb<Long> sizeIfKnown() {
        return cqb.absent();
    }

    public qi1 slice(long offset, long length) {
        return new e(offset, length);
    }

    public static qi1 concat(Iterator<? extends qi1> sources) {
        return concat(qk7.copyOf(sources));
    }

    public static qi1 concat(qi1... sources) {
        return concat(qk7.copyOf(sources));
    }

    @vn1
    public long copyTo(pi1 sink) throws IOException {
        bqc.checkNotNull(sink);
        q32 q32VarCreate = q32.create();
        try {
            long jCopy = si1.copy((InputStream) q32VarCreate.register(openStream()), (OutputStream) q32VarCreate.register(sink.openStream()));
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
    public <T> T read(ni1<T> ni1Var) throws IOException {
        bqc.checkNotNull(ni1Var);
        q32 q32VarCreate = q32.create();
        try {
            T t = (T) si1.readBytes((InputStream) q32VarCreate.register(openStream()), ni1Var);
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
