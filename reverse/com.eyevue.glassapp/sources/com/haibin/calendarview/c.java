package com.haibin.calendarview;

import android.content.Context;
import android.text.TextUtils;
import defpackage.nrf;
import defpackage.ql1;
import defpackage.sw4;
import defpackage.u33;
import defpackage.uq9;
import defpackage.wl1;
import defpackage.zc9;
import java.util.Calendar;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes5.dex */
public final class c {
    public static String[] a;
    public static String[] b;
    public static String[] c;
    public static String[] d;

    @nrf({"UseSparseArrays"})
    public static final Map<Integer, String[]> e = new HashMap();
    public static String[] f = null;

    @nrf({"UseSparseArrays"})
    public static final Map<Integer, String[]> g = new HashMap();
    public static final int[] h = {19416, 19168, 42352, 21717, 53856, 55632, 91476, 22176, 39632, uq9.L2, 19168, 42422, 42192, 53840, 119381, 46400, 54944, 44450, 38320, 84343, 18800, 42160, 46261, 27216, 27968, 109396, sw4.V1, 38256, 21234, 18800, 25958, 54432, 59984, 28309, 23248, sw4.V1, 100067, 37600, 116951, 51536, 54432, 120998, 46416, 22176, 107956, 9680, 37584, 53938, 43344, 46423, 27808, 46416, 86869, 19872, 42416, 83315, 21168, 43432, 59728, 27296, 44710, 43856, 19296, 43748, 42352, 21088, 62051, 55632, 23383, 22176, 38608, 19925, 19152, 42192, 54484, 53840, 54616, 46400, 46752, 103846, 38320, 18864, 43380, 42160, 45690, 27216, 27968, 44870, 43872, 38256, 19189, 18800, 25776, 29859, 59984, 27480, 21952, 43872, 38613, 37600, 51552, 55636, 54432, 55888, 30034, 22176, 43959, 9680, 37584, 51893, 43344, 46240, 47780, 44368, uq9.S2, 19360, 42416, 86390, 21168, 43312, 31060, 27296, 44368, 23378, 19296, 42726, 42208, 53856, 60005, 54576, 23200, 30371, 38608, 19195, 19152, 42192, 118966, 53840, 54560, 56645, 46496, 22224, uq9.E2, 18864, 42359, 42160, 43600, 111189, 27936, 44448, 84835, 37744, 18936, 18800, 25776, 92326, 59984, 27424, 108228, 43744, 41696, 53987, 51552, 54615, 54432, 55888, 23893, 22176, 42704, uq9.N2, 21200, 43448, 43344, 46240, 46758, 44368, 21920, 43940, 42416, 21168, 45683, 26928, 29495, 27296, 44368, 84821, 19296, 42352, 21732, 53600, 59752, 54560, 55968, 92838, 22224, 19168, 43476, 41680, 53584, 62034, 54560};
    public static final /* synthetic */ boolean i = false;

    public static void a(Context context) {
        if (a != null) {
            return;
        }
        e.init(context);
        d.b(context);
        a = context.getResources().getStringArray(R.array.lunar_first_of_month);
        b = context.getResources().getStringArray(R.array.tradition_festival);
        c = context.getResources().getStringArray(R.array.lunar_str);
        d = context.getResources().getStringArray(R.array.special_festivals);
        f = context.getResources().getStringArray(R.array.solar_festival);
    }

    private static String dateToString(int i2, int i3, int i4) {
        return i2 + getString(i3, i4);
    }

    public static int daysInLunarMonth(int i2, int i3) {
        return (h[i2 + (-1900)] & (65536 >> i3)) == 0 ? 29 : 30;
    }

    public static String getLunarText(int i2, int i3, int i4) {
        String solarTerm = getSolarTerm(i2, i3, i4);
        String strGregorianFestival = gregorianFestival(i3, i4);
        if (!TextUtils.isEmpty(strGregorianFestival)) {
            return strGregorianFestival;
        }
        if (!TextUtils.isEmpty(solarTerm)) {
            return solarTerm;
        }
        int[] iArrSolarToLunar = zc9.solarToLunar(i2, i3, i4);
        String traditionFestival = getTraditionFestival(iArrSolarToLunar[0], iArrSolarToLunar[1], iArrSolarToLunar[2]);
        return !TextUtils.isEmpty(traditionFestival) ? traditionFestival : numToChinese(iArrSolarToLunar[1], iArrSolarToLunar[2], iArrSolarToLunar[3]);
    }

    private static String getSolarTerm(int i2, int i3, int i4) {
        Map<Integer, String[]> map = g;
        if (!map.containsKey(Integer.valueOf(i2))) {
            map.put(Integer.valueOf(i2), d.getSolarTerms(i2));
        }
        String[] strArr = map.get(Integer.valueOf(i2));
        String str = i2 + getString(i3, i4);
        for (String str2 : strArr) {
            if (str2.contains(str)) {
                return str2.replace(str, "");
            }
        }
        return "";
    }

    private static String getSpecialFestival(int i2, int i3, int i4) {
        Map<Integer, String[]> map = e;
        if (!map.containsKey(Integer.valueOf(i2))) {
            map.put(Integer.valueOf(i2), getSpecialFestivals(i2));
        }
        String[] strArr = map.get(Integer.valueOf(i2));
        String str = i2 + getString(i3, i4);
        for (String str2 : strArr) {
            if (str2.contains(str)) {
                return str2.replace(str, "");
            }
        }
        return "";
    }

    private static String[] getSpecialFestivals(int i2) {
        String[] strArr = new String[3];
        Calendar calendar = Calendar.getInstance();
        calendar.set(i2, 4, 1);
        int i3 = calendar.get(7);
        if (8 - i3 == 7) {
            strArr[0] = dateToString(i2, 5, 9 - i3) + d[0];
        } else {
            strArr[0] = dateToString(i2, 5, 16 - i3) + d[0];
        }
        calendar.set(i2, 5, 1);
        int i4 = calendar.get(7);
        if (8 - i4 == 7) {
            strArr[1] = dateToString(i2, 6, 16 - i4) + d[1];
        } else {
            strArr[1] = dateToString(i2, 6, 23 - i4) + d[1];
        }
        calendar.set(i2, 10, 1);
        int i5 = calendar.get(7);
        if (8 - i5 <= 2) {
            strArr[2] = dateToString(i2, 11, 34 - i5) + d[2];
        } else {
            strArr[2] = dateToString(i2, 11, 27 - i5) + d[2];
        }
        return strArr;
    }

    private static String getString(int i2, int i3) {
        String strValueOf;
        Object objValueOf;
        StringBuilder sb = new StringBuilder();
        if (i2 >= 10) {
            strValueOf = String.valueOf(i2);
        } else {
            strValueOf = u33.l + i2;
        }
        sb.append(strValueOf);
        if (i3 >= 10) {
            objValueOf = Integer.valueOf(i3);
        } else {
            objValueOf = u33.l + i3;
        }
        sb.append(objValueOf);
        return sb.toString();
    }

    private static String getTraditionFestival(int i2, int i3, int i4) {
        if (i3 == 12 && i4 == daysInLunarMonth(i2, i3)) {
            return b[0];
        }
        String string = getString(i3, i4);
        for (String str : b) {
            if (str.contains(string)) {
                return str.replace(string, "");
            }
        }
        return "";
    }

    private static String gregorianFestival(int i2, int i3) {
        String string = getString(i2, i3);
        for (String str : f) {
            if (str.contains(string)) {
                return str.replace(string, "");
            }
        }
        return "";
    }

    private static String numToChinese(int i2, int i3, int i4) {
        return i3 == 1 ? numToChineseMonth(i2, i4) : c[i3 - 1];
    }

    private static String numToChineseMonth(int i2, int i3) {
        if (i3 != 1) {
            return a[i2 - 1];
        }
        return "闰" + a[i2 - 1];
    }

    public static void setupLunarCalendar(ql1 ql1Var) {
        int year = ql1Var.getYear();
        int month = ql1Var.getMonth();
        int day = ql1Var.getDay();
        ql1Var.setWeekend(wl1.C(ql1Var));
        ql1Var.setWeek(wl1.s(ql1Var));
        ql1 ql1Var2 = new ql1();
        ql1Var.setLunarCalendar(ql1Var2);
        int[] iArrSolarToLunar = zc9.solarToLunar(year, month, day);
        ql1Var2.setYear(iArrSolarToLunar[0]);
        ql1Var2.setMonth(iArrSolarToLunar[1]);
        ql1Var2.setDay(iArrSolarToLunar[2]);
        ql1Var.setLeapYear(wl1.A(year));
        if (iArrSolarToLunar[3] == 1) {
            ql1Var.setLeapMonth(iArrSolarToLunar[1]);
            ql1Var2.setLeapMonth(iArrSolarToLunar[1]);
        }
        String solarTerm = getSolarTerm(year, month, day);
        String strGregorianFestival = gregorianFestival(month, day);
        String traditionFestival = getTraditionFestival(iArrSolarToLunar[0], iArrSolarToLunar[1], iArrSolarToLunar[2]);
        String strNumToChinese = numToChinese(iArrSolarToLunar[1], iArrSolarToLunar[2], iArrSolarToLunar[3]);
        if (TextUtils.isEmpty(strGregorianFestival)) {
            strGregorianFestival = getSpecialFestival(year, month, day);
        }
        ql1Var.setSolarTerm(solarTerm);
        ql1Var.setGregorianFestival(strGregorianFestival);
        ql1Var.setTraditionFestival(traditionFestival);
        ql1Var2.setTraditionFestival(traditionFestival);
        ql1Var2.setSolarTerm(solarTerm);
        if (!TextUtils.isEmpty(solarTerm)) {
            ql1Var.setLunar(solarTerm);
        } else if (!TextUtils.isEmpty(strGregorianFestival)) {
            ql1Var.setLunar(strGregorianFestival);
        } else if (TextUtils.isEmpty(traditionFestival)) {
            ql1Var.setLunar(strNumToChinese);
        } else {
            ql1Var.setLunar(traditionFestival);
        }
        ql1Var2.setLunar(strNumToChinese);
    }

    public static String getLunarText(ql1 ql1Var) {
        return getLunarText(ql1Var.getYear(), ql1Var.getMonth(), ql1Var.getDay());
    }
}
