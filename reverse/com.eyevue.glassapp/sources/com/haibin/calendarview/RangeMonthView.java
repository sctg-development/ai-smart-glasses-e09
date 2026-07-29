package com.haibin.calendarview;

import android.content.Context;
import android.graphics.Canvas;
import android.view.View;
import defpackage.ql1;
import defpackage.wl1;

/* JADX INFO: loaded from: classes5.dex */
public abstract class RangeMonthView extends BaseMonthView {
    public RangeMonthView(Context context) {
        super(context);
    }

    private void draw(Canvas canvas, ql1 ql1Var, int i, int i2) {
        int iG = (i2 * this.i1) + this.a.g();
        int i3 = i * this.h1;
        o(iG, i3);
        boolean zR = r(ql1Var);
        boolean zHasScheme = ql1Var.hasScheme();
        boolean zT = t(ql1Var);
        boolean zS = s(ql1Var);
        if (zHasScheme) {
            if ((zR ? v(canvas, ql1Var, iG, i3, true, zT, zS) : false) || !zR) {
                this.C.setColor(ql1Var.getSchemeColor() != 0 ? ql1Var.getSchemeColor() : this.a.H());
                u(canvas, ql1Var, iG, i3, true);
            }
        } else if (zR) {
            v(canvas, ql1Var, iG, i3, false, zT, zS);
        }
        w(canvas, ql1Var, iG, i3, zHasScheme, zR);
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
                    CalendarView.k kVar = this.a.p0;
                    if (kVar != null) {
                        kVar.onCalendarSelectOutOfRange(index);
                        return;
                    }
                    return;
                }
                b bVar = this.a;
                ql1 ql1Var = bVar.C0;
                if (ql1Var != null && bVar.D0 == null) {
                    int iB = wl1.b(index, ql1Var);
                    if (iB >= 0 && this.a.w() != -1 && this.a.w() > iB + 1) {
                        CalendarView.k kVar2 = this.a.p0;
                        if (kVar2 != null) {
                            kVar2.onSelectOutOfRange(index, true);
                            return;
                        }
                        return;
                    }
                    if (this.a.r() != -1 && this.a.r() < wl1.b(index, this.a.C0) + 1) {
                        CalendarView.k kVar3 = this.a.p0;
                        if (kVar3 != null) {
                            kVar3.onSelectOutOfRange(index, false);
                            return;
                        }
                        return;
                    }
                }
                b bVar2 = this.a;
                ql1 ql1Var2 = bVar2.C0;
                if (ql1Var2 == null || bVar2.D0 != null) {
                    bVar2.C0 = index;
                    bVar2.D0 = null;
                } else {
                    int iCompareTo = index.compareTo(ql1Var2);
                    if (this.a.w() == -1 && iCompareTo <= 0) {
                        b bVar3 = this.a;
                        bVar3.C0 = index;
                        bVar3.D0 = null;
                    } else if (iCompareTo < 0) {
                        b bVar4 = this.a;
                        bVar4.C0 = index;
                        bVar4.D0 = null;
                    } else if (iCompareTo != 0 || this.a.w() == 1) {
                        this.a.D0 = index;
                    } else {
                        this.a.D0 = index;
                    }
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
                b bVar5 = this.a;
                CalendarView.k kVar4 = bVar5.p0;
                if (kVar4 != null) {
                    kVar4.onCalendarRangeSelect(index, bVar5.D0 != null);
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
        for (int i3 = 0; i3 < this.s1; i3++) {
            for (int i4 = 0; i4 < 7; i4++) {
                ql1 ql1Var = this.g1.get(i2);
                if (this.a.B() == 1) {
                    if (i2 > this.g1.size() - this.u1) {
                        return;
                    }
                    if (ql1Var.isCurrentMonth()) {
                    }
                    i2++;
                } else if (this.a.B() == 2 && i2 >= i) {
                    return;
                }
                draw(canvas, ql1Var, i3, i4);
                i2++;
            }
        }
    }

    @Override // android.view.View.OnLongClickListener
    public boolean onLongClick(View view) {
        return false;
    }

    public boolean r(ql1 ql1Var) {
        if (this.a.C0 == null || e(ql1Var)) {
            return false;
        }
        b bVar = this.a;
        if (bVar.D0 == null) {
            return ql1Var.compareTo(bVar.C0) == 0;
        }
        return ql1Var.compareTo(bVar.C0) >= 0 && ql1Var.compareTo(this.a.D0) <= 0;
    }

    public final boolean s(ql1 ql1Var) {
        ql1 ql1VarN = wl1.n(ql1Var);
        this.a.M0(ql1VarN);
        return this.a.C0 != null && r(ql1VarN);
    }

    public final boolean t(ql1 ql1Var) {
        ql1 ql1VarO = wl1.o(ql1Var);
        this.a.M0(ql1VarO);
        return this.a.C0 != null && r(ql1VarO);
    }

    public abstract void u(Canvas canvas, ql1 ql1Var, int i, int i2, boolean z);

    public abstract boolean v(Canvas canvas, ql1 ql1Var, int i, int i2, boolean z, boolean z2, boolean z3);

    public abstract void w(Canvas canvas, ql1 ql1Var, int i, int i2, boolean z, boolean z2);
}
