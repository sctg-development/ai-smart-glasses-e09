package defpackage;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;

/* JADX INFO: loaded from: classes6.dex */
public final class i8c {
    public static Intent a(Context context) {
        Intent intent = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
        intent.setData(Uri.parse("package:" + context.getPackageName()));
        return intent;
    }

    public static Intent b(Context context) {
        Intent intent;
        if (s8c.f()) {
            intent = new Intent("android.settings.MANAGE_UNKNOWN_APP_SOURCES");
            intent.setData(Uri.parse("package:" + context.getPackageName()));
        } else {
            intent = null;
        }
        return (intent == null || !s8c.b(context, intent)) ? a(context) : intent;
    }

    public static Intent c(Context context) {
        Intent intent;
        if (s8c.f()) {
            intent = new Intent("android.settings.APP_NOTIFICATION_SETTINGS");
            intent.putExtra("android.provider.extra.APP_PACKAGE", context.getPackageName());
        } else {
            intent = null;
        }
        return (intent == null || !s8c.b(context, intent)) ? a(context) : intent;
    }

    public static Intent d(Context context) {
        Intent intent;
        if (s8c.d()) {
            intent = new Intent("android.settings.action.MANAGE_WRITE_SETTINGS");
            intent.setData(Uri.parse("package:" + context.getPackageName()));
        } else {
            intent = null;
        }
        return (intent == null || !s8c.b(context, intent)) ? a(context) : intent;
    }

    public static Intent e(Context context) {
        Intent intent = s8c.c() ? new Intent("android.settings.MANAGE_ALL_FILES_ACCESS_PERMISSION") : null;
        return (intent == null || !s8c.b(context, intent)) ? a(context) : intent;
    }

    public static Intent f(Context context) {
        Intent intent;
        if (s8c.d()) {
            intent = new Intent("android.settings.action.MANAGE_OVERLAY_PERMISSION");
            intent.setData(Uri.parse("package:" + context.getPackageName()));
        } else {
            intent = null;
        }
        return (intent == null || !s8c.b(context, intent)) ? a(context) : intent;
    }
}
