package defpackage;

import android.net.Uri;
import java.io.IOException;
import java.util.Collections;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
@f4h
public final class bhf implements hg3 {
    public final hg3 b;
    public long c;
    public Uri d = Uri.EMPTY;
    public Map<String, List<String>> e = Collections.emptyMap();

    public bhf(hg3 hg3Var) {
        this.b = (hg3) r80.checkNotNull(hg3Var);
    }

    @Override // defpackage.hg3
    public void addTransferListener(zmg zmgVar) {
        r80.checkNotNull(zmgVar);
        this.b.addTransferListener(zmgVar);
    }

    @Override // defpackage.hg3, defpackage.ka7
    public void close() throws IOException {
        this.b.close();
    }

    public long getBytesRead() {
        return this.c;
    }

    public Uri getLastOpenedUri() {
        return this.d;
    }

    public Map<String, List<String>> getLastResponseHeaders() {
        return this.e;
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
        this.d = qg3Var.a;
        this.e = Collections.emptyMap();
        try {
            return this.b.open(qg3Var);
        } finally {
            Uri uri = getUri();
            if (uri != null) {
                this.d = uri;
            }
            this.e = getResponseHeaders();
        }
    }

    @Override // defpackage.eg3, defpackage.ka7
    public int read(byte[] bArr, int i, int i2) throws IOException {
        int i3 = this.b.read(bArr, i, i2);
        if (i3 != -1) {
            this.c += (long) i3;
        }
        return i3;
    }

    public void resetBytesRead() {
        this.c = 0L;
    }
}
