package defpackage;

import android.net.Uri;
import android.system.ErrnoException;
import android.system.OsConstants;
import android.text.TextUtils;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.RandomAccessFile;

/* JADX INFO: loaded from: classes3.dex */
@f4h
public final class qh5 extends yo0 {

    @l1b
    public RandomAccessFile f;

    @l1b
    public Uri g;
    public long h;
    public boolean i;

    public static final class a implements hg3.a {

        @l1b
        public zmg a;

        @vn1
        public a setListener(@l1b zmg zmgVar) {
            this.a = zmgVar;
            return this;
        }

        @Override // hg3.a
        public qh5 createDataSource() {
            qh5 qh5Var = new qh5();
            zmg zmgVar = this.a;
            if (zmgVar != null) {
                qh5Var.addTransferListener(zmgVar);
            }
            return qh5Var;
        }
    }

    public static class b extends ng3 {
        @Deprecated
        public b(Exception exc) {
            super(exc, 2000);
        }

        @Deprecated
        public b(String str, IOException iOException) {
            super(str, iOException, 2000);
        }

        public b(Throwable th, int i) {
            super(th, i);
        }

        public b(@l1b String str, @l1b Throwable th, int i) {
            super(str, th, i);
        }
    }

    public qh5() {
        super(false);
    }

    private static RandomAccessFile openLocalFile(Uri uri) throws b {
        int i = hhc.r1;
        try {
            return new RandomAccessFile((String) r80.checkNotNull(uri.getPath()), "r");
        } catch (FileNotFoundException e) {
            if (!TextUtils.isEmpty(uri.getQuery()) || !TextUtils.isEmpty(uri.getFragment())) {
                throw new b(String.format("uri has query and/or fragment, which are not supported. Did you call Uri.parse() on a string containing '?' or '#'? Use Uri.fromFile(new File(path)) to avoid this. path=%s,query=%s,fragment=%s", uri.getPath(), uri.getQuery(), uri.getFragment()), e, 1004);
            }
            if (!(e.getCause() instanceof ErrnoException) || ((ErrnoException) e.getCause()).errno != OsConstants.EACCES) {
                i = hhc.q1;
            }
            throw new b(e, i);
        } catch (SecurityException e2) {
            throw new b(e2, hhc.r1);
        } catch (RuntimeException e3) {
            throw new b(e3, 2000);
        }
    }

    @Override // defpackage.hg3, defpackage.ka7
    public void close() throws b {
        this.g = null;
        try {
            try {
                RandomAccessFile randomAccessFile = this.f;
                if (randomAccessFile != null) {
                    randomAccessFile.close();
                }
                this.f = null;
                if (this.i) {
                    this.i = false;
                    c();
                }
            } catch (IOException e) {
                throw new b(e, 2000);
            }
        } catch (Throwable th) {
            this.f = null;
            if (this.i) {
                this.i = false;
                c();
            }
            throw th;
        }
    }

    @Override // defpackage.hg3
    @l1b
    public Uri getUri() {
        return this.g;
    }

    @Override // defpackage.hg3, defpackage.ka7
    public long open(qg3 qg3Var) throws b {
        Uri uri = qg3Var.a;
        this.g = uri;
        d(qg3Var);
        RandomAccessFile randomAccessFileOpenLocalFile = openLocalFile(uri);
        this.f = randomAccessFileOpenLocalFile;
        try {
            randomAccessFileOpenLocalFile.seek(qg3Var.g);
            long length = qg3Var.h;
            if (length == -1) {
                length = this.f.length() - qg3Var.g;
            }
            this.h = length;
            if (length < 0) {
                throw new b(null, null, 2008);
            }
            this.i = true;
            e(qg3Var);
            return this.h;
        } catch (IOException e) {
            throw new b(e, 2000);
        }
    }

    @Override // defpackage.eg3, defpackage.ka7
    public int read(byte[] bArr, int i, int i2) throws b {
        if (i2 == 0) {
            return 0;
        }
        if (this.h == 0) {
            return -1;
        }
        try {
            int i3 = ((RandomAccessFile) x8h.castNonNull(this.f)).read(bArr, i, (int) Math.min(this.h, i2));
            if (i3 > 0) {
                this.h -= (long) i3;
                b(i3);
            }
            return i3;
        } catch (IOException e) {
            throw new b(e, 2000);
        }
    }
}
