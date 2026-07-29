package com.haibin.calendarview;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import defpackage.ql1;
import defpackage.wl1;

/* JADX INFO: loaded from: classes5.dex */
public final class DefaultWeekView extends WeekView {
    public Paint p1;
    public Paint q1;
    public float r1;
    public int s1;
    public float t1;

    public DefaultWeekView(Context context) {
        super(context);
        this.p1 = new Paint();
        this.q1 = new Paint();
        this.p1.setTextSize(wl1.c(context, 8.0f));
        this.p1.setColor(-1);
        this.p1.setAntiAlias(true);
        this.p1.setFakeBoldText(true);
        this.q1.setAntiAlias(true);
        this.q1.setStyle(Paint.Style.FILL);
        this.q1.setTextAlign(Paint.Align.CENTER);
        this.q1.setColor(-1223853);
        this.q1.setFakeBoldText(true);
        this.r1 = wl1.c(getContext(), 7.0f);
        this.s1 = wl1.c(getContext(), 4.0f);
        Paint.FontMetrics fontMetrics = this.q1.getFontMetrics();
        this.t1 = (this.r1 - fontMetrics.descent) + ((fontMetrics.bottom - fontMetrics.top) / 2.0f) + wl1.c(getContext(), 1.0f);
    }

    private float getTextWidth(String str) {
        return this.p1.measureText(str);
    }

    @Override // com.haibin.calendarview.WeekView
    public void t(Canvas canvas, ql1 ql1Var, int i) {
        this.q1.setColor(ql1Var.getSchemeColor());
        int i2 = this.i1 + i;
        int i3 = this.s1;
        float f = this.r1;
        canvas.drawCircle((i2 - i3) - (f / 2.0f), i3 + f, f, this.q1);
        canvas.drawText(ql1Var.getScheme(), (((i + this.i1) - this.s1) - (this.r1 / 2.0f)) - (getTextWidth(ql1Var.getScheme()) / 2.0f), this.s1 + this.t1, this.p1);
    }

    @Override // com.haibin.calendarview.WeekView
    public boolean u(Canvas canvas, ql1 ql1Var, int i, boolean z) {
        this.F.setStyle(Paint.Style.FILL);
        int i2 = this.s1;
        canvas.drawRect(i + i2, i2, (i + this.i1) - i2, this.h1 - i2, this.F);
        return true;
    }

    @Override // com.haibin.calendarview.WeekView
    public void v(Canvas canvas, ql1 ql1Var, int i, boolean z, boolean z2) {
        Paint paint;
        Paint paint2;
        Paint paint3;
        int i2 = i + (this.i1 / 2);
        int i3 = (-this.h1) / 6;
        if (z2) {
            float f = i2;
            canvas.drawText(String.valueOf(ql1Var.getDay()), f, this.j1 + i3, this.L);
            canvas.drawText(ql1Var.getLunar(), f, this.j1 + (this.h1 / 10), this.e);
            return;
        }
        if (z) {
            String strValueOf = String.valueOf(ql1Var.getDay());
            float f2 = i2;
            float f3 = this.j1 + i3;
            if (ql1Var.isCurrentDay()) {
                paint3 = this.M;
            } else {
                paint3 = ql1Var.isCurrentMonth() ? this.H : this.c;
            }
            canvas.drawText(strValueOf, f2, f3, paint3);
            canvas.drawText(ql1Var.getLunar(), f2, this.j1 + (this.h1 / 10), ql1Var.isCurrentDay() ? this.N : this.m);
            return;
        }
        String strValueOf2 = String.valueOf(ql1Var.getDay());
        float f4 = i2;
        float f5 = this.j1 + i3;
        if (ql1Var.isCurrentDay()) {
            paint = this.M;
        } else {
            paint = ql1Var.isCurrentMonth() ? this.b : this.c;
        }
        canvas.drawText(strValueOf2, f4, f5, paint);
        String lunar = ql1Var.getLunar();
        float f6 = this.j1 + (this.h1 / 10);
        if (ql1Var.isCurrentDay()) {
            paint2 = this.N;
        } else {
            paint2 = ql1Var.isCurrentMonth() ? this.d : this.f;
        }
        canvas.drawText(lunar, f4, f6, paint2);
    }
}
