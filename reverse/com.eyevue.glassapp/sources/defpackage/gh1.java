package defpackage;

import android.net.Uri;
import java.io.IOException;

/* JADX INFO: loaded from: classes3.dex */
@f4h
public final class gh1 extends yo0 {
    public final a f;

    @l1b
    public Uri g;

    @l1b
    public byte[] h;
    public int i;
    public int j;
    public boolean k;

    public interface a {
        byte[] resolve(Uri uri) throws IOException;
    }

    public gh1(final byte[] bArr) {
        this(new a() { // from class: fh1
            @Override // gh1.a
            public final byte[] resolve(Uri uri) {
                return gh1.lambda$new$0(bArr, uri);
            }
        });
        r80.checkArgument(bArr.length > 0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ byte[] lambda$new$0(byte[] bArr, Uri uri) throws IOException {
        return bArr;
    }

    @Override // defpackage.hg3, defpackage.ka7
    public void close() {
        if (this.k) {
            this.k = false;
            c();
        }
        this.g = null;
        this.h = null;
    }

    @Override // defpackage.hg3
    @l1b
    public Uri getUri() {
        return this.g;
    }

    @Override // defpackage.hg3, defpackage.ka7
    public long open(qg3 qg3Var) throws IOException {
        d(qg3Var);
        Uri uri = qg3Var.a;
        this.g = uri;
        byte[] bArrResolve = this.f.resolve(uri);
        this.h = bArrResolve;
        long j = qg3Var.g;
        if (j > bArrResolve.length) {
            throw new ng3(2008);
        }
        this.i = (int) j;
        int length = bArrResolve.length - ((int) j);
        this.j = length;
        long j2 = qg3Var.h;
        if (j2 != -1) {
            this.j = (int) Math.min(length, j2);
        }
        this.k = true;
        e(qg3Var);
        long j3 = qg3Var.h;
        return j3 != -1 ? j3 : this.j;
    }

    @Override // defpackage.eg3, defpackage.ka7
    public int read(byte[] bArr, int i, int i2) {
        if (i2 == 0) {
            return 0;
        }
        int i3 = this.j;
        if (i3 == 0) {
            return -1;
        }
        int iMin = Math.min(i2, i3);
        System.arraycopy(r80.checkStateNotNull(this.h), this.i, bArr, i, iMin);
        this.i += iMin;
        this.j -= iMin;
        b(iMin);
        return iMin;
    }

    public gh1(a aVar) {
        super(false);
        this.f = (a) r80.checkNotNull(aVar);
    }
}
