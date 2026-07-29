package com.haibin.calendarview;

import android.content.Context;
import android.graphics.Canvas;
import android.view.View;
import defpackage.ql1;
import defpackage.wl1;

/* JADX INFO: loaded from: classes5.dex */
public abstract class MultiMonthView extends BaseMonthView {
    public MultiMonthView(Context context) {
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
                    CalendarView.j jVar = this.a.q0;
                    if (jVar != null) {
                        jVar.onCalendarMultiSelectOutOfRange(index);
                        return;
                    }
                    return;
                }
                String string = index.toString();
                if (this.a.A0.containsKey(string)) {
                    this.a.A0.remove(string);
                } else {
                    if (this.a.A0.size() >= this.a.p()) {
                        b bVar = this.a;
                        CalendarView.j jVar2 = bVar.q0;
                        if (jVar2 != null) {
                            jVar2.onMultiSelectOutOfSize(index, bVar.p());
                            return;
                        }
                        return;
                    }
                    this.a.A0.put(string, index);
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
                b bVar2 = this.a;
                CalendarView.j jVar3 = bVar2.q0;
                if (jVar3 != null) {
                    jVar3.onCalendarMultiSelect(index, bVar2.A0.size(), this.a.p());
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
        return !e(ql1Var) && this.a.A0.containsKey(ql1Var.toString());
    }

    public final boolean s(ql1 ql1Var) {
        ql1 ql1VarN = wl1.n(ql1Var);
        this.a.M0(ql1VarN);
        return r(ql1VarN);
    }

    public final boolean t(ql1 ql1Var) {
        ql1 ql1VarO = wl1.o(ql1Var);
        this.a.M0(ql1VarO);
        return r(ql1VarO);
    }

    public abstract void u(Canvas canvas, ql1 ql1Var, int i, int i2, boolean z);

    public abstract boolean v(Canvas canvas, ql1 ql1Var, int i, int i2, boolean z, boolean z2, boolean z3);

    public abstract void w(Canvas canvas, ql1 ql1Var, int i, int i2, boolean z, boolean z2);
}
