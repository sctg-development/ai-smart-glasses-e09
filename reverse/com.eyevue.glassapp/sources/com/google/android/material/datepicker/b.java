package com.google.android.material.datepicker;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.TextView;
import com.google.android.material.R;
import com.google.android.material.timepicker.TimeModel;
import defpackage.awb;
import defpackage.kya;
import defpackage.l1b;
import defpackage.mkh;
import defpackage.rl1;
import defpackage.s7h;
import defpackage.vl1;
import defpackage.zh3;
import java.util.Collection;
import java.util.Iterator;

/* JADX INFO: loaded from: classes4.dex */
public class b extends BaseAdapter {
    public static final int F = -1;
    public final Month a;
    public final DateSelector<?> b;
    public Collection<Long> c;
    public vl1 d;
    public final CalendarConstraints e;

    @l1b
    public final DayViewDecorator f;
    public static final int m = s7h.p().getMaximum(4);
    public static final int C = (s7h.p().getMaximum(5) + s7h.p().getMaximum(7)) - 1;

    public b(Month month, DateSelector<?> dateSelector, CalendarConstraints calendarConstraints, @l1b DayViewDecorator dayViewDecorator) {
        this.a = month;
        this.b = dateSelector;
        this.e = calendarConstraints;
        this.f = dayViewDecorator;
        this.c = dateSelector.getSelectedDays();
    }

    private String getDayContentDescription(Context context, long j) {
        return zh3.e(context, j, isToday(j), f(j), c(j));
    }

    private void initializeStyles(Context context) {
        if (this.d == null) {
            this.d = new vl1(context);
        }
    }

    private boolean isSelected(long j) {
        Iterator<Long> it = this.b.getSelectedDays().iterator();
        while (it.hasNext()) {
            if (s7h.a(j) == s7h.a(it.next().longValue())) {
                return true;
            }
        }
        return false;
    }

    private boolean isToday(long j) {
        return s7h.o().getTimeInMillis() == j;
    }

    private void updateSelectedState(@l1b TextView textView, long j, int i) {
        boolean z;
        rl1 rl1Var;
        rl1 rl1Var2;
        if (textView == null) {
            return;
        }
        Context context = textView.getContext();
        String dayContentDescription = getDayContentDescription(context, j);
        textView.setContentDescription(dayContentDescription);
        boolean zIsValid = this.e.getDateValidator().isValid(j);
        if (zIsValid) {
            textView.setEnabled(true);
            boolean zIsSelected = isSelected(j);
            textView.setSelected(zIsSelected);
            if (zIsSelected) {
                rl1Var2 = this.d.b;
            } else {
                rl1Var2 = isToday(j) ? this.d.c : this.d.a;
            }
            rl1Var = rl1Var2;
            z = zIsSelected;
        } else {
            textView.setEnabled(false);
            z = false;
            rl1Var = this.d.g;
        }
        DayViewDecorator dayViewDecorator = this.f;
        if (dayViewDecorator == null || i == -1) {
            rl1Var.f(textView);
            return;
        }
        Month month = this.a;
        int i2 = month.c;
        int i3 = month.b;
        boolean z2 = z;
        rl1Var.g(textView, dayViewDecorator.getBackgroundColor(context, i2, i3, i, zIsValid, z2));
        Drawable compoundDrawableLeft = this.f.getCompoundDrawableLeft(context, i2, i3, i, zIsValid, z2);
        Drawable compoundDrawableTop = this.f.getCompoundDrawableTop(context, i2, i3, i, zIsValid, z2);
        Drawable compoundDrawableRight = this.f.getCompoundDrawableRight(context, i2, i3, i, zIsValid, z);
        boolean z3 = z;
        textView.setCompoundDrawables(compoundDrawableLeft, compoundDrawableTop, compoundDrawableRight, this.f.getCompoundDrawableBottom(context, i2, i3, i, zIsValid, z3));
        textView.setContentDescription(this.f.getContentDescription(context, i2, i3, i, zIsValid, z3, dayContentDescription));
    }

    private void updateSelectedStateForDate(MaterialCalendarGridView materialCalendarGridView, long j) {
        if (Month.c(j).equals(this.a)) {
            int iG = this.a.g(j);
            updateSelectedState((TextView) materialCalendarGridView.getChildAt(materialCalendarGridView.getAdapter().a(iG) - materialCalendarGridView.getFirstVisiblePosition()), j, iG);
        }
    }

    public int a(int i) {
        return b() + (i - 1);
    }

    public int b() {
        return this.a.e(this.e.i());
    }

    @mkh
    public boolean c(long j) {
        Iterator<awb<Long, Long>> it = this.b.getSelectedRanges().iterator();
        while (it.hasNext()) {
            Long l = it.next().b;
            if (l != null && l.longValue() == j) {
                return true;
            }
        }
        return false;
    }

    public boolean d(int i) {
        return i % this.a.d == 0;
    }

    public boolean e(int i) {
        return (i + 1) % this.a.d == 0;
    }

    @mkh
    public boolean f(long j) {
        Iterator<awb<Long, Long>> it = this.b.getSelectedRanges().iterator();
        while (it.hasNext()) {
            Long l = it.next().a;
            if (l != null && l.longValue() == j) {
                return true;
            }
        }
        return false;
    }

    public int g() {
        return (b() + this.a.e) - 1;
    }

    @Override // android.widget.Adapter
    public int getCount() {
        return C;
    }

    @Override // android.widget.Adapter
    public long getItemId(int i) {
        return i / this.a.d;
    }

    public int h(int i) {
        return (i - b()) + 1;
    }

    @Override // android.widget.BaseAdapter, android.widget.Adapter
    public boolean hasStableIds() {
        return true;
    }

    public boolean i(int i) {
        return i >= b() && i <= g();
    }

    public void updateSelectedStates(MaterialCalendarGridView materialCalendarGridView) {
        Iterator<Long> it = this.c.iterator();
        while (it.hasNext()) {
            updateSelectedStateForDate(materialCalendarGridView, it.next().longValue());
        }
        DateSelector<?> dateSelector = this.b;
        if (dateSelector != null) {
            Iterator<Long> it2 = dateSelector.getSelectedDays().iterator();
            while (it2.hasNext()) {
                updateSelectedStateForDate(materialCalendarGridView, it2.next().longValue());
            }
            this.c = this.b.getSelectedDays();
        }
    }

    @Override // android.widget.Adapter
    @l1b
    public Long getItem(int i) {
        if (i < b() || i > g()) {
            return null;
        }
        return Long.valueOf(this.a.f(h(i)));
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0054  */
    @Override // android.widget.Adapter
    @kya
    public TextView getView(int i, @l1b View view, @kya ViewGroup viewGroup) {
        int i2;
        initializeStyles(viewGroup.getContext());
        TextView textView = (TextView) view;
        if (view == null) {
            textView = (TextView) LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.mtrl_calendar_day, viewGroup, false);
        }
        int iB = i - b();
        if (iB >= 0) {
            Month month = this.a;
            if (iB >= month.e) {
                textView.setVisibility(8);
                textView.setEnabled(false);
                i2 = -1;
            } else {
                i2 = iB + 1;
                textView.setTag(month);
                textView.setText(String.format(textView.getResources().getConfiguration().locale, TimeModel.F, Integer.valueOf(i2)));
                textView.setVisibility(0);
                textView.setEnabled(true);
            }
        } else {
            textView.setVisibility(8);
            textView.setEnabled(false);
            i2 = -1;
        }
        Long item = getItem(i);
        if (item == null) {
            return textView;
        }
        updateSelectedState(textView, item.longValue(), i2);
        return textView;
    }
}
