package com.google.android.material.floatingactionbutton;

import android.animation.Animator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.Log;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.google.android.material.R;
import com.google.android.material.appbar.AppBarLayout;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.google.android.material.internal.VisibilityAwareImageButton;
import com.google.android.material.stateful.ExtendableSavedState;
import defpackage.c04;
import defpackage.cz;
import defpackage.fpd;
import defpackage.fqc;
import defpackage.gdg;
import defpackage.hqe;
import defpackage.j20;
import defpackage.jjh;
import defpackage.kdg;
import defpackage.kpe;
import defpackage.kya;
import defpackage.l1b;
import defpackage.m92;
import defpackage.me7;
import defpackage.mi4;
import defpackage.mkh;
import defpackage.mng;
import defpackage.mpe;
import defpackage.n20;
import defpackage.qp9;
import defpackage.r45;
import defpackage.smd;
import defpackage.t45;
import defpackage.t7g;
import defpackage.ui4;
import defpackage.uja;
import defpackage.v1d;
import defpackage.vfh;
import defpackage.wp9;
import defpackage.z54;
import defpackage.zt5;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public class FloatingActionButton extends VisibilityAwareImageButton implements gdg, kdg, r45, hqe, CoordinatorLayout.b {
    public static final String j1 = "FloatingActionButton";
    public static final String k1 = "expandableWidgetHelper";
    public static final int l1 = R.style.Widget_Design_FloatingActionButton;
    public static final int m1 = 1;
    public static final int n1 = 0;
    public static final int o1 = -1;
    public static final int p1 = 0;
    public static final int q1 = 470;
    public int C;
    public int F;
    public int H;
    public int L;
    public boolean M;
    public final Rect N;
    public final Rect Q;

    @l1b
    public ColorStateList b;

    @l1b
    public PorterDuff.Mode c;

    @l1b
    public ColorStateList d;

    @l1b
    public PorterDuff.Mode e;

    @l1b
    public ColorStateList f;

    @kya
    public final n20 g1;

    @kya
    public final t45 h1;
    public com.google.android.material.floatingactionbutton.a i1;
    public int m;

    public static class BaseBehavior<T extends FloatingActionButton> extends CoordinatorLayout.c<T> {
        public static final boolean i = true;
        public Rect f;
        public b g;
        public boolean h;

        public BaseBehavior() {
            this.h = true;
        }

        private static boolean isBottomSheet(@kya View view) {
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            if (layoutParams instanceof CoordinatorLayout.g) {
                return ((CoordinatorLayout.g) layoutParams).getBehavior() instanceof BottomSheetBehavior;
            }
            return false;
        }

        private void offsetIfNeeded(@kya CoordinatorLayout coordinatorLayout, @kya FloatingActionButton floatingActionButton) {
            int i2;
            Rect rect = floatingActionButton.N;
            if (rect == null || rect.centerX() <= 0 || rect.centerY() <= 0) {
                return;
            }
            CoordinatorLayout.g gVar = (CoordinatorLayout.g) floatingActionButton.getLayoutParams();
            int i3 = 0;
            if (floatingActionButton.getRight() >= coordinatorLayout.getWidth() - ((ViewGroup.MarginLayoutParams) gVar).rightMargin) {
                i2 = rect.right;
            } else {
                i2 = floatingActionButton.getLeft() <= ((ViewGroup.MarginLayoutParams) gVar).leftMargin ? -rect.left : 0;
            }
            if (floatingActionButton.getBottom() >= coordinatorLayout.getHeight() - ((ViewGroup.MarginLayoutParams) gVar).bottomMargin) {
                i3 = rect.bottom;
            } else if (floatingActionButton.getTop() <= ((ViewGroup.MarginLayoutParams) gVar).topMargin) {
                i3 = -rect.top;
            }
            if (i3 != 0) {
                vfh.offsetTopAndBottom(floatingActionButton, i3);
            }
            if (i2 != 0) {
                vfh.offsetLeftAndRight(floatingActionButton, i2);
            }
        }

        private boolean shouldUpdateVisibility(@kya View view, @kya FloatingActionButton floatingActionButton) {
            return this.h && ((CoordinatorLayout.g) floatingActionButton.getLayoutParams()).getAnchorId() == view.getId() && floatingActionButton.getUserSetVisibility() == 0;
        }

        private boolean updateFabVisibilityForAppBarLayout(CoordinatorLayout coordinatorLayout, @kya AppBarLayout appBarLayout, @kya FloatingActionButton floatingActionButton) {
            if (!shouldUpdateVisibility(appBarLayout, floatingActionButton)) {
                return false;
            }
            if (this.f == null) {
                this.f = new Rect();
            }
            Rect rect = this.f;
            c04.getDescendantRect(coordinatorLayout, appBarLayout, rect);
            if (rect.bottom <= appBarLayout.getMinimumHeightForVisibleOverlappingContent()) {
                floatingActionButton.c(this.g, false);
                return true;
            }
            floatingActionButton.d(this.g, false);
            return true;
        }

        private boolean updateFabVisibilityForBottomSheet(@kya View view, @kya FloatingActionButton floatingActionButton) {
            if (!shouldUpdateVisibility(view, floatingActionButton)) {
                return false;
            }
            if (view.getTop() < (floatingActionButton.getHeight() / 2) + ((ViewGroup.MarginLayoutParams) ((CoordinatorLayout.g) floatingActionButton.getLayoutParams())).topMargin) {
                floatingActionButton.c(this.g, false);
                return true;
            }
            floatingActionButton.d(this.g, false);
            return true;
        }

        public boolean isAutoHideEnabled() {
            return this.h;
        }

        @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
        public void onAttachedToLayoutParams(@kya CoordinatorLayout.g gVar) {
            if (gVar.h == 0) {
                gVar.h = 80;
            }
        }

        public void setAutoHideEnabled(boolean z) {
            this.h = z;
        }

        @mkh
        public void setInternalAutoHideListener(b bVar) {
            this.g = bVar;
        }

        @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
        public boolean getInsetDodgeRect(@kya CoordinatorLayout coordinatorLayout, @kya FloatingActionButton floatingActionButton, @kya Rect rect) {
            Rect rect2 = floatingActionButton.N;
            rect.set(floatingActionButton.getLeft() + rect2.left, floatingActionButton.getTop() + rect2.top, floatingActionButton.getRight() - rect2.right, floatingActionButton.getBottom() - rect2.bottom);
            return true;
        }

        @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
        public boolean onDependentViewChanged(CoordinatorLayout coordinatorLayout, @kya FloatingActionButton floatingActionButton, View view) {
            if (view instanceof AppBarLayout) {
                updateFabVisibilityForAppBarLayout(coordinatorLayout, (AppBarLayout) view, floatingActionButton);
                return false;
            }
            if (!isBottomSheet(view)) {
                return false;
            }
            updateFabVisibilityForBottomSheet(view, floatingActionButton);
            return false;
        }

        @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
        public boolean onLayoutChild(@kya CoordinatorLayout coordinatorLayout, @kya FloatingActionButton floatingActionButton, int i2) {
            List<View> dependencies = coordinatorLayout.getDependencies(floatingActionButton);
            int size = dependencies.size();
            for (int i3 = 0; i3 < size; i3++) {
                View view = dependencies.get(i3);
                if (!(view instanceof AppBarLayout)) {
                    if (isBottomSheet(view) && updateFabVisibilityForBottomSheet(view, floatingActionButton)) {
                        break;
                    }
                } else {
                    if (updateFabVisibilityForAppBarLayout(coordinatorLayout, (AppBarLayout) view, floatingActionButton)) {
                        break;
                    }
                }
            }
            coordinatorLayout.onLayoutChild(floatingActionButton, i2);
            offsetIfNeeded(coordinatorLayout, floatingActionButton);
            return true;
        }

        public BaseBehavior(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R.styleable.FloatingActionButton_Behavior_Layout);
            this.h = typedArrayObtainStyledAttributes.getBoolean(R.styleable.FloatingActionButton_Behavior_Layout_behavior_autoHide, true);
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    public static class Behavior extends BaseBehavior<FloatingActionButton> {
        public Behavior() {
        }

        @Override // com.google.android.material.floatingactionbutton.FloatingActionButton.BaseBehavior
        public /* bridge */ /* synthetic */ boolean getInsetDodgeRect(@kya CoordinatorLayout coordinatorLayout, @kya FloatingActionButton floatingActionButton, @kya Rect rect) {
            return super.getInsetDodgeRect(coordinatorLayout, floatingActionButton, rect);
        }

        @Override // com.google.android.material.floatingactionbutton.FloatingActionButton.BaseBehavior
        public /* bridge */ /* synthetic */ boolean isAutoHideEnabled() {
            return super.isAutoHideEnabled();
        }

        @Override // com.google.android.material.floatingactionbutton.FloatingActionButton.BaseBehavior, androidx.coordinatorlayout.widget.CoordinatorLayout.c
        public /* bridge */ /* synthetic */ void onAttachedToLayoutParams(@kya CoordinatorLayout.g gVar) {
            super.onAttachedToLayoutParams(gVar);
        }

        @Override // com.google.android.material.floatingactionbutton.FloatingActionButton.BaseBehavior
        public /* bridge */ /* synthetic */ boolean onDependentViewChanged(CoordinatorLayout coordinatorLayout, @kya FloatingActionButton floatingActionButton, View view) {
            return super.onDependentViewChanged(coordinatorLayout, floatingActionButton, view);
        }

        @Override // com.google.android.material.floatingactionbutton.FloatingActionButton.BaseBehavior
        public /* bridge */ /* synthetic */ boolean onLayoutChild(@kya CoordinatorLayout coordinatorLayout, @kya FloatingActionButton floatingActionButton, int i) {
            return super.onLayoutChild(coordinatorLayout, floatingActionButton, i);
        }

        @Override // com.google.android.material.floatingactionbutton.FloatingActionButton.BaseBehavior
        public /* bridge */ /* synthetic */ void setAutoHideEnabled(boolean z) {
            super.setAutoHideEnabled(z);
        }

        @Override // com.google.android.material.floatingactionbutton.FloatingActionButton.BaseBehavior
        @mkh
        public /* bridge */ /* synthetic */ void setInternalAutoHideListener(b bVar) {
            super.setInternalAutoHideListener(bVar);
        }

        public Behavior(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
        }
    }

    public class a implements com.google.android.material.floatingactionbutton.a.k {
        public final /* synthetic */ b a;

        public a(b bVar) {
            this.a = bVar;
        }

        @Override // com.google.android.material.floatingactionbutton.a.k
        public void onHidden() {
            this.a.onHidden(FloatingActionButton.this);
        }

        @Override // com.google.android.material.floatingactionbutton.a.k
        public void onShown() {
            this.a.onShown(FloatingActionButton.this);
        }
    }

    public static abstract class b {
        public void onHidden(FloatingActionButton floatingActionButton) {
        }

        public void onShown(FloatingActionButton floatingActionButton) {
        }
    }

    public class c implements kpe {
        public c() {
        }

        @Override // defpackage.kpe
        public float getRadius() {
            return FloatingActionButton.this.getSizeDimension() / 2.0f;
        }

        @Override // defpackage.kpe
        public boolean isCompatPaddingEnabled() {
            return FloatingActionButton.this.M;
        }

        @Override // defpackage.kpe
        public void setBackgroundDrawable(@l1b Drawable drawable) {
            if (drawable != null) {
                FloatingActionButton.super.setBackgroundDrawable(drawable);
            }
        }

        @Override // defpackage.kpe
        public void setShadowPadding(int i, int i2, int i3, int i4) {
            FloatingActionButton.this.N.set(i, i2, i3, i4);
            FloatingActionButton floatingActionButton = FloatingActionButton.this;
            floatingActionButton.setPadding(i + floatingActionButton.H, i2 + FloatingActionButton.this.H, i3 + FloatingActionButton.this.H, i4 + FloatingActionButton.this.H);
        }
    }

    @fpd({fpd.a.LIBRARY_GROUP})
    @Retention(RetentionPolicy.SOURCE)
    public @interface d {
    }

    public class e<T extends FloatingActionButton> implements com.google.android.material.floatingactionbutton.a.j {

        @kya
        public final mng<T> a;

        public e(mng<T> mngVar) {
            this.a = mngVar;
        }

        public boolean equals(@l1b Object obj) {
            return (obj instanceof e) && ((e) obj).a.equals(this.a);
        }

        public int hashCode() {
            return this.a.hashCode();
        }

        @Override // com.google.android.material.floatingactionbutton.a.j
        public void onScaleChanged() {
            this.a.onScaleChanged(FloatingActionButton.this);
        }

        @Override // com.google.android.material.floatingactionbutton.a.j
        public void onTranslationChanged() {
            this.a.onTranslationChanged(FloatingActionButton.this);
        }
    }

    public FloatingActionButton(@kya Context context) {
        this(context, null);
    }

    @kya
    private com.google.android.material.floatingactionbutton.a createImpl() {
        return new zt5(this, new c());
    }

    private com.google.android.material.floatingactionbutton.a getImpl() {
        if (this.i1 == null) {
            this.i1 = createImpl();
        }
        return this.i1;
    }

    private void offsetRectWithShadow(@kya Rect rect) {
        int i = rect.left;
        Rect rect2 = this.N;
        rect.left = i + rect2.left;
        rect.top += rect2.top;
        rect.right -= rect2.right;
        rect.bottom -= rect2.bottom;
    }

    private void onApplySupportImageTint() {
        Drawable drawable = getDrawable();
        if (drawable == null) {
            return;
        }
        ColorStateList colorStateList = this.d;
        if (colorStateList == null) {
            mi4.clearColorFilter(drawable);
            return;
        }
        int colorForState = colorStateList.getColorForState(getDrawableState(), 0);
        PorterDuff.Mode mode = this.e;
        if (mode == null) {
            mode = PorterDuff.Mode.SRC_IN;
        }
        drawable.mutate().setColorFilter(j20.getPorterDuffColorFilter(colorForState, mode));
    }

    @l1b
    private com.google.android.material.floatingactionbutton.a.k wrapOnVisibilityChangedListener(@l1b b bVar) {
        if (bVar == null) {
            return null;
        }
        return new a(bVar);
    }

    public void addOnHideAnimationListener(@kya Animator.AnimatorListener animatorListener) {
        getImpl().addOnHideAnimationListener(animatorListener);
    }

    public void addOnShowAnimationListener(@kya Animator.AnimatorListener animatorListener) {
        getImpl().e(animatorListener);
    }

    public void addTransformationCallback(@kya mng<? extends FloatingActionButton> mngVar) {
        getImpl().f(new e(mngVar));
    }

    public void c(@l1b b bVar, boolean z) {
        getImpl().p(wrapOnVisibilityChangedListener(bVar), z);
    }

    public void clearCustomSize() {
        setCustomSize(0);
    }

    public void d(@l1b b bVar, boolean z) {
        getImpl().W(wrapOnVisibilityChangedListener(bVar), z);
    }

    @Override // android.widget.ImageView, android.view.View
    public void drawableStateChanged() {
        super.drawableStateChanged();
        getImpl().x(getDrawableState());
    }

    @Override // android.view.View
    @l1b
    public ColorStateList getBackgroundTintList() {
        return this.b;
    }

    @Override // android.view.View
    @l1b
    public PorterDuff.Mode getBackgroundTintMode() {
        return this.c;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.b
    @kya
    public CoordinatorLayout.c<FloatingActionButton> getBehavior() {
        return new Behavior();
    }

    public float getCompatElevation() {
        return getImpl().getElevation();
    }

    public float getCompatHoveredFocusedTranslationZ() {
        return getImpl().k();
    }

    public float getCompatPressedTranslationZ() {
        return getImpl().m();
    }

    @l1b
    public Drawable getContentBackground() {
        return getImpl().h();
    }

    @Deprecated
    public boolean getContentRect(@kya Rect rect) {
        if (!vfh.isLaidOut(this)) {
            return false;
        }
        rect.set(0, 0, getWidth(), getHeight());
        offsetRectWithShadow(rect);
        return true;
    }

    @v1d
    public int getCustomSize() {
        return this.F;
    }

    @Override // defpackage.r45
    public int getExpandedComponentIdHint() {
        return this.h1.getExpandedComponentIdHint();
    }

    @l1b
    public uja getHideMotionSpec() {
        return getImpl().j();
    }

    public void getMeasuredContentRect(@kya Rect rect) {
        rect.set(0, 0, getMeasuredWidth(), getMeasuredHeight());
        offsetRectWithShadow(rect);
    }

    @m92
    @Deprecated
    public int getRippleColor() {
        ColorStateList colorStateList = this.f;
        if (colorStateList != null) {
            return colorStateList.getDefaultColor();
        }
        return 0;
    }

    @l1b
    public ColorStateList getRippleColorStateList() {
        return this.f;
    }

    @Override // defpackage.hqe
    @kya
    public mpe getShapeAppearanceModel() {
        return (mpe) fqc.checkNotNull(getImpl().n());
    }

    @l1b
    public uja getShowMotionSpec() {
        return getImpl().o();
    }

    public int getSize() {
        return this.C;
    }

    public int getSizeDimension() {
        return getSizeDimension(this.C);
    }

    @Override // defpackage.gdg
    @l1b
    public ColorStateList getSupportBackgroundTintList() {
        return getBackgroundTintList();
    }

    @Override // defpackage.gdg
    @l1b
    public PorterDuff.Mode getSupportBackgroundTintMode() {
        return getBackgroundTintMode();
    }

    @Override // defpackage.kdg
    @l1b
    public ColorStateList getSupportImageTintList() {
        return this.d;
    }

    @Override // defpackage.kdg
    @l1b
    public PorterDuff.Mode getSupportImageTintMode() {
        return this.e;
    }

    public boolean getUseCompatPadding() {
        return this.M;
    }

    public void hide() {
        hide(null);
    }

    @Override // defpackage.s45
    public boolean isExpanded() {
        return this.h1.isExpanded();
    }

    public boolean isOrWillBeHidden() {
        return getImpl().r();
    }

    public boolean isOrWillBeShown() {
        return getImpl().s();
    }

    @Override // android.widget.ImageView, android.view.View
    public void jumpDrawablesToCurrentState() {
        super.jumpDrawablesToCurrentState();
        getImpl().t();
    }

    @Override // android.widget.ImageView, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        getImpl().u();
    }

    @Override // android.widget.ImageView, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        getImpl().w();
    }

    @Override // android.widget.ImageView, android.view.View
    public void onMeasure(int i, int i2) {
        int sizeDimension = getSizeDimension();
        this.H = (sizeDimension - this.L) / 2;
        getImpl().Z();
        int iMin = Math.min(View.resolveSize(sizeDimension, i), View.resolveSize(sizeDimension, i2));
        Rect rect = this.N;
        setMeasuredDimension(rect.left + iMin + rect.right, iMin + rect.top + rect.bottom);
    }

    @Override // android.view.View
    public void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof ExtendableSavedState)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        ExtendableSavedState extendableSavedState = (ExtendableSavedState) parcelable;
        super.onRestoreInstanceState(extendableSavedState.getSuperState());
        this.h1.onRestoreInstanceState((Bundle) fqc.checkNotNull(extendableSavedState.a.get(k1)));
    }

    @Override // android.view.View
    public Parcelable onSaveInstanceState() {
        Parcelable parcelableOnSaveInstanceState = super.onSaveInstanceState();
        if (parcelableOnSaveInstanceState == null) {
            parcelableOnSaveInstanceState = new Bundle();
        }
        ExtendableSavedState extendableSavedState = new ExtendableSavedState(parcelableOnSaveInstanceState);
        extendableSavedState.a.put(k1, this.h1.onSaveInstanceState());
        return extendableSavedState;
    }

    @Override // android.view.View
    public boolean onTouchEvent(@kya MotionEvent motionEvent) {
        if (motionEvent.getAction() == 0 && getContentRect(this.Q) && !this.Q.contains((int) motionEvent.getX(), (int) motionEvent.getY())) {
            return false;
        }
        return super.onTouchEvent(motionEvent);
    }

    public void removeOnHideAnimationListener(@kya Animator.AnimatorListener animatorListener) {
        getImpl().removeOnHideAnimationListener(animatorListener);
    }

    public void removeOnShowAnimationListener(@kya Animator.AnimatorListener animatorListener) {
        getImpl().D(animatorListener);
    }

    public void removeTransformationCallback(@kya mng<? extends FloatingActionButton> mngVar) {
        getImpl().E(new e(mngVar));
    }

    @Override // android.view.View
    public void setBackgroundColor(int i) {
        Log.i(j1, "Setting a custom background is not supported.");
    }

    @Override // android.view.View
    public void setBackgroundDrawable(Drawable drawable) {
        Log.i(j1, "Setting a custom background is not supported.");
    }

    @Override // android.view.View
    public void setBackgroundResource(int i) {
        Log.i(j1, "Setting a custom background is not supported.");
    }

    @Override // android.view.View
    public void setBackgroundTintList(@l1b ColorStateList colorStateList) {
        if (this.b != colorStateList) {
            this.b = colorStateList;
            getImpl().G(colorStateList);
        }
    }

    @Override // android.view.View
    public void setBackgroundTintMode(@l1b PorterDuff.Mode mode) {
        if (this.c != mode) {
            this.c = mode;
            getImpl().H(mode);
        }
    }

    public void setCompatElevation(float f) {
        getImpl().I(f);
    }

    public void setCompatElevationResource(@z54 int i) {
        setCompatElevation(getResources().getDimension(i));
    }

    public void setCompatHoveredFocusedTranslationZ(float f) {
        getImpl().L(f);
    }

    public void setCompatHoveredFocusedTranslationZResource(@z54 int i) {
        setCompatHoveredFocusedTranslationZ(getResources().getDimension(i));
    }

    public void setCompatPressedTranslationZ(float f) {
        getImpl().P(f);
    }

    public void setCompatPressedTranslationZResource(@z54 int i) {
        setCompatPressedTranslationZ(getResources().getDimension(i));
    }

    public void setCustomSize(@v1d int i) {
        if (i < 0) {
            throw new IllegalArgumentException("Custom size must be non-negative");
        }
        if (i != this.F) {
            this.F = i;
            requestLayout();
        }
    }

    @Override // android.view.View
    @smd(21)
    public void setElevation(float f) {
        super.setElevation(f);
        getImpl().a0(f);
    }

    public void setEnsureMinTouchTargetSize(boolean z) {
        if (z != getImpl().i()) {
            getImpl().J(z);
            requestLayout();
        }
    }

    @Override // defpackage.s45
    public boolean setExpanded(boolean z) {
        return this.h1.setExpanded(z);
    }

    @Override // defpackage.r45
    public void setExpandedComponentIdHint(@me7 int i) {
        this.h1.setExpandedComponentIdHint(i);
    }

    public void setHideMotionSpec(@l1b uja ujaVar) {
        getImpl().K(ujaVar);
    }

    public void setHideMotionSpecResource(@cz int i) {
        setHideMotionSpec(uja.createFromResource(getContext(), i));
    }

    @Override // android.widget.ImageView
    public void setImageDrawable(@l1b Drawable drawable) {
        if (getDrawable() != drawable) {
            super.setImageDrawable(drawable);
            getImpl().Y();
            if (this.d != null) {
                onApplySupportImageTint();
            }
        }
    }

    @Override // android.widget.ImageView
    public void setImageResource(@ui4 int i) {
        this.g1.setImageResource(i);
        onApplySupportImageTint();
    }

    public void setMaxImageSize(int i) {
        this.L = i;
        getImpl().N(i);
    }

    public void setRippleColor(@m92 int i) {
        setRippleColor(ColorStateList.valueOf(i));
    }

    @Override // android.view.View
    public void setScaleX(float f) {
        super.setScaleX(f);
        getImpl().B();
    }

    @Override // android.view.View
    public void setScaleY(float f) {
        super.setScaleY(f);
        getImpl().B();
    }

    @fpd({fpd.a.LIBRARY_GROUP})
    @mkh
    public void setShadowPaddingEnabled(boolean z) {
        getImpl().R(z);
    }

    @Override // defpackage.hqe
    public void setShapeAppearanceModel(@kya mpe mpeVar) {
        getImpl().S(mpeVar);
    }

    public void setShowMotionSpec(@l1b uja ujaVar) {
        getImpl().T(ujaVar);
    }

    public void setShowMotionSpecResource(@cz int i) {
        setShowMotionSpec(uja.createFromResource(getContext(), i));
    }

    public void setSize(int i) {
        this.F = 0;
        if (i != this.C) {
            this.C = i;
            requestLayout();
        }
    }

    @Override // defpackage.gdg
    public void setSupportBackgroundTintList(@l1b ColorStateList colorStateList) {
        setBackgroundTintList(colorStateList);
    }

    @Override // defpackage.gdg
    public void setSupportBackgroundTintMode(@l1b PorterDuff.Mode mode) {
        setBackgroundTintMode(mode);
    }

    @Override // defpackage.kdg
    public void setSupportImageTintList(@l1b ColorStateList colorStateList) {
        if (this.d != colorStateList) {
            this.d = colorStateList;
            onApplySupportImageTint();
        }
    }

    @Override // defpackage.kdg
    public void setSupportImageTintMode(@l1b PorterDuff.Mode mode) {
        if (this.e != mode) {
            this.e = mode;
            onApplySupportImageTint();
        }
    }

    @Override // android.view.View
    public void setTranslationX(float f) {
        super.setTranslationX(f);
        getImpl().C();
    }

    @Override // android.view.View
    public void setTranslationY(float f) {
        super.setTranslationY(f);
        getImpl().C();
    }

    @Override // android.view.View
    public void setTranslationZ(float f) {
        super.setTranslationZ(f);
        getImpl().C();
    }

    public void setUseCompatPadding(boolean z) {
        if (this.M != z) {
            this.M = z;
            getImpl().v();
        }
    }

    @Override // com.google.android.material.internal.VisibilityAwareImageButton, android.widget.ImageView, android.view.View
    public void setVisibility(int i) {
        super.setVisibility(i);
    }

    public boolean shouldEnsureMinTouchTargetSize() {
        return getImpl().i();
    }

    public void show() {
        show(null);
    }

    public FloatingActionButton(@kya Context context, @l1b AttributeSet attributeSet) {
        this(context, attributeSet, R.attr.floatingActionButtonStyle);
    }

    private int getSizeDimension(int i) {
        int i2 = this.F;
        if (i2 != 0) {
            return i2;
        }
        Resources resources = getResources();
        if (i != -1) {
            return i != 1 ? resources.getDimensionPixelSize(R.dimen.design_fab_size_normal) : resources.getDimensionPixelSize(R.dimen.design_fab_size_mini);
        }
        return Math.max(resources.getConfiguration().screenWidthDp, resources.getConfiguration().screenHeightDp) < 470 ? getSizeDimension(1) : getSizeDimension(0);
    }

    public void hide(@l1b b bVar) {
        c(bVar, true);
    }

    public void setRippleColor(@l1b ColorStateList colorStateList) {
        if (this.f != colorStateList) {
            this.f = colorStateList;
            getImpl().Q(this.f);
        }
    }

    public void show(@l1b b bVar) {
        d(bVar, true);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public FloatingActionButton(@kya Context context, @l1b AttributeSet attributeSet, int i) {
        int i2 = l1;
        super(wp9.wrap(context, attributeSet, i, i2), attributeSet, i);
        this.N = new Rect();
        this.Q = new Rect();
        Context context2 = getContext();
        TypedArray typedArrayObtainStyledAttributes = t7g.obtainStyledAttributes(context2, attributeSet, R.styleable.FloatingActionButton, i, i2, new int[0]);
        this.b = qp9.getColorStateList(context2, typedArrayObtainStyledAttributes, R.styleable.FloatingActionButton_backgroundTint);
        this.c = jjh.parseTintMode(typedArrayObtainStyledAttributes.getInt(R.styleable.FloatingActionButton_backgroundTintMode, -1), null);
        this.f = qp9.getColorStateList(context2, typedArrayObtainStyledAttributes, R.styleable.FloatingActionButton_rippleColor);
        this.C = typedArrayObtainStyledAttributes.getInt(R.styleable.FloatingActionButton_fabSize, -1);
        this.F = typedArrayObtainStyledAttributes.getDimensionPixelSize(R.styleable.FloatingActionButton_fabCustomSize, 0);
        this.m = typedArrayObtainStyledAttributes.getDimensionPixelSize(R.styleable.FloatingActionButton_borderWidth, 0);
        float dimension = typedArrayObtainStyledAttributes.getDimension(R.styleable.FloatingActionButton_elevation, 0.0f);
        float dimension2 = typedArrayObtainStyledAttributes.getDimension(R.styleable.FloatingActionButton_hoveredFocusedTranslationZ, 0.0f);
        float dimension3 = typedArrayObtainStyledAttributes.getDimension(R.styleable.FloatingActionButton_pressedTranslationZ, 0.0f);
        this.M = typedArrayObtainStyledAttributes.getBoolean(R.styleable.FloatingActionButton_useCompatPadding, false);
        int dimensionPixelSize = getResources().getDimensionPixelSize(R.dimen.mtrl_fab_min_touch_target);
        setMaxImageSize(typedArrayObtainStyledAttributes.getDimensionPixelSize(R.styleable.FloatingActionButton_maxImageSize, 0));
        uja ujaVarCreateFromAttribute = uja.createFromAttribute(context2, typedArrayObtainStyledAttributes, R.styleable.FloatingActionButton_showMotionSpec);
        uja ujaVarCreateFromAttribute2 = uja.createFromAttribute(context2, typedArrayObtainStyledAttributes, R.styleable.FloatingActionButton_hideMotionSpec);
        mpe mpeVarBuild = mpe.builder(context2, attributeSet, i, i2, mpe.m).build();
        boolean z = typedArrayObtainStyledAttributes.getBoolean(R.styleable.FloatingActionButton_ensureMinTouchTargetSize, false);
        setEnabled(typedArrayObtainStyledAttributes.getBoolean(R.styleable.FloatingActionButton_android_enabled, true));
        typedArrayObtainStyledAttributes.recycle();
        n20 n20Var = new n20(this);
        this.g1 = n20Var;
        n20Var.loadFromAttributes(attributeSet, i);
        this.h1 = new t45(this);
        getImpl().S(mpeVarBuild);
        getImpl().q(this.b, this.c, this.f, this.m);
        getImpl().O(dimensionPixelSize);
        getImpl().I(dimension);
        getImpl().L(dimension2);
        getImpl().P(dimension3);
        getImpl().T(ujaVarCreateFromAttribute);
        getImpl().K(ujaVarCreateFromAttribute2);
        getImpl().J(z);
        setScaleType(ImageView.ScaleType.MATRIX);
    }
}
