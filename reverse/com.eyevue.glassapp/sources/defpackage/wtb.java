package defpackage;

import android.content.ComponentName;
import android.content.Context;
import androidx.mediarouter.media.c;

/* JADX INFO: loaded from: classes3.dex */
public class wtb {
    public static final String a = u59.tagWithPrefix("PackageManagerHelper");

    private wtb() {
    }

    public static boolean isComponentExplicitlyEnabled(Context context, Class<?> klazz) {
        return isComponentExplicitlyEnabled(context, klazz.getName());
    }

    public static void setComponentEnabled(@kya Context context, @kya Class<?> klazz, boolean enabled) {
        try {
            context.getPackageManager().setComponentEnabledSetting(new ComponentName(context, klazz.getName()), enabled ? 1 : 2, 1);
            u59.get().debug(a, String.format("%s %s", klazz.getName(), enabled ? c.i : "disabled"), new Throwable[0]);
        } catch (Exception e) {
            u59.get().debug(a, String.format("%s could not be %s", klazz.getName(), enabled ? c.i : "disabled"), e);
        }
    }

    public static boolean isComponentExplicitlyEnabled(Context context, String className) {
        return context.getPackageManager().getComponentEnabledSetting(new ComponentName(context, className)) == 1;
    }
}
