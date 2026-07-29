package com.google.android.material.datepicker;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import defpackage.kya;
import defpackage.l1b;
import defpackage.s7h;
import defpackage.vn1;
import defpackage.w3b;
import java.util.Arrays;
import java.util.Objects;

/* JADX INFO: loaded from: classes4.dex */
public final class CalendarConstraints implements Parcelable {
    public static final Parcelable.Creator<CalendarConstraints> CREATOR = new a();

    @kya
    public final Month a;

    @kya
    public final Month b;

    @kya
    public final DateValidator c;

    @l1b
    public Month d;
    public final int e;
    public final int f;
    public final int m;

    public interface DateValidator extends Parcelable {
        boolean isValid(long j);
    }

    public class a implements Parcelable.Creator<CalendarConstraints> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        @kya
        public CalendarConstraints createFromParcel(@kya Parcel parcel) {
            return new CalendarConstraints((Month) parcel.readParcelable(Month.class.getClassLoader()), (Month) parcel.readParcelable(Month.class.getClassLoader()), (DateValidator) parcel.readParcelable(DateValidator.class.getClassLoader()), (Month) parcel.readParcelable(Month.class.getClassLoader()), parcel.readInt(), null);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        @kya
        public CalendarConstraints[] newArray(int i) {
            return new CalendarConstraints[i];
        }
    }

    public /* synthetic */ CalendarConstraints(Month month, Month month2, DateValidator dateValidator, Month month3, int i, a aVar) {
        this(month, month2, dateValidator, month3, i);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof CalendarConstraints)) {
            return false;
        }
        CalendarConstraints calendarConstraints = (CalendarConstraints) obj;
        return this.a.equals(calendarConstraints.a) && this.b.equals(calendarConstraints.b) && w3b.equals(this.d, calendarConstraints.d) && this.e == calendarConstraints.e && this.c.equals(calendarConstraints.c);
    }

    public Month g(Month month) {
        if (month.compareTo(this.a) < 0) {
            return this.a;
        }
        return month.compareTo(this.b) > 0 ? this.b : month;
    }

    public DateValidator getDateValidator() {
        return this.c;
    }

    public long getEndMs() {
        return this.b.f;
    }

    @l1b
    public Long getOpenAtMs() {
        Month month = this.d;
        if (month == null) {
            return null;
        }
        return Long.valueOf(month.f);
    }

    public long getStartMs() {
        return this.a.f;
    }

    @kya
    public Month h() {
        return this.b;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.b, this.d, Integer.valueOf(this.e), this.c});
    }

    public int i() {
        return this.e;
    }

    public int j() {
        return this.m;
    }

    @l1b
    public Month k() {
        return this.d;
    }

    @kya
    public Month l() {
        return this.a;
    }

    public int m() {
        return this.f;
    }

    public boolean n(long j) {
        if (this.a.f(1) <= j) {
            Month month = this.b;
            if (j <= month.f(month.e)) {
                return true;
            }
        }
        return false;
    }

    public void o(@l1b Month month) {
        this.d = month;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeParcelable(this.a, 0);
        parcel.writeParcelable(this.b, 0);
        parcel.writeParcelable(this.d, 0);
        parcel.writeParcelable(this.c, 0);
        parcel.writeInt(this.e);
    }

    private CalendarConstraints(@kya Month month, @kya Month month2, @kya DateValidator dateValidator, @l1b Month month3, int i) {
        Objects.requireNonNull(month, "start cannot be null");
        Objects.requireNonNull(month2, "end cannot be null");
        Objects.requireNonNull(dateValidator, "validator cannot be null");
        this.a = month;
        this.b = month2;
        this.d = month3;
        this.e = i;
        this.c = dateValidator;
        if (month3 != null && month.compareTo(month3) > 0) {
            throw new IllegalArgumentException("start Month cannot be after current Month");
        }
        if (month3 != null && month3.compareTo(month2) > 0) {
            throw new IllegalArgumentException("current Month cannot be after end Month");
        }
        if (i < 0 || i > s7h.p().getMaximum(7)) {
            throw new IllegalArgumentException("firstDayOfWeek is not valid");
        }
        this.m = month.k(month2) + 1;
        this.f = (month2.c - month.c) + 1;
    }

    public static final class b {
        public static final long f = s7h.a(Month.b(com.haibin.calendarview.b.T0, 0).f);
        public static final long g = s7h.a(Month.b(2100, 11).f);
        public static final String h = "DEEP_COPY_VALIDATOR_KEY";
        public long a;
        public long b;
        public Long c;
        public int d;
        public DateValidator e;

        public b() {
            this.a = f;
            this.b = g;
            this.e = DateValidatorPointForward.from(Long.MIN_VALUE);
        }

        @kya
        public CalendarConstraints build() {
            Bundle bundle = new Bundle();
            bundle.putParcelable(h, this.e);
            Month monthC = Month.c(this.a);
            Month monthC2 = Month.c(this.b);
            DateValidator dateValidator = (DateValidator) bundle.getParcelable(h);
            Long l = this.c;
            return new CalendarConstraints(monthC, monthC2, dateValidator, l == null ? null : Month.c(l.longValue()), this.d, null);
        }

        @vn1
        @kya
        public b setEnd(long j) {
            this.b = j;
            return this;
        }

        @vn1
        @kya
        public b setFirstDayOfWeek(int i) {
            this.d = i;
            return this;
        }

        @vn1
        @kya
        public b setOpenAt(long j) {
            this.c = Long.valueOf(j);
            return this;
        }

        @vn1
        @kya
        public b setStart(long j) {
            this.a = j;
            return this;
        }

        @vn1
        @kya
        public b setValidator(@kya DateValidator dateValidator) {
            Objects.requireNonNull(dateValidator, "validator cannot be null");
            this.e = dateValidator;
            return this;
        }

        public b(@kya CalendarConstraints calendarConstraints) {
            this.a = f;
            this.b = g;
            this.e = DateValidatorPointForward.from(Long.MIN_VALUE);
            this.a = calendarConstraints.a.f;
            this.b = calendarConstraints.b.f;
            this.c = Long.valueOf(calendarConstraints.d.f);
            this.d = calendarConstraints.e;
            this.e = calendarConstraints.c;
        }
    }
}
