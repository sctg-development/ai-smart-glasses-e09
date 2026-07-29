package com.google.android.material.navigation;

import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.RippleDrawable;
import android.text.TextUtils;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.view.menu.h;
import androidx.appcompat.view.menu.k;
import com.google.android.material.R;
import defpackage.fpd;
import defpackage.gx2;
import defpackage.i7;
import defpackage.ikc;
import defpackage.it5;
import defpackage.j7g;
import defpackage.kya;
import defpackage.l1b;
import defpackage.mi4;
import defpackage.qnf;
import defpackage.qp9;
import defpackage.qy;
import defpackage.ui4;
import defpackage.v1d;
import defpackage.veg;
import defpackage.vfh;
import defpackage.wja;
import defpackage.z54;
import defpackage.zj8;
import defpackage.zrd;

/* JADX INFO: loaded from: classes4.dex */
@fpd({fpd.a.LIBRARY_GROUP})
public abstract class NavigationBarItemView extends FrameLayout implements k.a {
    public static final int w1 = -1;
    public static final int[] x1 = {16842912};
    public static final d y1;
    public static final d z1;
    public float C;
    public int F;
    public boolean H;

    @l1b
    public final FrameLayout L;

    @l1b
    public final View M;
    public final ImageView N;
    public final ViewGroup Q;
    public boolean a;
    public ColorStateList b;

    @l1b
    public Drawable c;
    public int d;
    public int e;
    public float f;
    public final TextView g1;
    public final TextView h1;
    public int i1;

    @l1b
    public h j1;

    @l1b
    public ColorStateList k1;

    @l1b
    public Drawable l1;
    public float m;

    @l1b
    public Drawable m1;
    public ValueAnimator n1;
    public d o1;
    public float p1;
    public boolean q1;
    public int r1;
    public int s1;
    public boolean t1;
    public int u1;

    @l1b
    public com.google.android.material.badge.a v1;

    public class a implements View.OnLayoutChangeListener {
        public a() {
        }

        @Override // android.view.View.OnLayoutChangeListener
        public void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
            if (NavigationBarItemView.this.N.getVisibility() == 0) {
                NavigationBarItemView navigationBarItemView = NavigationBarItemView.this;
                navigationBarItemView.tryUpdateBadgeBounds(navigationBarItemView.N);
            }
        }
    }

    public class b implements Runnable {
        public final /* synthetic */ int a;

        public b(int i) {
            this.a = i;
        }

        @Override // java.lang.Runnable
        public void run() {
            NavigationBarItemView.this.updateActiveIndicatorLayoutParams(this.a);
        }
    }

    public class c implements ValueAnimator.AnimatorUpdateListener {
        public final /* synthetic */ float a;

        public c(float f) {
            this.a = f;
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            NavigationBarItemView.this.setActiveIndicatorProgress(((Float) valueAnimator.getAnimatedValue()).floatValue(), this.a);
        }
    }

    public static class d {
        public static final float a = 0.4f;
        public static final float b = 1.0f;
        public static final float c = 0.2f;

        private d() {
        }

        public float a(@it5(from = 0.0d, to = 1.0d) float f, @it5(from = 0.0d, to = 1.0d) float f2) {
            return qy.lerp(0.0f, 1.0f, f2 == 0.0f ? 0.8f : 0.0f, f2 == 0.0f ? 1.0f : 0.2f, f);
        }

        public float b(@it5(from = 0.0d, to = 1.0d) float f, @it5(from = 0.0d, to = 1.0d) float f2) {
            return qy.lerp(0.4f, 1.0f, f);
        }

        public float c(@it5(from = 0.0d, to = 1.0d) float f, @it5(from = 0.0d, to = 1.0d) float f2) {
            return 1.0f;
        }

        public void updateForProgress(@it5(from = 0.0d, to = 1.0d) float f, @it5(from = 0.0d, to = 1.0d) float f2, @kya View view) {
            view.setScaleX(b(f, f2));
            view.setScaleY(c(f, f2));
            view.setAlpha(a(f, f2));
        }

        public /* synthetic */ d(a aVar) {
            this();
        }
    }

    public static class e extends d {
        private e() {
            super(null);
        }

        @Override // com.google.android.material.navigation.NavigationBarItemView.d
        public float c(float f, float f2) {
            return b(f, f2);
        }

        public /* synthetic */ e(a aVar) {
            this();
        }
    }

    static {
        a aVar = null;
        y1 = new d(aVar);
        z1 = new e(aVar);
    }

    public NavigationBarItemView(@kya Context context) {
        super(context);
        this.a = false;
        this.i1 = -1;
        this.o1 = y1;
        this.p1 = 0.0f;
        this.q1 = false;
        this.r1 = 0;
        this.s1 = 0;
        this.t1 = false;
        this.u1 = 0;
        LayoutInflater.from(context).inflate(getItemLayoutResId(), (ViewGroup) this, true);
        this.L = (FrameLayout) findViewById(R.id.navigation_bar_item_icon_container);
        this.M = findViewById(R.id.navigation_bar_item_active_indicator_view);
        ImageView imageView = (ImageView) findViewById(R.id.navigation_bar_item_icon_view);
        this.N = imageView;
        ViewGroup viewGroup = (ViewGroup) findViewById(R.id.navigation_bar_item_labels_group);
        this.Q = viewGroup;
        TextView textView = (TextView) findViewById(R.id.navigation_bar_item_small_label_view);
        this.g1 = textView;
        TextView textView2 = (TextView) findViewById(R.id.navigation_bar_item_large_label_view);
        this.h1 = textView2;
        setBackgroundResource(getItemBackgroundResId());
        this.d = getResources().getDimensionPixelSize(getItemDefaultMarginResId());
        this.e = viewGroup.getPaddingBottom();
        vfh.setImportantForAccessibility(textView, 2);
        vfh.setImportantForAccessibility(textView2, 2);
        setFocusable(true);
        calculateTextScaleFactors(textView.getTextSize(), textView2.getTextSize());
        if (imageView != null) {
            imageView.addOnLayoutChangeListener(new a());
        }
    }

    private void calculateTextScaleFactors(float f, float f2) {
        this.f = f - f2;
        this.m = (f2 * 1.0f) / f;
        this.C = (f * 1.0f) / f2;
    }

    private static Drawable createItemBackgroundCompat(@kya ColorStateList colorStateList) {
        return new RippleDrawable(zrd.convertToRippleDrawableColor(colorStateList), null, null);
    }

    @l1b
    private FrameLayout getCustomParentForBadge(View view) {
        ImageView imageView = this.N;
        if (view == imageView && com.google.android.material.badge.b.a) {
            return (FrameLayout) imageView.getParent();
        }
        return null;
    }

    private View getIconOrContainer() {
        FrameLayout frameLayout = this.L;
        return frameLayout != null ? frameLayout : this.N;
    }

    private int getItemVisiblePosition() {
        ViewGroup viewGroup = (ViewGroup) getParent();
        int iIndexOfChild = viewGroup.indexOfChild(this);
        int i = 0;
        for (int i2 = 0; i2 < iIndexOfChild; i2++) {
            View childAt = viewGroup.getChildAt(i2);
            if ((childAt instanceof NavigationBarItemView) && childAt.getVisibility() == 0) {
                i++;
            }
        }
        return i;
    }

    private int getSuggestedIconHeight() {
        com.google.android.material.badge.a aVar = this.v1;
        int minimumHeight = aVar != null ? aVar.getMinimumHeight() / 2 : 0;
        return Math.max(minimumHeight, ((FrameLayout.LayoutParams) getIconOrContainer().getLayoutParams()).topMargin) + this.N.getMeasuredWidth() + minimumHeight;
    }

    private int getSuggestedIconWidth() {
        com.google.android.material.badge.a aVar = this.v1;
        int minimumWidth = aVar == null ? 0 : aVar.getMinimumWidth() - this.v1.getHorizontalOffset();
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) getIconOrContainer().getLayoutParams();
        return Math.max(minimumWidth, layoutParams.leftMargin) + this.N.getMeasuredWidth() + Math.max(minimumWidth, layoutParams.rightMargin);
    }

    private boolean hasBadge() {
        return this.v1 != null;
    }

    private boolean isActiveIndicatorResizeableAndUnlabeled() {
        return this.t1 && this.F == 2;
    }

    private void maybeAnimateActiveIndicatorToProgress(@it5(from = 0.0d, to = 1.0d) float f) {
        if (!this.q1 || !this.a || !vfh.isAttachedToWindow(this)) {
            setActiveIndicatorProgress(f, f);
            return;
        }
        ValueAnimator valueAnimator = this.n1;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            this.n1 = null;
        }
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(this.p1, f);
        this.n1 = valueAnimatorOfFloat;
        valueAnimatorOfFloat.addUpdateListener(new c(f));
        this.n1.setInterpolator(wja.resolveThemeInterpolator(getContext(), R.attr.motionEasingEmphasizedInterpolator, qy.b));
        this.n1.setDuration(wja.resolveThemeDuration(getContext(), R.attr.motionDurationLong2, getResources().getInteger(R.integer.material_motion_duration_long_1)));
        this.n1.start();
    }

    private void refreshChecked() {
        h hVar = this.j1;
        if (hVar != null) {
            setChecked(hVar.isChecked());
        }
    }

    private void refreshItemBackground() {
        Drawable drawableCreateItemBackgroundCompat = this.c;
        RippleDrawable rippleDrawable = null;
        boolean z = true;
        if (this.b != null) {
            Drawable activeIndicatorDrawable = getActiveIndicatorDrawable();
            if (this.q1 && getActiveIndicatorDrawable() != null && this.L != null && activeIndicatorDrawable != null) {
                rippleDrawable = new RippleDrawable(zrd.sanitizeRippleDrawableColor(this.b), null, activeIndicatorDrawable);
                z = false;
            } else if (drawableCreateItemBackgroundCompat == null) {
                drawableCreateItemBackgroundCompat = createItemBackgroundCompat(this.b);
            }
        }
        FrameLayout frameLayout = this.L;
        if (frameLayout != null) {
            vfh.setBackground(frameLayout, rippleDrawable);
        }
        vfh.setBackground(this, drawableCreateItemBackgroundCompat);
        setDefaultFocusHighlightEnabled(z);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setActiveIndicatorProgress(@it5(from = 0.0d, to = 1.0d) float f, float f2) {
        View view = this.M;
        if (view != null) {
            this.o1.updateForProgress(f, f2, view);
        }
        this.p1 = f;
    }

    private static void setTextAppearanceWithoutFontScaling(TextView textView, @qnf int i) {
        j7g.setTextAppearance(textView, i);
        int unscaledTextSize = qp9.getUnscaledTextSize(textView.getContext(), i, 0);
        if (unscaledTextSize != 0) {
            textView.setTextSize(0, unscaledTextSize);
        }
    }

    private static void setViewScaleValues(@kya View view, float f, float f2, int i) {
        view.setScaleX(f);
        view.setScaleY(f2);
        view.setVisibility(i);
    }

    private static void setViewTopMarginAndGravity(@kya View view, int i, int i2) {
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) view.getLayoutParams();
        layoutParams.topMargin = i;
        layoutParams.bottomMargin = i;
        layoutParams.gravity = i2;
        view.setLayoutParams(layoutParams);
    }

    private void tryAttachBadgeToAnchor(@l1b View view) {
        if (hasBadge() && view != null) {
            setClipChildren(false);
            setClipToPadding(false);
            com.google.android.material.badge.b.attachBadgeDrawable(this.v1, view, getCustomParentForBadge(view));
        }
    }

    private void tryRemoveBadgeFromAnchor(@l1b View view) {
        if (hasBadge()) {
            if (view != null) {
                setClipChildren(true);
                setClipToPadding(true);
                com.google.android.material.badge.b.detachBadgeDrawable(this.v1, view);
            }
            this.v1 = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void tryUpdateBadgeBounds(View view) {
        if (hasBadge()) {
            com.google.android.material.badge.b.setBadgeDrawableBounds(this.v1, view, getCustomParentForBadge(view));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void updateActiveIndicatorLayoutParams(int i) {
        if (this.M == null) {
            return;
        }
        int iMin = Math.min(this.r1, i - (this.u1 * 2));
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.M.getLayoutParams();
        layoutParams.height = isActiveIndicatorResizeableAndUnlabeled() ? iMin : this.s1;
        layoutParams.width = iMin;
        this.M.setLayoutParams(layoutParams);
    }

    private void updateActiveIndicatorTransform() {
        if (isActiveIndicatorResizeableAndUnlabeled()) {
            this.o1 = z1;
        } else {
            this.o1 = y1;
        }
    }

    private static void updateViewPaddingBottom(@kya View view, int i) {
        view.setPadding(view.getPaddingLeft(), view.getPaddingTop(), view.getPaddingRight(), i);
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        FrameLayout frameLayout = this.L;
        if (frameLayout != null && this.q1) {
            frameLayout.dispatchTouchEvent(motionEvent);
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    public void e() {
        f();
        this.j1 = null;
        this.p1 = 0.0f;
        this.a = false;
    }

    public void f() {
        tryRemoveBadgeFromAnchor(this.N);
    }

    @l1b
    public Drawable getActiveIndicatorDrawable() {
        View view = this.M;
        if (view == null) {
            return null;
        }
        return view.getBackground();
    }

    @l1b
    public com.google.android.material.badge.a getBadge() {
        return this.v1;
    }

    @ui4
    public int getItemBackgroundResId() {
        return R.drawable.mtrl_navigation_bar_item_background;
    }

    @Override // androidx.appcompat.view.menu.k.a
    @l1b
    public h getItemData() {
        return this.j1;
    }

    @z54
    public int getItemDefaultMarginResId() {
        return R.dimen.mtrl_navigation_bar_item_default_margin;
    }

    @zj8
    public abstract int getItemLayoutResId();

    public int getItemPosition() {
        return this.i1;
    }

    @Override // android.view.View
    public int getSuggestedMinimumHeight() {
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.Q.getLayoutParams();
        return getSuggestedIconHeight() + layoutParams.topMargin + this.Q.getMeasuredHeight() + layoutParams.bottomMargin;
    }

    @Override // android.view.View
    public int getSuggestedMinimumWidth() {
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.Q.getLayoutParams();
        return Math.max(getSuggestedIconWidth(), layoutParams.leftMargin + this.Q.getMeasuredWidth() + layoutParams.rightMargin);
    }

    @Override // androidx.appcompat.view.menu.k.a
    public void initialize(@kya h hVar, int i) {
        this.j1 = hVar;
        setCheckable(hVar.isCheckable());
        setChecked(hVar.isChecked());
        setEnabled(hVar.isEnabled());
        setIcon(hVar.getIcon());
        setTitle(hVar.getTitle());
        setId(hVar.getItemId());
        if (!TextUtils.isEmpty(hVar.getContentDescription())) {
            setContentDescription(hVar.getContentDescription());
        }
        veg.setTooltipText(this, !TextUtils.isEmpty(hVar.getTooltipText()) ? hVar.getTooltipText() : hVar.getTitle());
        setVisibility(hVar.isVisible() ? 0 : 8);
        this.a = true;
    }

    @Override // android.view.ViewGroup, android.view.View
    @kya
    public int[] onCreateDrawableState(int i) {
        int[] iArrOnCreateDrawableState = super.onCreateDrawableState(i + 1);
        h hVar = this.j1;
        if (hVar != null && hVar.isCheckable() && this.j1.isChecked()) {
            View.mergeDrawableStates(iArrOnCreateDrawableState, x1);
        }
        return iArrOnCreateDrawableState;
    }

    @Override // android.view.View
    public void onInitializeAccessibilityNodeInfo(@kya AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        com.google.android.material.badge.a aVar = this.v1;
        if (aVar != null && aVar.isVisible()) {
            CharSequence title = this.j1.getTitle();
            if (!TextUtils.isEmpty(this.j1.getContentDescription())) {
                title = this.j1.getContentDescription();
            }
            accessibilityNodeInfo.setContentDescription(((Object) title) + ", " + ((Object) this.v1.getContentDescription()));
        }
        i7 i7VarWrap = i7.wrap(accessibilityNodeInfo);
        i7VarWrap.setCollectionItemInfo(i7.g.obtain(0, 1, getItemVisiblePosition(), 1, false, isSelected()));
        if (isSelected()) {
            i7VarWrap.setClickable(false);
            i7VarWrap.removeAction(i7.a.j);
        }
        i7VarWrap.setRoleDescription(getResources().getString(R.string.item_view_role_description));
    }

    @Override // android.view.View
    public void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        post(new b(i));
    }

    @Override // androidx.appcompat.view.menu.k.a
    public boolean prefersCondensedTitle() {
        return false;
    }

    public void setActiveIndicatorDrawable(@l1b Drawable drawable) {
        View view = this.M;
        if (view == null) {
            return;
        }
        view.setBackgroundDrawable(drawable);
        refreshItemBackground();
    }

    public void setActiveIndicatorEnabled(boolean z) {
        this.q1 = z;
        refreshItemBackground();
        View view = this.M;
        if (view != null) {
            view.setVisibility(z ? 0 : 8);
            requestLayout();
        }
    }

    public void setActiveIndicatorHeight(int i) {
        this.s1 = i;
        updateActiveIndicatorLayoutParams(getWidth());
    }

    public void setActiveIndicatorMarginHorizontal(@v1d int i) {
        this.u1 = i;
        updateActiveIndicatorLayoutParams(getWidth());
    }

    public void setActiveIndicatorResizeable(boolean z) {
        this.t1 = z;
    }

    public void setActiveIndicatorWidth(int i) {
        this.r1 = i;
        updateActiveIndicatorLayoutParams(getWidth());
    }

    public void setBadge(@kya com.google.android.material.badge.a aVar) {
        if (this.v1 == aVar) {
            return;
        }
        if (hasBadge() && this.N != null) {
            Log.w("NavigationBar", "Multiple badges shouldn't be attached to one item.");
            tryRemoveBadgeFromAnchor(this.N);
        }
        this.v1 = aVar;
        ImageView imageView = this.N;
        if (imageView != null) {
            tryAttachBadgeToAnchor(imageView);
        }
    }

    @Override // androidx.appcompat.view.menu.k.a
    public void setCheckable(boolean z) {
        refreshDrawableState();
    }

    @Override // androidx.appcompat.view.menu.k.a
    public void setChecked(boolean z) {
        TextView textView = this.h1;
        textView.setPivotX(textView.getWidth() / 2);
        TextView textView2 = this.h1;
        textView2.setPivotY(textView2.getBaseline());
        TextView textView3 = this.g1;
        textView3.setPivotX(textView3.getWidth() / 2);
        TextView textView4 = this.g1;
        textView4.setPivotY(textView4.getBaseline());
        maybeAnimateActiveIndicatorToProgress(z ? 1.0f : 0.0f);
        int i = this.F;
        if (i != -1) {
            if (i == 0) {
                if (z) {
                    setViewTopMarginAndGravity(getIconOrContainer(), this.d, 49);
                    updateViewPaddingBottom(this.Q, this.e);
                    this.h1.setVisibility(0);
                } else {
                    setViewTopMarginAndGravity(getIconOrContainer(), this.d, 17);
                    updateViewPaddingBottom(this.Q, 0);
                    this.h1.setVisibility(4);
                }
                this.g1.setVisibility(4);
            } else if (i == 1) {
                updateViewPaddingBottom(this.Q, this.e);
                if (z) {
                    setViewTopMarginAndGravity(getIconOrContainer(), (int) (this.d + this.f), 49);
                    setViewScaleValues(this.h1, 1.0f, 1.0f, 0);
                    TextView textView5 = this.g1;
                    float f = this.m;
                    setViewScaleValues(textView5, f, f, 4);
                } else {
                    setViewTopMarginAndGravity(getIconOrContainer(), this.d, 49);
                    TextView textView6 = this.h1;
                    float f2 = this.C;
                    setViewScaleValues(textView6, f2, f2, 4);
                    setViewScaleValues(this.g1, 1.0f, 1.0f, 0);
                }
            } else if (i == 2) {
                setViewTopMarginAndGravity(getIconOrContainer(), this.d, 17);
                this.h1.setVisibility(8);
                this.g1.setVisibility(8);
            }
        } else if (this.H) {
            if (z) {
                setViewTopMarginAndGravity(getIconOrContainer(), this.d, 49);
                updateViewPaddingBottom(this.Q, this.e);
                this.h1.setVisibility(0);
            } else {
                setViewTopMarginAndGravity(getIconOrContainer(), this.d, 17);
                updateViewPaddingBottom(this.Q, 0);
                this.h1.setVisibility(4);
            }
            this.g1.setVisibility(4);
        } else {
            updateViewPaddingBottom(this.Q, this.e);
            if (z) {
                setViewTopMarginAndGravity(getIconOrContainer(), (int) (this.d + this.f), 49);
                setViewScaleValues(this.h1, 1.0f, 1.0f, 0);
                TextView textView7 = this.g1;
                float f3 = this.m;
                setViewScaleValues(textView7, f3, f3, 4);
            } else {
                setViewTopMarginAndGravity(getIconOrContainer(), this.d, 49);
                TextView textView8 = this.h1;
                float f4 = this.C;
                setViewScaleValues(textView8, f4, f4, 4);
                setViewScaleValues(this.g1, 1.0f, 1.0f, 0);
            }
        }
        refreshDrawableState();
        setSelected(z);
    }

    @Override // android.view.View, androidx.appcompat.view.menu.k.a
    public void setEnabled(boolean z) {
        super.setEnabled(z);
        this.g1.setEnabled(z);
        this.h1.setEnabled(z);
        this.N.setEnabled(z);
        if (z) {
            vfh.setPointerIcon(this, ikc.getSystemIcon(getContext(), 1002));
        } else {
            vfh.setPointerIcon(this, null);
        }
    }

    @Override // androidx.appcompat.view.menu.k.a
    public void setIcon(@l1b Drawable drawable) {
        if (drawable == this.l1) {
            return;
        }
        this.l1 = drawable;
        if (drawable != null) {
            Drawable.ConstantState constantState = drawable.getConstantState();
            if (constantState != null) {
                drawable = constantState.newDrawable();
            }
            drawable = mi4.wrap(drawable).mutate();
            this.m1 = drawable;
            ColorStateList colorStateList = this.k1;
            if (colorStateList != null) {
                mi4.setTintList(drawable, colorStateList);
            }
        }
        this.N.setImageDrawable(drawable);
    }

    public void setIconSize(int i) {
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.N.getLayoutParams();
        layoutParams.width = i;
        layoutParams.height = i;
        this.N.setLayoutParams(layoutParams);
    }

    public void setIconTintList(@l1b ColorStateList colorStateList) {
        Drawable drawable;
        this.k1 = colorStateList;
        if (this.j1 == null || (drawable = this.m1) == null) {
            return;
        }
        mi4.setTintList(drawable, colorStateList);
        this.m1.invalidateSelf();
    }

    public void setItemBackground(int i) {
        setItemBackground(i == 0 ? null : gx2.getDrawable(getContext(), i));
    }

    public void setItemPaddingBottom(int i) {
        if (this.e != i) {
            this.e = i;
            refreshChecked();
        }
    }

    public void setItemPaddingTop(int i) {
        if (this.d != i) {
            this.d = i;
            refreshChecked();
        }
    }

    public void setItemPosition(int i) {
        this.i1 = i;
    }

    public void setItemRippleColor(@l1b ColorStateList colorStateList) {
        this.b = colorStateList;
        refreshItemBackground();
    }

    public void setLabelVisibilityMode(int i) {
        if (this.F != i) {
            this.F = i;
            updateActiveIndicatorTransform();
            updateActiveIndicatorLayoutParams(getWidth());
            refreshChecked();
        }
    }

    public void setShifting(boolean z) {
        if (this.H != z) {
            this.H = z;
            refreshChecked();
        }
    }

    @Override // androidx.appcompat.view.menu.k.a
    public void setShortcut(boolean z, char c2) {
    }

    public void setTextAppearanceActive(@qnf int i) {
        setTextAppearanceWithoutFontScaling(this.h1, i);
        calculateTextScaleFactors(this.g1.getTextSize(), this.h1.getTextSize());
        TextView textView = this.h1;
        textView.setTypeface(textView.getTypeface(), 1);
    }

    public void setTextAppearanceInactive(@qnf int i) {
        setTextAppearanceWithoutFontScaling(this.g1, i);
        calculateTextScaleFactors(this.g1.getTextSize(), this.h1.getTextSize());
    }

    public void setTextColor(@l1b ColorStateList colorStateList) {
        if (colorStateList != null) {
            this.g1.setTextColor(colorStateList);
            this.h1.setTextColor(colorStateList);
        }
    }

    @Override // androidx.appcompat.view.menu.k.a
    public void setTitle(@l1b CharSequence charSequence) {
        this.g1.setText(charSequence);
        this.h1.setText(charSequence);
        h hVar = this.j1;
        if (hVar == null || TextUtils.isEmpty(hVar.getContentDescription())) {
            setContentDescription(charSequence);
        }
        h hVar2 = this.j1;
        if (hVar2 != null && !TextUtils.isEmpty(hVar2.getTooltipText())) {
            charSequence = this.j1.getTooltipText();
        }
        veg.setTooltipText(this, charSequence);
    }

    @Override // androidx.appcompat.view.menu.k.a
    public boolean showsIcon() {
        return true;
    }

    public void setItemBackground(@l1b Drawable drawable) {
        if (drawable != null && drawable.getConstantState() != null) {
            drawable = drawable.getConstantState().newDrawable().mutate();
        }
        this.c = drawable;
        refreshItemBackground();
    }
}
