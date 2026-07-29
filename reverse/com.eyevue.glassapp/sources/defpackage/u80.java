package defpackage;

import android.content.res.AssetManager;
import android.util.Log;
import com.bumptech.glide.Priority;
import java.io.IOException;

/* JADX INFO: loaded from: classes4.dex */
public abstract class u80<T> implements lf3<T> {
    public static final String d = "AssetPathFetcher";
    public final String a;
    public final AssetManager b;
    public T c;

    public u80(AssetManager assetManager, String str) {
        this.b = assetManager;
        this.a = str;
    }

    public abstract void a(T t) throws IOException;

    public abstract T b(AssetManager assetManager, String str) throws IOException;

    @Override // defpackage.lf3
    public void cancel() {
    }

    @Override // defpackage.lf3
    public void cleanup() {
        T t = this.c;
        if (t == null) {
            return;
        }
        try {
            a(t);
        } catch (IOException unused) {
        }
    }

    @Override // defpackage.lf3
    @kya
    public ig3 getDataSource() {
        return ig3.LOCAL;
    }

    @Override // defpackage.lf3
    public void loadData(@kya Priority priority, @kya lf3.a<? super T> aVar) {
        try {
            T tB = b(this.b, this.a);
            this.c = tB;
            aVar.onDataReady(tB);
        } catch (IOException e) {
            Log.isLoggable(d, 3);
            aVar.onLoadFailed(e);
        }
    }
}
