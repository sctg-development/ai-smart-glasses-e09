package com.google.android.material.datepicker;

import android.os.Parcel;
import android.os.Parcelable;
import defpackage.kya;
import defpackage.l1b;
import defpackage.s7h;
import defpackage.zh3;
import java.util.Arrays;
import java.util.Calendar;
import java.util.GregorianCalendar;

/* JADX INFO: loaded from: classes4.dex */
final class Month implements Comparable<Month>, Parcelable {
    public static final Parcelable.Creator<Month> CREATOR = new a();

    @kya
    public final Calendar a;
    public final int b;
    public final int c;
    public final int d;
    public final int e;
    public final long f;

    @l1b
    public String m;

    public class a implements Parcelable.Creator<Month> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        @kya
        public Month createFromParcel(@kya Parcel parcel) {
            return Month.b(parcel.readInt(), parcel.readInt());
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        @kya
        public Month[] newArray(int i) {
            return new Month[i];
        }
    }

    private Month(@kya Calendar calendar) {
        calendar.set(5, 1);
        Calendar calendarD = s7h.d(calendar);
        this.a = calendarD;
        this.b = calendarD.get(2);
        this.c = calendarD.get(1);
        this.d = calendarD.getMaximum(7);
        this.e = calendarD.getActualMaximum(5);
        this.f = calendarD.getTimeInMillis();
    }

    @kya
    public static Month b(int i, int i2) {
        Calendar calendarP = s7h.p();
        calendarP.set(1, i);
        calendarP.set(2, i2);
        return new Month(calendarP);
    }

    @kya
    public static Month c(long j) {
        Calendar calendarP = s7h.p();
        calendarP.setTimeInMillis(j);
        return new Month(calendarP);
    }

    @kya
    public static Month d() {
        return new Month(s7h.o());
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public int e(int i) {
        int i2 = this.a.get(7);
        if (i <= 0) {
            i = this.a.getFirstDayOfWeek();
        }
        int i3 = i2 - i;
        return i3 < 0 ? i3 + this.d : i3;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Month)) {
            return false;
        }
        Month month = (Month) obj;
        return this.b == month.b && this.c == month.c;
    }

    public long f(int i) {
        Calendar calendarD = s7h.d(this.a);
        calendarD.set(5, i);
        return calendarD.getTimeInMillis();
    }

    public int g(long j) {
        Calendar calendarD = s7h.d(this.a);
        calendarD.setTimeInMillis(j);
        return calendarD.get(5);
    }

    @kya
    public String h() {
        if (this.m == null) {
            this.m = zh3.l(this.a.getTimeInMillis());
        }
        return this.m;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(this.b), Integer.valueOf(this.c)});
    }

    public long i() {
        return this.a.getTimeInMillis();
    }

    @kya
    public Month j(int i) {
        Calendar calendarD = s7h.d(this.a);
        calendarD.add(2, i);
        return new Month(calendarD);
    }

    public int k(@kya Month month) {
        if (this.a instanceof GregorianCalendar) {
            return ((month.c - this.c) * 12) + (month.b - this.b);
        }
        throw new IllegalArgumentException("Only Gregorian calendars are supported.");
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@kya Parcel parcel, int i) {
        parcel.writeInt(this.c);
        parcel.writeInt(this.b);
    }

    @Override // java.lang.Comparable
    public int compareTo(@kya Month month) {
        return this.a.compareTo(month.a);
    }
}
