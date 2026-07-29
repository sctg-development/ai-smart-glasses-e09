package defpackage;

import android.net.Uri;
import java.io.IOException;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public final class ae7 implements hg3 {
    public final hg3 b;
    public final int c;
    public final a d;
    public final byte[] e;
    public int f;

    public interface a {
        void onIcyMetadata(o0c o0cVar);
    }

    public ae7(hg3 hg3Var, int i, a aVar) {
        r80.checkArgument(i > 0);
        this.b = hg3Var;
        this.c = i;
        this.d = aVar;
        this.e = new byte[1];
        this.f = i;
    }

    private boolean readMetadata() throws IOException {
        if (this.b.read(this.e, 0, 1) == -1) {
            return false;
        }
        int i = (this.e[0] & 255) << 4;
        if (i == 0) {
            return true;
        }
        byte[] bArr = new byte[i];
        int i2 = i;
        int i3 = 0;
        while (i2 > 0) {
            int i4 = this.b.read(bArr, i3, i2);
            if (i4 == -1) {
                return false;
            }
            i3 += i4;
            i2 -= i4;
        }
        while (i > 0 && bArr[i - 1] == 0) {
            i--;
        }
        if (i > 0) {
            this.d.onIcyMetadata(new o0c(bArr, i));
        }
        return true;
    }

    @Override // defpackage.hg3
    public void addTransferListener(zmg zmgVar) {
        r80.checkNotNull(zmgVar);
        this.b.addTransferListener(zmgVar);
    }

    @Override // defpackage.hg3, defpackage.ka7
    public void close() {
        throw new UnsupportedOperationException();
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
    public long open(qg3 qg3Var) {
        throw new UnsupportedOperationException();
    }

    @Override // defpackage.eg3, defpackage.ka7
    public int read(byte[] bArr, int i, int i2) throws IOException {
        if (this.f == 0) {
            if (!readMetadata()) {
                return -1;
            }
            this.f = this.c;
        }
        int i3 = this.b.read(bArr, i, Math.min(this.f, i2));
        if (i3 != -1) {
            this.f -= i3;
        }
        return i3;
    }
}
