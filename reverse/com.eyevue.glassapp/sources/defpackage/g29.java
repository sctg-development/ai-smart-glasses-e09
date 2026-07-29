package defpackage;

import android.icu.number.NumberFormatter;
import android.icu.number.UnlocalizedNumberFormatter;
import android.icu.text.DateFormat;
import android.icu.text.DateTimePatternGenerator;
import android.icu.util.Calendar;
import android.icu.util.MeasureUnit;
import android.os.Build;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.Arrays;
import java.util.Locale;

/* JADX INFO: loaded from: classes.dex */
@smd(21)
public final class g29 {
    public static final String a = "g29";
    public static final String[] b = {"BS", "BZ", "KY", "PR", "PW", "US"};

    public static /* synthetic */ class a {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[DateFormat.HourCycle.values().length];
            a = iArr;
            try {
                iArr[DateFormat.HourCycle.HOUR_CYCLE_11.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[DateFormat.HourCycle.HOUR_CYCLE_12.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                a[DateFormat.HourCycle.HOUR_CYCLE_23.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                a[DateFormat.HourCycle.HOUR_CYCLE_24.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    @smd(24)
    public static class b {
        private b() {
        }

        @la4
        public static String a(@kya Locale locale) {
            return Calendar.getInstance(locale).getType();
        }

        @la4
        public static Locale b() {
            return Locale.getDefault(Locale.Category.FORMAT);
        }
    }

    @smd(33)
    public static class c {
        private c() {
        }

        @la4
        public static String a(@kya Locale locale) {
            return getHourCycleType(DateTimePatternGenerator.getInstance(locale).getDefaultHourCycle());
        }

        @la4
        public static String b(@kya Locale locale) {
            String identifier = ((UnlocalizedNumberFormatter) ((UnlocalizedNumberFormatter) NumberFormatter.with().usage("weather")).unit(MeasureUnit.CELSIUS)).locale(locale).format(1L).getOutputUnit().getIdentifier();
            return identifier.startsWith(g.c) ? g.c : identifier;
        }

        private static String getHourCycleType(DateFormat.HourCycle hourCycle) {
            int i = a.a[hourCycle.ordinal()];
            if (i == 1) {
                return f.b;
            }
            if (i == 2) {
                return f.c;
            }
            if (i != 3) {
                return i != 4 ? "" : f.e;
            }
            return f.d;
        }
    }

    public static class d {
        public static final String a = "ca";
        public static final String b = "chinese";
        public static final String c = "dangi";
        public static final String d = "gregorian";
        public static final String e = "hebrew";
        public static final String f = "indian";
        public static final String g = "islamic";
        public static final String h = "islamic-civil";
        public static final String i = "islamic-rgsa";
        public static final String j = "islamic-tbla";
        public static final String k = "islamic-umalqura";
        public static final String l = "persian";
        public static final String m = "";

        @fpd({fpd.a.LIBRARY})
        @Retention(RetentionPolicy.SOURCE)
        public @interface a {
        }

        private d() {
        }
    }

    public static class e {
        public static final String a = "fw";
        public static final String b = "sun";
        public static final String c = "mon";
        public static final String d = "tue";
        public static final String e = "wed";
        public static final String f = "thu";
        public static final String g = "fri";
        public static final String h = "sat";
        public static final String i = "";

        @fpd({fpd.a.LIBRARY})
        @Retention(RetentionPolicy.SOURCE)
        public @interface a {
        }

        private e() {
        }
    }

    public static class f {
        public static final String a = "hc";
        public static final String b = "h11";
        public static final String c = "h12";
        public static final String d = "h23";
        public static final String e = "h24";
        public static final String f = "";

        @fpd({fpd.a.LIBRARY})
        @Retention(RetentionPolicy.SOURCE)
        public @interface a {
        }

        private f() {
        }
    }

    public static class g {
        public static final String a = "mu";
        public static final String b = "celsius";
        public static final String c = "fahrenhe";
        public static final String d = "kelvin";
        public static final String e = "";

        @fpd({fpd.a.LIBRARY})
        @Retention(RetentionPolicy.SOURCE)
        public @interface a {
        }

        private g() {
        }
    }

    private g29() {
    }

    private static String getBaseFirstDayOfWeek(@kya Locale locale) {
        return getStringOfFirstDayOfWeek(java.util.Calendar.getInstance(locale).getFirstDayOfWeek());
    }

    private static String getBaseHourCycle(@kya Locale locale) {
        return android.text.format.DateFormat.getBestDateTimePattern(locale, "jm").contains("H") ? f.d : f.c;
    }

    @kya
    public static String getCalendarType() {
        return getCalendarType(true);
    }

    private static Locale getDefaultLocale() {
        return Locale.getDefault();
    }

    @kya
    public static String getFirstDayOfWeek() {
        return getFirstDayOfWeek(true);
    }

    @kya
    public static String getHourCycle() {
        return getHourCycle(true);
    }

    private static String getStringOfFirstDayOfWeek(int i) {
        return (i < 1 || i > 7) ? "" : new String[]{e.b, e.c, e.d, e.e, e.f, e.g, e.h}[i - 1];
    }

    private static String getTemperatureHardCoded(Locale locale) {
        return Arrays.binarySearch(b, locale.getCountry()) >= 0 ? g.c : g.b;
    }

    @kya
    public static String getTemperatureUnit() {
        return getTemperatureUnit(true);
    }

    private static String getUnicodeLocaleType(String str, String str2, Locale locale, boolean z) {
        String unicodeLocaleType = locale.getUnicodeLocaleType(str);
        if (unicodeLocaleType != null) {
            return unicodeLocaleType;
        }
        if (z) {
            return null;
        }
        return str2;
    }

    @kya
    public static String getCalendarType(@kya Locale locale) {
        return getCalendarType(locale, true);
    }

    @kya
    public static String getFirstDayOfWeek(@kya Locale locale) {
        return getFirstDayOfWeek(locale, true);
    }

    @kya
    public static String getHourCycle(@kya Locale locale) {
        return getHourCycle(locale, true);
    }

    @kya
    public static String getTemperatureUnit(@kya Locale locale) {
        return getTemperatureUnit(locale, true);
    }

    @kya
    public static String getCalendarType(boolean z) {
        return getCalendarType(b.b(), z);
    }

    @kya
    public static String getFirstDayOfWeek(boolean z) {
        return getFirstDayOfWeek(b.b(), z);
    }

    @kya
    public static String getHourCycle(boolean z) {
        return getHourCycle(b.b(), z);
    }

    @kya
    public static String getTemperatureUnit(boolean z) {
        return getTemperatureUnit(b.b(), z);
    }

    @kya
    public static String getCalendarType(@kya Locale locale, boolean z) {
        String unicodeLocaleType = getUnicodeLocaleType(d.a, "", locale, z);
        return unicodeLocaleType != null ? unicodeLocaleType : b.a(locale);
    }

    @kya
    public static String getFirstDayOfWeek(@kya Locale locale, boolean z) {
        String unicodeLocaleType = getUnicodeLocaleType(e.a, "", locale, z);
        return unicodeLocaleType != null ? unicodeLocaleType : getBaseFirstDayOfWeek(locale);
    }

    @kya
    public static String getHourCycle(@kya Locale locale, boolean z) {
        String unicodeLocaleType = getUnicodeLocaleType(f.a, "", locale, z);
        if (unicodeLocaleType != null) {
            return unicodeLocaleType;
        }
        if (Build.VERSION.SDK_INT >= 33) {
            return c.a(locale);
        }
        return getBaseHourCycle(locale);
    }

    @kya
    public static String getTemperatureUnit(@kya Locale locale, boolean z) {
        String unicodeLocaleType = getUnicodeLocaleType(g.a, "", locale, z);
        if (unicodeLocaleType != null) {
            return unicodeLocaleType;
        }
        if (Build.VERSION.SDK_INT >= 33) {
            return c.b(locale);
        }
        return getTemperatureHardCoded(locale);
    }
}
