package defpackage;

import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.text.TextUtils;
import java.util.Locale;

/* JADX INFO: loaded from: classes5.dex */
public class mh8 {
    public static gd7 a = null;
    public static final String b = "CURRENT_LANGUAGE";
    public static final String c = "CURRENT_COUNTRY";
    public static final String d = "IS_FOLLOW_SYSTEM";

    public static void changeLanguage(Context context, String str, String str2) {
        Locale locale;
        if (context == null || TextUtils.isEmpty(str) || a == null) {
            return;
        }
        Resources resources = context.getResources();
        Configuration configuration = resources.getConfiguration();
        str.hashCode();
        switch (str) {
            case "es_MX":
                locale = new Locale(dpg.g, "MX");
                a.putBoolean("IS_FOLLOW_SYSTEM", false);
                break;
            case "ms_MY":
                locale = new Locale("ms", "MY");
                a.putBoolean("IS_FOLLOW_SYSTEM", false);
                break;
            case "ms_SG":
                locale = new Locale("ms", "SG");
                a.putBoolean("IS_FOLLOW_SYSTEM", false);
                break;
            case "zh_TW":
                locale = Locale.TAIWAN;
                a.putBoolean("IS_FOLLOW_SYSTEM", false);
                break;
            case "default":
                Locale locale2 = Resources.getSystem().getConfiguration().locale;
                a.putBoolean("IS_FOLLOW_SYSTEM", true);
                locale = locale2;
                break;
            default:
                locale = new Locale(str, str2);
                a.putBoolean("IS_FOLLOW_SYSTEM", false);
                break;
        }
        configuration.setLocale(locale);
        resources.updateConfiguration(configuration, resources.getDisplayMetrics());
        a.putString("CURRENT_LANGUAGE", str);
        a.putString("CURRENT_COUNTRY", str2);
    }

    public static void setLanguage(Context context) {
        gd7 gd7Var = a;
        if (gd7Var == null || gd7Var.getBoolean("IS_FOLLOW_SYSTEM", false)) {
            return;
        }
        changeLanguage(context, a.getString("CURRENT_LANGUAGE", ""), a.getString("CURRENT_COUNTRY", ""));
    }

    public static void setStorage(gd7 gd7Var) {
        a = gd7Var;
    }
}
