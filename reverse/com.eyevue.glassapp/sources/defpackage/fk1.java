package defpackage;

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStream;

/* JADX INFO: loaded from: classes3.dex */
@f4h
public final class fk1 implements gg3 {
    public static final long k = 5242880;
    public static final int l = 20480;
    public static final long m = 2097152;
    public static final String n = "CacheDataSink";
    public final zj1 a;
    public final long b;
    public final int c;

    @l1b
    public qg3 d;
    public long e;

    @l1b
    public File f;

    @l1b
    public OutputStream g;
    public long h;
    public long i;
    public xqd j;

    public static final class a extends zj1.a {
        public a(IOException iOException) {
            super(iOException);
        }
    }

    public static final class b implements gg3.a {
        public zj1 a;
        public long b = 5242880;
        public int c = fk1.l;

        @Override // gg3.a
        public gg3 createDataSink() {
            return new fk1((zj1) r80.checkNotNull(this.a), this.b, this.c);
        }

        @vn1
        public b setBufferSize(int i) {
            this.c = i;
            return this;
        }

        @vn1
        public b setCache(zj1 zj1Var) {
            this.a = zj1Var;
            return this;
        }

        @vn1
        public b setFragmentSize(long j) {
            this.b = j;
            return this;
        }
    }

    public fk1(zj1 zj1Var, long j) {
        this(zj1Var, j, l);
    }

    private void closeCurrentOutputStream() throws IOException {
        OutputStream outputStream = this.g;
        if (outputStream == null) {
            return;
        }
        try {
            outputStream.flush();
            x8h.closeQuietly(this.g);
            this.g = null;
            File file = (File) x8h.castNonNull(this.f);
            this.f = null;
            this.a.commitFile(file, this.h);
        } catch (Throwable th) {
            x8h.closeQuietly(this.g);
            this.g = null;
            File file2 = (File) x8h.castNonNull(this.f);
            this.f = null;
            file2.delete();
            throw th;
        }
    }

    private void openNextOutputStream(qg3 qg3Var) throws IOException {
        long j = qg3Var.h;
        this.f = this.a.startFile((String) x8h.castNonNull(qg3Var.i), qg3Var.g + this.i, j != -1 ? Math.min(j - this.i, this.e) : -1L);
        FileOutputStream fileOutputStream = new FileOutputStream(this.f);
        if (this.c > 0) {
            xqd xqdVar = this.j;
            if (xqdVar == null) {
                this.j = new xqd(fileOutputStream, this.c);
            } else {
                xqdVar.reset(fileOutputStream);
            }
            this.g = this.j;
        } else {
            this.g = fileOutputStream;
        }
        this.h = 0L;
    }

    @Override // defpackage.gg3
    public void close() throws a {
        if (this.d == null) {
            return;
        }
        try {
            closeCurrentOutputStream();
        } catch (IOException e) {
            throw new a(e);
        }
    }

    @Override // defpackage.gg3
    public void open(qg3 qg3Var) throws a {
        r80.checkNotNull(qg3Var.i);
        if (qg3Var.h == -1 && qg3Var.isFlagSet(2)) {
            this.d = null;
            return;
        }
        this.d = qg3Var;
        this.e = qg3Var.isFlagSet(4) ? this.b : Long.MAX_VALUE;
        this.i = 0L;
        try {
            openNextOutputStream(qg3Var);
        } catch (IOException e) {
            throw new a(e);
        }
    }

    @Override // defpackage.gg3
    public void write(byte[] bArr, int i, int i2) throws a {
        qg3 qg3Var = this.d;
        if (qg3Var == null) {
            return;
        }
        int i3 = 0;
        while (i3 < i2) {
            try {
                if (this.h == this.e) {
                    closeCurrentOutputStream();
                    openNextOutputStream(qg3Var);
                }
                int iMin = (int) Math.min(i2 - i3, this.e - this.h);
                ((OutputStream) x8h.castNonNull(this.g)).write(bArr, i + i3, iMin);
                i3 += iMin;
                long j = iMin;
                this.h += j;
                this.i += j;
            } catch (IOException e) {
                throw new a(e);
            }
        }
    }

    public fk1(zj1 zj1Var, long j, int i) {
        r80.checkState(j > 0 || j == -1, "fragmentSize must be positive or C.LENGTH_UNSET.");
        if (j != -1 && j < 2097152) {
            q49.w(n, "fragmentSize is below the minimum recommended value of 2097152. This may cause poor cache performance.");
        }
        this.a = (zj1) r80.checkNotNull(zj1Var);
        this.b = j == -1 ? Long.MAX_VALUE : j;
        this.c = i;
    }
}
