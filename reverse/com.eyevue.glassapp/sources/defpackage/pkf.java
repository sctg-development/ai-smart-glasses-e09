package defpackage;

import android.content.res.AssetFileDescriptor;
import android.net.Uri;
import android.os.ParcelFileDescriptor;
import android.text.TextUtils;
import java.io.File;
import java.io.InputStream;

/* JADX INFO: loaded from: classes4.dex */
public class pkf<Data> implements jga<String, Data> {
    public final jga<Uri, Data> a;

    public static final class a implements kga<String, AssetFileDescriptor> {
        @Override // defpackage.kga
        public jga<String, AssetFileDescriptor> build(@kya dma dmaVar) {
            return new pkf(dmaVar.build(Uri.class, AssetFileDescriptor.class));
        }

        @Override // defpackage.kga
        public void teardown() {
        }
    }

    public static class b implements kga<String, ParcelFileDescriptor> {
        @Override // defpackage.kga
        @kya
        public jga<String, ParcelFileDescriptor> build(@kya dma dmaVar) {
            return new pkf(dmaVar.build(Uri.class, ParcelFileDescriptor.class));
        }

        @Override // defpackage.kga
        public void teardown() {
        }
    }

    public static class c implements kga<String, InputStream> {
        @Override // defpackage.kga
        @kya
        public jga<String, InputStream> build(@kya dma dmaVar) {
            return new pkf(dmaVar.build(Uri.class, InputStream.class));
        }

        @Override // defpackage.kga
        public void teardown() {
        }
    }

    public pkf(jga<Uri, Data> jgaVar) {
        this.a = jgaVar;
    }

    @l1b
    private static Uri parseUri(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        if (str.charAt(0) == '/') {
            return toFileUri(str);
        }
        Uri uri = Uri.parse(str);
        return uri.getScheme() == null ? toFileUri(str) : uri;
    }

    private static Uri toFileUri(String str) {
        return Uri.fromFile(new File(str));
    }

    @Override // defpackage.jga
    public jga.a<Data> buildLoadData(@kya String str, int i, int i2, @kya oqb oqbVar) {
        Uri uri = parseUri(str);
        if (uri == null || !this.a.handles(uri)) {
            return null;
        }
        return this.a.buildLoadData(uri, i, i2, oqbVar);
    }

    @Override // defpackage.jga
    public boolean handles(@kya String str) {
        return true;
    }
}
