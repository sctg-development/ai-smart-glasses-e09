package defpackage;

import android.content.ContentResolver;
import android.content.res.AssetFileDescriptor;
import android.net.Uri;
import android.os.ParcelFileDescriptor;
import java.io.InputStream;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

/* JADX INFO: loaded from: classes4.dex */
public class h6h<Data> implements jga<Uri, Data> {
    public static final Set<String> b = Collections.unmodifiableSet(new HashSet(Arrays.asList("file", ro3.t, "content")));
    public final c<Data> a;

    public static final class a implements kga<Uri, AssetFileDescriptor>, c<AssetFileDescriptor> {
        public final ContentResolver a;

        public a(ContentResolver contentResolver) {
            this.a = contentResolver;
        }

        @Override // defpackage.kga
        public jga<Uri, AssetFileDescriptor> build(dma dmaVar) {
            return new h6h(this);
        }

        @Override // defpackage.kga
        public void teardown() {
        }

        @Override // h6h.c
        public lf3<AssetFileDescriptor> build(Uri uri) {
            return new t80(this.a, uri);
        }
    }

    public static class b implements kga<Uri, ParcelFileDescriptor>, c<ParcelFileDescriptor> {
        public final ContentResolver a;

        public b(ContentResolver contentResolver) {
            this.a = contentResolver;
        }

        @Override // h6h.c
        public lf3<ParcelFileDescriptor> build(Uri uri) {
            return new uh5(this.a, uri);
        }

        @Override // defpackage.kga
        public void teardown() {
        }

        @Override // defpackage.kga
        @kya
        public jga<Uri, ParcelFileDescriptor> build(dma dmaVar) {
            return new h6h(this);
        }
    }

    public interface c<Data> {
        lf3<Data> build(Uri uri);
    }

    public static class d implements kga<Uri, InputStream>, c<InputStream> {
        public final ContentResolver a;

        public d(ContentResolver contentResolver) {
            this.a = contentResolver;
        }

        @Override // h6h.c
        public lf3<InputStream> build(Uri uri) {
            return new qif(this.a, uri);
        }

        @Override // defpackage.kga
        public void teardown() {
        }

        @Override // defpackage.kga
        @kya
        public jga<Uri, InputStream> build(dma dmaVar) {
            return new h6h(this);
        }
    }

    public h6h(c<Data> cVar) {
        this.a = cVar;
    }

    @Override // defpackage.jga
    public jga.a<Data> buildLoadData(@kya Uri uri, int i, int i2, @kya oqb oqbVar) {
        return new jga.a<>(new h3b(uri), this.a.build(uri));
    }

    @Override // defpackage.jga
    public boolean handles(@kya Uri uri) {
        return b.contains(uri.getScheme());
    }
}
