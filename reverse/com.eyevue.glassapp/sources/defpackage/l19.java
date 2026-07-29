package defpackage;

import android.content.ContentResolver;
import android.net.Uri;
import android.util.Log;
import com.bumptech.glide.Priority;
import java.io.FileNotFoundException;
import java.io.IOException;

/* JADX INFO: loaded from: classes4.dex */
public abstract class l19<T> implements lf3<T> {
    public static final String d = "LocalUriFetcher";
    public final Uri a;
    public final ContentResolver b;
    public T c;

    public l19(ContentResolver contentResolver, Uri uri) {
        this.b = contentResolver;
        this.a = uri;
    }

    public abstract void a(T t) throws IOException;

    public abstract T b(Uri uri, ContentResolver contentResolver) throws FileNotFoundException;

    @Override // defpackage.lf3
    public void cancel() {
    }

    @Override // defpackage.lf3
    public void cleanup() {
        T t = this.c;
        if (t != null) {
            try {
                a(t);
            } catch (IOException unused) {
            }
        }
    }

    @Override // defpackage.lf3
    @kya
    public ig3 getDataSource() {
        return ig3.LOCAL;
    }

    @Override // defpackage.lf3
    public final void loadData(@kya Priority priority, @kya lf3.a<? super T> aVar) {
        try {
            T tB = b(this.a, this.b);
            this.c = tB;
            aVar.onDataReady(tB);
        } catch (FileNotFoundException e) {
            Log.isLoggable(d, 3);
            aVar.onLoadFailed(e);
        }
    }
}
