package defpackage;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.Objects;

/* JADX INFO: loaded from: classes5.dex */
@sy0
@tp4
@g17
@i48
public final class lh5 extends OutputStream {
    public final int a;
    public final boolean b;
    public final qi1 c;

    @h07("this")
    public OutputStream d;

    @tv1
    @h07("this")
    public c e;

    @tv1
    @h07("this")
    public File f;

    public class a extends qi1 {
        public a() {
        }

        public void finalize() {
            try {
                lh5.this.reset();
            } catch (Throwable th) {
                th.printStackTrace(System.err);
            }
        }

        @Override // defpackage.qi1
        public InputStream openStream() throws IOException {
            return lh5.this.openInputStream();
        }
    }

    public class b extends qi1 {
        public b() {
        }

        @Override // defpackage.qi1
        public InputStream openStream() throws IOException {
            return lh5.this.openInputStream();
        }
    }

    public static class c extends ByteArrayOutputStream {
        private c() {
        }

        public byte[] a() {
            return ((ByteArrayOutputStream) this).buf;
        }

        public int getCount() {
            return ((ByteArrayOutputStream) this).count;
        }

        public /* synthetic */ c(a aVar) {
            this();
        }
    }

    public lh5(int fileThreshold) {
        this(fileThreshold, false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized InputStream openInputStream() throws IOException {
        if (this.f != null) {
            return new FileInputStream(this.f);
        }
        Objects.requireNonNull(this.e);
        return new ByteArrayInputStream(this.e.a(), 0, this.e.getCount());
    }

    @h07("this")
    private void update(int len) throws IOException {
        c cVar = this.e;
        if (cVar == null || cVar.getCount() + len <= this.a) {
            return;
        }
        File fileB = azf.a.b("FileBackedOutputStream");
        if (this.b) {
            fileB.deleteOnExit();
        }
        try {
            FileOutputStream fileOutputStream = new FileOutputStream(fileB);
            fileOutputStream.write(this.e.a(), 0, this.e.getCount());
            fileOutputStream.flush();
            this.d = fileOutputStream;
            this.f = fileB;
            this.e = null;
        } catch (IOException e) {
            fileB.delete();
            throw e;
        }
    }

    public qi1 asByteSource() {
        return this.c;
    }

    @tv1
    @nkh
    public synchronized File b() {
        return this.f;
    }

    @Override // java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
    public synchronized void close() throws IOException {
        this.d.close();
    }

    @Override // java.io.OutputStream, java.io.Flushable
    public synchronized void flush() throws IOException {
        this.d.flush();
    }

    public synchronized void reset() throws IOException {
        a aVar = null;
        try {
            try {
                close();
                c cVar = this.e;
                if (cVar == null) {
                    this.e = new c(aVar);
                } else {
                    cVar.reset();
                }
                this.d = this.e;
                File file = this.f;
                if (file != null) {
                    this.f = null;
                    if (!file.delete()) {
                        throw new IOException("Could not delete: " + file);
                    }
                }
            } catch (Throwable th) {
                if (this.e == null) {
                    this.e = new c(aVar);
                } else {
                    this.e.reset();
                }
                this.d = this.e;
                File file2 = this.f;
                if (file2 != null) {
                    this.f = null;
                    if (!file2.delete()) {
                        throw new IOException("Could not delete: " + file2);
                    }
                }
                throw th;
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    @Override // java.io.OutputStream
    public synchronized void write(int b2) throws IOException {
        update(1);
        this.d.write(b2);
    }

    public lh5(int fileThreshold, boolean resetOnFinalize) {
        bqc.checkArgument(fileThreshold >= 0, "fileThreshold must be non-negative, but was %s", fileThreshold);
        this.a = fileThreshold;
        this.b = resetOnFinalize;
        c cVar = new c(null);
        this.e = cVar;
        this.d = cVar;
        if (resetOnFinalize) {
            this.c = new a();
        } else {
            this.c = new b();
        }
    }

    @Override // java.io.OutputStream
    public synchronized void write(byte[] b2) throws IOException {
        write(b2, 0, b2.length);
    }

    @Override // java.io.OutputStream
    public synchronized void write(byte[] b2, int off, int len) throws IOException {
        update(len);
        this.d.write(b2, off, len);
    }
}
