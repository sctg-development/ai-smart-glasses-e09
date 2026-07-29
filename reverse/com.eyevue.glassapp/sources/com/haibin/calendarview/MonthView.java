package com.haibin.calendarview;

import android.content.Context;
import android.graphics.Canvas;
import android.view.View;
import defpackage.ql1;
import defpackage.wl1;

/* JADX INFO: loaded from: classes5.dex */
public abstract class MonthView extends BaseMonthView {
    public MonthView(Context context) {
        super(context);
    }

    private void draw(Canvas canvas, ql1 ql1Var, int i, int i2, int i3) {
        int iG = (i2 * this.i1) + this.a.g();
        int i4 = i * this.h1;
        o(iG, i4);
        boolean z = i3 == this.n1;
        boolean zHasScheme = ql1Var.hasScheme();
        if (zHasScheme) {
            if ((z ? s(canvas, ql1Var, iG, i4, true) : false) || !z) {
                this.C.setColor(ql1Var.getSchemeColor() != 0 ? ql1Var.getSchemeColor() : this.a.H());
                r(canvas, ql1Var, iG, i4);
            }
        } else if (z) {
            s(canvas, ql1Var, iG, i4, false);
        }
        t(canvas, ql1Var, iG, i4, zHasScheme, z);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ql1 index;
        MonthViewPager monthViewPager;
        if (this.m1 && (index = getIndex()) != null) {
            if (this.a.B() != 1 || index.isCurrentMonth()) {
                if (e(index)) {
                    this.a.n0.onCalendarInterceptClick(index, true);
                    return;
                }
                if (!c(index)) {
                    CalendarView.l lVar = this.a.o0;
                    if (lVar != null) {
                        lVar.onCalendarOutOfRange(index);
                        return;
                    }
                    return;
                }
                this.n1 = this.g1.indexOf(index);
                if (!index.isCurrentMonth() && (monthViewPager = this.p1) != null) {
                    int currentItem = monthViewPager.getCurrentItem();
                    this.p1.setCurrentItem(this.n1 < 7 ? currentItem - 1 : currentItem + 1);
                }
                CalendarView.m mVar = this.a.s0;
                if (mVar != null) {
                    mVar.onMonthDateSelected(index, true);
                }
                if (this.Q != null) {
                    if (index.isCurrentMonth()) {
                        this.Q.p(this.g1.indexOf(index));
                    } else {
                        this.Q.q(wl1.u(index, this.a.S()));
                    }
                }
                CalendarView.l lVar2 = this.a.o0;
                if (lVar2 != null) {
                    lVar2.onCalendarSelect(index, true);
                }
            }
        }
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        if (this.s1 == 0) {
            return;
        }
        this.i1 = (getWidth() - (this.a.g() * 2)) / 7;
        g();
        int i = this.s1 * 7;
        int i2 = 0;
        int i3 = 0;
        while (i3 < this.s1) {
            int i4 = i2;
            for (int i5 = 0; i5 < 7; i5++) {
                ql1 ql1Var = this.g1.get(i4);
                if (this.a.B() == 1) {
                    if (i4 > this.g1.size() - this.u1) {
                        return;
                    }
                    if (ql1Var.isCurrentMonth()) {
                    }
                    i4++;
                } else if (this.a.B() == 2 && i4 >= i) {
                    return;
                }
                draw(canvas, ql1Var, i3, i5, i4);
                i4++;
            }
            i3++;
            i2 = i4;
        }
    }

    @Override // android.view.View.OnLongClickListener
    public boolean onLongClick(View view) {
        ql1 index;
        MonthViewPager monthViewPager;
        if (this.a.r0 == null || !this.m1 || (index = getIndex()) == null) {
            return false;
        }
        if (this.a.B() == 1 && !index.isCurrentMonth()) {
            return false;
        }
        if (e(index)) {
            this.a.n0.onCalendarInterceptClick(index, true);
            return false;
        }
        if (!c(index)) {
            CalendarView.i iVar = this.a.r0;
            if (iVar != null) {
                iVar.onCalendarLongClickOutOfRange(index);
            }
            return true;
        }
        if (this.a.p0()) {
            CalendarView.i iVar2 = this.a.r0;
            if (iVar2 != null) {
                iVar2.onCalendarLongClick(index);
            }
            return true;
        }
        this.n1 = this.g1.indexOf(index);
        if (!index.isCurrentMonth() && (monthViewPager = this.p1) != null) {
            int currentItem = monthViewPager.getCurrentItem();
            this.p1.setCurrentItem(this.n1 < 7 ? currentItem - 1 : currentItem + 1);
        }
        CalendarView.m mVar = this.a.s0;
        if (mVar != null) {
            mVar.onMonthDateSelected(index, true);
        }
        if (this.Q != null) {
            if (index.isCurrentMonth()) {
                this.Q.p(this.g1.indexOf(index));
            } else {
                this.Q.q(wl1.u(index, this.a.S()));
            }
        }
        CalendarView.l lVar = this.a.o0;
        if (lVar != null) {
            lVar.onCalendarSelect(index, true);
        }
        CalendarView.i iVar3 = this.a.r0;
        if (iVar3 != null) {
            iVar3.onCalendarLongClick(index);
        }
        invalidate();
        return true;
    }

    public abstract void r(Canvas canvas, ql1 ql1Var, int i, int i2);

    public abstract boolean s(Canvas canvas, ql1 ql1Var, int i, int i2, boolean z);

    public abstract void t(Canvas canvas, ql1 ql1Var, int i, int i2, boolean z, boolean z2);
}
