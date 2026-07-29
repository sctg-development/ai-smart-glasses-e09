package com.google.android.material.sidesheet;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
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
import defpackage.cte;
import defpackage.fpd;
import defpackage.ggh;
import defpackage.hq9;
import defpackage.i7;
import defpackage.kya;
import defpackage.l1b;
import defpackage.me7;
import defpackage.mpe;
import defpackage.ore;
import defpackage.q7;
import defpackage.qp9;
import defpackage.qre;
import defpackage.rp9;
import defpackage.vfh;
import defpackage.wrd;
import java.lang.ref.WeakReference;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Set;

/* JADX INFO: loaded from: classes4.dex */
public class SideSheetBehavior<V extends View> extends CoordinatorLayout.c<V> implements ore<cte> {
    public static final int D = 500;
    public static final float E = 0.5f;
    public static final float F = 0.1f;
    public static final int G = -1;

    @kya
    public final Set<cte> A;
    public final ggh.c B;
    public qre f;
    public float g;

    @l1b
    public rp9 h;

    @l1b
    public ColorStateList i;
    public mpe j;
    public final SideSheetBehavior<V>.b k;
    public float l;
    public boolean m;
    public int n;
    public int o;

    @l1b
    public ggh p;
    public boolean q;
    public float r;
    public int s;
    public int t;
    public int u;

    @l1b
    public WeakReference<V> v;

    @l1b
    public WeakReference<View> w;

    @me7
    public int x;

    @l1b
    public VelocityTracker y;
    public int z;
    public static final int C = R.string.side_sheet_accessibility_pane_title;
    public static final int H = R.style.Widget_Material3_SideSheet;

    public static class SavedState extends AbsSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = new a();
        public final int a;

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
        }

        public SavedState(@kya Parcel parcel, ClassLoader classLoader) {
            super(parcel, classLoader);
            this.a = parcel.readInt();
        }

        public SavedState(Parcelable parcelable, @kya SideSheetBehavior<?> sideSheetBehavior) {
            super(parcelable);
            this.a = sideSheetBehavior.n;
        }
    }

    public class a extends ggh.c {
        public a() {
        }

        @Override // ggh.c
        public int clampViewPositionHorizontal(@kya View view, int i, int i2) {
            return hq9.clamp(i, SideSheetBehavior.this.getExpandedOffset(), SideSheetBehavior.this.t);
        }

        @Override // ggh.c
        public int clampViewPositionVertical(@kya View view, int i, int i2) {
            return view.getTop();
        }

        @Override // ggh.c
        public int getViewHorizontalDragRange(@kya View view) {
            return SideSheetBehavior.this.t;
        }

        @Override // ggh.c
        public void onViewDragStateChanged(int i) {
            if (i == 1 && SideSheetBehavior.this.m) {
                SideSheetBehavior.this.r(1);
            }
        }

        @Override // ggh.c
        public void onViewPositionChanged(@kya View view, int i, int i2, int i3, int i4) {
            ViewGroup.MarginLayoutParams marginLayoutParams;
            View coplanarSiblingView = SideSheetBehavior.this.getCoplanarSiblingView();
            if (coplanarSiblingView != null && (marginLayoutParams = (ViewGroup.MarginLayoutParams) coplanarSiblingView.getLayoutParams()) != null) {
                SideSheetBehavior.this.f.j(marginLayoutParams, view.getLeft(), view.getRight());
                coplanarSiblingView.setLayoutParams(marginLayoutParams);
            }
            SideSheetBehavior.this.dispatchOnSlide(view, i);
        }

        @Override // ggh.c
        public void onViewReleased(@kya View view, float f, float f2) {
            int iC = SideSheetBehavior.this.f.c(view, f, f2);
            SideSheetBehavior sideSheetBehavior = SideSheetBehavior.this;
            sideSheetBehavior.startSettling(view, iC, sideSheetBehavior.shouldSkipSmoothAnimation());
        }

        @Override // ggh.c
        public boolean tryCaptureView(@kya View view, int i) {
            return (SideSheetBehavior.this.n == 1 || SideSheetBehavior.this.v == null || SideSheetBehavior.this.v.get() != view) ? false : true;
        }
    }

    public class b {
        public int a;
        public boolean b;
        public final Runnable c = new Runnable() { // from class: bte
            @Override // java.lang.Runnable
            public final void run() {
                this.a.lambda$new$0();
            }
        };

        public b() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$new$0() {
            this.b = false;
            if (SideSheetBehavior.this.p != null && SideSheetBehavior.this.p.continueSettling(true)) {
                b(this.a);
            } else if (SideSheetBehavior.this.n == 2) {
                SideSheetBehavior.this.r(this.a);
            }
        }

        public void b(int i) {
            if (SideSheetBehavior.this.v == null || SideSheetBehavior.this.v.get() == null) {
                return;
            }
            this.a = i;
            if (this.b) {
                return;
            }
            vfh.postOnAnimation((View) SideSheetBehavior.this.v.get(), this.c);
            this.b = true;
        }
    }

    public SideSheetBehavior() {
        this.k = new b();
        this.m = true;
        this.n = 5;
        this.o = 5;
        this.r = 0.1f;
        this.x = -1;
        this.A = new LinkedHashSet();
        this.B = new a();
    }

    private int calculateCurrentOffset(int i, V v) {
        int i2 = this.n;
        if (i2 == 1 || i2 == 2) {
            return i - this.f.f(v);
        }
        if (i2 == 3) {
            return 0;
        }
        if (i2 == 5) {
            return this.f.e();
        }
        throw new IllegalStateException("Unexpected value: " + this.n);
    }

    private float calculateDragDistance(float f, float f2) {
        return Math.abs(f - f2);
    }

    private void clearCoplanarSiblingView() {
        WeakReference<View> weakReference = this.w;
        if (weakReference != null) {
            weakReference.clear();
        }
        this.w = null;
    }

    private q7 createAccessibilityViewCommandForState(final int i) {
        return new q7() { // from class: ate
            @Override // defpackage.q7
            public final boolean perform(View view, q7.a aVar) {
                return this.a.lambda$createAccessibilityViewCommandForState$1(i, view, aVar);
            }
        };
    }

    private void createMaterialShapeDrawableIfNeeded(@kya Context context) {
        if (this.j == null) {
            return;
        }
        rp9 rp9Var = new rp9(this.j);
        this.h = rp9Var;
        rp9Var.initializeElevationOverlay(context);
        ColorStateList colorStateList = this.i;
        if (colorStateList != null) {
            this.h.setFillColor(colorStateList);
            return;
        }
        TypedValue typedValue = new TypedValue();
        context.getTheme().resolveAttribute(android.R.attr.colorBackground, typedValue, true);
        this.h.setTint(typedValue.data);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void dispatchOnSlide(@kya View view, int i) {
        if (this.A.isEmpty()) {
            return;
        }
        float fB = this.f.b(i);
        Iterator<cte> it = this.A.iterator();
        while (it.hasNext()) {
            it.next().onSlide(view, fB);
        }
    }

    private void ensureAccessibilityPaneTitleIsSet(View view) {
        if (vfh.getAccessibilityPaneTitle(view) == null) {
            vfh.setAccessibilityPaneTitle(view, view.getResources().getString(C));
        }
    }

    @kya
    public static <V extends View> SideSheetBehavior<V> from(@kya V v) {
        ViewGroup.LayoutParams layoutParams = v.getLayoutParams();
        if (!(layoutParams instanceof CoordinatorLayout.g)) {
            throw new IllegalArgumentException("The view is not a child of CoordinatorLayout");
        }
        CoordinatorLayout.c behavior = ((CoordinatorLayout.g) layoutParams).getBehavior();
        if (behavior instanceof SideSheetBehavior) {
            return (SideSheetBehavior) behavior;
        }
        throw new IllegalArgumentException("The view is not associated with SideSheetBehavior");
    }

    private int getChildMeasureSpec(int i, int i2, int i3, int i4) {
        int childMeasureSpec = ViewGroup.getChildMeasureSpec(i, i2, i4);
        if (i3 == -1) {
            return childMeasureSpec;
        }
        int mode = View.MeasureSpec.getMode(childMeasureSpec);
        int size = View.MeasureSpec.getSize(childMeasureSpec);
        if (mode == 1073741824) {
            return View.MeasureSpec.makeMeasureSpec(Math.min(size, i3), 1073741824);
        }
        if (size != 0) {
            i3 = Math.min(size, i3);
        }
        return View.MeasureSpec.makeMeasureSpec(i3, Integer.MIN_VALUE);
    }

    private int getDefaultSheetEdge() {
        return 0;
    }

    private boolean isDraggedFarEnough(@kya MotionEvent motionEvent) {
        return shouldHandleDraggingWithHelper() && calculateDragDistance((float) this.z, motionEvent.getX()) > ((float) this.p.getTouchSlop());
    }

    private boolean isLayingOut(@kya V v) {
        ViewParent parent = v.getParent();
        return parent != null && parent.isLayoutRequested() && vfh.isAttachedToWindow(v);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ boolean lambda$createAccessibilityViewCommandForState$1(int i, View view, q7.a aVar) {
        setState(i);
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$setState$0(int i) {
        V v = this.v.get();
        if (v != null) {
            startSettling(v, i, false);
        }
    }

    private void maybeAssignCoplanarSiblingViewBasedId(@kya CoordinatorLayout coordinatorLayout) {
        int i;
        View viewFindViewById;
        if (this.w != null || (i = this.x) == -1 || (viewFindViewById = coordinatorLayout.findViewById(i)) == null) {
            return;
        }
        this.w = new WeakReference<>(viewFindViewById);
    }

    private void replaceAccessibilityActionForState(V v, i7.a aVar, int i) {
        vfh.replaceAccessibilityAction(v, aVar, null, createAccessibilityViewCommandForState(i));
    }

    private void resetVelocity() {
        VelocityTracker velocityTracker = this.y;
        if (velocityTracker != null) {
            velocityTracker.recycle();
            this.y = null;
        }
    }

    private void runAfterLayout(@kya V v, Runnable runnable) {
        if (isLayingOut(v)) {
            v.post(runnable);
        } else {
            runnable.run();
        }
    }

    private void setSheetEdge(int i) {
        qre qreVar = this.f;
        if (qreVar == null || qreVar.g() != i) {
            if (i == 0) {
                this.f = new wrd(this);
                return;
            }
            throw new IllegalArgumentException("Invalid sheet edge position value: " + i + ". Must be 0");
        }
    }

    private boolean shouldHandleDraggingWithHelper() {
        return this.p != null && (this.m || this.n == 1);
    }

    private boolean shouldInterceptTouchEvent(@kya V v) {
        return (v.isShown() || vfh.getAccessibilityPaneTitle(v) != null) && this.m;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void startSettling(View view, int i, boolean z) {
        if (!this.f.h(view, i, z)) {
            r(i);
        } else {
            r(2);
            this.k.b(i);
        }
    }

    private void updateAccessibilityActions() {
        V v;
        WeakReference<V> weakReference = this.v;
        if (weakReference == null || (v = weakReference.get()) == null) {
            return;
        }
        vfh.removeAccessibilityAction(v, 262144);
        vfh.removeAccessibilityAction(v, 1048576);
        if (this.n != 5) {
            replaceAccessibilityActionForState(v, i7.a.z, 5);
        }
        if (this.n != 3) {
            replaceAccessibilityActionForState(v, i7.a.x, 3);
        }
    }

    private void updateSheetVisibility(@kya View view) {
        int i = this.n == 5 ? 4 : 0;
        if (view.getVisibility() != i) {
            view.setVisibility(i);
        }
    }

    public void expand() {
        setState(3);
    }

    @l1b
    public View getCoplanarSiblingView() {
        WeakReference<View> weakReference = this.w;
        if (weakReference != null) {
            return weakReference.get();
        }
        return null;
    }

    public int getExpandedOffset() {
        return this.f.d();
    }

    public float getHideFriction() {
        return this.r;
    }

    @fpd({fpd.a.LIBRARY_GROUP})
    public int getLastStableState() {
        return this.o;
    }

    public int getSignificantVelocityThreshold() {
        return 500;
    }

    @Override // defpackage.ore
    public int getState() {
        return this.n;
    }

    public void hide() {
        setState(5);
    }

    public boolean isDraggable() {
        return this.m;
    }

    public int k() {
        return this.s;
    }

    public float l() {
        return 0.5f;
    }

    public int m() {
        return this.u;
    }

    public int n(int i) {
        if (i == 3) {
            return getExpandedOffset();
        }
        if (i == 5) {
            return this.f.e();
        }
        throw new IllegalArgumentException("Invalid state to get outer edge offset: " + i);
    }

    public int o() {
        return this.t;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public void onAttachedToLayoutParams(@kya CoordinatorLayout.g gVar) {
        super.onAttachedToLayoutParams(gVar);
        this.v = null;
        this.p = null;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public void onDetachedFromLayoutParams() {
        super.onDetachedFromLayoutParams();
        this.v = null;
        this.p = null;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public boolean onInterceptTouchEvent(@kya CoordinatorLayout coordinatorLayout, @kya V v, @kya MotionEvent motionEvent) {
        ggh gghVar;
        if (!shouldInterceptTouchEvent(v)) {
            this.q = true;
            return false;
        }
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            resetVelocity();
        }
        if (this.y == null) {
            this.y = VelocityTracker.obtain();
        }
        this.y.addMovement(motionEvent);
        if (actionMasked == 0) {
            this.z = (int) motionEvent.getX();
        } else if ((actionMasked == 1 || actionMasked == 3) && this.q) {
            this.q = false;
            return false;
        }
        return (this.q || (gghVar = this.p) == null || !gghVar.shouldInterceptTouchEvent(motionEvent)) ? false : true;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public boolean onLayoutChild(@kya CoordinatorLayout coordinatorLayout, @kya V v, int i) {
        if (vfh.getFitsSystemWindows(coordinatorLayout) && !vfh.getFitsSystemWindows(v)) {
            v.setFitsSystemWindows(true);
        }
        if (this.v == null) {
            this.v = new WeakReference<>(v);
            rp9 rp9Var = this.h;
            if (rp9Var != null) {
                vfh.setBackground(v, rp9Var);
                rp9 rp9Var2 = this.h;
                float elevation = this.l;
                if (elevation == -1.0f) {
                    elevation = vfh.getElevation(v);
                }
                rp9Var2.setElevation(elevation);
            } else {
                ColorStateList colorStateList = this.i;
                if (colorStateList != null) {
                    vfh.setBackgroundTintList(v, colorStateList);
                }
            }
            updateSheetVisibility(v);
            updateAccessibilityActions();
            if (vfh.getImportantForAccessibility(v) == 0) {
                vfh.setImportantForAccessibility(v, 1);
            }
            ensureAccessibilityPaneTitleIsSet(v);
        }
        if (this.p == null) {
            this.p = ggh.create(coordinatorLayout, this.B);
        }
        int iF = this.f.f(v);
        coordinatorLayout.onLayoutChild(v, i);
        this.t = coordinatorLayout.getWidth();
        this.s = v.getWidth();
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) v.getLayoutParams();
        this.u = marginLayoutParams != null ? this.f.a(marginLayoutParams) : 0;
        vfh.offsetLeftAndRight(v, calculateCurrentOffset(iF, v));
        maybeAssignCoplanarSiblingViewBasedId(coordinatorLayout);
        for (cte cteVar : this.A) {
            if (cteVar instanceof cte) {
                cteVar.a(v);
            }
        }
        return true;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public boolean onMeasureChild(@kya CoordinatorLayout coordinatorLayout, @kya V v, int i, int i2, int i3, int i4) {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) v.getLayoutParams();
        v.measure(getChildMeasureSpec(i, coordinatorLayout.getPaddingLeft() + coordinatorLayout.getPaddingRight() + marginLayoutParams.leftMargin + marginLayoutParams.rightMargin + i2, -1, marginLayoutParams.width), getChildMeasureSpec(i3, coordinatorLayout.getPaddingTop() + coordinatorLayout.getPaddingBottom() + marginLayoutParams.topMargin + marginLayoutParams.bottomMargin + i4, -1, marginLayoutParams.height));
        return true;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public void onRestoreInstanceState(@kya CoordinatorLayout coordinatorLayout, @kya V v, @kya Parcelable parcelable) {
        SavedState savedState = (SavedState) parcelable;
        if (savedState.getSuperState() != null) {
            super.onRestoreInstanceState(coordinatorLayout, v, savedState.getSuperState());
        }
        int i = savedState.a;
        if (i == 1 || i == 2) {
            i = 5;
        }
        this.n = i;
        this.o = i;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    @kya
    public Parcelable onSaveInstanceState(@kya CoordinatorLayout coordinatorLayout, @kya V v) {
        return new SavedState(super.onSaveInstanceState(coordinatorLayout, v), (SideSheetBehavior<?>) this);
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public boolean onTouchEvent(@kya CoordinatorLayout coordinatorLayout, @kya V v, @kya MotionEvent motionEvent) {
        if (!v.isShown()) {
            return false;
        }
        int actionMasked = motionEvent.getActionMasked();
        if (this.n == 1 && actionMasked == 0) {
            return true;
        }
        if (shouldHandleDraggingWithHelper()) {
            this.p.processTouchEvent(motionEvent);
        }
        if (actionMasked == 0) {
            resetVelocity();
        }
        if (this.y == null) {
            this.y = VelocityTracker.obtain();
        }
        this.y.addMovement(motionEvent);
        if (shouldHandleDraggingWithHelper() && actionMasked == 2 && !this.q && isDraggedFarEnough(motionEvent)) {
            this.p.captureChildView(v, motionEvent.getPointerId(motionEvent.getActionIndex()));
        }
        return !this.q;
    }

    @l1b
    public ggh p() {
        return this.p;
    }

    public float q() {
        VelocityTracker velocityTracker = this.y;
        if (velocityTracker == null) {
            return 0.0f;
        }
        velocityTracker.computeCurrentVelocity(1000, this.g);
        return this.y.getXVelocity();
    }

    public void r(int i) {
        V v;
        if (this.n == i) {
            return;
        }
        this.n = i;
        if (i == 3 || i == 5) {
            this.o = i;
        }
        WeakReference<V> weakReference = this.v;
        if (weakReference == null || (v = weakReference.get()) == null) {
            return;
        }
        updateSheetVisibility(v);
        Iterator<cte> it = this.A.iterator();
        while (it.hasNext()) {
            it.next().onStateChanged(v, i);
        }
        updateAccessibilityActions();
    }

    public boolean s(@kya View view, float f) {
        return this.f.i(view, f);
    }

    public void setCoplanarSiblingView(@l1b View view) {
        this.x = -1;
        if (view == null) {
            clearCoplanarSiblingView();
            return;
        }
        this.w = new WeakReference<>(view);
        WeakReference<V> weakReference = this.v;
        if (weakReference != null) {
            V v = weakReference.get();
            if (vfh.isLaidOut(v)) {
                v.requestLayout();
            }
        }
    }

    public void setCoplanarSiblingViewId(@me7 int i) {
        this.x = i;
        clearCoplanarSiblingView();
        WeakReference<V> weakReference = this.v;
        if (weakReference != null) {
            V v = weakReference.get();
            if (i == -1 || !vfh.isLaidOut(v)) {
                return;
            }
            v.requestLayout();
        }
    }

    public void setDraggable(boolean z) {
        this.m = z;
    }

    public void setHideFriction(float f) {
        this.r = f;
    }

    @Override // defpackage.ore
    public void setState(final int i) {
        if (i == 1 || i == 2) {
            StringBuilder sb = new StringBuilder();
            sb.append("STATE_");
            sb.append(i == 1 ? "DRAGGING" : "SETTLING");
            sb.append(" should not be set externally.");
            throw new IllegalArgumentException(sb.toString());
        }
        WeakReference<V> weakReference = this.v;
        if (weakReference == null || weakReference.get() == null) {
            r(i);
        } else {
            runAfterLayout(this.v.get(), new Runnable() { // from class: zse
                @Override // java.lang.Runnable
                public final void run() {
                    this.a.lambda$setState$0(i);
                }
            });
        }
    }

    @fpd({fpd.a.LIBRARY_GROUP})
    public boolean shouldSkipSmoothAnimation() {
        return true;
    }

    @Override // defpackage.ore
    public void addCallback(@kya cte cteVar) {
        this.A.add(cteVar);
    }

    @Override // defpackage.ore
    public void removeCallback(@kya cte cteVar) {
        this.A.remove(cteVar);
    }

    public SideSheetBehavior(@kya Context context, @l1b AttributeSet attributeSet) {
        super(context, attributeSet);
        this.k = new b();
        this.m = true;
        this.n = 5;
        this.o = 5;
        this.r = 0.1f;
        this.x = -1;
        this.A = new LinkedHashSet();
        this.B = new a();
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R.styleable.SideSheetBehavior_Layout);
        if (typedArrayObtainStyledAttributes.hasValue(R.styleable.SideSheetBehavior_Layout_backgroundTint)) {
            this.i = qp9.getColorStateList(context, typedArrayObtainStyledAttributes, R.styleable.SideSheetBehavior_Layout_backgroundTint);
        }
        if (typedArrayObtainStyledAttributes.hasValue(R.styleable.SideSheetBehavior_Layout_shapeAppearance)) {
            this.j = mpe.builder(context, attributeSet, 0, H).build();
        }
        if (typedArrayObtainStyledAttributes.hasValue(R.styleable.SideSheetBehavior_Layout_coplanarSiblingViewId)) {
            setCoplanarSiblingViewId(typedArrayObtainStyledAttributes.getResourceId(R.styleable.SideSheetBehavior_Layout_coplanarSiblingViewId, -1));
        }
        createMaterialShapeDrawableIfNeeded(context);
        this.l = typedArrayObtainStyledAttributes.getDimension(R.styleable.SideSheetBehavior_Layout_android_elevation, -1.0f);
        setDraggable(typedArrayObtainStyledAttributes.getBoolean(R.styleable.SideSheetBehavior_Layout_behavior_draggable, true));
        typedArrayObtainStyledAttributes.recycle();
        setSheetEdge(getDefaultSheetEdge());
        this.g = ViewConfiguration.get(context).getScaledMaximumFlingVelocity();
    }
}
