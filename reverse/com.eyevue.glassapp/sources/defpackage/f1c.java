package defpackage;

import android.net.Uri;
import java.io.IOException;
import java.io.InputStream;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
@f4h
public final class f1c<T> implements pz8.e {
    public final long a;
    public final qg3 b;
    public final int c;
    public final bhf d;
    public final a<? extends T> e;

    @l1b
    public volatile T f;

    public interface a<T> {
        T parse(Uri uri, InputStream inputStream) throws IOException;
    }

    public f1c(hg3 hg3Var, Uri uri, int i, a<? extends T> aVar) {
        this(hg3Var, new qg3.b().setUri(uri).setFlags(1).build(), i, aVar);
    }

    public static <T> T load(hg3 hg3Var, a<? extends T> aVar, Uri uri, int i) throws IOException {
        f1c f1cVar = new f1c(hg3Var, uri, i, aVar);
        f1cVar.load();
        return (T) r80.checkNotNull(f1cVar.getResult());
    }

    public long bytesLoaded() {
        return this.d.getBytesRead();
    }

    @Override // pz8.e
    public final void cancelLoad() {
    }

    public Map<String, List<String>> getResponseHeaders() {
        return this.d.getLastResponseHeaders();
    }

    @l1b
    public final T getResult() {
        return this.f;
    }

    public Uri getUri() {
        return this.d.getLastOpenedUri();
    }

    public f1c(hg3 hg3Var, qg3 qg3Var, int i, a<? extends T> aVar) {
        this.d = new bhf(hg3Var);
        this.b = qg3Var;
        this.c = i;
        this.e = aVar;
        this.a = fz8.getNewId();
    }

    public static <T> T load(hg3 hg3Var, a<? extends T> aVar, qg3 qg3Var, int i) throws IOException {
        f1c f1cVar = new f1c(hg3Var, qg3Var, i, aVar);
        f1cVar.load();
        return (T) r80.checkNotNull(f1cVar.getResult());
    }

    @Override // pz8.e
    public final void load() throws IOException {
        this.d.resetBytesRead();
        og3 og3Var = new og3(this.d, this.b);
        try {
            og3Var.open();
            this.f = this.e.parse((Uri) r80.checkNotNull(this.d.getUri()), og3Var);
        } finally {
            x8h.closeQuietly(og3Var);
        }
    }
}
