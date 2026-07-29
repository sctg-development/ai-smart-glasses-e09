package defpackage;

import android.content.ContentResolver;
import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.provider.MediaStore;
import android.util.Log;
import com.bumptech.glide.Priority;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: loaded from: classes4.dex */
public class dag implements lf3<InputStream> {
    public static final String d = "MediaStoreThumbFetcher";
    public final Uri a;
    public final iag b;
    public InputStream c;

    public static class a implements gag {
        public static final String[] b = {"_data"};
        public static final String c = "kind = 1 AND image_id = ?";
        public final ContentResolver a;

        public a(ContentResolver contentResolver) {
            this.a = contentResolver;
        }

        @Override // defpackage.gag
        public Cursor query(Uri uri) {
            return this.a.query(MediaStore.Images.Thumbnails.EXTERNAL_CONTENT_URI, b, c, new String[]{uri.getLastPathSegment()}, null);
        }
    }

    public static class b implements gag {
        public static final String[] b = {"_data"};
        public static final String c = "kind = 1 AND video_id = ?";
        public final ContentResolver a;

        public b(ContentResolver contentResolver) {
            this.a = contentResolver;
        }

        @Override // defpackage.gag
        public Cursor query(Uri uri) {
            return this.a.query(MediaStore.Video.Thumbnails.EXTERNAL_CONTENT_URI, b, c, new String[]{uri.getLastPathSegment()}, null);
        }
    }

    @mkh
    public dag(Uri uri, iag iagVar) {
        this.a = uri;
        this.b = iagVar;
    }

    private static dag build(Context context, Uri uri, gag gagVar) {
        return new dag(uri, new iag(com.bumptech.glide.a.get(context).getRegistry().getImageHeaderParsers(), gagVar, com.bumptech.glide.a.get(context).getArrayPool(), context.getContentResolver()));
    }

    public static dag buildImageFetcher(Context context, Uri uri) {
        return build(context, uri, new a(context.getContentResolver()));
    }

    public static dag buildVideoFetcher(Context context, Uri uri) {
        return build(context, uri, new b(context.getContentResolver()));
    }

    private InputStream openThumbInputStream() throws Throwable {
        InputStream inputStreamOpen = this.b.open(this.a);
        int iA = inputStreamOpen != null ? this.b.a(this.a) : -1;
        return iA != -1 ? new e15(inputStreamOpen, iA) : inputStreamOpen;
    }

    @Override // defpackage.lf3
    public void cancel() {
    }

    @Override // defpackage.lf3
    public void cleanup() {
        InputStream inputStream = this.c;
        if (inputStream != null) {
            try {
                inputStream.close();
            } catch (IOException unused) {
            }
        }
    }

    @Override // defpackage.lf3
    @kya
    public Class<InputStream> getDataClass() {
        return InputStream.class;
    }

    @Override // defpackage.lf3
    @kya
    public ig3 getDataSource() {
        return ig3.LOCAL;
    }

    @Override // defpackage.lf3
    public void loadData(@kya Priority priority, @kya lf3.a<? super InputStream> aVar) throws Throwable {
        try {
            InputStream inputStreamOpenThumbInputStream = openThumbInputStream();
            this.c = inputStreamOpenThumbInputStream;
            aVar.onDataReady(inputStreamOpenThumbInputStream);
        } catch (FileNotFoundException e) {
            Log.isLoggable(d, 3);
            aVar.onLoadFailed(e);
        }
    }
}
