package com.haibin.calendarview;

import android.content.Context;
import android.view.View;
import defpackage.nrf;
import defpackage.ql1;
import defpackage.wl1;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public abstract class BaseMonthView extends BaseView {
    public MonthViewPager p1;
    public int q1;
    public int r1;
    public int s1;
    public int t1;
    public int u1;

    public BaseMonthView(Context context) {
        super(context);
    }

    @nrf({"WrongConstant"})
    private void initCalendar() {
        b bVar;
        CalendarView.h hVar;
        this.u1 = wl1.h(this.q1, this.r1, this.a.S());
        int iL = wl1.l(this.q1, this.r1, this.a.S());
        int iG = wl1.g(this.q1, this.r1);
        List<ql1> listW = wl1.w(this.q1, this.r1, this.a.j(), this.a.S());
        this.g1 = listW;
        if (listW.contains(this.a.j())) {
            this.n1 = this.g1.indexOf(this.a.j());
        } else {
            this.n1 = this.g1.indexOf(this.a.y0);
        }
        if (this.n1 > 0 && (hVar = (bVar = this.a).n0) != null && hVar.onCalendarIntercept(bVar.y0)) {
            this.n1 = -1;
        }
        if (this.a.B() == 0) {
            this.s1 = 6;
        } else {
            this.s1 = ((iL + iG) + this.u1) / 7;
        }
        a();
        invalidate();
    }

    @Override // com.haibin.calendarview.BaseView
    public void f() {
    }

    @Override // com.haibin.calendarview.BaseView
    public void g() {
    }

    public ql1 getIndex() {
        if (this.i1 != 0 && this.h1 != 0) {
            int iG = ((int) (this.k1 - this.a.g())) / this.i1;
            if (iG >= 7) {
                iG = 6;
            }
            int i = ((((int) this.l1) / this.h1) * 7) + iG;
            if (i >= 0 && i < this.g1.size()) {
                return this.g1.get(i);
            }
        }
        return null;
    }

    @Override // com.haibin.calendarview.BaseView
    public void j() {
        List<ql1> list = this.g1;
        if (list == null) {
            return;
        }
        if (list.contains(this.a.j())) {
            Iterator<ql1> it = this.g1.iterator();
            while (it.hasNext()) {
                it.next().setCurrentDay(false);
            }
            this.g1.get(this.g1.indexOf(this.a.j())).setCurrentDay(true);
        }
        invalidate();
    }

    @Override // com.haibin.calendarview.BaseView
    public void k() {
        super.k();
        this.t1 = wl1.j(this.q1, this.r1, this.h1, this.a.S(), this.a.B());
    }

    public final int m(ql1 ql1Var) {
        return this.g1.indexOf(ql1Var);
    }

    public final void n(int i, int i2) {
        this.q1 = i;
        this.r1 = i2;
        initCalendar();
        this.t1 = wl1.j(i, i2, this.h1, this.a.S(), this.a.B());
    }

    public void o(int i, int i2) {
    }

    @Override // android.view.View
    public void onMeasure(int i, int i2) {
        if (this.s1 != 0) {
            i2 = View.MeasureSpec.makeMeasureSpec(this.t1, 1073741824);
        }
        super.onMeasure(i, i2);
    }

    public final void p() {
        this.s1 = wl1.k(this.q1, this.r1, this.a.S(), this.a.B());
        this.t1 = wl1.j(this.q1, this.r1, this.h1, this.a.S(), this.a.B());
        invalidate();
    }

    public final void q() {
        initCalendar();
        this.t1 = wl1.j(this.q1, this.r1, this.h1, this.a.S(), this.a.B());
    }

    public final void setSelectedCalendar(ql1 ql1Var) {
        this.n1 = this.g1.indexOf(ql1Var);
    }
}
