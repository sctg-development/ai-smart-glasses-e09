package defpackage;

import android.content.Context;
import android.content.Intent;
import android.provider.Settings;

/* JADX INFO: loaded from: classes5.dex */
public final class awh {
    public static final String a = "OP_SYSTEM_ALERT_WINDOW";
    public static final int b = 24;

    public static Intent a(@kya Context context) {
        if (bw.n()) {
            if (bw.d() && xbc.f() && xbc.g()) {
                return jef.a(c8c.g(context), c8c.b(context));
            }
            Intent intent = new Intent("android.settings.action.MANAGE_OVERLAY_PERMISSION");
            intent.setData(r8c.m(context));
            return r8c.a(context, intent) ? intent : c8c.b(context);
        }
        if (xbc.c()) {
            return jef.a(c8c.e(context), c8c.b(context));
        }
        if (xbc.f()) {
            return jef.a(xbc.g() ? c8c.h(context) : null, c8c.b(context));
        }
        if (xbc.b()) {
            return jef.a(c8c.d(context), c8c.b(context));
        }
        if (xbc.i()) {
            return jef.a(c8c.m(context), c8c.b(context));
        }
        return xbc.h() ? jef.a(c8c.j(context), c8c.b(context)) : c8c.b(context);
    }

    public static boolean b(@kya Context context) {
        if (bw.n()) {
            return Settings.canDrawOverlays(context);
        }
        if (bw.k()) {
            return r8c.e(context, a, 24);
        }
        return true;
    }
}
