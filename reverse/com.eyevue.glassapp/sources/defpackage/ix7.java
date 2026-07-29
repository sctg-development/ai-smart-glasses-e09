package defpackage;

import android.content.Context;
import java.io.File;

/* JADX INFO: loaded from: classes4.dex */
public final class ix7 extends t74 {

    public class a implements t74.c {
        public final /* synthetic */ Context a;
        public final /* synthetic */ String b;

        public a(Context context, String str) {
            this.a = context;
            this.b = str;
        }

        @Override // t74.c
        public File getCacheDirectory() {
            File cacheDir = this.a.getCacheDir();
            if (cacheDir == null) {
                return null;
            }
            return this.b != null ? new File(cacheDir, this.b) : cacheDir;
        }
    }

    public ix7(Context context) {
        this(context, "image_manager_disk_cache", 262144000L);
    }

    public ix7(Context context, long j) {
        this(context, "image_manager_disk_cache", j);
    }

    public ix7(Context context, String str, long j) {
        super(new a(context, str), j);
    }
}
