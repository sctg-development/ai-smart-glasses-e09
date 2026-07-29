package com.google.android.material.datepicker;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.LinearLayout;
import android.widget.ListAdapter;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.R;
import defpackage.kya;
import defpackage.l1b;
import defpackage.vfh;

/* JADX INFO: loaded from: classes4.dex */
public class c extends RecyclerView.Adapter<b> {

    @kya
    public final CalendarConstraints a;
    public final DateSelector<?> b;

    @l1b
    public final DayViewDecorator c;
    public final MaterialCalendar.m d;
    public final int e;

    public class a implements AdapterView.OnItemClickListener {
        public final /* synthetic */ MaterialCalendarGridView a;

        public a(MaterialCalendarGridView materialCalendarGridView) {
            this.a = materialCalendarGridView;
        }

        @Override // android.widget.AdapterView.OnItemClickListener
        public void onItemClick(AdapterView<?> adapterView, View view, int i, long j) {
            if (this.a.getAdapter().i(i)) {
                c.this.d.onDayClick(this.a.getAdapter().getItem(i).longValue());
            }
        }
    }

    public static class b extends RecyclerView.ViewHolder {
        public final TextView a;
        public final MaterialCalendarGridView b;

        public b(@kya LinearLayout linearLayout, boolean z) {
            super(linearLayout);
            TextView textView = (TextView) linearLayout.findViewById(R.id.month_title);
            this.a = textView;
            vfh.setAccessibilityHeading(textView, true);
            this.b = (MaterialCalendarGridView) linearLayout.findViewById(R.id.month_grid);
            if (z) {
                return;
            }
            textView.setVisibility(8);
        }
    }

    public c(@kya Context context, DateSelector<?> dateSelector, @kya CalendarConstraints calendarConstraints, @l1b DayViewDecorator dayViewDecorator, MaterialCalendar.m mVar) {
        Month monthL = calendarConstraints.l();
        Month monthH = calendarConstraints.h();
        Month monthK = calendarConstraints.k();
        if (monthL.compareTo(monthK) > 0) {
            throw new IllegalArgumentException("firstPage cannot be after currentPage");
        }
        if (monthK.compareTo(monthH) > 0) {
            throw new IllegalArgumentException("currentPage cannot be after lastPage");
        }
        this.e = (com.google.android.material.datepicker.b.m * MaterialCalendar.m(context)) + (MaterialDatePicker.h(context) ? MaterialCalendar.m(context) : 0);
        this.a = calendarConstraints;
        this.b = dateSelector;
        this.c = dayViewDecorator;
        this.d = mVar;
        setHasStableIds(true);
    }

    @kya
    public Month b(int i) {
        return this.a.l().j(i);
    }

    @kya
    public CharSequence c(int i) {
        return b(i).h();
    }

    public int d(@kya Month month) {
        return this.a.l().k(month);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.a.j();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public long getItemId(int i) {
        return this.a.l().j(i).i();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(@kya b bVar, int i) {
        Month monthJ = this.a.l().j(i);
        bVar.a.setText(monthJ.h());
        MaterialCalendarGridView materialCalendarGridView = (MaterialCalendarGridView) bVar.b.findViewById(R.id.month_grid);
        if (materialCalendarGridView.getAdapter() == null || !monthJ.equals(materialCalendarGridView.getAdapter().a)) {
            com.google.android.material.datepicker.b bVar2 = new com.google.android.material.datepicker.b(monthJ, this.b, this.a, this.c);
            materialCalendarGridView.setNumColumns(monthJ.d);
            materialCalendarGridView.setAdapter((ListAdapter) bVar2);
        } else {
            materialCalendarGridView.invalidate();
            materialCalendarGridView.getAdapter().updateSelectedStates(materialCalendarGridView);
        }
        materialCalendarGridView.setOnItemClickListener(new a(materialCalendarGridView));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    @kya
    public b onCreateViewHolder(@kya ViewGroup viewGroup, int i) {
        LinearLayout linearLayout = (LinearLayout) LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.mtrl_calendar_month_labeled, viewGroup, false);
        if (!MaterialDatePicker.h(viewGroup.getContext())) {
            return new b(linearLayout, false);
        }
        linearLayout.setLayoutParams(new RecyclerView.LayoutParams(-1, this.e));
        return new b(linearLayout, true);
    }
}
