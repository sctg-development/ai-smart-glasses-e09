package defpackage;

import android.icu.util.ULocale;
import android.util.Log;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Locale;

/* JADX INFO: loaded from: classes.dex */
public final class wc7 {
    public static final String a = "ICUCompat";
    public static Method b;
    public static Method c;

    @smd(21)
    public static class a {
        private a() {
        }

        @la4
        public static String a(Locale locale) {
            return locale.getScript();
        }
    }

    @smd(24)
    public static class b {
        private b() {
        }

        @la4
        public static ULocale a(Object obj) {
            return ULocale.addLikelySubtags((ULocale) obj);
        }

        @la4
        public static ULocale b(Locale locale) {
            return ULocale.forLocale(locale);
        }

        @la4
        public static String c(Object obj) {
            return ((ULocale) obj).getScript();
        }
    }

    private wc7() {
    }

    @nrf({"BanUncheckedReflection"})
    private static String addLikelySubtagsBelowApi21(Locale locale) {
        String string = locale.toString();
        try {
            Method method = c;
            if (method != null) {
                return (String) method.invoke(null, string);
            }
        } catch (IllegalAccessException e) {
            Log.w(a, e);
        } catch (InvocationTargetException e2) {
            Log.w(a, e2);
        }
        return string;
    }

    @nrf({"BanUncheckedReflection"})
    private static String getScriptBelowApi21(String str) {
        try {
            Method method = b;
            if (method != null) {
                return (String) method.invoke(null, str);
            }
        } catch (IllegalAccessException e) {
            Log.w(a, e);
        } catch (InvocationTargetException e2) {
            Log.w(a, e2);
        }
        return null;
    }

    @l1b
    public static String maximizeAndGetScript(@kya Locale locale) {
        return b.c(b.a(b.b(locale)));
    }
}
