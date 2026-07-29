package defpackage;

import android.os.Build;
import android.os.ext.SdkExtensions;

/* JADX INFO: loaded from: classes3.dex */
public final class ah {

    @dza
    public static final ah a = new ah();

    @smd(30)
    public static final class a {

        @dza
        public static final a a = new a();

        private a() {
        }

        @la4
        public final int getAdExtServicesVersionS() {
            return SdkExtensions.getExtensionVersion(31);
        }
    }

    @smd(30)
    public static final class b {

        @dza
        public static final b a = new b();

        private b() {
        }

        @la4
        public final int getAdServicesVersion() {
            return SdkExtensions.getExtensionVersion(1000000);
        }
    }

    private ah() {
    }

    public final int adServicesVersion() {
        if (Build.VERSION.SDK_INT >= 33) {
            return b.a.getAdServicesVersion();
        }
        return 0;
    }

    public final int extServicesVersionS() {
        int i = Build.VERSION.SDK_INT;
        if (i == 31 || i == 32) {
            return a.a.getAdExtServicesVersionS();
        }
        return 0;
    }
}
