package defpackage;

import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.text.TextUtils;
import com.bumptech.glide.Priority;
import java.io.File;
import java.io.FileNotFoundException;

/* JADX INFO: loaded from: classes4.dex */
public final class o9a implements jga<Uri, File> {
    public final Context a;

    public static final class a implements kga<Uri, File> {
        public final Context a;

        public a(Context context) {
            this.a = context;
        }

        @Override // defpackage.kga
        @kya
        public jga<Uri, File> build(dma dmaVar) {
            return new o9a(this.a);
        }

        @Override // defpackage.kga
        public void teardown() {
        }
    }

    public static class b implements lf3<File> {
        public static final String[] c = {"_data"};
        public final Context a;
        public final Uri b;

        public b(Context context, Uri uri) {
            this.a = context;
            this.b = uri;
        }

        @Override // defpackage.lf3
        public void cancel() {
        }

        @Override // defpackage.lf3
        public void cleanup() {
        }

        @Override // defpackage.lf3
        @kya
        public Class<File> getDataClass() {
            return File.class;
        }

        @Override // defpackage.lf3
        @kya
        public ig3 getDataSource() {
            return ig3.LOCAL;
        }

        @Override // defpackage.lf3
        public void loadData(@kya Priority priority, @kya lf3.a<? super File> aVar) {
            Cursor cursorQuery = this.a.getContentResolver().query(this.b, c, null, null, null);
            String string = null;
            if (cursorQuery != null) {
                try {
                    string = cursorQuery.moveToFirst() ? cursorQuery.getString(cursorQuery.getColumnIndexOrThrow("_data")) : null;
                    cursorQuery.close();
                } catch (Throwable th) {
                    cursorQuery.close();
                    throw th;
                }
            }
            if (!TextUtils.isEmpty(string)) {
                aVar.onDataReady(new File(string));
                return;
            }
            aVar.onLoadFailed(new FileNotFoundException("Failed to find file path for: " + this.b));
        }
    }

    public o9a(Context context) {
        this.a = context;
    }

    @Override // defpackage.jga
    public jga.a<File> buildLoadData(@kya Uri uri, int i, int i2, @kya oqb oqbVar) {
        return new jga.a<>(new h3b(uri), new b(this.a, uri));
    }

    @Override // defpackage.jga
    public boolean handles(@kya Uri uri) {
        return r9a.isMediaStoreUri(uri);
    }
}
