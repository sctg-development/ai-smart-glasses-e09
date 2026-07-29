package androidx.slidingpanelayout.widget;

import android.R;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.Log;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityEvent;
import androidx.customview.view.AbsSavedState;
import defpackage.g6;
import defpackage.ggh;
import defpackage.gx2;
import defpackage.i7;
import defpackage.kya;
import defpackage.l1b;
import defpackage.m92;
import defpackage.ui4;
import defpackage.v1d;
import defpackage.vfh;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes3.dex */
public class SlidingPaneLayout extends ViewGroup {
    public static final String p1 = "SlidingPaneLayout";
    public static final int q1 = 32;
    public static final int r1 = -858993460;
    public static final int s1 = 400;
    public float C;
    public float F;
    public int H;
    public boolean L;
    public int M;
    public float N;
    public float Q;
    public int a;
    public int b;
    public Drawable c;
    public Drawable d;
    public final int e;
    public boolean f;
    public e g1;
    public final ggh h1;
    public boolean i1;
    public boolean j1;
    public final Rect k1;
    public final ArrayList<b> l1;
    public View m;
    public Method m1;
    public Field n1;
    public boolean o1;

    public static class SavedState extends AbsSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = new a();
        public boolean a;

        public static class a implements Parcelable.ClassLoaderCreator<SavedState> {
            @Override // android.os.Parcelable.Creator
            public SavedState[] newArray(int i) {
                return new SavedState[i];
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.ClassLoaderCreator
            public SavedState createFromParcel(Parcel parcel, ClassLoader classLoader) {
                return new SavedState(parcel, null);
            }

            @Override // android.os.Parcelable.Creator
            public SavedState createFromParcel(Parcel parcel) {
                return new SavedState(parcel, null);
            }
        }

        public SavedState(Parcelable parcelable) {
            super(parcelable);
        }

        @Override // androidx.customview.view.AbsSavedState, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            super.writeToParcel(parcel, i);
            parcel.writeInt(this.a ? 1 : 0);
        }

        public SavedState(Parcel parcel, ClassLoader classLoader) {
            super(parcel, classLoader);
            this.a = parcel.readInt() != 0;
        }
    }

    public class a extends g6 {
        public final Rect a = new Rect();

        public a() {
        }

        private void copyNodeInfoNoChildren(i7 i7Var, i7 i7Var2) {
            Rect rect = this.a;
            i7Var2.getBoundsInParent(rect);
            i7Var.setBoundsInParent(rect);
            i7Var2.getBoundsInScreen(rect);
            i7Var.setBoundsInScreen(rect);
            i7Var.setVisibleToUser(i7Var2.isVisibleToUser());
            i7Var.setPackageName(i7Var2.getPackageName());
            i7Var.setClassName(i7Var2.getClassName());
            i7Var.setContentDescription(i7Var2.getContentDescription());
            i7Var.setEnabled(i7Var2.isEnabled());
            i7Var.setClickable(i7Var2.isClickable());
            i7Var.setFocusable(i7Var2.isFocusable());
            i7Var.setFocused(i7Var2.isFocused());
            i7Var.setAccessibilityFocused(i7Var2.isAccessibilityFocused());
            i7Var.setSelected(i7Var2.isSelected());
            i7Var.setLongClickable(i7Var2.isLongClickable());
            i7Var.addAction(i7Var2.getActions());
            i7Var.setMovementGranularities(i7Var2.getMovementGranularities());
        }

        public boolean filter(View view) {
            return SlidingPaneLayout.this.f(view);
        }

        @Override // defpackage.g6
        public void onInitializeAccessibilityEvent(View view, AccessibilityEvent accessibilityEvent) {
            super.onInitializeAccessibilityEvent(view, accessibilityEvent);
            accessibilityEvent.setClassName(SlidingPaneLayout.class.getName());
        }

        @Override // defpackage.g6
        public void onInitializeAccessibilityNodeInfo(View view, i7 i7Var) {
            i7 i7VarObtain = i7.obtain(i7Var);
            super.onInitializeAccessibilityNodeInfo(view, i7VarObtain);
            copyNodeInfoNoChildren(i7Var, i7VarObtain);
            i7VarObtain.recycle();
            i7Var.setClassName(SlidingPaneLayout.class.getName());
            i7Var.setSource(view);
            Object parentForAccessibility = vfh.getParentForAccessibility(view);
            if (parentForAccessibility instanceof View) {
                i7Var.setParent((View) parentForAccessibility);
            }
            int childCount = SlidingPaneLayout.this.getChildCount();
            for (int i = 0; i < childCount; i++) {
                View childAt = SlidingPaneLayout.this.getChildAt(i);
                if (!filter(childAt) && childAt.getVisibility() == 0) {
                    vfh.setImportantForAccessibility(childAt, 1);
                    i7Var.addChild(childAt);
                }
            }
        }

        @Override // defpackage.g6
        public boolean onRequestSendAccessibilityEvent(ViewGroup viewGroup, View view, AccessibilityEvent accessibilityEvent) {
            if (filter(view)) {
                return false;
            }
            return super.onRequestSendAccessibilityEvent(viewGroup, view, accessibilityEvent);
        }
    }

    public class b implements Runnable {
        public final View a;

        public b(View view) {
            this.a = view;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (this.a.getParent() == SlidingPaneLayout.this) {
                this.a.setLayerType(0, null);
                SlidingPaneLayout.this.e(this.a);
            }
            SlidingPaneLayout.this.l1.remove(this);
        }
    }

    public class c extends ggh.c {
        public c() {
        }

        @Override // ggh.c
        public int clampViewPositionHorizontal(View view, int i, int i2) {
            d dVar = (d) SlidingPaneLayout.this.m.getLayoutParams();
            if (SlidingPaneLayout.this.g()) {
                int width = SlidingPaneLayout.this.getWidth() - ((SlidingPaneLayout.this.getPaddingRight() + ((ViewGroup.MarginLayoutParams) dVar).rightMargin) + SlidingPaneLayout.this.m.getWidth());
                return Math.max(Math.min(i, width), width - SlidingPaneLayout.this.H);
            }
            int paddingLeft = SlidingPaneLayout.this.getPaddingLeft() + ((ViewGroup.MarginLayoutParams) dVar).leftMargin;
            return Math.min(Math.max(i, paddingLeft), SlidingPaneLayout.this.H + paddingLeft);
        }

        @Override // ggh.c
        public int clampViewPositionVertical(View view, int i, int i2) {
            return view.getTop();
        }

        @Override // ggh.c
        public int getViewHorizontalDragRange(View view) {
            return SlidingPaneLayout.this.H;
        }

        @Override // ggh.c
        public void onEdgeDragStarted(int i, int i2) {
            SlidingPaneLayout slidingPaneLayout = SlidingPaneLayout.this;
            slidingPaneLayout.h1.captureChildView(slidingPaneLayout.m, i2);
        }

        @Override // ggh.c
        public void onViewCaptured(View view, int i) {
            SlidingPaneLayout.this.i();
        }

        @Override // ggh.c
        public void onViewDragStateChanged(int i) {
            if (SlidingPaneLayout.this.h1.getViewDragState() == 0) {
                SlidingPaneLayout slidingPaneLayout = SlidingPaneLayout.this;
                if (slidingPaneLayout.C != 0.0f) {
                    slidingPaneLayout.c(slidingPaneLayout.m);
                    SlidingPaneLayout.this.i1 = true;
                } else {
                    slidingPaneLayout.k(slidingPaneLayout.m);
                    SlidingPaneLayout slidingPaneLayout2 = SlidingPaneLayout.this;
                    slidingPaneLayout2.b(slidingPaneLayout2.m);
                    SlidingPaneLayout.this.i1 = false;
                }
            }
        }

        @Override // ggh.c
        public void onViewPositionChanged(View view, int i, int i2, int i3, int i4) {
            SlidingPaneLayout.this.h(i);
            SlidingPaneLayout.this.invalidate();
        }

        @Override // ggh.c
        public void onViewReleased(View view, float f, float f2) {
            int paddingLeft;
            d dVar = (d) view.getLayoutParams();
            if (SlidingPaneLayout.this.g()) {
                int paddingRight = SlidingPaneLayout.this.getPaddingRight() + ((ViewGroup.MarginLayoutParams) dVar).rightMargin;
                if (f < 0.0f || (f == 0.0f && SlidingPaneLayout.this.C > 0.5f)) {
                    paddingRight += SlidingPaneLayout.this.H;
                }
                paddingLeft = (SlidingPaneLayout.this.getWidth() - paddingRight) - SlidingPaneLayout.this.m.getWidth();
            } else {
                paddingLeft = ((ViewGroup.MarginLayoutParams) dVar).leftMargin + SlidingPaneLayout.this.getPaddingLeft();
                if (f > 0.0f || (f == 0.0f && SlidingPaneLayout.this.C > 0.5f)) {
                    paddingLeft += SlidingPaneLayout.this.H;
                }
            }
            SlidingPaneLayout.this.h1.settleCapturedViewAt(paddingLeft, view.getTop());
            SlidingPaneLayout.this.invalidate();
        }

        @Override // ggh.c
        public boolean tryCaptureView(View view, int i) {
            if (SlidingPaneLayout.this.L) {
                return false;
            }
            return ((d) view.getLayoutParams()).b;
        }
    }

    public interface e {
        void onPanelClosed(@kya View view);

        void onPanelOpened(@kya View view);

        void onPanelSlide(@kya View view, float f);
    }

    public static class f implements e {
        @Override // androidx.slidingpanelayout.widget.SlidingPaneLayout.e
        public void onPanelClosed(View view) {
        }

        @Override // androidx.slidingpanelayout.widget.SlidingPaneLayout.e
        public void onPanelOpened(View view) {
        }

        @Override // androidx.slidingpanelayout.widget.SlidingPaneLayout.e
        public void onPanelSlide(View view, float f) {
        }
    }

    public SlidingPaneLayout(@kya Context context) {
        this(context, null);
    }

    private boolean closePane(View view, int i) {
        if (!this.j1 && !j(0.0f, i)) {
            return false;
        }
        this.i1 = false;
        return true;
    }

    private void dimChildView(View view, float f2, int i) {
        d dVar = (d) view.getLayoutParams();
        if (f2 > 0.0f && i != 0) {
            int i2 = (((int) ((((-16777216) & i) >>> 24) * f2)) << 24) | (i & 16777215);
            if (dVar.d == null) {
                dVar.d = new Paint();
            }
            dVar.d.setColorFilter(new PorterDuffColorFilter(i2, PorterDuff.Mode.SRC_OVER));
            if (view.getLayerType() != 2) {
                view.setLayerType(2, dVar.d);
            }
            e(view);
            return;
        }
        if (view.getLayerType() != 0) {
            Paint paint = dVar.d;
            if (paint != null) {
                paint.setColorFilter(null);
            }
            b bVar = new b(view);
            this.l1.add(bVar);
            vfh.postOnAnimation(this, bVar);
        }
    }

    private boolean openPane(View view, int i) {
        if (!this.j1 && !j(1.0f, i)) {
            return false;
        }
        this.i1 = true;
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:9:0x001c  */
    private void parallaxOtherViews(float f2) {
        boolean z;
        boolean zG = g();
        d dVar = (d) this.m.getLayoutParams();
        if (!dVar.c) {
            z = false;
        } else if ((zG ? ((ViewGroup.MarginLayoutParams) dVar).rightMargin : ((ViewGroup.MarginLayoutParams) dVar).leftMargin) <= 0) {
            z = true;
        } else {
            z = false;
        }
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = getChildAt(i);
            if (childAt != this.m) {
                float f3 = 1.0f - this.F;
                int i2 = this.M;
                this.F = f2;
                int i3 = ((int) (f3 * i2)) - ((int) ((1.0f - f2) * i2));
                if (zG) {
                    i3 = -i3;
                }
                childAt.offsetLeftAndRight(i3);
                if (z) {
                    float f4 = this.F;
                    dimChildView(childAt, zG ? f4 - 1.0f : 1.0f - f4, this.b);
                }
            }
        }
    }

    private static boolean viewIsOpaque(View view) {
        return view.isOpaque();
    }

    public boolean a(View view, boolean z, int i, int i2, int i3) {
        int i4;
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            int scrollX = view.getScrollX();
            int scrollY = view.getScrollY();
            for (int childCount = viewGroup.getChildCount() - 1; childCount >= 0; childCount--) {
                View childAt = viewGroup.getChildAt(childCount);
                int i5 = i2 + scrollX;
                if (i5 >= childAt.getLeft() && i5 < childAt.getRight() && (i4 = i3 + scrollY) >= childAt.getTop() && i4 < childAt.getBottom() && a(childAt, true, i, i5 - childAt.getLeft(), i4 - childAt.getTop())) {
                    return true;
                }
            }
        }
        if (z) {
            if (view.canScrollHorizontally(g() ? i : -i)) {
                return true;
            }
        }
        return false;
    }

    public void b(View view) {
        e eVar = this.g1;
        if (eVar != null) {
            eVar.onPanelClosed(view);
        }
        sendAccessibilityEvent(32);
    }

    public void c(View view) {
        e eVar = this.g1;
        if (eVar != null) {
            eVar.onPanelOpened(view);
        }
        sendAccessibilityEvent(32);
    }

    @Deprecated
    public boolean canSlide() {
        return this.f;
    }

    @Override // android.view.ViewGroup
    public boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return (layoutParams instanceof d) && super.checkLayoutParams(layoutParams);
    }

    @Override // android.view.View
    public void computeScroll() {
        if (this.h1.continueSettling(true)) {
            if (this.f) {
                vfh.postInvalidateOnAnimation(this);
            } else {
                this.h1.abort();
            }
        }
    }

    public void d(View view) {
        e eVar = this.g1;
        if (eVar != null) {
            eVar.onPanelSlide(view, this.C);
        }
    }

    @Override // android.view.View
    public void draw(Canvas canvas) {
        int i;
        int right;
        super.draw(canvas);
        Drawable drawable = g() ? this.d : this.c;
        View childAt = getChildCount() > 1 ? getChildAt(1) : null;
        if (childAt == null || drawable == null) {
            return;
        }
        int top = childAt.getTop();
        int bottom = childAt.getBottom();
        int intrinsicWidth = drawable.getIntrinsicWidth();
        if (g()) {
            right = childAt.getRight();
            i = intrinsicWidth + right;
        } else {
            int left = childAt.getLeft();
            int i2 = left - intrinsicWidth;
            i = left;
            right = i2;
        }
        drawable.setBounds(right, top, i, bottom);
        drawable.draw(canvas);
    }

    @Override // android.view.ViewGroup
    public boolean drawChild(Canvas canvas, View view, long j) {
        d dVar = (d) view.getLayoutParams();
        int iSave = canvas.save();
        if (this.f && !dVar.b && this.m != null) {
            canvas.getClipBounds(this.k1);
            if (g()) {
                Rect rect = this.k1;
                rect.left = Math.max(rect.left, this.m.getRight());
            } else {
                Rect rect2 = this.k1;
                rect2.right = Math.min(rect2.right, this.m.getLeft());
            }
            canvas.clipRect(this.k1);
        }
        boolean zDrawChild = super.drawChild(canvas, view, j);
        canvas.restoreToCount(iSave);
        return zDrawChild;
    }

    public void e(View view) {
        vfh.setLayerPaint(view, ((d) view.getLayoutParams()).d);
    }

    public boolean f(View view) {
        if (view == null) {
            return false;
        }
        return this.f && ((d) view.getLayoutParams()).c && this.C > 0.0f;
    }

    public boolean g() {
        return vfh.getLayoutDirection(this) == 1;
    }

    @Override // android.view.ViewGroup
    public ViewGroup.LayoutParams generateDefaultLayoutParams() {
        return new d();
    }

    @Override // android.view.ViewGroup
    public ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof ViewGroup.MarginLayoutParams ? new d((ViewGroup.MarginLayoutParams) layoutParams) : new d(layoutParams);
    }

    @m92
    public int getCoveredFadeColor() {
        return this.b;
    }

    @v1d
    public int getParallaxDistance() {
        return this.M;
    }

    @m92
    public int getSliderFadeColor() {
        return this.a;
    }

    public void h(int i) {
        if (this.m == null) {
            this.C = 0.0f;
            return;
        }
        boolean zG = g();
        d dVar = (d) this.m.getLayoutParams();
        int width = this.m.getWidth();
        if (zG) {
            i = (getWidth() - i) - width;
        }
        float paddingRight = (i - ((zG ? getPaddingRight() : getPaddingLeft()) + (zG ? ((ViewGroup.MarginLayoutParams) dVar).rightMargin : ((ViewGroup.MarginLayoutParams) dVar).leftMargin))) / this.H;
        this.C = paddingRight;
        if (this.M != 0) {
            parallaxOtherViews(paddingRight);
        }
        if (dVar.c) {
            dimChildView(this.m, this.C, this.a);
        }
        d(this.m);
    }

    public void i() {
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = getChildAt(i);
            if (childAt.getVisibility() == 4) {
                childAt.setVisibility(0);
            }
        }
    }

    public boolean isOpen() {
        return !this.f || this.C == 1.0f;
    }

    public boolean isSlideable() {
        return this.f;
    }

    public boolean j(float f2, int i) {
        int paddingLeft;
        if (!this.f) {
            return false;
        }
        boolean zG = g();
        d dVar = (d) this.m.getLayoutParams();
        if (zG) {
            paddingLeft = (int) (getWidth() - (((getPaddingRight() + ((ViewGroup.MarginLayoutParams) dVar).rightMargin) + (f2 * this.H)) + this.m.getWidth()));
        } else {
            paddingLeft = (int) (getPaddingLeft() + ((ViewGroup.MarginLayoutParams) dVar).leftMargin + (f2 * this.H));
        }
        ggh gghVar = this.h1;
        View view = this.m;
        if (!gghVar.smoothSlideViewTo(view, paddingLeft, view.getTop())) {
            return false;
        }
        i();
        vfh.postInvalidateOnAnimation(this);
        return true;
    }

    public void k(View view) {
        int left;
        int right;
        int top;
        int bottom;
        View childAt;
        View view2 = view;
        boolean zG = g();
        int width = zG ? getWidth() - getPaddingRight() : getPaddingLeft();
        int paddingLeft = zG ? getPaddingLeft() : getWidth() - getPaddingRight();
        int paddingTop = getPaddingTop();
        int height = getHeight() - getPaddingBottom();
        if (view2 == null || !viewIsOpaque(view)) {
            left = 0;
            right = 0;
            top = 0;
            bottom = 0;
        } else {
            left = view.getLeft();
            right = view.getRight();
            top = view.getTop();
            bottom = view.getBottom();
        }
        int childCount = getChildCount();
        int i = 0;
        while (i < childCount && (childAt = getChildAt(i)) != view2) {
            if (childAt.getVisibility() != 8) {
                childAt.setVisibility((Math.max(zG ? paddingLeft : width, childAt.getLeft()) < left || Math.max(paddingTop, childAt.getTop()) < top || Math.min(zG ? width : paddingLeft, childAt.getRight()) > right || Math.min(height, childAt.getBottom()) > bottom) ? 0 : 4);
            }
            i++;
            view2 = view;
            zG = zG;
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.j1 = true;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.j1 = true;
        int size = this.l1.size();
        for (int i = 0; i < size; i++) {
            this.l1.get(i).run();
        }
        this.l1.clear();
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        boolean z;
        View childAt;
        int actionMasked = motionEvent.getActionMasked();
        if (!this.f && actionMasked == 0 && getChildCount() > 1 && (childAt = getChildAt(1)) != null) {
            this.i1 = !this.h1.isViewUnder(childAt, (int) motionEvent.getX(), (int) motionEvent.getY());
        }
        if (!this.f || (this.L && actionMasked != 0)) {
            this.h1.cancel();
            return super.onInterceptTouchEvent(motionEvent);
        }
        if (actionMasked == 3 || actionMasked == 1) {
            this.h1.cancel();
            return false;
        }
        if (actionMasked == 0) {
            this.L = false;
            float x = motionEvent.getX();
            float y = motionEvent.getY();
            this.N = x;
            this.Q = y;
            if (this.h1.isViewUnder(this.m, (int) x, (int) y) && f(this.m)) {
                z = true;
            }
            return this.h1.shouldInterceptTouchEvent(motionEvent) || z;
        }
        if (actionMasked == 2) {
            float x2 = motionEvent.getX();
            float y2 = motionEvent.getY();
            float fAbs = Math.abs(x2 - this.N);
            float fAbs2 = Math.abs(y2 - this.Q);
            if (fAbs > this.h1.getTouchSlop() && fAbs2 > fAbs) {
                this.h1.cancel();
                this.L = true;
                return false;
            }
        }
        z = false;
        if (this.h1.shouldInterceptTouchEvent(motionEvent)) {
            return true;
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int i5;
        int i6;
        int i7;
        int i8;
        boolean zG = g();
        if (zG) {
            this.h1.setEdgeTrackingEnabled(2);
        } else {
            this.h1.setEdgeTrackingEnabled(1);
        }
        int i9 = i3 - i;
        int paddingRight = zG ? getPaddingRight() : getPaddingLeft();
        int paddingLeft = zG ? getPaddingLeft() : getPaddingRight();
        int paddingTop = getPaddingTop();
        int childCount = getChildCount();
        if (this.j1) {
            this.C = (this.f && this.i1) ? 1.0f : 0.0f;
        }
        int i10 = paddingRight;
        for (int i11 = 0; i11 < childCount; i11++) {
            View childAt = getChildAt(i11);
            if (childAt.getVisibility() != 8) {
                d dVar = (d) childAt.getLayoutParams();
                int measuredWidth = childAt.getMeasuredWidth();
                if (dVar.b) {
                    int i12 = i9 - paddingLeft;
                    int iMin = (Math.min(paddingRight, i12 - this.e) - i10) - (((ViewGroup.MarginLayoutParams) dVar).leftMargin + ((ViewGroup.MarginLayoutParams) dVar).rightMargin);
                    this.H = iMin;
                    int i13 = zG ? ((ViewGroup.MarginLayoutParams) dVar).rightMargin : ((ViewGroup.MarginLayoutParams) dVar).leftMargin;
                    dVar.c = ((i10 + i13) + iMin) + (measuredWidth / 2) > i12;
                    int i14 = (int) (iMin * this.C);
                    i10 += i13 + i14;
                    this.C = i14 / iMin;
                    i5 = 0;
                } else if (!this.f || (i6 = this.M) == 0) {
                    i10 = paddingRight;
                    i5 = 0;
                } else {
                    i5 = (int) ((1.0f - this.C) * i6);
                    i10 = paddingRight;
                }
                if (zG) {
                    i8 = (i9 - i10) + i5;
                    i7 = i8 - measuredWidth;
                } else {
                    i7 = i10 - i5;
                    i8 = i7 + measuredWidth;
                }
                childAt.layout(i7, paddingTop, i8, childAt.getMeasuredHeight() + paddingTop);
                paddingRight += childAt.getWidth();
            }
        }
        if (this.j1) {
            if (this.f) {
                if (this.M != 0) {
                    parallaxOtherViews(this.C);
                }
                if (((d) this.m.getLayoutParams()).c) {
                    dimChildView(this.m, this.C, this.a);
                }
            } else {
                for (int i15 = 0; i15 < childCount; i15++) {
                    dimChildView(getChildAt(i15), 0.0f, this.a);
                }
            }
            k(this.m);
        }
        this.j1 = false;
    }

    /* JADX WARN: Code duplicated, block: B:131:0x0114 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:40:0x00ad A[PHI: r13
      0x00ad: PHI (r13v2 float) = (r13v1 float), (r13v3 float) binds: [B:36:0x00a4, B:38:0x00a9] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:42:0x00b7  */
    /* JADX WARN: Code duplicated, block: B:43:0x00c2  */
    /* JADX WARN: Code duplicated, block: B:45:0x00c5  */
    /* JADX WARN: Code duplicated, block: B:46:0x00cf  */
    /* JADX WARN: Code duplicated, block: B:49:0x00da  */
    /* JADX WARN: Code duplicated, block: B:50:0x00e1  */
    /* JADX WARN: Code duplicated, block: B:52:0x00e4  */
    /* JADX WARN: Code duplicated, block: B:53:0x00eb  */
    /* JADX WARN: Code duplicated, block: B:60:0x0109  */
    /* JADX WARN: Code duplicated, block: B:61:0x010c  */
    /* JADX WARN: Code duplicated, block: B:64:0x0112  */
    /* JADX WARN: Code duplicated, block: B:73:0x0135  */
    @Override // android.view.View
    public void onMeasure(int i, int i2) {
        int paddingTop;
        int iMin;
        int i3;
        int iMakeMeasureSpec;
        int i4;
        int i5;
        int iMakeMeasureSpec2;
        int i6;
        int i7;
        int iMakeMeasureSpec3;
        int i8;
        int iMakeMeasureSpec4;
        int measuredHeight;
        boolean z;
        int mode = View.MeasureSpec.getMode(i);
        int size = View.MeasureSpec.getSize(i);
        int mode2 = View.MeasureSpec.getMode(i2);
        int size2 = View.MeasureSpec.getSize(i2);
        if (mode != 1073741824) {
            if (!isInEditMode()) {
                throw new IllegalStateException("Width must have an exact value or MATCH_PARENT");
            }
            if (mode != Integer.MIN_VALUE && mode == 0) {
                size = 300;
            }
        } else if (mode2 == 0) {
            if (!isInEditMode()) {
                throw new IllegalStateException("Height must not be UNSPECIFIED");
            }
            if (mode2 == 0) {
                size2 = 300;
                mode2 = Integer.MIN_VALUE;
            }
        }
        boolean z2 = false;
        if (mode2 != Integer.MIN_VALUE) {
            iMin = mode2 != 1073741824 ? 0 : (size2 - getPaddingTop()) - getPaddingBottom();
            paddingTop = iMin;
        } else {
            paddingTop = (size2 - getPaddingTop()) - getPaddingBottom();
            iMin = 0;
        }
        int paddingLeft = (size - getPaddingLeft()) - getPaddingRight();
        int childCount = getChildCount();
        if (childCount > 2) {
            Log.e(p1, "onMeasure: More than two child views are not supported.");
        }
        this.m = null;
        int i9 = 0;
        boolean z3 = false;
        int i10 = paddingLeft;
        float f2 = 0.0f;
        while (true) {
            i3 = 8;
            if (i9 >= childCount) {
                break;
            }
            View childAt = getChildAt(i9);
            d dVar = (d) childAt.getLayoutParams();
            if (childAt.getVisibility() == 8) {
                dVar.c = z2;
            } else {
                float f3 = dVar.a;
                if (f3 > 0.0f) {
                    f2 += f3;
                    if (((ViewGroup.MarginLayoutParams) dVar).width != 0) {
                        i6 = ((ViewGroup.MarginLayoutParams) dVar).leftMargin + ((ViewGroup.MarginLayoutParams) dVar).rightMargin;
                        i7 = ((ViewGroup.MarginLayoutParams) dVar).width;
                        if (i7 == -2) {
                            iMakeMeasureSpec3 = View.MeasureSpec.makeMeasureSpec(paddingLeft - i6, Integer.MIN_VALUE);
                        } else if (i7 == -1) {
                            iMakeMeasureSpec3 = View.MeasureSpec.makeMeasureSpec(paddingLeft - i6, 1073741824);
                        } else {
                            iMakeMeasureSpec3 = View.MeasureSpec.makeMeasureSpec(i7, 1073741824);
                        }
                        i8 = ((ViewGroup.MarginLayoutParams) dVar).height;
                        if (i8 == -2) {
                            iMakeMeasureSpec4 = View.MeasureSpec.makeMeasureSpec(paddingTop, Integer.MIN_VALUE);
                        } else if (i8 == -1) {
                            iMakeMeasureSpec4 = View.MeasureSpec.makeMeasureSpec(paddingTop, 1073741824);
                        } else {
                            iMakeMeasureSpec4 = View.MeasureSpec.makeMeasureSpec(i8, 1073741824);
                        }
                        childAt.measure(iMakeMeasureSpec3, iMakeMeasureSpec4);
                        int measuredWidth = childAt.getMeasuredWidth();
                        measuredHeight = childAt.getMeasuredHeight();
                        if (mode2 == Integer.MIN_VALUE && measuredHeight > iMin) {
                            iMin = Math.min(measuredHeight, paddingTop);
                        }
                        i10 -= measuredWidth;
                        if (i10 < 0) {
                            z = true;
                        } else {
                            z = false;
                        }
                        dVar.b = z;
                        z3 |= z;
                        if (z) {
                            this.m = childAt;
                        }
                    }
                } else {
                    i6 = ((ViewGroup.MarginLayoutParams) dVar).leftMargin + ((ViewGroup.MarginLayoutParams) dVar).rightMargin;
                    i7 = ((ViewGroup.MarginLayoutParams) dVar).width;
                    if (i7 == -2) {
                        iMakeMeasureSpec3 = View.MeasureSpec.makeMeasureSpec(paddingLeft - i6, Integer.MIN_VALUE);
                    } else if (i7 == -1) {
                        iMakeMeasureSpec3 = View.MeasureSpec.makeMeasureSpec(paddingLeft - i6, 1073741824);
                    } else {
                        iMakeMeasureSpec3 = View.MeasureSpec.makeMeasureSpec(i7, 1073741824);
                    }
                    i8 = ((ViewGroup.MarginLayoutParams) dVar).height;
                    if (i8 == -2) {
                        iMakeMeasureSpec4 = View.MeasureSpec.makeMeasureSpec(paddingTop, Integer.MIN_VALUE);
                    } else if (i8 == -1) {
                        iMakeMeasureSpec4 = View.MeasureSpec.makeMeasureSpec(paddingTop, 1073741824);
                    } else {
                        iMakeMeasureSpec4 = View.MeasureSpec.makeMeasureSpec(i8, 1073741824);
                    }
                    childAt.measure(iMakeMeasureSpec3, iMakeMeasureSpec4);
                    int measuredWidth2 = childAt.getMeasuredWidth();
                    measuredHeight = childAt.getMeasuredHeight();
                    if (mode2 == Integer.MIN_VALUE) {
                        iMin = Math.min(measuredHeight, paddingTop);
                    }
                    i10 -= measuredWidth2;
                    if (i10 < 0) {
                        z = true;
                    } else {
                        z = false;
                    }
                    dVar.b = z;
                    z3 |= z;
                    if (z) {
                        this.m = childAt;
                    }
                }
            }
            i9++;
            z2 = false;
        }
        if (z3 || f2 > 0.0f) {
            int i11 = paddingLeft - this.e;
            int i12 = 0;
            while (i12 < childCount) {
                View childAt2 = getChildAt(i12);
                if (childAt2.getVisibility() == i3) {
                    i4 = i11;
                } else {
                    d dVar2 = (d) childAt2.getLayoutParams();
                    if (childAt2.getVisibility() != i3) {
                        boolean z4 = ((ViewGroup.MarginLayoutParams) dVar2).width == 0 && dVar2.a > 0.0f;
                        int measuredWidth3 = z4 ? 0 : childAt2.getMeasuredWidth();
                        if (!z3 || childAt2 == this.m) {
                            if (dVar2.a > 0.0f) {
                                if (((ViewGroup.MarginLayoutParams) dVar2).width == 0) {
                                    int i13 = ((ViewGroup.MarginLayoutParams) dVar2).height;
                                    if (i13 == -2) {
                                        iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(paddingTop, Integer.MIN_VALUE);
                                    } else {
                                        iMakeMeasureSpec = i13 == -1 ? View.MeasureSpec.makeMeasureSpec(paddingTop, 1073741824) : View.MeasureSpec.makeMeasureSpec(i13, 1073741824);
                                    }
                                } else {
                                    iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(childAt2.getMeasuredHeight(), 1073741824);
                                }
                                if (z3) {
                                    int i14 = paddingLeft - (((ViewGroup.MarginLayoutParams) dVar2).leftMargin + ((ViewGroup.MarginLayoutParams) dVar2).rightMargin);
                                    i4 = i11;
                                    int iMakeMeasureSpec5 = View.MeasureSpec.makeMeasureSpec(i14, 1073741824);
                                    if (measuredWidth3 != i14) {
                                        childAt2.measure(iMakeMeasureSpec5, iMakeMeasureSpec);
                                    }
                                } else {
                                    i4 = i11;
                                    childAt2.measure(View.MeasureSpec.makeMeasureSpec(measuredWidth3 + ((int) ((dVar2.a * Math.max(0, i10)) / f2)), 1073741824), iMakeMeasureSpec);
                                }
                            }
                        } else if (((ViewGroup.MarginLayoutParams) dVar2).width < 0 && (measuredWidth3 > i11 || dVar2.a > 0.0f)) {
                            if (z4) {
                                int i15 = ((ViewGroup.MarginLayoutParams) dVar2).height;
                                if (i15 == -2) {
                                    iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(paddingTop, Integer.MIN_VALUE);
                                    i5 = 1073741824;
                                } else if (i15 == -1) {
                                    i5 = 1073741824;
                                    iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(paddingTop, 1073741824);
                                } else {
                                    i5 = 1073741824;
                                    iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(i15, 1073741824);
                                }
                            } else {
                                i5 = 1073741824;
                                iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(childAt2.getMeasuredHeight(), 1073741824);
                            }
                            childAt2.measure(View.MeasureSpec.makeMeasureSpec(i11, i5), iMakeMeasureSpec2);
                        }
                        i4 = i11;
                    } else {
                        i4 = i11;
                    }
                }
                i12++;
                i11 = i4;
                i3 = 8;
            }
        }
        setMeasuredDimension(size, iMin + getPaddingTop() + getPaddingBottom());
        this.f = z3;
        if (this.h1.getViewDragState() == 0 || z3) {
            return;
        }
        this.h1.abort();
    }

    @Override // android.view.View
    public void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof SavedState)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        SavedState savedState = (SavedState) parcelable;
        super.onRestoreInstanceState(savedState.getSuperState());
        if (savedState.a) {
            openPane();
        } else {
            closePane();
        }
        this.i1 = savedState.a;
    }

    @Override // android.view.View
    public Parcelable onSaveInstanceState() {
        SavedState savedState = new SavedState(super.onSaveInstanceState());
        savedState.a = isSlideable() ? isOpen() : this.i1;
        return savedState;
    }

    @Override // android.view.View
    public void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        if (i != i3) {
            this.j1 = true;
        }
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        if (!this.f) {
            return super.onTouchEvent(motionEvent);
        }
        this.h1.processTouchEvent(motionEvent);
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            float x = motionEvent.getX();
            float y = motionEvent.getY();
            this.N = x;
            this.Q = y;
        } else if (actionMasked == 1 && f(this.m)) {
            float x2 = motionEvent.getX();
            float y2 = motionEvent.getY();
            float f2 = x2 - this.N;
            float f3 = y2 - this.Q;
            int touchSlop = this.h1.getTouchSlop();
            if ((f2 * f2) + (f3 * f3) < touchSlop * touchSlop && this.h1.isViewUnder(this.m, (int) x2, (int) y2)) {
                closePane(this.m, 0);
            }
        }
        return true;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void requestChildFocus(View view, View view2) {
        super.requestChildFocus(view, view2);
        if (isInTouchMode() || this.f) {
            return;
        }
        this.i1 = view == this.m;
    }

    public void setCoveredFadeColor(@m92 int i) {
        this.b = i;
    }

    public void setPanelSlideListener(@l1b e eVar) {
        this.g1 = eVar;
    }

    public void setParallaxDistance(@v1d int i) {
        this.M = i;
        requestLayout();
    }

    @Deprecated
    public void setShadowDrawable(Drawable drawable) {
        setShadowDrawableLeft(drawable);
    }

    public void setShadowDrawableLeft(@l1b Drawable drawable) {
        this.c = drawable;
    }

    public void setShadowDrawableRight(@l1b Drawable drawable) {
        this.d = drawable;
    }

    @Deprecated
    public void setShadowResource(@ui4 int i) {
        setShadowDrawable(getResources().getDrawable(i));
    }

    public void setShadowResourceLeft(int i) {
        setShadowDrawableLeft(gx2.getDrawable(getContext(), i));
    }

    public void setShadowResourceRight(int i) {
        setShadowDrawableRight(gx2.getDrawable(getContext(), i));
    }

    public void setSliderFadeColor(@m92 int i) {
        this.a = i;
    }

    @Deprecated
    public void smoothSlideClosed() {
        closePane();
    }

    @Deprecated
    public void smoothSlideOpen() {
        openPane();
    }

    public static class d extends ViewGroup.MarginLayoutParams {
        public static final int[] e = {R.attr.layout_weight};
        public float a;
        public boolean b;
        public boolean c;
        public Paint d;

        public d() {
            super(-1, -1);
            this.a = 0.0f;
        }

        public d(int i, int i2) {
            super(i, i2);
            this.a = 0.0f;
        }

        public d(@kya ViewGroup.LayoutParams layoutParams) {
            super(layoutParams);
            this.a = 0.0f;
        }

        public d(@kya ViewGroup.MarginLayoutParams marginLayoutParams) {
            super(marginLayoutParams);
            this.a = 0.0f;
        }

        public d(@kya d dVar) {
            super((ViewGroup.MarginLayoutParams) dVar);
            this.a = 0.0f;
            this.a = dVar.a;
        }

        public d(@kya Context context, @l1b AttributeSet attributeSet) {
            super(context, attributeSet);
            this.a = 0.0f;
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, e);
            this.a = typedArrayObtainStyledAttributes.getFloat(0, 0.0f);
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    public SlidingPaneLayout(@kya Context context, @l1b AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    @Override // android.view.ViewGroup
    public ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return new d(getContext(), attributeSet);
    }

    public SlidingPaneLayout(@kya Context context, @l1b AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.a = r1;
        this.j1 = true;
        this.k1 = new Rect();
        this.l1 = new ArrayList<>();
        float f2 = context.getResources().getDisplayMetrics().density;
        this.e = (int) ((32.0f * f2) + 0.5f);
        setWillNotDraw(false);
        vfh.setAccessibilityDelegate(this, new a());
        vfh.setImportantForAccessibility(this, 1);
        ggh gghVarCreate = ggh.create(this, 0.5f, new c());
        this.h1 = gghVarCreate;
        gghVarCreate.setMinVelocity(f2 * 400.0f);
    }

    public boolean closePane() {
        return closePane(this.m, 0);
    }

    public boolean openPane() {
        return openPane(this.m, 0);
    }
}
