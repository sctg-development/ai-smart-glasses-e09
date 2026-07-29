package com.yanzhenjie.recyclerview;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.FrameLayout;
import android.widget.OverScroller;
import android.widget.TextView;
import com.yanzhenjie.recyclerview.x.R;
import defpackage.oz2;
import defpackage.vfh;

/* JADX INFO: loaded from: classes6.dex */
public class SwipeMenuLayout extends FrameLayout implements oz2 {
    public static final int n1 = 200;
    public int C;
    public int F;
    public int H;
    public View L;
    public b M;
    public c N;
    public a Q;
    public int a;
    public int b;
    public int c;
    public float d;
    public int e;
    public int f;
    public boolean g1;
    public boolean h1;
    public boolean i1;
    public OverScroller j1;
    public VelocityTracker k1;
    public int l1;
    public int m;
    public int m1;

    public SwipeMenuLayout(Context context) {
        this(context, null);
    }

    private int getSwipeDuration(MotionEvent motionEvent, int i) {
        int x = (int) (motionEvent.getX() - getScrollX());
        int menuWidth = this.Q.getMenuWidth();
        int i2 = menuWidth / 2;
        float f = menuWidth;
        float f2 = i2;
        return Math.min(i > 0 ? Math.round(Math.abs((f2 + (a(Math.min(1.0f, (Math.abs(x) * 1.0f) / f)) * f2)) / i) * 1000.0f) * 4 : (int) (((Math.abs(x) / f) + 1.0f) * 100.0f), this.e);
    }

    private void judgeOpenClose(int i, int i2) {
        if (this.Q != null) {
            if (Math.abs(getScrollX()) < this.Q.getMenuView().getWidth() * this.d) {
                smoothCloseMenu();
                return;
            }
            if (Math.abs(i) > this.f || Math.abs(i2) > this.f) {
                if (isMenuOpenNotEqual()) {
                    smoothCloseMenu();
                    return;
                } else {
                    smoothOpenMenu();
                    return;
                }
            }
            if (isMenuOpen()) {
                smoothCloseMenu();
            } else {
                smoothOpenMenu();
            }
        }
    }

    public float a(float f) {
        return (float) Math.sin((float) (((double) (f - 0.5f)) * 0.4712389167638204d));
    }

    @Override // android.view.View
    public void computeScroll() {
        a aVar;
        if (!this.j1.computeScrollOffset() || (aVar = this.Q) == null) {
            return;
        }
        if (aVar instanceof c) {
            scrollTo(Math.abs(this.j1.getCurrX()), 0);
            invalidate();
        } else {
            scrollTo(-Math.abs(this.j1.getCurrX()), 0);
            invalidate();
        }
    }

    public float getOpenPercent() {
        return this.d;
    }

    public boolean hasLeftMenu() {
        b bVar = this.M;
        return bVar != null && bVar.canSwipe();
    }

    public boolean hasRightMenu() {
        c cVar = this.N;
        return cVar != null && cVar.canSwipe();
    }

    @Override // defpackage.oz2
    public boolean isCompleteOpen() {
        return isLeftCompleteOpen() || isRightMenuOpen();
    }

    @Override // defpackage.oz2
    public boolean isLeftCompleteOpen() {
        b bVar = this.M;
        return (bVar == null || bVar.isCompleteClose(getScrollX())) ? false : true;
    }

    @Override // defpackage.oz2
    public boolean isLeftMenuOpen() {
        b bVar = this.M;
        return bVar != null && bVar.isMenuOpen(getScrollX());
    }

    @Override // defpackage.oz2
    public boolean isLeftMenuOpenNotEqual() {
        b bVar = this.M;
        return bVar != null && bVar.isMenuOpenNotEqual(getScrollX());
    }

    @Override // defpackage.oz2
    public boolean isMenuOpen() {
        return isLeftMenuOpen() || isRightMenuOpen();
    }

    @Override // defpackage.oz2
    public boolean isMenuOpenNotEqual() {
        return isLeftMenuOpenNotEqual() || isRightMenuOpenNotEqual();
    }

    @Override // defpackage.oz2
    public boolean isRightCompleteOpen() {
        c cVar = this.N;
        return (cVar == null || cVar.isCompleteClose(getScrollX())) ? false : true;
    }

    @Override // defpackage.oz2
    public boolean isRightMenuOpen() {
        c cVar = this.N;
        return cVar != null && cVar.isMenuOpen(getScrollX());
    }

    @Override // defpackage.oz2
    public boolean isRightMenuOpenNotEqual() {
        c cVar = this.N;
        return cVar != null && cVar.isMenuOpenNotEqual(getScrollX());
    }

    public boolean isSwipeEnable() {
        return this.i1;
    }

    @Override // android.view.View
    public void onFinishInflate() {
        super.onFinishInflate();
        int i = this.a;
        if (i != 0 && this.M == null) {
            this.M = new b(findViewById(i));
        }
        int i2 = this.c;
        if (i2 != 0 && this.N == null) {
            this.N = new c(findViewById(i2));
        }
        int i3 = this.b;
        if (i3 != 0 && this.L == null) {
            this.L = findViewById(i3);
            return;
        }
        TextView textView = new TextView(getContext());
        textView.setClickable(true);
        textView.setGravity(17);
        textView.setTextSize(16.0f);
        textView.setText("You may not have set the ContentView.");
        this.L = textView;
        addView(textView);
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        boolean zOnInterceptTouchEvent = super.onInterceptTouchEvent(motionEvent);
        if (!isSwipeEnable()) {
            return zOnInterceptTouchEvent;
        }
        int action = motionEvent.getAction();
        if (action == 0) {
            int x = (int) motionEvent.getX();
            this.m = x;
            this.F = x;
            this.H = (int) motionEvent.getY();
            return false;
        }
        if (action == 1) {
            a aVar = this.Q;
            boolean z = aVar != null && aVar.isClickOnContentView(getWidth(), motionEvent.getX());
            if (!isMenuOpen() || !z) {
                return false;
            }
            smoothCloseMenu();
            return true;
        }
        if (action == 2) {
            int x2 = (int) (motionEvent.getX() - this.F);
            return Math.abs(x2) > this.f && Math.abs(x2) > Math.abs((int) (motionEvent.getY() - ((float) this.H)));
        }
        if (action != 3) {
            return zOnInterceptTouchEvent;
        }
        if (!this.j1.isFinished()) {
            this.j1.abortAnimation();
        }
        return false;
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        View view = this.L;
        if (view != null) {
            int measuredWidthAndState = view.getMeasuredWidthAndState();
            int measuredHeightAndState = this.L.getMeasuredHeightAndState();
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.L.getLayoutParams();
            int paddingLeft = getPaddingLeft();
            int paddingTop = getPaddingTop() + layoutParams.topMargin;
            this.L.layout(paddingLeft, paddingTop, measuredWidthAndState + paddingLeft, measuredHeightAndState + paddingTop);
        }
        b bVar = this.M;
        if (bVar != null) {
            View menuView = bVar.getMenuView();
            int measuredWidthAndState2 = menuView.getMeasuredWidthAndState();
            int measuredHeightAndState2 = menuView.getMeasuredHeightAndState();
            int paddingTop2 = getPaddingTop() + ((FrameLayout.LayoutParams) menuView.getLayoutParams()).topMargin;
            menuView.layout(-measuredWidthAndState2, paddingTop2, 0, measuredHeightAndState2 + paddingTop2);
        }
        c cVar = this.N;
        if (cVar != null) {
            View menuView2 = cVar.getMenuView();
            int measuredWidthAndState3 = menuView2.getMeasuredWidthAndState();
            int measuredHeightAndState3 = menuView2.getMeasuredHeightAndState();
            int paddingTop3 = getPaddingTop() + ((FrameLayout.LayoutParams) menuView2.getLayoutParams()).topMargin;
            int measuredWidthAndState4 = getMeasuredWidthAndState();
            menuView2.layout(measuredWidthAndState4, paddingTop3, measuredWidthAndState3 + measuredWidthAndState4, measuredHeightAndState3 + paddingTop3);
        }
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        if (!isSwipeEnable()) {
            return super.onTouchEvent(motionEvent);
        }
        if (this.k1 == null) {
            this.k1 = VelocityTracker.obtain();
        }
        this.k1.addMovement(motionEvent);
        int action = motionEvent.getAction();
        if (action == 0) {
            this.m = (int) motionEvent.getX();
            this.C = (int) motionEvent.getY();
        } else if (action == 1) {
            int x = (int) (this.F - motionEvent.getX());
            int y = (int) (this.H - motionEvent.getY());
            this.h1 = false;
            this.k1.computeCurrentVelocity(1000, this.m1);
            int xVelocity = (int) this.k1.getXVelocity();
            int iAbs = Math.abs(xVelocity);
            if (iAbs <= this.l1) {
                judgeOpenClose(x, y);
            } else if (this.Q != null) {
                int swipeDuration = getSwipeDuration(motionEvent, iAbs);
                if (this.Q instanceof c) {
                    if (xVelocity < 0) {
                        smoothOpenMenu(swipeDuration);
                    } else {
                        smoothCloseMenu(swipeDuration);
                    }
                } else if (xVelocity > 0) {
                    smoothOpenMenu(swipeDuration);
                } else {
                    smoothCloseMenu(swipeDuration);
                }
                vfh.postInvalidateOnAnimation(this);
            }
            this.k1.clear();
            this.k1.recycle();
            this.k1 = null;
            if (Math.abs(this.F - motionEvent.getX()) > this.f || Math.abs(this.H - motionEvent.getY()) > this.f || isLeftMenuOpen() || isRightMenuOpen()) {
                motionEvent.setAction(3);
                super.onTouchEvent(motionEvent);
                return true;
            }
        } else if (action == 2) {
            int x2 = (int) (this.m - motionEvent.getX());
            int y2 = (int) (this.C - motionEvent.getY());
            if (!this.h1 && Math.abs(x2) > this.f && Math.abs(x2) > Math.abs(y2)) {
                this.h1 = true;
            }
            if (this.h1) {
                if (this.Q == null || this.g1) {
                    if (x2 < 0) {
                        b bVar = this.M;
                        if (bVar != null) {
                            this.Q = bVar;
                        } else {
                            this.Q = this.N;
                        }
                    } else {
                        c cVar = this.N;
                        if (cVar != null) {
                            this.Q = cVar;
                        } else {
                            this.Q = this.M;
                        }
                    }
                }
                scrollBy(x2, 0);
                this.m = (int) motionEvent.getX();
                this.C = (int) motionEvent.getY();
                this.g1 = false;
            }
        } else if (action == 3) {
            this.h1 = false;
            if (this.j1.isFinished()) {
                judgeOpenClose((int) (this.F - motionEvent.getX()), (int) (this.H - motionEvent.getY()));
            } else {
                this.j1.abortAnimation();
            }
        }
        return super.onTouchEvent(motionEvent);
    }

    @Override // android.view.View
    public void scrollTo(int i, int i2) {
        a aVar = this.Q;
        if (aVar == null) {
            super.scrollTo(i, i2);
            return;
        }
        a.C0290a c0290aCheckXY = aVar.checkXY(i, i2);
        this.g1 = c0290aCheckXY.c;
        if (c0290aCheckXY.a != getScrollX()) {
            super.scrollTo(c0290aCheckXY.a, c0290aCheckXY.b);
        }
    }

    public void setOpenPercent(float f) {
        this.d = f;
    }

    public void setScrollerDuration(int i) {
        this.e = i;
    }

    public void setSwipeEnable(boolean z) {
        this.i1 = z;
    }

    @Override // defpackage.oz2
    public void smoothCloseLeftMenu() {
        b bVar = this.M;
        if (bVar != null) {
            this.Q = bVar;
            smoothCloseMenu();
        }
    }

    @Override // defpackage.oz2
    public void smoothCloseMenu() {
        smoothCloseMenu(this.e);
    }

    @Override // defpackage.oz2
    public void smoothCloseRightMenu() {
        c cVar = this.N;
        if (cVar != null) {
            this.Q = cVar;
            smoothCloseMenu();
        }
    }

    @Override // defpackage.oz2
    public void smoothOpenLeftMenu() {
        smoothOpenLeftMenu(this.e);
    }

    @Override // defpackage.oz2
    public void smoothOpenMenu() {
        smoothOpenMenu(this.e);
    }

    @Override // defpackage.oz2
    public void smoothOpenRightMenu() {
        smoothOpenRightMenu(this.e);
    }

    public SwipeMenuLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    private void smoothOpenMenu(int i) {
        a aVar = this.Q;
        if (aVar != null) {
            aVar.autoOpenMenu(this.j1, getScrollX(), i);
            invalidate();
        }
    }

    @Override // defpackage.oz2
    public void smoothCloseMenu(int i) {
        a aVar = this.Q;
        if (aVar != null) {
            aVar.autoCloseMenu(this.j1, getScrollX(), i);
            invalidate();
        }
    }

    @Override // defpackage.oz2
    public void smoothOpenLeftMenu(int i) {
        b bVar = this.M;
        if (bVar != null) {
            this.Q = bVar;
            smoothOpenMenu(i);
        }
    }

    @Override // defpackage.oz2
    public void smoothOpenRightMenu(int i) {
        c cVar = this.N;
        if (cVar != null) {
            this.Q = cVar;
            smoothOpenMenu(i);
        }
    }

    public SwipeMenuLayout(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.a = 0;
        this.b = 0;
        this.c = 0;
        this.d = 0.5f;
        this.e = 200;
        this.i1 = true;
        setClickable(true);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R.styleable.SwipeMenuLayout);
        this.a = typedArrayObtainStyledAttributes.getResourceId(R.styleable.SwipeMenuLayout_leftViewId, this.a);
        this.b = typedArrayObtainStyledAttributes.getResourceId(R.styleable.SwipeMenuLayout_contentViewId, this.b);
        this.c = typedArrayObtainStyledAttributes.getResourceId(R.styleable.SwipeMenuLayout_rightViewId, this.c);
        typedArrayObtainStyledAttributes.recycle();
        ViewConfiguration viewConfiguration = ViewConfiguration.get(getContext());
        this.f = viewConfiguration.getScaledTouchSlop();
        this.l1 = viewConfiguration.getScaledMinimumFlingVelocity();
        this.m1 = viewConfiguration.getScaledMaximumFlingVelocity();
        this.j1 = new OverScroller(getContext());
    }
}
