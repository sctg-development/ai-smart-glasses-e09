package defpackage;

import android.content.Context;
import android.content.res.AssetManager;
import android.net.Uri;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: loaded from: classes3.dex */
@f4h
public final class s80 extends yo0 {
    public final AssetManager f;

    @l1b
    public Uri g;

    @l1b
    public InputStream h;
    public long i;
    public boolean j;

    public static final class a extends ng3 {
        @Deprecated
        public a(IOException iOException) {
            super(iOException, 2000);
        }

        public a(@l1b Throwable th, int i) {
            super(th, i);
        }
    }

    public s80(Context context) {
        super(false);
        this.f = context.getAssets();
    }

    @Override // defpackage.hg3, defpackage.ka7
    public void close() throws a {
        this.g = null;
        try {
            try {
                InputStream inputStream = this.h;
                if (inputStream != null) {
                    inputStream.close();
                }
                this.h = null;
                if (this.j) {
                    this.j = false;
                    c();
                }
            } catch (IOException e) {
                throw new a(e, 2000);
            }
        } catch (Throwable th) {
            this.h = null;
            if (this.j) {
                this.j = false;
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
    public long open(qg3 qg3Var) throws a {
        try {
            Uri uri = qg3Var.a;
            this.g = uri;
            String strSubstring = (String) r80.checkNotNull(uri.getPath());
            if (strSubstring.startsWith("/android_asset/")) {
                strSubstring = strSubstring.substring(15);
            } else if (strSubstring.startsWith(rc4.b)) {
                strSubstring = strSubstring.substring(1);
            }
            d(qg3Var);
            InputStream inputStreamOpen = this.f.open(strSubstring, 1);
            this.h = inputStreamOpen;
            if (inputStreamOpen.skip(qg3Var.g) < qg3Var.g) {
                throw new a(null, 2008);
            }
            long j = qg3Var.h;
            if (j != -1) {
                this.i = j;
            } else {
                long jAvailable = this.h.available();
                this.i = jAvailable;
                if (jAvailable == 2147483647L) {
                    this.i = -1L;
                }
            }
            this.j = true;
            e(qg3Var);
            return this.i;
        } catch (a e) {
            throw e;
        } catch (IOException e2) {
            throw new a(e2, e2 instanceof FileNotFoundException ? hhc.q1 : 2000);
        }
    }

    @Override // defpackage.eg3, defpackage.ka7
    public int read(byte[] bArr, int i, int i2) throws a {
        if (i2 == 0) {
            return 0;
        }
        long j = this.i;
        if (j == 0) {
            return -1;
        }
        if (j != -1) {
            try {
                i2 = (int) Math.min(j, i2);
            } catch (IOException e) {
                throw new a(e, 2000);
            }
        }
        int i3 = ((InputStream) x8h.castNonNull(this.h)).read(bArr, i, i2);
        if (i3 == -1) {
            return -1;
        }
        long j2 = this.i;
        if (j2 != -1) {
            this.i = j2 - ((long) i3);
        }
        b(i3);
        return i3;
    }
}
