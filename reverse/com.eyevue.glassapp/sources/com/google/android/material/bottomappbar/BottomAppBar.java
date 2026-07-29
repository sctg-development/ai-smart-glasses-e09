package com.google.android.material.bottomappbar;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.widget.ActionMenuView;
import androidx.appcompat.widget.Toolbar;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.customview.view.AbsSavedState;
import com.google.android.material.R;
import com.google.android.material.behavior.HideBottomViewOnScrollBehavior;
import com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton;
import com.google.android.material.floatingactionbutton.FloatingActionButton;
import defpackage.a64;
import defpackage.fpd;
import defpackage.ga1;
import defpackage.jba;
import defpackage.jjh;
import defpackage.kya;
import defpackage.l1b;
import defpackage.m92;
import defpackage.mi4;
import defpackage.mng;
import defpackage.mpe;
import defpackage.py6;
import defpackage.qp9;
import defpackage.qy;
import defpackage.rp9;
import defpackage.sp9;
import defpackage.t7g;
import defpackage.v1d;
import defpackage.vfh;
import defpackage.vth;
import defpackage.wja;
import defpackage.wp9;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public class BottomAppBar extends Toolbar implements CoordinatorLayout.b {
    public static final int A2 = -1;
    public static final int B2 = 0;
    public static final int o2 = 300;
    public static final float r2 = 0.2f;
    public static final int s2 = 0;
    public static final int t2 = 1;
    public static final int u2 = 0;
    public static final int v2 = 1;
    public static final int w2 = 0;
    public static final int x2 = 1;
    public static final int y2 = 0;
    public static final int z2 = 1;

    @l1b
    public Integer N1;
    public final rp9 O1;

    @l1b
    public Animator P1;

    @l1b
    public Animator Q1;
    public int R1;
    public int S1;
    public int T1;
    public final int U1;

    @v1d
    public int V1;
    public int W1;
    public final boolean X1;
    public boolean Y1;
    public final boolean Z1;
    public final boolean a2;
    public final boolean b2;
    public int c2;
    public ArrayList<j> d2;

    @jba
    public int e2;
    public boolean f2;
    public boolean g2;
    public Behavior h2;
    public int i2;
    public int j2;
    public int k2;

    @kya
    public AnimatorListenerAdapter l2;

    @kya
    public mng<FloatingActionButton> m2;
    public static final int n2 = R.style.Widget_MaterialComponents_BottomAppBar;
    public static final int p2 = R.attr.motionDurationLong2;
    public static final int q2 = R.attr.motionEasingEmphasizedInterpolator;

    public static class Behavior extends HideBottomViewOnScrollBehavior<BottomAppBar> {

        @kya
        public final Rect v;
        public WeakReference<BottomAppBar> w;
        public int x;
        public final View.OnLayoutChangeListener y;

        public class a implements View.OnLayoutChangeListener {
            public a() {
            }

            @Override // android.view.View.OnLayoutChangeListener
            public void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
                BottomAppBar bottomAppBar = (BottomAppBar) Behavior.this.w.get();
                if (bottomAppBar == null || !((view instanceof FloatingActionButton) || (view instanceof ExtendedFloatingActionButton))) {
                    view.removeOnLayoutChangeListener(this);
                    return;
                }
                int height = view.getHeight();
                if (view instanceof FloatingActionButton) {
                    FloatingActionButton floatingActionButton = (FloatingActionButton) view;
                    floatingActionButton.getMeasuredContentRect(Behavior.this.v);
                    int iHeight = Behavior.this.v.height();
                    bottomAppBar.V(iHeight);
                    bottomAppBar.setFabCornerSize(floatingActionButton.getShapeAppearanceModel().getTopLeftCornerSize().getCornerSize(new RectF(Behavior.this.v)));
                    height = iHeight;
                }
                CoordinatorLayout.g gVar = (CoordinatorLayout.g) view.getLayoutParams();
                if (Behavior.this.x == 0) {
                    if (bottomAppBar.T1 == 1) {
                        ((ViewGroup.MarginLayoutParams) gVar).bottomMargin = bottomAppBar.getBottomInset() + (bottomAppBar.getResources().getDimensionPixelOffset(R.dimen.mtrl_bottomappbar_fab_bottom_margin) - ((view.getMeasuredHeight() - height) / 2));
                    }
                    ((ViewGroup.MarginLayoutParams) gVar).leftMargin = bottomAppBar.getLeftInset();
                    ((ViewGroup.MarginLayoutParams) gVar).rightMargin = bottomAppBar.getRightInset();
                    if (jjh.isLayoutRtl(view)) {
                        ((ViewGroup.MarginLayoutParams) gVar).leftMargin += bottomAppBar.U1;
                    } else {
                        ((ViewGroup.MarginLayoutParams) gVar).rightMargin += bottomAppBar.U1;
                    }
                }
                bottomAppBar.setCutoutStateAndTranslateFab();
            }
        }

        public Behavior() {
            this.y = new a();
            this.v = new Rect();
        }

        @Override // com.google.android.material.behavior.HideBottomViewOnScrollBehavior, androidx.coordinatorlayout.widget.CoordinatorLayout.c
        public boolean onLayoutChild(@kya CoordinatorLayout coordinatorLayout, @kya BottomAppBar bottomAppBar, int i) {
            this.w = new WeakReference<>(bottomAppBar);
            View viewFindDependentView = bottomAppBar.findDependentView();
            if (viewFindDependentView != null && !vfh.isLaidOut(viewFindDependentView)) {
                BottomAppBar.updateFabAnchorGravity(bottomAppBar, viewFindDependentView);
                this.x = ((ViewGroup.MarginLayoutParams) ((CoordinatorLayout.g) viewFindDependentView.getLayoutParams())).bottomMargin;
                if (viewFindDependentView instanceof FloatingActionButton) {
                    FloatingActionButton floatingActionButton = (FloatingActionButton) viewFindDependentView;
                    if (bottomAppBar.T1 == 0 && bottomAppBar.X1) {
                        vfh.setElevation(floatingActionButton, 0.0f);
                        floatingActionButton.setCompatElevation(0.0f);
                    }
                    if (floatingActionButton.getShowMotionSpec() == null) {
                        floatingActionButton.setShowMotionSpecResource(R.animator.mtrl_fab_show_motion_spec);
                    }
                    if (floatingActionButton.getHideMotionSpec() == null) {
                        floatingActionButton.setHideMotionSpecResource(R.animator.mtrl_fab_hide_motion_spec);
                    }
                    bottomAppBar.addFabAnimationListeners(floatingActionButton);
                }
                viewFindDependentView.addOnLayoutChangeListener(this.y);
                bottomAppBar.setCutoutStateAndTranslateFab();
            }
            coordinatorLayout.onLayoutChild(bottomAppBar, i);
            return super.onLayoutChild(coordinatorLayout, bottomAppBar, i);
        }

        @Override // com.google.android.material.behavior.HideBottomViewOnScrollBehavior, androidx.coordinatorlayout.widget.CoordinatorLayout.c
        public boolean onStartNestedScroll(@kya CoordinatorLayout coordinatorLayout, @kya BottomAppBar bottomAppBar, @kya View view, @kya View view2, int i, int i2) {
            return bottomAppBar.getHideOnScroll() && super.onStartNestedScroll(coordinatorLayout, bottomAppBar, view, view2, i, i2);
        }

        public Behavior(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            this.y = new a();
            this.v = new Rect();
        }
    }

    public static class SavedState extends AbsSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = new a();
        public int a;
        public boolean b;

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

        public SavedState(Parcelable parcelable) {
            super(parcelable);
        }

        @Override // androidx.customview.view.AbsSavedState, android.os.Parcelable
        public void writeToParcel(@kya Parcel parcel, int i) {
            super.writeToParcel(parcel, i);
            parcel.writeInt(this.a);
            parcel.writeInt(this.b ? 1 : 0);
        }

        public SavedState(@kya Parcel parcel, ClassLoader classLoader) {
            super(parcel, classLoader);
            this.a = parcel.readInt();
            this.b = parcel.readInt() != 0;
        }
    }

    public class a extends AnimatorListenerAdapter {
        public a() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            if (BottomAppBar.this.f2) {
                return;
            }
            BottomAppBar bottomAppBar = BottomAppBar.this;
            bottomAppBar.maybeAnimateMenuView(bottomAppBar.R1, BottomAppBar.this.g2);
        }
    }

    public class b implements mng<FloatingActionButton> {
        public b() {
        }

        @Override // defpackage.mng
        public void onScaleChanged(@kya FloatingActionButton floatingActionButton) {
            BottomAppBar.this.O1.setInterpolation((floatingActionButton.getVisibility() == 0 && BottomAppBar.this.T1 == 1) ? floatingActionButton.getScaleY() : 0.0f);
        }

        @Override // defpackage.mng
        public void onTranslationChanged(@kya FloatingActionButton floatingActionButton) {
            if (BottomAppBar.this.T1 != 1) {
                return;
            }
            float translationX = floatingActionButton.getTranslationX();
            if (BottomAppBar.this.getTopEdgeTreatment().getHorizontalOffset() != translationX) {
                BottomAppBar.this.getTopEdgeTreatment().h(translationX);
                BottomAppBar.this.O1.invalidateSelf();
            }
            float fMax = Math.max(0.0f, -floatingActionButton.getTranslationY());
            if (BottomAppBar.this.getTopEdgeTreatment().b() != fMax) {
                BottomAppBar.this.getTopEdgeTreatment().e(fMax);
                BottomAppBar.this.O1.invalidateSelf();
            }
            BottomAppBar.this.O1.setInterpolation(floatingActionButton.getVisibility() == 0 ? floatingActionButton.getScaleY() : 0.0f);
        }
    }

    public class c implements jjh.e {
        public c() {
        }

        @Override // jjh.e
        @kya
        public vth onApplyWindowInsets(View view, @kya vth vthVar, @kya jjh.f fVar) {
            boolean z;
            if (BottomAppBar.this.Z1) {
                BottomAppBar.this.i2 = vthVar.getSystemWindowInsetBottom();
            }
            boolean z2 = false;
            if (BottomAppBar.this.a2) {
                z = BottomAppBar.this.k2 != vthVar.getSystemWindowInsetLeft();
                BottomAppBar.this.k2 = vthVar.getSystemWindowInsetLeft();
            } else {
                z = false;
            }
            if (BottomAppBar.this.b2) {
                boolean z3 = BottomAppBar.this.j2 != vthVar.getSystemWindowInsetRight();
                BottomAppBar.this.j2 = vthVar.getSystemWindowInsetRight();
                z2 = z3;
            }
            if (z || z2) {
                BottomAppBar.this.cancelAnimations();
                BottomAppBar.this.setCutoutStateAndTranslateFab();
                BottomAppBar.this.setActionMenuViewPosition();
            }
            return vthVar;
        }
    }

    public class d extends AnimatorListenerAdapter {
        public d() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            BottomAppBar.this.dispatchAnimationEnd();
            BottomAppBar.this.P1 = null;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            BottomAppBar.this.dispatchAnimationStart();
        }
    }

    public class e extends FloatingActionButton.b {
        public final /* synthetic */ int a;

        public class a extends FloatingActionButton.b {
            public a() {
            }

            @Override // com.google.android.material.floatingactionbutton.FloatingActionButton.b
            public void onShown(FloatingActionButton floatingActionButton) {
                BottomAppBar.this.dispatchAnimationEnd();
            }
        }

        public e(int i) {
            this.a = i;
        }

        @Override // com.google.android.material.floatingactionbutton.FloatingActionButton.b
        public void onHidden(@kya FloatingActionButton floatingActionButton) {
            floatingActionButton.setTranslationX(BottomAppBar.this.getFabTranslationX(this.a));
            floatingActionButton.show(new a());
        }
    }

    public class f extends AnimatorListenerAdapter {
        public f() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            BottomAppBar.this.dispatchAnimationEnd();
            BottomAppBar.this.f2 = false;
            BottomAppBar.this.Q1 = null;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            BottomAppBar.this.dispatchAnimationStart();
        }
    }

    public class g extends AnimatorListenerAdapter {
        public boolean a;
        public final /* synthetic */ ActionMenuView b;
        public final /* synthetic */ int c;
        public final /* synthetic */ boolean d;

        public g(ActionMenuView actionMenuView, int i, boolean z) {
            this.b = actionMenuView;
            this.c = i;
            this.d = z;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
            this.a = true;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            if (this.a) {
                return;
            }
            boolean z = BottomAppBar.this.e2 != 0;
            BottomAppBar bottomAppBar = BottomAppBar.this;
            bottomAppBar.replaceMenu(bottomAppBar.e2);
            BottomAppBar.this.translateActionMenuView(this.b, this.c, this.d, z);
        }
    }

    public class h implements Runnable {
        public final /* synthetic */ ActionMenuView a;
        public final /* synthetic */ int b;
        public final /* synthetic */ boolean c;

        public h(ActionMenuView actionMenuView, int i, boolean z) {
            this.a = actionMenuView;
            this.b = i;
            this.c = z;
        }

        @Override // java.lang.Runnable
        public void run() {
            ActionMenuView actionMenuView = this.a;
            actionMenuView.setTranslationX(BottomAppBar.this.T(actionMenuView, this.b, this.c));
        }
    }

    public class i extends AnimatorListenerAdapter {
        public i() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            BottomAppBar.this.l2.onAnimationStart(animator);
            FloatingActionButton floatingActionButtonFindDependentFab = BottomAppBar.this.findDependentFab();
            if (floatingActionButtonFindDependentFab != null) {
                floatingActionButtonFindDependentFab.setTranslationX(BottomAppBar.this.getFabTranslationX());
            }
        }
    }

    public interface j {
        void onAnimationEnd(BottomAppBar bottomAppBar);

        void onAnimationStart(BottomAppBar bottomAppBar);
    }

    @Retention(RetentionPolicy.SOURCE)
    public @interface k {
    }

    @fpd({fpd.a.LIBRARY_GROUP})
    @Retention(RetentionPolicy.SOURCE)
    public @interface l {
    }

    @Retention(RetentionPolicy.SOURCE)
    public @interface m {
    }

    @fpd({fpd.a.LIBRARY_GROUP})
    @Retention(RetentionPolicy.SOURCE)
    public @interface n {
    }

    public BottomAppBar(@kya Context context) {
        this(context, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addFabAnimationListeners(@kya FloatingActionButton floatingActionButton) {
        floatingActionButton.addOnHideAnimationListener(this.l2);
        floatingActionButton.addOnShowAnimationListener(new i());
        floatingActionButton.addTransformationCallback(this.m2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void cancelAnimations() {
        Animator animator = this.Q1;
        if (animator != null) {
            animator.cancel();
        }
        Animator animator2 = this.P1;
        if (animator2 != null) {
            animator2.cancel();
        }
    }

    private void createFabTranslationXAnimation(int i2, @kya List<Animator> list) {
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(findDependentFab(), "translationX", getFabTranslationX(i2));
        objectAnimatorOfFloat.setDuration(getFabAlignmentAnimationDuration());
        list.add(objectAnimatorOfFloat);
    }

    private void createMenuViewTranslationAnimation(int i2, boolean z, @kya List<Animator> list) {
        ActionMenuView actionMenuView = getActionMenuView();
        if (actionMenuView == null) {
            return;
        }
        float fabAlignmentAnimationDuration = getFabAlignmentAnimationDuration();
        Animator animatorOfFloat = ObjectAnimator.ofFloat(actionMenuView, "alpha", 1.0f);
        animatorOfFloat.setDuration((long) (0.8f * fabAlignmentAnimationDuration));
        if (Math.abs(actionMenuView.getTranslationX() - T(actionMenuView, i2, z)) <= 1.0f) {
            if (actionMenuView.getAlpha() < 1.0f) {
                list.add(animatorOfFloat);
            }
        } else {
            ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(actionMenuView, "alpha", 0.0f);
            objectAnimatorOfFloat.setDuration((long) (fabAlignmentAnimationDuration * 0.2f));
            objectAnimatorOfFloat.addListener(new g(actionMenuView, i2, z));
            AnimatorSet animatorSet = new AnimatorSet();
            animatorSet.playSequentially(objectAnimatorOfFloat, animatorOfFloat);
            list.add(animatorSet);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void dispatchAnimationEnd() {
        ArrayList<j> arrayList;
        int i2 = this.c2 - 1;
        this.c2 = i2;
        if (i2 != 0 || (arrayList = this.d2) == null) {
            return;
        }
        Iterator<j> it = arrayList.iterator();
        while (it.hasNext()) {
            it.next().onAnimationEnd(this);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void dispatchAnimationStart() {
        ArrayList<j> arrayList;
        int i2 = this.c2;
        this.c2 = i2 + 1;
        if (i2 != 0 || (arrayList = this.d2) == null) {
            return;
        }
        Iterator<j> it = arrayList.iterator();
        while (it.hasNext()) {
            it.next().onAnimationStart(this);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    @l1b
    public FloatingActionButton findDependentFab() {
        View viewFindDependentView = findDependentView();
        if (viewFindDependentView instanceof FloatingActionButton) {
            return (FloatingActionButton) viewFindDependentView;
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    @l1b
    public View findDependentView() {
        if (!(getParent() instanceof CoordinatorLayout)) {
            return null;
        }
        for (View view : ((CoordinatorLayout) getParent()).getDependents(this)) {
            if ((view instanceof FloatingActionButton) || (view instanceof ExtendedFloatingActionButton)) {
                return view;
            }
        }
        return null;
    }

    @l1b
    private ActionMenuView getActionMenuView() {
        for (int i2 = 0; i2 < getChildCount(); i2++) {
            View childAt = getChildAt(i2);
            if (childAt instanceof ActionMenuView) {
                return (ActionMenuView) childAt;
            }
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int getBottomInset() {
        return this.i2;
    }

    private int getFabAlignmentAnimationDuration() {
        return wja.resolveThemeDuration(getContext(), p2, 300);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public float getFabTranslationX(int i2) {
        boolean zIsLayoutRtl = jjh.isLayoutRtl(this);
        if (i2 != 1) {
            return 0.0f;
        }
        View viewFindDependentView = findDependentView();
        return ((getMeasuredWidth() / 2) - ((zIsLayoutRtl ? this.k2 : this.j2) + ((this.V1 == -1 || viewFindDependentView == null) ? this.U1 : (viewFindDependentView.getMeasuredWidth() / 2) + this.V1))) * (zIsLayoutRtl ? -1 : 1);
    }

    private float getFabTranslationY() {
        if (this.T1 == 1) {
            return -getTopEdgeTreatment().b();
        }
        View viewFindDependentView = findDependentView();
        return viewFindDependentView != null ? (-((getMeasuredHeight() + getBottomInset()) - viewFindDependentView.getMeasuredHeight())) / 2 : 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int getLeftInset() {
        return this.k2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int getRightInset() {
        return this.j2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    @kya
    public ga1 getTopEdgeTreatment() {
        return (ga1) this.O1.getShapeAppearanceModel().getTopEdge();
    }

    private boolean isFabVisibleOrWillBeShown() {
        FloatingActionButton floatingActionButtonFindDependentFab = findDependentFab();
        return floatingActionButtonFindDependentFab != null && floatingActionButtonFindDependentFab.isOrWillBeShown();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void maybeAnimateMenuView(int i2, boolean z) {
        if (!vfh.isLaidOut(this)) {
            this.f2 = false;
            replaceMenu(this.e2);
            return;
        }
        Animator animator = this.Q1;
        if (animator != null) {
            animator.cancel();
        }
        ArrayList arrayList = new ArrayList();
        if (!isFabVisibleOrWillBeShown()) {
            i2 = 0;
            z = false;
        }
        createMenuViewTranslationAnimation(i2, z, arrayList);
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.playTogether(arrayList);
        this.Q1 = animatorSet;
        animatorSet.addListener(new f());
        this.Q1.start();
    }

    private void maybeAnimateModeChange(int i2) {
        if (this.R1 == i2 || !vfh.isLaidOut(this)) {
            return;
        }
        Animator animator = this.P1;
        if (animator != null) {
            animator.cancel();
        }
        ArrayList arrayList = new ArrayList();
        if (this.S1 == 1) {
            createFabTranslationXAnimation(i2, arrayList);
        } else {
            S(i2, arrayList);
        }
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.playTogether(arrayList);
        animatorSet.setInterpolator(wja.resolveThemeInterpolator(getContext(), q2, qy.a));
        this.P1 = animatorSet;
        animatorSet.addListener(new d());
        this.P1.start();
    }

    @l1b
    private Drawable maybeTintNavigationIcon(@l1b Drawable drawable) {
        if (drawable == null || this.N1 == null) {
            return drawable;
        }
        Drawable drawableWrap = mi4.wrap(drawable.mutate());
        mi4.setTint(drawableWrap, this.N1.intValue());
        return drawableWrap;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setActionMenuViewPosition() {
        ActionMenuView actionMenuView = getActionMenuView();
        if (actionMenuView == null || this.Q1 != null) {
            return;
        }
        actionMenuView.setAlpha(1.0f);
        if (isFabVisibleOrWillBeShown()) {
            translateActionMenuView(actionMenuView, this.R1, this.g2);
        } else {
            translateActionMenuView(actionMenuView, 0, false);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setCutoutStateAndTranslateFab() {
        getTopEdgeTreatment().h(getFabTranslationX());
        this.O1.setInterpolation((this.g2 && isFabVisibleOrWillBeShown() && this.T1 == 1) ? 1.0f : 0.0f);
        View viewFindDependentView = findDependentView();
        if (viewFindDependentView != null) {
            viewFindDependentView.setTranslationY(getFabTranslationY());
            viewFindDependentView.setTranslationX(getFabTranslationX());
        }
    }

    private void translateActionMenuView(@kya ActionMenuView actionMenuView, int i2, boolean z) {
        translateActionMenuView(actionMenuView, i2, z, false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void updateFabAnchorGravity(BottomAppBar bottomAppBar, View view) {
        CoordinatorLayout.g gVar = (CoordinatorLayout.g) view.getLayoutParams();
        gVar.d = 17;
        int i2 = bottomAppBar.T1;
        if (i2 == 1) {
            gVar.d = 17 | 48;
        }
        if (i2 == 0) {
            gVar.d |= 80;
        }
    }

    public void R(@kya j jVar) {
        if (this.d2 == null) {
            this.d2 = new ArrayList<>();
        }
        this.d2.add(jVar);
    }

    public void S(int i2, List<Animator> list) {
        FloatingActionButton floatingActionButtonFindDependentFab = findDependentFab();
        if (floatingActionButtonFindDependentFab == null || floatingActionButtonFindDependentFab.isOrWillBeHidden()) {
            return;
        }
        dispatchAnimationStart();
        floatingActionButtonFindDependentFab.hide(new e(i2));
    }

    public int T(@kya ActionMenuView actionMenuView, int i2, boolean z) {
        int dimensionPixelOffset = 0;
        if (this.W1 != 1 && (i2 != 1 || !z)) {
            return 0;
        }
        boolean zIsLayoutRtl = jjh.isLayoutRtl(this);
        int measuredWidth = zIsLayoutRtl ? getMeasuredWidth() : 0;
        for (int i3 = 0; i3 < getChildCount(); i3++) {
            View childAt = getChildAt(i3);
            if ((childAt.getLayoutParams() instanceof Toolbar.g) && (((Toolbar.g) childAt.getLayoutParams()).a & py6.d) == 8388611) {
                measuredWidth = zIsLayoutRtl ? Math.min(measuredWidth, childAt.getLeft()) : Math.max(measuredWidth, childAt.getRight());
            }
        }
        int right = zIsLayoutRtl ? actionMenuView.getRight() : actionMenuView.getLeft();
        int i4 = zIsLayoutRtl ? this.j2 : -this.k2;
        if (getNavigationIcon() == null) {
            dimensionPixelOffset = getResources().getDimensionPixelOffset(R.dimen.m3_bottomappbar_horizontal_padding);
            if (!zIsLayoutRtl) {
                dimensionPixelOffset = -dimensionPixelOffset;
            }
        }
        return measuredWidth - ((right + i4) + dimensionPixelOffset);
    }

    public void U(@kya j jVar) {
        ArrayList<j> arrayList = this.d2;
        if (arrayList == null) {
            return;
        }
        arrayList.remove(jVar);
    }

    public boolean V(@v1d int i2) {
        float f2 = i2;
        if (f2 == getTopEdgeTreatment().getFabDiameter()) {
            return false;
        }
        getTopEdgeTreatment().setFabDiameter(f2);
        this.O1.invalidateSelf();
        return true;
    }

    public void addOnScrollStateChangedListener(@kya HideBottomViewOnScrollBehavior.b bVar) {
        getBehavior().addOnScrollStateChangedListener(bVar);
    }

    public void clearOnScrollStateChangedListeners() {
        getBehavior().clearOnScrollStateChangedListeners();
    }

    @l1b
    public ColorStateList getBackgroundTint() {
        return this.O1.getTintList();
    }

    @a64
    public float getCradleVerticalOffset() {
        return getTopEdgeTreatment().b();
    }

    public int getFabAlignmentMode() {
        return this.R1;
    }

    @v1d
    public int getFabAlignmentModeEndMargin() {
        return this.V1;
    }

    public int getFabAnchorMode() {
        return this.T1;
    }

    public int getFabAnimationMode() {
        return this.S1;
    }

    public float getFabCradleMargin() {
        return getTopEdgeTreatment().c();
    }

    @a64
    public float getFabCradleRoundedCornerRadius() {
        return getTopEdgeTreatment().d();
    }

    public boolean getHideOnScroll() {
        return this.Y1;
    }

    public int getMenuAlignmentMode() {
        return this.W1;
    }

    public boolean isScrolledDown() {
        return getBehavior().isScrolledDown();
    }

    public boolean isScrolledUp() {
        return getBehavior().isScrolledUp();
    }

    @Override // androidx.appcompat.widget.Toolbar, android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        sp9.setParentAbsoluteElevation(this, this.O1);
        if (getParent() instanceof ViewGroup) {
            ((ViewGroup) getParent()).setClipChildren(false);
        }
    }

    @Override // androidx.appcompat.widget.Toolbar, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z, int i2, int i3, int i4, int i5) {
        super.onLayout(z, i2, i3, i4, i5);
        if (z) {
            cancelAnimations();
            setCutoutStateAndTranslateFab();
            final View viewFindDependentView = findDependentView();
            if (viewFindDependentView != null && vfh.isLaidOut(viewFindDependentView)) {
                viewFindDependentView.post(new Runnable() { // from class: fa1
                    @Override // java.lang.Runnable
                    public final void run() {
                        viewFindDependentView.requestLayout();
                    }
                });
            }
        }
        setActionMenuViewPosition();
    }

    @Override // androidx.appcompat.widget.Toolbar, android.view.View
    public void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof SavedState)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        SavedState savedState = (SavedState) parcelable;
        super.onRestoreInstanceState(savedState.getSuperState());
        this.R1 = savedState.a;
        this.g2 = savedState.b;
    }

    @Override // androidx.appcompat.widget.Toolbar, android.view.View
    @kya
    public Parcelable onSaveInstanceState() {
        SavedState savedState = new SavedState(super.onSaveInstanceState());
        savedState.a = this.R1;
        savedState.b = this.g2;
        return savedState;
    }

    public void performHide() {
        performHide(true);
    }

    public void performShow() {
        performShow(true);
    }

    public void removeOnScrollStateChangedListener(@kya HideBottomViewOnScrollBehavior.b bVar) {
        getBehavior().removeOnScrollStateChangedListener(bVar);
    }

    public void replaceMenu(@jba int i2) {
        if (i2 != 0) {
            this.e2 = 0;
            getMenu().clear();
            inflateMenu(i2);
        }
    }

    public void setBackgroundTint(@l1b ColorStateList colorStateList) {
        mi4.setTintList(this.O1, colorStateList);
    }

    public void setCradleVerticalOffset(@a64 float f2) {
        if (f2 != getCradleVerticalOffset()) {
            getTopEdgeTreatment().e(f2);
            this.O1.invalidateSelf();
            setCutoutStateAndTranslateFab();
        }
    }

    @Override // android.view.View
    public void setElevation(float f2) {
        this.O1.setElevation(f2);
        getBehavior().setAdditionalHiddenOffsetY(this, this.O1.getShadowRadius() - this.O1.getShadowOffsetY());
    }

    public void setFabAlignmentMode(int i2) {
        setFabAlignmentModeAndReplaceMenu(i2, 0);
    }

    public void setFabAlignmentModeAndReplaceMenu(int i2, @jba int i3) {
        this.e2 = i3;
        this.f2 = true;
        maybeAnimateMenuView(i2, this.g2);
        maybeAnimateModeChange(i2);
        this.R1 = i2;
    }

    public void setFabAlignmentModeEndMargin(@v1d int i2) {
        if (this.V1 != i2) {
            this.V1 = i2;
            setCutoutStateAndTranslateFab();
        }
    }

    public void setFabAnchorMode(int i2) {
        this.T1 = i2;
        setCutoutStateAndTranslateFab();
        View viewFindDependentView = findDependentView();
        if (viewFindDependentView != null) {
            updateFabAnchorGravity(this, viewFindDependentView);
            viewFindDependentView.requestLayout();
            this.O1.invalidateSelf();
        }
    }

    public void setFabAnimationMode(int i2) {
        this.S1 = i2;
    }

    public void setFabCornerSize(@a64 float f2) {
        if (f2 != getTopEdgeTreatment().getFabCornerRadius()) {
            getTopEdgeTreatment().setFabCornerSize(f2);
            this.O1.invalidateSelf();
        }
    }

    public void setFabCradleMargin(@a64 float f2) {
        if (f2 != getFabCradleMargin()) {
            getTopEdgeTreatment().f(f2);
            this.O1.invalidateSelf();
        }
    }

    public void setFabCradleRoundedCornerRadius(@a64 float f2) {
        if (f2 != getFabCradleRoundedCornerRadius()) {
            getTopEdgeTreatment().g(f2);
            this.O1.invalidateSelf();
        }
    }

    public void setHideOnScroll(boolean z) {
        this.Y1 = z;
    }

    public void setMenuAlignmentMode(int i2) {
        if (this.W1 != i2) {
            this.W1 = i2;
            ActionMenuView actionMenuView = getActionMenuView();
            if (actionMenuView != null) {
                translateActionMenuView(actionMenuView, this.R1, isFabVisibleOrWillBeShown());
            }
        }
    }

    @Override // androidx.appcompat.widget.Toolbar
    public void setNavigationIcon(@l1b Drawable drawable) {
        super.setNavigationIcon(maybeTintNavigationIcon(drawable));
    }

    public void setNavigationIconTint(@m92 int i2) {
        this.N1 = Integer.valueOf(i2);
        Drawable navigationIcon = getNavigationIcon();
        if (navigationIcon != null) {
            setNavigationIcon(navigationIcon);
        }
    }

    @Override // androidx.appcompat.widget.Toolbar
    public void setSubtitle(CharSequence charSequence) {
    }

    @Override // androidx.appcompat.widget.Toolbar
    public void setTitle(CharSequence charSequence) {
    }

    public BottomAppBar(@kya Context context, @l1b AttributeSet attributeSet) {
        this(context, attributeSet, R.attr.bottomAppBarStyle);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void translateActionMenuView(@kya ActionMenuView actionMenuView, int i2, boolean z, boolean z3) {
        h hVar = new h(actionMenuView, i2, z);
        if (z3) {
            actionMenuView.post(hVar);
        } else {
            hVar.run();
        }
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.b
    @kya
    public Behavior getBehavior() {
        if (this.h2 == null) {
            this.h2 = new Behavior();
        }
        return this.h2;
    }

    public void performHide(boolean z) {
        getBehavior().slideDown(this, z);
    }

    public void performShow(boolean z) {
        getBehavior().slideUp(this, z);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public BottomAppBar(@kya Context context, @l1b AttributeSet attributeSet, int i2) {
        int i3 = n2;
        super(wp9.wrap(context, attributeSet, i2, i3), attributeSet, i2);
        rp9 rp9Var = new rp9();
        this.O1 = rp9Var;
        this.c2 = 0;
        this.e2 = 0;
        this.f2 = false;
        this.g2 = true;
        this.l2 = new a();
        this.m2 = new b();
        Context context2 = getContext();
        TypedArray typedArrayObtainStyledAttributes = t7g.obtainStyledAttributes(context2, attributeSet, R.styleable.BottomAppBar, i2, i3, new int[0]);
        ColorStateList colorStateList = qp9.getColorStateList(context2, typedArrayObtainStyledAttributes, R.styleable.BottomAppBar_backgroundTint);
        if (typedArrayObtainStyledAttributes.hasValue(R.styleable.BottomAppBar_navigationIconTint)) {
            setNavigationIconTint(typedArrayObtainStyledAttributes.getColor(R.styleable.BottomAppBar_navigationIconTint, -1));
        }
        int dimensionPixelSize = typedArrayObtainStyledAttributes.getDimensionPixelSize(R.styleable.BottomAppBar_elevation, 0);
        float dimensionPixelOffset = typedArrayObtainStyledAttributes.getDimensionPixelOffset(R.styleable.BottomAppBar_fabCradleMargin, 0);
        float dimensionPixelOffset2 = typedArrayObtainStyledAttributes.getDimensionPixelOffset(R.styleable.BottomAppBar_fabCradleRoundedCornerRadius, 0);
        float dimensionPixelOffset3 = typedArrayObtainStyledAttributes.getDimensionPixelOffset(R.styleable.BottomAppBar_fabCradleVerticalOffset, 0);
        this.R1 = typedArrayObtainStyledAttributes.getInt(R.styleable.BottomAppBar_fabAlignmentMode, 0);
        this.S1 = typedArrayObtainStyledAttributes.getInt(R.styleable.BottomAppBar_fabAnimationMode, 0);
        this.T1 = typedArrayObtainStyledAttributes.getInt(R.styleable.BottomAppBar_fabAnchorMode, 1);
        this.X1 = typedArrayObtainStyledAttributes.getBoolean(R.styleable.BottomAppBar_removeEmbeddedFabElevation, true);
        this.W1 = typedArrayObtainStyledAttributes.getInt(R.styleable.BottomAppBar_menuAlignmentMode, 0);
        this.Y1 = typedArrayObtainStyledAttributes.getBoolean(R.styleable.BottomAppBar_hideOnScroll, false);
        this.Z1 = typedArrayObtainStyledAttributes.getBoolean(R.styleable.BottomAppBar_paddingBottomSystemWindowInsets, false);
        this.a2 = typedArrayObtainStyledAttributes.getBoolean(R.styleable.BottomAppBar_paddingLeftSystemWindowInsets, false);
        this.b2 = typedArrayObtainStyledAttributes.getBoolean(R.styleable.BottomAppBar_paddingRightSystemWindowInsets, false);
        this.V1 = typedArrayObtainStyledAttributes.getDimensionPixelOffset(R.styleable.BottomAppBar_fabAlignmentModeEndMargin, -1);
        boolean z = typedArrayObtainStyledAttributes.getBoolean(R.styleable.BottomAppBar_addElevationShadow, true);
        typedArrayObtainStyledAttributes.recycle();
        this.U1 = getResources().getDimensionPixelOffset(R.dimen.mtrl_bottomappbar_fabOffsetEndMode);
        rp9Var.setShapeAppearanceModel(mpe.builder().setTopEdge(new ga1(dimensionPixelOffset, dimensionPixelOffset2, dimensionPixelOffset3)).build());
        if (z) {
            rp9Var.setShadowCompatibilityMode(2);
        } else {
            rp9Var.setShadowCompatibilityMode(1);
            if (Build.VERSION.SDK_INT >= 28) {
                setOutlineAmbientShadowColor(0);
                setOutlineSpotShadowColor(0);
            }
        }
        rp9Var.setPaintStyle(Paint.Style.FILL);
        rp9Var.initializeElevationOverlay(context2);
        setElevation(dimensionPixelSize);
        mi4.setTintList(rp9Var, colorStateList);
        vfh.setBackground(this, rp9Var);
        jjh.doOnApplyWindowInsets(this, attributeSet, i2, i3, new c());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public float getFabTranslationX() {
        return getFabTranslationX(this.R1);
    }
}
