package defpackage;

import android.net.Uri;
import java.io.IOException;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
@f4h
public final class ind implements hg3 {
    public final hg3 b;
    public final b c;
    public boolean d;

    public static final class a implements hg3.a {
        public final hg3.a a;
        public final b b;

        public a(hg3.a aVar, b bVar) {
            this.a = aVar;
            this.b = bVar;
        }

        @Override // hg3.a
        public ind createDataSource() {
            return new ind(this.a.createDataSource(), this.b);
        }
    }

    public interface b {
        qg3 resolveDataSpec(qg3 qg3Var) throws IOException;

        default Uri resolveReportedUri(Uri uri) {
            return uri;
        }
    }

    public ind(hg3 hg3Var, b bVar) {
        this.b = hg3Var;
        this.c = bVar;
    }

    @Override // defpackage.hg3
    public void addTransferListener(zmg zmgVar) {
        r80.checkNotNull(zmgVar);
        this.b.addTransferListener(zmgVar);
    }

    @Override // defpackage.hg3, defpackage.ka7
    public void close() throws IOException {
        if (this.d) {
            this.d = false;
            this.b.close();
        }
    }

    @Override // defpackage.hg3, defpackage.ka7
    public Map<String, List<String>> getResponseHeaders() {
        return this.b.getResponseHeaders();
    }

    @Override // defpackage.hg3
    @l1b
    public Uri getUri() {
        Uri uri = this.b.getUri();
        if (uri == null) {
            return null;
        }
        return this.c.resolveReportedUri(uri);
    }

    @Override // defpackage.hg3, defpackage.ka7
    public long open(qg3 qg3Var) throws IOException {
        qg3 qg3VarResolveDataSpec = this.c.resolveDataSpec(qg3Var);
        this.d = true;
        return this.b.open(qg3VarResolveDataSpec);
    }

    @Override // defpackage.eg3, defpackage.ka7
    public int read(byte[] bArr, int i, int i2) throws IOException {
        return this.b.read(bArr, i, i2);
    }
}
