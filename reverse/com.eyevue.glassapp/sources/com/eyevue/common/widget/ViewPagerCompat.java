package com.eyevue.common.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import androidx.viewpager.widget.ViewPager;

/* JADX INFO: loaded from: classes4.dex */
public class ViewPagerCompat extends ViewPager {
    public boolean a;
    public boolean b;

    public ViewPagerCompat(Context context) {
        super(context);
        this.a = false;
        this.b = false;
    }

    @Override // androidx.viewpager.widget.ViewPager
    public boolean arrowScroll(int direction) {
        if (this.b) {
            return false;
        }
        if (direction == 17 || direction == 66) {
            return super.arrowScroll(direction);
        }
        return false;
    }

    @Override // androidx.viewpager.widget.ViewPager, android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent event) {
        if (this.b) {
            return false;
        }
        return super.onInterceptTouchEvent(event);
    }

    @Override // androidx.viewpager.widget.ViewPager, android.view.View
    public boolean onTouchEvent(MotionEvent event) {
        try {
            return super.onTouchEvent(event);
        } catch (Exception unused) {
            return false;
        }
    }

    @Override // androidx.viewpager.widget.ViewPager
    public void setCurrentItem(int item, boolean smoothScroll) {
        super.setCurrentItem(item, this.a);
    }

    public void setScroll(boolean scroll) {
        this.a = scroll;
    }

    public void setViewTouchMode(boolean b) {
        if (b && !isFakeDragging()) {
            beginFakeDrag();
        } else if (!b && isFakeDragging()) {
            endFakeDrag();
        }
        this.b = b;
    }

    @Override // androidx.viewpager.widget.ViewPager
    public void setCurrentItem(int item) {
        super.setCurrentItem(item, this.a);
    }

    public ViewPagerCompat(Context context, AttributeSet attrs) {
        super(context, attrs);
        this.a = false;
        this.b = false;
    }
}
