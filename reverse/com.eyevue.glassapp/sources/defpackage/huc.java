package defpackage;

import android.net.Uri;
import java.io.IOException;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
@f4h
public final class huc implements hg3 {
    public final hg3 b;
    public final muc c;
    public final int d;

    public static final class a implements hg3.a {
        public final hg3.a a;
        public final muc b;
        public final int c;

        public a(hg3.a aVar, muc mucVar, int i) {
            this.a = aVar;
            this.b = mucVar;
            this.c = i;
        }

        @Override // hg3.a
        public huc createDataSource() {
            return new huc(this.a.createDataSource(), this.b, this.c);
        }
    }

    public huc(hg3 hg3Var, muc mucVar, int i) {
        this.b = (hg3) r80.checkNotNull(hg3Var);
        this.c = (muc) r80.checkNotNull(mucVar);
        this.d = i;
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
        this.c.proceedOrThrow(this.d);
        return this.b.open(qg3Var);
    }

    @Override // defpackage.eg3, defpackage.ka7
    public int read(byte[] bArr, int i, int i2) throws IOException {
        this.c.proceedOrThrow(this.d);
        return this.b.read(bArr, i, i2);
    }
}
