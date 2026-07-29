package defpackage;

import android.net.Uri;
import java.io.IOException;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
@f4h
public final class ki implements hg3 {
    public final hg3 b;
    public final byte[] c;

    @l1b
    public li d;

    public ki(byte[] bArr, hg3 hg3Var) {
        this.b = hg3Var;
        this.c = bArr;
    }

    @Override // defpackage.hg3
    public void addTransferListener(zmg zmgVar) {
        r80.checkNotNull(zmgVar);
        this.b.addTransferListener(zmgVar);
    }

    @Override // defpackage.hg3, defpackage.ka7
    public void close() throws IOException {
        this.d = null;
        this.b.close();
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
        this.d = new li(2, this.c, qg3Var.i, qg3Var.g + qg3Var.b);
        return jOpen;
    }

    @Override // defpackage.eg3, defpackage.ka7
    public int read(byte[] bArr, int i, int i2) throws IOException {
        if (i2 == 0) {
            return 0;
        }
        int i3 = this.b.read(bArr, i, i2);
        if (i3 == -1) {
            return -1;
        }
        ((li) x8h.castNonNull(this.d)).updateInPlace(bArr, i, i3);
        return i3;
    }
}
