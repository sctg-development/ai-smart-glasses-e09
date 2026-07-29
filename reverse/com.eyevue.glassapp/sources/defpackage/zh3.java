package defpackage;

import android.content.Context;
import com.google.android.material.R;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.Locale;

/* JADX INFO: loaded from: classes4.dex */
public class zh3 {
    private zh3() {
    }

    public static awb<String, String> a(@l1b Long l, @l1b Long l2) {
        return b(l, l2, null);
    }

    public static awb<String, String> b(@l1b Long l, @l1b Long l2, @l1b SimpleDateFormat simpleDateFormat) {
        if (l == null && l2 == null) {
            return awb.create(null, null);
        }
        if (l == null) {
            return awb.create(null, d(l2.longValue(), simpleDateFormat));
        }
        if (l2 == null) {
            return awb.create(d(l.longValue(), simpleDateFormat), null);
        }
        Calendar calendarO = s7h.o();
        Calendar calendarP = s7h.p();
        calendarP.setTimeInMillis(l.longValue());
        Calendar calendarP2 = s7h.p();
        calendarP2.setTimeInMillis(l2.longValue());
        if (simpleDateFormat != null) {
            return awb.create(simpleDateFormat.format(new Date(l.longValue())), simpleDateFormat.format(new Date(l2.longValue())));
        }
        if (calendarP.get(1) == calendarP2.get(1)) {
            return calendarP.get(1) == calendarO.get(1) ? awb.create(g(l.longValue(), Locale.getDefault()), g(l2.longValue(), Locale.getDefault())) : awb.create(g(l.longValue(), Locale.getDefault()), n(l2.longValue(), Locale.getDefault()));
        }
        return awb.create(n(l.longValue(), Locale.getDefault()), n(l2.longValue(), Locale.getDefault()));
    }

    public static String c(long j) {
        return d(j, null);
    }

    public static String d(long j, @l1b SimpleDateFormat simpleDateFormat) {
        if (simpleDateFormat != null) {
            return simpleDateFormat.format(new Date(j));
        }
        return isDateWithinCurrentYear(j) ? f(j) : m(j);
    }

    public static String e(Context context, long j, boolean z, boolean z2, boolean z3) {
        String strJ = j(j);
        if (z) {
            strJ = String.format(context.getString(R.string.mtrl_picker_today_description), strJ);
        }
        if (z2) {
            return String.format(context.getString(R.string.mtrl_picker_start_date_description), strJ);
        }
        return z3 ? String.format(context.getString(R.string.mtrl_picker_end_date_description), strJ) : strJ;
    }

    public static String f(long j) {
        return g(j, Locale.getDefault());
    }

    public static String g(long j, Locale locale) {
        return s7h.b(locale).format(new Date(j));
    }

    public static String h(long j) {
        return i(j, Locale.getDefault());
    }

    public static String i(long j, Locale locale) {
        return s7h.c(locale).format(new Date(j));
    }

    private static boolean isDateWithinCurrentYear(long j) {
        Calendar calendarO = s7h.o();
        Calendar calendarP = s7h.p();
        calendarP.setTimeInMillis(j);
        return calendarO.get(1) == calendarP.get(1);
    }

    public static String j(long j) {
        return isDateWithinCurrentYear(j) ? h(j) : o(j);
    }

    public static String k(Context context, int i) {
        return s7h.o().get(1) == i ? String.format(context.getString(R.string.mtrl_picker_navigate_to_current_year_description), Integer.valueOf(i)) : String.format(context.getString(R.string.mtrl_picker_navigate_to_year_description), Integer.valueOf(i));
    }

    public static String l(long j) {
        return s7h.t(Locale.getDefault()).format(new Date(j));
    }

    public static String m(long j) {
        return n(j, Locale.getDefault());
    }

    public static String n(long j, Locale locale) {
        return s7h.r(locale).format(new Date(j));
    }

    public static String o(long j) {
        return p(j, Locale.getDefault());
    }

    public static String p(long j, Locale locale) {
        return s7h.s(locale).format(new Date(j));
    }
}
