package defpackage;

import android.content.res.AssetFileDescriptor;
import android.content.res.Resources;
import android.net.Uri;
import android.os.ParcelFileDescriptor;
import android.util.Log;
import java.io.InputStream;

/* JADX INFO: loaded from: classes4.dex */
public class cod<Data> implements jga<Integer, Data> {
    public static final String c = "ResourceLoader";
    public final jga<Uri, Data> a;
    public final Resources b;

    public static final class a implements kga<Integer, AssetFileDescriptor> {
        public final Resources a;

        public a(Resources resources) {
            this.a = resources;
        }

        @Override // defpackage.kga
        public jga<Integer, AssetFileDescriptor> build(dma dmaVar) {
            return new cod(this.a, dmaVar.build(Uri.class, AssetFileDescriptor.class));
        }

        @Override // defpackage.kga
        public void teardown() {
        }
    }

    public static class b implements kga<Integer, ParcelFileDescriptor> {
        public final Resources a;

        public b(Resources resources) {
            this.a = resources;
        }

        @Override // defpackage.kga
        @kya
        public jga<Integer, ParcelFileDescriptor> build(dma dmaVar) {
            return new cod(this.a, dmaVar.build(Uri.class, ParcelFileDescriptor.class));
        }

        @Override // defpackage.kga
        public void teardown() {
        }
    }

    public static class c implements kga<Integer, InputStream> {
        public final Resources a;

        public c(Resources resources) {
            this.a = resources;
        }

        @Override // defpackage.kga
        @kya
        public jga<Integer, InputStream> build(dma dmaVar) {
            return new cod(this.a, dmaVar.build(Uri.class, InputStream.class));
        }

        @Override // defpackage.kga
        public void teardown() {
        }
    }

    public static class d implements kga<Integer, Uri> {
        public final Resources a;

        public d(Resources resources) {
            this.a = resources;
        }

        @Override // defpackage.kga
        @kya
        public jga<Integer, Uri> build(dma dmaVar) {
            return new cod(this.a, x1h.getInstance());
        }

        @Override // defpackage.kga
        public void teardown() {
        }
    }

    public cod(Resources resources, jga<Uri, Data> jgaVar) {
        this.b = resources;
        this.a = jgaVar;
    }

    @l1b
    private Uri getResourceUri(Integer num) {
        try {
            return Uri.parse("android.resource://" + this.b.getResourcePackageName(num.intValue()) + tqh.j + this.b.getResourceTypeName(num.intValue()) + tqh.j + this.b.getResourceEntryName(num.intValue()));
        } catch (Resources.NotFoundException e) {
            if (!Log.isLoggable(c, 5)) {
                return null;
            }
            Log.w(c, "Received invalid resource id: " + num, e);
            return null;
        }
    }

    @Override // defpackage.jga
    public jga.a<Data> buildLoadData(@kya Integer num, int i, int i2, @kya oqb oqbVar) {
        Uri resourceUri = getResourceUri(num);
        if (resourceUri == null) {
            return null;
        }
        return this.a.buildLoadData(resourceUri, i, i2, oqbVar);
    }

    @Override // defpackage.jga
    public boolean handles(@kya Integer num) {
        return true;
    }
}
