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
public final class MonthViewPager extends ViewPager {
    public WeekViewPager C;
    public WeekBar F;
    public boolean H;
    public boolean a;
    public int b;
    public com.haibin.calendarview.b c;
    public int d;
    public int e;
    public int f;
    public CalendarLayout m;

    public class a implements ViewPager.j {
        public a() {
        }

        @Override // androidx.viewpager.widget.ViewPager.j
        public void onPageScrollStateChanged(int i) {
        }

        @Override // androidx.viewpager.widget.ViewPager.j
        public void onPageScrolled(int i, float f, int i2) {
            float f2;
            int i3;
            if (MonthViewPager.this.c.B() == 0) {
                return;
            }
            if (i < MonthViewPager.this.getCurrentItem()) {
                f2 = MonthViewPager.this.e * (1.0f - f);
                i3 = MonthViewPager.this.f;
            } else {
                f2 = MonthViewPager.this.f * (1.0f - f);
                i3 = MonthViewPager.this.d;
            }
            int i4 = (int) (f2 + (i3 * f));
            ViewGroup.LayoutParams layoutParams = MonthViewPager.this.getLayoutParams();
            layoutParams.height = i4;
            MonthViewPager.this.setLayoutParams(layoutParams);
        }

        @Override // androidx.viewpager.widget.ViewPager.j
        public void onPageSelected(int i) {
            CalendarLayout calendarLayout;
            ql1 ql1VarE = wl1.e(i, MonthViewPager.this.c);
            if (MonthViewPager.this.getVisibility() == 0) {
                if (!MonthViewPager.this.c.U && MonthViewPager.this.c.z0 != null && ql1VarE.getYear() != MonthViewPager.this.c.z0.getYear() && MonthViewPager.this.c.t0 != null) {
                    MonthViewPager.this.c.t0.onYearChange(ql1VarE.getYear());
                }
                MonthViewPager.this.c.z0 = ql1VarE;
            }
            if (MonthViewPager.this.c.u0 != null) {
                MonthViewPager.this.c.u0.onMonthChange(ql1VarE.getYear(), ql1VarE.getMonth());
            }
            if (MonthViewPager.this.C.getVisibility() == 0) {
                MonthViewPager.this.updateMonthViewHeight(ql1VarE.getYear(), ql1VarE.getMonth());
                return;
            }
            if (MonthViewPager.this.c.J() == 0) {
                if (ql1VarE.isCurrentMonth()) {
                    MonthViewPager.this.c.y0 = wl1.p(ql1VarE, MonthViewPager.this.c);
                } else {
                    MonthViewPager.this.c.y0 = ql1VarE;
                }
                MonthViewPager.this.c.z0 = MonthViewPager.this.c.y0;
            } else if (MonthViewPager.this.c.C0 != null && MonthViewPager.this.c.C0.isSameMonth(MonthViewPager.this.c.z0)) {
                MonthViewPager.this.c.z0 = MonthViewPager.this.c.C0;
            } else if (ql1VarE.isSameMonth(MonthViewPager.this.c.y0)) {
                MonthViewPager.this.c.z0 = MonthViewPager.this.c.y0;
            }
            MonthViewPager.this.c.O0();
            if (!MonthViewPager.this.H && MonthViewPager.this.c.J() == 0) {
                MonthViewPager monthViewPager = MonthViewPager.this;
                monthViewPager.F.b(monthViewPager.c.y0, MonthViewPager.this.c.S(), false);
                if (MonthViewPager.this.c.o0 != null) {
                    MonthViewPager.this.c.o0.onCalendarSelect(MonthViewPager.this.c.y0, false);
                }
            }
            BaseMonthView baseMonthView = (BaseMonthView) MonthViewPager.this.findViewWithTag(Integer.valueOf(i));
            if (baseMonthView != null) {
                int iM = baseMonthView.m(MonthViewPager.this.c.z0);
                if (MonthViewPager.this.c.J() == 0) {
                    baseMonthView.n1 = iM;
                }
                if (iM >= 0 && (calendarLayout = MonthViewPager.this.m) != null) {
                    calendarLayout.p(iM);
                }
                baseMonthView.invalidate();
            }
            MonthViewPager monthViewPager2 = MonthViewPager.this;
            monthViewPager2.C.r(monthViewPager2.c.z0, false);
            MonthViewPager.this.updateMonthViewHeight(ql1VarE.getYear(), ql1VarE.getMonth());
            MonthViewPager.this.H = false;
        }
    }

    public final class b extends lub {
        private b() {
        }

        @Override // defpackage.lub
        public void destroyItem(@kya ViewGroup viewGroup, int i, @kya Object obj) {
            BaseView baseView = (BaseView) obj;
            baseView.f();
            viewGroup.removeView(baseView);
        }

        @Override // defpackage.lub
        public int getCount() {
            return MonthViewPager.this.b;
        }

        @Override // defpackage.lub
        public int getItemPosition(@kya Object obj) {
            if (MonthViewPager.this.a) {
                return -2;
            }
            return super.getItemPosition(obj);
        }

        @Override // defpackage.lub
        @kya
        public Object instantiateItem(@kya ViewGroup viewGroup, int i) {
            int iZ = (((MonthViewPager.this.c.z() + i) - 1) / 12) + MonthViewPager.this.c.x();
            int iZ2 = (((MonthViewPager.this.c.z() + i) - 1) % 12) + 1;
            try {
                BaseMonthView baseMonthView = (BaseMonthView) MonthViewPager.this.c.A().getConstructor(Context.class).newInstance(MonthViewPager.this.getContext());
                MonthViewPager monthViewPager = MonthViewPager.this;
                baseMonthView.p1 = monthViewPager;
                baseMonthView.Q = monthViewPager.m;
                baseMonthView.setup(monthViewPager.c);
                baseMonthView.setTag(Integer.valueOf(i));
                baseMonthView.n(iZ, iZ2);
                baseMonthView.setSelectedCalendar(MonthViewPager.this.c.y0);
                viewGroup.addView(baseMonthView);
                return baseMonthView;
            } catch (Exception e) {
                e.printStackTrace();
                return new DefaultMonthView(MonthViewPager.this.getContext());
            }
        }

        @Override // defpackage.lub
        public boolean isViewFromObject(View view, @kya Object obj) {
            return view.equals(obj);
        }

        public /* synthetic */ b(MonthViewPager monthViewPager, a aVar) {
            this();
        }
    }

    public MonthViewPager(Context context) {
        this(context, null);
    }

    private void init() {
        this.b = (((this.c.s() - this.c.x()) * 12) - this.c.z()) + 1 + this.c.u();
        setAdapter(new b(this, null));
        addOnPageChangeListener(new a());
    }

    private void notifyAdapterDataSetChanged() {
        if (getAdapter() == null) {
            return;
        }
        getAdapter().notifyDataSetChanged();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void updateMonthViewHeight(int i, int i2) {
        if (this.c.B() == 0) {
            this.f = this.c.f() * 6;
            getLayoutParams().height = this.f;
            return;
        }
        if (this.m != null) {
            if (getVisibility() != 0) {
                ViewGroup.LayoutParams layoutParams = getLayoutParams();
                layoutParams.height = wl1.j(i, i2, this.c.f(), this.c.S(), this.c.B());
                setLayoutParams(layoutParams);
            }
            this.m.o();
        }
        this.f = wl1.j(i, i2, this.c.f(), this.c.S(), this.c.B());
        if (i2 == 1) {
            this.e = wl1.j(i - 1, 12, this.c.f(), this.c.S(), this.c.B());
            this.d = wl1.j(i, 2, this.c.f(), this.c.S(), this.c.B());
            return;
        }
        this.e = wl1.j(i, i2 - 1, this.c.f(), this.c.S(), this.c.B());
        if (i2 == 12) {
            this.d = wl1.j(i + 1, 1, this.c.f(), this.c.S(), this.c.B());
        } else {
            this.d = wl1.j(i, i2 + 1, this.c.f(), this.c.S(), this.c.B());
        }
    }

    public List<ql1> getCurrentMonthCalendars() {
        BaseMonthView baseMonthView = (BaseMonthView) findViewWithTag(Integer.valueOf(getCurrentItem()));
        if (baseMonthView == null) {
            return null;
        }
        return baseMonthView.g1;
    }

    public final void j() {
        for (int i = 0; i < getChildCount(); i++) {
            BaseMonthView baseMonthView = (BaseMonthView) getChildAt(i);
            baseMonthView.n1 = -1;
            baseMonthView.invalidate();
        }
    }

    public final void k() {
        for (int i = 0; i < getChildCount(); i++) {
            ((BaseMonthView) getChildAt(i)).invalidate();
        }
    }

    public final void l() {
        for (int i = 0; i < getChildCount(); i++) {
            BaseMonthView baseMonthView = (BaseMonthView) getChildAt(i);
            baseMonthView.n1 = -1;
            baseMonthView.invalidate();
        }
    }

    public void m() {
        this.b = (((this.c.s() - this.c.x()) * 12) - this.c.z()) + 1 + this.c.u();
        notifyAdapterDataSetChanged();
    }

    public void n(int i, int i2, int i3, boolean z, boolean z2) {
        this.H = true;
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
        int year = (((ql1Var.getYear() - this.c.x()) * 12) + ql1Var.getMonth()) - this.c.z();
        if (getCurrentItem() == year) {
            this.H = false;
        }
        setCurrentItem(year, z);
        BaseMonthView baseMonthView = (BaseMonthView) findViewWithTag(Integer.valueOf(year));
        if (baseMonthView != null) {
            baseMonthView.setSelectedCalendar(this.c.z0);
            baseMonthView.invalidate();
            CalendarLayout calendarLayout = this.m;
            if (calendarLayout != null) {
                calendarLayout.p(baseMonthView.m(this.c.z0));
            }
        }
        if (this.m != null) {
            this.m.q(wl1.u(ql1Var, this.c.S()));
        }
        CalendarView.l lVar = this.c.o0;
        if (lVar != null && z2) {
            lVar.onCalendarSelect(ql1Var, false);
        }
        CalendarView.m mVar = this.c.s0;
        if (mVar != null) {
            mVar.onMonthDateSelected(ql1Var, false);
        }
        v();
    }

    public void o(boolean z) {
        this.H = true;
        int year = (((this.c.j().getYear() - this.c.x()) * 12) + this.c.j().getMonth()) - this.c.z();
        if (getCurrentItem() == year) {
            this.H = false;
        }
        setCurrentItem(year, z);
        BaseMonthView baseMonthView = (BaseMonthView) findViewWithTag(Integer.valueOf(year));
        if (baseMonthView != null) {
            baseMonthView.setSelectedCalendar(this.c.j());
            baseMonthView.invalidate();
            CalendarLayout calendarLayout = this.m;
            if (calendarLayout != null) {
                calendarLayout.p(baseMonthView.m(this.c.j()));
            }
        }
        if (this.c.o0 == null || getVisibility() != 0) {
            return;
        }
        com.haibin.calendarview.b bVar = this.c;
        bVar.o0.onCalendarSelect(bVar.y0, false);
    }

    @Override // androidx.viewpager.widget.ViewPager, android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        return this.c.o0() && super.onInterceptTouchEvent(motionEvent);
    }

    @Override // androidx.viewpager.widget.ViewPager, android.view.View
    @nrf({"ClickableViewAccessibility"})
    public boolean onTouchEvent(MotionEvent motionEvent) {
        return this.c.o0() && super.onTouchEvent(motionEvent);
    }

    public void p() {
        for (int i = 0; i < getChildCount(); i++) {
            ((BaseMonthView) getChildAt(i)).j();
        }
    }

    public void q() {
        CalendarLayout calendarLayout;
        BaseMonthView baseMonthView = (BaseMonthView) findViewWithTag(Integer.valueOf(getCurrentItem()));
        if (baseMonthView != null) {
            int iM = baseMonthView.m(this.c.y0);
            baseMonthView.n1 = iM;
            if (iM >= 0 && (calendarLayout = this.m) != null) {
                calendarLayout.p(iM);
            }
            baseMonthView.invalidate();
        }
    }

    public final void r() {
        for (int i = 0; i < getChildCount(); i++) {
            BaseMonthView baseMonthView = (BaseMonthView) getChildAt(i);
            baseMonthView.k();
            baseMonthView.requestLayout();
        }
        int year = this.c.z0.getYear();
        int month = this.c.z0.getMonth();
        this.f = wl1.j(year, month, this.c.f(), this.c.S(), this.c.B());
        if (month == 1) {
            this.e = wl1.j(year - 1, 12, this.c.f(), this.c.S(), this.c.B());
            this.d = wl1.j(year, 2, this.c.f(), this.c.S(), this.c.B());
        } else {
            this.e = wl1.j(year, month - 1, this.c.f(), this.c.S(), this.c.B());
            if (month == 12) {
                this.d = wl1.j(year + 1, 1, this.c.f(), this.c.S(), this.c.B());
            } else {
                this.d = wl1.j(year, month + 1, this.c.f(), this.c.S(), this.c.B());
            }
        }
        ViewGroup.LayoutParams layoutParams = getLayoutParams();
        layoutParams.height = this.f;
        setLayoutParams(layoutParams);
    }

    public void s() {
        this.a = true;
        notifyAdapterDataSetChanged();
        this.a = false;
    }

    @Override // androidx.viewpager.widget.ViewPager
    public void setCurrentItem(int i) {
        setCurrentItem(i, true);
    }

    public void setup(com.haibin.calendarview.b bVar) {
        this.c = bVar;
        updateMonthViewHeight(bVar.j().getYear(), this.c.j().getMonth());
        ViewGroup.LayoutParams layoutParams = getLayoutParams();
        layoutParams.height = this.f;
        setLayoutParams(layoutParams);
        init();
    }

    public final void t() {
        this.a = true;
        m();
        this.a = false;
        if (getVisibility() != 0) {
            return;
        }
        this.H = false;
        ql1 ql1Var = this.c.y0;
        int year = (((ql1Var.getYear() - this.c.x()) * 12) + ql1Var.getMonth()) - this.c.z();
        setCurrentItem(year, false);
        BaseMonthView baseMonthView = (BaseMonthView) findViewWithTag(Integer.valueOf(year));
        if (baseMonthView != null) {
            baseMonthView.setSelectedCalendar(this.c.z0);
            baseMonthView.invalidate();
            CalendarLayout calendarLayout = this.m;
            if (calendarLayout != null) {
                calendarLayout.p(baseMonthView.m(this.c.z0));
            }
        }
        if (this.m != null) {
            this.m.q(wl1.u(ql1Var, this.c.S()));
        }
        CalendarView.m mVar = this.c.s0;
        if (mVar != null) {
            mVar.onMonthDateSelected(ql1Var, false);
        }
        CalendarView.l lVar = this.c.o0;
        if (lVar != null) {
            lVar.onCalendarSelect(ql1Var, false);
        }
        v();
    }

    public void u() {
        for (int i = 0; i < getChildCount(); i++) {
            ((BaseMonthView) getChildAt(i)).i();
        }
    }

    public void v() {
        for (int i = 0; i < getChildCount(); i++) {
            BaseMonthView baseMonthView = (BaseMonthView) getChildAt(i);
            baseMonthView.setSelectedCalendar(this.c.y0);
            baseMonthView.invalidate();
        }
    }

    public void w() {
        for (int i = 0; i < getChildCount(); i++) {
            BaseMonthView baseMonthView = (BaseMonthView) getChildAt(i);
            baseMonthView.p();
            baseMonthView.requestLayout();
        }
        if (this.c.B() == 0) {
            int iF = this.c.f() * 6;
            this.f = iF;
            this.d = iF;
            this.e = iF;
        } else {
            updateMonthViewHeight(this.c.y0.getYear(), this.c.y0.getMonth());
        }
        ViewGroup.LayoutParams layoutParams = getLayoutParams();
        layoutParams.height = this.f;
        setLayoutParams(layoutParams);
        CalendarLayout calendarLayout = this.m;
        if (calendarLayout != null) {
            calendarLayout.o();
        }
    }

    public final void x() {
        for (int i = 0; i < getChildCount(); i++) {
            BaseMonthView baseMonthView = (BaseMonthView) getChildAt(i);
            baseMonthView.l();
            baseMonthView.invalidate();
        }
    }

    public void y() {
        for (int i = 0; i < getChildCount(); i++) {
            BaseMonthView baseMonthView = (BaseMonthView) getChildAt(i);
            baseMonthView.q();
            baseMonthView.requestLayout();
        }
        updateMonthViewHeight(this.c.y0.getYear(), this.c.y0.getMonth());
        ViewGroup.LayoutParams layoutParams = getLayoutParams();
        layoutParams.height = this.f;
        setLayoutParams(layoutParams);
        if (this.m != null) {
            com.haibin.calendarview.b bVar = this.c;
            this.m.q(wl1.u(bVar.y0, bVar.S()));
        }
        v();
    }

    public MonthViewPager(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.H = false;
    }

    @Override // androidx.viewpager.widget.ViewPager
    public void setCurrentItem(int i, boolean z) {
        if (Math.abs(getCurrentItem() - i) > 1) {
            super.setCurrentItem(i, false);
        } else {
            super.setCurrentItem(i, z);
        }
    }
}
