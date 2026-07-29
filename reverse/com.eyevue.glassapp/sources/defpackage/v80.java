package defpackage;

import android.content.res.AssetFileDescriptor;
import android.content.res.AssetManager;
import android.net.Uri;
import java.io.InputStream;

/* JADX INFO: loaded from: classes4.dex */
public class v80<Data> implements jga<Uri, Data> {
    public static final String c = "android_asset";
    public static final String d = "file:///android_asset/";
    public static final int e = 22;
    public final AssetManager a;
    public final a<Data> b;

    public interface a<Data> {
        lf3<Data> buildFetcher(AssetManager assetManager, String str);
    }

    public static class b implements kga<Uri, AssetFileDescriptor>, a<AssetFileDescriptor> {
        public final AssetManager a;

        public b(AssetManager assetManager) {
            this.a = assetManager;
        }

        @Override // defpackage.kga
        @kya
        public jga<Uri, AssetFileDescriptor> build(dma dmaVar) {
            return new v80(this.a, this);
        }

        @Override // v80.a
        public lf3<AssetFileDescriptor> buildFetcher(AssetManager assetManager, String str) {
            return new sh5(assetManager, str);
        }

        @Override // defpackage.kga
        public void teardown() {
        }
    }

    public static class c implements kga<Uri, InputStream>, a<InputStream> {
        public final AssetManager a;

        public c(AssetManager assetManager) {
            this.a = assetManager;
        }

        @Override // defpackage.kga
        @kya
        public jga<Uri, InputStream> build(dma dmaVar) {
            return new v80(this.a, this);
        }

        @Override // v80.a
        public lf3<InputStream> buildFetcher(AssetManager assetManager, String str) {
            return new gif(assetManager, str);
        }

        @Override // defpackage.kga
        public void teardown() {
        }
    }

    public v80(AssetManager assetManager, a<Data> aVar) {
        this.a = assetManager;
        this.b = aVar;
    }

    @Override // defpackage.jga
    public jga.a<Data> buildLoadData(@kya Uri uri, int i, int i2, @kya oqb oqbVar) {
        return new jga.a<>(new h3b(uri), this.b.buildFetcher(this.a, uri.toString().substring(e)));
    }

    @Override // defpackage.jga
    public boolean handles(@kya Uri uri) {
        return "file".equals(uri.getScheme()) && !uri.getPathSegments().isEmpty() && c.equals(uri.getPathSegments().get(0));
    }
}
