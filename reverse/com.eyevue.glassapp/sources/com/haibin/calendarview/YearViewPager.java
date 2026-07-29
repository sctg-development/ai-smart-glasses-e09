package com.haibin.calendarview;

import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import androidx.viewpager.widget.ViewPager;
import defpackage.kya;
import defpackage.lub;
import defpackage.nrf;

/* JADX INFO: loaded from: classes5.dex */
public final class YearViewPager extends ViewPager {
    public static final /* synthetic */ boolean e = false;
    public int a;
    public boolean b;
    public b c;
    public YearRecyclerView.b d;

    public class a extends lub {
        public a() {
        }

        @Override // defpackage.lub
        public void destroyItem(@kya ViewGroup viewGroup, int i, @kya Object obj) {
            viewGroup.removeView((View) obj);
        }

        @Override // defpackage.lub
        public int getCount() {
            return YearViewPager.this.a;
        }

        @Override // defpackage.lub
        public int getItemPosition(@kya Object obj) {
            if (YearViewPager.this.b) {
                return -2;
            }
            return super.getItemPosition(obj);
        }

        @Override // defpackage.lub
        @kya
        public Object instantiateItem(@kya ViewGroup viewGroup, int i) {
            YearRecyclerView yearRecyclerView = new YearRecyclerView(YearViewPager.this.getContext());
            viewGroup.addView(yearRecyclerView);
            yearRecyclerView.setup(YearViewPager.this.c);
            yearRecyclerView.setOnMonthSelectedListener(YearViewPager.this.d);
            yearRecyclerView.d(i + YearViewPager.this.c.x());
            return yearRecyclerView;
        }

        @Override // defpackage.lub
        public boolean isViewFromObject(@kya View view, @kya Object obj) {
            return view == obj;
        }
    }

    public YearViewPager(Context context) {
        this(context, null);
    }

    private static int getHeight(Context context, View view) {
        int height = ((WindowManager) context.getSystemService("window")).getDefaultDisplay().getHeight();
        int[] iArr = new int[2];
        view.getLocationInWindow(iArr);
        view.getLocationOnScreen(iArr);
        return height - iArr[1];
    }

    public void e() {
        this.a = (this.c.s() - this.c.x()) + 1;
        if (getAdapter() != null) {
            getAdapter().notifyDataSetChanged();
        }
    }

    public void f(int i, boolean z) {
        setCurrentItem(i - this.c.x(), z);
    }

    public final void g() {
        for (int i = 0; i < getChildCount(); i++) {
            ((YearRecyclerView) getChildAt(i)).e();
        }
    }

    public final void h() {
        this.b = true;
        e();
        this.b = false;
    }

    public final void i() {
        for (int i = 0; i < getChildCount(); i++) {
            ((YearRecyclerView) getChildAt(i)).f();
        }
    }

    public final void j() {
        for (int i = 0; i < getChildCount(); i++) {
            YearRecyclerView yearRecyclerView = (YearRecyclerView) getChildAt(i);
            yearRecyclerView.g();
            yearRecyclerView.e();
        }
    }

    @Override // androidx.viewpager.widget.ViewPager, android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        return this.c.r0() && super.onInterceptTouchEvent(motionEvent);
    }

    @Override // androidx.viewpager.widget.ViewPager, android.view.View
    public void onMeasure(int i, int i2) {
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(getHeight(getContext(), this), 1073741824));
    }

    @Override // androidx.viewpager.widget.ViewPager, android.view.View
    @nrf({"ClickableViewAccessibility"})
    public boolean onTouchEvent(MotionEvent motionEvent) {
        return this.c.r0() && super.onTouchEvent(motionEvent);
    }

    @Override // androidx.viewpager.widget.ViewPager
    public void setCurrentItem(int i) {
        setCurrentItem(i, false);
    }

    public final void setOnMonthSelectedListener(YearRecyclerView.b bVar) {
        this.d = bVar;
    }

    public void setup(b bVar) {
        this.c = bVar;
        this.a = (bVar.s() - this.c.x()) + 1;
        setAdapter(new a());
        setCurrentItem(this.c.j().getYear() - this.c.x());
    }

    public YearViewPager(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    @Override // androidx.viewpager.widget.ViewPager
    public void setCurrentItem(int i, boolean z) {
        if (Math.abs(getCurrentItem() - i) > 1) {
            super.setCurrentItem(i, false);
        } else {
            super.setCurrentItem(i, false);
        }
    }
}
