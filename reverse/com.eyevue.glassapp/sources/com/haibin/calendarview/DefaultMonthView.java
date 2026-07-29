package com.haibin.calendarview;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import defpackage.ql1;
import defpackage.wl1;

/* JADX INFO: loaded from: classes5.dex */
public final class DefaultMonthView extends MonthView {
    public Paint v1;
    public Paint w1;
    public float x1;
    public int y1;
    public float z1;

    public DefaultMonthView(Context context) {
        super(context);
        this.v1 = new Paint();
        this.w1 = new Paint();
        this.v1.setTextSize(wl1.c(context, 8.0f));
        this.v1.setColor(-1);
        this.v1.setAntiAlias(true);
        this.v1.setFakeBoldText(true);
        this.w1.setAntiAlias(true);
        this.w1.setStyle(Paint.Style.FILL);
        this.w1.setTextAlign(Paint.Align.CENTER);
        this.w1.setColor(-1223853);
        this.w1.setFakeBoldText(true);
        this.x1 = wl1.c(getContext(), 7.0f);
        this.y1 = wl1.c(getContext(), 4.0f);
        Paint.FontMetrics fontMetrics = this.w1.getFontMetrics();
        this.z1 = (this.x1 - fontMetrics.descent) + ((fontMetrics.bottom - fontMetrics.top) / 2.0f) + wl1.c(getContext(), 1.0f);
    }

    private float getTextWidth(String str) {
        return this.v1.measureText(str);
    }

    @Override // com.haibin.calendarview.MonthView
    public void r(Canvas canvas, ql1 ql1Var, int i, int i2) {
        this.w1.setColor(ql1Var.getSchemeColor());
        int i3 = this.i1 + i;
        int i4 = this.y1;
        float f = this.x1;
        canvas.drawCircle((i3 - i4) - (f / 2.0f), i4 + i2 + f, f, this.w1);
        canvas.drawText(ql1Var.getScheme(), (((i + this.i1) - this.y1) - (this.x1 / 2.0f)) - (getTextWidth(ql1Var.getScheme()) / 2.0f), i2 + this.y1 + this.z1, this.v1);
    }

    @Override // com.haibin.calendarview.MonthView
    public boolean s(Canvas canvas, ql1 ql1Var, int i, int i2, boolean z) {
        this.F.setStyle(Paint.Style.FILL);
        int i3 = this.y1;
        canvas.drawRect(i + i3, i2 + i3, (i + this.i1) - i3, (i2 + this.h1) - i3, this.F);
        return true;
    }

    @Override // com.haibin.calendarview.MonthView
    public void t(Canvas canvas, ql1 ql1Var, int i, int i2, boolean z, boolean z2) {
        Paint paint;
        Paint paint2;
        Paint paint3;
        int i3 = i + (this.i1 / 2);
        int i4 = i2 - (this.h1 / 6);
        if (z2) {
            float f = i3;
            canvas.drawText(String.valueOf(ql1Var.getDay()), f, this.j1 + i4, this.L);
            canvas.drawText(ql1Var.getLunar(), f, this.j1 + i2 + (this.h1 / 10), this.e);
            return;
        }
        if (z) {
            String strValueOf = String.valueOf(ql1Var.getDay());
            float f2 = i3;
            float f3 = this.j1 + i4;
            if (ql1Var.isCurrentDay()) {
                paint3 = this.M;
            } else {
                paint3 = ql1Var.isCurrentMonth() ? this.H : this.c;
            }
            canvas.drawText(strValueOf, f2, f3, paint3);
            canvas.drawText(ql1Var.getLunar(), f2, this.j1 + i2 + (this.h1 / 10), ql1Var.isCurrentDay() ? this.N : this.m);
            return;
        }
        String strValueOf2 = String.valueOf(ql1Var.getDay());
        float f4 = i3;
        float f5 = this.j1 + i4;
        if (ql1Var.isCurrentDay()) {
            paint = this.M;
        } else {
            paint = ql1Var.isCurrentMonth() ? this.b : this.c;
        }
        canvas.drawText(strValueOf2, f4, f5, paint);
        String lunar = ql1Var.getLunar();
        float f6 = this.j1 + i2 + (this.h1 / 10);
        if (ql1Var.isCurrentDay()) {
            paint2 = this.N;
        } else {
            paint2 = ql1Var.isCurrentMonth() ? this.d : this.f;
        }
        canvas.drawText(lunar, f4, f6, paint2);
    }
}
