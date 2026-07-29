package com.haibin.calendarview;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import defpackage.ql1;
import defpackage.wl1;

/* JADX INFO: loaded from: classes5.dex */
public class DefaultYearView extends YearView {
    public int s1;

    public DefaultYearView(Context context) {
        super(context);
        this.s1 = wl1.c(context, 3.0f);
    }

    @Override // com.haibin.calendarview.YearView
    public void c(Canvas canvas, int i, int i2, int i3, int i4, int i5, int i6) {
        canvas.drawText(getContext().getResources().getStringArray(R.array.month_string_array)[i2 - 1], (i3 + (this.j1 / 2)) - this.s1, i4 + this.l1, this.Q);
    }

    @Override // com.haibin.calendarview.YearView
    public void d(Canvas canvas, ql1 ql1Var, int i, int i2) {
    }

    @Override // com.haibin.calendarview.YearView
    public boolean e(Canvas canvas, ql1 ql1Var, int i, int i2, boolean z) {
        return false;
    }

    @Override // com.haibin.calendarview.YearView
    public void f(Canvas canvas, ql1 ql1Var, int i, int i2, boolean z, boolean z2) {
        Paint paint;
        Paint paint2;
        float f = this.k1 + i2;
        int i3 = i + (this.j1 / 2);
        if (z2) {
            canvas.drawText(String.valueOf(ql1Var.getDay()), i3, f, z ? this.H : this.L);
            return;
        }
        if (z) {
            String strValueOf = String.valueOf(ql1Var.getDay());
            float f2 = i3;
            if (ql1Var.isCurrentDay()) {
                paint2 = this.M;
            } else {
                paint2 = ql1Var.isCurrentMonth() ? this.H : this.c;
            }
            canvas.drawText(strValueOf, f2, f, paint2);
            return;
        }
        String strValueOf2 = String.valueOf(ql1Var.getDay());
        float f3 = i3;
        if (ql1Var.isCurrentDay()) {
            paint = this.M;
        } else {
            paint = ql1Var.isCurrentMonth() ? this.b : this.c;
        }
        canvas.drawText(strValueOf2, f3, f, paint);
    }

    @Override // com.haibin.calendarview.YearView
    public void g(Canvas canvas, int i, int i2, int i3, int i4, int i5) {
        canvas.drawText(getContext().getResources().getStringArray(R.array.year_view_week_string_array)[i], i2 + (i4 / 2), i3 + this.m1, this.g1);
    }
}
