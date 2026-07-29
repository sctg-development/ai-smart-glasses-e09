package com.haibin.calendarview;

import android.content.Context;
import android.view.View;
import defpackage.ql1;
import defpackage.wl1;
import java.util.Calendar;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public abstract class BaseWeekView extends BaseView {
    public BaseWeekView(Context context) {
        super(context);
    }

    @Override // com.haibin.calendarview.BaseView
    public void f() {
    }

    @Override // com.haibin.calendarview.BaseView
    public void g() {
    }

    public ql1 getIndex() {
        int iG = ((int) (this.k1 - this.a.g())) / this.i1;
        if (iG >= 7) {
            iG = 6;
        }
        int i = ((((int) this.l1) / this.h1) * 7) + iG;
        if (i < 0 || i >= this.g1.size()) {
            return null;
        }
        return this.g1.get(i);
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

    public final int m(boolean z) {
        for (int i = 0; i < this.g1.size(); i++) {
            boolean zC = c(this.g1.get(i));
            if (z && zC) {
                return i;
            }
            if (!z && !zC) {
                return i - 1;
            }
        }
        return z ? 6 : 0;
    }

    public final boolean n(ql1 ql1Var) {
        Calendar calendar = Calendar.getInstance();
        calendar.set(this.a.x(), this.a.z() - 1, this.a.y());
        long timeInMillis = calendar.getTimeInMillis();
        calendar.set(ql1Var.getYear(), ql1Var.getMonth() - 1, ql1Var.getDay());
        return calendar.getTimeInMillis() < timeInMillis;
    }

    public void o(int i) {
    }

    @Override // android.view.View
    public void onMeasure(int i, int i2) {
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(this.h1, 1073741824));
    }

    public final void p(ql1 ql1Var, boolean z) {
        List<ql1> list;
        b bVar;
        CalendarView.q qVar;
        if (this.Q == null || this.a.s0 == null || (list = this.g1) == null || list.size() == 0) {
            return;
        }
        int iV = wl1.v(ql1Var, this.a.S());
        if (this.g1.contains(this.a.j())) {
            iV = wl1.v(this.a.j(), this.a.S());
        }
        ql1 ql1Var2 = this.g1.get(iV);
        if (this.a.J() != 0) {
            if (this.g1.contains(this.a.y0)) {
                ql1Var2 = this.a.y0;
            } else {
                this.n1 = -1;
            }
        }
        if (!c(ql1Var2)) {
            iV = m(n(ql1Var2));
            ql1Var2 = this.g1.get(iV);
        }
        ql1Var2.setCurrentDay(ql1Var2.equals(this.a.j()));
        this.a.s0.onWeekDateSelected(ql1Var2, false);
        this.Q.q(wl1.u(ql1Var2, this.a.S()));
        b bVar2 = this.a;
        if (bVar2.o0 != null && z && bVar2.J() == 0) {
            this.a.o0.onCalendarSelect(ql1Var2, false);
        }
        this.Q.o();
        if (this.a.J() == 0) {
            this.n1 = iV;
        }
        b bVar3 = this.a;
        if (!bVar3.U && bVar3.z0 != null && ql1Var.getYear() != this.a.z0.getYear() && (qVar = (bVar = this.a).t0) != null) {
            qVar.onYearChange(bVar.z0.getYear());
        }
        this.a.z0 = ql1Var2;
        invalidate();
    }

    public final void q() {
        invalidate();
    }

    public final void r() {
        if (this.g1.contains(this.a.y0)) {
            return;
        }
        this.n1 = -1;
        invalidate();
    }

    public final void s() {
        ql1 ql1VarF = wl1.f(this.a.x(), this.a.z(), this.a.y(), ((Integer) getTag()).intValue() + 1, this.a.S());
        setSelectedCalendar(this.a.y0);
        setup(ql1VarF);
    }

    public final void setSelectedCalendar(ql1 ql1Var) {
        if (this.a.J() != 1 || ql1Var.equals(this.a.y0)) {
            this.n1 = this.g1.indexOf(ql1Var);
        }
    }

    public final void setup(ql1 ql1Var) {
        b bVar = this.a;
        this.g1 = wl1.x(ql1Var, bVar, bVar.S());
        a();
        invalidate();
    }
}
