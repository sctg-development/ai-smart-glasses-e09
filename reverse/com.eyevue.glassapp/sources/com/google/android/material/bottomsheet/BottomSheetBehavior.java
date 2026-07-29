package com.google.android.material.bottomsheet;

import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.os.Build;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseIntArray;
import android.util.TypedValue;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.customview.view.AbsSavedState;
import com.google.android.material.R;
import defpackage.fpd;
import defpackage.ggh;
import defpackage.hq9;
import defpackage.i7;
import defpackage.it5;
import defpackage.jjh;
import defpackage.kya;
import defpackage.l1b;
import defpackage.mkh;
import defpackage.mpe;
import defpackage.q7;
import defpackage.qp9;
import defpackage.rp9;
import defpackage.tkf;
import defpackage.v1d;
import defpackage.vfh;
import defpackage.vth;
import defpackage.yr7;
import defpackage.za2;
import defpackage.zr7;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public class BottomSheetBehavior<V extends View> extends CoordinatorLayout.c<V> {

    @mkh
    public static final int A0 = 500;
    public static final float B0 = 0.5f;
    public static final float C0 = 0.1f;
    public static final int D0 = 500;
    public static final int E0 = -1;
    public static final int F0 = 0;

    @mkh
    public static final int G0 = 1;
    public static final int H0 = R.style.Widget_Design_BottomSheet_Modal;
    public static final int m0 = 1;
    public static final int n0 = 2;
    public static final int o0 = 3;
    public static final int p0 = 4;
    public static final int q0 = 5;
    public static final int r0 = 6;
    public static final int s0 = -1;
    public static final int t0 = 1;
    public static final int u0 = 2;
    public static final int v0 = 4;
    public static final int w0 = 8;
    public static final int x0 = -1;
    public static final int y0 = 0;
    public static final String z0 = "BottomSheetBehavior";
    public boolean A;
    public int B;
    public int C;
    public boolean D;
    public mpe E;
    public boolean F;
    public final BottomSheetBehavior<V>.j G;

    @l1b
    public ValueAnimator H;
    public int I;
    public int J;
    public int K;
    public float L;
    public int M;
    public float N;
    public boolean O;
    public boolean P;
    public boolean Q;
    public int R;
    public int S;

    @l1b
    public ggh T;
    public boolean U;
    public int V;
    public boolean W;
    public float X;
    public int Y;
    public int Z;
    public int a0;

    @l1b
    public WeakReference<V> b0;

    @l1b
    public WeakReference<View> c0;

    @l1b
    public WeakReference<View> d0;

    @kya
    public final ArrayList<f> e0;
    public int f;

    @l1b
    public VelocityTracker f0;
    public boolean g;
    public int g0;
    public boolean h;
    public int h0;
    public float i;
    public boolean i0;
    public int j;

    @l1b
    public Map<View, Integer> j0;
    public int k;

    @mkh
    public final SparseIntArray k0;
    public boolean l;
    public final ggh.c l0;
    public int m;
    public int n;
    public rp9 o;

    @l1b
    public ColorStateList p;
    public int q;
    public int r;
    public int s;
    public boolean t;
    public boolean u;
    public boolean v;
    public boolean w;
    public boolean x;
    public boolean y;
    public boolean z;

    public static class SavedState extends AbsSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = new a();
        public final int a;
        public int b;
        public boolean c;
        public boolean d;
        public boolean e;

        public class a implements Parcelable.ClassLoaderCreator<SavedState> {
            @Override // android.os.Parcelable.Creator
            @kya
            public SavedState[] newArray(int i) {
                return new SavedState[i];
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.ClassLoaderCreator
            @kya
            public SavedState createFromParcel(@kya Parcel parcel, ClassLoader classLoader) {
                return new SavedState(parcel, classLoader);
            }

            @Override // android.os.Parcelable.Creator
            @l1b
            public SavedState createFromParcel(@kya Parcel parcel) {
                return new SavedState(parcel, (ClassLoader) null);
            }
        }

        public SavedState(@kya Parcel parcel) {
            this(parcel, (ClassLoader) null);
        }

        @Override // androidx.customview.view.AbsSavedState, android.os.Parcelable
        public void writeToParcel(@kya Parcel parcel, int i) {
            super.writeToParcel(parcel, i);
            parcel.writeInt(this.a);
            parcel.writeInt(this.b);
            parcel.writeInt(this.c ? 1 : 0);
            parcel.writeInt(this.d ? 1 : 0);
            parcel.writeInt(this.e ? 1 : 0);
        }

        public SavedState(@kya Parcel parcel, ClassLoader classLoader) {
            super(parcel, classLoader);
            this.a = parcel.readInt();
            this.b = parcel.readInt();
            this.c = parcel.readInt() == 1;
            this.d = parcel.readInt() == 1;
            this.e = parcel.readInt() == 1;
        }

        public SavedState(Parcelable parcelable, @kya BottomSheetBehavior<?> bottomSheetBehavior) {
            super(parcelable);
            this.a = bottomSheetBehavior.R;
            this.b = bottomSheetBehavior.k;
            this.c = bottomSheetBehavior.g;
            this.d = bottomSheetBehavior.O;
            this.e = bottomSheetBehavior.P;
        }

        @Deprecated
        public SavedState(Parcelable parcelable, int i) {
            super(parcelable);
            this.a = i;
        }
    }

    public class a implements Runnable {
        public final /* synthetic */ View a;
        public final /* synthetic */ int b;

        public a(View view, int i) {
            this.a = view;
            this.b = i;
        }

        @Override // java.lang.Runnable
        public void run() {
            BottomSheetBehavior.this.startSettling(this.a, this.b, false);
        }
    }

    public class b implements ValueAnimator.AnimatorUpdateListener {
        public b() {
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(@kya ValueAnimator valueAnimator) {
            float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
            if (BottomSheetBehavior.this.o != null) {
                BottomSheetBehavior.this.o.setInterpolation(fFloatValue);
            }
        }
    }

    public class c implements jjh.e {
        public final /* synthetic */ boolean a;

        public c(boolean z) {
            this.a = z;
        }

        /* JADX WARN: Code duplicated, block: B:22:0x0080  */
        /* JADX WARN: Code duplicated, block: B:33:0x00a3  */
        @Override // jjh.e
        public vth onApplyWindowInsets(View view, vth vthVar, jjh.f fVar) {
            boolean z;
            yr7 insets = vthVar.getInsets(vth.m.systemBars());
            yr7 insets2 = vthVar.getInsets(vth.m.mandatorySystemGestures());
            BottomSheetBehavior.this.C = insets.b;
            boolean zIsLayoutRtl = jjh.isLayoutRtl(view);
            int paddingBottom = view.getPaddingBottom();
            int paddingLeft = view.getPaddingLeft();
            int paddingRight = view.getPaddingRight();
            if (BottomSheetBehavior.this.u) {
                BottomSheetBehavior.this.B = vthVar.getSystemWindowInsetBottom();
                paddingBottom = fVar.d + BottomSheetBehavior.this.B;
            }
            if (BottomSheetBehavior.this.v) {
                paddingLeft = (zIsLayoutRtl ? fVar.c : fVar.a) + insets.a;
            }
            if (BottomSheetBehavior.this.w) {
                paddingRight = (zIsLayoutRtl ? fVar.a : fVar.c) + insets.c;
            }
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
            boolean z2 = true;
            if (BottomSheetBehavior.this.y) {
                int i = marginLayoutParams.leftMargin;
                int i2 = insets.a;
                if (i != i2) {
                    marginLayoutParams.leftMargin = i2;
                    z = true;
                } else {
                    z = false;
                }
            } else {
                z = false;
            }
            if (BottomSheetBehavior.this.z) {
                int i3 = marginLayoutParams.rightMargin;
                int i4 = insets.c;
                if (i3 != i4) {
                    marginLayoutParams.rightMargin = i4;
                    z = true;
                }
            }
            if (BottomSheetBehavior.this.A) {
                int i5 = marginLayoutParams.topMargin;
                int i6 = insets.b;
                if (i5 != i6) {
                    marginLayoutParams.topMargin = i6;
                } else {
                    z2 = z;
                }
            } else {
                z2 = z;
            }
            if (z2) {
                view.setLayoutParams(marginLayoutParams);
            }
            view.setPadding(paddingLeft, view.getPaddingTop(), paddingRight, paddingBottom);
            if (this.a) {
                BottomSheetBehavior.this.s = insets2.d;
            }
            if (BottomSheetBehavior.this.u || this.a) {
                BottomSheetBehavior.this.updatePeekHeight(false);
            }
            return vthVar;
        }
    }

    public class d extends ggh.c {
        public long a;

        public d() {
        }

        private boolean releasedLow(@kya View view) {
            int top = view.getTop();
            BottomSheetBehavior bottomSheetBehavior = BottomSheetBehavior.this;
            return top > (bottomSheetBehavior.a0 + bottomSheetBehavior.getExpandedOffset()) / 2;
        }

        @Override // ggh.c
        public int clampViewPositionHorizontal(@kya View view, int i, int i2) {
            return view.getLeft();
        }

        @Override // ggh.c
        public int clampViewPositionVertical(@kya View view, int i, int i2) {
            return hq9.clamp(i, BottomSheetBehavior.this.getExpandedOffset(), getViewVerticalDragRange(view));
        }

        @Override // ggh.c
        public int getViewVerticalDragRange(@kya View view) {
            return BottomSheetBehavior.this.canBeHiddenByDragging() ? BottomSheetBehavior.this.a0 : BottomSheetBehavior.this.M;
        }

        @Override // ggh.c
        public void onViewDragStateChanged(int i) {
            if (i == 1 && BottomSheetBehavior.this.Q) {
                BottomSheetBehavior.this.y(1);
            }
        }

        @Override // ggh.c
        public void onViewPositionChanged(@kya View view, int i, int i2, int i3, int i4) {
            BottomSheetBehavior.this.t(i2);
        }

        /* JADX WARN: Code duplicated, block: B:39:0x00ad  */
        /* JADX WARN: Code duplicated, block: B:6:0x0010  */
        @Override // ggh.c
        public void onViewReleased(@kya View view, float f, float f2) {
            int i = 6;
            if (f2 >= 0.0f) {
                BottomSheetBehavior bottomSheetBehavior = BottomSheetBehavior.this;
                if (bottomSheetBehavior.O && bottomSheetBehavior.z(view, f2)) {
                    if ((Math.abs(f) < Math.abs(f2) && f2 > BottomSheetBehavior.this.j) || releasedLow(view)) {
                        i = 5;
                    } else if (BottomSheetBehavior.this.g || Math.abs(view.getTop() - BottomSheetBehavior.this.getExpandedOffset()) < Math.abs(view.getTop() - BottomSheetBehavior.this.K)) {
                        i = 3;
                    }
                } else if (f2 == 0.0f || Math.abs(f) > Math.abs(f2)) {
                    int top = view.getTop();
                    if (!BottomSheetBehavior.this.g) {
                        BottomSheetBehavior bottomSheetBehavior2 = BottomSheetBehavior.this;
                        int i2 = bottomSheetBehavior2.K;
                        if (top < i2) {
                            if (top < Math.abs(top - bottomSheetBehavior2.M)) {
                                i = 3;
                            } else if (BottomSheetBehavior.this.shouldSkipHalfExpandedStateWhenDragging()) {
                                i = 4;
                            }
                        } else if (Math.abs(top - i2) >= Math.abs(top - BottomSheetBehavior.this.M) || BottomSheetBehavior.this.shouldSkipHalfExpandedStateWhenDragging()) {
                            i = 4;
                        }
                    } else if (Math.abs(top - BottomSheetBehavior.this.J) < Math.abs(top - BottomSheetBehavior.this.M)) {
                        i = 3;
                    } else {
                        i = 4;
                    }
                } else if (BottomSheetBehavior.this.g) {
                    i = 4;
                } else {
                    int top2 = view.getTop();
                    if (Math.abs(top2 - BottomSheetBehavior.this.K) >= Math.abs(top2 - BottomSheetBehavior.this.M) || BottomSheetBehavior.this.shouldSkipHalfExpandedStateWhenDragging()) {
                        i = 4;
                    }
                }
            } else if (BottomSheetBehavior.this.g) {
                i = 3;
            } else {
                int top3 = view.getTop();
                long jCurrentTimeMillis = System.currentTimeMillis() - this.a;
                if (BottomSheetBehavior.this.shouldSkipHalfExpandedStateWhenDragging()) {
                    BottomSheetBehavior bottomSheetBehavior3 = BottomSheetBehavior.this;
                    if (!bottomSheetBehavior3.shouldExpandOnUpwardDrag(jCurrentTimeMillis, (top3 * 100.0f) / bottomSheetBehavior3.a0)) {
                        i = 4;
                    }
                } else if (top3 <= BottomSheetBehavior.this.K) {
                }
                i = 3;
            }
            BottomSheetBehavior bottomSheetBehavior4 = BottomSheetBehavior.this;
            bottomSheetBehavior4.startSettling(view, i, bottomSheetBehavior4.shouldSkipSmoothAnimation());
        }

        @Override // ggh.c
        public boolean tryCaptureView(@kya View view, int i) {
            BottomSheetBehavior bottomSheetBehavior = BottomSheetBehavior.this;
            int i2 = bottomSheetBehavior.R;
            if (i2 == 1 || bottomSheetBehavior.i0) {
                return false;
            }
            if (i2 == 3 && bottomSheetBehavior.g0 == i) {
                WeakReference<View> weakReference = bottomSheetBehavior.d0;
                View view2 = weakReference != null ? weakReference.get() : null;
                if (view2 != null && view2.canScrollVertically(-1)) {
                    return false;
                }
            }
            this.a = System.currentTimeMillis();
            WeakReference<V> weakReference2 = BottomSheetBehavior.this.b0;
            return weakReference2 != null && weakReference2.get() == view;
        }
    }

    public class e implements q7 {
        public final /* synthetic */ int a;

        public e(int i) {
            this.a = i;
        }

        @Override // defpackage.q7
        public boolean perform(@kya View view, @l1b q7.a aVar) {
            BottomSheetBehavior.this.setState(this.a);
            return true;
        }
    }

    public static abstract class f {
        public void a(@kya View view) {
        }

        public abstract void onSlide(@kya View view, float f);

        public abstract void onStateChanged(@kya View view, int i);
    }

    @fpd({fpd.a.LIBRARY_GROUP})
    @Retention(RetentionPolicy.SOURCE)
    public @interface g {
    }

    @fpd({fpd.a.LIBRARY_GROUP})
    @Retention(RetentionPolicy.SOURCE)
    public @interface h {
    }

    @fpd({fpd.a.LIBRARY_GROUP})
    @Retention(RetentionPolicy.SOURCE)
    public @interface i {
    }

    public BottomSheetBehavior() {
        this.f = 0;
        this.g = true;
        this.h = false;
        this.q = -1;
        this.r = -1;
        this.G = new j(this, null);
        this.L = 0.5f;
        this.N = -1.0f;
        this.Q = true;
        this.R = 4;
        this.S = 4;
        this.X = 0.1f;
        this.e0 = new ArrayList<>();
        this.k0 = new SparseIntArray();
        this.l0 = new d();
    }

    private int addAccessibilityActionForState(View view, @tkf int i2, int i3) {
        return vfh.addAccessibilityAction(view, view.getResources().getString(i2), createAccessibilityViewCommandForState(i3));
    }

    private void calculateCollapsedOffset() {
        int iCalculatePeekHeight = calculatePeekHeight();
        if (this.g) {
            this.M = Math.max(this.a0 - iCalculatePeekHeight, this.J);
        } else {
            this.M = this.a0 - iCalculatePeekHeight;
        }
    }

    private void calculateHalfExpandedOffset() {
        this.K = (int) (this.a0 * (1.0f - this.L));
    }

    private int calculatePeekHeight() {
        int i2;
        if (this.l) {
            return Math.min(Math.max(this.m, this.a0 - ((this.Z * 9) / 16)), this.Y) + this.B;
        }
        return (this.t || this.u || (i2 = this.s) <= 0) ? this.k + this.B : Math.max(this.k, i2 + this.n);
    }

    private float calculateSlideOffsetWithTop(int i2) {
        float f2;
        float expandedOffset;
        int i3 = this.M;
        if (i2 > i3 || i3 == getExpandedOffset()) {
            int i4 = this.M;
            f2 = i4 - i2;
            expandedOffset = this.a0 - i4;
        } else {
            int i5 = this.M;
            f2 = i5 - i2;
            expandedOffset = i5 - getExpandedOffset();
        }
        return f2 / expandedOffset;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean canBeHiddenByDragging() {
        return isHideable() && isHideableWhenDragging();
    }

    private void clearAccessibilityAction(View view, int i2) {
        if (view == null) {
            return;
        }
        vfh.removeAccessibilityAction(view, 524288);
        vfh.removeAccessibilityAction(view, 262144);
        vfh.removeAccessibilityAction(view, 1048576);
        int i3 = this.k0.get(i2, -1);
        if (i3 != -1) {
            vfh.removeAccessibilityAction(view, i3);
            this.k0.delete(i2);
        }
    }

    private q7 createAccessibilityViewCommandForState(int i2) {
        return new e(i2);
    }

    private void createMaterialShapeDrawableIfNeeded(@kya Context context) {
        if (this.E == null) {
            return;
        }
        rp9 rp9Var = new rp9(this.E);
        this.o = rp9Var;
        rp9Var.initializeElevationOverlay(context);
        ColorStateList colorStateList = this.p;
        if (colorStateList != null) {
            this.o.setFillColor(colorStateList);
            return;
        }
        TypedValue typedValue = new TypedValue();
        context.getTheme().resolveAttribute(android.R.attr.colorBackground, typedValue, true);
        this.o.setTint(typedValue.data);
    }

    private void createShapeValueAnimator() {
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.H = valueAnimatorOfFloat;
        valueAnimatorOfFloat.setDuration(500L);
        this.H.addUpdateListener(new b());
    }

    @kya
    public static <V extends View> BottomSheetBehavior<V> from(@kya V v) {
        ViewGroup.LayoutParams layoutParams = v.getLayoutParams();
        if (!(layoutParams instanceof CoordinatorLayout.g)) {
            throw new IllegalArgumentException("The view is not a child of CoordinatorLayout");
        }
        CoordinatorLayout.c behavior = ((CoordinatorLayout.g) layoutParams).getBehavior();
        if (behavior instanceof BottomSheetBehavior) {
            return (BottomSheetBehavior) behavior;
        }
        throw new IllegalArgumentException("The view is not associated with BottomSheetBehavior");
    }

    private int getChildMeasureSpec(int i2, int i3, int i4, int i5) {
        int childMeasureSpec = ViewGroup.getChildMeasureSpec(i2, i3, i5);
        if (i4 == -1) {
            return childMeasureSpec;
        }
        int mode = View.MeasureSpec.getMode(childMeasureSpec);
        int size = View.MeasureSpec.getSize(childMeasureSpec);
        if (mode == 1073741824) {
            return View.MeasureSpec.makeMeasureSpec(Math.min(size, i4), 1073741824);
        }
        if (size != 0) {
            i4 = Math.min(size, i4);
        }
        return View.MeasureSpec.makeMeasureSpec(i4, Integer.MIN_VALUE);
    }

    private int getTopOffsetForState(int i2) {
        if (i2 == 3) {
            return getExpandedOffset();
        }
        if (i2 == 4) {
            return this.M;
        }
        if (i2 == 5) {
            return this.a0;
        }
        if (i2 == 6) {
            return this.K;
        }
        throw new IllegalArgumentException("Invalid state to get top offset: " + i2);
    }

    private float getYVelocity() {
        VelocityTracker velocityTracker = this.f0;
        if (velocityTracker == null) {
            return 0.0f;
        }
        velocityTracker.computeCurrentVelocity(1000, this.i);
        return this.f0.getYVelocity(this.g0);
    }

    private boolean isExpandedAndShouldRemoveCorners() {
        return this.R == 3 && (this.D || getExpandedOffset() == 0);
    }

    private boolean isLayouting(V v) {
        ViewParent parent = v.getParent();
        return parent != null && parent.isLayoutRequested() && vfh.isAttachedToWindow(v);
    }

    private void replaceAccessibilityActionForState(View view, i7.a aVar, int i2) {
        vfh.replaceAccessibilityAction(view, aVar, null, createAccessibilityViewCommandForState(i2));
    }

    private void reset() {
        this.g0 = -1;
        VelocityTracker velocityTracker = this.f0;
        if (velocityTracker != null) {
            velocityTracker.recycle();
            this.f0 = null;
        }
    }

    private void restoreOptionalState(@kya SavedState savedState) {
        int i2 = this.f;
        if (i2 == 0) {
            return;
        }
        if (i2 == -1 || (i2 & 1) == 1) {
            this.k = savedState.b;
        }
        if (i2 == -1 || (i2 & 2) == 2) {
            this.g = savedState.c;
        }
        if (i2 == -1 || (i2 & 4) == 4) {
            this.O = savedState.d;
        }
        if (i2 == -1 || (i2 & 8) == 8) {
            this.P = savedState.e;
        }
    }

    private void runAfterLayout(V v, Runnable runnable) {
        if (isLayouting(v)) {
            v.post(runnable);
        } else {
            runnable.run();
        }
    }

    private void setWindowInsetsListener(@kya View view) {
        boolean z = (Build.VERSION.SDK_INT < 29 || isGestureInsetBottomIgnored() || this.l) ? false : true;
        if (this.u || this.v || this.w || this.y || this.z || this.A || z) {
            jjh.doOnApplyWindowInsets(view, new c(z));
        }
    }

    private boolean shouldHandleDraggingWithHelper() {
        return this.T != null && (this.Q || this.R == 1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void startSettling(View view, int i2, boolean z) {
        int topOffsetForState = getTopOffsetForState(i2);
        ggh gghVar = this.T;
        if (gghVar == null || (!z ? gghVar.smoothSlideViewTo(view, view.getLeft(), topOffsetForState) : gghVar.settleCapturedViewAt(view.getLeft(), topOffsetForState))) {
            y(i2);
            return;
        }
        y(2);
        updateDrawableForTargetState(i2, true);
        this.G.c(i2);
    }

    private void updateAccessibilityActions() {
        WeakReference<V> weakReference = this.b0;
        if (weakReference != null) {
            updateAccessibilityActions(weakReference.get(), 0);
        }
        WeakReference<View> weakReference2 = this.c0;
        if (weakReference2 != null) {
            updateAccessibilityActions(weakReference2.get(), 1);
        }
    }

    private void updateDrawableForTargetState(int i2, boolean z) {
        boolean zIsExpandedAndShouldRemoveCorners;
        ValueAnimator valueAnimator;
        if (i2 == 2 || this.F == (zIsExpandedAndShouldRemoveCorners = isExpandedAndShouldRemoveCorners()) || this.o == null) {
            return;
        }
        this.F = zIsExpandedAndShouldRemoveCorners;
        if (!z || (valueAnimator = this.H) == null) {
            ValueAnimator valueAnimator2 = this.H;
            if (valueAnimator2 != null && valueAnimator2.isRunning()) {
                this.H.cancel();
            }
            this.o.setInterpolation(this.F ? 0.0f : 1.0f);
            return;
        }
        if (valueAnimator.isRunning()) {
            this.H.reverse();
            return;
        }
        float f2 = zIsExpandedAndShouldRemoveCorners ? 0.0f : 1.0f;
        this.H.setFloatValues(1.0f - f2, f2);
        this.H.start();
    }

    private void updateImportantForAccessibility(boolean z) {
        Map<View, Integer> map;
        WeakReference<V> weakReference = this.b0;
        if (weakReference == null) {
            return;
        }
        ViewParent parent = weakReference.get().getParent();
        if (parent instanceof CoordinatorLayout) {
            CoordinatorLayout coordinatorLayout = (CoordinatorLayout) parent;
            int childCount = coordinatorLayout.getChildCount();
            if (z) {
                if (this.j0 != null) {
                    return;
                } else {
                    this.j0 = new HashMap(childCount);
                }
            }
            for (int i2 = 0; i2 < childCount; i2++) {
                View childAt = coordinatorLayout.getChildAt(i2);
                if (childAt != this.b0.get()) {
                    if (z) {
                        this.j0.put(childAt, Integer.valueOf(childAt.getImportantForAccessibility()));
                        if (this.h) {
                            vfh.setImportantForAccessibility(childAt, 4);
                        }
                    } else if (this.h && (map = this.j0) != null && map.containsKey(childAt)) {
                        vfh.setImportantForAccessibility(childAt, this.j0.get(childAt).intValue());
                    }
                }
            }
            if (!z) {
                this.j0 = null;
            } else if (this.h) {
                this.b0.get().sendAccessibilityEvent(8);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void updatePeekHeight(boolean z) {
        V v;
        if (this.b0 != null) {
            calculateCollapsedOffset();
            if (this.R != 4 || (v = this.b0.get()) == null) {
                return;
            }
            if (z) {
                setState(4);
            } else {
                v.requestLayout();
            }
        }
    }

    public void addBottomSheetCallback(@kya f fVar) {
        if (this.e0.contains(fVar)) {
            return;
        }
        this.e0.add(fVar);
    }

    public float calculateSlideOffset() {
        WeakReference<V> weakReference = this.b0;
        if (weakReference == null || weakReference.get() == null) {
            return -1.0f;
        }
        return calculateSlideOffsetWithTop(this.b0.get().getTop());
    }

    @fpd({fpd.a.LIBRARY_GROUP})
    @mkh
    public void disableShapeAnimations() {
        this.H = null;
    }

    public int getExpandedOffset() {
        if (this.g) {
            return this.J;
        }
        return Math.max(this.I, this.x ? 0 : this.C);
    }

    @it5(from = 0.0d, to = 1.0d)
    public float getHalfExpandedRatio() {
        return this.L;
    }

    public float getHideFriction() {
        return this.X;
    }

    @fpd({fpd.a.LIBRARY_GROUP})
    public int getLastStableState() {
        return this.S;
    }

    @v1d
    public int getMaxHeight() {
        return this.r;
    }

    @v1d
    public int getMaxWidth() {
        return this.q;
    }

    public int getPeekHeight() {
        if (this.l) {
            return -1;
        }
        return this.k;
    }

    public int getSaveFlags() {
        return this.f;
    }

    public int getSignificantVelocityThreshold() {
        return this.j;
    }

    public boolean getSkipCollapsed() {
        return this.P;
    }

    public int getState() {
        return this.R;
    }

    public boolean isDraggable() {
        return this.Q;
    }

    public boolean isFitToContents() {
        return this.g;
    }

    public boolean isGestureInsetBottomIgnored() {
        return this.t;
    }

    public boolean isHideable() {
        return this.O;
    }

    @fpd({fpd.a.LIBRARY_GROUP})
    public boolean isHideableWhenDragging() {
        return true;
    }

    @fpd({fpd.a.LIBRARY_GROUP})
    public boolean isNestedScrollingCheckEnabled() {
        return true;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public void onAttachedToLayoutParams(@kya CoordinatorLayout.g gVar) {
        super.onAttachedToLayoutParams(gVar);
        this.b0 = null;
        this.T = null;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public void onDetachedFromLayoutParams() {
        super.onDetachedFromLayoutParams();
        this.b0 = null;
        this.T = null;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public boolean onInterceptTouchEvent(@kya CoordinatorLayout coordinatorLayout, @kya V v, @kya MotionEvent motionEvent) {
        ggh gghVar;
        if (!v.isShown() || !this.Q) {
            this.U = true;
            return false;
        }
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            reset();
        }
        if (this.f0 == null) {
            this.f0 = VelocityTracker.obtain();
        }
        this.f0.addMovement(motionEvent);
        if (actionMasked == 0) {
            int x = (int) motionEvent.getX();
            this.h0 = (int) motionEvent.getY();
            if (this.R != 2) {
                WeakReference<View> weakReference = this.d0;
                View view = weakReference != null ? weakReference.get() : null;
                if (view != null && coordinatorLayout.isPointInChildBounds(view, x, this.h0)) {
                    this.g0 = motionEvent.getPointerId(motionEvent.getActionIndex());
                    this.i0 = true;
                }
            }
            this.U = this.g0 == -1 && !coordinatorLayout.isPointInChildBounds(v, x, this.h0);
        } else if (actionMasked == 1 || actionMasked == 3) {
            this.i0 = false;
            this.g0 = -1;
            if (this.U) {
                this.U = false;
                return false;
            }
        }
        if (!this.U && (gghVar = this.T) != null && gghVar.shouldInterceptTouchEvent(motionEvent)) {
            return true;
        }
        WeakReference<View> weakReference2 = this.d0;
        View view2 = weakReference2 != null ? weakReference2.get() : null;
        return (actionMasked != 2 || view2 == null || this.U || this.R == 1 || coordinatorLayout.isPointInChildBounds(view2, (int) motionEvent.getX(), (int) motionEvent.getY()) || this.T == null || Math.abs(((float) this.h0) - motionEvent.getY()) <= ((float) this.T.getTouchSlop())) ? false : true;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public boolean onLayoutChild(@kya CoordinatorLayout coordinatorLayout, @kya V v, int i2) {
        if (vfh.getFitsSystemWindows(coordinatorLayout) && !vfh.getFitsSystemWindows(v)) {
            v.setFitsSystemWindows(true);
        }
        if (this.b0 == null) {
            this.m = coordinatorLayout.getResources().getDimensionPixelSize(R.dimen.design_bottom_sheet_peek_height_min);
            setWindowInsetsListener(v);
            vfh.setWindowInsetsAnimationCallback(v, new zr7(v));
            this.b0 = new WeakReference<>(v);
            rp9 rp9Var = this.o;
            if (rp9Var != null) {
                vfh.setBackground(v, rp9Var);
                rp9 rp9Var2 = this.o;
                float elevation = this.N;
                if (elevation == -1.0f) {
                    elevation = vfh.getElevation(v);
                }
                rp9Var2.setElevation(elevation);
            } else {
                ColorStateList colorStateList = this.p;
                if (colorStateList != null) {
                    vfh.setBackgroundTintList(v, colorStateList);
                }
            }
            updateAccessibilityActions();
            if (vfh.getImportantForAccessibility(v) == 0) {
                vfh.setImportantForAccessibility(v, 1);
            }
        }
        if (this.T == null) {
            this.T = ggh.create(coordinatorLayout, this.l0);
        }
        int top = v.getTop();
        coordinatorLayout.onLayoutChild(v, i2);
        this.Z = coordinatorLayout.getWidth();
        this.a0 = coordinatorLayout.getHeight();
        int height = v.getHeight();
        this.Y = height;
        int i3 = this.a0;
        int i4 = i3 - height;
        int i5 = this.C;
        if (i4 < i5) {
            if (this.x) {
                this.Y = i3;
            } else {
                this.Y = i3 - i5;
            }
        }
        this.J = Math.max(0, i3 - this.Y);
        calculateHalfExpandedOffset();
        calculateCollapsedOffset();
        int i6 = this.R;
        if (i6 == 3) {
            vfh.offsetTopAndBottom(v, getExpandedOffset());
        } else if (i6 == 6) {
            vfh.offsetTopAndBottom(v, this.K);
        } else if (this.O && i6 == 5) {
            vfh.offsetTopAndBottom(v, this.a0);
        } else if (i6 == 4) {
            vfh.offsetTopAndBottom(v, this.M);
        } else if (i6 == 1 || i6 == 2) {
            vfh.offsetTopAndBottom(v, top - v.getTop());
        }
        updateDrawableForTargetState(this.R, false);
        this.d0 = new WeakReference<>(u(v));
        for (int i7 = 0; i7 < this.e0.size(); i7++) {
            this.e0.get(i7).a(v);
        }
        return true;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public boolean onMeasureChild(@kya CoordinatorLayout coordinatorLayout, @kya V v, int i2, int i3, int i4, int i5) {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) v.getLayoutParams();
        v.measure(getChildMeasureSpec(i2, coordinatorLayout.getPaddingLeft() + coordinatorLayout.getPaddingRight() + marginLayoutParams.leftMargin + marginLayoutParams.rightMargin + i3, this.q, marginLayoutParams.width), getChildMeasureSpec(i4, coordinatorLayout.getPaddingTop() + coordinatorLayout.getPaddingBottom() + marginLayoutParams.topMargin + marginLayoutParams.bottomMargin + i5, this.r, marginLayoutParams.height));
        return true;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public boolean onNestedPreFling(@kya CoordinatorLayout coordinatorLayout, @kya V v, @kya View view, float f2, float f3) {
        WeakReference<View> weakReference;
        if (isNestedScrollingCheckEnabled() && (weakReference = this.d0) != null && view == weakReference.get()) {
            return this.R != 3 || super.onNestedPreFling(coordinatorLayout, v, view, f2, f3);
        }
        return false;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public void onNestedPreScroll(@kya CoordinatorLayout coordinatorLayout, @kya V v, @kya View view, int i2, int i3, @kya int[] iArr, int i4) {
        if (i4 == 1) {
            return;
        }
        WeakReference<View> weakReference = this.d0;
        View view2 = weakReference != null ? weakReference.get() : null;
        if (!isNestedScrollingCheckEnabled() || view == view2) {
            int top = v.getTop();
            int i5 = top - i3;
            if (i3 > 0) {
                if (i5 < getExpandedOffset()) {
                    int expandedOffset = top - getExpandedOffset();
                    iArr[1] = expandedOffset;
                    vfh.offsetTopAndBottom(v, -expandedOffset);
                    y(3);
                } else {
                    if (!this.Q) {
                        return;
                    }
                    iArr[1] = i3;
                    vfh.offsetTopAndBottom(v, -i3);
                    y(1);
                }
            } else if (i3 < 0 && !view.canScrollVertically(-1)) {
                if (i5 > this.M && !canBeHiddenByDragging()) {
                    int i6 = top - this.M;
                    iArr[1] = i6;
                    vfh.offsetTopAndBottom(v, -i6);
                    y(4);
                } else {
                    if (!this.Q) {
                        return;
                    }
                    iArr[1] = i3;
                    vfh.offsetTopAndBottom(v, -i3);
                    y(1);
                }
            }
            t(v.getTop());
            this.V = i3;
            this.W = true;
        }
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public void onNestedScroll(@kya CoordinatorLayout coordinatorLayout, @kya V v, @kya View view, int i2, int i3, int i4, int i5, int i6, @kya int[] iArr) {
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public void onRestoreInstanceState(@kya CoordinatorLayout coordinatorLayout, @kya V v, @kya Parcelable parcelable) {
        SavedState savedState = (SavedState) parcelable;
        super.onRestoreInstanceState(coordinatorLayout, v, savedState.getSuperState());
        restoreOptionalState(savedState);
        int i2 = savedState.a;
        if (i2 == 1 || i2 == 2) {
            this.R = 4;
            this.S = 4;
        } else {
            this.R = i2;
            this.S = i2;
        }
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    @kya
    public Parcelable onSaveInstanceState(@kya CoordinatorLayout coordinatorLayout, @kya V v) {
        return new SavedState(super.onSaveInstanceState(coordinatorLayout, v), (BottomSheetBehavior<?>) this);
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public boolean onStartNestedScroll(@kya CoordinatorLayout coordinatorLayout, @kya V v, @kya View view, @kya View view2, int i2, int i3) {
        this.V = 0;
        this.W = false;
        return (i2 & 2) != 0;
    }

    /* JADX WARN: Code duplicated, block: B:48:0x0092  */
    /* JADX WARN: Code duplicated, block: B:51:0x00a9  */
    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public void onStopNestedScroll(@kya CoordinatorLayout coordinatorLayout, @kya V v, @kya View view, int i2) {
        WeakReference<View> weakReference;
        int i3 = 3;
        if (v.getTop() == getExpandedOffset()) {
            y(3);
            return;
        }
        if (!isNestedScrollingCheckEnabled() || ((weakReference = this.d0) != null && view == weakReference.get() && this.W)) {
            if (this.V > 0) {
                if (!this.g && v.getTop() > this.K) {
                    i3 = 6;
                }
            } else if (this.O && z(v, getYVelocity())) {
                i3 = 5;
            } else if (this.V == 0) {
                int top = v.getTop();
                if (!this.g) {
                    int i4 = this.K;
                    if (top < i4) {
                        if (top >= Math.abs(top - this.M)) {
                            if (shouldSkipHalfExpandedStateWhenDragging()) {
                                i3 = 4;
                            } else {
                                i3 = 6;
                            }
                        }
                    } else if (Math.abs(top - i4) < Math.abs(top - this.M)) {
                        i3 = 6;
                    } else {
                        i3 = 4;
                    }
                } else if (Math.abs(top - this.J) >= Math.abs(top - this.M)) {
                    i3 = 4;
                }
            } else {
                if (!this.g) {
                    int top2 = v.getTop();
                    if (Math.abs(top2 - this.K) < Math.abs(top2 - this.M)) {
                        i3 = 6;
                    }
                }
                i3 = 4;
            }
            startSettling(v, i3, false);
            this.W = false;
        }
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public boolean onTouchEvent(@kya CoordinatorLayout coordinatorLayout, @kya V v, @kya MotionEvent motionEvent) {
        if (!v.isShown()) {
            return false;
        }
        int actionMasked = motionEvent.getActionMasked();
        if (this.R == 1 && actionMasked == 0) {
            return true;
        }
        if (shouldHandleDraggingWithHelper()) {
            this.T.processTouchEvent(motionEvent);
        }
        if (actionMasked == 0) {
            reset();
        }
        if (this.f0 == null) {
            this.f0 = VelocityTracker.obtain();
        }
        this.f0.addMovement(motionEvent);
        if (shouldHandleDraggingWithHelper() && actionMasked == 2 && !this.U && Math.abs(this.h0 - motionEvent.getY()) > this.T.getTouchSlop()) {
            this.T.captureChildView(v, motionEvent.getPointerId(motionEvent.getActionIndex()));
        }
        return !this.U;
    }

    public void removeBottomSheetCallback(@kya f fVar) {
        this.e0.remove(fVar);
    }

    @Deprecated
    public void setBottomSheetCallback(f fVar) {
        Log.w(z0, "BottomSheetBehavior now supports multiple callbacks. `setBottomSheetCallback()` removes all existing callbacks, including ones set internally by library authors, which may result in unintended behavior. This may change in the future. Please use `addBottomSheetCallback()` and `removeBottomSheetCallback()` instead to set your own callbacks.");
        this.e0.clear();
        if (fVar != null) {
            this.e0.add(fVar);
        }
    }

    public void setDraggable(boolean z) {
        this.Q = z;
    }

    public void setExpandedOffset(int i2) {
        if (i2 < 0) {
            throw new IllegalArgumentException("offset must be greater than or equal to 0");
        }
        this.I = i2;
        updateDrawableForTargetState(this.R, true);
    }

    public void setFitToContents(boolean z) {
        if (this.g == z) {
            return;
        }
        this.g = z;
        if (this.b0 != null) {
            calculateCollapsedOffset();
        }
        y((this.g && this.R == 6) ? 3 : this.R);
        updateDrawableForTargetState(this.R, true);
        updateAccessibilityActions();
    }

    public void setGestureInsetBottomIgnored(boolean z) {
        this.t = z;
    }

    public void setHalfExpandedRatio(@it5(from = 0.0d, fromInclusive = false, to = 1.0d, toInclusive = false) float f2) {
        if (f2 <= 0.0f || f2 >= 1.0f) {
            throw new IllegalArgumentException("ratio must be a float value between 0 and 1");
        }
        this.L = f2;
        if (this.b0 != null) {
            calculateHalfExpandedOffset();
        }
    }

    public void setHideFriction(float f2) {
        this.X = f2;
    }

    public void setHideable(boolean z) {
        if (this.O != z) {
            this.O = z;
            if (!z && this.R == 5) {
                setState(4);
            }
            updateAccessibilityActions();
        }
    }

    @fpd({fpd.a.LIBRARY_GROUP})
    public void setHideableInternal(boolean z) {
        this.O = z;
    }

    public void setMaxHeight(@v1d int i2) {
        this.r = i2;
    }

    public void setMaxWidth(@v1d int i2) {
        this.q = i2;
    }

    public void setPeekHeight(int i2) {
        setPeekHeight(i2, false);
    }

    public void setSaveFlags(int i2) {
        this.f = i2;
    }

    public void setSignificantVelocityThreshold(int i2) {
        this.j = i2;
    }

    public void setSkipCollapsed(boolean z) {
        this.P = z;
    }

    public void setState(int i2) {
        if (i2 == 1 || i2 == 2) {
            StringBuilder sb = new StringBuilder();
            sb.append("STATE_");
            sb.append(i2 == 1 ? "DRAGGING" : "SETTLING");
            sb.append(" should not be set externally.");
            throw new IllegalArgumentException(sb.toString());
        }
        if (!this.O && i2 == 5) {
            Log.w(z0, "Cannot set state: " + i2);
            return;
        }
        int i3 = (i2 == 6 && this.g && getTopOffsetForState(i2) <= this.J) ? 3 : i2;
        WeakReference<V> weakReference = this.b0;
        if (weakReference == null || weakReference.get() == null) {
            y(i2);
        } else {
            V v = this.b0.get();
            runAfterLayout(v, new a(v, i3));
        }
    }

    public void setUpdateImportantForAccessibilityOnSiblings(boolean z) {
        this.h = z;
    }

    @fpd({fpd.a.LIBRARY_GROUP})
    public boolean shouldExpandOnUpwardDrag(long j2, @it5(from = 0.0d, to = za2.b) float f2) {
        return false;
    }

    @fpd({fpd.a.LIBRARY_GROUP})
    public boolean shouldSkipHalfExpandedStateWhenDragging() {
        return false;
    }

    @fpd({fpd.a.LIBRARY_GROUP})
    public boolean shouldSkipSmoothAnimation() {
        return true;
    }

    public void t(int i2) {
        V v = this.b0.get();
        if (v == null || this.e0.isEmpty()) {
            return;
        }
        float fCalculateSlideOffsetWithTop = calculateSlideOffsetWithTop(i2);
        for (int i3 = 0; i3 < this.e0.size(); i3++) {
            this.e0.get(i3).onSlide(v, fCalculateSlideOffsetWithTop);
        }
    }

    @l1b
    @mkh
    public View u(View view) {
        if (view.getVisibility() != 0) {
            return null;
        }
        if (vfh.isNestedScrollingEnabled(view)) {
            return view;
        }
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            int childCount = viewGroup.getChildCount();
            for (int i2 = 0; i2 < childCount; i2++) {
                View viewU = u(viewGroup.getChildAt(i2));
                if (viewU != null) {
                    return viewU;
                }
            }
        }
        return null;
    }

    public rp9 v() {
        return this.o;
    }

    @mkh
    public int w() {
        return this.m;
    }

    public void x(@l1b View view) {
        WeakReference<View> weakReference;
        if (view != null || (weakReference = this.c0) == null) {
            this.c0 = new WeakReference<>(view);
            updateAccessibilityActions(view, 1);
        } else {
            clearAccessibilityAction(weakReference.get(), 1);
            this.c0 = null;
        }
    }

    public void y(int i2) {
        V v;
        if (this.R == i2) {
            return;
        }
        this.R = i2;
        if (i2 == 4 || i2 == 3 || i2 == 6 || (this.O && i2 == 5)) {
            this.S = i2;
        }
        WeakReference<V> weakReference = this.b0;
        if (weakReference == null || (v = weakReference.get()) == null) {
            return;
        }
        if (i2 == 3) {
            updateImportantForAccessibility(true);
        } else if (i2 == 6 || i2 == 5 || i2 == 4) {
            updateImportantForAccessibility(false);
        }
        updateDrawableForTargetState(i2, true);
        for (int i3 = 0; i3 < this.e0.size(); i3++) {
            this.e0.get(i3).onStateChanged(v, i2);
        }
        updateAccessibilityActions();
    }

    public boolean z(@kya View view, float f2) {
        if (this.P) {
            return true;
        }
        if (isHideableWhenDragging() && view.getTop() >= this.M) {
            return Math.abs((((float) view.getTop()) + (f2 * this.X)) - ((float) this.M)) / ((float) calculatePeekHeight()) > 0.5f;
        }
        return false;
    }

    public class j {
        public int a;
        public boolean b;
        public final Runnable c;

        public class a implements Runnable {
            public a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                j.this.b = false;
                ggh gghVar = BottomSheetBehavior.this.T;
                if (gghVar != null && gghVar.continueSettling(true)) {
                    j jVar = j.this;
                    jVar.c(jVar.a);
                    return;
                }
                j jVar2 = j.this;
                BottomSheetBehavior bottomSheetBehavior = BottomSheetBehavior.this;
                if (bottomSheetBehavior.R == 2) {
                    bottomSheetBehavior.y(jVar2.a);
                }
            }
        }

        private j() {
            this.c = new a();
        }

        public void c(int i) {
            WeakReference<V> weakReference = BottomSheetBehavior.this.b0;
            if (weakReference == null || weakReference.get() == null) {
                return;
            }
            this.a = i;
            if (this.b) {
                return;
            }
            vfh.postOnAnimation(BottomSheetBehavior.this.b0.get(), this.c);
            this.b = true;
        }

        public /* synthetic */ j(BottomSheetBehavior bottomSheetBehavior, a aVar) {
            this();
        }
    }

    public final void setPeekHeight(int i2, boolean z) {
        if (i2 == -1) {
            if (this.l) {
                return;
            } else {
                this.l = true;
            }
        } else {
            if (!this.l && this.k == i2) {
                return;
            }
            this.l = false;
            this.k = Math.max(0, i2);
        }
        updatePeekHeight(z);
    }

    private void updateAccessibilityActions(View view, int i2) {
        if (view == null) {
            return;
        }
        clearAccessibilityAction(view, i2);
        if (!this.g && this.R != 6) {
            this.k0.put(i2, addAccessibilityActionForState(view, R.string.bottomsheet_action_expand_halfway, 6));
        }
        if (this.O && isHideableWhenDragging() && this.R != 5) {
            replaceAccessibilityActionForState(view, i7.a.z, 5);
        }
        int i3 = this.R;
        if (i3 == 3) {
            replaceAccessibilityActionForState(view, i7.a.y, this.g ? 4 : 6);
            return;
        }
        if (i3 == 4) {
            replaceAccessibilityActionForState(view, i7.a.x, this.g ? 3 : 6);
        } else {
            if (i3 != 6) {
                return;
            }
            replaceAccessibilityActionForState(view, i7.a.y, 4);
            replaceAccessibilityActionForState(view, i7.a.x, 3);
        }
    }

    public BottomSheetBehavior(@kya Context context, @l1b AttributeSet attributeSet) {
        int i2;
        super(context, attributeSet);
        this.f = 0;
        this.g = true;
        this.h = false;
        this.q = -1;
        this.r = -1;
        this.G = new j(this, null);
        this.L = 0.5f;
        this.N = -1.0f;
        this.Q = true;
        this.R = 4;
        this.S = 4;
        this.X = 0.1f;
        this.e0 = new ArrayList<>();
        this.k0 = new SparseIntArray();
        this.l0 = new d();
        this.n = context.getResources().getDimensionPixelSize(R.dimen.mtrl_min_touch_target_size);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R.styleable.BottomSheetBehavior_Layout);
        if (typedArrayObtainStyledAttributes.hasValue(R.styleable.BottomSheetBehavior_Layout_backgroundTint)) {
            this.p = qp9.getColorStateList(context, typedArrayObtainStyledAttributes, R.styleable.BottomSheetBehavior_Layout_backgroundTint);
        }
        if (typedArrayObtainStyledAttributes.hasValue(R.styleable.BottomSheetBehavior_Layout_shapeAppearance)) {
            this.E = mpe.builder(context, attributeSet, R.attr.bottomSheetStyle, H0).build();
        }
        createMaterialShapeDrawableIfNeeded(context);
        createShapeValueAnimator();
        this.N = typedArrayObtainStyledAttributes.getDimension(R.styleable.BottomSheetBehavior_Layout_android_elevation, -1.0f);
        if (typedArrayObtainStyledAttributes.hasValue(R.styleable.BottomSheetBehavior_Layout_android_maxWidth)) {
            setMaxWidth(typedArrayObtainStyledAttributes.getDimensionPixelSize(R.styleable.BottomSheetBehavior_Layout_android_maxWidth, -1));
        }
        if (typedArrayObtainStyledAttributes.hasValue(R.styleable.BottomSheetBehavior_Layout_android_maxHeight)) {
            setMaxHeight(typedArrayObtainStyledAttributes.getDimensionPixelSize(R.styleable.BottomSheetBehavior_Layout_android_maxHeight, -1));
        }
        TypedValue typedValuePeekValue = typedArrayObtainStyledAttributes.peekValue(R.styleable.BottomSheetBehavior_Layout_behavior_peekHeight);
        if (typedValuePeekValue != null && (i2 = typedValuePeekValue.data) == -1) {
            setPeekHeight(i2);
        } else {
            setPeekHeight(typedArrayObtainStyledAttributes.getDimensionPixelSize(R.styleable.BottomSheetBehavior_Layout_behavior_peekHeight, -1));
        }
        setHideable(typedArrayObtainStyledAttributes.getBoolean(R.styleable.BottomSheetBehavior_Layout_behavior_hideable, false));
        setGestureInsetBottomIgnored(typedArrayObtainStyledAttributes.getBoolean(R.styleable.BottomSheetBehavior_Layout_gestureInsetBottomIgnored, false));
        setFitToContents(typedArrayObtainStyledAttributes.getBoolean(R.styleable.BottomSheetBehavior_Layout_behavior_fitToContents, true));
        setSkipCollapsed(typedArrayObtainStyledAttributes.getBoolean(R.styleable.BottomSheetBehavior_Layout_behavior_skipCollapsed, false));
        setDraggable(typedArrayObtainStyledAttributes.getBoolean(R.styleable.BottomSheetBehavior_Layout_behavior_draggable, true));
        setSaveFlags(typedArrayObtainStyledAttributes.getInt(R.styleable.BottomSheetBehavior_Layout_behavior_saveFlags, 0));
        setHalfExpandedRatio(typedArrayObtainStyledAttributes.getFloat(R.styleable.BottomSheetBehavior_Layout_behavior_halfExpandedRatio, 0.5f));
        TypedValue typedValuePeekValue2 = typedArrayObtainStyledAttributes.peekValue(R.styleable.BottomSheetBehavior_Layout_behavior_expandedOffset);
        if (typedValuePeekValue2 != null && typedValuePeekValue2.type == 16) {
            setExpandedOffset(typedValuePeekValue2.data);
        } else {
            setExpandedOffset(typedArrayObtainStyledAttributes.getDimensionPixelOffset(R.styleable.BottomSheetBehavior_Layout_behavior_expandedOffset, 0));
        }
        setSignificantVelocityThreshold(typedArrayObtainStyledAttributes.getInt(R.styleable.BottomSheetBehavior_Layout_behavior_significantVelocityThreshold, 500));
        this.u = typedArrayObtainStyledAttributes.getBoolean(R.styleable.BottomSheetBehavior_Layout_paddingBottomSystemWindowInsets, false);
        this.v = typedArrayObtainStyledAttributes.getBoolean(R.styleable.BottomSheetBehavior_Layout_paddingLeftSystemWindowInsets, false);
        this.w = typedArrayObtainStyledAttributes.getBoolean(R.styleable.BottomSheetBehavior_Layout_paddingRightSystemWindowInsets, false);
        this.x = typedArrayObtainStyledAttributes.getBoolean(R.styleable.BottomSheetBehavior_Layout_paddingTopSystemWindowInsets, true);
        this.y = typedArrayObtainStyledAttributes.getBoolean(R.styleable.BottomSheetBehavior_Layout_marginLeftSystemWindowInsets, false);
        this.z = typedArrayObtainStyledAttributes.getBoolean(R.styleable.BottomSheetBehavior_Layout_marginRightSystemWindowInsets, false);
        this.A = typedArrayObtainStyledAttributes.getBoolean(R.styleable.BottomSheetBehavior_Layout_marginTopSystemWindowInsets, false);
        this.D = typedArrayObtainStyledAttributes.getBoolean(R.styleable.BottomSheetBehavior_Layout_shouldRemoveExpandedCorners, true);
        typedArrayObtainStyledAttributes.recycle();
        this.i = ViewConfiguration.get(context).getScaledMaximumFlingVelocity();
    }
}
