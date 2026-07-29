package defpackage;

import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.text.TextUtils;
import android.util.Log;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Locale;
import java.util.Set;

/* JADX INFO: loaded from: classes4.dex */
public class nh8 {
    public static final String a = "file:///android_asset/simplify_manual_";
    public static final String b = ".html";
    public static final Set<String> c = new HashSet(Arrays.asList("zh", dpg.d, dpg.g, dpg.l, dpg.f, dpg.i, dpg.h, dpg.c));

    public static final void changeLanguage(Context context, String language, String country) {
        if (context == null || TextUtils.isEmpty(language)) {
            return;
        }
        Resources resources = context.getResources();
        Configuration configuration = resources.getConfiguration();
        if (language.equals("zh_TW")) {
            configuration.locale = Locale.TAIWAN;
            kxd.getInstance().putBoolean("IS_FOLLOW_SYSTEM", false);
        } else if (language.equals("default")) {
            configuration.locale = Resources.getSystem().getConfiguration().locale;
            kxd.getInstance().putBoolean("IS_FOLLOW_SYSTEM", true);
        } else if (language.equals("ms_MY")) {
            configuration.locale = new Locale("ms", "MY");
            kxd.getInstance().putBoolean("IS_FOLLOW_SYSTEM", false);
        } else {
            configuration.locale = new Locale(language, country);
            kxd.getInstance().putBoolean("IS_FOLLOW_SYSTEM", false);
        }
        configuration.setLocale(configuration.locale);
        StringBuilder sb = new StringBuilder();
        sb.append(" config.locale -=");
        sb.append(configuration.locale);
        resources.updateConfiguration(configuration, resources.getDisplayMetrics());
        kxd.getInstance().putString("CURRENT_LANGUAGE", language);
        kxd.getInstance().putString("CURRENT_COUNTRY", country);
        kxd.getInstance().putString(kxd.b.p, configuration.locale.toString());
    }

    public static String generateDefaultUrl(Context context) {
        return generateUrl(dpg.c);
    }

    public static String generateUrl(String language) {
        return "file:///android_asset/simplify_manual_en.html";
    }

    public static void setLanguage(Context activity) {
        if (kxd.getInstance().getBoolean("IS_FOLLOW_SYSTEM", false)) {
            return;
        }
        String string = kxd.getInstance().getString("CURRENT_COUNTRY");
        String string2 = kxd.getInstance().getString("CURRENT_LANGUAGE");
        changeLanguage(activity, string2, string);
        Log.e("ContentValues", "setLanguage: " + string + "," + string2);
    }
}
