package defpackage;

import android.content.Context;
import android.net.Uri;
import java.io.InputStream;

/* JADX INFO: loaded from: classes4.dex */
public class s9a implements jga<Uri, InputStream> {
    public final Context a;

    public static class a implements kga<Uri, InputStream> {
        public final Context a;

        public a(Context context) {
            this.a = context;
        }

        @Override // defpackage.kga
        @kya
        public jga<Uri, InputStream> build(dma dmaVar) {
            return new s9a(this.a);
        }

        @Override // defpackage.kga
        public void teardown() {
        }
    }

    public s9a(Context context) {
        this.a = context.getApplicationContext();
    }

    private boolean isRequestingDefaultFrame(oqb oqbVar) {
        Long l = (Long) oqbVar.get(heh.g);
        return l != null && l.longValue() == -1;
    }

    @Override // defpackage.jga
    @l1b
    public jga.a<InputStream> buildLoadData(@kya Uri uri, int i, int i2, @kya oqb oqbVar) {
        if (r9a.isThumbnailSize(i, i2) && isRequestingDefaultFrame(oqbVar)) {
            return new jga.a<>(new h3b(uri), dag.buildVideoFetcher(this.a, uri));
        }
        return null;
    }

    @Override // defpackage.jga
    public boolean handles(@kya Uri uri) {
        return r9a.isMediaStoreVideoUri(uri);
    }
}
