package defpackage;

import android.content.Context;
import com.haibin.calendarview.b;
import com.haibin.calendarview.c;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public final class wl1 {
    public static final long a = 86400000;

    public static boolean A(int i) {
        return (i % 4 == 0 && i % 100 != 0) || i % 400 == 0;
    }

    public static boolean B(int i, int i2, int i3, int i4, int i5, int i6) {
        return i >= i3 && i <= i5 && (i != i3 || i2 >= i4) && (i != i5 || i2 <= i6);
    }

    public static boolean C(ql1 ql1Var) {
        int iS = s(ql1Var);
        return iS == 0 || iS == 6;
    }

    public static int a(int i, int i2, int i3, int i4, int i5, int i6) {
        ql1 ql1Var = new ql1();
        ql1Var.setYear(i);
        ql1Var.setMonth(i2);
        ql1Var.setDay(i3);
        ql1 ql1Var2 = new ql1();
        ql1Var2.setYear(i4);
        ql1Var2.setMonth(i5);
        ql1Var2.setDay(i6);
        return ql1Var.compareTo(ql1Var2);
    }

    public static int b(ql1 ql1Var, ql1 ql1Var2) {
        if (ql1Var == null) {
            return Integer.MIN_VALUE;
        }
        if (ql1Var2 == null) {
            return Integer.MAX_VALUE;
        }
        Calendar calendar = Calendar.getInstance();
        calendar.set(ql1Var.getYear(), ql1Var.getMonth() - 1, ql1Var.getDay(), 12, 0, 0);
        long timeInMillis = calendar.getTimeInMillis();
        calendar.set(ql1Var2.getYear(), ql1Var2.getMonth() - 1, ql1Var2.getDay(), 12, 0, 0);
        return (int) ((timeInMillis - calendar.getTimeInMillis()) / 86400000);
    }

    public static int c(Context context, float f) {
        return (int) ((f * context.getResources().getDisplayMetrics().density) + 0.5f);
    }

    @nrf({"SimpleDateFormat"})
    public static int d(String str, Date date) {
        return Integer.parseInt(new SimpleDateFormat(str).format(date));
    }

    public static ql1 e(int i, b bVar) {
        ql1 ql1Var = new ql1();
        ql1Var.setYear((((bVar.z() + i) - 1) / 12) + bVar.x());
        ql1Var.setMonth((((i + bVar.z()) - 1) % 12) + 1);
        if (bVar.n() != 0) {
            int iG = g(ql1Var.getYear(), ql1Var.getMonth());
            ql1 ql1Var2 = bVar.z0;
            if (ql1Var2 == null || ql1Var2.getDay() == 0) {
                iG = 1;
            } else if (iG >= ql1Var2.getDay()) {
                iG = ql1Var2.getDay();
            }
            ql1Var.setDay(iG);
        } else {
            ql1Var.setDay(1);
        }
        if (!z(ql1Var, bVar)) {
            ql1Var = isMinRangeEdge(ql1Var, bVar) ? bVar.v() : bVar.q();
        }
        ql1Var.setCurrentMonth(ql1Var.getYear() == bVar.j().getYear() && ql1Var.getMonth() == bVar.j().getMonth());
        ql1Var.setCurrentDay(ql1Var.equals(bVar.j()));
        c.setupLunarCalendar(ql1Var);
        return ql1Var;
    }

    public static ql1 f(int i, int i2, int i3, int i4, int i5) {
        Calendar calendar = Calendar.getInstance();
        calendar.set(i, i2 - 1, i3, 12, 0);
        long timeInMillis = (((long) ((i4 - 1) * 7)) * 86400000) + calendar.getTimeInMillis();
        calendar.setTimeInMillis(timeInMillis);
        calendar.setTimeInMillis(timeInMillis - (((long) getWeekViewStartDiff(calendar.get(1), calendar.get(2) + 1, calendar.get(5), i5)) * 86400000));
        ql1 ql1Var = new ql1();
        ql1Var.setYear(calendar.get(1));
        ql1Var.setMonth(calendar.get(2) + 1);
        ql1Var.setDay(calendar.get(5));
        return ql1Var;
    }

    public static int g(int i, int i2) {
        int i3 = (i2 == 1 || i2 == 3 || i2 == 5 || i2 == 7 || i2 == 8 || i2 == 10 || i2 == 12) ? 31 : 0;
        if (i2 == 4 || i2 == 6 || i2 == 9 || i2 == 11) {
            i3 = 30;
        }
        if (i2 == 2) {
            return A(i) ? 29 : 28;
        }
        return i3;
    }

    private static int getMonthEndDiff(int i, int i2, int i3, int i4) {
        Calendar calendar = Calendar.getInstance();
        calendar.set(i, i2 - 1, i3);
        int i5 = calendar.get(7);
        if (i4 == 1) {
            return 7 - i5;
        }
        if (i4 == 2) {
            if (i5 == 1) {
                return 0;
            }
            return 8 - i5;
        }
        if (i5 == 7) {
            return 6;
        }
        return 6 - i5;
    }

    public static int getWeekViewEndDiff(int i, int i2, int i3, int i4) {
        Calendar calendar = Calendar.getInstance();
        calendar.set(i, i2 - 1, i3, 12, 0);
        int i5 = calendar.get(7);
        if (i4 == 1) {
            return 7 - i5;
        }
        if (i4 == 2) {
            if (i5 == 1) {
                return 0;
            }
            return 8 - i5;
        }
        if (i5 == 7) {
            return 6;
        }
        return 6 - i5;
    }

    private static int getWeekViewStartDiff(int i, int i2, int i3, int i4) {
        Calendar calendar = Calendar.getInstance();
        calendar.set(i, i2 - 1, i3, 12, 0);
        int i5 = calendar.get(7);
        if (i4 == 1) {
            return i5 - 1;
        }
        if (i4 == 2) {
            if (i5 == 1) {
                return 6;
            }
            return i5 - i4;
        }
        if (i5 == 7) {
            return 0;
        }
        return i5;
    }

    public static int h(int i, int i2, int i3) {
        return getMonthEndDiff(i, i2, g(i, i2), i3);
    }

    public static int i(int i, int i2, int i3, int i4) {
        Calendar.getInstance().set(i, i2 - 1, 1, 12, 0, 0);
        int iL = l(i, i2, i4);
        int iG = g(i, i2);
        return (((iL + iG) + getMonthEndDiff(i, i2, iG, i4)) / 7) * i3;
    }

    private static boolean isMinRangeEdge(ql1 ql1Var, b bVar) {
        Calendar calendar = Calendar.getInstance();
        calendar.set(bVar.x(), bVar.z() - 1, bVar.y(), 12, 0);
        long timeInMillis = calendar.getTimeInMillis();
        calendar.set(ql1Var.getYear(), ql1Var.getMonth() - 1, ql1Var.getDay(), 12, 0);
        return calendar.getTimeInMillis() < timeInMillis;
    }

    public static int j(int i, int i2, int i3, int i4, int i5) {
        return i5 == 0 ? i3 * 6 : i(i, i2, i3, i4);
    }

    public static int k(int i, int i2, int i3, int i4) {
        if (i4 == 0) {
            return 6;
        }
        return ((l(i, i2, i3) + g(i, i2)) + h(i, i2, i3)) / 7;
    }

    public static int l(int i, int i2, int i3) {
        Calendar calendar = Calendar.getInstance();
        calendar.set(i, i2 - 1, 1, 12, 0, 0);
        int i4 = calendar.get(7);
        if (i3 == 1) {
            return i4 - 1;
        }
        if (i3 == 2) {
            if (i4 == 1) {
                return 6;
            }
            return i4 - i3;
        }
        if (i4 == 7) {
            return 0;
        }
        return i4;
    }

    public static int m(ql1 ql1Var, int i) {
        Calendar calendar = Calendar.getInstance();
        calendar.set(ql1Var.getYear(), ql1Var.getMonth() - 1, 1, 12, 0, 0);
        int i2 = calendar.get(7);
        if (i == 1) {
            return i2 - 1;
        }
        if (i == 2) {
            if (i2 == 1) {
                return 6;
            }
            return i2 - i;
        }
        if (i2 == 7) {
            return 0;
        }
        return i2;
    }

    public static ql1 n(ql1 ql1Var) {
        Calendar calendar = Calendar.getInstance();
        calendar.set(ql1Var.getYear(), ql1Var.getMonth() - 1, ql1Var.getDay(), 12, 0, 0);
        calendar.setTimeInMillis(calendar.getTimeInMillis() + 86400000);
        ql1 ql1Var2 = new ql1();
        ql1Var2.setYear(calendar.get(1));
        ql1Var2.setMonth(calendar.get(2) + 1);
        ql1Var2.setDay(calendar.get(5));
        return ql1Var2;
    }

    public static ql1 o(ql1 ql1Var) {
        Calendar calendar = Calendar.getInstance();
        calendar.set(ql1Var.getYear(), ql1Var.getMonth() - 1, ql1Var.getDay(), 12, 0, 0);
        calendar.setTimeInMillis(calendar.getTimeInMillis() - 86400000);
        ql1 ql1Var2 = new ql1();
        ql1Var2.setYear(calendar.get(1));
        ql1Var2.setMonth(calendar.get(2) + 1);
        ql1Var2.setDay(calendar.get(5));
        return ql1Var2;
    }

    public static ql1 p(ql1 ql1Var, b bVar) {
        if (z(bVar.j(), bVar) && bVar.n() != 2) {
            return bVar.e();
        }
        if (z(ql1Var, bVar)) {
            return ql1Var;
        }
        return bVar.v().isSameMonth(ql1Var) ? bVar.v() : bVar.q();
    }

    public static List<ql1> q(ql1 ql1Var, b bVar) {
        long timeInMillis = ql1Var.getTimeInMillis();
        Calendar calendar = Calendar.getInstance();
        calendar.set(ql1Var.getYear(), ql1Var.getMonth() - 1, ql1Var.getDay(), 12, 0);
        int iS = calendar.get(7);
        if (bVar.S() == 1) {
            iS--;
        } else if (bVar.S() == 2) {
            iS = iS == 1 ? 6 : iS - bVar.S();
        } else if (iS == 7) {
            iS = 0;
        }
        Calendar calendar2 = Calendar.getInstance();
        calendar2.setTimeInMillis(timeInMillis - (((long) iS) * 86400000));
        ql1 ql1Var2 = new ql1();
        ql1Var2.setYear(calendar2.get(1));
        ql1Var2.setMonth(calendar2.get(2) + 1);
        ql1Var2.setDay(calendar2.get(5));
        return x(ql1Var2, bVar, bVar.S());
    }

    public static int r(int i, int i2, int i3, int i4, int i5, int i6, int i7) {
        Calendar calendar = Calendar.getInstance();
        calendar.set(i, i2 - 1, i3);
        long timeInMillis = calendar.getTimeInMillis();
        int weekViewStartDiff = getWeekViewStartDiff(i, i2, i3, i7);
        calendar.set(i4, i5 - 1, i6);
        return ((weekViewStartDiff + getWeekViewEndDiff(i4, i5, i6, i7)) + (((int) ((calendar.getTimeInMillis() - timeInMillis) / 86400000)) + 1)) / 7;
    }

    public static int s(ql1 ql1Var) {
        Calendar calendar = Calendar.getInstance();
        calendar.set(ql1Var.getYear(), ql1Var.getMonth() - 1, ql1Var.getDay());
        return calendar.get(7) - 1;
    }

    public static int t(ql1 ql1Var, int i, int i2, int i3, int i4) {
        Calendar calendar = Calendar.getInstance();
        calendar.set(i, i2 - 1, i3);
        long timeInMillis = calendar.getTimeInMillis();
        int weekViewStartDiff = getWeekViewStartDiff(i, i2, i3, i4);
        calendar.set(ql1Var.getYear(), ql1Var.getMonth() - 1, getWeekViewStartDiff(ql1Var.getYear(), ql1Var.getMonth(), ql1Var.getDay(), i4) == 0 ? ql1Var.getDay() + 1 : ql1Var.getDay());
        return ((weekViewStartDiff + ((int) ((calendar.getTimeInMillis() - timeInMillis) / 86400000))) / 7) + 1;
    }

    public static int u(ql1 ql1Var, int i) {
        Calendar.getInstance().set(ql1Var.getYear(), ql1Var.getMonth() - 1, 1, 12, 0, 0);
        return (((ql1Var.getDay() + m(ql1Var, i)) - 1) / 7) + 1;
    }

    public static int v(ql1 ql1Var, int i) {
        return getWeekViewStartDiff(ql1Var.getYear(), ql1Var.getMonth(), ql1Var.getDay(), i);
    }

    public static List<ql1> w(int i, int i2, ql1 ql1Var, int i3) {
        int iG;
        int i4;
        int i5;
        int i6;
        int i7 = i2 - 1;
        Calendar.getInstance().set(i, i7, 1);
        int iL = l(i, i2, i3);
        int iG2 = g(i, i2);
        ArrayList arrayList = new ArrayList();
        int i8 = 12;
        if (i2 == 1) {
            i4 = i - 1;
            int i9 = i2 + 1;
            iG = iL == 0 ? 0 : g(i4, 12);
            i5 = i9;
            i6 = i;
        } else if (i2 == 12) {
            i6 = i + 1;
            iG = iL == 0 ? 0 : g(i, i7);
            i8 = i7;
            i5 = 1;
            i4 = i;
        } else {
            int i10 = i2 + 1;
            i8 = i7;
            iG = iL == 0 ? 0 : g(i, i7);
            i4 = i;
            i5 = i10;
            i6 = i4;
        }
        int i11 = 1;
        for (int i12 = 0; i12 < 42; i12++) {
            ql1 ql1Var2 = new ql1();
            if (i12 < iL) {
                ql1Var2.setYear(i4);
                ql1Var2.setMonth(i8);
                ql1Var2.setDay((iG - iL) + i12 + 1);
            } else if (i12 >= iG2 + iL) {
                ql1Var2.setYear(i6);
                ql1Var2.setMonth(i5);
                ql1Var2.setDay(i11);
                i11++;
            } else {
                ql1Var2.setYear(i);
                ql1Var2.setMonth(i2);
                ql1Var2.setCurrentMonth(true);
                ql1Var2.setDay((i12 - iL) + 1);
            }
            if (ql1Var2.equals(ql1Var)) {
                ql1Var2.setCurrentDay(true);
            }
            c.setupLunarCalendar(ql1Var2);
            arrayList.add(ql1Var2);
        }
        return arrayList;
    }

    public static List<ql1> x(ql1 ql1Var, b bVar, int i) {
        Calendar calendar = Calendar.getInstance();
        calendar.set(ql1Var.getYear(), ql1Var.getMonth() - 1, ql1Var.getDay(), 12, 0);
        long timeInMillis = calendar.getTimeInMillis();
        ArrayList arrayList = new ArrayList();
        calendar.setTimeInMillis(timeInMillis);
        ql1 ql1Var2 = new ql1();
        ql1Var2.setYear(ql1Var.getYear());
        ql1Var2.setMonth(ql1Var.getMonth());
        ql1Var2.setDay(ql1Var.getDay());
        if (ql1Var2.equals(bVar.j())) {
            ql1Var2.setCurrentDay(true);
        }
        c.setupLunarCalendar(ql1Var2);
        ql1Var2.setCurrentMonth(true);
        arrayList.add(ql1Var2);
        for (int i2 = 1; i2 <= 6; i2++) {
            calendar.setTimeInMillis((((long) i2) * 86400000) + timeInMillis);
            ql1 ql1Var3 = new ql1();
            ql1Var3.setYear(calendar.get(1));
            ql1Var3.setMonth(calendar.get(2) + 1);
            ql1Var3.setDay(calendar.get(5));
            if (ql1Var3.equals(bVar.j())) {
                ql1Var3.setCurrentDay(true);
            }
            c.setupLunarCalendar(ql1Var3);
            ql1Var3.setCurrentMonth(true);
            arrayList.add(ql1Var3);
        }
        return arrayList;
    }

    public static boolean y(ql1 ql1Var, int i, int i2, int i3, int i4, int i5, int i6) {
        Calendar calendar = Calendar.getInstance();
        calendar.set(i, i2 - 1, i3);
        long timeInMillis = calendar.getTimeInMillis();
        calendar.set(i4, i5 - 1, i6);
        long timeInMillis2 = calendar.getTimeInMillis();
        calendar.set(ql1Var.getYear(), ql1Var.getMonth() - 1, ql1Var.getDay());
        long timeInMillis3 = calendar.getTimeInMillis();
        return timeInMillis3 >= timeInMillis && timeInMillis3 <= timeInMillis2;
    }

    public static boolean z(ql1 ql1Var, b bVar) {
        return y(ql1Var, bVar.x(), bVar.z(), bVar.y(), bVar.s(), bVar.u(), bVar.t());
    }
}
