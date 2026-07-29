package com.haibin.calendarview;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.content.Context;
import android.os.Bundle;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.LinearInterpolator;
import android.widget.FrameLayout;
import androidx.viewpager.widget.ViewPager;
import defpackage.kya;
import defpackage.l1b;
import defpackage.ql1;
import defpackage.wl1;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes5.dex */
public class CalendarView extends FrameLayout {
    public final com.haibin.calendarview.b a;
    public MonthViewPager b;
    public WeekViewPager c;
    public View d;
    public YearViewPager e;
    public WeekBar f;
    public CalendarLayout m;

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
            if (CalendarView.this.c.getVisibility() == 0 || CalendarView.this.a.t0 == null) {
                return;
            }
            CalendarView.this.a.t0.onYearChange(i + CalendarView.this.a.x());
        }
    }

    public class b implements m {
        public b() {
        }

        @Override // com.haibin.calendarview.CalendarView.m
        public void onMonthDateSelected(ql1 ql1Var, boolean z) {
            if (ql1Var.getYear() == CalendarView.this.a.j().getYear() && ql1Var.getMonth() == CalendarView.this.a.j().getMonth() && CalendarView.this.b.getCurrentItem() != CalendarView.this.a.l0) {
                return;
            }
            CalendarView.this.a.z0 = ql1Var;
            if (CalendarView.this.a.J() == 0 || z) {
                CalendarView.this.a.y0 = ql1Var;
            }
            CalendarView.this.c.r(CalendarView.this.a.z0, false);
            CalendarView.this.b.v();
            if (CalendarView.this.f != null) {
                if (CalendarView.this.a.J() == 0 || z) {
                    CalendarView.this.f.b(ql1Var, CalendarView.this.a.S(), z);
                }
            }
        }

        @Override // com.haibin.calendarview.CalendarView.m
        public void onWeekDateSelected(ql1 ql1Var, boolean z) {
            CalendarView.this.a.z0 = ql1Var;
            if (CalendarView.this.a.J() == 0 || z || CalendarView.this.a.z0.equals(CalendarView.this.a.y0)) {
                CalendarView.this.a.y0 = ql1Var;
            }
            int year = (((ql1Var.getYear() - CalendarView.this.a.x()) * 12) + CalendarView.this.a.z0.getMonth()) - CalendarView.this.a.z();
            CalendarView.this.c.t();
            CalendarView.this.b.setCurrentItem(year, false);
            CalendarView.this.b.v();
            if (CalendarView.this.f != null) {
                if (CalendarView.this.a.J() == 0 || z || CalendarView.this.a.z0.equals(CalendarView.this.a.y0)) {
                    CalendarView.this.f.b(ql1Var, CalendarView.this.a.S(), z);
                }
            }
        }
    }

    public class c implements YearRecyclerView.b {
        public c() {
        }

        @Override // com.haibin.calendarview.YearRecyclerView.b
        public void onMonthSelected(int i, int i2) {
            CalendarView.this.closeSelectLayout((((i - CalendarView.this.a.x()) * 12) + i2) - CalendarView.this.a.z());
            CalendarView.this.a.U = false;
        }
    }

    public class d extends AnimatorListenerAdapter {
        public final /* synthetic */ int a;

        public d(int i) {
            this.a = i;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            super.onAnimationEnd(animator);
            CalendarView.this.f.setVisibility(8);
            CalendarView.this.e.setVisibility(0);
            CalendarView.this.e.f(this.a, false);
            CalendarLayout calendarLayout = CalendarView.this.m;
            if (calendarLayout == null || calendarLayout.F == null) {
                return;
            }
            calendarLayout.expand();
        }
    }

    public class e extends AnimatorListenerAdapter {
        public e() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            super.onAnimationEnd(animator);
            if (CalendarView.this.a.x0 != null) {
                CalendarView.this.a.x0.onYearViewChange(false);
            }
        }
    }

    public class f extends AnimatorListenerAdapter {
        public f() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            super.onAnimationEnd(animator);
            CalendarView.this.f.setVisibility(0);
        }
    }

    public class g extends AnimatorListenerAdapter {
        public g() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            super.onAnimationEnd(animator);
            if (CalendarView.this.a.x0 != null) {
                CalendarView.this.a.x0.onYearViewChange(true);
            }
            CalendarView calendarView = CalendarView.this;
            CalendarLayout calendarLayout = calendarView.m;
            if (calendarLayout != null) {
                calendarLayout.m();
                if (CalendarView.this.m.isExpand()) {
                    CalendarView.this.b.setVisibility(0);
                } else {
                    CalendarView.this.c.setVisibility(0);
                    CalendarView.this.m.shrink();
                }
            } else {
                calendarView.b.setVisibility(0);
            }
            CalendarView.this.b.clearAnimation();
        }
    }

    public interface h {
        boolean onCalendarIntercept(ql1 ql1Var);

        void onCalendarInterceptClick(ql1 ql1Var, boolean z);
    }

    public interface i {
        void onCalendarLongClick(ql1 ql1Var);

        void onCalendarLongClickOutOfRange(ql1 ql1Var);
    }

    public interface j {
        void onCalendarMultiSelect(ql1 ql1Var, int i, int i2);

        void onCalendarMultiSelectOutOfRange(ql1 ql1Var);

        void onMultiSelectOutOfSize(ql1 ql1Var, int i);
    }

    public interface k {
        void onCalendarRangeSelect(ql1 ql1Var, boolean z);

        void onCalendarSelectOutOfRange(ql1 ql1Var);

        void onSelectOutOfRange(ql1 ql1Var, boolean z);
    }

    public interface l {
        void onCalendarOutOfRange(ql1 ql1Var);

        void onCalendarSelect(ql1 ql1Var, boolean z);
    }

    public interface m {
        void onMonthDateSelected(ql1 ql1Var, boolean z);

        void onWeekDateSelected(ql1 ql1Var, boolean z);
    }

    public interface n {
        void onMonthChange(int i, int i2);
    }

    public interface o {
        void onViewChange(boolean z);
    }

    public interface p {
        void onWeekChange(List<ql1> list);
    }

    public interface q {
        void onYearChange(int i);
    }

    public interface r {
        void onYearViewChange(boolean z);
    }

    public CalendarView(@kya Context context) {
        this(context, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void closeSelectLayout(int i2) {
        this.e.setVisibility(8);
        this.f.setVisibility(0);
        if (i2 == this.b.getCurrentItem()) {
            com.haibin.calendarview.b bVar = this.a;
            if (bVar.o0 != null && bVar.J() != 1) {
                com.haibin.calendarview.b bVar2 = this.a;
                bVar2.o0.onCalendarSelect(bVar2.y0, false);
            }
        } else {
            this.b.setCurrentItem(i2, false);
        }
        this.f.animate().translationY(0.0f).setInterpolator(new LinearInterpolator()).setDuration(280L).setListener(new f());
        this.b.animate().scaleX(1.0f).scaleY(1.0f).setDuration(180L).setInterpolator(new LinearInterpolator()).setListener(new g());
    }

    private void init(Context context) {
        LayoutInflater.from(context).inflate(R.layout.cv_layout_calendar_view, (ViewGroup) this, true);
        FrameLayout frameLayout = (FrameLayout) findViewById(R.id.frameContent);
        WeekViewPager weekViewPager = (WeekViewPager) findViewById(R.id.vp_week);
        this.c = weekViewPager;
        weekViewPager.setup(this.a);
        try {
            this.f = (WeekBar) this.a.O().getConstructor(Context.class).newInstance(getContext());
        } catch (Exception e2) {
            e2.printStackTrace();
        }
        frameLayout.addView(this.f, 2);
        this.f.setup(this.a);
        this.f.c(this.a.S());
        View viewFindViewById = findViewById(R.id.line);
        this.d = viewFindViewById;
        viewFindViewById.setBackgroundColor(this.a.Q());
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.d.getLayoutParams();
        layoutParams.setMargins(this.a.R(), this.a.P(), this.a.R(), 0);
        this.d.setLayoutParams(layoutParams);
        MonthViewPager monthViewPager = (MonthViewPager) findViewById(R.id.vp_month);
        this.b = monthViewPager;
        monthViewPager.C = this.c;
        monthViewPager.F = this.f;
        FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) monthViewPager.getLayoutParams();
        layoutParams2.setMargins(0, this.a.P() + wl1.c(context, 1.0f), 0, 0);
        this.c.setLayoutParams(layoutParams2);
        YearViewPager yearViewPager = (YearViewPager) findViewById(R.id.selectLayout);
        this.e = yearViewPager;
        yearViewPager.setBackgroundColor(this.a.W());
        this.e.addOnPageChangeListener(new a());
        this.a.s0 = new b();
        if (this.a.J() != 0) {
            this.a.y0 = new ql1();
        } else if (g(this.a.j())) {
            com.haibin.calendarview.b bVar = this.a;
            bVar.y0 = bVar.e();
        } else {
            com.haibin.calendarview.b bVar2 = this.a;
            bVar2.y0 = bVar2.v();
        }
        com.haibin.calendarview.b bVar3 = this.a;
        ql1 ql1Var = bVar3.y0;
        bVar3.z0 = ql1Var;
        this.f.b(ql1Var, bVar3.S(), false);
        this.b.setup(this.a);
        this.b.setCurrentItem(this.a.l0);
        this.e.setOnMonthSelectedListener(new c());
        this.e.setup(this.a);
        this.c.r(this.a.e(), false);
    }

    private void setShowMode(int i2) {
        if ((i2 == 0 || i2 == 1 || i2 == 2) && this.a.B() != i2) {
            this.a.x0(i2);
            this.c.s();
            this.b.w();
            this.c.i();
        }
    }

    private void setWeekStart(int i2) {
        if ((i2 == 1 || i2 == 2 || i2 == 7) && i2 != this.a.S()) {
            this.a.H0(i2);
            this.f.c(i2);
            this.f.b(this.a.y0, i2, false);
            this.c.v();
            this.b.y();
            this.e.j();
        }
    }

    private void showSelectLayout(int i2) {
        CalendarLayout calendarLayout = this.m;
        if (calendarLayout != null && calendarLayout.F != null && !calendarLayout.isExpand()) {
            this.m.expand();
        }
        this.c.setVisibility(8);
        this.a.U = true;
        CalendarLayout calendarLayout2 = this.m;
        if (calendarLayout2 != null) {
            calendarLayout2.j();
        }
        this.f.animate().translationY(-this.f.getHeight()).setInterpolator(new LinearInterpolator()).setDuration(260L).setListener(new d(i2));
        this.b.animate().scaleX(0.0f).scaleY(0.0f).setDuration(260L).setInterpolator(new LinearInterpolator()).setListener(new e());
    }

    public final void addSchemeDate(ql1 ql1Var) {
        if (ql1Var == null || !ql1Var.isAvailable()) {
            return;
        }
        com.haibin.calendarview.b bVar = this.a;
        if (bVar.m0 == null) {
            bVar.m0 = new HashMap();
        }
        this.a.m0.remove(ql1Var.toString());
        this.a.m0.put(ql1Var.toString(), ql1Var);
        this.a.O0();
        this.e.g();
        this.b.u();
        this.c.p();
    }

    public final void clearMultiSelect() {
        this.a.A0.clear();
        this.b.j();
        this.c.f();
    }

    public final void clearSchemeDate() {
        com.haibin.calendarview.b bVar = this.a;
        bVar.m0 = null;
        bVar.d();
        this.e.g();
        this.b.u();
        this.c.p();
    }

    public final void clearSelectRange() {
        this.a.c();
        this.b.k();
        this.c.g();
    }

    public final void clearSingleSelect() {
        this.a.y0 = new ql1();
        this.b.l();
        this.c.h();
    }

    public void closeYearSelectLayout() {
        if (this.e.getVisibility() == 8) {
            return;
        }
        closeSelectLayout((((this.a.y0.getYear() - this.a.x()) * 12) + this.a.y0.getMonth()) - this.a.z());
        this.a.U = false;
    }

    public final boolean g(ql1 ql1Var) {
        com.haibin.calendarview.b bVar = this.a;
        return bVar != null && wl1.z(ql1Var, bVar);
    }

    public int getCurDay() {
        return this.a.j().getDay();
    }

    public int getCurMonth() {
        return this.a.j().getMonth();
    }

    public int getCurYear() {
        return this.a.j().getYear();
    }

    public List<ql1> getCurrentMonthCalendars() {
        return this.b.getCurrentMonthCalendars();
    }

    public List<ql1> getCurrentWeekCalendars() {
        return this.c.getCurrentWeekCalendars();
    }

    public final int getMaxMultiSelectSize() {
        return this.a.p();
    }

    public ql1 getMaxRangeCalendar() {
        return this.a.q();
    }

    public final int getMaxSelectRange() {
        return this.a.r();
    }

    public ql1 getMinRangeCalendar() {
        return this.a.v();
    }

    public final int getMinSelectRange() {
        return this.a.w();
    }

    public MonthViewPager getMonthViewPager() {
        return this.b;
    }

    public final List<ql1> getMultiSelectCalendars() {
        ArrayList arrayList = new ArrayList();
        if (this.a.A0.size() == 0) {
            return arrayList;
        }
        arrayList.addAll(this.a.A0.values());
        Collections.sort(arrayList);
        return arrayList;
    }

    public final List<ql1> getSelectCalendarRange() {
        return this.a.I();
    }

    public ql1 getSelectedCalendar() {
        return this.a.y0;
    }

    public WeekViewPager getWeekViewPager() {
        return this.c;
    }

    public final boolean h(ql1 ql1Var) {
        h hVar = this.a.n0;
        return hVar != null && hVar.onCalendarIntercept(ql1Var);
    }

    public boolean isSingleSelectMode() {
        return this.a.J() == 1;
    }

    public boolean isYearSelectLayoutVisible() {
        return this.e.getVisibility() == 0;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (getParent() == null || !(getParent() instanceof CalendarLayout)) {
            return;
        }
        CalendarLayout calendarLayout = (CalendarLayout) getParent();
        this.m = calendarLayout;
        this.b.m = calendarLayout;
        this.c.d = calendarLayout;
        calendarLayout.d = this.f;
        calendarLayout.setup(this.a);
        this.m.k();
    }

    @Override // android.widget.FrameLayout, android.view.View
    public void onMeasure(int i2, int i3) {
        int size = View.MeasureSpec.getSize(i3);
        com.haibin.calendarview.b bVar = this.a;
        if (bVar == null || !bVar.n0()) {
            super.onMeasure(i2, i3);
        } else {
            setCalendarItemHeight((size - this.a.P()) / 6);
            super.onMeasure(i2, i3);
        }
    }

    @Override // android.view.View
    public void onRestoreInstanceState(Parcelable parcelable) {
        Bundle bundle = (Bundle) parcelable;
        Parcelable parcelable2 = bundle.getParcelable("super");
        this.a.y0 = (ql1) bundle.getSerializable("selected_calendar");
        this.a.z0 = (ql1) bundle.getSerializable("index_calendar");
        com.haibin.calendarview.b bVar = this.a;
        l lVar = bVar.o0;
        if (lVar != null) {
            lVar.onCalendarSelect(bVar.y0, false);
        }
        ql1 ql1Var = this.a.z0;
        if (ql1Var != null) {
            scrollToCalendar(ql1Var.getYear(), this.a.z0.getMonth(), this.a.z0.getDay());
        }
        update();
        super.onRestoreInstanceState(parcelable2);
    }

    @Override // android.view.View
    @l1b
    public Parcelable onSaveInstanceState() {
        if (this.a == null) {
            return super.onSaveInstanceState();
        }
        Bundle bundle = new Bundle();
        bundle.putParcelable("super", super.onSaveInstanceState());
        bundle.putSerializable("selected_calendar", this.a.y0);
        bundle.putSerializable("index_calendar", this.a.z0);
        return bundle;
    }

    public final void putMultiSelect(ql1... ql1VarArr) {
        if (ql1VarArr == null || ql1VarArr.length == 0) {
            return;
        }
        for (ql1 ql1Var : ql1VarArr) {
            if (ql1Var != null && !this.a.A0.containsKey(ql1Var.toString())) {
                this.a.A0.put(ql1Var.toString(), ql1Var);
            }
        }
        update();
    }

    public final void removeMultiSelect(ql1... ql1VarArr) {
        if (ql1VarArr == null || ql1VarArr.length == 0) {
            return;
        }
        for (ql1 ql1Var : ql1VarArr) {
            if (ql1Var != null && this.a.A0.containsKey(ql1Var.toString())) {
                this.a.A0.remove(ql1Var.toString());
            }
        }
        update();
    }

    public final void removeSchemeDate(ql1 ql1Var) {
        Map<String, ql1> map;
        if (ql1Var == null || (map = this.a.m0) == null || map.size() == 0) {
            return;
        }
        this.a.m0.remove(ql1Var.toString());
        if (this.a.y0.equals(ql1Var)) {
            this.a.d();
        }
        this.e.g();
        this.b.u();
        this.c.p();
    }

    public void scrollToCalendar(int i2, int i3, int i4) {
        scrollToCalendar(i2, i3, i4, false, true);
    }

    public void scrollToCurrent() {
        scrollToCurrent(false);
    }

    public void scrollToNext() {
        scrollToNext(false);
    }

    public void scrollToPre() {
        scrollToPre(false);
    }

    public void scrollToSelectCalendar() {
        if (this.a.y0.isAvailable()) {
            scrollToCalendar(this.a.y0.getYear(), this.a.y0.getMonth(), this.a.y0.getDay(), false, true);
        }
    }

    public void scrollToYear(int i2) {
        scrollToYear(i2, false);
    }

    public void setAllMode() {
        setShowMode(0);
    }

    public void setBackground(int i2, int i3, int i4) {
        this.f.setBackgroundColor(i3);
        this.e.setBackgroundColor(i2);
        this.d.setBackgroundColor(i4);
    }

    public final void setCalendarItemHeight(int i2) {
        if (this.a.f() == i2) {
            return;
        }
        this.a.s0(i2);
        this.b.r();
        this.c.n();
        CalendarLayout calendarLayout = this.m;
        if (calendarLayout == null) {
            return;
        }
        calendarLayout.n();
    }

    public final void setDefaultMonthViewSelectDay() {
        this.a.t0(0);
    }

    public void setFixMode() {
        setShowMode(2);
    }

    public final void setLastMonthViewSelectDay() {
        this.a.t0(1);
    }

    public final void setLastMonthViewSelectDayIgnoreCurrent() {
        this.a.t0(2);
    }

    public final void setMaxMultiSelectSize(int i2) {
        this.a.u0(i2);
    }

    public final void setMonthView(Class<?> cls) {
        if (cls == null || this.a.A().equals(cls)) {
            return;
        }
        this.a.v0(cls);
        this.b.s();
    }

    public final void setMonthViewScrollable(boolean z) {
        this.a.w0(z);
    }

    public final void setOnCalendarInterceptListener(h hVar) {
        if (hVar == null) {
            this.a.n0 = null;
        }
        if (hVar == null || this.a.J() == 0) {
            return;
        }
        com.haibin.calendarview.b bVar = this.a;
        bVar.n0 = hVar;
        if (hVar.onCalendarIntercept(bVar.y0)) {
            this.a.y0 = new ql1();
        }
    }

    public void setOnCalendarLongClickListener(i iVar) {
        this.a.r0 = iVar;
    }

    public final void setOnCalendarMultiSelectListener(j jVar) {
        this.a.q0 = jVar;
    }

    public final void setOnCalendarRangeSelectListener(k kVar) {
        this.a.p0 = kVar;
    }

    public void setOnCalendarSelectListener(l lVar) {
        com.haibin.calendarview.b bVar = this.a;
        bVar.o0 = lVar;
        if (lVar != null && bVar.J() == 0 && g(this.a.y0)) {
            this.a.O0();
        }
    }

    public void setOnMonthChangeListener(n nVar) {
        this.a.u0 = nVar;
    }

    public void setOnViewChangeListener(o oVar) {
        this.a.w0 = oVar;
    }

    public void setOnWeekChangeListener(p pVar) {
        this.a.v0 = pVar;
    }

    public void setOnYearChangeListener(q qVar) {
        this.a.t0 = qVar;
    }

    public void setOnYearViewChangeListener(r rVar) {
        this.a.x0 = rVar;
    }

    public void setOnlyCurrentMode() {
        setShowMode(1);
    }

    public void setRange(int i2, int i3, int i4, int i5, int i6, int i7) {
        if (wl1.a(i2, i3, i4, i5, i6, i7) > 0) {
            return;
        }
        this.a.z0(i2, i3, i4, i5, i6, i7);
        this.c.i();
        this.e.e();
        this.b.m();
        if (!g(this.a.y0)) {
            com.haibin.calendarview.b bVar = this.a;
            bVar.y0 = bVar.v();
            this.a.O0();
            com.haibin.calendarview.b bVar2 = this.a;
            bVar2.z0 = bVar2.y0;
        }
        this.c.o();
        this.b.t();
        this.e.h();
    }

    public void setSchemeColor(int i2, int i3, int i4) {
        com.haibin.calendarview.b bVar = this.a;
        if (bVar == null || this.b == null || this.c == null) {
            return;
        }
        bVar.A0(i2, i3, i4);
        this.b.x();
        this.c.u();
    }

    public final void setSchemeDate(Map<String, ql1> map) {
        com.haibin.calendarview.b bVar = this.a;
        bVar.m0 = map;
        bVar.O0();
        this.e.g();
        this.b.u();
        this.c.p();
    }

    public final void setSelectCalendarRange(int i2, int i3, int i4, int i5, int i6, int i7) {
        if (this.a.J() != 2) {
            return;
        }
        ql1 ql1Var = new ql1();
        ql1Var.setYear(i2);
        ql1Var.setMonth(i3);
        ql1Var.setDay(i4);
        ql1 ql1Var2 = new ql1();
        ql1Var2.setYear(i5);
        ql1Var2.setMonth(i6);
        ql1Var2.setDay(i7);
        setSelectCalendarRange(ql1Var, ql1Var2);
    }

    public final void setSelectDefaultMode() {
        if (this.a.J() == 0) {
            return;
        }
        com.haibin.calendarview.b bVar = this.a;
        bVar.y0 = bVar.z0;
        bVar.C0(0);
        WeekBar weekBar = this.f;
        com.haibin.calendarview.b bVar2 = this.a;
        weekBar.b(bVar2.y0, bVar2.S(), false);
        this.b.q();
        this.c.m();
    }

    public final void setSelectEndCalendar(int i2, int i3, int i4) {
        if (this.a.J() == 2 && this.a.C0 != null) {
            ql1 ql1Var = new ql1();
            ql1Var.setYear(i2);
            ql1Var.setMonth(i3);
            ql1Var.setDay(i4);
            setSelectEndCalendar(ql1Var);
        }
    }

    public void setSelectMultiMode() {
        if (this.a.J() == 3) {
            return;
        }
        this.a.C0(3);
        clearMultiSelect();
    }

    public final void setSelectRange(int i2, int i3) {
        if (i2 > i3) {
            return;
        }
        this.a.D0(i2, i3);
    }

    public void setSelectRangeMode() {
        if (this.a.J() == 2) {
            return;
        }
        this.a.C0(2);
        clearSelectRange();
    }

    public void setSelectSingleMode() {
        if (this.a.J() == 1) {
            return;
        }
        this.a.C0(1);
        this.c.q();
        this.b.v();
    }

    public final void setSelectStartCalendar(int i2, int i3, int i4) {
        if (this.a.J() != 2) {
            return;
        }
        ql1 ql1Var = new ql1();
        ql1Var.setYear(i2);
        ql1Var.setMonth(i3);
        ql1Var.setDay(i4);
        setSelectStartCalendar(ql1Var);
    }

    public void setSelectedColor(int i2, int i3, int i4) {
        com.haibin.calendarview.b bVar = this.a;
        if (bVar == null || this.b == null || this.c == null) {
            return;
        }
        bVar.B0(i2, i3, i4);
        this.b.x();
        this.c.u();
    }

    public void setTextColor(int i2, int i3, int i4, int i5, int i6) {
        com.haibin.calendarview.b bVar = this.a;
        if (bVar == null || this.b == null || this.c == null) {
            return;
        }
        bVar.E0(i2, i3, i4, i5, i6);
        this.b.x();
        this.c.u();
    }

    public void setThemeColor(int i2, int i3) {
        com.haibin.calendarview.b bVar = this.a;
        if (bVar == null || this.b == null || this.c == null) {
            return;
        }
        bVar.F0(i2, i3);
        this.b.x();
        this.c.u();
    }

    public void setWeeColor(int i2, int i3) {
        WeekBar weekBar = this.f;
        if (weekBar == null) {
            return;
        }
        weekBar.setBackgroundColor(i2);
        this.f.setTextColor(i3);
    }

    public final void setWeekBar(Class<?> cls) {
        if (cls == null || this.a.O().equals(cls)) {
            return;
        }
        this.a.G0(cls);
        FrameLayout frameLayout = (FrameLayout) findViewById(R.id.frameContent);
        frameLayout.removeView(this.f);
        try {
            this.f = (WeekBar) cls.getConstructor(Context.class).newInstance(getContext());
        } catch (Exception e2) {
            e2.printStackTrace();
        }
        frameLayout.addView(this.f, 2);
        this.f.setup(this.a);
        this.f.c(this.a.S());
        MonthViewPager monthViewPager = this.b;
        WeekBar weekBar = this.f;
        monthViewPager.F = weekBar;
        com.haibin.calendarview.b bVar = this.a;
        weekBar.b(bVar.y0, bVar.S(), false);
    }

    public void setWeekStarWithMon() {
        setWeekStart(2);
    }

    public void setWeekStarWithSat() {
        setWeekStart(7);
    }

    public void setWeekStarWithSun() {
        setWeekStart(1);
    }

    public final void setWeekView(Class<?> cls) {
        if (cls == null || this.a.O().equals(cls)) {
            return;
        }
        this.a.I0(cls);
        this.c.w();
    }

    public final void setWeekViewScrollable(boolean z) {
        this.a.J0(z);
    }

    public final void setYearViewScrollable(boolean z) {
        this.a.K0(z);
    }

    public void setYearViewTextColor(int i2, int i3, int i4) {
        com.haibin.calendarview.b bVar = this.a;
        if (bVar == null || this.e == null) {
            return;
        }
        bVar.L0(i2, i3, i4);
        this.e.i();
    }

    public void showYearSelectLayout(int i2) {
        showSelectLayout(i2);
    }

    public final void update() {
        this.f.c(this.a.S());
        this.e.g();
        this.b.u();
        this.c.p();
    }

    public final void updateCurrentDate() {
        if (this.a == null || this.b == null || this.c == null) {
            return;
        }
        if (getCurDay() == Calendar.getInstance().get(5)) {
            return;
        }
        this.a.N0();
        this.b.p();
        this.c.l();
    }

    public void updateWeekBar() {
        this.f.c(this.a.S());
    }

    public CalendarView(@kya Context context, @l1b AttributeSet attributeSet) {
        super(context, attributeSet);
        this.a = new com.haibin.calendarview.b(context, attributeSet);
        init(context);
    }

    public void scrollToCalendar(int i2, int i3, int i4, boolean z) {
        scrollToCalendar(i2, i3, i4, z, true);
    }

    public void scrollToCurrent(boolean z) {
        if (g(this.a.j())) {
            ql1 ql1VarE = this.a.e();
            h hVar = this.a.n0;
            if (hVar != null && hVar.onCalendarIntercept(ql1VarE)) {
                this.a.n0.onCalendarInterceptClick(ql1VarE, false);
                return;
            }
            com.haibin.calendarview.b bVar = this.a;
            bVar.y0 = bVar.e();
            com.haibin.calendarview.b bVar2 = this.a;
            bVar2.z0 = bVar2.y0;
            bVar2.O0();
            WeekBar weekBar = this.f;
            com.haibin.calendarview.b bVar3 = this.a;
            weekBar.b(bVar3.y0, bVar3.S(), false);
            if (this.b.getVisibility() == 0) {
                this.b.o(z);
                this.c.r(this.a.z0, false);
            } else {
                this.c.k(z);
            }
            this.e.f(this.a.j().getYear(), z);
        }
    }

    public void scrollToNext(boolean z) {
        if (isYearSelectLayoutVisible()) {
            YearViewPager yearViewPager = this.e;
            yearViewPager.setCurrentItem(yearViewPager.getCurrentItem() + 1, z);
        } else if (this.c.getVisibility() == 0) {
            WeekViewPager weekViewPager = this.c;
            weekViewPager.setCurrentItem(weekViewPager.getCurrentItem() + 1, z);
        } else {
            MonthViewPager monthViewPager = this.b;
            monthViewPager.setCurrentItem(monthViewPager.getCurrentItem() + 1, z);
        }
    }

    public void scrollToPre(boolean z) {
        if (isYearSelectLayoutVisible()) {
            YearViewPager yearViewPager = this.e;
            yearViewPager.setCurrentItem(yearViewPager.getCurrentItem() - 1, z);
        } else if (this.c.getVisibility() == 0) {
            WeekViewPager weekViewPager = this.c;
            weekViewPager.setCurrentItem(weekViewPager.getCurrentItem() - 1, z);
        } else {
            MonthViewPager monthViewPager = this.b;
            monthViewPager.setCurrentItem(monthViewPager.getCurrentItem() - 1, z);
        }
    }

    public void scrollToYear(int i2, boolean z) {
        if (this.e.getVisibility() != 0) {
            return;
        }
        this.e.f(i2, z);
    }

    public void setOnCalendarLongClickListener(i iVar, boolean z) {
        com.haibin.calendarview.b bVar = this.a;
        bVar.r0 = iVar;
        bVar.y0(z);
    }

    public void scrollToCalendar(int i2, int i3, int i4, boolean z, boolean z2) {
        ql1 ql1Var = new ql1();
        ql1Var.setYear(i2);
        ql1Var.setMonth(i3);
        ql1Var.setDay(i4);
        if (ql1Var.isAvailable() && g(ql1Var)) {
            h hVar = this.a.n0;
            if (hVar != null && hVar.onCalendarIntercept(ql1Var)) {
                this.a.n0.onCalendarInterceptClick(ql1Var, false);
            } else if (this.c.getVisibility() == 0) {
                this.c.j(i2, i3, i4, z, z2);
            } else {
                this.b.n(i2, i3, i4, z, z2);
            }
        }
    }

    public final void setSelectStartCalendar(ql1 ql1Var) {
        if (this.a.J() == 2 && ql1Var != null) {
            if (!g(ql1Var)) {
                k kVar = this.a.p0;
                if (kVar != null) {
                    kVar.onSelectOutOfRange(ql1Var, true);
                    return;
                }
                return;
            }
            if (h(ql1Var)) {
                h hVar = this.a.n0;
                if (hVar != null) {
                    hVar.onCalendarInterceptClick(ql1Var, false);
                    return;
                }
                return;
            }
            com.haibin.calendarview.b bVar = this.a;
            bVar.D0 = null;
            bVar.C0 = ql1Var;
            scrollToCalendar(ql1Var.getYear(), ql1Var.getMonth(), ql1Var.getDay());
        }
    }

    public final void setSelectEndCalendar(ql1 ql1Var) {
        ql1 ql1Var2;
        if (this.a.J() == 2 && (ql1Var2 = this.a.C0) != null) {
            setSelectCalendarRange(ql1Var2, ql1Var);
        }
    }

    public final void addSchemeDate(Map<String, ql1> map) {
        if (this.a == null || map == null || map.size() == 0) {
            return;
        }
        com.haibin.calendarview.b bVar = this.a;
        if (bVar.m0 == null) {
            bVar.m0 = new HashMap();
        }
        this.a.a(map);
        this.a.O0();
        this.e.g();
        this.b.u();
        this.c.p();
    }

    public final void setSelectCalendarRange(ql1 ql1Var, ql1 ql1Var2) {
        if (this.a.J() != 2 || ql1Var == null || ql1Var2 == null) {
            return;
        }
        if (h(ql1Var)) {
            h hVar = this.a.n0;
            if (hVar != null) {
                hVar.onCalendarInterceptClick(ql1Var, false);
                return;
            }
            return;
        }
        if (h(ql1Var2)) {
            h hVar2 = this.a.n0;
            if (hVar2 != null) {
                hVar2.onCalendarInterceptClick(ql1Var2, false);
                return;
            }
            return;
        }
        int iDiffer = ql1Var2.differ(ql1Var);
        if (iDiffer >= 0 && g(ql1Var) && g(ql1Var2)) {
            if (this.a.w() != -1 && this.a.w() > iDiffer + 1) {
                k kVar = this.a.p0;
                if (kVar != null) {
                    kVar.onSelectOutOfRange(ql1Var2, true);
                    return;
                }
                return;
            }
            if (this.a.r() != -1 && this.a.r() < iDiffer + 1) {
                k kVar2 = this.a.p0;
                if (kVar2 != null) {
                    kVar2.onSelectOutOfRange(ql1Var2, false);
                    return;
                }
                return;
            }
            if (this.a.w() == -1 && iDiffer == 0) {
                com.haibin.calendarview.b bVar = this.a;
                bVar.C0 = ql1Var;
                bVar.D0 = null;
                k kVar3 = bVar.p0;
                if (kVar3 != null) {
                    kVar3.onCalendarRangeSelect(ql1Var, false);
                }
                scrollToCalendar(ql1Var.getYear(), ql1Var.getMonth(), ql1Var.getDay());
                return;
            }
            com.haibin.calendarview.b bVar2 = this.a;
            bVar2.C0 = ql1Var;
            bVar2.D0 = ql1Var2;
            k kVar4 = bVar2.p0;
            if (kVar4 != null) {
                kVar4.onCalendarRangeSelect(ql1Var, false);
                this.a.p0.onCalendarRangeSelect(ql1Var2, true);
            }
            scrollToCalendar(ql1Var.getYear(), ql1Var.getMonth(), ql1Var.getDay());
        }
    }
}
