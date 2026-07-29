package androidx.media;

import android.content.ComponentName;
import android.content.ContentResolver;
import android.content.Context;
import android.content.pm.PackageManager;
import android.provider.Settings;
import android.text.TextUtils;
import defpackage.j9h;
import defpackage.kya;
import defpackage.w3b;

/* JADX INFO: loaded from: classes3.dex */
public class e implements b.a {
    public static final String c = "MediaSessionManager";
    public static final boolean d = b.c;
    public static final String e = "android.permission.STATUS_BAR_SERVICE";
    public static final String f = "android.permission.MEDIA_CONTENT_CONTROL";
    public static final String g = "enabled_notification_listeners";
    public Context a;
    public ContentResolver b;

    public static class a implements b.c {
        public String a;
        public int b;
        public int c;

        public a(String str, int i, int i2) {
            this.a = str;
            this.b = i;
            this.c = i2;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            if (this.b < 0 || aVar.b < 0) {
                return TextUtils.equals(this.a, aVar.a) && this.c == aVar.c;
            }
            return TextUtils.equals(this.a, aVar.a) && this.b == aVar.b && this.c == aVar.c;
        }

        @Override // androidx.media.b.c
        public String getPackageName() {
            return this.a;
        }

        @Override // androidx.media.b.c
        public int getPid() {
            return this.b;
        }

        @Override // androidx.media.b.c
        public int getUid() {
            return this.c;
        }

        public int hashCode() {
            return w3b.hash(this.a, Integer.valueOf(this.c));
        }
    }

    public e(Context context) {
        this.a = context;
        this.b = context.getContentResolver();
    }

    private boolean isPermissionGranted(b.c cVar, String str) {
        if (cVar.getPid() < 0) {
            return this.a.getPackageManager().checkPermission(str, cVar.getPackageName()) == 0;
        }
        return this.a.checkPermission(str, cVar.getPid(), cVar.getUid()) == 0;
    }

    public boolean a(@kya b.c cVar) {
        String string = Settings.Secure.getString(this.b, "enabled_notification_listeners");
        if (string != null) {
            for (String str : string.split(j9h.c)) {
                ComponentName componentNameUnflattenFromString = ComponentName.unflattenFromString(str);
                if (componentNameUnflattenFromString != null && componentNameUnflattenFromString.getPackageName().equals(cVar.getPackageName())) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // androidx.media.b.a
    public Context getContext() {
        return this.a;
    }

    @Override // androidx.media.b.a
    public boolean isTrustedForMediaControl(@kya b.c cVar) {
        try {
            if (this.a.getPackageManager().getApplicationInfo(cVar.getPackageName(), 0) == null) {
                return false;
            }
            return isPermissionGranted(cVar, e) || isPermissionGranted(cVar, f) || cVar.getUid() == 1000 || a(cVar);
        } catch (PackageManager.NameNotFoundException unused) {
            if (d) {
                StringBuilder sb = new StringBuilder();
                sb.append("Package ");
                sb.append(cVar.getPackageName());
                sb.append(" doesn't exist");
            }
            return false;
        }
    }
}
