package defpackage;

import android.content.res.Resources;
import android.icu.text.DateFormat;
import android.icu.text.DisplayContext;
import com.blankj.utilcode.util.f;
import com.google.android.material.R;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Locale;
import java.util.TimeZone;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes4.dex */
public class s7h {
    public static final String a = "UTC";
    public static AtomicReference<obg> b = new AtomicReference<>();

    private s7h() {
    }

    public static long a(long j) {
        Calendar calendarP = p();
        calendarP.setTimeInMillis(j);
        return d(calendarP).getTimeInMillis();
    }

    @pxf(24)
    public static DateFormat b(Locale locale) {
        return getAndroidFormat("MMMd", locale);
    }

    @pxf(24)
    public static DateFormat c(Locale locale) {
        return getAndroidFormat("MMMEd", locale);
    }

    public static Calendar d(Calendar calendar) {
        Calendar calendarQ = q(calendar);
        Calendar calendarP = p();
        calendarP.set(calendarQ.get(1), calendarQ.get(2), calendarQ.get(5));
        return calendarP;
    }

    public static SimpleDateFormat e() {
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat(((SimpleDateFormat) java.text.DateFormat.getDateInstance(3, Locale.getDefault())).toPattern().replaceAll("\\s+", ""), Locale.getDefault());
        simpleDateFormat.setTimeZone(getTimeZone());
        simpleDateFormat.setLenient(false);
        return simpleDateFormat;
    }

    public static String f(Resources resources, SimpleDateFormat simpleDateFormat) {
        String pattern = simpleDateFormat.toPattern();
        String string = resources.getString(R.string.mtrl_picker_text_input_year_abbr);
        String string2 = resources.getString(R.string.mtrl_picker_text_input_month_abbr);
        String string3 = resources.getString(R.string.mtrl_picker_text_input_day_abbr);
        if (pattern.replaceAll("[^y]", "").length() == 1) {
            pattern = pattern.replace("y", "yyyy");
        }
        return pattern.replace("d", string3).replace("M", string2).replace("y", string);
    }

    private static int findCharactersInDateFormatPattern(@kya String str, @kya String str2, int i, int i2) {
        while (i2 >= 0 && i2 < str.length() && str2.indexOf(str.charAt(i2)) == -1) {
            if (str.charAt(i2) == '\'') {
                do {
                    i2 += i;
                    if (i2 < 0 || i2 >= str.length()) {
                        break;
                    }
                } while (str.charAt(i2) != '\'');
            }
            i2 += i;
        }
        return i2;
    }

    public static java.text.DateFormat g() {
        return h(Locale.getDefault());
    }

    @pxf(24)
    private static DateFormat getAndroidFormat(String str, Locale locale) {
        DateFormat instanceForSkeleton = DateFormat.getInstanceForSkeleton(str, locale);
        instanceForSkeleton.setTimeZone(getUtcAndroidTimeZone());
        instanceForSkeleton.setContext(DisplayContext.CAPITALIZATION_FOR_STANDALONE);
        return instanceForSkeleton;
    }

    private static java.text.DateFormat getFormat(int i, Locale locale) {
        java.text.DateFormat dateInstance = java.text.DateFormat.getDateInstance(i, locale);
        dateInstance.setTimeZone(getTimeZone());
        return dateInstance;
    }

    private static SimpleDateFormat getSimpleFormat(String str, Locale locale) {
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat(str, locale);
        simpleDateFormat.setTimeZone(getTimeZone());
        return simpleDateFormat;
    }

    private static TimeZone getTimeZone() {
        return TimeZone.getTimeZone(a);
    }

    @pxf(24)
    private static android.icu.util.TimeZone getUtcAndroidTimeZone() {
        return android.icu.util.TimeZone.getTimeZone(a);
    }

    public static java.text.DateFormat h(Locale locale) {
        return getFormat(0, locale);
    }

    public static java.text.DateFormat i() {
        return j(Locale.getDefault());
    }

    public static java.text.DateFormat j(Locale locale) {
        return getFormat(2, locale);
    }

    public static java.text.DateFormat k() {
        return l(Locale.getDefault());
    }

    public static java.text.DateFormat l(Locale locale) {
        SimpleDateFormat simpleDateFormat = (SimpleDateFormat) j(locale);
        simpleDateFormat.applyPattern(removeYearFromDateFormatPattern(simpleDateFormat.toPattern()));
        return simpleDateFormat;
    }

    public static SimpleDateFormat m(String str) {
        return getSimpleFormat(str, Locale.getDefault());
    }

    public static obg n() {
        obg obgVar = b.get();
        return obgVar == null ? obg.e() : obgVar;
    }

    public static Calendar o() {
        Calendar calendarC = n().c();
        calendarC.set(11, 0);
        calendarC.set(12, 0);
        calendarC.set(13, 0);
        calendarC.set(14, 0);
        calendarC.setTimeZone(getTimeZone());
        return calendarC;
    }

    public static Calendar p() {
        return q(null);
    }

    public static Calendar q(@l1b Calendar calendar) {
        Calendar calendar2 = Calendar.getInstance(getTimeZone());
        if (calendar == null) {
            calendar2.clear();
        } else {
            calendar2.setTimeInMillis(calendar.getTimeInMillis());
        }
        return calendar2;
    }

    @pxf(24)
    public static DateFormat r(Locale locale) {
        return getAndroidFormat("yMMMd", locale);
    }

    @kya
    private static String removeYearFromDateFormatPattern(@kya String str) {
        int iFindCharactersInDateFormatPattern = findCharactersInDateFormatPattern(str, "yY", 1, 0);
        if (iFindCharactersInDateFormatPattern >= str.length()) {
            return str;
        }
        String str2 = "EMd";
        int iFindCharactersInDateFormatPattern2 = findCharactersInDateFormatPattern(str, "EMd", 1, iFindCharactersInDateFormatPattern);
        if (iFindCharactersInDateFormatPattern2 < str.length()) {
            str2 = "EMd,";
        }
        return str.replace(str.substring(findCharactersInDateFormatPattern(str, str2, -1, iFindCharactersInDateFormatPattern) + 1, iFindCharactersInDateFormatPattern2), f.z).trim();
    }

    @pxf(24)
    public static DateFormat s(Locale locale) {
        return getAndroidFormat("yMMMEd", locale);
    }

    @pxf(24)
    public static DateFormat t(Locale locale) {
        return getAndroidFormat("yMMMM", locale);
    }

    public static void u(@l1b obg obgVar) {
        b.set(obgVar);
    }
}
