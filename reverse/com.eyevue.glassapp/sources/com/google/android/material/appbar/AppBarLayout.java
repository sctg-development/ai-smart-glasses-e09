package com.google.android.material.appbar;

import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewOutlineProvider;
import android.view.animation.AnimationUtils;
import android.view.animation.Interpolator;
import android.widget.AbsListView;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.customview.view.AbsSavedState;
import com.google.android.material.R;
import defpackage.a64;
import defpackage.fpd;
import defpackage.g6;
import defpackage.hq9;
import defpackage.i7;
import defpackage.kya;
import defpackage.l1b;
import defpackage.m92;
import defpackage.me7;
import defpackage.mi4;
import defpackage.mkh;
import defpackage.pkb;
import defpackage.q7;
import defpackage.qp9;
import defpackage.qy;
import defpackage.r20;
import defpackage.rp9;
import defpackage.smd;
import defpackage.sp9;
import defpackage.t7g;
import defpackage.ui4;
import defpackage.vfh;
import defpackage.vth;
import defpackage.w3b;
import defpackage.wja;
import defpackage.wp9;
import defpackage.x57;
import defpackage.yjh;
import defpackage.yta;
import defpackage.z57;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public class AppBarLayout extends LinearLayout implements CoordinatorLayout.b {
    public static final int q1 = 0;
    public static final int r1 = 1;
    public static final int s1 = 2;
    public static final int t1 = 4;
    public static final int u1 = 8;
    public static final int v1 = R.style.Widget_Design_AppBarLayout;
    public static final int w1 = -1;
    public List<b> C;
    public boolean F;
    public boolean H;
    public boolean L;
    public boolean M;

    @me7
    public int N;

    @l1b
    public WeakReference<View> Q;
    public int a;
    public int b;
    public int c;
    public int d;
    public boolean e;
    public int f;

    @l1b
    public final ColorStateList g1;

    @l1b
    public ValueAnimator h1;

    @l1b
    public ValueAnimator.AnimatorUpdateListener i1;
    public final List<f> j1;
    public final long k1;
    public final TimeInterpolator l1;

    @l1b
    public vth m;
    public int[] m1;

    @l1b
    public Drawable n1;
    public final float o1;
    public Behavior p1;

    public static class BaseBehavior<T extends AppBarLayout> extends x57<T> {
        public static final int x = 600;
        public static final double y = 0.1d;
        public int q;
        public int r;
        public ValueAnimator s;
        public SavedState t;

        @l1b
        public WeakReference<View> u;
        public e v;
        public boolean w;

        public class a implements ValueAnimator.AnimatorUpdateListener {
            public final /* synthetic */ CoordinatorLayout a;
            public final /* synthetic */ AppBarLayout b;

            public a(CoordinatorLayout coordinatorLayout, AppBarLayout appBarLayout) {
                this.a = coordinatorLayout;
                this.b = appBarLayout;
            }

            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public void onAnimationUpdate(@kya ValueAnimator valueAnimator) {
                BaseBehavior.this.i(this.a, this.b, ((Integer) valueAnimator.getAnimatedValue()).intValue());
            }
        }

        public class b extends g6 {
            public b() {
            }

            @Override // defpackage.g6
            public void onInitializeAccessibilityNodeInfo(View view, @kya i7 i7Var) {
                super.onInitializeAccessibilityNodeInfo(view, i7Var);
                i7Var.setScrollable(BaseBehavior.this.w);
                i7Var.setClassName(ScrollView.class.getName());
            }
        }

        public class c implements q7 {
            public final /* synthetic */ CoordinatorLayout a;
            public final /* synthetic */ AppBarLayout b;
            public final /* synthetic */ View c;
            public final /* synthetic */ int d;

            public c(CoordinatorLayout coordinatorLayout, AppBarLayout appBarLayout, View view, int i) {
                this.a = coordinatorLayout;
                this.b = appBarLayout;
                this.c = view;
                this.d = i;
            }

            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Type inference fix 'apply assigned field type' failed
            java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
            	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
            	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
            	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
             */
            @Override // defpackage.q7
            public boolean perform(@kya View view, @l1b q7.a aVar) {
                BaseBehavior.this.onNestedPreScroll(this.a, this.b, this.c, 0, this.d, new int[]{0, 0}, 1);
                return true;
            }
        }

        public class d implements q7 {
            public final /* synthetic */ AppBarLayout a;
            public final /* synthetic */ boolean b;

            public d(AppBarLayout appBarLayout, boolean z) {
                this.a = appBarLayout;
                this.b = z;
            }

            @Override // defpackage.q7
            public boolean perform(@kya View view, @l1b q7.a aVar) {
                this.a.setExpanded(this.b);
                return true;
            }
        }

        public static abstract class e<T extends AppBarLayout> {
            public abstract boolean canDrag(@kya T t);
        }

        public BaseBehavior() {
        }

        private boolean addAccessibilityScrollActions(CoordinatorLayout coordinatorLayout, @kya T t, @kya View view) {
            boolean z = false;
            if (f() != (-t.getTotalScrollRange())) {
                addActionToExpand(coordinatorLayout, t, i7.a.r, false);
                z = true;
            }
            if (f() != 0) {
                if (!view.canScrollVertically(-1)) {
                    addActionToExpand(coordinatorLayout, t, i7.a.s, true);
                    return true;
                }
                int i = -t.getDownNestedPreScrollRange();
                if (i != 0) {
                    vfh.replaceAccessibilityAction(coordinatorLayout, i7.a.s, null, new c(coordinatorLayout, t, view, i));
                    return true;
                }
            }
            return z;
        }

        private void addActionToExpand(CoordinatorLayout coordinatorLayout, @kya T t, @kya i7.a aVar, boolean z) {
            vfh.replaceAccessibilityAction(coordinatorLayout, aVar, null, new d(t, z));
        }

        private void animateOffsetTo(CoordinatorLayout coordinatorLayout, @kya T t, int i, float f) {
            int iAbs = Math.abs(f() - i);
            float fAbs = Math.abs(f);
            animateOffsetWithDuration(coordinatorLayout, t, i, fAbs > 0.0f ? Math.round((iAbs / fAbs) * 1000.0f) * 3 : (int) (((iAbs / t.getHeight()) + 1.0f) * 150.0f));
        }

        private void animateOffsetWithDuration(CoordinatorLayout coordinatorLayout, T t, int i, int i2) {
            int iF = f();
            if (iF == i) {
                ValueAnimator valueAnimator = this.s;
                if (valueAnimator == null || !valueAnimator.isRunning()) {
                    return;
                }
                this.s.cancel();
                return;
            }
            ValueAnimator valueAnimator2 = this.s;
            if (valueAnimator2 == null) {
                ValueAnimator valueAnimator3 = new ValueAnimator();
                this.s = valueAnimator3;
                valueAnimator3.setInterpolator(qy.e);
                this.s.addUpdateListener(new a(coordinatorLayout, t));
            } else {
                valueAnimator2.cancel();
            }
            this.s.setDuration(Math.min(i2, 600));
            this.s.setIntValues(iF, i);
            this.s.start();
        }

        private int calculateSnapOffset(int i, int i2, int i3) {
            return i < (i2 + i3) / 2 ? i2 : i3;
        }

        private boolean canScrollChildren(@kya CoordinatorLayout coordinatorLayout, @kya T t, @kya View view) {
            return t.f() && coordinatorLayout.getHeight() - view.getHeight() <= t.getHeight();
        }

        private static boolean checkFlag(int i, int i2) {
            return (i & i2) == i2;
        }

        private boolean childrenHaveScrollFlags(AppBarLayout appBarLayout) {
            int childCount = appBarLayout.getChildCount();
            for (int i = 0; i < childCount; i++) {
                if (((e) appBarLayout.getChildAt(i).getLayoutParams()).a != 0) {
                    return true;
                }
            }
            return false;
        }

        private void controlExpansionOnKeyPress(KeyEvent keyEvent, View view, AppBarLayout appBarLayout) {
            if (keyEvent.getAction() == 0 || keyEvent.getAction() == 1) {
                int keyCode = keyEvent.getKeyCode();
                if (keyCode == 19 || keyCode == 280 || keyCode == 92) {
                    if (view.getScrollY() < ((double) view.getMeasuredHeight()) * 0.1d) {
                        appBarLayout.setExpanded(true);
                    }
                } else if ((keyCode == 20 || keyCode == 281 || keyCode == 93) && view.getScrollY() > 0) {
                    appBarLayout.setExpanded(false);
                }
            }
        }

        @l1b
        private View findFirstScrollingChild(@kya CoordinatorLayout coordinatorLayout) {
            int childCount = coordinatorLayout.getChildCount();
            for (int i = 0; i < childCount; i++) {
                View childAt = coordinatorLayout.getChildAt(i);
                if ((childAt instanceof yta) || (childAt instanceof AbsListView) || (childAt instanceof ScrollView)) {
                    return childAt;
                }
            }
            return null;
        }

        @l1b
        private static View getAppBarChildOnOffset(@kya AppBarLayout appBarLayout, int i) {
            int iAbs = Math.abs(i);
            int childCount = appBarLayout.getChildCount();
            for (int i2 = 0; i2 < childCount; i2++) {
                View childAt = appBarLayout.getChildAt(i2);
                if (iAbs >= childAt.getTop() && iAbs <= childAt.getBottom()) {
                    return childAt;
                }
            }
            return null;
        }

        private int getChildIndexOnOffset(@kya T t, int i) {
            int childCount = t.getChildCount();
            for (int i2 = 0; i2 < childCount; i2++) {
                View childAt = t.getChildAt(i2);
                int top = childAt.getTop();
                int bottom = childAt.getBottom();
                e eVar = (e) childAt.getLayoutParams();
                if (checkFlag(eVar.getScrollFlags(), 32)) {
                    top -= ((LinearLayout.LayoutParams) eVar).topMargin;
                    bottom += ((LinearLayout.LayoutParams) eVar).bottomMargin;
                }
                int i3 = -i;
                if (top <= i3 && bottom >= i3) {
                    return i2;
                }
            }
            return -1;
        }

        @l1b
        private View getChildWithScrollingBehavior(CoordinatorLayout coordinatorLayout) {
            int childCount = coordinatorLayout.getChildCount();
            for (int i = 0; i < childCount; i++) {
                View childAt = coordinatorLayout.getChildAt(i);
                if (((CoordinatorLayout.g) childAt.getLayoutParams()).getBehavior() instanceof ScrollingViewBehavior) {
                    return childAt;
                }
            }
            return null;
        }

        private int interpolateOffset(@kya T t, int i) {
            int iAbs = Math.abs(i);
            int childCount = t.getChildCount();
            int topInset = 0;
            for (int i2 = 0; i2 < childCount; i2++) {
                View childAt = t.getChildAt(i2);
                e eVar = (e) childAt.getLayoutParams();
                Interpolator scrollInterpolator = eVar.getScrollInterpolator();
                if (iAbs >= childAt.getTop() && iAbs <= childAt.getBottom()) {
                    if (scrollInterpolator == null) {
                        break;
                    }
                    int scrollFlags = eVar.getScrollFlags();
                    if ((scrollFlags & 1) != 0) {
                        topInset = childAt.getHeight() + ((LinearLayout.LayoutParams) eVar).topMargin + ((LinearLayout.LayoutParams) eVar).bottomMargin;
                        if ((scrollFlags & 2) != 0) {
                            topInset -= vfh.getMinimumHeight(childAt);
                        }
                    }
                    if (vfh.getFitsSystemWindows(childAt)) {
                        topInset -= t.getTopInset();
                    }
                    if (topInset <= 0) {
                        break;
                    }
                    float f = topInset;
                    return Integer.signum(i) * (childAt.getTop() + Math.round(f * scrollInterpolator.getInterpolation((iAbs - childAt.getTop()) / f)));
                }
            }
            return i;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ boolean lambda$onLayoutChild$0(View view, AppBarLayout appBarLayout, View view2, KeyEvent keyEvent) {
            controlExpansionOnKeyPress(keyEvent, view, appBarLayout);
            return false;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ boolean lambda$onLayoutChild$1(View view, AppBarLayout appBarLayout, View view2, int i, KeyEvent keyEvent) {
            controlExpansionOnKeyPress(keyEvent, view, appBarLayout);
            return false;
        }

        private boolean shouldJumpElevationState(@kya CoordinatorLayout coordinatorLayout, @kya T t) {
            List<View> dependents = coordinatorLayout.getDependents(t);
            int size = dependents.size();
            for (int i = 0; i < size; i++) {
                CoordinatorLayout.c behavior = ((CoordinatorLayout.g) dependents.get(i).getLayoutParams()).getBehavior();
                if (behavior instanceof ScrollingViewBehavior) {
                    return ((ScrollingViewBehavior) behavior).getOverlayTop() != 0;
                }
            }
            return false;
        }

        private void snapToChildIfNeeded(CoordinatorLayout coordinatorLayout, @kya T t) {
            int topInset = t.getTopInset() + t.getPaddingTop();
            int iF = f() - topInset;
            int childIndexOnOffset = getChildIndexOnOffset(t, iF);
            if (childIndexOnOffset >= 0) {
                View childAt = t.getChildAt(childIndexOnOffset);
                e eVar = (e) childAt.getLayoutParams();
                int scrollFlags = eVar.getScrollFlags();
                if ((scrollFlags & 17) == 17) {
                    int topInset2 = -childAt.getTop();
                    int minimumHeight = -childAt.getBottom();
                    if (childIndexOnOffset == 0 && vfh.getFitsSystemWindows(t) && vfh.getFitsSystemWindows(childAt)) {
                        topInset2 -= t.getTopInset();
                    }
                    if (checkFlag(scrollFlags, 2)) {
                        minimumHeight += vfh.getMinimumHeight(childAt);
                    } else if (checkFlag(scrollFlags, 5)) {
                        int minimumHeight2 = vfh.getMinimumHeight(childAt) + minimumHeight;
                        if (iF < minimumHeight2) {
                            topInset2 = minimumHeight2;
                        } else {
                            minimumHeight = minimumHeight2;
                        }
                    }
                    if (checkFlag(scrollFlags, 32)) {
                        topInset2 += ((LinearLayout.LayoutParams) eVar).topMargin;
                        minimumHeight -= ((LinearLayout.LayoutParams) eVar).bottomMargin;
                    }
                    animateOffsetTo(coordinatorLayout, t, hq9.clamp(calculateSnapOffset(iF, minimumHeight, topInset2) + topInset, -t.getTotalScrollRange(), 0), 0.0f);
                }
            }
        }

        private void updateAccessibilityActions(CoordinatorLayout coordinatorLayout, @kya T t) {
            View childWithScrollingBehavior;
            vfh.removeAccessibilityAction(coordinatorLayout, i7.a.r.getId());
            vfh.removeAccessibilityAction(coordinatorLayout, i7.a.s.getId());
            if (t.getTotalScrollRange() == 0 || (childWithScrollingBehavior = getChildWithScrollingBehavior(coordinatorLayout)) == null || !childrenHaveScrollFlags(t)) {
                return;
            }
            if (!vfh.hasAccessibilityDelegate(coordinatorLayout)) {
                vfh.setAccessibilityDelegate(coordinatorLayout, new b());
            }
            this.w = addAccessibilityScrollActions(coordinatorLayout, t, childWithScrollingBehavior);
        }

        private void updateAppBarLayoutDrawableState(@kya CoordinatorLayout coordinatorLayout, @kya T t, int i, int i2, boolean z) {
            View appBarChildOnOffset = getAppBarChildOnOffset(t, i);
            boolean zL = false;
            if (appBarChildOnOffset != null) {
                int scrollFlags = ((e) appBarChildOnOffset.getLayoutParams()).getScrollFlags();
                if ((scrollFlags & 1) != 0) {
                    int minimumHeight = vfh.getMinimumHeight(appBarChildOnOffset);
                    if (i2 <= 0 || (scrollFlags & 12) == 0 ? !((scrollFlags & 2) == 0 || (-i) < (appBarChildOnOffset.getBottom() - minimumHeight) - t.getTopInset()) : (-i) >= (appBarChildOnOffset.getBottom() - minimumHeight) - t.getTopInset()) {
                        zL = true;
                    }
                }
            }
            if (t.isLiftOnScroll()) {
                zL = t.l(findFirstScrollingChild(coordinatorLayout));
            }
            boolean zJ = t.j(zL);
            if (z || (zJ && shouldJumpElevationState(coordinatorLayout, t))) {
                t.jumpDrawablesToCurrentState();
            }
        }

        @Override // defpackage.x57
        public int f() {
            return getTopAndBottomOffset() + this.q;
        }

        @Override // defpackage.x57
        /* JADX INFO: renamed from: o, reason: merged with bridge method [inline-methods] */
        public boolean b(T t) {
            e eVar = this.v;
            if (eVar != null) {
                return eVar.canDrag(t);
            }
            WeakReference<View> weakReference = this.u;
            if (weakReference == null) {
                return true;
            }
            View view = weakReference.get();
            return (view == null || !view.isShown() || view.canScrollVertically(-1)) ? false : true;
        }

        @Override // defpackage.x57
        /* JADX INFO: renamed from: p, reason: merged with bridge method [inline-methods] */
        public int d(@kya T t) {
            return -t.getDownNestedScrollRange();
        }

        @Override // defpackage.x57
        /* JADX INFO: renamed from: q, reason: merged with bridge method [inline-methods] */
        public int e(@kya T t) {
            return t.getTotalScrollRange();
        }

        @mkh
        public boolean r() {
            ValueAnimator valueAnimator = this.s;
            return valueAnimator != null && valueAnimator.isRunning();
        }

        @Override // defpackage.x57
        /* JADX INFO: renamed from: s, reason: merged with bridge method [inline-methods] */
        public void g(@kya CoordinatorLayout coordinatorLayout, @kya T t) {
            snapToChildIfNeeded(coordinatorLayout, t);
            if (t.isLiftOnScroll()) {
                t.j(t.l(findFirstScrollingChild(coordinatorLayout)));
            }
        }

        public void setDragCallback(@l1b e eVar) {
            this.v = eVar;
        }

        public void t(@l1b SavedState savedState, boolean z) {
            if (this.t == null || z) {
                this.t = savedState;
            }
        }

        @l1b
        public SavedState u(@l1b Parcelable parcelable, @kya T t) {
            int topAndBottomOffset = getTopAndBottomOffset();
            int childCount = t.getChildCount();
            for (int i = 0; i < childCount; i++) {
                View childAt = t.getChildAt(i);
                int bottom = childAt.getBottom() + topAndBottomOffset;
                if (childAt.getTop() + topAndBottomOffset <= 0 && bottom >= 0) {
                    if (parcelable == null) {
                        parcelable = AbsSavedState.EMPTY_STATE;
                    }
                    SavedState savedState = new SavedState(parcelable);
                    boolean z = topAndBottomOffset == 0;
                    savedState.b = z;
                    savedState.a = !z && (-topAndBottomOffset) >= t.getTotalScrollRange();
                    savedState.c = i;
                    savedState.e = bottom == vfh.getMinimumHeight(childAt) + t.getTopInset();
                    savedState.d = bottom / childAt.getHeight();
                    return savedState;
                }
            }
            return null;
        }

        @Override // defpackage.x57
        /* JADX INFO: renamed from: v, reason: merged with bridge method [inline-methods] */
        public int j(@kya CoordinatorLayout coordinatorLayout, @kya T t, int i, int i2, int i3) {
            int iF = f();
            int i4 = 0;
            if (i2 == 0 || iF < i2 || iF > i3) {
                this.q = 0;
            } else {
                int iClamp = hq9.clamp(i, i2, i3);
                if (iF != iClamp) {
                    int iInterpolateOffset = t.e() ? interpolateOffset(t, iClamp) : iClamp;
                    boolean topAndBottomOffset = setTopAndBottomOffset(iInterpolateOffset);
                    int i5 = iF - iClamp;
                    this.q = iClamp - iInterpolateOffset;
                    if (topAndBottomOffset) {
                        while (i4 < t.getChildCount()) {
                            e eVar = (e) t.getChildAt(i4).getLayoutParams();
                            c scrollEffect = eVar.getScrollEffect();
                            if (scrollEffect != null && (eVar.getScrollFlags() & 1) != 0) {
                                scrollEffect.onOffsetChanged(t, t.getChildAt(i4), getTopAndBottomOffset());
                            }
                            i4++;
                        }
                    }
                    if (!topAndBottomOffset && t.e()) {
                        coordinatorLayout.dispatchDependentViewsChanged(t);
                    }
                    t.g(getTopAndBottomOffset());
                    updateAppBarLayoutDrawableState(coordinatorLayout, t, iClamp, iClamp < iF ? -1 : 1, false);
                    i4 = i5;
                }
            }
            updateAccessibilityActions(coordinatorLayout, t);
            return i4;
        }

        public BaseBehavior(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
        }

        @Override // defpackage.whh, androidx.coordinatorlayout.widget.CoordinatorLayout.c
        public boolean onLayoutChild(@kya CoordinatorLayout coordinatorLayout, @kya final T t, int i) {
            boolean zOnLayoutChild = super.onLayoutChild(coordinatorLayout, t, i);
            int pendingAction = t.getPendingAction();
            SavedState savedState = this.t;
            if (savedState == null || (pendingAction & 8) != 0) {
                if (pendingAction != 0) {
                    boolean z = (pendingAction & 4) != 0;
                    if ((pendingAction & 2) != 0) {
                        int i2 = -t.getUpNestedPreScrollRange();
                        if (z) {
                            animateOffsetTo(coordinatorLayout, t, i2, 0.0f);
                        } else {
                            i(coordinatorLayout, t, i2);
                        }
                    } else if ((pendingAction & 1) != 0) {
                        if (z) {
                            animateOffsetTo(coordinatorLayout, t, 0, 0.0f);
                        } else {
                            i(coordinatorLayout, t, 0);
                        }
                    }
                }
            } else if (savedState.a) {
                i(coordinatorLayout, t, -t.getTotalScrollRange());
            } else if (savedState.b) {
                i(coordinatorLayout, t, 0);
            } else {
                View childAt = t.getChildAt(savedState.c);
                i(coordinatorLayout, t, (-childAt.getBottom()) + (this.t.e ? vfh.getMinimumHeight(childAt) + t.getTopInset() : Math.round(childAt.getHeight() * this.t.d)));
            }
            t.i();
            this.t = null;
            setTopAndBottomOffset(hq9.clamp(getTopAndBottomOffset(), -t.getTotalScrollRange(), 0));
            updateAppBarLayoutDrawableState(coordinatorLayout, t, getTopAndBottomOffset(), 0, true);
            t.g(getTopAndBottomOffset());
            updateAccessibilityActions(coordinatorLayout, t);
            final View viewFindFirstScrollingChild = findFirstScrollingChild(coordinatorLayout);
            if (viewFindFirstScrollingChild != null) {
                if (Build.VERSION.SDK_INT >= 28) {
                    viewFindFirstScrollingChild.addOnUnhandledKeyEventListener(new View.OnUnhandledKeyEventListener() { // from class: r10
                        @Override // android.view.View.OnUnhandledKeyEventListener
                        public final boolean onUnhandledKeyEvent(View view, KeyEvent keyEvent) {
                            return this.a.lambda$onLayoutChild$0(viewFindFirstScrollingChild, t, view, keyEvent);
                        }
                    });
                } else {
                    viewFindFirstScrollingChild.setOnKeyListener(new View.OnKeyListener() { // from class: s10
                        @Override // android.view.View.OnKeyListener
                        public final boolean onKey(View view, int i3, KeyEvent keyEvent) {
                            return this.a.lambda$onLayoutChild$1(viewFindFirstScrollingChild, t, view, i3, keyEvent);
                        }
                    });
                }
            }
            return zOnLayoutChild;
        }

        @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
        public boolean onMeasureChild(@kya CoordinatorLayout coordinatorLayout, @kya T t, int i, int i2, int i3, int i4) {
            if (((ViewGroup.MarginLayoutParams) ((CoordinatorLayout.g) t.getLayoutParams())).height != -2) {
                return super.onMeasureChild(coordinatorLayout, t, i, i2, i3, i4);
            }
            coordinatorLayout.onMeasureChild(t, i, i2, View.MeasureSpec.makeMeasureSpec(0, 0), i4);
            return true;
        }

        @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
        public void onNestedPreScroll(CoordinatorLayout coordinatorLayout, @kya T t, View view, int i, int i2, int[] iArr, int i3) {
            int i4;
            int downNestedPreScrollRange;
            if (i2 != 0) {
                if (i2 < 0) {
                    i4 = -t.getTotalScrollRange();
                    downNestedPreScrollRange = t.getDownNestedPreScrollRange() + i4;
                } else {
                    i4 = -t.getUpNestedPreScrollRange();
                    downNestedPreScrollRange = 0;
                }
                int i5 = i4;
                int i6 = downNestedPreScrollRange;
                if (i5 != i6) {
                    iArr[1] = h(coordinatorLayout, t, i2, i5, i6);
                }
            }
            if (t.isLiftOnScroll()) {
                t.j(t.l(view));
            }
        }

        @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
        public void onNestedScroll(CoordinatorLayout coordinatorLayout, @kya T t, View view, int i, int i2, int i3, int i4, int i5, int[] iArr) {
            if (i4 < 0) {
                iArr[1] = h(coordinatorLayout, t, i4, -t.getDownNestedScrollRange(), 0);
            }
            if (i4 == 0) {
                updateAccessibilityActions(coordinatorLayout, t);
            }
        }

        @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
        public void onRestoreInstanceState(@kya CoordinatorLayout coordinatorLayout, @kya T t, Parcelable parcelable) {
            if (parcelable instanceof SavedState) {
                t((SavedState) parcelable, true);
                super.onRestoreInstanceState(coordinatorLayout, t, this.t.getSuperState());
            } else {
                super.onRestoreInstanceState(coordinatorLayout, t, parcelable);
                this.t = null;
            }
        }

        @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
        public Parcelable onSaveInstanceState(@kya CoordinatorLayout coordinatorLayout, @kya T t) {
            Parcelable parcelableOnSaveInstanceState = super.onSaveInstanceState(coordinatorLayout, t);
            SavedState savedStateU = u(parcelableOnSaveInstanceState, t);
            return savedStateU == null ? parcelableOnSaveInstanceState : savedStateU;
        }

        @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
        public boolean onStartNestedScroll(@kya CoordinatorLayout coordinatorLayout, @kya T t, @kya View view, View view2, int i, int i2) {
            ValueAnimator valueAnimator;
            boolean z = (i & 2) != 0 && (t.isLiftOnScroll() || canScrollChildren(coordinatorLayout, t, view));
            if (z && (valueAnimator = this.s) != null) {
                valueAnimator.cancel();
            }
            this.u = null;
            this.r = i2;
            return z;
        }

        @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
        public void onStopNestedScroll(CoordinatorLayout coordinatorLayout, @kya T t, View view, int i) {
            if (this.r == 0 || i == 1) {
                snapToChildIfNeeded(coordinatorLayout, t);
                if (t.isLiftOnScroll()) {
                    t.j(t.l(view));
                }
            }
            this.u = new WeakReference<>(view);
        }

        public static class SavedState extends AbsSavedState {
            public static final Parcelable.Creator<SavedState> CREATOR = new a();
            public boolean a;
            public boolean b;
            public int c;
            public float d;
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
                    return new SavedState(parcel, null);
                }
            }

            public SavedState(@kya Parcel parcel, ClassLoader classLoader) {
                super(parcel, classLoader);
                this.a = parcel.readByte() != 0;
                this.b = parcel.readByte() != 0;
                this.c = parcel.readInt();
                this.d = parcel.readFloat();
                this.e = parcel.readByte() != 0;
            }

            @Override // androidx.customview.view.AbsSavedState, android.os.Parcelable
            public void writeToParcel(@kya Parcel parcel, int i) {
                super.writeToParcel(parcel, i);
                parcel.writeByte(this.a ? (byte) 1 : (byte) 0);
                parcel.writeByte(this.b ? (byte) 1 : (byte) 0);
                parcel.writeInt(this.c);
                parcel.writeFloat(this.d);
                parcel.writeByte(this.e ? (byte) 1 : (byte) 0);
            }

            public SavedState(Parcelable parcelable) {
                super(parcelable);
            }
        }
    }

    public static class Behavior extends BaseBehavior<AppBarLayout> {

        public static abstract class a extends BaseBehavior.e<AppBarLayout> {
        }

        public Behavior() {
        }

        @Override // defpackage.whh
        public /* bridge */ /* synthetic */ int getLeftAndRightOffset() {
            return super.getLeftAndRightOffset();
        }

        @Override // defpackage.whh
        public /* bridge */ /* synthetic */ int getTopAndBottomOffset() {
            return super.getTopAndBottomOffset();
        }

        @Override // defpackage.whh
        public /* bridge */ /* synthetic */ boolean isHorizontalOffsetEnabled() {
            return super.isHorizontalOffsetEnabled();
        }

        @Override // defpackage.whh
        public /* bridge */ /* synthetic */ boolean isVerticalOffsetEnabled() {
            return super.isVerticalOffsetEnabled();
        }

        @Override // defpackage.x57, androidx.coordinatorlayout.widget.CoordinatorLayout.c
        public /* bridge */ /* synthetic */ boolean onInterceptTouchEvent(@kya CoordinatorLayout coordinatorLayout, @kya View view, @kya MotionEvent motionEvent) {
            return super.onInterceptTouchEvent(coordinatorLayout, view, motionEvent);
        }

        @Override // com.google.android.material.appbar.AppBarLayout.BaseBehavior
        public /* bridge */ /* synthetic */ boolean onLayoutChild(@kya CoordinatorLayout coordinatorLayout, @kya AppBarLayout appBarLayout, int i) {
            return super.onLayoutChild(coordinatorLayout, appBarLayout, i);
        }

        @Override // com.google.android.material.appbar.AppBarLayout.BaseBehavior
        public /* bridge */ /* synthetic */ boolean onMeasureChild(@kya CoordinatorLayout coordinatorLayout, @kya AppBarLayout appBarLayout, int i, int i2, int i3, int i4) {
            return super.onMeasureChild(coordinatorLayout, appBarLayout, i, i2, i3, i4);
        }

        @Override // com.google.android.material.appbar.AppBarLayout.BaseBehavior
        public /* bridge */ /* synthetic */ void onNestedPreScroll(CoordinatorLayout coordinatorLayout, @kya AppBarLayout appBarLayout, View view, int i, int i2, int[] iArr, int i3) {
            super.onNestedPreScroll(coordinatorLayout, appBarLayout, view, i, i2, iArr, i3);
        }

        @Override // com.google.android.material.appbar.AppBarLayout.BaseBehavior
        public /* bridge */ /* synthetic */ void onNestedScroll(CoordinatorLayout coordinatorLayout, @kya AppBarLayout appBarLayout, View view, int i, int i2, int i3, int i4, int i5, int[] iArr) {
            super.onNestedScroll(coordinatorLayout, appBarLayout, view, i, i2, i3, i4, i5, iArr);
        }

        @Override // com.google.android.material.appbar.AppBarLayout.BaseBehavior
        public /* bridge */ /* synthetic */ void onRestoreInstanceState(@kya CoordinatorLayout coordinatorLayout, @kya AppBarLayout appBarLayout, Parcelable parcelable) {
            super.onRestoreInstanceState(coordinatorLayout, appBarLayout, parcelable);
        }

        @Override // com.google.android.material.appbar.AppBarLayout.BaseBehavior
        public /* bridge */ /* synthetic */ Parcelable onSaveInstanceState(@kya CoordinatorLayout coordinatorLayout, @kya AppBarLayout appBarLayout) {
            return super.onSaveInstanceState(coordinatorLayout, appBarLayout);
        }

        @Override // com.google.android.material.appbar.AppBarLayout.BaseBehavior
        public /* bridge */ /* synthetic */ boolean onStartNestedScroll(@kya CoordinatorLayout coordinatorLayout, @kya AppBarLayout appBarLayout, @kya View view, View view2, int i, int i2) {
            return super.onStartNestedScroll(coordinatorLayout, appBarLayout, view, view2, i, i2);
        }

        @Override // com.google.android.material.appbar.AppBarLayout.BaseBehavior
        public /* bridge */ /* synthetic */ void onStopNestedScroll(CoordinatorLayout coordinatorLayout, @kya AppBarLayout appBarLayout, View view, int i) {
            super.onStopNestedScroll(coordinatorLayout, appBarLayout, view, i);
        }

        @Override // defpackage.x57, androidx.coordinatorlayout.widget.CoordinatorLayout.c
        public /* bridge */ /* synthetic */ boolean onTouchEvent(@kya CoordinatorLayout coordinatorLayout, @kya View view, @kya MotionEvent motionEvent) {
            return super.onTouchEvent(coordinatorLayout, view, motionEvent);
        }

        @Override // com.google.android.material.appbar.AppBarLayout.BaseBehavior
        public /* bridge */ /* synthetic */ void setDragCallback(@l1b BaseBehavior.e eVar) {
            super.setDragCallback(eVar);
        }

        @Override // defpackage.whh
        public /* bridge */ /* synthetic */ void setHorizontalOffsetEnabled(boolean z) {
            super.setHorizontalOffsetEnabled(z);
        }

        @Override // defpackage.whh
        public /* bridge */ /* synthetic */ boolean setLeftAndRightOffset(int i) {
            return super.setLeftAndRightOffset(i);
        }

        @Override // defpackage.whh
        public /* bridge */ /* synthetic */ boolean setTopAndBottomOffset(int i) {
            return super.setTopAndBottomOffset(i);
        }

        @Override // defpackage.whh
        public /* bridge */ /* synthetic */ void setVerticalOffsetEnabled(boolean z) {
            super.setVerticalOffsetEnabled(z);
        }

        public Behavior(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
        }
    }

    public static class ScrollingViewBehavior extends z57 {
        public ScrollingViewBehavior() {
        }

        private static int getAppBarLayoutOffset(@kya AppBarLayout appBarLayout) {
            CoordinatorLayout.c behavior = ((CoordinatorLayout.g) appBarLayout.getLayoutParams()).getBehavior();
            if (behavior instanceof BaseBehavior) {
                return ((BaseBehavior) behavior).f();
            }
            return 0;
        }

        private void offsetChildAsNeeded(@kya View view, @kya View view2) {
            CoordinatorLayout.c behavior = ((CoordinatorLayout.g) view2.getLayoutParams()).getBehavior();
            if (behavior instanceof BaseBehavior) {
                vfh.offsetTopAndBottom(view, (((view2.getBottom() - view.getTop()) + ((BaseBehavior) behavior).q) + f()) - c(view2));
            }
        }

        private void updateLiftedStateIfNeeded(View view, View view2) {
            if (view2 instanceof AppBarLayout) {
                AppBarLayout appBarLayout = (AppBarLayout) view2;
                if (appBarLayout.isLiftOnScroll()) {
                    appBarLayout.j(appBarLayout.l(view));
                }
            }
        }

        @Override // defpackage.z57
        public float d(View view) {
            int i;
            if (view instanceof AppBarLayout) {
                AppBarLayout appBarLayout = (AppBarLayout) view;
                int totalScrollRange = appBarLayout.getTotalScrollRange();
                int downNestedPreScrollRange = appBarLayout.getDownNestedPreScrollRange();
                int appBarLayoutOffset = getAppBarLayoutOffset(appBarLayout);
                if ((downNestedPreScrollRange == 0 || totalScrollRange + appBarLayoutOffset > downNestedPreScrollRange) && (i = totalScrollRange - downNestedPreScrollRange) != 0) {
                    return (appBarLayoutOffset / i) + 1.0f;
                }
            }
            return 0.0f;
        }

        @Override // defpackage.z57
        public int e(View view) {
            return view instanceof AppBarLayout ? ((AppBarLayout) view).getTotalScrollRange() : super.e(view);
        }

        @Override // defpackage.whh
        public /* bridge */ /* synthetic */ int getLeftAndRightOffset() {
            return super.getLeftAndRightOffset();
        }

        @Override // defpackage.whh
        public /* bridge */ /* synthetic */ int getTopAndBottomOffset() {
            return super.getTopAndBottomOffset();
        }

        @Override // defpackage.z57
        @l1b
        /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
        public AppBarLayout b(@kya List<View> list) {
            int size = list.size();
            for (int i = 0; i < size; i++) {
                View view = list.get(i);
                if (view instanceof AppBarLayout) {
                    return (AppBarLayout) view;
                }
            }
            return null;
        }

        @Override // defpackage.whh
        public /* bridge */ /* synthetic */ boolean isHorizontalOffsetEnabled() {
            return super.isHorizontalOffsetEnabled();
        }

        @Override // defpackage.whh
        public /* bridge */ /* synthetic */ boolean isVerticalOffsetEnabled() {
            return super.isVerticalOffsetEnabled();
        }

        @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
        public boolean layoutDependsOn(CoordinatorLayout coordinatorLayout, View view, View view2) {
            return view2 instanceof AppBarLayout;
        }

        @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
        public boolean onDependentViewChanged(@kya CoordinatorLayout coordinatorLayout, @kya View view, @kya View view2) {
            offsetChildAsNeeded(view, view2);
            updateLiftedStateIfNeeded(view, view2);
            return false;
        }

        @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
        public void onDependentViewRemoved(@kya CoordinatorLayout coordinatorLayout, @kya View view, @kya View view2) {
            if (view2 instanceof AppBarLayout) {
                vfh.removeAccessibilityAction(coordinatorLayout, i7.a.r.getId());
                vfh.removeAccessibilityAction(coordinatorLayout, i7.a.s.getId());
                vfh.setAccessibilityDelegate(coordinatorLayout, null);
            }
        }

        @Override // defpackage.whh, androidx.coordinatorlayout.widget.CoordinatorLayout.c
        public /* bridge */ /* synthetic */ boolean onLayoutChild(@kya CoordinatorLayout coordinatorLayout, @kya View view, int i) {
            return super.onLayoutChild(coordinatorLayout, view, i);
        }

        @Override // defpackage.z57, androidx.coordinatorlayout.widget.CoordinatorLayout.c
        public /* bridge */ /* synthetic */ boolean onMeasureChild(@kya CoordinatorLayout coordinatorLayout, @kya View view, int i, int i2, int i3, int i4) {
            return super.onMeasureChild(coordinatorLayout, view, i, i2, i3, i4);
        }

        @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
        public boolean onRequestChildRectangleOnScreen(@kya CoordinatorLayout coordinatorLayout, @kya View view, @kya Rect rect, boolean z) {
            AppBarLayout appBarLayoutB = b(coordinatorLayout.getDependencies(view));
            if (appBarLayoutB != null) {
                Rect rect2 = new Rect(rect);
                rect2.offset(view.getLeft(), view.getTop());
                Rect rect3 = this.i;
                rect3.set(0, 0, coordinatorLayout.getWidth(), coordinatorLayout.getHeight());
                if (!rect3.contains(rect2)) {
                    appBarLayoutB.setExpanded(false, !z);
                    return true;
                }
            }
            return false;
        }

        @Override // defpackage.whh
        public /* bridge */ /* synthetic */ void setHorizontalOffsetEnabled(boolean z) {
            super.setHorizontalOffsetEnabled(z);
        }

        @Override // defpackage.whh
        public /* bridge */ /* synthetic */ boolean setLeftAndRightOffset(int i) {
            return super.setLeftAndRightOffset(i);
        }

        @Override // defpackage.whh
        public /* bridge */ /* synthetic */ boolean setTopAndBottomOffset(int i) {
            return super.setTopAndBottomOffset(i);
        }

        @Override // defpackage.whh
        public /* bridge */ /* synthetic */ void setVerticalOffsetEnabled(boolean z) {
            super.setVerticalOffsetEnabled(z);
        }

        public ScrollingViewBehavior(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R.styleable.ScrollingViewBehavior_Layout);
            setOverlayTop(typedArrayObtainStyledAttributes.getDimensionPixelSize(R.styleable.ScrollingViewBehavior_Layout_behavior_overlapTop, 0));
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    public class a implements pkb {
        public a() {
        }

        @Override // defpackage.pkb
        public vth onApplyWindowInsets(View view, vth vthVar) {
            return AppBarLayout.this.h(vthVar);
        }
    }

    public interface b<T extends AppBarLayout> {
        void onOffsetChanged(T t, int i);
    }

    public static abstract class c {
        public abstract void onOffsetChanged(@kya AppBarLayout appBarLayout, @kya View view, float f);
    }

    public static class d extends c {
        public static final float c = 0.3f;
        public final Rect a = new Rect();
        public final Rect b = new Rect();

        private static void updateRelativeRect(Rect rect, AppBarLayout appBarLayout, View view) {
            view.getDrawingRect(rect);
            appBarLayout.offsetDescendantRectToMyCoords(view, rect);
            rect.offset(0, -appBarLayout.getTopInset());
        }

        @Override // com.google.android.material.appbar.AppBarLayout.c
        public void onOffsetChanged(@kya AppBarLayout appBarLayout, @kya View view, float f) {
            updateRelativeRect(this.a, appBarLayout, view);
            float fAbs = this.a.top - Math.abs(f);
            if (fAbs > 0.0f) {
                vfh.setClipBounds(view, null);
                view.setTranslationY(0.0f);
                return;
            }
            float fClamp = 1.0f - hq9.clamp(Math.abs(fAbs / this.a.height()), 0.0f, 1.0f);
            float fHeight = (-fAbs) - ((this.a.height() * 0.3f) * (1.0f - (fClamp * fClamp)));
            view.setTranslationY(fHeight);
            view.getDrawingRect(this.b);
            this.b.offset(0, (int) (-fHeight));
            vfh.setClipBounds(view, this.b);
        }
    }

    public static class e extends LinearLayout.LayoutParams {
        public static final int d = 0;
        public static final int e = 1;
        public static final int f = 2;
        public static final int g = 4;
        public static final int h = 8;
        public static final int i = 16;
        public static final int j = 32;
        public static final int k = 5;
        public static final int l = 17;
        public static final int m = 10;
        public static final int n = 0;
        public static final int o = 1;
        public int a;
        public c b;
        public Interpolator c;

        @fpd({fpd.a.LIBRARY_GROUP})
        @Retention(RetentionPolicy.SOURCE)
        public @interface a {
        }

        @fpd({fpd.a.LIBRARY_GROUP})
        @Retention(RetentionPolicy.SOURCE)
        public @interface b {
        }

        public e(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            this.a = 1;
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R.styleable.AppBarLayout_Layout);
            this.a = typedArrayObtainStyledAttributes.getInt(R.styleable.AppBarLayout_Layout_layout_scrollFlags, 0);
            setScrollEffect(typedArrayObtainStyledAttributes.getInt(R.styleable.AppBarLayout_Layout_layout_scrollEffect, 0));
            if (typedArrayObtainStyledAttributes.hasValue(R.styleable.AppBarLayout_Layout_layout_scrollInterpolator)) {
                this.c = AnimationUtils.loadInterpolator(context, typedArrayObtainStyledAttributes.getResourceId(R.styleable.AppBarLayout_Layout_layout_scrollInterpolator, 0));
            }
            typedArrayObtainStyledAttributes.recycle();
        }

        @l1b
        private c createScrollEffectFromInt(int i2) {
            if (i2 != 1) {
                return null;
            }
            return new d();
        }

        public boolean a() {
            int i2 = this.a;
            return (i2 & 1) == 1 && (i2 & 10) != 0;
        }

        @l1b
        public c getScrollEffect() {
            return this.b;
        }

        public int getScrollFlags() {
            return this.a;
        }

        public Interpolator getScrollInterpolator() {
            return this.c;
        }

        public void setScrollEffect(@l1b c cVar) {
            this.b = cVar;
        }

        public void setScrollFlags(int i2) {
            this.a = i2;
        }

        public void setScrollInterpolator(Interpolator interpolator) {
            this.c = interpolator;
        }

        public void setScrollEffect(int i2) {
            this.b = createScrollEffectFromInt(i2);
        }

        public e(int i2, int i3) {
            super(i2, i3);
            this.a = 1;
        }

        public e(int i2, int i3, float f2) {
            super(i2, i3, f2);
            this.a = 1;
        }

        public e(ViewGroup.LayoutParams layoutParams) {
            super(layoutParams);
            this.a = 1;
        }

        public e(ViewGroup.MarginLayoutParams marginLayoutParams) {
            super(marginLayoutParams);
            this.a = 1;
        }

        @smd(19)
        public e(LinearLayout.LayoutParams layoutParams) {
            super(layoutParams);
            this.a = 1;
        }

        @smd(19)
        public e(@kya e eVar) {
            super((LinearLayout.LayoutParams) eVar);
            this.a = 1;
            this.a = eVar.a;
            this.b = eVar.b;
            this.c = eVar.c;
        }
    }

    public interface f {
        void onUpdate(@a64 float f, @m92 int i);
    }

    public interface g extends b<AppBarLayout> {
        @Override // com.google.android.material.appbar.AppBarLayout.b
        void onOffsetChanged(AppBarLayout appBarLayout, int i);
    }

    public AppBarLayout(@kya Context context) {
        this(context, null);
    }

    private void clearLiftOnScrollTargetView() {
        WeakReference<View> weakReference = this.Q;
        if (weakReference != null) {
            weakReference.clear();
        }
        this.Q = null;
    }

    @l1b
    private View findLiftOnScrollTargetView(@l1b View view) {
        int i;
        if (this.Q == null && (i = this.N) != -1) {
            View viewFindViewById = view != null ? view.findViewById(i) : null;
            if (viewFindViewById == null && (getParent() instanceof ViewGroup)) {
                viewFindViewById = ((ViewGroup) getParent()).findViewById(this.N);
            }
            if (viewFindViewById != null) {
                this.Q = new WeakReference<>(viewFindViewById);
            }
        }
        WeakReference<View> weakReference = this.Q;
        if (weakReference != null) {
            return weakReference.get();
        }
        return null;
    }

    private boolean hasCollapsibleChild() {
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            if (((e) getChildAt(i).getLayoutParams()).a()) {
                return true;
            }
        }
        return false;
    }

    private void initializeLiftOnScrollWithColor(final rp9 rp9Var) {
        rp9Var.setAlpha(this.L ? 255 : 0);
        rp9Var.setFillColor(this.g1);
        this.i1 = new ValueAnimator.AnimatorUpdateListener() { // from class: p10
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                this.a.lambda$initializeLiftOnScrollWithColor$0(rp9Var, valueAnimator);
            }
        };
    }

    private void initializeLiftOnScrollWithElevation(Context context, final rp9 rp9Var) {
        rp9Var.initializeElevationOverlay(context);
        this.i1 = new ValueAnimator.AnimatorUpdateListener() { // from class: o10
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                this.a.lambda$initializeLiftOnScrollWithElevation$1(rp9Var, valueAnimator);
            }
        };
    }

    private void invalidateScrollRanges() {
        Behavior behavior = this.p1;
        BaseBehavior.SavedState savedStateU = (behavior == null || this.b == -1 || this.f != 0) ? null : behavior.u(AbsSavedState.EMPTY_STATE, this);
        this.b = -1;
        this.c = -1;
        this.d = -1;
        if (savedStateU != null) {
            this.p1.t(savedStateU, false);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$initializeLiftOnScrollWithColor$0(rp9 rp9Var, ValueAnimator valueAnimator) {
        int iFloatValue = (int) ((Float) valueAnimator.getAnimatedValue()).floatValue();
        rp9Var.setAlpha(iFloatValue);
        for (f fVar : this.j1) {
            if (rp9Var.getFillColor() != null) {
                fVar.onUpdate(0.0f, rp9Var.getFillColor().withAlpha(iFloatValue).getDefaultColor());
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$initializeLiftOnScrollWithElevation$1(rp9 rp9Var, ValueAnimator valueAnimator) {
        float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
        rp9Var.setElevation(fFloatValue);
        Drawable drawable = this.n1;
        if (drawable instanceof rp9) {
            ((rp9) drawable).setElevation(fFloatValue);
        }
        Iterator<f> it = this.j1.iterator();
        while (it.hasNext()) {
            it.next().onUpdate(fFloatValue, rp9Var.getResolvedTintColor());
        }
    }

    private boolean setLiftableState(boolean z) {
        if (this.H == z) {
            return false;
        }
        this.H = z;
        refreshDrawableState();
        return true;
    }

    private boolean shouldDrawStatusBarForeground() {
        return this.n1 != null && getTopInset() > 0;
    }

    private boolean shouldOffsetFirstChild() {
        if (getChildCount() <= 0) {
            return false;
        }
        View childAt = getChildAt(0);
        return (childAt.getVisibility() == 8 || vfh.getFitsSystemWindows(childAt)) ? false : true;
    }

    private void startLiftOnScrollColorAnimation(float f2, float f3) {
        ValueAnimator valueAnimator = this.h1;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(f2, f3);
        this.h1 = valueAnimatorOfFloat;
        valueAnimatorOfFloat.setDuration(this.k1);
        this.h1.setInterpolator(this.l1);
        ValueAnimator.AnimatorUpdateListener animatorUpdateListener = this.i1;
        if (animatorUpdateListener != null) {
            this.h1.addUpdateListener(animatorUpdateListener);
        }
        this.h1.start();
    }

    private void updateWillNotDraw() {
        setWillNotDraw(!shouldDrawStatusBarForeground());
    }

    public void addLiftOnScrollListener(@kya f fVar) {
        this.j1.add(fVar);
    }

    public void addOnOffsetChangedListener(@l1b b bVar) {
        if (this.C == null) {
            this.C = new ArrayList();
        }
        if (bVar == null || this.C.contains(bVar)) {
            return;
        }
        this.C.add(bVar);
    }

    @Override // android.widget.LinearLayout, android.view.ViewGroup
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public e generateDefaultLayoutParams() {
        return new e(-1, -2);
    }

    @Override // android.widget.LinearLayout, android.view.ViewGroup
    public boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof e;
    }

    public void clearLiftOnScrollListener() {
        this.j1.clear();
    }

    @Override // android.widget.LinearLayout, android.view.ViewGroup
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public e generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        if (layoutParams instanceof LinearLayout.LayoutParams) {
            return new e((LinearLayout.LayoutParams) layoutParams);
        }
        return layoutParams instanceof ViewGroup.MarginLayoutParams ? new e((ViewGroup.MarginLayoutParams) layoutParams) : new e(layoutParams);
    }

    @Override // android.view.View
    public void draw(@kya Canvas canvas) {
        super.draw(canvas);
        if (shouldDrawStatusBarForeground()) {
            int iSave = canvas.save();
            canvas.translate(0.0f, -this.a);
            this.n1.draw(canvas);
            canvas.restoreToCount(iSave);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void drawableStateChanged() {
        super.drawableStateChanged();
        int[] drawableState = getDrawableState();
        Drawable drawable = this.n1;
        if (drawable != null && drawable.isStateful() && drawable.setState(drawableState)) {
            invalidateDrawable(drawable);
        }
    }

    public boolean e() {
        return this.e;
    }

    public boolean f() {
        return getTotalScrollRange() != 0;
    }

    public void g(int i) {
        this.a = i;
        if (!willNotDraw()) {
            vfh.postInvalidateOnAnimation(this);
        }
        List<b> list = this.C;
        if (list != null) {
            int size = list.size();
            for (int i2 = 0; i2 < size; i2++) {
                b bVar = this.C.get(i2);
                if (bVar != null) {
                    bVar.onOffsetChanged(this, i);
                }
            }
        }
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.b
    @kya
    public CoordinatorLayout.c<AppBarLayout> getBehavior() {
        Behavior behavior = new Behavior();
        this.p1 = behavior;
        return behavior;
    }

    public int getDownNestedPreScrollRange() {
        int iMin;
        int minimumHeight;
        int i = this.c;
        if (i != -1) {
            return i;
        }
        int i2 = 0;
        for (int childCount = getChildCount() - 1; childCount >= 0; childCount--) {
            View childAt = getChildAt(childCount);
            if (childAt.getVisibility() != 8) {
                e eVar = (e) childAt.getLayoutParams();
                int measuredHeight = childAt.getMeasuredHeight();
                int i3 = eVar.a;
                if ((i3 & 5) != 5) {
                    if (i2 > 0) {
                        break;
                    }
                } else {
                    int i4 = ((LinearLayout.LayoutParams) eVar).topMargin + ((LinearLayout.LayoutParams) eVar).bottomMargin;
                    if ((i3 & 8) != 0) {
                        minimumHeight = vfh.getMinimumHeight(childAt);
                    } else {
                        if ((i3 & 2) != 0) {
                            minimumHeight = measuredHeight - vfh.getMinimumHeight(childAt);
                        } else {
                            iMin = i4 + measuredHeight;
                        }
                        if (childCount == 0 && vfh.getFitsSystemWindows(childAt)) {
                            iMin = Math.min(iMin, measuredHeight - getTopInset());
                        }
                        i2 += iMin;
                    }
                    iMin = i4 + minimumHeight;
                    if (childCount == 0) {
                        iMin = Math.min(iMin, measuredHeight - getTopInset());
                    }
                    i2 += iMin;
                }
            }
        }
        int iMax = Math.max(0, i2);
        this.c = iMax;
        return iMax;
    }

    public int getDownNestedScrollRange() {
        int i = this.d;
        if (i != -1) {
            return i;
        }
        int childCount = getChildCount();
        int minimumHeight = 0;
        for (int i2 = 0; i2 < childCount; i2++) {
            View childAt = getChildAt(i2);
            if (childAt.getVisibility() != 8) {
                e eVar = (e) childAt.getLayoutParams();
                int measuredHeight = childAt.getMeasuredHeight() + ((LinearLayout.LayoutParams) eVar).topMargin + ((LinearLayout.LayoutParams) eVar).bottomMargin;
                int i3 = eVar.a;
                if ((i3 & 1) == 0) {
                    break;
                }
                minimumHeight += measuredHeight;
                if ((i3 & 2) != 0) {
                    minimumHeight -= vfh.getMinimumHeight(childAt);
                    break;
                }
            }
        }
        int iMax = Math.max(0, minimumHeight);
        this.d = iMax;
        return iMax;
    }

    @me7
    public int getLiftOnScrollTargetViewId() {
        return this.N;
    }

    public final int getMinimumHeightForVisibleOverlappingContent() {
        int topInset = getTopInset();
        int minimumHeight = vfh.getMinimumHeight(this);
        if (minimumHeight == 0) {
            int childCount = getChildCount();
            minimumHeight = childCount >= 1 ? vfh.getMinimumHeight(getChildAt(childCount - 1)) : 0;
            if (minimumHeight == 0) {
                return getHeight() / 3;
            }
        }
        return (minimumHeight * 2) + topInset;
    }

    public int getPendingAction() {
        return this.f;
    }

    @l1b
    public Drawable getStatusBarForeground() {
        return this.n1;
    }

    @Deprecated
    public float getTargetElevation() {
        return 0.0f;
    }

    @mkh
    public final int getTopInset() {
        vth vthVar = this.m;
        if (vthVar != null) {
            return vthVar.getSystemWindowInsetTop();
        }
        return 0;
    }

    public final int getTotalScrollRange() {
        int i = this.b;
        if (i != -1) {
            return i;
        }
        int childCount = getChildCount();
        int minimumHeight = 0;
        for (int i2 = 0; i2 < childCount; i2++) {
            View childAt = getChildAt(i2);
            if (childAt.getVisibility() != 8) {
                e eVar = (e) childAt.getLayoutParams();
                int measuredHeight = childAt.getMeasuredHeight();
                int i3 = eVar.a;
                if ((i3 & 1) == 0) {
                    break;
                }
                minimumHeight += measuredHeight + ((LinearLayout.LayoutParams) eVar).topMargin + ((LinearLayout.LayoutParams) eVar).bottomMargin;
                if (i2 == 0 && vfh.getFitsSystemWindows(childAt)) {
                    minimumHeight -= getTopInset();
                }
                if ((i3 & 2) != 0) {
                    minimumHeight -= vfh.getMinimumHeight(childAt);
                    break;
                }
            }
        }
        int iMax = Math.max(0, minimumHeight);
        this.b = iMax;
        return iMax;
    }

    public int getUpNestedPreScrollRange() {
        return getTotalScrollRange();
    }

    public vth h(vth vthVar) {
        vth vthVar2 = vfh.getFitsSystemWindows(this) ? vthVar : null;
        if (!w3b.equals(this.m, vthVar2)) {
            this.m = vthVar2;
            updateWillNotDraw();
            requestLayout();
        }
        return vthVar;
    }

    public void i() {
        this.f = 0;
    }

    public boolean isLiftOnScroll() {
        return this.M;
    }

    public boolean isLifted() {
        return this.L;
    }

    public boolean j(boolean z) {
        return k(z, !this.F);
    }

    public boolean k(boolean z, boolean z2) {
        if (!z2 || this.L == z) {
            return false;
        }
        this.L = z;
        refreshDrawableState();
        if (!this.M || !(getBackground() instanceof rp9)) {
            return true;
        }
        if (this.g1 != null) {
            startLiftOnScrollColorAnimation(z ? 0.0f : 255.0f, z ? 255.0f : 0.0f);
            return true;
        }
        startLiftOnScrollColorAnimation(z ? 0.0f : this.o1, z ? this.o1 : 0.0f);
        return true;
    }

    public boolean l(@l1b View view) {
        View viewFindLiftOnScrollTargetView = findLiftOnScrollTargetView(view);
        if (viewFindLiftOnScrollTargetView != null) {
            view = viewFindLiftOnScrollTargetView;
        }
        return view != null && (view.canScrollVertically(-1) || view.getScrollY() > 0);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        sp9.setParentAbsoluteElevation(this);
    }

    @Override // android.view.ViewGroup, android.view.View
    public int[] onCreateDrawableState(int i) {
        if (this.m1 == null) {
            this.m1 = new int[4];
        }
        int[] iArr = this.m1;
        int[] iArrOnCreateDrawableState = super.onCreateDrawableState(i + iArr.length);
        boolean z = this.H;
        int i2 = R.attr.state_liftable;
        if (!z) {
            i2 = -i2;
        }
        iArr[0] = i2;
        iArr[1] = (z && this.L) ? R.attr.state_lifted : -R.attr.state_lifted;
        int i3 = R.attr.state_collapsible;
        if (!z) {
            i3 = -i3;
        }
        iArr[2] = i3;
        iArr[3] = (z && this.L) ? R.attr.state_collapsed : -R.attr.state_collapsed;
        return View.mergeDrawableStates(iArrOnCreateDrawableState, iArr);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        clearLiftOnScrollTargetView();
    }

    @Override // android.widget.LinearLayout, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        boolean z2 = true;
        if (vfh.getFitsSystemWindows(this) && shouldOffsetFirstChild()) {
            int topInset = getTopInset();
            for (int childCount = getChildCount() - 1; childCount >= 0; childCount--) {
                vfh.offsetTopAndBottom(getChildAt(childCount), topInset);
            }
        }
        invalidateScrollRanges();
        this.e = false;
        int childCount2 = getChildCount();
        for (int i5 = 0; i5 < childCount2; i5++) {
            if (((e) getChildAt(i5).getLayoutParams()).getScrollInterpolator() != null) {
                this.e = true;
                break;
            }
        }
        Drawable drawable = this.n1;
        if (drawable != null) {
            drawable.setBounds(0, 0, getWidth(), getTopInset());
        }
        if (this.F) {
            return;
        }
        if (!this.M && !hasCollapsibleChild()) {
            z2 = false;
        }
        setLiftableState(z2);
    }

    @Override // android.widget.LinearLayout, android.view.View
    public void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        int mode = View.MeasureSpec.getMode(i2);
        if (mode != 1073741824 && vfh.getFitsSystemWindows(this) && shouldOffsetFirstChild()) {
            int measuredHeight = getMeasuredHeight();
            if (mode == Integer.MIN_VALUE) {
                measuredHeight = hq9.clamp(getMeasuredHeight() + getTopInset(), 0, View.MeasureSpec.getSize(i2));
            } else if (mode == 0) {
                measuredHeight += getTopInset();
            }
            setMeasuredDimension(getMeasuredWidth(), measuredHeight);
        }
        invalidateScrollRanges();
    }

    public boolean removeLiftOnScrollListener(@kya f fVar) {
        return this.j1.remove(fVar);
    }

    public void removeOnOffsetChangedListener(@l1b b bVar) {
        List<b> list = this.C;
        if (list == null || bVar == null) {
            return;
        }
        list.remove(bVar);
    }

    @Override // android.view.View
    @smd(21)
    public void setElevation(float f2) {
        super.setElevation(f2);
        sp9.setElevation(this, f2);
    }

    public void setExpanded(boolean z) {
        setExpanded(z, vfh.isLaidOut(this));
    }

    public void setLiftOnScroll(boolean z) {
        this.M = z;
    }

    public void setLiftOnScrollTargetView(@l1b View view) {
        this.N = -1;
        if (view == null) {
            clearLiftOnScrollTargetView();
        } else {
            this.Q = new WeakReference<>(view);
        }
    }

    public void setLiftOnScrollTargetViewId(@me7 int i) {
        this.N = i;
        clearLiftOnScrollTargetView();
    }

    public boolean setLiftable(boolean z) {
        this.F = true;
        return setLiftableState(z);
    }

    public void setLiftableOverrideEnabled(boolean z) {
        this.F = z;
    }

    public boolean setLifted(boolean z) {
        return k(z, true);
    }

    @Override // android.widget.LinearLayout
    public void setOrientation(int i) {
        if (i != 1) {
            throw new IllegalArgumentException("AppBarLayout is always vertical and does not support horizontal orientation");
        }
        super.setOrientation(i);
    }

    public void setStatusBarForeground(@l1b Drawable drawable) {
        Drawable drawable2 = this.n1;
        if (drawable2 != drawable) {
            if (drawable2 != null) {
                drawable2.setCallback(null);
            }
            Drawable drawableMutate = drawable != null ? drawable.mutate() : null;
            this.n1 = drawableMutate;
            if (drawableMutate != null) {
                if (drawableMutate.isStateful()) {
                    this.n1.setState(getDrawableState());
                }
                mi4.setLayoutDirection(this.n1, vfh.getLayoutDirection(this));
                this.n1.setVisible(getVisibility() == 0, false);
                this.n1.setCallback(this);
            }
            updateWillNotDraw();
            vfh.postInvalidateOnAnimation(this);
        }
    }

    public void setStatusBarForegroundColor(@m92 int i) {
        setStatusBarForeground(new ColorDrawable(i));
    }

    public void setStatusBarForegroundResource(@ui4 int i) {
        setStatusBarForeground(r20.getDrawable(getContext(), i));
    }

    @Deprecated
    public void setTargetElevation(float f2) {
        yjh.b(this, f2);
    }

    @Override // android.view.View
    public void setVisibility(int i) {
        super.setVisibility(i);
        boolean z = i == 0;
        Drawable drawable = this.n1;
        if (drawable != null) {
            drawable.setVisible(z, false);
        }
    }

    @Override // android.view.View
    public boolean verifyDrawable(@kya Drawable drawable) {
        return super.verifyDrawable(drawable) || drawable == this.n1;
    }

    public AppBarLayout(@kya Context context, @l1b AttributeSet attributeSet) {
        this(context, attributeSet, R.attr.appBarLayoutStyle);
    }

    public void setExpanded(boolean z, boolean z2) {
        setExpanded(z, z2, true);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public AppBarLayout(@kya Context context, @l1b AttributeSet attributeSet, int i) {
        int i2 = v1;
        super(wp9.wrap(context, attributeSet, i, i2), attributeSet, i);
        this.b = -1;
        this.c = -1;
        this.d = -1;
        this.f = 0;
        this.j1 = new ArrayList();
        Context context2 = getContext();
        setOrientation(1);
        if (getOutlineProvider() == ViewOutlineProvider.BACKGROUND) {
            yjh.a(this);
        }
        yjh.c(this, attributeSet, i, i2);
        TypedArray typedArrayObtainStyledAttributes = t7g.obtainStyledAttributes(context2, attributeSet, R.styleable.AppBarLayout, i, i2, new int[0]);
        vfh.setBackground(this, typedArrayObtainStyledAttributes.getDrawable(R.styleable.AppBarLayout_android_background));
        ColorStateList colorStateList = qp9.getColorStateList(context2, typedArrayObtainStyledAttributes, R.styleable.AppBarLayout_liftOnScrollColor);
        this.g1 = colorStateList;
        if (getBackground() instanceof ColorDrawable) {
            ColorDrawable colorDrawable = (ColorDrawable) getBackground();
            rp9 rp9Var = new rp9();
            rp9Var.setFillColor(ColorStateList.valueOf(colorDrawable.getColor()));
            if (colorStateList != null) {
                initializeLiftOnScrollWithColor(rp9Var);
            } else {
                initializeLiftOnScrollWithElevation(context2, rp9Var);
            }
            vfh.setBackground(this, rp9Var);
        }
        this.k1 = wja.resolveThemeDuration(context2, R.attr.motionDurationMedium2, getResources().getInteger(R.integer.app_bar_elevation_anim_duration));
        this.l1 = wja.resolveThemeInterpolator(context2, R.attr.motionEasingStandardInterpolator, qy.a);
        if (typedArrayObtainStyledAttributes.hasValue(R.styleable.AppBarLayout_expanded)) {
            setExpanded(typedArrayObtainStyledAttributes.getBoolean(R.styleable.AppBarLayout_expanded, false), false, false);
        }
        if (typedArrayObtainStyledAttributes.hasValue(R.styleable.AppBarLayout_elevation)) {
            yjh.b(this, typedArrayObtainStyledAttributes.getDimensionPixelSize(R.styleable.AppBarLayout_elevation, 0));
        }
        if (typedArrayObtainStyledAttributes.hasValue(R.styleable.AppBarLayout_android_keyboardNavigationCluster)) {
            setKeyboardNavigationCluster(typedArrayObtainStyledAttributes.getBoolean(R.styleable.AppBarLayout_android_keyboardNavigationCluster, false));
        }
        if (typedArrayObtainStyledAttributes.hasValue(R.styleable.AppBarLayout_android_touchscreenBlocksFocus)) {
            setTouchscreenBlocksFocus(typedArrayObtainStyledAttributes.getBoolean(R.styleable.AppBarLayout_android_touchscreenBlocksFocus, false));
        }
        this.o1 = getResources().getDimension(R.dimen.design_appbar_elevation);
        this.M = typedArrayObtainStyledAttributes.getBoolean(R.styleable.AppBarLayout_liftOnScroll, false);
        this.N = typedArrayObtainStyledAttributes.getResourceId(R.styleable.AppBarLayout_liftOnScrollTargetViewId, -1);
        setStatusBarForeground(typedArrayObtainStyledAttributes.getDrawable(R.styleable.AppBarLayout_statusBarForeground));
        typedArrayObtainStyledAttributes.recycle();
        vfh.setOnApplyWindowInsetsListener(this, new a());
    }

    private void setExpanded(boolean z, boolean z2, boolean z3) {
        this.f = (z ? 1 : 2) | (z2 ? 4 : 0) | (z3 ? 8 : 0);
        requestLayout();
    }

    public void removeOnOffsetChangedListener(g gVar) {
        removeOnOffsetChangedListener((b) gVar);
    }

    public void addOnOffsetChangedListener(g gVar) {
        addOnOffsetChangedListener((b) gVar);
    }

    @Override // android.widget.LinearLayout, android.view.ViewGroup
    public e generateLayoutParams(AttributeSet attributeSet) {
        return new e(getContext(), attributeSet);
    }
}
