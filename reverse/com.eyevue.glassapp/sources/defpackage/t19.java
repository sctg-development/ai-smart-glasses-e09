package defpackage;

import android.os.Build;
import android.os.LocaleList;
import java.util.Locale;

/* JADX INFO: loaded from: classes.dex */
public final class t19 {
    public static final t19 b = create(new Locale[0]);
    public final x19 a;

    @smd(21)
    public static class a {
        public static final Locale[] a = {new Locale(dpg.c, "XA"), new Locale("ar", "XB")};

        private a() {
        }

        @la4
        public static Locale a(String str) {
            return Locale.forLanguageTag(str);
        }

        @la4
        public static boolean b(@kya Locale locale, @kya Locale locale2) {
            if (locale.equals(locale2)) {
                return true;
            }
            if (!locale.getLanguage().equals(locale2.getLanguage()) || isPseudoLocale(locale) || isPseudoLocale(locale2)) {
                return false;
            }
            String strMaximizeAndGetScript = wc7.maximizeAndGetScript(locale);
            if (!strMaximizeAndGetScript.isEmpty()) {
                return strMaximizeAndGetScript.equals(wc7.maximizeAndGetScript(locale2));
            }
            String country = locale.getCountry();
            return country.isEmpty() || country.equals(locale2.getCountry());
        }

        private static boolean isPseudoLocale(Locale locale) {
            for (Locale locale2 : a) {
                if (locale2.equals(locale)) {
                    return true;
                }
            }
            return false;
        }
    }

    @smd(24)
    public static class b {
        private b() {
        }

        @la4
        public static LocaleList a(Locale... localeArr) {
            return new LocaleList(localeArr);
        }

        @la4
        public static LocaleList b() {
            return LocaleList.getAdjustedDefault();
        }

        @la4
        public static LocaleList c() {
            return LocaleList.getDefault();
        }
    }

    private t19(x19 x19Var) {
        this.a = x19Var;
    }

    public static Locale a(String str) {
        if (str.contains("-")) {
            String[] strArrSplit = str.split("-", -1);
            if (strArrSplit.length > 2) {
                return new Locale(strArrSplit[0], strArrSplit[1], strArrSplit[2]);
            }
            if (strArrSplit.length > 1) {
                return new Locale(strArrSplit[0], strArrSplit[1]);
            }
            if (strArrSplit.length == 1) {
                return new Locale(strArrSplit[0]);
            }
        } else {
            if (!str.contains(j43.m)) {
                return new Locale(str);
            }
            String[] strArrSplit2 = str.split(j43.m, -1);
            if (strArrSplit2.length > 2) {
                return new Locale(strArrSplit2[0], strArrSplit2[1], strArrSplit2[2]);
            }
            if (strArrSplit2.length > 1) {
                return new Locale(strArrSplit2[0], strArrSplit2[1]);
            }
            if (strArrSplit2.length == 1) {
                return new Locale(strArrSplit2[0]);
            }
        }
        throw new IllegalArgumentException("Can not parse language tag: [" + str + "]");
    }

    @kya
    public static t19 create(@kya Locale... localeArr) {
        return wrap(b.a(localeArr));
    }

    @kya
    public static t19 forLanguageTags(@l1b String str) {
        if (str == null || str.isEmpty()) {
            return getEmptyLocaleList();
        }
        String[] strArrSplit = str.split(",", -1);
        int length = strArrSplit.length;
        Locale[] localeArr = new Locale[length];
        for (int i = 0; i < length; i++) {
            localeArr[i] = a.a(strArrSplit[i]);
        }
        return create(localeArr);
    }

    @kya
    @x3f(min = 1)
    public static t19 getAdjustedDefault() {
        return wrap(b.b());
    }

    @kya
    @x3f(min = 1)
    public static t19 getDefault() {
        return wrap(b.c());
    }

    @kya
    public static t19 getEmptyLocaleList() {
        return b;
    }

    @smd(21)
    public static boolean matchesLanguageAndScript(@kya Locale locale, @kya Locale locale2) {
        return Build.VERSION.SDK_INT >= 33 ? LocaleList.matchesLanguageAndScript(locale, locale2) : a.b(locale, locale2);
    }

    @smd(24)
    @Deprecated
    public static t19 wrap(Object obj) {
        return wrap((LocaleList) obj);
    }

    public boolean equals(Object obj) {
        return (obj instanceof t19) && this.a.equals(((t19) obj).a);
    }

    @l1b
    public Locale get(int i) {
        return this.a.get(i);
    }

    @l1b
    public Locale getFirstMatch(@kya String[] strArr) {
        return this.a.getFirstMatch(strArr);
    }

    public int hashCode() {
        return this.a.hashCode();
    }

    @nu7(from = -1)
    public int indexOf(@l1b Locale locale) {
        return this.a.indexOf(locale);
    }

    public boolean isEmpty() {
        return this.a.isEmpty();
    }

    @nu7(from = 0)
    public int size() {
        return this.a.size();
    }

    @kya
    public String toLanguageTags() {
        return this.a.toLanguageTags();
    }

    @kya
    public String toString() {
        return this.a.toString();
    }

    @l1b
    public Object unwrap() {
        return this.a.getLocaleList();
    }

    @kya
    @smd(24)
    public static t19 wrap(@kya LocaleList localeList) {
        return new t19(new y19(localeList));
    }
}
