package defpackage;

import android.text.TextUtils;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public final class ql1 implements Serializable, Comparable<ql1> {
    private static final long serialVersionUID = 141315161718191143L;
    public String C;
    public String F;
    public String H;
    public String L;
    public String M;
    public int N;
    public List<a> Q;
    public boolean X;
    public int Y;
    public ql1 Z;
    public int a;
    public int b;
    public int c;
    public int d;
    public boolean e;
    public boolean f;
    public boolean m;

    public static final class a implements Serializable {
        public int a;
        public int b;
        public String c;
        public String d;
        public Object e;

        public a() {
        }

        public Object getObj() {
            return this.e;
        }

        public String getOther() {
            return this.d;
        }

        public String getScheme() {
            return this.c;
        }

        public int getShcemeColor() {
            return this.b;
        }

        public int getType() {
            return this.a;
        }

        public void setObj(Object obj) {
            this.e = obj;
        }

        public void setOther(String str) {
            this.d = str;
        }

        public void setScheme(String str) {
            this.c = str;
        }

        public void setShcemeColor(int i) {
            this.b = i;
        }

        public void setType(int i) {
            this.a = i;
        }

        public a(int i, int i2, String str, String str2) {
            this.a = i;
            this.b = i2;
            this.c = str;
            this.d = str2;
        }

        public a(int i, int i2, String str) {
            this.a = i;
            this.b = i2;
            this.c = str;
        }

        public a(int i, String str) {
            this.b = i;
            this.c = str;
        }

        public a(int i, String str, String str2) {
            this.b = i;
            this.c = str;
            this.d = str2;
        }
    }

    public final void a() {
        setScheme("");
        setSchemeColor(0);
        setSchemes(null);
    }

    public void addScheme(a aVar) {
        if (this.Q == null) {
            this.Q = new ArrayList();
        }
        this.Q.add(aVar);
    }

    public final void b(ql1 ql1Var, String str) {
        if (ql1Var == null) {
            return;
        }
        if (!TextUtils.isEmpty(ql1Var.getScheme())) {
            str = ql1Var.getScheme();
        }
        setScheme(str);
        setSchemeColor(ql1Var.getSchemeColor());
        setSchemes(ql1Var.getSchemes());
    }

    public final int differ(ql1 ql1Var) {
        return wl1.b(this, ql1Var);
    }

    public boolean equals(Object obj) {
        if (obj != null && (obj instanceof ql1)) {
            ql1 ql1Var = (ql1) obj;
            if (ql1Var.getYear() == this.a && ql1Var.getMonth() == this.b && ql1Var.getDay() == this.d) {
                return true;
            }
        }
        return super.equals(obj);
    }

    public int getDay() {
        return this.d;
    }

    public String getGregorianFestival() {
        return this.H;
    }

    public int getLeapMonth() {
        return this.c;
    }

    public String getLunar() {
        return this.C;
    }

    public ql1 getLunarCalendar() {
        return this.Z;
    }

    public int getMonth() {
        return this.b;
    }

    public String getScheme() {
        return this.M;
    }

    public int getSchemeColor() {
        return this.N;
    }

    public List<a> getSchemes() {
        return this.Q;
    }

    public String getSolarTerm() {
        return this.F;
    }

    public long getTimeInMillis() {
        Calendar calendar = Calendar.getInstance();
        calendar.set(1, this.a);
        calendar.set(2, this.b - 1);
        calendar.set(5, this.d);
        return calendar.getTimeInMillis();
    }

    public String getTraditionFestival() {
        return this.L;
    }

    public int getWeek() {
        return this.Y;
    }

    public int getYear() {
        return this.a;
    }

    public boolean hasScheme() {
        List<a> list = this.Q;
        return ((list == null || list.size() == 0) && TextUtils.isEmpty(this.M)) ? false : true;
    }

    public boolean isAvailable() {
        int i = this.a;
        boolean z = i > 0;
        int i2 = this.b;
        boolean z2 = z & (i2 > 0);
        int i3 = this.d;
        return z2 & (i3 > 0) & (i3 <= 31) & (i2 <= 12) & (i >= 1900) & (i <= 2099);
    }

    public boolean isCurrentDay() {
        return this.m;
    }

    public boolean isCurrentMonth() {
        return this.f;
    }

    public boolean isLeapYear() {
        return this.e;
    }

    public boolean isSameMonth(ql1 ql1Var) {
        return this.a == ql1Var.getYear() && this.b == ql1Var.getMonth();
    }

    public boolean isWeekend() {
        return this.X;
    }

    public void setCurrentDay(boolean z) {
        this.m = z;
    }

    public void setCurrentMonth(boolean z) {
        this.f = z;
    }

    public void setDay(int i) {
        this.d = i;
    }

    public void setGregorianFestival(String str) {
        this.H = str;
    }

    public void setLeapMonth(int i) {
        this.c = i;
    }

    public void setLeapYear(boolean z) {
        this.e = z;
    }

    public void setLunar(String str) {
        this.C = str;
    }

    public void setLunarCalendar(ql1 ql1Var) {
        this.Z = ql1Var;
    }

    public void setMonth(int i) {
        this.b = i;
    }

    public void setScheme(String str) {
        this.M = str;
    }

    public void setSchemeColor(int i) {
        this.N = i;
    }

    public void setSchemes(List<a> list) {
        this.Q = list;
    }

    public void setSolarTerm(String str) {
        this.F = str;
    }

    public void setTraditionFestival(String str) {
        this.L = str;
    }

    public void setWeek(int i) {
        this.Y = i;
    }

    public void setWeekend(boolean z) {
        this.X = z;
    }

    public void setYear(int i) {
        this.a = i;
    }

    public String toString() {
        Object objValueOf;
        Object objValueOf2;
        StringBuilder sb = new StringBuilder();
        sb.append(this.a);
        sb.append("");
        int i = this.b;
        if (i < 10) {
            objValueOf = u33.l + this.b;
        } else {
            objValueOf = Integer.valueOf(i);
        }
        sb.append(objValueOf);
        sb.append("");
        int i2 = this.d;
        if (i2 < 10) {
            objValueOf2 = u33.l + this.d;
        } else {
            objValueOf2 = Integer.valueOf(i2);
        }
        sb.append(objValueOf2);
        return sb.toString();
    }

    @Override // java.lang.Comparable
    public int compareTo(ql1 ql1Var) {
        if (ql1Var == null) {
            return 1;
        }
        return toString().compareTo(ql1Var.toString());
    }

    public void addScheme(int i, String str) {
        if (this.Q == null) {
            this.Q = new ArrayList();
        }
        this.Q.add(new a(i, str));
    }

    public void addScheme(int i, int i2, String str) {
        if (this.Q == null) {
            this.Q = new ArrayList();
        }
        this.Q.add(new a(i, i2, str));
    }

    public void addScheme(int i, int i2, String str, String str2) {
        if (this.Q == null) {
            this.Q = new ArrayList();
        }
        this.Q.add(new a(i, i2, str, str2));
    }

    public void addScheme(int i, String str, String str2) {
        if (this.Q == null) {
            this.Q = new ArrayList();
        }
        this.Q.add(new a(i, str, str2));
    }
}
