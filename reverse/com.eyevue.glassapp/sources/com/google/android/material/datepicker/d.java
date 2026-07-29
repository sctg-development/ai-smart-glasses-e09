package com.google.android.material.datepicker;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.R;
import com.google.android.material.timepicker.TimeModel;
import defpackage.kya;
import defpackage.rl1;
import defpackage.s7h;
import defpackage.vl1;
import defpackage.zh3;
import java.util.Calendar;
import java.util.Iterator;
import java.util.Locale;

/* JADX INFO: loaded from: classes4.dex */
public class d extends RecyclerView.Adapter<b> {
    public final MaterialCalendar<?> a;

    public class a implements View.OnClickListener {
        public final /* synthetic */ int a;

        public a(int i) {
            this.a = i;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            d.this.a.o(d.this.a.j().g(Month.b(this.a, d.this.a.l().b)));
            d.this.a.p(MaterialCalendar.l.DAY);
        }
    }

    public static class b extends RecyclerView.ViewHolder {
        public final TextView a;

        public b(TextView textView) {
            super(textView);
            this.a = textView;
        }
    }

    public d(MaterialCalendar<?> materialCalendar) {
        this.a = materialCalendar;
    }

    @kya
    private View.OnClickListener createYearClickListener(int i) {
        return new a(i);
    }

    public int b(int i) {
        return i - this.a.j().l().c;
    }

    public int c(int i) {
        return this.a.j().l().c + i;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.a.j().m();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(@kya b bVar, int i) {
        int iC = c(i);
        bVar.a.setText(String.format(Locale.getDefault(), TimeModel.F, Integer.valueOf(iC)));
        TextView textView = bVar.a;
        textView.setContentDescription(zh3.k(textView.getContext(), iC));
        vl1 vl1VarK = this.a.k();
        Calendar calendarO = s7h.o();
        rl1 rl1Var = calendarO.get(1) == iC ? vl1VarK.f : vl1VarK.d;
        Iterator<Long> it = this.a.getDateSelector().getSelectedDays().iterator();
        while (it.hasNext()) {
            calendarO.setTimeInMillis(it.next().longValue());
            if (calendarO.get(1) == iC) {
                rl1Var = vl1VarK.e;
            }
        }
        rl1Var.f(bVar.a);
        bVar.a.setOnClickListener(createYearClickListener(iC));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    @kya
    public b onCreateViewHolder(@kya ViewGroup viewGroup, int i) {
        return new b((TextView) LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.mtrl_calendar_year, viewGroup, false));
    }
}
