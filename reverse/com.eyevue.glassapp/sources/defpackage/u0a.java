package defpackage;

import android.media.MediaDataSource;
import android.net.Uri;
import java.io.IOException;

/* JADX INFO: loaded from: classes3.dex */
@smd(23)
@f4h
public class u0a extends yo0 {
    public final MediaDataSource f;

    @l1b
    public Uri g;
    public long h;
    public long i;
    public boolean j;

    public u0a(MediaDataSource mediaDataSource, boolean z) {
        super(z);
        this.f = mediaDataSource;
    }

    @Override // defpackage.hg3, defpackage.ka7
    public void close() throws IOException {
        this.g = null;
        if (this.j) {
            this.j = false;
            c();
        }
    }

    @Override // defpackage.hg3
    @l1b
    public Uri getUri() {
        return this.g;
    }

    @Override // defpackage.hg3, defpackage.ka7
    public long open(qg3 qg3Var) throws IOException {
        this.g = qg3Var.a;
        this.h = qg3Var.g;
        d(qg3Var);
        if (this.f.getSize() != -1 && this.h > this.f.getSize()) {
            throw new ng3(2008);
        }
        if (this.f.getSize() == -1) {
            this.i = -1L;
        } else {
            this.i = this.f.getSize() - this.h;
        }
        long jMin = qg3Var.h;
        if (jMin != -1) {
            long j = this.i;
            if (j != -1) {
                jMin = Math.min(j, jMin);
            }
            this.i = jMin;
        }
        this.j = true;
        e(qg3Var);
        long j2 = qg3Var.h;
        return j2 != -1 ? j2 : this.i;
    }

    @Override // defpackage.eg3, defpackage.ka7
    public int read(byte[] bArr, int i, int i2) throws ng3 {
        if (i2 == 0) {
            return 0;
        }
        long j = this.i;
        if (j == 0) {
            return -1;
        }
        if (j != -1) {
            i2 = (int) Math.min(j, i2);
        }
        try {
            int at = this.f.readAt(this.h, bArr, i, i2);
            if (at == -1) {
                return -1;
            }
            long j2 = at;
            this.h += j2;
            long j3 = this.i;
            if (j3 != -1) {
                this.i = j3 - j2;
            }
            b(at);
            return at;
        } catch (IOException e) {
            throw new ng3(e, 2000);
        }
    }
}
