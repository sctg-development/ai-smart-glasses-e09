package com.haibin.calendarview;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import defpackage.h0i;
import defpackage.kia;
import defpackage.l1b;
import defpackage.wl1;
import java.util.Calendar;

/* JADX INFO: loaded from: classes5.dex */
public final class YearRecyclerView extends RecyclerView {
    public com.haibin.calendarview.b a;
    public h0i b;
    public b c;

    public class a implements com.haibin.calendarview.a.c {
        public a() {
        }

        @Override // com.haibin.calendarview.a.c
        public void onItemClick(int i, long j) {
            kia item;
            if (YearRecyclerView.this.c == null || YearRecyclerView.this.a == null || (item = YearRecyclerView.this.b.getItem(i)) == null || !wl1.B(item.d(), item.c(), YearRecyclerView.this.a.x(), YearRecyclerView.this.a.z(), YearRecyclerView.this.a.s(), YearRecyclerView.this.a.u())) {
                return;
            }
            YearRecyclerView.this.c.onMonthSelected(item.d(), item.c());
            if (YearRecyclerView.this.a.x0 != null) {
                YearRecyclerView.this.a.x0.onYearViewChange(true);
            }
        }
    }

    public interface b {
        void onMonthSelected(int i, int i2);
    }

    public YearRecyclerView(Context context) {
        this(context, null);
    }

    public final void d(int i) {
        Calendar calendar = Calendar.getInstance();
        for (int i2 = 1; i2 <= 12; i2++) {
            calendar.set(i, i2 - 1, 1);
            int iG = wl1.g(i, i2);
            kia kiaVar = new kia();
            kiaVar.f(wl1.l(i, i2, this.a.S()));
            kiaVar.e(iG);
            kiaVar.g(i2);
            kiaVar.h(i);
            this.b.c(kiaVar);
        }
    }

    public void e() {
        if (getAdapter() == null) {
            return;
        }
        getAdapter().notifyDataSetChanged();
    }

    public final void f() {
        for (int i = 0; i < getChildCount(); i++) {
            YearView yearView = (YearView) getChildAt(i);
            yearView.i();
            yearView.invalidate();
        }
    }

    public final void g() {
        for (kia kiaVar : this.b.d()) {
            kiaVar.f(wl1.l(kiaVar.d(), kiaVar.c(), this.a.S()));
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView, android.view.View
    public void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        int size = View.MeasureSpec.getSize(i2);
        this.b.h(View.MeasureSpec.getSize(i) / 3, size / 4);
    }

    public final void setOnMonthSelectedListener(b bVar) {
        this.c = bVar;
    }

    public final void setup(com.haibin.calendarview.b bVar) {
        this.a = bVar;
        this.b.i(bVar);
    }

    public YearRecyclerView(Context context, @l1b AttributeSet attributeSet) {
        super(context, attributeSet);
        this.b = new h0i(context);
        setLayoutManager(new GridLayoutManager(context, 3));
        setAdapter(this.b);
        this.b.setOnItemClickListener(new a());
    }
}
