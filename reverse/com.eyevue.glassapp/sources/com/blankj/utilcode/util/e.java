package com.blankj.utilcode.util;

import android.app.Activity;
import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.text.TextUtils;
import android.util.Log;
import defpackage.kya;
import defpackage.l1b;
import java.util.Iterator;
import java.util.Locale;

/* JADX INFO: loaded from: classes3.dex */
public class e {
    public static final String a = "KEY_LOCALE";
    public static final String b = "VALUE_FOLLOW_SYSTEM";

    public static class a implements l.b<Boolean> {
        public final /* synthetic */ boolean a;

        public a(boolean z) {
            this.a = z;
        }

        @Override // com.blankj.utilcode.util.l.b
        public void accept(Boolean bool) {
            if (bool.booleanValue()) {
                e.restart(this.a);
            } else {
                n.O0();
            }
        }
    }

    public static class b implements Runnable {
        public final /* synthetic */ Locale a;
        public final /* synthetic */ int b;
        public final /* synthetic */ l.b c;

        public b(Locale locale, int i, l.b bVar) {
            this.a = locale;
            this.b = i;
            this.c = bVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            e.c(this.a, this.b + 1, this.c);
        }
    }

    private e() {
        throw new UnsupportedOperationException("u can't instantiate me...");
    }

    public static void applyLanguage(@kya Locale locale) {
        if (locale == null) {
            throw new NullPointerException("Argument 'locale' of type Locale (#0 out of 1, zero-based) is marked by @androidx.annotation.NonNull but got null for it");
        }
        applyLanguage(locale, false);
    }

    private static void applyLanguageReal(Locale locale, boolean z) {
        if (locale == null) {
            n.c0().put(a, b, true);
        } else {
            n.c0().put(a, locale2String(locale), true);
        }
        if (locale == null) {
            locale = getLocal(Resources.getSystem().getConfiguration());
        }
        updateAppContextLanguage(locale, new a(z));
    }

    public static void applySystemLanguage() {
        applySystemLanguage(false);
    }

    public static Context attachBaseContext(Context context) {
        Locale localeString2Locale;
        String string = n.c0().getString(a);
        if (TextUtils.isEmpty(string) || b.equals(string) || (localeString2Locale = string2Locale(string)) == null) {
            return context;
        }
        Configuration configuration = context.getResources().getConfiguration();
        setLocal(configuration, localeString2Locale);
        return context.createConfigurationContext(configuration);
    }

    public static void b(Activity activity) {
        String string = n.c0().getString(a);
        if (TextUtils.isEmpty(string)) {
            return;
        }
        Locale local = b.equals(string) ? getLocal(Resources.getSystem().getConfiguration()) : string2Locale(string);
        if (local == null) {
            return;
        }
        updateConfiguration(activity, local);
        updateConfiguration(l.getApp(), local);
    }

    public static void c(Locale locale, int i, l.b<Boolean> bVar) {
        Resources resources = l.getApp().getResources();
        Configuration configuration = resources.getConfiguration();
        Locale local = getLocal(configuration);
        setLocal(configuration, locale);
        l.getApp().getResources().updateConfiguration(configuration, resources.getDisplayMetrics());
        if (bVar == null) {
            return;
        }
        if (isSameLocale(local, locale)) {
            bVar.accept(Boolean.TRUE);
        } else if (i < 20) {
            n.T0(new b(locale, i, bVar), 16L);
        } else {
            Log.e("LanguageUtils", "appLocal didn't update.");
            bVar.accept(Boolean.FALSE);
        }
    }

    public static Locale getAppContextLanguage() {
        return getContextLanguage(l.getApp());
    }

    public static Locale getAppliedLanguage() {
        String string = n.c0().getString(a);
        if (TextUtils.isEmpty(string) || b.equals(string)) {
            return null;
        }
        return string2Locale(string);
    }

    public static Locale getContextLanguage(Context context) {
        return getLocal(context.getResources().getConfiguration());
    }

    private static Locale getLocal(Configuration configuration) {
        return configuration.getLocales().get(0);
    }

    public static Locale getSystemLanguage() {
        return getLocal(Resources.getSystem().getConfiguration());
    }

    public static boolean isAppliedLanguage() {
        return getAppliedLanguage() != null;
    }

    private static boolean isRightFormatLocalStr(String str) {
        int i = 0;
        for (char c : str.toCharArray()) {
            if (c == '$') {
                if (i >= 1) {
                    return false;
                }
                i++;
            }
        }
        return i == 1;
    }

    private static boolean isSameLocale(Locale locale, Locale locale2) {
        return n.z(locale2.getLanguage(), locale.getLanguage()) && n.z(locale2.getCountry(), locale.getCountry());
    }

    private static String locale2String(Locale locale) {
        return locale.getLanguage() + "$" + locale.getCountry();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void restart(boolean z) {
        if (z) {
            n.O0();
            return;
        }
        Iterator<Activity> it = n.I().iterator();
        while (it.hasNext()) {
            it.next().recreate();
        }
    }

    private static void setLocal(Configuration configuration, Locale locale) {
        configuration.setLocale(locale);
    }

    private static Locale string2Locale(String str) {
        Locale localeString2LocaleReal = string2LocaleReal(str);
        if (localeString2LocaleReal == null) {
            Log.e("LanguageUtils", "The string of " + str + " is not in the correct format.");
            n.c0().remove(a);
        }
        return localeString2LocaleReal;
    }

    private static Locale string2LocaleReal(String str) {
        if (!isRightFormatLocalStr(str)) {
            return null;
        }
        try {
            int iIndexOf = str.indexOf("$");
            return new Locale(str.substring(0, iIndexOf), str.substring(iIndexOf + 1));
        } catch (Exception unused) {
            return null;
        }
    }

    public static void updateAppContextLanguage(@kya Locale locale, @l1b l.b<Boolean> bVar) {
        if (locale == null) {
            throw new NullPointerException("Argument 'destLocale' of type Locale (#0 out of 2, zero-based) is marked by @androidx.annotation.NonNull but got null for it");
        }
        c(locale, 0, bVar);
    }

    private static void updateConfiguration(Context context, Locale locale) {
        Resources resources = context.getResources();
        Configuration configuration = resources.getConfiguration();
        setLocal(configuration, locale);
        resources.updateConfiguration(configuration, resources.getDisplayMetrics());
    }

    public static void applySystemLanguage(boolean z) {
        applyLanguageReal(null, z);
    }

    public static boolean isAppliedLanguage(@kya Locale locale) {
        if (locale == null) {
            throw new NullPointerException("Argument 'locale' of type Locale (#0 out of 1, zero-based) is marked by @androidx.annotation.NonNull but got null for it");
        }
        Locale appliedLanguage = getAppliedLanguage();
        if (appliedLanguage == null) {
            return false;
        }
        return isSameLocale(locale, appliedLanguage);
    }

    public static void applyLanguage(@kya Locale locale, boolean z) {
        if (locale != null) {
            applyLanguageReal(locale, z);
            return;
        }
        throw new NullPointerException("Argument 'locale' of type Locale (#0 out of 2, zero-based) is marked by @androidx.annotation.NonNull but got null for it");
    }
}
