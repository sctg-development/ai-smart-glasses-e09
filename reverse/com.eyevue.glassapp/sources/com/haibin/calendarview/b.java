package com.haibin.calendarview;

import android.content.Context;
import android.content.res.TypedArray;
import android.text.TextUtils;
import android.util.AttributeSet;
import defpackage.l1b;
import defpackage.ql1;
import defpackage.wl1;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes5.dex */
public final class b {
    public static final int G0 = 1;
    public static final int H0 = 2;
    public static final int I0 = 7;
    public static final int J0 = 0;
    public static final int K0 = 1;
    public static final int L0 = 2;
    public static final int M0 = 0;
    public static final int N0 = 1;
    public static final int O0 = 2;
    public static final int P0 = 0;
    public static final int Q0 = 1;
    public static final int R0 = 2;
    public static final int S0 = 3;
    public static final int T0 = 1900;
    public static final int U0 = 2099;
    public int A;
    public Map<String, ql1> A0 = new HashMap();
    public int B;
    public int B0;
    public int C;
    public ql1 C0;
    public int D;
    public ql1 D0;
    public int E;
    public int E0;
    public int F;
    public int F0;
    public int G;
    public int H;
    public int I;
    public int J;
    public int K;
    public int L;
    public String M;
    public Class<?> N;
    public String O;
    public Class<?> P;
    public String Q;
    public Class<?> R;
    public String S;
    public Class<?> T;
    public boolean U;
    public String V;
    public int W;
    public int X;
    public int Y;
    public int Z;
    public int a;
    public int a0;
    public int b;
    public int b0;
    public int c;
    public int c0;
    public int d;
    public int d0;
    public int e;
    public int e0;
    public int f;
    public boolean f0;
    public int g;
    public int g0;
    public int h;
    public ql1 h0;
    public int i;
    public boolean i0;
    public int j;
    public boolean j0;
    public int k;
    public boolean k0;
    public int l;
    public int l0;
    public int m;
    public Map<String, ql1> m0;
    public int n;
    public CalendarView.h n0;
    public int o;
    public CalendarView.l o0;
    public boolean p;
    public CalendarView.k p0;
    public int q;
    public CalendarView.j q0;
    public int r;
    public CalendarView.i r0;
    public int s;
    public CalendarView.m s0;
    public int t;
    public CalendarView.q t0;
    public int u;
    public CalendarView.n u0;
    public int v;
    public CalendarView.p v0;
    public int w;
    public CalendarView.o w0;
    public int x;
    public CalendarView.r x0;
    public int y;
    public ql1 y0;
    public int z;
    public ql1 z0;

    public b(Context context, @l1b AttributeSet attributeSet) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R.styleable.CalendarView);
        c.a(context);
        this.q = (int) typedArrayObtainStyledAttributes.getDimension(R.styleable.CalendarView_calendar_padding, 0.0f);
        this.h = typedArrayObtainStyledAttributes.getColor(R.styleable.CalendarView_scheme_text_color, -1);
        this.i = typedArrayObtainStyledAttributes.getColor(R.styleable.CalendarView_scheme_lunar_text_color, -1973791);
        this.K = typedArrayObtainStyledAttributes.getColor(R.styleable.CalendarView_scheme_theme_color, 1355796431);
        this.M = typedArrayObtainStyledAttributes.getString(R.styleable.CalendarView_month_view);
        this.Q = typedArrayObtainStyledAttributes.getString(R.styleable.CalendarView_year_view);
        this.O = typedArrayObtainStyledAttributes.getString(R.styleable.CalendarView_week_view);
        this.S = typedArrayObtainStyledAttributes.getString(R.styleable.CalendarView_week_bar_view);
        this.J = typedArrayObtainStyledAttributes.getDimensionPixelSize(R.styleable.CalendarView_week_text_size, wl1.c(context, 12.0f));
        this.g0 = (int) typedArrayObtainStyledAttributes.getDimension(R.styleable.CalendarView_week_bar_height, wl1.c(context, 40.0f));
        this.I = (int) typedArrayObtainStyledAttributes.getDimension(R.styleable.CalendarView_week_line_margin, wl1.c(context, 0.0f));
        String string = typedArrayObtainStyledAttributes.getString(R.styleable.CalendarView_scheme_text);
        this.V = string;
        if (TextUtils.isEmpty(string)) {
            this.V = "C";
        }
        this.i0 = typedArrayObtainStyledAttributes.getBoolean(R.styleable.CalendarView_month_view_scrollable, true);
        this.j0 = typedArrayObtainStyledAttributes.getBoolean(R.styleable.CalendarView_week_view_scrollable, true);
        this.k0 = typedArrayObtainStyledAttributes.getBoolean(R.styleable.CalendarView_year_view_scrollable, true);
        this.a = typedArrayObtainStyledAttributes.getInt(R.styleable.CalendarView_month_view_auto_select_day, 0);
        this.c = typedArrayObtainStyledAttributes.getInt(R.styleable.CalendarView_month_view_show_mode, 0);
        this.b = typedArrayObtainStyledAttributes.getInt(R.styleable.CalendarView_week_start_with, 1);
        this.d = typedArrayObtainStyledAttributes.getInt(R.styleable.CalendarView_select_mode, 0);
        this.B0 = typedArrayObtainStyledAttributes.getInt(R.styleable.CalendarView_max_multi_select_size, Integer.MAX_VALUE);
        this.E0 = typedArrayObtainStyledAttributes.getInt(R.styleable.CalendarView_min_select_range, -1);
        int i = typedArrayObtainStyledAttributes.getInt(R.styleable.CalendarView_max_select_range, -1);
        this.F0 = i;
        D0(this.E0, i);
        this.H = typedArrayObtainStyledAttributes.getColor(R.styleable.CalendarView_week_background, -1);
        this.F = typedArrayObtainStyledAttributes.getColor(R.styleable.CalendarView_week_line_background, 0);
        this.G = typedArrayObtainStyledAttributes.getColor(R.styleable.CalendarView_year_view_background, -1);
        this.g = typedArrayObtainStyledAttributes.getColor(R.styleable.CalendarView_week_text_color, -13421773);
        this.e = typedArrayObtainStyledAttributes.getColor(R.styleable.CalendarView_current_day_text_color, -65536);
        this.f = typedArrayObtainStyledAttributes.getColor(R.styleable.CalendarView_current_day_lunar_text_color, -65536);
        this.L = typedArrayObtainStyledAttributes.getColor(R.styleable.CalendarView_selected_theme_color, 1355796431);
        this.l = typedArrayObtainStyledAttributes.getColor(R.styleable.CalendarView_selected_text_color, -15658735);
        this.m = typedArrayObtainStyledAttributes.getColor(R.styleable.CalendarView_selected_lunar_text_color, -15658735);
        this.k = typedArrayObtainStyledAttributes.getColor(R.styleable.CalendarView_current_month_text_color, -15658735);
        this.j = typedArrayObtainStyledAttributes.getColor(R.styleable.CalendarView_other_month_text_color, -1973791);
        this.n = typedArrayObtainStyledAttributes.getColor(R.styleable.CalendarView_current_month_lunar_text_color, -1973791);
        this.o = typedArrayObtainStyledAttributes.getColor(R.styleable.CalendarView_other_month_lunar_text_color, -1973791);
        this.W = typedArrayObtainStyledAttributes.getInt(R.styleable.CalendarView_min_year, 1971);
        this.X = typedArrayObtainStyledAttributes.getInt(R.styleable.CalendarView_max_year, 2055);
        this.Y = typedArrayObtainStyledAttributes.getInt(R.styleable.CalendarView_min_year_month, 1);
        this.Z = typedArrayObtainStyledAttributes.getInt(R.styleable.CalendarView_max_year_month, 12);
        this.a0 = typedArrayObtainStyledAttributes.getInt(R.styleable.CalendarView_min_year_day, 1);
        this.b0 = typedArrayObtainStyledAttributes.getInt(R.styleable.CalendarView_max_year_day, -1);
        this.c0 = typedArrayObtainStyledAttributes.getDimensionPixelSize(R.styleable.CalendarView_day_text_size, wl1.c(context, 16.0f));
        this.d0 = typedArrayObtainStyledAttributes.getDimensionPixelSize(R.styleable.CalendarView_lunar_text_size, wl1.c(context, 10.0f));
        this.e0 = (int) typedArrayObtainStyledAttributes.getDimension(R.styleable.CalendarView_calendar_height, wl1.c(context, 56.0f));
        this.f0 = typedArrayObtainStyledAttributes.getBoolean(R.styleable.CalendarView_calendar_match_parent, false);
        this.r = typedArrayObtainStyledAttributes.getDimensionPixelSize(R.styleable.CalendarView_year_view_month_text_size, wl1.c(context, 18.0f));
        this.s = typedArrayObtainStyledAttributes.getDimensionPixelSize(R.styleable.CalendarView_year_view_day_text_size, wl1.c(context, 7.0f));
        this.z = typedArrayObtainStyledAttributes.getColor(R.styleable.CalendarView_year_view_month_text_color, -15658735);
        this.A = typedArrayObtainStyledAttributes.getColor(R.styleable.CalendarView_year_view_day_text_color, -15658735);
        this.B = typedArrayObtainStyledAttributes.getColor(R.styleable.CalendarView_year_view_scheme_color, this.K);
        this.E = typedArrayObtainStyledAttributes.getColor(R.styleable.CalendarView_year_view_week_text_color, -13421773);
        this.D = typedArrayObtainStyledAttributes.getColor(R.styleable.CalendarView_year_view_current_day_text_color, this.e);
        this.C = typedArrayObtainStyledAttributes.getColor(R.styleable.CalendarView_year_view_select_text_color, -13421773);
        this.t = typedArrayObtainStyledAttributes.getDimensionPixelSize(R.styleable.CalendarView_year_view_week_text_size, wl1.c(context, 8.0f));
        this.u = typedArrayObtainStyledAttributes.getDimensionPixelSize(R.styleable.CalendarView_year_view_month_height, wl1.c(context, 32.0f));
        this.v = typedArrayObtainStyledAttributes.getDimensionPixelSize(R.styleable.CalendarView_year_view_week_height, wl1.c(context, 0.0f));
        this.w = (int) typedArrayObtainStyledAttributes.getDimension(R.styleable.CalendarView_year_view_padding, wl1.c(context, 6.0f));
        this.x = (int) typedArrayObtainStyledAttributes.getDimension(R.styleable.CalendarView_year_view_month_margin_top, wl1.c(context, 4.0f));
        this.y = (int) typedArrayObtainStyledAttributes.getDimension(R.styleable.CalendarView_year_view_month_margin_bottom, wl1.c(context, 4.0f));
        if (this.W <= 1900) {
            this.W = T0;
        }
        if (this.X >= 2099) {
            this.X = U0;
        }
        typedArrayObtainStyledAttributes.recycle();
        init();
    }

    private void init() {
        Class<?> cls;
        Class<?> cls2;
        this.h0 = new ql1();
        Date date = new Date();
        this.h0.setYear(wl1.d("yyyy", date));
        this.h0.setMonth(wl1.d("MM", date));
        this.h0.setDay(wl1.d("dd", date));
        this.h0.setCurrentDay(true);
        c.setupLunarCalendar(this.h0);
        setRange(this.W, this.Y, this.X, this.Z);
        try {
            if (TextUtils.isEmpty(this.S)) {
                cls2 = WeekBar.class;
                this.T = cls2;
            } else {
                cls2 = Class.forName(this.S);
            }
            this.T = cls2;
        } catch (Exception e) {
            e.printStackTrace();
        }
        try {
            if (TextUtils.isEmpty(this.Q)) {
                cls = DefaultYearView.class;
                this.R = cls;
            } else {
                cls = Class.forName(this.Q);
            }
            this.R = cls;
        } catch (Exception e2) {
            e2.printStackTrace();
        }
        try {
            this.N = TextUtils.isEmpty(this.M) ? DefaultMonthView.class : Class.forName(this.M);
        } catch (Exception e3) {
            e3.printStackTrace();
        }
        try {
            this.P = TextUtils.isEmpty(this.O) ? DefaultWeekView.class : Class.forName(this.O);
        } catch (Exception e4) {
            e4.printStackTrace();
        }
    }

    private void setRange(int i, int i2, int i3, int i4) {
        this.W = i;
        this.Y = i2;
        this.X = i3;
        this.Z = i4;
        if (i3 < this.h0.getYear()) {
            this.X = this.h0.getYear();
        }
        if (this.b0 == -1) {
            this.b0 = wl1.g(this.X, this.Z);
        }
        this.l0 = (((this.h0.getYear() - this.W) * 12) + this.h0.getMonth()) - this.Y;
    }

    public Class<?> A() {
        return this.N;
    }

    public void A0(int i, int i2, int i3) {
        this.K = i;
        this.h = i2;
        this.i = i3;
    }

    public int B() {
        return this.c;
    }

    public void B0(int i, int i2, int i3) {
        this.L = i;
        this.l = i2;
        this.m = i3;
    }

    public int C() {
        return this.o;
    }

    public void C0(int i) {
        this.d = i;
    }

    public int D() {
        return this.j;
    }

    public final void D0(int i, int i2) {
        if (i > i2 && i2 > 0) {
            this.F0 = i;
            this.E0 = i;
            return;
        }
        if (i <= 0) {
            this.E0 = -1;
        } else {
            this.E0 = i;
        }
        if (i2 <= 0) {
            this.F0 = -1;
        } else {
            this.F0 = i2;
        }
    }

    public int E() {
        return this.i;
    }

    public void E0(int i, int i2, int i3, int i4, int i5) {
        this.e = i;
        this.j = i3;
        this.k = i2;
        this.n = i4;
        this.o = i5;
    }

    public String F() {
        return this.V;
    }

    public void F0(int i, int i2) {
        this.L = i;
        this.K = i2;
    }

    public int G() {
        return this.h;
    }

    public void G0(Class<?> cls) {
        this.T = cls;
    }

    public int H() {
        return this.K;
    }

    public void H0(int i) {
        this.b = i;
    }

    public final List<ql1> I() {
        if (this.d != 2) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        if (this.C0 != null && this.D0 != null) {
            Calendar calendar = Calendar.getInstance();
            calendar.set(this.C0.getYear(), this.C0.getMonth() - 1, this.C0.getDay());
            calendar.set(this.D0.getYear(), this.D0.getMonth() - 1, this.D0.getDay());
            long timeInMillis = calendar.getTimeInMillis();
            for (long timeInMillis2 = calendar.getTimeInMillis(); timeInMillis2 <= timeInMillis; timeInMillis2 += 86400000) {
                calendar.setTimeInMillis(timeInMillis2);
                ql1 ql1Var = new ql1();
                ql1Var.setYear(calendar.get(1));
                ql1Var.setMonth(calendar.get(2) + 1);
                ql1Var.setDay(calendar.get(5));
                c.setupLunarCalendar(ql1Var);
                M0(ql1Var);
                CalendarView.h hVar = this.n0;
                if (hVar == null || !hVar.onCalendarIntercept(ql1Var)) {
                    arrayList.add(ql1Var);
                }
            }
            b(arrayList);
        }
        return arrayList;
    }

    public void I0(Class<?> cls) {
        this.P = cls;
    }

    public int J() {
        return this.d;
    }

    public void J0(boolean z) {
        this.j0 = z;
    }

    public int K() {
        return this.m;
    }

    public void K0(boolean z) {
        this.k0 = z;
    }

    public int L() {
        return this.l;
    }

    public void L0(int i, int i2, int i3) {
        this.z = i;
        this.A = i2;
        this.B = i3;
    }

    public int M() {
        return this.L;
    }

    public final void M0(ql1 ql1Var) {
        Map<String, ql1> map;
        if (ql1Var == null || (map = this.m0) == null || map.size() == 0) {
            return;
        }
        String string = ql1Var.toString();
        if (this.m0.containsKey(string)) {
            ql1Var.b(this.m0.get(string), F());
        }
    }

    public int N() {
        return this.H;
    }

    public void N0() {
        Date date = new Date();
        this.h0.setYear(wl1.d("yyyy", date));
        this.h0.setMonth(wl1.d("MM", date));
        this.h0.setDay(wl1.d("dd", date));
        c.setupLunarCalendar(this.h0);
    }

    public Class<?> O() {
        return this.T;
    }

    public final void O0() {
        Map<String, ql1> map = this.m0;
        if (map == null || map.size() <= 0) {
            d();
            return;
        }
        String string = this.y0.toString();
        if (this.m0.containsKey(string)) {
            this.y0.b(this.m0.get(string), F());
        }
    }

    public int P() {
        return this.g0;
    }

    public int Q() {
        return this.F;
    }

    public int R() {
        return this.I;
    }

    public int S() {
        return this.b;
    }

    public int T() {
        return this.g;
    }

    public int U() {
        return this.J;
    }

    public Class<?> V() {
        return this.P;
    }

    public int W() {
        return this.G;
    }

    public Class<?> X() {
        return this.R;
    }

    public String Y() {
        return this.Q;
    }

    public int Z() {
        return this.D;
    }

    public final void a(Map<String, ql1> map) {
        if (map == null || map.size() == 0) {
            return;
        }
        if (this.m0 == null) {
            this.m0 = new HashMap();
        }
        for (String str : map.keySet()) {
            this.m0.remove(str);
            ql1 ql1Var = map.get(str);
            if (ql1Var != null) {
                this.m0.put(str, ql1Var);
            }
        }
    }

    public int a0() {
        return this.A;
    }

    public final void b(List<ql1> list) {
        Map<String, ql1> map = this.m0;
        if (map == null || map.size() == 0) {
            return;
        }
        for (ql1 ql1Var : list) {
            if (this.m0.containsKey(ql1Var.toString())) {
                ql1 ql1Var2 = this.m0.get(ql1Var.toString());
                if (ql1Var2 != null) {
                    ql1Var.setScheme(TextUtils.isEmpty(ql1Var2.getScheme()) ? F() : ql1Var2.getScheme());
                    ql1Var.setSchemeColor(ql1Var2.getSchemeColor());
                    ql1Var.setSchemes(ql1Var2.getSchemes());
                }
            } else {
                ql1Var.setScheme("");
                ql1Var.setSchemeColor(0);
                ql1Var.setSchemes(null);
            }
        }
    }

    public int b0() {
        return this.s;
    }

    public final void c() {
        this.C0 = null;
        this.D0 = null;
    }

    public int c0() {
        return this.u;
    }

    public void d() {
        this.y0.a();
    }

    public int d0() {
        return this.y;
    }

    public ql1 e() {
        ql1 ql1Var = new ql1();
        ql1Var.setYear(this.h0.getYear());
        ql1Var.setWeek(this.h0.getWeek());
        ql1Var.setMonth(this.h0.getMonth());
        ql1Var.setDay(this.h0.getDay());
        ql1Var.setCurrentDay(true);
        c.setupLunarCalendar(ql1Var);
        return ql1Var;
    }

    public int e0() {
        return this.x;
    }

    public int f() {
        return this.e0;
    }

    public int f0() {
        return this.z;
    }

    public int g() {
        return this.q;
    }

    public int g0() {
        return this.r;
    }

    public int h() {
        return this.f;
    }

    public int h0() {
        return this.w;
    }

    public int i() {
        return this.e;
    }

    public int i0() {
        return this.B;
    }

    public ql1 j() {
        return this.h0;
    }

    public int j0() {
        return this.C;
    }

    public int k() {
        return this.n;
    }

    public int k0() {
        return this.v;
    }

    public int l() {
        return this.k;
    }

    public int l0() {
        return this.E;
    }

    public int m() {
        return this.c0;
    }

    public int m0() {
        return this.t;
    }

    public int n() {
        return this.a;
    }

    public boolean n0() {
        return this.f0;
    }

    public int o() {
        return this.d0;
    }

    public boolean o0() {
        return this.i0;
    }

    public int p() {
        return this.B0;
    }

    public boolean p0() {
        return this.p;
    }

    public final ql1 q() {
        ql1 ql1Var = new ql1();
        ql1Var.setYear(this.X);
        ql1Var.setMonth(this.Z);
        ql1Var.setDay(this.b0);
        ql1Var.setCurrentDay(ql1Var.equals(this.h0));
        c.setupLunarCalendar(ql1Var);
        return ql1Var;
    }

    public boolean q0() {
        return this.j0;
    }

    public int r() {
        return this.F0;
    }

    public boolean r0() {
        return this.k0;
    }

    public int s() {
        return this.X;
    }

    public void s0(int i) {
        this.e0 = i;
    }

    public int t() {
        return this.b0;
    }

    public void t0(int i) {
        this.a = i;
    }

    public int u() {
        return this.Z;
    }

    public void u0(int i) {
        this.B0 = i;
    }

    public final ql1 v() {
        ql1 ql1Var = new ql1();
        ql1Var.setYear(this.W);
        ql1Var.setMonth(this.Y);
        ql1Var.setDay(this.a0);
        ql1Var.setCurrentDay(ql1Var.equals(this.h0));
        c.setupLunarCalendar(ql1Var);
        return ql1Var;
    }

    public void v0(Class<?> cls) {
        this.N = cls;
    }

    public int w() {
        return this.E0;
    }

    public void w0(boolean z) {
        this.i0 = z;
    }

    public int x() {
        return this.W;
    }

    public void x0(int i) {
        this.c = i;
    }

    public int y() {
        return this.a0;
    }

    public void y0(boolean z) {
        this.p = z;
    }

    public int z() {
        return this.Y;
    }

    public void z0(int i, int i2, int i3, int i4, int i5, int i6) {
        this.W = i;
        this.Y = i2;
        this.a0 = i3;
        this.X = i4;
        this.Z = i5;
        this.b0 = i6;
        if (i6 == -1) {
            this.b0 = wl1.g(i4, i5);
        }
        this.l0 = (((this.h0.getYear() - this.W) * 12) + this.h0.getMonth()) - this.Y;
    }
}
