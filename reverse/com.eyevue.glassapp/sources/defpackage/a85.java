package defpackage;

import android.content.Context;
import java.io.File;

/* JADX INFO: loaded from: classes4.dex */
@Deprecated
public final class a85 extends t74 {

    public class a implements t74.c {
        public final /* synthetic */ Context a;
        public final /* synthetic */ String b;

        public a(Context context, String str) {
            this.a = context;
            this.b = str;
        }

        @Override // t74.c
        public File getCacheDirectory() {
            File externalCacheDir = this.a.getExternalCacheDir();
            if (externalCacheDir == null) {
                return null;
            }
            return this.b != null ? new File(externalCacheDir, this.b) : externalCacheDir;
        }
    }

    public a85(Context context) {
        this(context, "image_manager_disk_cache", o74.a.a);
    }

    public a85(Context context, int i) {
        this(context, "image_manager_disk_cache", i);
    }

    public a85(Context context, String str, int i) {
        super(new a(context, str), i);
    }
}
