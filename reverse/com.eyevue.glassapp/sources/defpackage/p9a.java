package defpackage;

import android.content.Context;
import android.net.Uri;
import java.io.InputStream;

/* JADX INFO: loaded from: classes4.dex */
public class p9a implements jga<Uri, InputStream> {
    public final Context a;

    public static class a implements kga<Uri, InputStream> {
        public final Context a;

        public a(Context context) {
            this.a = context;
        }

        @Override // defpackage.kga
        @kya
        public jga<Uri, InputStream> build(dma dmaVar) {
            return new p9a(this.a);
        }

        @Override // defpackage.kga
        public void teardown() {
        }
    }

    public p9a(Context context) {
        this.a = context.getApplicationContext();
    }

    @Override // defpackage.jga
    public jga.a<InputStream> buildLoadData(@kya Uri uri, int i, int i2, @kya oqb oqbVar) {
        if (r9a.isThumbnailSize(i, i2)) {
            return new jga.a<>(new h3b(uri), dag.buildImageFetcher(this.a, uri));
        }
        return null;
    }

    @Override // defpackage.jga
    public boolean handles(@kya Uri uri) {
        return r9a.isMediaStoreImageUri(uri);
    }
}
