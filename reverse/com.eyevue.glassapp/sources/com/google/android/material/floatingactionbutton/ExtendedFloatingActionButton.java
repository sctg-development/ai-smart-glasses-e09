package com.google.android.material.floatingactionbutton;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.PropertyValuesHolder;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.Property;
import android.view.View;
import android.view.ViewGroup;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.arthenica.ffmpegkit.StreamInformation;
import com.google.android.material.R;
import com.google.android.material.appbar.AppBarLayout;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.google.android.material.button.MaterialButton;
import defpackage.c04;
import defpackage.cz;
import defpackage.ez;
import defpackage.fq0;
import defpackage.kya;
import defpackage.l1b;
import defpackage.mkh;
import defpackage.mpe;
import defpackage.t7g;
import defpackage.uja;
import defpackage.vfh;
import defpackage.wp9;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public class ExtendedFloatingActionButton extends MaterialButton implements CoordinatorLayout.b {
    public static final int L1 = 0;
    public static final int M1 = 1;
    public static final int N1 = 2;
    public static final int O1 = 0;
    public static final int P1 = 1;
    public static final int Q1 = 2;
    public static final int R1 = 3;
    public static final int S1 = 0;
    public static final int T1 = 1;
    public static final int U1 = 2;
    public int A1;
    public int B1;

    @kya
    public final CoordinatorLayout.c<ExtendedFloatingActionButton> C1;
    public boolean D1;
    public boolean E1;
    public boolean F1;

    @kya
    public ColorStateList G1;
    public int H1;
    public int I1;
    public final int J1;
    public int t1;
    public final ez u1;

    @kya
    public final com.google.android.material.floatingactionbutton.b v1;

    @kya
    public final com.google.android.material.floatingactionbutton.b w1;
    public final com.google.android.material.floatingactionbutton.b x1;
    public final com.google.android.material.floatingactionbutton.b y1;
    public final int z1;
    public static final int K1 = R.style.Widget_MaterialComponents_ExtendedFloatingActionButton_Icon;
    public static final Property<View, Float> V1 = new f(Float.class, StreamInformation.KEY_WIDTH);
    public static final Property<View, Float> W1 = new g(Float.class, StreamInformation.KEY_HEIGHT);
    public static final Property<View, Float> X1 = new h(Float.class, "paddingStart");
    public static final Property<View, Float> Y1 = new i(Float.class, "paddingEnd");

    public static class ExtendedFloatingActionButtonBehavior<T extends ExtendedFloatingActionButton> extends CoordinatorLayout.c<T> {
        public static final boolean k = false;
        public static final boolean l = true;
        public Rect f;

        @l1b
        public l g;

        @l1b
        public l h;
        public boolean i;
        public boolean j;

        public ExtendedFloatingActionButtonBehavior() {
            this.i = false;
            this.j = true;
        }

        private static boolean isBottomSheet(@kya View view) {
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            if (layoutParams instanceof CoordinatorLayout.g) {
                return ((CoordinatorLayout.g) layoutParams).getBehavior() instanceof BottomSheetBehavior;
            }
            return false;
        }

        private boolean shouldUpdateVisibility(@kya View view, @kya ExtendedFloatingActionButton extendedFloatingActionButton) {
            return (this.i || this.j) && ((CoordinatorLayout.g) extendedFloatingActionButton.getLayoutParams()).getAnchorId() == view.getId();
        }

        private boolean updateFabVisibilityForAppBarLayout(CoordinatorLayout coordinatorLayout, @kya AppBarLayout appBarLayout, @kya ExtendedFloatingActionButton extendedFloatingActionButton) {
            if (!shouldUpdateVisibility(appBarLayout, extendedFloatingActionButton)) {
                return false;
            }
            if (this.f == null) {
                this.f = new Rect();
            }
            Rect rect = this.f;
            c04.getDescendantRect(coordinatorLayout, appBarLayout, rect);
            if (rect.bottom <= appBarLayout.getMinimumHeightForVisibleOverlappingContent()) {
                d(extendedFloatingActionButton);
                return true;
            }
            a(extendedFloatingActionButton);
            return true;
        }

        private boolean updateFabVisibilityForBottomSheet(@kya View view, @kya ExtendedFloatingActionButton extendedFloatingActionButton) {
            if (!shouldUpdateVisibility(view, extendedFloatingActionButton)) {
                return false;
            }
            if (view.getTop() < (extendedFloatingActionButton.getHeight() / 2) + ((ViewGroup.MarginLayoutParams) ((CoordinatorLayout.g) extendedFloatingActionButton.getLayoutParams())).topMargin) {
                d(extendedFloatingActionButton);
                return true;
            }
            a(extendedFloatingActionButton);
            return true;
        }

        public void a(@kya ExtendedFloatingActionButton extendedFloatingActionButton) {
            boolean z = this.j;
            extendedFloatingActionButton.performMotion(z ? 3 : 0, z ? this.h : this.g);
        }

        @mkh
        public void b(@l1b l lVar) {
            this.g = lVar;
        }

        @mkh
        public void c(@l1b l lVar) {
            this.h = lVar;
        }

        public void d(@kya ExtendedFloatingActionButton extendedFloatingActionButton) {
            boolean z = this.j;
            extendedFloatingActionButton.performMotion(z ? 2 : 1, z ? this.h : this.g);
        }

        public boolean isAutoHideEnabled() {
            return this.i;
        }

        public boolean isAutoShrinkEnabled() {
            return this.j;
        }

        @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
        public void onAttachedToLayoutParams(@kya CoordinatorLayout.g gVar) {
            if (gVar.h == 0) {
                gVar.h = 80;
            }
        }

        public void setAutoHideEnabled(boolean z) {
            this.i = z;
        }

        public void setAutoShrinkEnabled(boolean z) {
            this.j = z;
        }

        @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
        public boolean getInsetDodgeRect(@kya CoordinatorLayout coordinatorLayout, @kya ExtendedFloatingActionButton extendedFloatingActionButton, @kya Rect rect) {
            return super.getInsetDodgeRect(coordinatorLayout, extendedFloatingActionButton, rect);
        }

        @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
        public boolean onDependentViewChanged(CoordinatorLayout coordinatorLayout, @kya ExtendedFloatingActionButton extendedFloatingActionButton, View view) {
            if (view instanceof AppBarLayout) {
                updateFabVisibilityForAppBarLayout(coordinatorLayout, (AppBarLayout) view, extendedFloatingActionButton);
                return false;
            }
            if (!isBottomSheet(view)) {
                return false;
            }
            updateFabVisibilityForBottomSheet(view, extendedFloatingActionButton);
            return false;
        }

        @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
        public boolean onLayoutChild(@kya CoordinatorLayout coordinatorLayout, @kya ExtendedFloatingActionButton extendedFloatingActionButton, int i) {
            List<View> dependencies = coordinatorLayout.getDependencies(extendedFloatingActionButton);
            int size = dependencies.size();
            for (int i2 = 0; i2 < size; i2++) {
                View view = dependencies.get(i2);
                if (!(view instanceof AppBarLayout)) {
                    if (isBottomSheet(view) && updateFabVisibilityForBottomSheet(view, extendedFloatingActionButton)) {
                        break;
                    }
                } else {
                    if (updateFabVisibilityForAppBarLayout(coordinatorLayout, (AppBarLayout) view, extendedFloatingActionButton)) {
                        break;
                    }
                }
            }
            coordinatorLayout.onLayoutChild(extendedFloatingActionButton, i);
            return true;
        }

        public ExtendedFloatingActionButtonBehavior(@kya Context context, @l1b AttributeSet attributeSet) {
            super(context, attributeSet);
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R.styleable.ExtendedFloatingActionButton_Behavior_Layout);
            this.i = typedArrayObtainStyledAttributes.getBoolean(R.styleable.ExtendedFloatingActionButton_Behavior_Layout_behavior_autoHide, false);
            this.j = typedArrayObtainStyledAttributes.getBoolean(R.styleable.ExtendedFloatingActionButton_Behavior_Layout_behavior_autoShrink, true);
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    public class a implements n {
        public a() {
        }

        @Override // com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton.n
        public int getHeight() {
            return ExtendedFloatingActionButton.this.getCollapsedSize();
        }

        @Override // com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton.n
        public ViewGroup.LayoutParams getLayoutParams() {
            return new ViewGroup.LayoutParams(getWidth(), getHeight());
        }

        @Override // com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton.n
        public int getPaddingEnd() {
            return ExtendedFloatingActionButton.this.getCollapsedPadding();
        }

        @Override // com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton.n
        public int getPaddingStart() {
            return ExtendedFloatingActionButton.this.getCollapsedPadding();
        }

        @Override // com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton.n
        public int getWidth() {
            return ExtendedFloatingActionButton.this.getCollapsedSize();
        }
    }

    public class b implements n {
        public b() {
        }

        @Override // com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton.n
        public int getHeight() {
            return ExtendedFloatingActionButton.this.getMeasuredHeight();
        }

        @Override // com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton.n
        public ViewGroup.LayoutParams getLayoutParams() {
            return new ViewGroup.LayoutParams(-2, -2);
        }

        @Override // com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton.n
        public int getPaddingEnd() {
            return ExtendedFloatingActionButton.this.B1;
        }

        @Override // com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton.n
        public int getPaddingStart() {
            return ExtendedFloatingActionButton.this.A1;
        }

        @Override // com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton.n
        public int getWidth() {
            return (ExtendedFloatingActionButton.this.getMeasuredWidth() - (ExtendedFloatingActionButton.this.getCollapsedPadding() * 2)) + ExtendedFloatingActionButton.this.A1 + ExtendedFloatingActionButton.this.B1;
        }
    }

    public class c implements n {
        public final /* synthetic */ n a;

        public c(n nVar) {
            this.a = nVar;
        }

        @Override // com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton.n
        public int getHeight() {
            ViewGroup.MarginLayoutParams marginLayoutParams;
            if (ExtendedFloatingActionButton.this.I1 != -1) {
                return (ExtendedFloatingActionButton.this.I1 == 0 || ExtendedFloatingActionButton.this.I1 == -2) ? this.a.getHeight() : ExtendedFloatingActionButton.this.I1;
            }
            if (!(ExtendedFloatingActionButton.this.getParent() instanceof View)) {
                return this.a.getHeight();
            }
            View view = (View) ExtendedFloatingActionButton.this.getParent();
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            if (layoutParams == null || layoutParams.height != -2) {
                return (view.getHeight() - ((!(ExtendedFloatingActionButton.this.getLayoutParams() instanceof ViewGroup.MarginLayoutParams) || (marginLayoutParams = (ViewGroup.MarginLayoutParams) ExtendedFloatingActionButton.this.getLayoutParams()) == null) ? 0 : marginLayoutParams.topMargin + marginLayoutParams.bottomMargin)) - (view.getPaddingTop() + view.getPaddingBottom());
            }
            return this.a.getHeight();
        }

        @Override // com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton.n
        public ViewGroup.LayoutParams getLayoutParams() {
            return new ViewGroup.LayoutParams(-1, ExtendedFloatingActionButton.this.I1 == 0 ? -2 : ExtendedFloatingActionButton.this.I1);
        }

        @Override // com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton.n
        public int getPaddingEnd() {
            return ExtendedFloatingActionButton.this.B1;
        }

        @Override // com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton.n
        public int getPaddingStart() {
            return ExtendedFloatingActionButton.this.A1;
        }

        @Override // com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton.n
        public int getWidth() {
            ViewGroup.MarginLayoutParams marginLayoutParams;
            if (!(ExtendedFloatingActionButton.this.getParent() instanceof View)) {
                return this.a.getWidth();
            }
            View view = (View) ExtendedFloatingActionButton.this.getParent();
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            if (layoutParams == null || layoutParams.width != -2) {
                return (view.getWidth() - ((!(ExtendedFloatingActionButton.this.getLayoutParams() instanceof ViewGroup.MarginLayoutParams) || (marginLayoutParams = (ViewGroup.MarginLayoutParams) ExtendedFloatingActionButton.this.getLayoutParams()) == null) ? 0 : marginLayoutParams.leftMargin + marginLayoutParams.rightMargin)) - (view.getPaddingLeft() + view.getPaddingRight());
            }
            return this.a.getWidth();
        }
    }

    public class d implements n {
        public final /* synthetic */ n a;
        public final /* synthetic */ n b;

        public d(n nVar, n nVar2) {
            this.a = nVar;
            this.b = nVar2;
        }

        @Override // com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton.n
        public int getHeight() {
            if (ExtendedFloatingActionButton.this.I1 == -1) {
                return this.a.getHeight();
            }
            return (ExtendedFloatingActionButton.this.I1 == 0 || ExtendedFloatingActionButton.this.I1 == -2) ? this.b.getHeight() : ExtendedFloatingActionButton.this.I1;
        }

        @Override // com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton.n
        public ViewGroup.LayoutParams getLayoutParams() {
            return new ViewGroup.LayoutParams(ExtendedFloatingActionButton.this.H1 == 0 ? -2 : ExtendedFloatingActionButton.this.H1, ExtendedFloatingActionButton.this.I1 != 0 ? ExtendedFloatingActionButton.this.I1 : -2);
        }

        @Override // com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton.n
        public int getPaddingEnd() {
            return ExtendedFloatingActionButton.this.B1;
        }

        @Override // com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton.n
        public int getPaddingStart() {
            return ExtendedFloatingActionButton.this.A1;
        }

        @Override // com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton.n
        public int getWidth() {
            if (ExtendedFloatingActionButton.this.H1 == -1) {
                return this.a.getWidth();
            }
            return (ExtendedFloatingActionButton.this.H1 == 0 || ExtendedFloatingActionButton.this.H1 == -2) ? this.b.getWidth() : ExtendedFloatingActionButton.this.H1;
        }
    }

    public class e extends AnimatorListenerAdapter {
        public boolean a;
        public final /* synthetic */ com.google.android.material.floatingactionbutton.b b;
        public final /* synthetic */ l c;

        public e(com.google.android.material.floatingactionbutton.b bVar, l lVar) {
            this.b = bVar;
            this.c = lVar;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
            this.a = true;
            this.b.onAnimationCancel();
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            this.b.onAnimationEnd();
            if (this.a) {
                return;
            }
            this.b.onChange(this.c);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            this.b.onAnimationStart(animator);
            this.a = false;
        }
    }

    public class f extends Property<View, Float> {
        public f(Class cls, String str) {
            super(cls, str);
        }

        @Override // android.util.Property
        @kya
        public Float get(@kya View view) {
            return Float.valueOf(view.getLayoutParams().width);
        }

        @Override // android.util.Property
        public void set(@kya View view, @kya Float f) {
            view.getLayoutParams().width = f.intValue();
            view.requestLayout();
        }
    }

    public class g extends Property<View, Float> {
        public g(Class cls, String str) {
            super(cls, str);
        }

        @Override // android.util.Property
        @kya
        public Float get(@kya View view) {
            return Float.valueOf(view.getLayoutParams().height);
        }

        @Override // android.util.Property
        public void set(@kya View view, @kya Float f) {
            view.getLayoutParams().height = f.intValue();
            view.requestLayout();
        }
    }

    public class h extends Property<View, Float> {
        public h(Class cls, String str) {
            super(cls, str);
        }

        @Override // android.util.Property
        @kya
        public Float get(@kya View view) {
            return Float.valueOf(vfh.getPaddingStart(view));
        }

        @Override // android.util.Property
        public void set(@kya View view, @kya Float f) {
            vfh.setPaddingRelative(view, f.intValue(), view.getPaddingTop(), vfh.getPaddingEnd(view), view.getPaddingBottom());
        }
    }

    public class i extends Property<View, Float> {
        public i(Class cls, String str) {
            super(cls, str);
        }

        @Override // android.util.Property
        @kya
        public Float get(@kya View view) {
            return Float.valueOf(vfh.getPaddingEnd(view));
        }

        @Override // android.util.Property
        public void set(@kya View view, @kya Float f) {
            vfh.setPaddingRelative(view, vfh.getPaddingStart(view), view.getPaddingTop(), f.intValue(), view.getPaddingBottom());
        }
    }

    public class j extends fq0 {
        public final n g;
        public final boolean h;

        public j(ez ezVar, n nVar, boolean z) {
            super(ExtendedFloatingActionButton.this, ezVar);
            this.g = nVar;
            this.h = z;
        }

        @Override // defpackage.fq0, com.google.android.material.floatingactionbutton.b
        @kya
        public AnimatorSet createAnimator() {
            uja currentMotionSpec = getCurrentMotionSpec();
            if (currentMotionSpec.hasPropertyValues(StreamInformation.KEY_WIDTH)) {
                PropertyValuesHolder[] propertyValues = currentMotionSpec.getPropertyValues(StreamInformation.KEY_WIDTH);
                propertyValues[0].setFloatValues(ExtendedFloatingActionButton.this.getWidth(), this.g.getWidth());
                currentMotionSpec.setPropertyValues(StreamInformation.KEY_WIDTH, propertyValues);
            }
            if (currentMotionSpec.hasPropertyValues(StreamInformation.KEY_HEIGHT)) {
                PropertyValuesHolder[] propertyValues2 = currentMotionSpec.getPropertyValues(StreamInformation.KEY_HEIGHT);
                propertyValues2[0].setFloatValues(ExtendedFloatingActionButton.this.getHeight(), this.g.getHeight());
                currentMotionSpec.setPropertyValues(StreamInformation.KEY_HEIGHT, propertyValues2);
            }
            if (currentMotionSpec.hasPropertyValues("paddingStart")) {
                PropertyValuesHolder[] propertyValues3 = currentMotionSpec.getPropertyValues("paddingStart");
                propertyValues3[0].setFloatValues(vfh.getPaddingStart(ExtendedFloatingActionButton.this), this.g.getPaddingStart());
                currentMotionSpec.setPropertyValues("paddingStart", propertyValues3);
            }
            if (currentMotionSpec.hasPropertyValues("paddingEnd")) {
                PropertyValuesHolder[] propertyValues4 = currentMotionSpec.getPropertyValues("paddingEnd");
                propertyValues4[0].setFloatValues(vfh.getPaddingEnd(ExtendedFloatingActionButton.this), this.g.getPaddingEnd());
                currentMotionSpec.setPropertyValues("paddingEnd", propertyValues4);
            }
            if (currentMotionSpec.hasPropertyValues("labelOpacity")) {
                PropertyValuesHolder[] propertyValues5 = currentMotionSpec.getPropertyValues("labelOpacity");
                boolean z = this.h;
                propertyValues5[0].setFloatValues(z ? 0.0f : 1.0f, z ? 1.0f : 0.0f);
                currentMotionSpec.setPropertyValues("labelOpacity", propertyValues5);
            }
            return super.b(currentMotionSpec);
        }

        @Override // com.google.android.material.floatingactionbutton.b
        public int getDefaultMotionSpecResource() {
            return this.h ? R.animator.mtrl_extended_fab_change_size_expand_motion_spec : R.animator.mtrl_extended_fab_change_size_collapse_motion_spec;
        }

        @Override // defpackage.fq0, com.google.android.material.floatingactionbutton.b
        public void onAnimationEnd() {
            super.onAnimationEnd();
            ExtendedFloatingActionButton.this.E1 = false;
            ExtendedFloatingActionButton.this.setHorizontallyScrolling(false);
            ViewGroup.LayoutParams layoutParams = ExtendedFloatingActionButton.this.getLayoutParams();
            if (layoutParams == null) {
                return;
            }
            layoutParams.width = this.g.getLayoutParams().width;
            layoutParams.height = this.g.getLayoutParams().height;
        }

        @Override // defpackage.fq0, com.google.android.material.floatingactionbutton.b
        public void onAnimationStart(Animator animator) {
            super.onAnimationStart(animator);
            ExtendedFloatingActionButton.this.D1 = this.h;
            ExtendedFloatingActionButton.this.E1 = true;
            ExtendedFloatingActionButton.this.setHorizontallyScrolling(true);
        }

        @Override // com.google.android.material.floatingactionbutton.b
        public void onChange(@l1b l lVar) {
            if (lVar == null) {
                return;
            }
            if (this.h) {
                lVar.onExtended(ExtendedFloatingActionButton.this);
            } else {
                lVar.onShrunken(ExtendedFloatingActionButton.this);
            }
        }

        @Override // com.google.android.material.floatingactionbutton.b
        public void performNow() {
            ExtendedFloatingActionButton.this.D1 = this.h;
            ViewGroup.LayoutParams layoutParams = ExtendedFloatingActionButton.this.getLayoutParams();
            if (layoutParams == null) {
                return;
            }
            if (!this.h) {
                ExtendedFloatingActionButton.this.H1 = layoutParams.width;
                ExtendedFloatingActionButton.this.I1 = layoutParams.height;
            }
            layoutParams.width = this.g.getLayoutParams().width;
            layoutParams.height = this.g.getLayoutParams().height;
            vfh.setPaddingRelative(ExtendedFloatingActionButton.this, this.g.getPaddingStart(), ExtendedFloatingActionButton.this.getPaddingTop(), this.g.getPaddingEnd(), ExtendedFloatingActionButton.this.getPaddingBottom());
            ExtendedFloatingActionButton.this.requestLayout();
        }

        @Override // com.google.android.material.floatingactionbutton.b
        public boolean shouldCancel() {
            return this.h == ExtendedFloatingActionButton.this.D1 || ExtendedFloatingActionButton.this.getIcon() == null || TextUtils.isEmpty(ExtendedFloatingActionButton.this.getText());
        }
    }

    public class k extends fq0 {
        public boolean g;

        public k(ez ezVar) {
            super(ExtendedFloatingActionButton.this, ezVar);
        }

        @Override // com.google.android.material.floatingactionbutton.b
        public int getDefaultMotionSpecResource() {
            return R.animator.mtrl_extended_fab_hide_motion_spec;
        }

        @Override // defpackage.fq0, com.google.android.material.floatingactionbutton.b
        public void onAnimationCancel() {
            super.onAnimationCancel();
            this.g = true;
        }

        @Override // defpackage.fq0, com.google.android.material.floatingactionbutton.b
        public void onAnimationEnd() {
            super.onAnimationEnd();
            ExtendedFloatingActionButton.this.t1 = 0;
            if (this.g) {
                return;
            }
            ExtendedFloatingActionButton.this.setVisibility(8);
        }

        @Override // defpackage.fq0, com.google.android.material.floatingactionbutton.b
        public void onAnimationStart(Animator animator) {
            super.onAnimationStart(animator);
            this.g = false;
            ExtendedFloatingActionButton.this.setVisibility(0);
            ExtendedFloatingActionButton.this.t1 = 1;
        }

        @Override // com.google.android.material.floatingactionbutton.b
        public void onChange(@l1b l lVar) {
            if (lVar != null) {
                lVar.onHidden(ExtendedFloatingActionButton.this);
            }
        }

        @Override // com.google.android.material.floatingactionbutton.b
        public void performNow() {
            ExtendedFloatingActionButton.this.setVisibility(8);
        }

        @Override // com.google.android.material.floatingactionbutton.b
        public boolean shouldCancel() {
            return ExtendedFloatingActionButton.this.isOrWillBeHidden();
        }
    }

    public static abstract class l {
        public void onExtended(ExtendedFloatingActionButton extendedFloatingActionButton) {
        }

        public void onHidden(ExtendedFloatingActionButton extendedFloatingActionButton) {
        }

        public void onShown(ExtendedFloatingActionButton extendedFloatingActionButton) {
        }

        public void onShrunken(ExtendedFloatingActionButton extendedFloatingActionButton) {
        }
    }

    public class m extends fq0 {
        public m(ez ezVar) {
            super(ExtendedFloatingActionButton.this, ezVar);
        }

        @Override // com.google.android.material.floatingactionbutton.b
        public int getDefaultMotionSpecResource() {
            return R.animator.mtrl_extended_fab_show_motion_spec;
        }

        @Override // defpackage.fq0, com.google.android.material.floatingactionbutton.b
        public void onAnimationEnd() {
            super.onAnimationEnd();
            ExtendedFloatingActionButton.this.t1 = 0;
        }

        @Override // defpackage.fq0, com.google.android.material.floatingactionbutton.b
        public void onAnimationStart(Animator animator) {
            super.onAnimationStart(animator);
            ExtendedFloatingActionButton.this.setVisibility(0);
            ExtendedFloatingActionButton.this.t1 = 2;
        }

        @Override // com.google.android.material.floatingactionbutton.b
        public void onChange(@l1b l lVar) {
            if (lVar != null) {
                lVar.onShown(ExtendedFloatingActionButton.this);
            }
        }

        @Override // com.google.android.material.floatingactionbutton.b
        public void performNow() {
            ExtendedFloatingActionButton.this.setVisibility(0);
            ExtendedFloatingActionButton.this.setAlpha(1.0f);
            ExtendedFloatingActionButton.this.setScaleY(1.0f);
            ExtendedFloatingActionButton.this.setScaleX(1.0f);
        }

        @Override // com.google.android.material.floatingactionbutton.b
        public boolean shouldCancel() {
            return ExtendedFloatingActionButton.this.isOrWillBeShown();
        }
    }

    public interface n {
        int getHeight();

        ViewGroup.LayoutParams getLayoutParams();

        int getPaddingEnd();

        int getPaddingStart();

        int getWidth();
    }

    public ExtendedFloatingActionButton(@kya Context context) {
        this(context, null);
    }

    private n getSizeFromExtendStrategyType(int i2) {
        b bVar = new b();
        c cVar = new c(bVar);
        d dVar = new d(cVar, bVar);
        if (i2 != 1) {
            return i2 != 2 ? dVar : cVar;
        }
        return bVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean isOrWillBeHidden() {
        if (getVisibility() == 0) {
            return this.t1 == 1;
        }
        return this.t1 != 2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean isOrWillBeShown() {
        if (getVisibility() != 0) {
            return this.t1 == 2;
        }
        return this.t1 != 1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void performMotion(int i2, @l1b l lVar) {
        com.google.android.material.floatingactionbutton.b bVar;
        if (i2 == 0) {
            bVar = this.x1;
        } else if (i2 == 1) {
            bVar = this.y1;
        } else if (i2 == 2) {
            bVar = this.v1;
        } else {
            if (i2 != 3) {
                throw new IllegalStateException("Unknown strategy type: " + i2);
            }
            bVar = this.w1;
        }
        if (bVar.shouldCancel()) {
            return;
        }
        if (!shouldAnimateVisibilityChange()) {
            bVar.performNow();
            bVar.onChange(lVar);
            return;
        }
        if (i2 == 2) {
            ViewGroup.LayoutParams layoutParams = getLayoutParams();
            if (layoutParams != null) {
                this.H1 = layoutParams.width;
                this.I1 = layoutParams.height;
            } else {
                this.H1 = getWidth();
                this.I1 = getHeight();
            }
        }
        measure(0, 0);
        AnimatorSet animatorSetCreateAnimator = bVar.createAnimator();
        animatorSetCreateAnimator.addListener(new e(bVar, lVar));
        Iterator<Animator.AnimatorListener> it = bVar.getListeners().iterator();
        while (it.hasNext()) {
            animatorSetCreateAnimator.addListener(it.next());
        }
        animatorSetCreateAnimator.start();
    }

    private void saveOriginalTextCsl() {
        this.G1 = getTextColors();
    }

    private boolean shouldAnimateVisibilityChange() {
        return (vfh.isLaidOut(this) || (!isOrWillBeShown() && this.F1)) && !isInEditMode();
    }

    public void addOnExtendAnimationListener(@kya Animator.AnimatorListener animatorListener) {
        this.w1.addAnimationListener(animatorListener);
    }

    public void addOnHideAnimationListener(@kya Animator.AnimatorListener animatorListener) {
        this.y1.addAnimationListener(animatorListener);
    }

    public void addOnShowAnimationListener(@kya Animator.AnimatorListener animatorListener) {
        this.x1.addAnimationListener(animatorListener);
    }

    public void addOnShrinkAnimationListener(@kya Animator.AnimatorListener animatorListener) {
        this.v1.addAnimationListener(animatorListener);
    }

    public void extend() {
        performMotion(3, null);
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.b
    @kya
    public CoordinatorLayout.c<ExtendedFloatingActionButton> getBehavior() {
        return this.C1;
    }

    public int getCollapsedPadding() {
        return (getCollapsedSize() - getIconSize()) / 2;
    }

    @mkh
    public int getCollapsedSize() {
        int i2 = this.z1;
        return i2 < 0 ? (Math.min(vfh.getPaddingStart(this), vfh.getPaddingEnd(this)) * 2) + getIconSize() : i2;
    }

    @l1b
    public uja getExtendMotionSpec() {
        return this.w1.getMotionSpec();
    }

    @l1b
    public uja getHideMotionSpec() {
        return this.y1.getMotionSpec();
    }

    @l1b
    public uja getShowMotionSpec() {
        return this.x1.getMotionSpec();
    }

    @l1b
    public uja getShrinkMotionSpec() {
        return this.v1.getMotionSpec();
    }

    public void hide() {
        performMotion(1, null);
    }

    public final boolean isExtended() {
        return this.D1;
    }

    public void n(@kya ColorStateList colorStateList) {
        super.setTextColor(colorStateList);
    }

    @Override // com.google.android.material.button.MaterialButton, android.widget.TextView, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (this.D1 && TextUtils.isEmpty(getText()) && getIcon() != null) {
            this.D1 = false;
            this.v1.performNow();
        }
    }

    public void removeOnExtendAnimationListener(@kya Animator.AnimatorListener animatorListener) {
        this.w1.removeAnimationListener(animatorListener);
    }

    public void removeOnHideAnimationListener(@kya Animator.AnimatorListener animatorListener) {
        this.y1.removeAnimationListener(animatorListener);
    }

    public void removeOnShowAnimationListener(@kya Animator.AnimatorListener animatorListener) {
        this.x1.removeAnimationListener(animatorListener);
    }

    public void removeOnShrinkAnimationListener(@kya Animator.AnimatorListener animatorListener) {
        this.v1.removeAnimationListener(animatorListener);
    }

    public void setAnimateShowBeforeLayout(boolean z) {
        this.F1 = z;
    }

    public void setExtendMotionSpec(@l1b uja ujaVar) {
        this.w1.setMotionSpec(ujaVar);
    }

    public void setExtendMotionSpecResource(@cz int i2) {
        setExtendMotionSpec(uja.createFromResource(getContext(), i2));
    }

    public void setExtended(boolean z) {
        if (this.D1 == z) {
            return;
        }
        com.google.android.material.floatingactionbutton.b bVar = z ? this.w1 : this.v1;
        if (bVar.shouldCancel()) {
            return;
        }
        bVar.performNow();
    }

    public void setHideMotionSpec(@l1b uja ujaVar) {
        this.y1.setMotionSpec(ujaVar);
    }

    public void setHideMotionSpecResource(@cz int i2) {
        setHideMotionSpec(uja.createFromResource(getContext(), i2));
    }

    @Override // android.widget.TextView, android.view.View
    public void setPadding(int i2, int i3, int i4, int i5) {
        super.setPadding(i2, i3, i4, i5);
        if (!this.D1 || this.E1) {
            return;
        }
        this.A1 = vfh.getPaddingStart(this);
        this.B1 = vfh.getPaddingEnd(this);
    }

    @Override // android.widget.TextView, android.view.View
    public void setPaddingRelative(int i2, int i3, int i4, int i5) {
        super.setPaddingRelative(i2, i3, i4, i5);
        if (!this.D1 || this.E1) {
            return;
        }
        this.A1 = i2;
        this.B1 = i4;
    }

    public void setShowMotionSpec(@l1b uja ujaVar) {
        this.x1.setMotionSpec(ujaVar);
    }

    public void setShowMotionSpecResource(@cz int i2) {
        setShowMotionSpec(uja.createFromResource(getContext(), i2));
    }

    public void setShrinkMotionSpec(@l1b uja ujaVar) {
        this.v1.setMotionSpec(ujaVar);
    }

    public void setShrinkMotionSpecResource(@cz int i2) {
        setShrinkMotionSpec(uja.createFromResource(getContext(), i2));
    }

    @Override // android.widget.TextView
    public void setTextColor(int i2) {
        super.setTextColor(i2);
        saveOriginalTextCsl();
    }

    public void show() {
        performMotion(0, null);
    }

    public void shrink() {
        performMotion(2, null);
    }

    public ExtendedFloatingActionButton(@kya Context context, @l1b AttributeSet attributeSet) {
        this(context, attributeSet, R.attr.extendedFloatingActionButtonStyle);
    }

    public void extend(@kya l lVar) {
        performMotion(3, lVar);
    }

    public void hide(@kya l lVar) {
        performMotion(1, lVar);
    }

    public void show(@kya l lVar) {
        performMotion(0, lVar);
    }

    public void shrink(@kya l lVar) {
        performMotion(2, lVar);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public ExtendedFloatingActionButton(@kya Context context, @l1b AttributeSet attributeSet, int i2) {
        int i3 = K1;
        super(wp9.wrap(context, attributeSet, i2, i3), attributeSet, i2);
        this.t1 = 0;
        ez ezVar = new ez();
        this.u1 = ezVar;
        m mVar = new m(ezVar);
        this.x1 = mVar;
        k kVar = new k(ezVar);
        this.y1 = kVar;
        this.D1 = true;
        this.E1 = false;
        this.F1 = false;
        Context context2 = getContext();
        this.C1 = new ExtendedFloatingActionButtonBehavior(context2, attributeSet);
        TypedArray typedArrayObtainStyledAttributes = t7g.obtainStyledAttributes(context2, attributeSet, R.styleable.ExtendedFloatingActionButton, i2, i3, new int[0]);
        uja ujaVarCreateFromAttribute = uja.createFromAttribute(context2, typedArrayObtainStyledAttributes, R.styleable.ExtendedFloatingActionButton_showMotionSpec);
        uja ujaVarCreateFromAttribute2 = uja.createFromAttribute(context2, typedArrayObtainStyledAttributes, R.styleable.ExtendedFloatingActionButton_hideMotionSpec);
        uja ujaVarCreateFromAttribute3 = uja.createFromAttribute(context2, typedArrayObtainStyledAttributes, R.styleable.ExtendedFloatingActionButton_extendMotionSpec);
        uja ujaVarCreateFromAttribute4 = uja.createFromAttribute(context2, typedArrayObtainStyledAttributes, R.styleable.ExtendedFloatingActionButton_shrinkMotionSpec);
        this.z1 = typedArrayObtainStyledAttributes.getDimensionPixelSize(R.styleable.ExtendedFloatingActionButton_collapsedSize, -1);
        int i4 = typedArrayObtainStyledAttributes.getInt(R.styleable.ExtendedFloatingActionButton_extendStrategy, 1);
        this.J1 = i4;
        this.A1 = vfh.getPaddingStart(this);
        this.B1 = vfh.getPaddingEnd(this);
        ez ezVar2 = new ez();
        j jVar = new j(ezVar2, getSizeFromExtendStrategyType(i4), true);
        this.w1 = jVar;
        j jVar2 = new j(ezVar2, new a(), false);
        this.v1 = jVar2;
        mVar.setMotionSpec(ujaVarCreateFromAttribute);
        kVar.setMotionSpec(ujaVarCreateFromAttribute2);
        jVar.setMotionSpec(ujaVarCreateFromAttribute3);
        jVar2.setMotionSpec(ujaVarCreateFromAttribute4);
        typedArrayObtainStyledAttributes.recycle();
        setShapeAppearanceModel(mpe.builder(context2, attributeSet, i2, i3, mpe.m).build());
        saveOriginalTextCsl();
    }

    @Override // android.widget.TextView
    public void setTextColor(@kya ColorStateList colorStateList) {
        super.setTextColor(colorStateList);
        saveOriginalTextCsl();
    }
}
