package defpackage;

import android.content.Context;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: loaded from: classes5.dex */
public class b14 {
    public static final String c = "Unity";
    public static final String d = "Flutter";
    public static final String e = "com.google.firebase.crashlytics.unity_version";
    public static final String f = "flutter_assets/NOTICES.Z";
    public final Context a;

    @l1b
    public b b = null;

    public class b {

        @l1b
        public final String a;

        @l1b
        public final String b;

        private b() {
            int resourcesIdentifier = pc2.getResourcesIdentifier(b14.this.a, b14.e, svg.b.e);
            if (resourcesIdentifier == 0) {
                if (!b14.this.assetFileExists(b14.f)) {
                    this.a = null;
                    this.b = null;
                    return;
                } else {
                    this.a = b14.d;
                    this.b = null;
                    w59.getLogger().v("Development platform is: Flutter");
                    return;
                }
            }
            this.a = b14.c;
            String string = b14.this.a.getResources().getString(resourcesIdentifier);
            this.b = string;
            w59.getLogger().v("Unity Editor version is: " + string);
        }
    }

    public b14(Context context) {
        this.a = context;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean assetFileExists(String str) {
        if (this.a.getAssets() == null) {
            return false;
        }
        try {
            InputStream inputStreamOpen = this.a.getAssets().open(str);
            if (inputStreamOpen == null) {
                return true;
            }
            inputStreamOpen.close();
            return true;
        } catch (IOException unused) {
            return false;
        }
    }

    private b initDevelopmentPlatform() {
        if (this.b == null) {
            this.b = new b();
        }
        return this.b;
    }

    public static boolean isUnity(Context context) {
        return pc2.getResourcesIdentifier(context, e, svg.b.e) != 0;
    }

    @l1b
    public String getDevelopmentPlatform() {
        return initDevelopmentPlatform().a;
    }

    @l1b
    public String getDevelopmentPlatformVersion() {
        return initDevelopmentPlatform().b;
    }
}
