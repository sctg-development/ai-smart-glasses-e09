package com.haibin.calendarview;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.TypedArray;
import android.os.Bundle;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.animation.LinearInterpolator;
import android.widget.AbsListView;
import android.widget.LinearLayout;
import androidx.recyclerview.widget.RecyclerView;
import defpackage.l1b;
import defpackage.nrf;
import defpackage.ql1;
import defpackage.wl1;

/* JADX INFO: loaded from: classes5.dex */
public class CalendarLayout extends LinearLayout {
    public static final int o1 = 1;
    public static final int p1 = -1;
    public static final int q1 = 0;
    public static final int r1 = 1;
    public static final int s1 = 2;
    public static final int t1 = 0;
    public static final int u1 = 1;
    public static final int v1 = 0;
    public static final int w1 = 2;
    public YearViewPager C;
    public ViewGroup F;
    public int H;
    public int L;
    public int M;
    public int N;
    public float Q;
    public int a;
    public int b;
    public boolean c;
    public WeekBar d;
    public MonthViewPager e;
    public CalendarView f;
    public float g1;
    public float h1;
    public boolean i1;
    public int j1;
    public VelocityTracker k1;
    public int l1;
    public WeekViewPager m;
    public int m1;
    public com.haibin.calendarview.b n1;

    public class a extends AnimatorListenerAdapter {
        public a() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            super.onAnimationEnd(animator);
        }
    }

    public class b implements Runnable {
        public b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            CalendarLayout.this.expand(0);
        }
    }

    public class c implements Runnable {
        public c() {
        }

        @Override // java.lang.Runnable
        public void run() {
            CalendarLayout.this.shrink(0);
        }
    }

    public class d implements ValueAnimator.AnimatorUpdateListener {
        public d() {
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            float fFloatValue = (((Float) valueAnimator.getAnimatedValue()).floatValue() * 1.0f) / CalendarLayout.this.M;
            CalendarLayout calendarLayout = CalendarLayout.this;
            calendarLayout.e.setTranslationY(calendarLayout.N * fFloatValue);
            CalendarLayout.this.i1 = true;
        }
    }

    public class e extends AnimatorListenerAdapter {
        public e() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            super.onAnimationEnd(animator);
            CalendarLayout.this.i1 = false;
            if (CalendarLayout.this.H == 2) {
                CalendarLayout.this.requestLayout();
            }
            CalendarLayout.this.hideWeek(true);
            if (CalendarLayout.this.n1.w0 != null && CalendarLayout.this.c) {
                CalendarLayout.this.n1.w0.onViewChange(true);
            }
            CalendarLayout.this.c = false;
        }
    }

    public class f implements ValueAnimator.AnimatorUpdateListener {
        public f() {
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            float fFloatValue = (((Float) valueAnimator.getAnimatedValue()).floatValue() * 1.0f) / CalendarLayout.this.M;
            CalendarLayout calendarLayout = CalendarLayout.this;
            calendarLayout.e.setTranslationY(calendarLayout.N * fFloatValue);
            CalendarLayout.this.i1 = true;
        }
    }

    public class g extends AnimatorListenerAdapter {
        public g() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            super.onAnimationEnd(animator);
            CalendarLayout.this.i1 = false;
            CalendarLayout.this.showWeek();
            CalendarLayout.this.c = true;
        }
    }

    public class h implements Runnable {

        public class a implements ValueAnimator.AnimatorUpdateListener {
            public a() {
            }

            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public void onAnimationUpdate(ValueAnimator valueAnimator) {
                float fFloatValue = (((Float) valueAnimator.getAnimatedValue()).floatValue() * 1.0f) / CalendarLayout.this.M;
                CalendarLayout calendarLayout = CalendarLayout.this;
                calendarLayout.e.setTranslationY(calendarLayout.N * fFloatValue);
                CalendarLayout.this.i1 = true;
            }
        }

        public class b extends AnimatorListenerAdapter {
            public b() {
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                super.onAnimationEnd(animator);
                CalendarLayout.this.i1 = false;
                CalendarLayout.this.c = true;
                CalendarLayout.this.showWeek();
                if (CalendarLayout.this.n1 == null || CalendarLayout.this.n1.w0 == null) {
                    return;
                }
                CalendarLayout.this.n1.w0.onViewChange(false);
            }
        }

        public h() {
        }

        @Override // java.lang.Runnable
        public void run() {
            ViewGroup viewGroup = CalendarLayout.this.F;
            ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(viewGroup, "translationY", viewGroup.getTranslationY(), -CalendarLayout.this.M);
            objectAnimatorOfFloat.setDuration(0L);
            objectAnimatorOfFloat.addUpdateListener(new a());
            objectAnimatorOfFloat.addListener(new b());
            objectAnimatorOfFloat.start();
        }
    }

    public class i implements Runnable {
        public i() {
        }

        @Override // java.lang.Runnable
        public void run() {
            CalendarLayout.this.n1.w0.onViewChange(true);
        }
    }

    public class j extends AnimatorListenerAdapter {
        public j() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            super.onAnimationEnd(animator);
            CalendarLayout.this.F.setVisibility(4);
            CalendarLayout.this.F.clearAnimation();
        }
    }

    public interface k {
        boolean isScrollToTop();
    }

    public CalendarLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.N = 0;
        this.i1 = false;
        setOrientation(1);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R.styleable.CalendarLayout);
        this.j1 = typedArrayObtainStyledAttributes.getResourceId(R.styleable.CalendarLayout_calendar_content_view_id, 0);
        this.b = typedArrayObtainStyledAttributes.getInt(R.styleable.CalendarLayout_default_status, 0);
        this.L = typedArrayObtainStyledAttributes.getInt(R.styleable.CalendarLayout_calendar_show_mode, 0);
        this.H = typedArrayObtainStyledAttributes.getInt(R.styleable.CalendarLayout_gesture_mode, 0);
        typedArrayObtainStyledAttributes.recycle();
        this.k1 = VelocityTracker.obtain();
        ViewConfiguration viewConfiguration = ViewConfiguration.get(context);
        viewConfiguration.getScaledTouchSlop();
        this.l1 = viewConfiguration.getScaledMaximumFlingVelocity();
    }

    private int getCalendarViewHeight() {
        int iP;
        int iF;
        if (this.e.getVisibility() == 0) {
            iP = this.n1.P();
            iF = this.e.getHeight();
        } else {
            iP = this.n1.P();
            iF = this.n1.f();
        }
        return iP + iF;
    }

    private int getPointerIndex(MotionEvent motionEvent, int i2) {
        int iFindPointerIndex = motionEvent.findPointerIndex(i2);
        if (iFindPointerIndex == -1) {
            this.a = -1;
        }
        return iFindPointerIndex;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void hideWeek(boolean z) {
        if (z) {
            onShowMonthView();
        }
        this.m.setVisibility(8);
        this.e.setVisibility(0);
    }

    private void initCalendarPosition(ql1 ql1Var) {
        p((wl1.m(ql1Var, this.n1.S()) + ql1Var.getDay()) - 1);
    }

    private void onShowMonthView() {
        com.haibin.calendarview.b bVar;
        CalendarView.o oVar;
        if (this.e.getVisibility() == 0 || (bVar = this.n1) == null || (oVar = bVar.w0) == null || !this.c) {
            return;
        }
        oVar.onViewChange(true);
    }

    private void onShowWeekView() {
        com.haibin.calendarview.b bVar;
        CalendarView.o oVar;
        if (this.m.getVisibility() == 0 || (bVar = this.n1) == null || (oVar = bVar.w0) == null || this.c) {
            return;
        }
        oVar.onViewChange(false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void showWeek() {
        onShowWeekView();
        WeekViewPager weekViewPager = this.m;
        if (weekViewPager != null && weekViewPager.getAdapter() != null) {
            this.m.getAdapter().notifyDataSetChanged();
            this.m.setVisibility(0);
        }
        this.e.setVisibility(4);
    }

    private void translationViewPager() {
        this.e.setTranslationY(this.N * ((this.F.getTranslationY() * 1.0f) / this.M));
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        CalendarView calendarView;
        ViewGroup viewGroup;
        if (!this.i1 && this.H != 2) {
            if (this.C == null || (calendarView = this.f) == null || calendarView.getVisibility() == 8 || (viewGroup = this.F) == null || viewGroup.getVisibility() != 0) {
                return super.dispatchTouchEvent(motionEvent);
            }
            int i2 = this.L;
            if (i2 == 2 || i2 == 1) {
                return super.dispatchTouchEvent(motionEvent);
            }
            if (this.C.getVisibility() == 0 || this.n1.U) {
                return super.dispatchTouchEvent(motionEvent);
            }
            int action = motionEvent.getAction();
            float y = motionEvent.getY();
            if (action != 2 || y - this.g1 <= 0.0f || this.F.getTranslationY() != (-this.M) || !l()) {
                return super.dispatchTouchEvent(motionEvent);
            }
            requestDisallowInterceptTouchEvent(false);
            return super.dispatchTouchEvent(motionEvent);
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    public boolean expand() {
        return expand(240);
    }

    public void hideCalendarView() {
        CalendarView calendarView = this.f;
        if (calendarView == null) {
            return;
        }
        calendarView.setVisibility(8);
        if (!isExpand()) {
            expand(0);
        }
        requestLayout();
    }

    public final boolean isExpand() {
        return this.e.getVisibility() == 0;
    }

    @nrf({"NewApi"})
    public final void j() {
        ViewGroup viewGroup = this.F;
        if (viewGroup == null) {
            return;
        }
        viewGroup.animate().translationY(getHeight() - this.e.getHeight()).setDuration(220L).setInterpolator(new LinearInterpolator()).setListener(new j());
    }

    public final void k() {
        if ((this.b != 1 && this.L != 1) || this.L == 2) {
            if (this.n1.w0 == null) {
                return;
            }
            post(new i());
        } else if (this.F != null) {
            post(new h());
        } else {
            this.m.setVisibility(0);
            this.e.setVisibility(8);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public boolean l() {
        ViewGroup viewGroup = this.F;
        if (viewGroup instanceof k) {
            return ((k) viewGroup).isScrollToTop();
        }
        if (viewGroup instanceof RecyclerView) {
            return ((RecyclerView) viewGroup).computeVerticalScrollOffset() == 0;
        }
        if (!(viewGroup instanceof AbsListView)) {
            return viewGroup.getScrollY() == 0;
        }
        AbsListView absListView = (AbsListView) viewGroup;
        if (absListView.getFirstVisiblePosition() == 0) {
            return absListView.getChildAt(0).getTop() == 0;
        }
        return false;
    }

    @nrf({"NewApi"})
    public final void m() {
        ViewGroup viewGroup = this.F;
        if (viewGroup == null) {
            return;
        }
        viewGroup.setTranslationY(getHeight() - this.e.getHeight());
        this.F.setVisibility(0);
        this.F.animate().translationY(0.0f).setDuration(180L).setInterpolator(new LinearInterpolator()).setListener(new a());
    }

    public final void n() {
        this.m1 = this.n1.f();
        if (this.F == null) {
            return;
        }
        com.haibin.calendarview.b bVar = this.n1;
        ql1 ql1Var = bVar.z0;
        q(wl1.u(ql1Var, bVar.S()));
        if (this.n1.B() == 0) {
            this.M = this.m1 * 5;
        } else {
            this.M = wl1.i(ql1Var.getYear(), ql1Var.getMonth(), this.m1, this.n1.S()) - this.m1;
        }
        translationViewPager();
        if (this.m.getVisibility() == 0) {
            this.F.setTranslationY(-this.M);
        }
    }

    public void o() {
        ViewGroup viewGroup;
        com.haibin.calendarview.b bVar = this.n1;
        ql1 ql1Var = bVar.z0;
        if (bVar.B() == 0) {
            this.M = this.m1 * 5;
        } else {
            this.M = wl1.i(ql1Var.getYear(), ql1Var.getMonth(), this.m1, this.n1.S()) - this.m1;
        }
        if (this.m.getVisibility() != 0 || (viewGroup = this.F) == null) {
            return;
        }
        viewGroup.setTranslationY(-this.M);
    }

    @Override // android.view.View
    public void onFinishInflate() {
        super.onFinishInflate();
        this.e = (MonthViewPager) findViewById(R.id.vp_month);
        this.m = (WeekViewPager) findViewById(R.id.vp_week);
        if (getChildCount() > 0) {
            this.f = (CalendarView) getChildAt(0);
        }
        this.F = (ViewGroup) findViewById(this.j1);
        this.C = (YearViewPager) findViewById(R.id.selectLayout);
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        CalendarView calendarView;
        ViewGroup viewGroup;
        if (this.i1) {
            return true;
        }
        if (this.H == 2) {
            return false;
        }
        if (this.C == null || (calendarView = this.f) == null || calendarView.getVisibility() == 8 || (viewGroup = this.F) == null || viewGroup.getVisibility() != 0) {
            return super.onInterceptTouchEvent(motionEvent);
        }
        int i2 = this.L;
        if (i2 == 2 || i2 == 1) {
            return false;
        }
        if (this.C.getVisibility() == 0 || this.n1.U) {
            return super.onInterceptTouchEvent(motionEvent);
        }
        int action = motionEvent.getAction();
        float y = motionEvent.getY();
        float x = motionEvent.getX();
        if (action == 0) {
            this.a = motionEvent.getPointerId(motionEvent.getActionIndex());
            this.Q = y;
            this.g1 = y;
            this.h1 = x;
        } else if (action == 2) {
            float f2 = y - this.g1;
            float f3 = x - this.h1;
            if (f2 < 0.0f && this.F.getTranslationY() == (-this.M)) {
                return false;
            }
            if (f2 > 0.0f && this.F.getTranslationY() == (-this.M) && y >= this.n1.f() + this.n1.P() && !l()) {
                return false;
            }
            if (f2 > 0.0f && this.F.getTranslationY() == 0.0f && y >= wl1.c(getContext(), 98.0f)) {
                return false;
            }
            if (Math.abs(f2) > Math.abs(f3) && ((f2 > 0.0f && this.F.getTranslationY() <= 0.0f) || (f2 < 0.0f && this.F.getTranslationY() >= (-this.M)))) {
                this.g1 = y;
                return true;
            }
        }
        return super.onInterceptTouchEvent(motionEvent);
    }

    @Override // android.widget.LinearLayout, android.view.View
    public void onMeasure(int i2, int i3) {
        if (this.F == null || this.f == null) {
            super.onMeasure(i2, i3);
            return;
        }
        int year = this.n1.z0.getYear();
        int month = this.n1.z0.getMonth();
        int iC = wl1.c(getContext(), 1.0f) + this.n1.P();
        int iJ = wl1.j(year, month, this.n1.f(), this.n1.S(), this.n1.B()) + iC;
        int size = View.MeasureSpec.getSize(i3);
        if (this.n1.n0()) {
            super.onMeasure(i2, i3);
            this.F.measure(i2, View.MeasureSpec.makeMeasureSpec((size - iC) - this.n1.f(), 1073741824));
            ViewGroup viewGroup = this.F;
            viewGroup.layout(viewGroup.getLeft(), this.F.getTop(), this.F.getRight(), this.F.getBottom());
            return;
        }
        if (iJ >= size && this.e.getHeight() > 0) {
            i3 = View.MeasureSpec.makeMeasureSpec(iJ + iC + this.n1.P(), 1073741824);
            size = iJ;
        } else if (iJ < size && this.e.getHeight() > 0) {
            i3 = View.MeasureSpec.makeMeasureSpec(size, 1073741824);
        }
        if (this.L == 2 || this.f.getVisibility() == 8) {
            iJ = this.f.getVisibility() == 8 ? 0 : this.f.getHeight();
        } else if (this.H != 2 || this.i1 || !isExpand()) {
            size -= iC;
            iJ = this.m1;
        }
        int i4 = size - iJ;
        super.onMeasure(i2, i3);
        this.F.measure(i2, View.MeasureSpec.makeMeasureSpec(i4, 1073741824));
        ViewGroup viewGroup2 = this.F;
        viewGroup2.layout(viewGroup2.getLeft(), this.F.getTop(), this.F.getRight(), this.F.getBottom());
    }

    @Override // android.view.View
    public void onRestoreInstanceState(Parcelable parcelable) {
        Bundle bundle = (Bundle) parcelable;
        Parcelable parcelable2 = bundle.getParcelable("super");
        if (bundle.getBoolean("isExpand")) {
            post(new b());
        } else {
            post(new c());
        }
        super.onRestoreInstanceState(parcelable2);
    }

    @Override // android.view.View
    @l1b
    public Parcelable onSaveInstanceState() {
        Bundle bundle = new Bundle();
        bundle.putParcelable("super", super.onSaveInstanceState());
        bundle.putBoolean("isExpand", isExpand());
        return bundle;
    }

    /* JADX WARN: Code duplicated, block: B:38:0x005f  */
    /* JADX WARN: Code duplicated, block: B:41:0x006b  */
    @Override // android.view.View
    @nrf({"ClickableViewAccessibility"})
    public boolean onTouchEvent(MotionEvent motionEvent) {
        int i2;
        com.haibin.calendarview.b bVar;
        CalendarView calendarView;
        CalendarView.o oVar;
        int pointerIndex;
        if (this.H == 2 || (i2 = this.L) == 2 || i2 == 1 || (bVar = this.n1) == null || bVar.U || this.F == null || (calendarView = this.f) == null || calendarView.getVisibility() == 8) {
            return false;
        }
        int action = motionEvent.getAction();
        float y = motionEvent.getY();
        this.k1.addMovement(motionEvent);
        if (action == 0) {
            this.a = motionEvent.getPointerId(motionEvent.getActionIndex());
            this.Q = y;
            this.g1 = y;
            return true;
        }
        if (action == 1) {
            VelocityTracker velocityTracker = this.k1;
            velocityTracker.computeCurrentVelocity(1000, this.l1);
            float yVelocity = velocityTracker.getYVelocity();
            if (this.F.getTranslationY() == 0.0f || this.F.getTranslationY() == this.M) {
                expand();
            } else {
                if (Math.abs(yVelocity) >= 800.0f) {
                    if (yVelocity < 0.0f) {
                        shrink();
                    } else {
                        expand();
                    }
                    return super.onTouchEvent(motionEvent);
                }
                if (motionEvent.getY() - this.Q > 0.0f) {
                    expand();
                } else {
                    shrink();
                }
            }
        } else if (action == 2) {
            getPointerIndex(motionEvent, this.a);
            if (this.a == -1) {
                this.g1 = y;
                this.a = 1;
            }
            float f2 = y - this.g1;
            if (f2 < 0.0f && this.F.getTranslationY() == (-this.M)) {
                this.g1 = y;
                motionEvent.setAction(0);
                dispatchTouchEvent(motionEvent);
                this.m.setVisibility(0);
                this.e.setVisibility(4);
                if (!this.c && (oVar = this.n1.w0) != null) {
                    oVar.onViewChange(false);
                }
                this.c = true;
                return false;
            }
            hideWeek(false);
            if (f2 > 0.0f && this.F.getTranslationY() + f2 >= 0.0f) {
                this.F.setTranslationY(0.0f);
                translationViewPager();
                this.g1 = y;
                return super.onTouchEvent(motionEvent);
            }
            if (f2 < 0.0f) {
                float translationY = this.F.getTranslationY() + f2;
                int i3 = this.M;
                if (translationY <= (-i3)) {
                    this.F.setTranslationY(-i3);
                    translationViewPager();
                    this.g1 = y;
                    return super.onTouchEvent(motionEvent);
                }
            }
            ViewGroup viewGroup = this.F;
            viewGroup.setTranslationY(viewGroup.getTranslationY() + f2);
            translationViewPager();
            this.g1 = y;
        } else if (action == 3) {
            pointerIndex = getPointerIndex(motionEvent, this.a);
            if (this.a != -1) {
                this.g1 = motionEvent.getY(pointerIndex);
            }
        } else if (action == 5) {
            int pointerId = motionEvent.getPointerId(motionEvent.getActionIndex());
            this.a = pointerId;
            if (pointerId == 0) {
                this.g1 = motionEvent.getY(pointerId);
            }
        } else if (action == 6) {
            pointerIndex = getPointerIndex(motionEvent, this.a);
            if (this.a != -1) {
                this.g1 = motionEvent.getY(pointerIndex);
            }
        }
        return super.onTouchEvent(motionEvent);
    }

    public final void p(int i2) {
        this.N = (((i2 + 7) / 7) - 1) * this.m1;
    }

    public final void q(int i2) {
        this.N = (i2 - 1) * this.m1;
    }

    public void setModeBothMonthWeekView() {
        this.L = 0;
        requestLayout();
    }

    public void setModeOnlyMonthView() {
        this.L = 2;
        requestLayout();
    }

    public void setModeOnlyWeekView() {
        this.L = 1;
        requestLayout();
    }

    public final void setup(com.haibin.calendarview.b bVar) {
        this.n1 = bVar;
        this.m1 = bVar.f();
        initCalendarPosition(bVar.y0.isAvailable() ? bVar.y0 : bVar.e());
        o();
    }

    public void showCalendarView() {
        this.f.setVisibility(0);
        requestLayout();
    }

    public boolean shrink() {
        return shrink(240);
    }

    public boolean expand(int i2) {
        if (this.i1 || this.L == 1 || this.F == null) {
            return false;
        }
        if (this.e.getVisibility() != 0) {
            this.m.setVisibility(8);
            onShowMonthView();
            this.c = false;
            this.e.setVisibility(0);
        }
        ViewGroup viewGroup = this.F;
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(viewGroup, "translationY", viewGroup.getTranslationY(), 0.0f);
        objectAnimatorOfFloat.setDuration(i2);
        objectAnimatorOfFloat.addUpdateListener(new d());
        objectAnimatorOfFloat.addListener(new e());
        objectAnimatorOfFloat.start();
        return true;
    }

    public boolean shrink(int i2) {
        ViewGroup viewGroup;
        if (this.H == 2) {
            requestLayout();
        }
        if (this.i1 || (viewGroup = this.F) == null) {
            return false;
        }
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(viewGroup, "translationY", viewGroup.getTranslationY(), -this.M);
        objectAnimatorOfFloat.setDuration(i2);
        objectAnimatorOfFloat.addUpdateListener(new f());
        objectAnimatorOfFloat.addListener(new g());
        objectAnimatorOfFloat.start();
        return true;
    }
}
