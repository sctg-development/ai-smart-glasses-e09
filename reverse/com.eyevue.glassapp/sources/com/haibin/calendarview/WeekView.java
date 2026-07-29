package com.haibin.calendarview;

import android.content.Context;
import android.graphics.Canvas;
import android.view.View;
import defpackage.ql1;
import defpackage.wl1;

/* JADX INFO: loaded from: classes5.dex */
public abstract class WeekView extends BaseWeekView {
    public WeekView(Context context) {
        super(context);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ql1 index;
        if (this.m1 && (index = getIndex()) != null) {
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
            CalendarView.m mVar = this.a.s0;
            if (mVar != null) {
                mVar.onWeekDateSelected(index, true);
            }
            if (this.Q != null) {
                this.Q.q(wl1.u(index, this.a.S()));
            }
            CalendarView.l lVar2 = this.a.o0;
            if (lVar2 != null) {
                lVar2.onCalendarSelect(index, true);
            }
            invalidate();
        }
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        if (this.g1.size() == 0) {
            return;
        }
        this.i1 = (getWidth() - (this.a.g() * 2)) / 7;
        g();
        int i = 0;
        while (i < this.g1.size()) {
            int iG = (this.i1 * i) + this.a.g();
            o(iG);
            ql1 ql1Var = this.g1.get(i);
            boolean z = i == this.n1;
            boolean zHasScheme = ql1Var.hasScheme();
            if (zHasScheme) {
                if ((z ? u(canvas, ql1Var, iG, true) : false) || !z) {
                    this.C.setColor(ql1Var.getSchemeColor() != 0 ? ql1Var.getSchemeColor() : this.a.H());
                    t(canvas, ql1Var, iG);
                }
            } else if (z) {
                u(canvas, ql1Var, iG, false);
            }
            v(canvas, ql1Var, iG, zHasScheme, z);
            i++;
        }
    }

    @Override // android.view.View.OnLongClickListener
    public boolean onLongClick(View view) {
        ql1 index;
        if (this.a.r0 == null || !this.m1 || (index = getIndex()) == null) {
            return false;
        }
        if (e(index)) {
            this.a.n0.onCalendarInterceptClick(index, true);
            return true;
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
        b bVar = this.a;
        bVar.z0 = bVar.y0;
        CalendarView.m mVar = bVar.s0;
        if (mVar != null) {
            mVar.onWeekDateSelected(index, true);
        }
        if (this.Q != null) {
            this.Q.q(wl1.u(index, this.a.S()));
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

    public abstract void t(Canvas canvas, ql1 ql1Var, int i);

    public abstract boolean u(Canvas canvas, ql1 ql1Var, int i, boolean z);

    public abstract void v(Canvas canvas, ql1 ql1Var, int i, boolean z, boolean z2);
}
