package androidx.appcompat.widget;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.content.Context;
import android.content.res.Configuration;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.SparseArray;
import android.view.Menu;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewPropertyAnimator;
import android.view.Window;
import android.view.WindowInsets;
import android.widget.OverScroller;
import androidx.appcompat.R;
import androidx.appcompat.view.menu.j;
import defpackage.aua;
import defpackage.bua;
import defpackage.cua;
import defpackage.dua;
import defpackage.fpd;
import defpackage.hk3;
import defpackage.ik3;
import defpackage.kya;
import defpackage.l1b;
import defpackage.nrf;
import defpackage.smd;
import defpackage.vfh;
import defpackage.vth;
import defpackage.yr7;

/* JADX INFO: loaded from: classes.dex */
@fpd({fpd.a.LIBRARY_GROUP_PREFIX})
@nrf({"UnknownNullness"})
public class ActionBarOverlayLayout extends ViewGroup implements hk3, cua, aua, bua {
    public static final String x1 = "ActionBarOverlayLayout";
    public static final int y1 = 600;
    public static final int[] z1 = {R.attr.actionBarSize, android.R.attr.windowContentOverlay};
    public boolean C;
    public boolean F;
    public boolean H;
    public boolean L;
    public int M;
    public int N;
    public final Rect Q;
    public int a;
    public int b;
    public ContentFrameLayout c;
    public ActionBarContainer d;
    public ik3 e;
    public Drawable f;
    public final Rect g1;
    public final Rect h1;
    public final Rect i1;
    public final Rect j1;
    public final Rect k1;
    public final Rect l1;
    public boolean m;

    @kya
    public vth m1;

    @kya
    public vth n1;

    @kya
    public vth o1;

    @kya
    public vth p1;
    public d q1;
    public OverScroller r1;
    public ViewPropertyAnimator s1;
    public final AnimatorListenerAdapter t1;
    public final Runnable u1;
    public final Runnable v1;
    public final dua w1;

    public class a extends AnimatorListenerAdapter {
        public a() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
            ActionBarOverlayLayout actionBarOverlayLayout = ActionBarOverlayLayout.this;
            actionBarOverlayLayout.s1 = null;
            actionBarOverlayLayout.L = false;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            ActionBarOverlayLayout actionBarOverlayLayout = ActionBarOverlayLayout.this;
            actionBarOverlayLayout.s1 = null;
            actionBarOverlayLayout.L = false;
        }
    }

    public class b implements Runnable {
        public b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            ActionBarOverlayLayout.this.b();
            ActionBarOverlayLayout actionBarOverlayLayout = ActionBarOverlayLayout.this;
            actionBarOverlayLayout.s1 = actionBarOverlayLayout.d.animate().translationY(0.0f).setListener(ActionBarOverlayLayout.this.t1);
        }
    }

    public class c implements Runnable {
        public c() {
        }

        @Override // java.lang.Runnable
        public void run() {
            ActionBarOverlayLayout.this.b();
            ActionBarOverlayLayout actionBarOverlayLayout = ActionBarOverlayLayout.this;
            actionBarOverlayLayout.s1 = actionBarOverlayLayout.d.animate().translationY(-ActionBarOverlayLayout.this.d.getHeight()).setListener(ActionBarOverlayLayout.this.t1);
        }
    }

    public interface d {
        void enableContentAnimations(boolean z);

        void hideForSystem();

        void onContentScrollStarted();

        void onContentScrollStopped();

        void onWindowVisibilityChanged(int i);

        void showForSystem();
    }

    public static class e extends ViewGroup.MarginLayoutParams {
        public e(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
        }

        public e(int i, int i2) {
            super(i, i2);
        }

        public e(ViewGroup.LayoutParams layoutParams) {
            super(layoutParams);
        }

        public e(ViewGroup.MarginLayoutParams marginLayoutParams) {
            super(marginLayoutParams);
        }
    }

    public ActionBarOverlayLayout(@kya Context context) {
        this(context, null);
    }

    private void addActionBarHideOffset() {
        b();
        this.v1.run();
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    private boolean applyInsets(@kya View view, @kya Rect rect, boolean z, boolean z2, boolean z3, boolean z4) {
        boolean z5;
        e eVar = (e) view.getLayoutParams();
        if (z) {
            int i = ((ViewGroup.MarginLayoutParams) eVar).leftMargin;
            int i2 = rect.left;
            if (i != i2) {
                ((ViewGroup.MarginLayoutParams) eVar).leftMargin = i2;
                z5 = true;
            } else {
                z5 = false;
            }
        } else {
            z5 = false;
        }
        if (z2) {
            int i3 = ((ViewGroup.MarginLayoutParams) eVar).topMargin;
            int i4 = rect.top;
            if (i3 != i4) {
                ((ViewGroup.MarginLayoutParams) eVar).topMargin = i4;
                z5 = true;
            }
        }
        if (z4) {
            int i5 = ((ViewGroup.MarginLayoutParams) eVar).rightMargin;
            int i6 = rect.right;
            if (i5 != i6) {
                ((ViewGroup.MarginLayoutParams) eVar).rightMargin = i6;
                z5 = true;
            }
        }
        if (z3) {
            int i7 = ((ViewGroup.MarginLayoutParams) eVar).bottomMargin;
            int i8 = rect.bottom;
            if (i7 != i8) {
                ((ViewGroup.MarginLayoutParams) eVar).bottomMargin = i8;
                return true;
            }
        }
        return z5;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private ik3 getDecorToolbar(View view) {
        if (view instanceof ik3) {
            return (ik3) view;
        }
        if (view instanceof Toolbar) {
            return ((Toolbar) view).getWrapper();
        }
        throw new IllegalStateException("Can't make a decor toolbar out of " + view.getClass().getSimpleName());
    }

    private void init(Context context) {
        TypedArray typedArrayObtainStyledAttributes = getContext().getTheme().obtainStyledAttributes(z1);
        this.a = typedArrayObtainStyledAttributes.getDimensionPixelSize(0, 0);
        Drawable drawable = typedArrayObtainStyledAttributes.getDrawable(1);
        this.f = drawable;
        setWillNotDraw(drawable == null);
        typedArrayObtainStyledAttributes.recycle();
        this.m = context.getApplicationInfo().targetSdkVersion < 19;
        this.r1 = new OverScroller(context);
    }

    private void postAddActionBarHideOffset() {
        b();
        postDelayed(this.v1, 600L);
    }

    private void postRemoveActionBarHideOffset() {
        b();
        postDelayed(this.u1, 600L);
    }

    private void removeActionBarHideOffset() {
        b();
        this.u1.run();
    }

    private boolean shouldHideActionBarOnFling(float f) {
        this.r1.fling(0, 0, 0, (int) f, 0, 0, Integer.MIN_VALUE, Integer.MAX_VALUE);
        return this.r1.getFinalY() > this.d.getHeight();
    }

    @Override // android.view.ViewGroup
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public e generateDefaultLayoutParams() {
        return new e(-1, -1);
    }

    public void b() {
        removeCallbacks(this.u1);
        removeCallbacks(this.v1);
        ViewPropertyAnimator viewPropertyAnimator = this.s1;
        if (viewPropertyAnimator != null) {
            viewPropertyAnimator.cancel();
        }
    }

    public void c() {
        if (this.c == null) {
            this.c = (ContentFrameLayout) findViewById(R.id.action_bar_activity_content);
            this.d = (ActionBarContainer) findViewById(R.id.action_bar_container);
            this.e = getDecorToolbar(findViewById(R.id.action_bar));
        }
    }

    @Override // defpackage.hk3
    public boolean canShowOverflowMenu() {
        c();
        return this.e.canShowOverflowMenu();
    }

    @Override // android.view.ViewGroup
    public boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof e;
    }

    @Override // defpackage.hk3
    public void dismissPopups() {
        c();
        this.e.dismissPopupMenus();
    }

    @Override // android.view.View
    public void draw(Canvas canvas) {
        super.draw(canvas);
        if (this.f == null || this.m) {
            return;
        }
        int bottom = this.d.getVisibility() == 0 ? (int) (this.d.getBottom() + this.d.getTranslationY() + 0.5f) : 0;
        this.f.setBounds(0, bottom, getWidth(), this.f.getIntrinsicHeight() + bottom);
        this.f.draw(canvas);
    }

    @Override // android.view.View
    public boolean fitSystemWindows(Rect rect) {
        return super.fitSystemWindows(rect);
    }

    public int getActionBarHideOffset() {
        ActionBarContainer actionBarContainer = this.d;
        if (actionBarContainer != null) {
            return -((int) actionBarContainer.getTranslationY());
        }
        return 0;
    }

    @Override // android.view.ViewGroup, defpackage.cua
    public int getNestedScrollAxes() {
        return this.w1.getNestedScrollAxes();
    }

    @Override // defpackage.hk3
    public CharSequence getTitle() {
        c();
        return this.e.getTitle();
    }

    @Override // defpackage.hk3
    public boolean hasIcon() {
        c();
        return this.e.hasIcon();
    }

    @Override // defpackage.hk3
    public boolean hasLogo() {
        c();
        return this.e.hasLogo();
    }

    @Override // defpackage.hk3
    public boolean hideOverflowMenu() {
        c();
        return this.e.hideOverflowMenu();
    }

    @Override // defpackage.hk3
    public void initFeature(int i) {
        c();
        if (i == 2) {
            this.e.initProgress();
        } else if (i == 5) {
            this.e.initIndeterminateProgress();
        } else {
            if (i != 109) {
                return;
            }
            setOverlayMode(true);
        }
    }

    public boolean isHideOnContentScrollEnabled() {
        return this.H;
    }

    public boolean isInOverlayMode() {
        return this.C;
    }

    @Override // defpackage.hk3
    public boolean isOverflowMenuShowPending() {
        c();
        return this.e.isOverflowMenuShowPending();
    }

    @Override // defpackage.hk3
    public boolean isOverflowMenuShowing() {
        c();
        return this.e.isOverflowMenuShowing();
    }

    @Override // android.view.View
    @smd(21)
    public WindowInsets onApplyWindowInsets(@kya WindowInsets windowInsets) {
        c();
        vth windowInsetsCompat = vth.toWindowInsetsCompat(windowInsets, this);
        boolean zApplyInsets = applyInsets(this.d, new Rect(windowInsetsCompat.getSystemWindowInsetLeft(), windowInsetsCompat.getSystemWindowInsetTop(), windowInsetsCompat.getSystemWindowInsetRight(), windowInsetsCompat.getSystemWindowInsetBottom()), true, true, false, true);
        vfh.computeSystemWindowInsets(this, windowInsetsCompat, this.Q);
        Rect rect = this.Q;
        vth vthVarInset = windowInsetsCompat.inset(rect.left, rect.top, rect.right, rect.bottom);
        this.m1 = vthVarInset;
        boolean z = true;
        if (!this.n1.equals(vthVarInset)) {
            this.n1 = this.m1;
            zApplyInsets = true;
        }
        if (this.g1.equals(this.Q)) {
            z = zApplyInsets;
        } else {
            this.g1.set(this.Q);
        }
        if (z) {
            requestLayout();
        }
        return windowInsetsCompat.consumeDisplayCutout().consumeSystemWindowInsets().consumeStableInsets().toWindowInsets();
    }

    @Override // android.view.View
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        init(getContext());
        vfh.requestApplyInsets(this);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        b();
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int childCount = getChildCount();
        int paddingLeft = getPaddingLeft();
        int paddingTop = getPaddingTop();
        for (int i5 = 0; i5 < childCount; i5++) {
            View childAt = getChildAt(i5);
            if (childAt.getVisibility() != 8) {
                e eVar = (e) childAt.getLayoutParams();
                int measuredWidth = childAt.getMeasuredWidth();
                int measuredHeight = childAt.getMeasuredHeight();
                int i6 = ((ViewGroup.MarginLayoutParams) eVar).leftMargin + paddingLeft;
                int i7 = ((ViewGroup.MarginLayoutParams) eVar).topMargin + paddingTop;
                childAt.layout(i6, i7, measuredWidth + i6, measuredHeight + i7);
            }
        }
    }

    @Override // android.view.View
    public void onMeasure(int i, int i2) {
        int measuredHeight;
        c();
        measureChildWithMargins(this.d, i, 0, i2, 0);
        e eVar = (e) this.d.getLayoutParams();
        int iMax = Math.max(0, this.d.getMeasuredWidth() + ((ViewGroup.MarginLayoutParams) eVar).leftMargin + ((ViewGroup.MarginLayoutParams) eVar).rightMargin);
        int iMax2 = Math.max(0, this.d.getMeasuredHeight() + ((ViewGroup.MarginLayoutParams) eVar).topMargin + ((ViewGroup.MarginLayoutParams) eVar).bottomMargin);
        int iCombineMeasuredStates = View.combineMeasuredStates(0, this.d.getMeasuredState());
        boolean z = (vfh.getWindowSystemUiVisibility(this) & 256) != 0;
        if (z) {
            measuredHeight = this.a;
            if (this.F && this.d.getTabContainer() != null) {
                measuredHeight += this.a;
            }
        } else {
            measuredHeight = this.d.getVisibility() != 8 ? this.d.getMeasuredHeight() : 0;
        }
        this.h1.set(this.Q);
        vth vthVar = this.m1;
        this.o1 = vthVar;
        if (this.C || z) {
            this.o1 = new vth.b(this.o1).setSystemWindowInsets(yr7.of(vthVar.getSystemWindowInsetLeft(), this.o1.getSystemWindowInsetTop() + measuredHeight, this.o1.getSystemWindowInsetRight(), this.o1.getSystemWindowInsetBottom())).build();
        } else {
            Rect rect = this.h1;
            rect.top += measuredHeight;
            rect.bottom = rect.bottom;
            this.o1 = vthVar.inset(0, measuredHeight, 0, 0);
        }
        applyInsets(this.c, this.h1, true, true, true, true);
        if (!this.p1.equals(this.o1)) {
            vth vthVar2 = this.o1;
            this.p1 = vthVar2;
            vfh.dispatchApplyWindowInsets(this.c, vthVar2);
        }
        measureChildWithMargins(this.c, i, 0, i2, 0);
        e eVar2 = (e) this.c.getLayoutParams();
        int iMax3 = Math.max(iMax, this.c.getMeasuredWidth() + ((ViewGroup.MarginLayoutParams) eVar2).leftMargin + ((ViewGroup.MarginLayoutParams) eVar2).rightMargin);
        int iMax4 = Math.max(iMax2, this.c.getMeasuredHeight() + ((ViewGroup.MarginLayoutParams) eVar2).topMargin + ((ViewGroup.MarginLayoutParams) eVar2).bottomMargin);
        int iCombineMeasuredStates2 = View.combineMeasuredStates(iCombineMeasuredStates, this.c.getMeasuredState());
        setMeasuredDimension(View.resolveSizeAndState(Math.max(iMax3 + getPaddingLeft() + getPaddingRight(), getSuggestedMinimumWidth()), i, iCombineMeasuredStates2), View.resolveSizeAndState(Math.max(iMax4 + getPaddingTop() + getPaddingBottom(), getSuggestedMinimumHeight()), i2, iCombineMeasuredStates2 << 16));
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, defpackage.cua
    public boolean onNestedFling(View view, float f, float f2, boolean z) {
        if (!this.H || !z) {
            return false;
        }
        if (shouldHideActionBarOnFling(f2)) {
            addActionBarHideOffset();
        } else {
            removeActionBarHideOffset();
        }
        this.L = true;
        return true;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, defpackage.cua
    public boolean onNestedPreFling(View view, float f, float f2) {
        return false;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, defpackage.cua
    public void onNestedPreScroll(View view, int i, int i2, int[] iArr) {
    }

    @Override // defpackage.bua
    public void onNestedScroll(View view, int i, int i2, int i3, int i4, int i5, int[] iArr) {
        onNestedScroll(view, i, i2, i3, i4, i5);
    }

    @Override // defpackage.aua
    public void onNestedScrollAccepted(View view, View view2, int i, int i2) {
        if (i2 == 0) {
            onNestedScrollAccepted(view, view2, i);
        }
    }

    @Override // defpackage.aua
    public boolean onStartNestedScroll(View view, View view2, int i, int i2) {
        return i2 == 0 && onStartNestedScroll(view, view2, i);
    }

    @Override // defpackage.aua
    public void onStopNestedScroll(View view, int i) {
        if (i == 0) {
            onStopNestedScroll(view);
        }
    }

    @Override // android.view.View
    @Deprecated
    public void onWindowSystemUiVisibilityChanged(int i) {
        super.onWindowSystemUiVisibilityChanged(i);
        c();
        int i2 = this.N ^ i;
        this.N = i;
        boolean z = (i & 4) == 0;
        boolean z2 = (i & 256) != 0;
        d dVar = this.q1;
        if (dVar != null) {
            dVar.enableContentAnimations(!z2);
            if (z || !z2) {
                this.q1.showForSystem();
            } else {
                this.q1.hideForSystem();
            }
        }
        if ((i2 & 256) == 0 || this.q1 == null) {
            return;
        }
        vfh.requestApplyInsets(this);
    }

    @Override // android.view.View
    public void onWindowVisibilityChanged(int i) {
        super.onWindowVisibilityChanged(i);
        this.b = i;
        d dVar = this.q1;
        if (dVar != null) {
            dVar.onWindowVisibilityChanged(i);
        }
    }

    @Override // defpackage.hk3
    public void restoreToolbarHierarchyState(SparseArray<Parcelable> sparseArray) {
        c();
        this.e.restoreHierarchyState(sparseArray);
    }

    @Override // defpackage.hk3
    public void saveToolbarHierarchyState(SparseArray<Parcelable> sparseArray) {
        c();
        this.e.saveHierarchyState(sparseArray);
    }

    public void setActionBarHideOffset(int i) {
        b();
        this.d.setTranslationY(-Math.max(0, Math.min(i, this.d.getHeight())));
    }

    public void setActionBarVisibilityCallback(d dVar) {
        this.q1 = dVar;
        if (getWindowToken() != null) {
            this.q1.onWindowVisibilityChanged(this.b);
            int i = this.N;
            if (i != 0) {
                onWindowSystemUiVisibilityChanged(i);
                vfh.requestApplyInsets(this);
            }
        }
    }

    public void setHasNonEmbeddedTabs(boolean z) {
        this.F = z;
    }

    public void setHideOnContentScrollEnabled(boolean z) {
        if (z != this.H) {
            this.H = z;
            if (z) {
                return;
            }
            b();
            setActionBarHideOffset(0);
        }
    }

    @Override // defpackage.hk3
    public void setIcon(int i) {
        c();
        this.e.setIcon(i);
    }

    @Override // defpackage.hk3
    public void setLogo(int i) {
        c();
        this.e.setLogo(i);
    }

    @Override // defpackage.hk3
    public void setMenu(Menu menu, j.a aVar) {
        c();
        this.e.setMenu(menu, aVar);
    }

    @Override // defpackage.hk3
    public void setMenuPrepared() {
        c();
        this.e.setMenuPrepared();
    }

    public void setOverlayMode(boolean z) {
        this.C = z;
        this.m = z && getContext().getApplicationInfo().targetSdkVersion < 19;
    }

    public void setShowingForActionMode(boolean z) {
    }

    @Override // defpackage.hk3
    public void setUiOptions(int i) {
    }

    @Override // defpackage.hk3
    public void setWindowCallback(Window.Callback callback) {
        c();
        this.e.setWindowCallback(callback);
    }

    @Override // defpackage.hk3
    public void setWindowTitle(CharSequence charSequence) {
        c();
        this.e.setWindowTitle(charSequence);
    }

    @Override // android.view.ViewGroup
    public boolean shouldDelayChildPressedState() {
        return false;
    }

    @Override // defpackage.hk3
    public boolean showOverflowMenu() {
        c();
        return this.e.showOverflowMenu();
    }

    public ActionBarOverlayLayout(@kya Context context, @l1b AttributeSet attributeSet) {
        super(context, attributeSet);
        this.b = 0;
        this.Q = new Rect();
        this.g1 = new Rect();
        this.h1 = new Rect();
        this.i1 = new Rect();
        this.j1 = new Rect();
        this.k1 = new Rect();
        this.l1 = new Rect();
        vth vthVar = vth.c;
        this.m1 = vthVar;
        this.n1 = vthVar;
        this.o1 = vthVar;
        this.p1 = vthVar;
        this.t1 = new a();
        this.u1 = new b();
        this.v1 = new c();
        init(context);
        this.w1 = new dua(this);
    }

    @Override // android.view.ViewGroup
    public e generateLayoutParams(AttributeSet attributeSet) {
        return new e(getContext(), attributeSet);
    }

    @Override // defpackage.aua
    public void onNestedPreScroll(View view, int i, int i2, int[] iArr, int i3) {
        if (i3 == 0) {
            onNestedPreScroll(view, i, i2, iArr);
        }
    }

    @Override // defpackage.aua
    public void onNestedScroll(View view, int i, int i2, int i3, int i4, int i5) {
        if (i5 == 0) {
            onNestedScroll(view, i, i2, i3, i4);
        }
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, defpackage.cua
    public void onNestedScrollAccepted(View view, View view2, int i) {
        this.w1.onNestedScrollAccepted(view, view2, i);
        this.M = getActionBarHideOffset();
        b();
        d dVar = this.q1;
        if (dVar != null) {
            dVar.onContentScrollStarted();
        }
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, defpackage.cua
    public boolean onStartNestedScroll(View view, View view2, int i) {
        if ((i & 2) == 0 || this.d.getVisibility() != 0) {
            return false;
        }
        return this.H;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, defpackage.cua
    public void onStopNestedScroll(View view) {
        if (this.H && !this.L) {
            if (this.M <= this.d.getHeight()) {
                postRemoveActionBarHideOffset();
            } else {
                postAddActionBarHideOffset();
            }
        }
        d dVar = this.q1;
        if (dVar != null) {
            dVar.onContentScrollStopped();
        }
    }

    @Override // android.view.ViewGroup
    public ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return new e(layoutParams);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, defpackage.cua
    public void onNestedScroll(View view, int i, int i2, int i3, int i4) {
        int i5 = this.M + i2;
        this.M = i5;
        setActionBarHideOffset(i5);
    }

    @Override // defpackage.hk3
    public void setIcon(Drawable drawable) {
        c();
        this.e.setIcon(drawable);
    }
}
