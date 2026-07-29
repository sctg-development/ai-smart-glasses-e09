package defpackage;

import android.net.Uri;
import java.io.IOException;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
@f4h
public final class yyf implements hg3 {
    public final hg3 b;
    public final gg3 c;
    public boolean d;
    public long e;

    public yyf(hg3 hg3Var, gg3 gg3Var) {
        this.b = (hg3) r80.checkNotNull(hg3Var);
        this.c = (gg3) r80.checkNotNull(gg3Var);
    }

    @Override // defpackage.hg3
    public void addTransferListener(zmg zmgVar) {
        r80.checkNotNull(zmgVar);
        this.b.addTransferListener(zmgVar);
    }

    @Override // defpackage.hg3, defpackage.ka7
    public void close() throws IOException {
        try {
            this.b.close();
        } finally {
            if (this.d) {
                this.d = false;
                this.c.close();
            }
        }
    }

    @Override // defpackage.hg3, defpackage.ka7
    public Map<String, List<String>> getResponseHeaders() {
        return this.b.getResponseHeaders();
    }

    @Override // defpackage.hg3
    @l1b
    public Uri getUri() {
        return this.b.getUri();
    }

    @Override // defpackage.hg3, defpackage.ka7
    public long open(qg3 qg3Var) throws IOException {
        long jOpen = this.b.open(qg3Var);
        this.e = jOpen;
        if (jOpen == 0) {
            return 0L;
        }
        if (qg3Var.h == -1 && jOpen != -1) {
            qg3Var = qg3Var.subrange(0L, jOpen);
        }
        this.d = true;
        this.c.open(qg3Var);
        return this.e;
    }

    @Override // defpackage.eg3, defpackage.ka7
    public int read(byte[] bArr, int i, int i2) throws IOException {
        if (this.e == 0) {
            return -1;
        }
        int i3 = this.b.read(bArr, i, i2);
        if (i3 > 0) {
            this.c.write(bArr, i, i3);
            long j = this.e;
            if (j != -1) {
                this.e = j - ((long) i3);
            }
        }
        return i3;
    }
}
