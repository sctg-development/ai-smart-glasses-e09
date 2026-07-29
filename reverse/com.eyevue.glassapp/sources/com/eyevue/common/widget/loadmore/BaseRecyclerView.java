package com.eyevue.common.widget.loadmore;

import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.ViewConfiguration;
import androidx.recyclerview.widget.RecyclerView;
import defpackage.dja;
import defpackage.egh;
import defpackage.l1b;

/* JADX INFO: loaded from: classes4.dex */
public class BaseRecyclerView extends RecyclerView {
    public static final int e = -1;
    public int a;
    public int b;
    public int c;
    public int d;

    public BaseRecyclerView(Context context) {
        this(context, null);
    }

    @Override // androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent e2) {
        int actionMasked = dja.getActionMasked(e2);
        int actionIndex = dja.getActionIndex(e2);
        if (actionMasked == 0) {
            this.a = dja.getPointerId(e2, 0);
            this.b = (int) (e2.getX() + 0.5f);
            this.c = (int) (e2.getY() + 0.5f);
            return super.onInterceptTouchEvent(e2);
        }
        if (actionMasked != 2) {
            if (actionMasked != 5) {
                return super.onInterceptTouchEvent(e2);
            }
            this.a = dja.getPointerId(e2, actionIndex);
            this.b = (int) (dja.getX(e2, actionIndex) + 0.5f);
            this.c = (int) (dja.getY(e2, actionIndex) + 0.5f);
            return super.onInterceptTouchEvent(e2);
        }
        int iFindPointerIndex = dja.findPointerIndex(e2, this.a);
        if (iFindPointerIndex < 0) {
            return false;
        }
        int x = (int) (dja.getX(e2, iFindPointerIndex) + 0.5f);
        int y = (int) (dja.getY(e2, iFindPointerIndex) + 0.5f);
        if (getScrollState() == 1) {
            return super.onInterceptTouchEvent(e2);
        }
        int i = x - this.b;
        int i2 = y - this.c;
        boolean zCanScrollHorizontally = getLayoutManager().canScrollHorizontally();
        boolean zCanScrollVertically = getLayoutManager().canScrollVertically();
        boolean z = zCanScrollHorizontally && Math.abs(i) > this.d && (Math.abs(i) >= Math.abs(i2) || zCanScrollVertically);
        if (zCanScrollVertically && Math.abs(i2) > this.d && (Math.abs(i2) >= Math.abs(i) || zCanScrollHorizontally)) {
            z = true;
        }
        return z && super.onInterceptTouchEvent(e2);
    }

    @Override // androidx.recyclerview.widget.RecyclerView
    public void setScrollingTouchSlop(int slopConstant) {
        super.setScrollingTouchSlop(slopConstant);
        ViewConfiguration viewConfiguration = ViewConfiguration.get(getContext());
        if (slopConstant == 0) {
            this.d = viewConfiguration.getScaledTouchSlop();
        } else {
            if (slopConstant != 1) {
                return;
            }
            this.d = egh.getScaledPagingTouchSlop(viewConfiguration);
        }
    }

    public BaseRecyclerView(Context context, @l1b AttributeSet attrs) {
        this(context, attrs, 0);
    }

    public BaseRecyclerView(Context context, @l1b AttributeSet attrs, int defStyle) {
        super(context, attrs, defStyle);
        this.a = -1;
        this.d = ViewConfiguration.get(getContext()).getScaledTouchSlop();
    }
}
