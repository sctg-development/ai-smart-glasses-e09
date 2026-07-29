package com.haibin.calendarview;

import android.content.Context;
import android.graphics.Canvas;
import android.view.View;
import defpackage.ql1;
import defpackage.wl1;

/* JADX INFO: loaded from: classes5.dex */
public abstract class RangeWeekView extends BaseWeekView {
    public RangeWeekView(Context context) {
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
            CalendarView.m mVar = this.a.s0;
            if (mVar != null) {
                mVar.onWeekDateSelected(index, true);
            }
            if (this.Q != null) {
                this.Q.q(wl1.u(index, this.a.S()));
            }
            b bVar5 = this.a;
            CalendarView.k kVar4 = bVar5.p0;
            if (kVar4 != null) {
                kVar4.onCalendarRangeSelect(index, bVar5.D0 != null);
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
        for (int i = 0; i < 7; i++) {
            int iG = (this.i1 * i) + this.a.g();
            o(iG);
            ql1 ql1Var = this.g1.get(i);
            boolean zT = t(ql1Var);
            boolean zV = v(ql1Var);
            boolean zU = u(ql1Var);
            boolean zHasScheme = ql1Var.hasScheme();
            if (zHasScheme) {
                if ((zT ? x(canvas, ql1Var, iG, true, zV, zU) : false) || !zT) {
                    this.C.setColor(ql1Var.getSchemeColor() != 0 ? ql1Var.getSchemeColor() : this.a.H());
                    w(canvas, ql1Var, iG, zT);
                }
            } else if (zT) {
                x(canvas, ql1Var, iG, false, zV, zU);
            }
            y(canvas, ql1Var, iG, zHasScheme, zT);
        }
    }

    @Override // android.view.View.OnLongClickListener
    public boolean onLongClick(View view) {
        return false;
    }

    public boolean t(ql1 ql1Var) {
        if (this.a.C0 == null || e(ql1Var)) {
            return false;
        }
        b bVar = this.a;
        if (bVar.D0 == null) {
            return ql1Var.compareTo(bVar.C0) == 0;
        }
        return ql1Var.compareTo(bVar.C0) >= 0 && ql1Var.compareTo(this.a.D0) <= 0;
    }

    public final boolean u(ql1 ql1Var) {
        ql1 ql1VarN = wl1.n(ql1Var);
        this.a.M0(ql1VarN);
        return this.a.C0 != null && t(ql1VarN);
    }

    public final boolean v(ql1 ql1Var) {
        ql1 ql1VarO = wl1.o(ql1Var);
        this.a.M0(ql1VarO);
        return this.a.C0 != null && t(ql1VarO);
    }

    public abstract void w(Canvas canvas, ql1 ql1Var, int i, boolean z);

    public abstract boolean x(Canvas canvas, ql1 ql1Var, int i, boolean z, boolean z2, boolean z3);

    public abstract void y(Canvas canvas, ql1 ql1Var, int i, boolean z, boolean z2);
}
