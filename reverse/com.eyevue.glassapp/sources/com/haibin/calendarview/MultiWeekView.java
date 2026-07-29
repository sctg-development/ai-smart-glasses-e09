package com.haibin.calendarview;

import android.content.Context;
import android.graphics.Canvas;
import android.view.View;
import defpackage.ql1;
import defpackage.wl1;

/* JADX INFO: loaded from: classes5.dex */
public abstract class MultiWeekView extends BaseWeekView {
    public MultiWeekView(Context context) {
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
            CalendarView.m mVar = this.a.s0;
            if (mVar != null) {
                mVar.onWeekDateSelected(index, true);
            }
            if (this.Q != null) {
                this.Q.q(wl1.u(index, this.a.S()));
            }
            b bVar2 = this.a;
            CalendarView.j jVar3 = bVar2.q0;
            if (jVar3 != null) {
                jVar3.onCalendarMultiSelect(index, bVar2.A0.size(), this.a.p());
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
        return !e(ql1Var) && this.a.A0.containsKey(ql1Var.toString());
    }

    public final boolean u(ql1 ql1Var) {
        ql1 ql1VarN = wl1.n(ql1Var);
        this.a.M0(ql1VarN);
        return t(ql1VarN);
    }

    public final boolean v(ql1 ql1Var) {
        ql1 ql1VarO = wl1.o(ql1Var);
        this.a.M0(ql1VarO);
        return t(ql1VarO);
    }

    public abstract void w(Canvas canvas, ql1 ql1Var, int i, boolean z);

    public abstract boolean x(Canvas canvas, ql1 ql1Var, int i, boolean z, boolean z2, boolean z3);

    public abstract void y(Canvas canvas, ql1 ql1Var, int i, boolean z, boolean z2);
}
