package com.yanzhenjie.recyclerview.widget;

import android.R;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import androidx.core.widget.NestedScrollView;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes6.dex */
public class StickyNestedScrollView extends NestedScrollView {
    public static final String S1 = "sticky";
    public static final String T1 = "-nonconstant";
    public static final String U1 = "-hastransparency";
    public static final int V1 = 10;
    public ArrayList<View> G1;
    public View H1;
    public float I1;
    public final Runnable J1;
    public int K1;
    public boolean L1;
    public boolean M1;
    public boolean N1;
    public int O1;
    public Drawable P1;
    public boolean Q1;
    public List<b> R1;

    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (StickyNestedScrollView.this.H1 != null) {
                StickyNestedScrollView stickyNestedScrollView = StickyNestedScrollView.this;
                int leftForViewRelativeOnlyChild = stickyNestedScrollView.getLeftForViewRelativeOnlyChild(stickyNestedScrollView.H1);
                StickyNestedScrollView stickyNestedScrollView2 = StickyNestedScrollView.this;
                int bottomForViewRelativeOnlyChild = stickyNestedScrollView2.getBottomForViewRelativeOnlyChild(stickyNestedScrollView2.H1);
                StickyNestedScrollView stickyNestedScrollView3 = StickyNestedScrollView.this;
                StickyNestedScrollView.this.invalidate(leftForViewRelativeOnlyChild, bottomForViewRelativeOnlyChild, stickyNestedScrollView3.getRightForViewRelativeOnlyChild(stickyNestedScrollView3.H1), (int) (StickyNestedScrollView.this.getScrollY() + StickyNestedScrollView.this.H1.getHeight() + StickyNestedScrollView.this.I1));
            }
            StickyNestedScrollView.this.postDelayed(this, 16L);
        }
    }

    public interface b {
        void onSticky(View view);

        void onUnSticky(View view);
    }

    public StickyNestedScrollView(Context context) {
        this(context, null);
    }

    private boolean detainStickyView(View view) {
        if (!getStringTagForView(view).contains(S1)) {
            return false;
        }
        this.G1.add(view);
        return true;
    }

    private void doTheStickyThing() {
        float fMin;
        Iterator<View> it = this.G1.iterator();
        View view = null;
        View view2 = null;
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            View next = it.next();
            int topForViewRelativeOnlyChild = (getTopForViewRelativeOnlyChild(next) - getScrollY()) + (this.M1 ? 0 : getPaddingTop());
            if (topForViewRelativeOnlyChild <= 0) {
                if (view != null) {
                    if (topForViewRelativeOnlyChild > (getTopForViewRelativeOnlyChild(view) - getScrollY()) + (this.M1 ? 0 : getPaddingTop())) {
                    }
                }
                view = next;
            } else {
                if (view2 != null) {
                    if (topForViewRelativeOnlyChild < (getTopForViewRelativeOnlyChild(view2) - getScrollY()) + (this.M1 ? 0 : getPaddingTop())) {
                    }
                }
                view2 = next;
            }
        }
        if (view == null) {
            if (this.H1 != null) {
                List<b> list = this.R1;
                if (list != null) {
                    Iterator<b> it2 = list.iterator();
                    while (it2.hasNext()) {
                        it2.next().onUnSticky(this.H1);
                    }
                }
                stopStickingCurrentlyStickingView();
                return;
            }
            return;
        }
        if (view2 == null) {
            fMin = 0.0f;
        } else {
            fMin = Math.min(0, ((getTopForViewRelativeOnlyChild(view2) - getScrollY()) + (this.M1 ? 0 : getPaddingTop())) - view.getHeight());
        }
        this.I1 = fMin;
        View view3 = this.H1;
        if (view != view3) {
            if (view3 != null) {
                List<b> list2 = this.R1;
                if (list2 != null) {
                    Iterator<b> it3 = list2.iterator();
                    while (it3.hasNext()) {
                        it3.next().onUnSticky(this.H1);
                    }
                }
                stopStickingCurrentlyStickingView();
            }
            this.K1 = getLeftForViewRelativeOnlyChild(view);
            startStickingView(view);
            List<b> list3 = this.R1;
            if (list3 != null) {
                Iterator<b> it4 = list3.iterator();
                while (it4.hasNext()) {
                    it4.next().onSticky(this.H1);
                }
            }
        }
    }

    private void findStickyViews(View view) {
        if (detainStickyView(view) || !(view instanceof ViewGroup)) {
            return;
        }
        ViewGroup viewGroup = (ViewGroup) view;
        for (int i = 0; i < viewGroup.getChildCount(); i++) {
            findStickyViews(viewGroup.getChildAt(i));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int getBottomForViewRelativeOnlyChild(View view) {
        int bottom = view.getBottom();
        while (view.getParent() != null && view.getParent() != getChildAt(0)) {
            view = (View) view.getParent();
            bottom += view.getBottom();
        }
        return bottom;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int getLeftForViewRelativeOnlyChild(View view) {
        int left = view.getLeft();
        while (view.getParent() != null && view.getParent() != getChildAt(0)) {
            view = (View) view.getParent();
            left += view.getLeft();
        }
        return left;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int getRightForViewRelativeOnlyChild(View view) {
        int right = view.getRight();
        while (view.getParent() != null && view.getParent() != getChildAt(0)) {
            view = (View) view.getParent();
            right += view.getRight();
        }
        return right;
    }

    private String getStringTagForView(View view) {
        return String.valueOf(view.getTag());
    }

    private int getTopForViewRelativeOnlyChild(View view) {
        int top = view.getTop();
        while (view.getParent() != null && view.getParent() != getChildAt(0)) {
            view = (View) view.getParent();
            top += view.getTop();
        }
        return top;
    }

    private void hideView(View view) {
        view.setAlpha(0.0f);
    }

    private void notifyHierarchyChanged() {
        if (this.H1 != null) {
            stopStickingCurrentlyStickingView();
        }
        this.G1.clear();
        findStickyViews(getChildAt(0));
        doTheStickyThing();
        invalidate();
    }

    private void showView(View view) {
        view.setAlpha(1.0f);
    }

    private void startStickingView(View view) {
        this.H1 = view;
        if (view != null) {
            if (getStringTagForView(view).contains(U1)) {
                hideView(this.H1);
            }
            if (getStringTagForView(this.H1).contains(T1)) {
                post(this.J1);
            }
        }
    }

    private void stopStickingCurrentlyStickingView() {
        if (getStringTagForView(this.H1).contains(U1)) {
            showView(this.H1);
        }
        this.H1 = null;
        removeCallbacks(this.J1);
    }

    public void addOnViewStickyListener(b bVar) {
        if (this.R1 == null) {
            this.R1 = new ArrayList();
        }
        this.R1.add(bVar);
    }

    @Override // androidx.core.widget.NestedScrollView, android.view.ViewGroup
    public void addView(View view) {
        super.addView(view);
        findStickyViews(view);
    }

    public void clearOnViewStickyListener() {
        List<b> list = this.R1;
        if (list != null) {
            list.clear();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        if (this.H1 != null) {
            canvas.save();
            canvas.translate(getPaddingLeft() + this.K1, getScrollY() + this.I1 + (this.M1 ? getPaddingTop() : 0));
            canvas.clipRect(0.0f, this.M1 ? -this.I1 : 0.0f, getWidth() - this.K1, this.H1.getHeight() + this.O1 + 1);
            if (this.P1 != null) {
                this.P1.setBounds(0, this.H1.getHeight(), this.H1.getWidth(), this.H1.getHeight() + this.O1);
                this.P1.draw(canvas);
            }
            canvas.clipRect(0.0f, this.M1 ? -this.I1 : 0.0f, getWidth(), this.H1.getHeight());
            if (getStringTagForView(this.H1).contains(U1)) {
                showView(this.H1);
                this.H1.draw(canvas);
                hideView(this.H1);
            } else {
                this.H1.draw(canvas);
            }
            canvas.restore();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getAction() == 0) {
            this.L1 = true;
        }
        if (this.L1) {
            boolean z = this.H1 != null;
            this.L1 = z;
            if (z) {
                this.L1 = motionEvent.getY() <= ((float) this.H1.getHeight()) + this.I1 && motionEvent.getX() >= ((float) getLeftForViewRelativeOnlyChild(this.H1)) && motionEvent.getX() <= ((float) getRightForViewRelativeOnlyChild(this.H1));
            }
        } else if (this.H1 == null) {
            this.L1 = false;
        }
        if (this.L1) {
            motionEvent.offsetLocation(0.0f, ((getScrollY() + this.I1) - getTopForViewRelativeOnlyChild(this.H1)) * (-1.0f));
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    public void notifyStickyAttributeChanged() {
        notifyHierarchyChanged();
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        removeCallbacks(this.J1);
        super.onDetachedFromWindow();
    }

    @Override // androidx.core.widget.NestedScrollView, android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        if (!this.N1) {
            this.M1 = true;
        }
        notifyHierarchyChanged();
    }

    @Override // androidx.core.widget.NestedScrollView, android.view.View
    public void onScrollChanged(int i, int i2, int i3, int i4) {
        super.onScrollChanged(i, i2, i3, i4);
        doTheStickyThing();
    }

    @Override // androidx.core.widget.NestedScrollView, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        if (this.L1) {
            motionEvent.offsetLocation(0.0f, (getScrollY() + this.I1) - getTopForViewRelativeOnlyChild(this.H1));
        }
        if (motionEvent.getAction() == 0) {
            this.Q1 = false;
        }
        if (this.Q1) {
            MotionEvent motionEventObtain = MotionEvent.obtain(motionEvent);
            motionEventObtain.setAction(0);
            super.onTouchEvent(motionEventObtain);
            this.Q1 = false;
        }
        if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
            this.Q1 = true;
        }
        return super.onTouchEvent(motionEvent);
    }

    public void removeOnViewStickyListener(b bVar) {
        List<b> list = this.R1;
        if (list != null) {
            list.remove(bVar);
        }
    }

    @Override // android.view.ViewGroup
    public void setClipToPadding(boolean z) {
        super.setClipToPadding(z);
        this.M1 = z;
        this.N1 = true;
    }

    public void setShadowDrawable(Drawable drawable) {
        this.P1 = drawable;
    }

    public void setShadowHeight(int i) {
        this.O1 = i;
    }

    public void setup() {
        this.G1 = new ArrayList<>();
    }

    public StickyNestedScrollView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R.attr.scrollViewStyle);
    }

    public StickyNestedScrollView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.J1 = new a();
        this.O1 = 10;
        this.Q1 = true;
        setup();
    }

    @Override // androidx.core.widget.NestedScrollView, android.view.ViewGroup
    public void addView(View view, int i) {
        super.addView(view, i);
        findStickyViews(view);
    }

    @Override // androidx.core.widget.NestedScrollView, android.view.ViewGroup
    public void addView(View view, int i, ViewGroup.LayoutParams layoutParams) {
        super.addView(view, i, layoutParams);
        findStickyViews(view);
    }

    @Override // android.view.ViewGroup
    public void addView(View view, int i, int i2) {
        super.addView(view, i, i2);
        findStickyViews(view);
    }

    @Override // androidx.core.widget.NestedScrollView, android.view.ViewGroup, android.view.ViewManager
    public void addView(View view, ViewGroup.LayoutParams layoutParams) {
        super.addView(view, layoutParams);
        findStickyViews(view);
    }
}
