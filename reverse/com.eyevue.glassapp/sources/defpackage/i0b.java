package defpackage;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.provider.Settings;
import android.text.TextUtils;

/* JADX INFO: loaded from: classes5.dex */
public final class i0b {
    public static final String a = "enabled_notification_listeners";

    public static Intent a(@kya Context context) {
        nt.d dVar;
        Intent intent = null;
        if (bw.d()) {
            nt ntVarL = r8c.l(context);
            if (ntVarL == null) {
                dVar = null;
                break;
            }
            dVar = null;
            for (nt.d dVar2 : ntVarL.f) {
                if (TextUtils.equals(dVar2.b, y6c.k)) {
                    if (dVar != null) {
                        dVar = null;
                        break;
                    }
                    dVar = dVar2;
                }
            }
            if (dVar != null) {
                Intent intent2 = new Intent("android.settings.NOTIFICATION_LISTENER_DETAIL_SETTINGS");
                intent2.putExtra("android.provider.extra.NOTIFICATION_LISTENER_COMPONENT_NAME", new ComponentName(context, dVar.a).flattenToString());
                if (r8c.a(context, intent2)) {
                    intent = intent2;
                }
            }
        }
        if (intent == null) {
            intent = bw.m() ? new Intent("android.settings.ACTION_NOTIFICATION_LISTENER_SETTINGS") : new Intent("android.settings.ACTION_NOTIFICATION_LISTENER_SETTINGS");
        }
        return !r8c.a(context, intent) ? c8c.b(context) : intent;
    }

    public static boolean b(@kya Context context) {
        if (!bw.j()) {
            return true;
        }
        String string = Settings.Secure.getString(context.getContentResolver(), "enabled_notification_listeners");
        if (TextUtils.isEmpty(string)) {
            return false;
        }
        for (String str : string.split(j9h.c)) {
            ComponentName componentNameUnflattenFromString = ComponentName.unflattenFromString(str);
            if (componentNameUnflattenFromString != null && TextUtils.equals(componentNameUnflattenFromString.getPackageName(), context.getPackageName())) {
                try {
                    Class.forName(componentNameUnflattenFromString.getClassName());
                    return true;
                } catch (ClassNotFoundException e) {
                    e.printStackTrace();
                }
            }
        }
        return false;
    }
}
