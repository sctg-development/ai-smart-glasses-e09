package com.haibin.calendarview;

import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import androidx.viewpager.widget.ViewPager;
import defpackage.kya;
import defpackage.lub;
import defpackage.nrf;
import defpackage.ql1;
import defpackage.wl1;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public final class WeekViewPager extends ViewPager {
    public boolean a;
    public int b;
    public com.haibin.calendarview.b c;
    public CalendarLayout d;
    public boolean e;

    public class a implements ViewPager.j {
        public a() {
        }

        @Override // androidx.viewpager.widget.ViewPager.j
        public void onPageScrollStateChanged(int i) {
        }

        @Override // androidx.viewpager.widget.ViewPager.j
        public void onPageScrolled(int i, float f, int i2) {
        }

        @Override // androidx.viewpager.widget.ViewPager.j
        public void onPageSelected(int i) {
            if (WeekViewPager.this.getVisibility() != 0) {
                WeekViewPager.this.e = false;
                return;
            }
            if (WeekViewPager.this.e) {
                WeekViewPager.this.e = false;
                return;
            }
            BaseWeekView baseWeekView = (BaseWeekView) WeekViewPager.this.findViewWithTag(Integer.valueOf(i));
            if (baseWeekView != null) {
                baseWeekView.p(WeekViewPager.this.c.J() != 0 ? WeekViewPager.this.c.z0 : WeekViewPager.this.c.y0, !WeekViewPager.this.e);
                if (WeekViewPager.this.c.v0 != null) {
                    WeekViewPager.this.c.v0.onWeekChange(WeekViewPager.this.getCurrentWeekCalendars());
                }
            }
            WeekViewPager.this.e = false;
        }
    }

    public class b extends lub {
        private b() {
        }

        @Override // defpackage.lub
        public void destroyItem(@kya ViewGroup viewGroup, int i, @kya Object obj) {
            BaseWeekView baseWeekView = (BaseWeekView) obj;
            baseWeekView.f();
            viewGroup.removeView(baseWeekView);
        }

        @Override // defpackage.lub
        public int getCount() {
            return WeekViewPager.this.b;
        }

        @Override // defpackage.lub
        public int getItemPosition(@kya Object obj) {
            if (WeekViewPager.this.a) {
                return -2;
            }
            return super.getItemPosition(obj);
        }

        @Override // defpackage.lub
        @kya
        public Object instantiateItem(@kya ViewGroup viewGroup, int i) {
            ql1 ql1VarF = wl1.f(WeekViewPager.this.c.x(), WeekViewPager.this.c.z(), WeekViewPager.this.c.y(), i + 1, WeekViewPager.this.c.S());
            try {
                BaseWeekView baseWeekView = (BaseWeekView) WeekViewPager.this.c.V().getConstructor(Context.class).newInstance(WeekViewPager.this.getContext());
                WeekViewPager weekViewPager = WeekViewPager.this;
                baseWeekView.Q = weekViewPager.d;
                baseWeekView.setup(weekViewPager.c);
                baseWeekView.setup(ql1VarF);
                baseWeekView.setTag(Integer.valueOf(i));
                baseWeekView.setSelectedCalendar(WeekViewPager.this.c.y0);
                viewGroup.addView(baseWeekView);
                return baseWeekView;
            } catch (Exception e) {
                e.printStackTrace();
                return new DefaultWeekView(WeekViewPager.this.getContext());
            }
        }

        @Override // defpackage.lub
        public boolean isViewFromObject(@kya View view, @kya Object obj) {
            return view.equals(obj);
        }

        public /* synthetic */ b(WeekViewPager weekViewPager, a aVar) {
            this();
        }
    }

    public WeekViewPager(Context context) {
        this(context, null);
    }

    private void init() {
        this.b = wl1.r(this.c.x(), this.c.z(), this.c.y(), this.c.s(), this.c.u(), this.c.t(), this.c.S());
        setAdapter(new b(this, null));
        addOnPageChangeListener(new a());
    }

    private void notifyAdapterDataSetChanged() {
        if (getAdapter() == null) {
            return;
        }
        getAdapter().notifyDataSetChanged();
    }

    public final void f() {
        for (int i = 0; i < getChildCount(); i++) {
            BaseWeekView baseWeekView = (BaseWeekView) getChildAt(i);
            baseWeekView.n1 = -1;
            baseWeekView.invalidate();
        }
    }

    public final void g() {
        for (int i = 0; i < getChildCount(); i++) {
            ((BaseWeekView) getChildAt(i)).invalidate();
        }
    }

    public List<ql1> getCurrentWeekCalendars() {
        com.haibin.calendarview.b bVar = this.c;
        List<ql1> listQ = wl1.q(bVar.z0, bVar);
        this.c.b(listQ);
        return listQ;
    }

    public final void h() {
        for (int i = 0; i < getChildCount(); i++) {
            BaseWeekView baseWeekView = (BaseWeekView) getChildAt(i);
            baseWeekView.n1 = -1;
            baseWeekView.invalidate();
        }
    }

    public void i() {
        this.b = wl1.r(this.c.x(), this.c.z(), this.c.y(), this.c.s(), this.c.u(), this.c.t(), this.c.S());
        notifyAdapterDataSetChanged();
    }

    public void j(int i, int i2, int i3, boolean z, boolean z2) {
        this.e = true;
        ql1 ql1Var = new ql1();
        ql1Var.setYear(i);
        ql1Var.setMonth(i2);
        ql1Var.setDay(i3);
        ql1Var.setCurrentDay(ql1Var.equals(this.c.j()));
        c.setupLunarCalendar(ql1Var);
        com.haibin.calendarview.b bVar = this.c;
        bVar.z0 = ql1Var;
        bVar.y0 = ql1Var;
        bVar.O0();
        r(ql1Var, z);
        CalendarView.m mVar = this.c.s0;
        if (mVar != null) {
            mVar.onWeekDateSelected(ql1Var, false);
        }
        CalendarView.l lVar = this.c.o0;
        if (lVar != null && z2) {
            lVar.onCalendarSelect(ql1Var, false);
        }
        this.d.q(wl1.u(ql1Var, this.c.S()));
    }

    public void k(boolean z) {
        this.e = true;
        int iT = wl1.t(this.c.j(), this.c.x(), this.c.z(), this.c.y(), this.c.S()) - 1;
        if (getCurrentItem() == iT) {
            this.e = false;
        }
        setCurrentItem(iT, z);
        BaseWeekView baseWeekView = (BaseWeekView) findViewWithTag(Integer.valueOf(iT));
        if (baseWeekView != null) {
            baseWeekView.p(this.c.j(), false);
            baseWeekView.setSelectedCalendar(this.c.j());
            baseWeekView.invalidate();
        }
        if (this.c.o0 != null && getVisibility() == 0) {
            com.haibin.calendarview.b bVar = this.c;
            bVar.o0.onCalendarSelect(bVar.y0, false);
        }
        if (getVisibility() == 0) {
            com.haibin.calendarview.b bVar2 = this.c;
            bVar2.s0.onWeekDateSelected(bVar2.j(), false);
        }
        this.d.q(wl1.u(this.c.j(), this.c.S()));
    }

    public void l() {
        for (int i = 0; i < getChildCount(); i++) {
            ((BaseWeekView) getChildAt(i)).j();
        }
    }

    public void m() {
        BaseWeekView baseWeekView = (BaseWeekView) findViewWithTag(Integer.valueOf(getCurrentItem()));
        if (baseWeekView != null) {
            baseWeekView.setSelectedCalendar(this.c.y0);
            baseWeekView.invalidate();
        }
    }

    public final void n() {
        for (int i = 0; i < getChildCount(); i++) {
            BaseWeekView baseWeekView = (BaseWeekView) getChildAt(i);
            baseWeekView.k();
            baseWeekView.requestLayout();
        }
    }

    public void o() {
        this.a = true;
        i();
        this.a = false;
        if (getVisibility() != 0) {
            return;
        }
        this.e = true;
        ql1 ql1Var = this.c.y0;
        r(ql1Var, false);
        CalendarView.m mVar = this.c.s0;
        if (mVar != null) {
            mVar.onWeekDateSelected(ql1Var, false);
        }
        CalendarView.l lVar = this.c.o0;
        if (lVar != null) {
            lVar.onCalendarSelect(ql1Var, false);
        }
        this.d.q(wl1.u(ql1Var, this.c.S()));
    }

    @Override // androidx.viewpager.widget.ViewPager, android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        return this.c.q0() && super.onInterceptTouchEvent(motionEvent);
    }

    @Override // androidx.viewpager.widget.ViewPager, android.view.View
    public void onMeasure(int i, int i2) {
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(this.c.f(), 1073741824));
    }

    @Override // androidx.viewpager.widget.ViewPager, android.view.View
    @nrf({"ClickableViewAccessibility"})
    public boolean onTouchEvent(MotionEvent motionEvent) {
        return this.c.q0() && super.onTouchEvent(motionEvent);
    }

    public void p() {
        for (int i = 0; i < getChildCount(); i++) {
            ((BaseWeekView) getChildAt(i)).i();
        }
    }

    public void q() {
        for (int i = 0; i < getChildCount(); i++) {
            BaseWeekView baseWeekView = (BaseWeekView) getChildAt(i);
            baseWeekView.setSelectedCalendar(this.c.y0);
            baseWeekView.invalidate();
        }
    }

    public void r(ql1 ql1Var, boolean z) {
        int iT = wl1.t(ql1Var, this.c.x(), this.c.z(), this.c.y(), this.c.S()) - 1;
        this.e = getCurrentItem() != iT;
        setCurrentItem(iT, z);
        BaseWeekView baseWeekView = (BaseWeekView) findViewWithTag(Integer.valueOf(iT));
        if (baseWeekView != null) {
            baseWeekView.setSelectedCalendar(ql1Var);
            baseWeekView.invalidate();
        }
    }

    public void s() {
        for (int i = 0; i < getChildCount(); i++) {
            ((BaseWeekView) getChildAt(i)).q();
        }
    }

    public void setup(com.haibin.calendarview.b bVar) {
        this.c = bVar;
        init();
    }

    public void t() {
        if (this.c.J() == 0) {
            return;
        }
        for (int i = 0; i < getChildCount(); i++) {
            ((BaseWeekView) getChildAt(i)).r();
        }
    }

    public final void u() {
        for (int i = 0; i < getChildCount(); i++) {
            BaseWeekView baseWeekView = (BaseWeekView) getChildAt(i);
            baseWeekView.l();
            baseWeekView.invalidate();
        }
    }

    public void v() {
        if (getAdapter() == null) {
            return;
        }
        int count = getAdapter().getCount();
        int iR = wl1.r(this.c.x(), this.c.z(), this.c.y(), this.c.s(), this.c.u(), this.c.t(), this.c.S());
        this.b = iR;
        if (count != iR) {
            this.a = true;
            getAdapter().notifyDataSetChanged();
        }
        for (int i = 0; i < getChildCount(); i++) {
            ((BaseWeekView) getChildAt(i)).s();
        }
        this.a = false;
        r(this.c.y0, false);
    }

    public void w() {
        this.a = true;
        notifyAdapterDataSetChanged();
        this.a = false;
    }

    public WeekViewPager(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.e = false;
    }
}
