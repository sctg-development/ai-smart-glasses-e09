package com.haibin.calendarview;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import defpackage.ql1;
import defpackage.wl1;

/* JADX INFO: loaded from: classes5.dex */
public class WeekBar extends LinearLayout {
    public b a;

    public WeekBar(Context context) {
        super(context);
        if ("com.haibin.calendarview.WeekBar".equals(getClass().getName())) {
            LayoutInflater.from(context).inflate(R.layout.cv_week_bar, (ViewGroup) this, true);
        }
    }

    private String getWeekString(int i, int i2) {
        String[] stringArray = getContext().getResources().getStringArray(R.array.week_string_array);
        if (i2 == 1) {
            return stringArray[i];
        }
        if (i2 == 2) {
            return stringArray[i == 6 ? 0 : i + 1];
        }
        return stringArray[i != 0 ? i - 1 : 6];
    }

    public int a(ql1 ql1Var, int i) {
        int week = ql1Var.getWeek();
        int i2 = week + 1;
        if (i == 1) {
            return week;
        }
        if (i == 2) {
            if (i2 == 1) {
                return 6;
            }
            return week - 1;
        }
        if (i2 == 7) {
            return 0;
        }
        return i2;
    }

    public void b(ql1 ql1Var, int i, boolean z) {
    }

    public void c(int i) {
        if ("com.haibin.calendarview.WeekBar".equalsIgnoreCase(getClass().getName())) {
            for (int i2 = 0; i2 < getChildCount(); i2++) {
                ((TextView) getChildAt(i2)).setText(getWeekString(i2, i));
            }
        }
    }

    @Override // android.widget.LinearLayout, android.view.View
    public void onMeasure(int i, int i2) {
        b bVar = this.a;
        super.onMeasure(i, bVar != null ? View.MeasureSpec.makeMeasureSpec(bVar.P(), 1073741824) : View.MeasureSpec.makeMeasureSpec(wl1.c(getContext(), 40.0f), 1073741824));
    }

    public void setTextColor(int i) {
        for (int i2 = 0; i2 < getChildCount(); i2++) {
            ((TextView) getChildAt(i2)).setTextColor(i);
        }
    }

    public void setTextSize(int i) {
        for (int i2 = 0; i2 < getChildCount(); i2++) {
            ((TextView) getChildAt(i2)).setTextSize(0, i);
        }
    }

    public void setup(b bVar) {
        this.a = bVar;
        if ("com.haibin.calendarview.WeekBar".equalsIgnoreCase(getClass().getName())) {
            setTextSize(this.a.U());
            setTextColor(bVar.T());
            setBackgroundColor(bVar.N());
            setPadding(bVar.g(), 0, bVar.g(), 0);
        }
    }
}
