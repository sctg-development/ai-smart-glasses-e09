package com.eyevue.glassapp.view.alarmclock;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import com.eyevue.common.R;
import com.haibin.calendarview.MonthView;
import defpackage.i4f;
import defpackage.ql1;
import java.util.Calendar;

/* JADX INFO: loaded from: classes4.dex */
public class GlassesMonthView extends MonthView {
    public GlassesMonthView(Context context) {
        super(context);
    }

    @Override // com.haibin.calendarview.BaseView
    public void b() {
        super.b();
        Paint paint = this.b;
        Paint.Align align = Paint.Align.CENTER;
        paint.setTextAlign(align);
        this.c.setTextAlign(align);
        this.H.setTextAlign(align);
        this.M.setTextAlign(align);
        this.C.setTextAlign(align);
        this.L.setTextAlign(align);
        this.b.setTextSize(i4f.dp2px(14.0f));
        this.c.setTextSize(i4f.dp2px(14.0f));
        this.H.setTextSize(i4f.dp2px(14.0f));
        this.M.setTextSize(i4f.dp2px(14.0f));
        this.L.setTextSize(i4f.dp2px(14.0f));
        this.b.setFakeBoldText(false);
        this.c.setFakeBoldText(false);
        this.H.setFakeBoldText(false);
        this.M.setFakeBoldText(false);
        this.L.setFakeBoldText(false);
        this.F.setColor(getContext().getResources().getColor(R.color.color_5c5113));
        this.L.setColor(getContext().getResources().getColor(R.color.white));
        this.b.setColor(getContext().getResources().getColor(R.color.white));
        this.c.setColor(getContext().getResources().getColor(R.color.color_8e));
    }

    @Override // com.haibin.calendarview.MonthView
    public void r(Canvas canvas, ql1 calendar, int x, int y) {
    }

    @Override // com.haibin.calendarview.MonthView
    public boolean s(Canvas canvas, ql1 calendar, int x, int y, boolean hasScheme) {
        return hasScheme;
    }

    @Override // com.haibin.calendarview.MonthView
    public void t(Canvas canvas, ql1 calendar, int x, int y, boolean hasScheme, boolean isSelected) {
        float f = this.j1 + y;
        int i = this.i1;
        int i2 = x + (i / 2);
        int i3 = this.h1;
        int i4 = y + (i3 / 2);
        int iMin = Math.min(i, i3) / 2;
        Calendar calendar2 = Calendar.getInstance();
        boolean z = true;
        int i5 = calendar2.get(1);
        int i6 = calendar2.get(2) + 1;
        int i7 = calendar2.get(5);
        if (calendar.getYear() >= i5 && ((calendar.getYear() != i5 || calendar.getMonth() >= i6) && (calendar.getYear() != i5 || calendar.getMonth() != i6 || calendar.getDay() >= i7))) {
            z = false;
        }
        if (calendar.getYear() <= i5 && ((calendar.getYear() != i5 || calendar.getMonth() <= i6) && calendar.getYear() == i5 && calendar.getMonth() == i6)) {
            calendar.getDay();
        }
        if (isSelected) {
            float f2 = i2;
            canvas.drawCircle(f2, i4, iMin, this.F);
            canvas.drawText(String.valueOf(calendar.getDay()), f2, f, this.L);
        } else if (!calendar.isCurrentMonth()) {
            canvas.drawText(String.valueOf(calendar.getDay()), i2, f, this.c);
        } else if (z) {
            canvas.drawText(String.valueOf(calendar.getDay()), i2, f, this.c);
        } else {
            canvas.drawText(String.valueOf(calendar.getDay()), i2, f, this.b);
        }
    }
}
