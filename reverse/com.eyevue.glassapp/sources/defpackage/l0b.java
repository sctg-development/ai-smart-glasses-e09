package defpackage;

import android.app.NotificationManager;
import android.content.Context;
import android.content.Intent;

/* JADX INFO: loaded from: classes5.dex */
public final class l0b {
    public static final String a = "OP_POST_NOTIFICATION";
    public static final int b = 11;

    public static Intent a(@kya Context context) {
        Intent intent;
        if (bw.q()) {
            intent = new Intent("android.settings.APP_NOTIFICATION_SETTINGS");
            intent.putExtra("android.provider.extra.APP_PACKAGE", context.getPackageName());
        } else if (bw.l()) {
            intent = new Intent();
            intent.setAction("android.settings.APP_NOTIFICATION_SETTINGS");
            intent.putExtra("app_package", context.getPackageName());
            intent.putExtra("app_uid", context.getApplicationInfo().uid);
        } else {
            intent = null;
        }
        return !r8c.a(context, intent) ? c8c.b(context) : intent;
    }

    public static boolean b(@kya Context context) {
        if (bw.o()) {
            return ((NotificationManager) context.getSystemService(NotificationManager.class)).areNotificationsEnabled();
        }
        if (bw.k()) {
            return r8c.e(context, a, 11);
        }
        return true;
    }
}
