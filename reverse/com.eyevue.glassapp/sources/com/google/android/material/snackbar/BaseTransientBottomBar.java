package com.google.android.material.snackbar;

import android.accessibilityservice.AccessibilityServiceInfo;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.util.AttributeSet;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.ViewTreeObserver;
import android.view.WindowInsets;
import android.view.accessibility.AccessibilityManager;
import android.widget.FrameLayout;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.google.android.material.R;
import com.google.android.material.behavior.SwipeDismissBehavior;
import com.google.android.material.snackbar.BaseTransientBottomBar;
import defpackage.ej9;
import defpackage.fpd;
import defpackage.fwh;
import defpackage.g6;
import defpackage.i7;
import defpackage.jjh;
import defpackage.kya;
import defpackage.l1b;
import defpackage.m92;
import defpackage.me7;
import defpackage.mi4;
import defpackage.mpe;
import defpackage.nrf;
import defpackage.nu7;
import defpackage.pkb;
import defpackage.qp9;
import defpackage.qy;
import defpackage.rp9;
import defpackage.smd;
import defpackage.t7g;
import defpackage.vfh;
import defpackage.vth;
import defpackage.wja;
import defpackage.wp9;
import defpackage.zj8;
import defpackage.zw2;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public abstract class BaseTransientBottomBar<B extends BaseTransientBottomBar<B>> {
    public static final int A = 0;
    public static final int B = 1;
    public static final int C = -2;
    public static final int D = -1;
    public static final int E = 0;
    public static final int F = 250;
    public static final int G = 180;
    public static final int I = 150;
    public static final int J = 75;
    public static final float M = 0.8f;
    public static final int O = 0;
    public static final int P = 1;
    public final int a;
    public final int b;
    public final int c;
    public final TimeInterpolator d;
    public final TimeInterpolator e;
    public final TimeInterpolator f;

    @kya
    public final ViewGroup g;
    public final Context h;

    @kya
    public final SnackbarBaseLayout i;

    @kya
    public final zw2 j;
    public int k;
    public boolean l;

    @l1b
    public q m;
    public boolean n;

    @smd(29)
    public final Runnable o;
    public int p;
    public int q;
    public int r;
    public int s;
    public int t;
    public int u;
    public boolean v;
    public List<s<B>> w;
    public Behavior x;

    @l1b
    public final AccessibilityManager y;

    @kya
    public com.google.android.material.snackbar.a.b z;
    public static final TimeInterpolator H = qy.b;
    public static final TimeInterpolator K = qy.a;
    public static final TimeInterpolator L = qy.d;
    public static final boolean Q = false;
    public static final int[] R = {R.attr.snackbarStyle};
    public static final String S = BaseTransientBottomBar.class.getSimpleName();

    @kya
    public static final Handler N = new Handler(Looper.getMainLooper(), new h());

    public static class Behavior extends SwipeDismissBehavior<View> {

        @kya
        public final t z = new t(this);

        /* JADX INFO: Access modifiers changed from: private */
        public void setBaseTransientBottomBar(@kya BaseTransientBottomBar<?> baseTransientBottomBar) {
            this.z.setBaseTransientBottomBar(baseTransientBottomBar);
        }

        @Override // com.google.android.material.behavior.SwipeDismissBehavior
        public boolean canSwipeDismissView(View view) {
            return this.z.canSwipeDismissView(view);
        }

        @Override // com.google.android.material.behavior.SwipeDismissBehavior, androidx.coordinatorlayout.widget.CoordinatorLayout.c
        public boolean onInterceptTouchEvent(@kya CoordinatorLayout coordinatorLayout, @kya View view, @kya MotionEvent motionEvent) {
            this.z.onInterceptTouchEvent(coordinatorLayout, view, motionEvent);
            return super.onInterceptTouchEvent(coordinatorLayout, view, motionEvent);
        }
    }

    @fpd({fpd.a.LIBRARY_GROUP})
    public static class SnackbarBaseLayout extends FrameLayout {
        public static final View.OnTouchListener M = new a();
        public ColorStateList C;
        public PorterDuff.Mode F;

        @l1b
        public Rect H;
        public boolean L;

        @l1b
        public BaseTransientBottomBar<?> a;

        @l1b
        public mpe b;
        public int c;
        public final float d;
        public final float e;
        public final int f;
        public final int m;

        public class a implements View.OnTouchListener {
            @Override // android.view.View.OnTouchListener
            @nrf({"ClickableViewAccessibility"})
            public boolean onTouch(View view, MotionEvent motionEvent) {
                return true;
            }
        }

        public SnackbarBaseLayout(@kya Context context) {
            this(context, null);
        }

        @kya
        private Drawable createThemedBackground() {
            int iLayer = ej9.layer(this, R.attr.colorSurface, R.attr.colorOnSurface, getBackgroundOverlayColorAlpha());
            mpe mpeVar = this.b;
            Drawable drawableCreateMaterialShapeDrawableBackground = mpeVar != null ? BaseTransientBottomBar.createMaterialShapeDrawableBackground(iLayer, mpeVar) : BaseTransientBottomBar.createGradientDrawableBackground(iLayer, getResources());
            if (this.C == null) {
                return mi4.wrap(drawableCreateMaterialShapeDrawableBackground);
            }
            Drawable drawableWrap = mi4.wrap(drawableCreateMaterialShapeDrawableBackground);
            mi4.setTintList(drawableWrap, this.C);
            return drawableWrap;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setBaseTransientBottomBar(BaseTransientBottomBar<?> baseTransientBottomBar) {
            this.a = baseTransientBottomBar;
        }

        private void updateOriginalMargins(ViewGroup.MarginLayoutParams marginLayoutParams) {
            this.H = new Rect(marginLayoutParams.leftMargin, marginLayoutParams.topMargin, marginLayoutParams.rightMargin, marginLayoutParams.bottomMargin);
        }

        public void c(ViewGroup viewGroup) {
            this.L = true;
            viewGroup.addView(this);
            this.L = false;
        }

        public float getActionTextColorAlpha() {
            return this.e;
        }

        public int getAnimationMode() {
            return this.c;
        }

        public float getBackgroundOverlayColorAlpha() {
            return this.d;
        }

        public int getMaxInlineActionWidth() {
            return this.m;
        }

        public int getMaxWidth() {
            return this.f;
        }

        @Override // android.view.ViewGroup, android.view.View
        public void onAttachedToWindow() {
            super.onAttachedToWindow();
            BaseTransientBottomBar<?> baseTransientBottomBar = this.a;
            if (baseTransientBottomBar != null) {
                baseTransientBottomBar.A();
            }
            vfh.requestApplyInsets(this);
        }

        @Override // android.view.ViewGroup, android.view.View
        public void onDetachedFromWindow() {
            super.onDetachedFromWindow();
            BaseTransientBottomBar<?> baseTransientBottomBar = this.a;
            if (baseTransientBottomBar != null) {
                baseTransientBottomBar.B();
            }
        }

        @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
        public void onLayout(boolean z, int i, int i2, int i3, int i4) {
            super.onLayout(z, i, i2, i3, i4);
            BaseTransientBottomBar<?> baseTransientBottomBar = this.a;
            if (baseTransientBottomBar != null) {
                baseTransientBottomBar.C();
            }
        }

        @Override // android.widget.FrameLayout, android.view.View
        public void onMeasure(int i, int i2) {
            super.onMeasure(i, i2);
            if (this.f > 0) {
                int measuredWidth = getMeasuredWidth();
                int i3 = this.f;
                if (measuredWidth > i3) {
                    super.onMeasure(View.MeasureSpec.makeMeasureSpec(i3, 1073741824), i2);
                }
            }
        }

        public void setAnimationMode(int i) {
            this.c = i;
        }

        @Override // android.view.View
        public void setBackground(@l1b Drawable drawable) {
            setBackgroundDrawable(drawable);
        }

        @Override // android.view.View
        public void setBackgroundDrawable(@l1b Drawable drawable) {
            if (drawable != null && this.C != null) {
                drawable = mi4.wrap(drawable.mutate());
                mi4.setTintList(drawable, this.C);
                mi4.setTintMode(drawable, this.F);
            }
            super.setBackgroundDrawable(drawable);
        }

        @Override // android.view.View
        public void setBackgroundTintList(@l1b ColorStateList colorStateList) {
            this.C = colorStateList;
            if (getBackground() != null) {
                Drawable drawableWrap = mi4.wrap(getBackground().mutate());
                mi4.setTintList(drawableWrap, colorStateList);
                mi4.setTintMode(drawableWrap, this.F);
                if (drawableWrap != getBackground()) {
                    super.setBackgroundDrawable(drawableWrap);
                }
            }
        }

        @Override // android.view.View
        public void setBackgroundTintMode(@l1b PorterDuff.Mode mode) {
            this.F = mode;
            if (getBackground() != null) {
                Drawable drawableWrap = mi4.wrap(getBackground().mutate());
                mi4.setTintMode(drawableWrap, mode);
                if (drawableWrap != getBackground()) {
                    super.setBackgroundDrawable(drawableWrap);
                }
            }
        }

        @Override // android.view.View
        public void setLayoutParams(ViewGroup.LayoutParams layoutParams) {
            super.setLayoutParams(layoutParams);
            if (this.L || !(layoutParams instanceof ViewGroup.MarginLayoutParams)) {
                return;
            }
            updateOriginalMargins((ViewGroup.MarginLayoutParams) layoutParams);
            BaseTransientBottomBar<?> baseTransientBottomBar = this.a;
            if (baseTransientBottomBar != null) {
                baseTransientBottomBar.updateMargins();
            }
        }

        @Override // android.view.View
        public void setOnClickListener(@l1b View.OnClickListener onClickListener) {
            setOnTouchListener(onClickListener != null ? null : M);
            super.setOnClickListener(onClickListener);
        }

        public SnackbarBaseLayout(@kya Context context, AttributeSet attributeSet) {
            super(wp9.wrap(context, attributeSet, 0, 0), attributeSet);
            Context context2 = getContext();
            TypedArray typedArrayObtainStyledAttributes = context2.obtainStyledAttributes(attributeSet, R.styleable.SnackbarLayout);
            if (typedArrayObtainStyledAttributes.hasValue(R.styleable.SnackbarLayout_elevation)) {
                vfh.setElevation(this, typedArrayObtainStyledAttributes.getDimensionPixelSize(R.styleable.SnackbarLayout_elevation, 0));
            }
            this.c = typedArrayObtainStyledAttributes.getInt(R.styleable.SnackbarLayout_animationMode, 0);
            if (typedArrayObtainStyledAttributes.hasValue(R.styleable.SnackbarLayout_shapeAppearance) || typedArrayObtainStyledAttributes.hasValue(R.styleable.SnackbarLayout_shapeAppearanceOverlay)) {
                this.b = mpe.builder(context2, attributeSet, 0, 0).build();
            }
            this.d = typedArrayObtainStyledAttributes.getFloat(R.styleable.SnackbarLayout_backgroundOverlayColorAlpha, 1.0f);
            setBackgroundTintList(qp9.getColorStateList(context2, typedArrayObtainStyledAttributes, R.styleable.SnackbarLayout_backgroundTint));
            setBackgroundTintMode(jjh.parseTintMode(typedArrayObtainStyledAttributes.getInt(R.styleable.SnackbarLayout_backgroundTintMode, -1), PorterDuff.Mode.SRC_IN));
            this.e = typedArrayObtainStyledAttributes.getFloat(R.styleable.SnackbarLayout_actionTextColorAlpha, 1.0f);
            this.f = typedArrayObtainStyledAttributes.getDimensionPixelSize(R.styleable.SnackbarLayout_android_maxWidth, -1);
            this.m = typedArrayObtainStyledAttributes.getDimensionPixelSize(R.styleable.SnackbarLayout_maxActionInlineWidth, -1);
            typedArrayObtainStyledAttributes.recycle();
            setOnTouchListener(M);
            setFocusable(true);
            if (getBackground() == null) {
                vfh.setBackground(this, createThemedBackground());
            }
        }
    }

    public class a extends AnimatorListenerAdapter {
        public final /* synthetic */ int a;

        public a(int i) {
            this.a = i;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            BaseTransientBottomBar.this.D(this.a);
        }
    }

    public class b implements ValueAnimator.AnimatorUpdateListener {
        public b() {
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(@kya ValueAnimator valueAnimator) {
            BaseTransientBottomBar.this.i.setAlpha(((Float) valueAnimator.getAnimatedValue()).floatValue());
        }
    }

    public class c implements ValueAnimator.AnimatorUpdateListener {
        public c() {
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(@kya ValueAnimator valueAnimator) {
            float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
            BaseTransientBottomBar.this.i.setScaleX(fFloatValue);
            BaseTransientBottomBar.this.i.setScaleY(fFloatValue);
        }
    }

    public class d extends AnimatorListenerAdapter {
        public d() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            BaseTransientBottomBar.this.E();
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            BaseTransientBottomBar.this.j.animateContentIn(BaseTransientBottomBar.this.c - BaseTransientBottomBar.this.a, BaseTransientBottomBar.this.a);
        }
    }

    public class e implements ValueAnimator.AnimatorUpdateListener {
        public int a;
        public final /* synthetic */ int b;

        public e(int i) {
            this.b = i;
            this.a = i;
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(@kya ValueAnimator valueAnimator) {
            int iIntValue = ((Integer) valueAnimator.getAnimatedValue()).intValue();
            if (BaseTransientBottomBar.Q) {
                vfh.offsetTopAndBottom(BaseTransientBottomBar.this.i, iIntValue - this.a);
            } else {
                BaseTransientBottomBar.this.i.setTranslationY(iIntValue);
            }
            this.a = iIntValue;
        }
    }

    public class f extends AnimatorListenerAdapter {
        public final /* synthetic */ int a;

        public f(int i) {
            this.a = i;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            BaseTransientBottomBar.this.D(this.a);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            BaseTransientBottomBar.this.j.animateContentOut(0, BaseTransientBottomBar.this.b);
        }
    }

    public class g implements ValueAnimator.AnimatorUpdateListener {
        public int a = 0;

        public g() {
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(@kya ValueAnimator valueAnimator) {
            int iIntValue = ((Integer) valueAnimator.getAnimatedValue()).intValue();
            if (BaseTransientBottomBar.Q) {
                vfh.offsetTopAndBottom(BaseTransientBottomBar.this.i, iIntValue - this.a);
            } else {
                BaseTransientBottomBar.this.i.setTranslationY(iIntValue);
            }
            this.a = iIntValue;
        }
    }

    public class h implements Handler.Callback {
        @Override // android.os.Handler.Callback
        public boolean handleMessage(@kya Message message) {
            int i = message.what;
            if (i == 0) {
                ((BaseTransientBottomBar) message.obj).G();
                return true;
            }
            if (i != 1) {
                return false;
            }
            ((BaseTransientBottomBar) message.obj).z(message.arg1);
            return true;
        }
    }

    public class i implements Runnable {
        public i() {
        }

        @Override // java.lang.Runnable
        public void run() {
            BaseTransientBottomBar baseTransientBottomBar = BaseTransientBottomBar.this;
            if (baseTransientBottomBar.i == null || baseTransientBottomBar.h == null) {
                return;
            }
            int iHeight = (fwh.getCurrentWindowBounds(BaseTransientBottomBar.this.h).height() - BaseTransientBottomBar.this.getViewAbsoluteBottom()) + ((int) BaseTransientBottomBar.this.i.getTranslationY());
            if (iHeight >= BaseTransientBottomBar.this.t) {
                BaseTransientBottomBar baseTransientBottomBar2 = BaseTransientBottomBar.this;
                baseTransientBottomBar2.u = baseTransientBottomBar2.t;
                return;
            }
            ViewGroup.LayoutParams layoutParams = BaseTransientBottomBar.this.i.getLayoutParams();
            if (!(layoutParams instanceof ViewGroup.MarginLayoutParams)) {
                Log.w(BaseTransientBottomBar.S, "Unable to apply gesture inset because layout params are not MarginLayoutParams");
                return;
            }
            BaseTransientBottomBar baseTransientBottomBar3 = BaseTransientBottomBar.this;
            baseTransientBottomBar3.u = baseTransientBottomBar3.t;
            ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin += BaseTransientBottomBar.this.t - iHeight;
            BaseTransientBottomBar.this.i.requestLayout();
        }
    }

    public class j implements pkb {
        public j() {
        }

        @Override // defpackage.pkb
        @kya
        public vth onApplyWindowInsets(View view, @kya vth vthVar) {
            BaseTransientBottomBar.this.p = vthVar.getSystemWindowInsetBottom();
            BaseTransientBottomBar.this.q = vthVar.getSystemWindowInsetLeft();
            BaseTransientBottomBar.this.r = vthVar.getSystemWindowInsetRight();
            BaseTransientBottomBar.this.updateMargins();
            return vthVar;
        }
    }

    public class k extends g6 {
        public k() {
        }

        @Override // defpackage.g6
        public void onInitializeAccessibilityNodeInfo(View view, @kya i7 i7Var) {
            super.onInitializeAccessibilityNodeInfo(view, i7Var);
            i7Var.addAction(1048576);
            i7Var.setDismissable(true);
        }

        @Override // defpackage.g6
        public boolean performAccessibilityAction(View view, int i, Bundle bundle) {
            if (i != 1048576) {
                return super.performAccessibilityAction(view, i, bundle);
            }
            BaseTransientBottomBar.this.dismiss();
            return true;
        }
    }

    public class l implements com.google.android.material.snackbar.a.b {
        public l() {
        }

        @Override // com.google.android.material.snackbar.a.b
        public void dismiss(int i) {
            Handler handler = BaseTransientBottomBar.N;
            handler.sendMessage(handler.obtainMessage(1, i, 0, BaseTransientBottomBar.this));
        }

        @Override // com.google.android.material.snackbar.a.b
        public void show() {
            Handler handler = BaseTransientBottomBar.N;
            handler.sendMessage(handler.obtainMessage(0, BaseTransientBottomBar.this));
        }
    }

    public class m implements Runnable {
        public m() {
        }

        @Override // java.lang.Runnable
        public void run() {
            BaseTransientBottomBar.this.D(3);
        }
    }

    public class n implements SwipeDismissBehavior.c {
        public n() {
        }

        @Override // com.google.android.material.behavior.SwipeDismissBehavior.c
        public void onDismiss(@kya View view) {
            if (view.getParent() != null) {
                view.setVisibility(8);
            }
            BaseTransientBottomBar.this.v(0);
        }

        @Override // com.google.android.material.behavior.SwipeDismissBehavior.c
        public void onDragStateChanged(int i) {
            if (i == 0) {
                com.google.android.material.snackbar.a.a().restoreTimeoutIfPaused(BaseTransientBottomBar.this.z);
            } else if (i == 1 || i == 2) {
                com.google.android.material.snackbar.a.a().pauseTimeout(BaseTransientBottomBar.this.z);
            }
        }
    }

    public class o implements Runnable {
        public o() {
        }

        @Override // java.lang.Runnable
        public void run() {
            SnackbarBaseLayout snackbarBaseLayout = BaseTransientBottomBar.this.i;
            if (snackbarBaseLayout == null) {
                return;
            }
            if (snackbarBaseLayout.getParent() != null) {
                BaseTransientBottomBar.this.i.setVisibility(0);
            }
            if (BaseTransientBottomBar.this.i.getAnimationMode() == 1) {
                BaseTransientBottomBar.this.startFadeInAnimation();
            } else {
                BaseTransientBottomBar.this.startSlideInAnimation();
            }
        }
    }

    public class p extends AnimatorListenerAdapter {
        public p() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            BaseTransientBottomBar.this.E();
        }
    }

    public static class q implements View.OnAttachStateChangeListener, ViewTreeObserver.OnGlobalLayoutListener {

        @kya
        public final WeakReference<BaseTransientBottomBar> a;

        @kya
        public final WeakReference<View> b;

        private q(@kya BaseTransientBottomBar baseTransientBottomBar, @kya View view) {
            this.a = new WeakReference<>(baseTransientBottomBar);
            this.b = new WeakReference<>(view);
        }

        public static q a(@kya BaseTransientBottomBar baseTransientBottomBar, @kya View view) {
            q qVar = new q(baseTransientBottomBar, view);
            if (vfh.isAttachedToWindow(view)) {
                jjh.addOnGlobalLayoutListener(view, qVar);
            }
            view.addOnAttachStateChangeListener(qVar);
            return qVar;
        }

        private boolean unanchorIfNoTransientBottomBar() {
            if (this.a.get() != null) {
                return false;
            }
            c();
            return true;
        }

        @l1b
        public View b() {
            return this.b.get();
        }

        public void c() {
            if (this.b.get() != null) {
                this.b.get().removeOnAttachStateChangeListener(this);
                jjh.removeOnGlobalLayoutListener(this.b.get(), this);
            }
            this.b.clear();
            this.a.clear();
        }

        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
        public void onGlobalLayout() {
            if (unanchorIfNoTransientBottomBar() || !this.a.get().n) {
                return;
            }
            this.a.get().recalculateAndUpdateMargins();
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewAttachedToWindow(View view) {
            if (unanchorIfNoTransientBottomBar()) {
                return;
            }
            jjh.addOnGlobalLayoutListener(view, this);
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewDetachedFromWindow(View view) {
            if (unanchorIfNoTransientBottomBar()) {
                return;
            }
            jjh.removeOnGlobalLayoutListener(view, this);
        }
    }

    @fpd({fpd.a.LIBRARY_GROUP})
    @Retention(RetentionPolicy.SOURCE)
    public @interface r {
    }

    public static abstract class s<B> {
        public static final int a = 0;
        public static final int b = 1;
        public static final int c = 2;
        public static final int d = 3;
        public static final int e = 4;

        @fpd({fpd.a.LIBRARY_GROUP})
        @Retention(RetentionPolicy.SOURCE)
        public @interface a {
        }

        public void onDismissed(B b2, int i) {
        }

        public void onShown(B b2) {
        }
    }

    @fpd({fpd.a.LIBRARY_GROUP})
    public static class t {
        public com.google.android.material.snackbar.a.b a;

        public t(@kya SwipeDismissBehavior<?> swipeDismissBehavior) {
            swipeDismissBehavior.setStartAlphaSwipeDistance(0.1f);
            swipeDismissBehavior.setEndAlphaSwipeDistance(0.6f);
            swipeDismissBehavior.setSwipeDirection(0);
        }

        public boolean canSwipeDismissView(View view) {
            return view instanceof SnackbarBaseLayout;
        }

        public void onInterceptTouchEvent(@kya CoordinatorLayout coordinatorLayout, @kya View view, @kya MotionEvent motionEvent) {
            int actionMasked = motionEvent.getActionMasked();
            if (actionMasked == 0) {
                if (coordinatorLayout.isPointInChildBounds(view, (int) motionEvent.getX(), (int) motionEvent.getY())) {
                    com.google.android.material.snackbar.a.a().pauseTimeout(this.a);
                }
            } else if (actionMasked == 1 || actionMasked == 3) {
                com.google.android.material.snackbar.a.a().restoreTimeoutIfPaused(this.a);
            }
        }

        public void setBaseTransientBottomBar(@kya BaseTransientBottomBar<?> baseTransientBottomBar) {
            this.a = baseTransientBottomBar.z;
        }
    }

    @Deprecated
    public interface u extends zw2 {
    }

    @fpd({fpd.a.LIBRARY_GROUP})
    @nu7(from = -2)
    @Retention(RetentionPolicy.SOURCE)
    public @interface v {
    }

    public BaseTransientBottomBar(@kya ViewGroup viewGroup, @kya View view, @kya zw2 zw2Var) {
        this(viewGroup.getContext(), viewGroup, view, zw2Var);
    }

    private void animateViewOut(int i2) {
        if (this.i.getAnimationMode() == 1) {
            startFadeOutAnimation(i2);
        } else {
            startSlideOutAnimation(i2);
        }
    }

    private int calculateBottomMarginForAnchorView() {
        if (getAnchorView() == null) {
            return 0;
        }
        int[] iArr = new int[2];
        getAnchorView().getLocationOnScreen(iArr);
        int i2 = iArr[1];
        int[] iArr2 = new int[2];
        this.g.getLocationOnScreen(iArr2);
        return (iArr2[1] + this.g.getHeight()) - i2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    @kya
    public static GradientDrawable createGradientDrawableBackground(@m92 int i2, @kya Resources resources) {
        float dimension = resources.getDimension(R.dimen.mtrl_snackbar_background_corner_radius);
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setShape(0);
        gradientDrawable.setCornerRadius(dimension);
        gradientDrawable.setColor(i2);
        return gradientDrawable;
    }

    /* JADX INFO: Access modifiers changed from: private */
    @kya
    public static rp9 createMaterialShapeDrawableBackground(@m92 int i2, @kya mpe mpeVar) {
        rp9 rp9Var = new rp9(mpeVar);
        rp9Var.setFillColor(ColorStateList.valueOf(i2));
        return rp9Var;
    }

    private ValueAnimator getAlphaAnimator(float... fArr) {
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(fArr);
        valueAnimatorOfFloat.setInterpolator(this.d);
        valueAnimatorOfFloat.addUpdateListener(new b());
        return valueAnimatorOfFloat;
    }

    private ValueAnimator getScaleAnimator(float... fArr) {
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(fArr);
        valueAnimatorOfFloat.setInterpolator(this.f);
        valueAnimatorOfFloat.addUpdateListener(new c());
        return valueAnimatorOfFloat;
    }

    private int getTranslationYBottom() {
        int height = this.i.getHeight();
        ViewGroup.LayoutParams layoutParams = this.i.getLayoutParams();
        return layoutParams instanceof ViewGroup.MarginLayoutParams ? height + ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin : height;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int getViewAbsoluteBottom() {
        int[] iArr = new int[2];
        this.i.getLocationOnScreen(iArr);
        return iArr[1] + this.i.getHeight();
    }

    private boolean isSwipeDismissable() {
        ViewGroup.LayoutParams layoutParams = this.i.getLayoutParams();
        return (layoutParams instanceof CoordinatorLayout.g) && (((CoordinatorLayout.g) layoutParams).getBehavior() instanceof SwipeDismissBehavior);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void recalculateAndUpdateMargins() {
        this.s = calculateBottomMarginForAnchorView();
        updateMargins();
    }

    private void setUpBehavior(CoordinatorLayout.g gVar) {
        SwipeDismissBehavior<? extends View> swipeDismissBehaviorW = this.x;
        if (swipeDismissBehaviorW == null) {
            swipeDismissBehaviorW = w();
        }
        if (swipeDismissBehaviorW instanceof Behavior) {
            ((Behavior) swipeDismissBehaviorW).setBaseTransientBottomBar(this);
        }
        swipeDismissBehaviorW.setListener(new n());
        gVar.setBehavior(swipeDismissBehaviorW);
        if (getAnchorView() == null) {
            gVar.g = 80;
        }
    }

    private boolean shouldUpdateGestureInset() {
        return this.t > 0 && !this.l && isSwipeDismissable();
    }

    private void showViewImpl() {
        if (F()) {
            u();
            return;
        }
        if (this.i.getParent() != null) {
            this.i.setVisibility(0);
        }
        E();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void startFadeInAnimation() {
        ValueAnimator alphaAnimator = getAlphaAnimator(0.0f, 1.0f);
        ValueAnimator scaleAnimator = getScaleAnimator(0.8f, 1.0f);
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.playTogether(alphaAnimator, scaleAnimator);
        animatorSet.setDuration(this.a);
        animatorSet.addListener(new p());
        animatorSet.start();
    }

    private void startFadeOutAnimation(int i2) {
        ValueAnimator alphaAnimator = getAlphaAnimator(1.0f, 0.0f);
        alphaAnimator.setDuration(this.b);
        alphaAnimator.addListener(new a(i2));
        alphaAnimator.start();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void startSlideInAnimation() {
        int translationYBottom = getTranslationYBottom();
        if (Q) {
            vfh.offsetTopAndBottom(this.i, translationYBottom);
        } else {
            this.i.setTranslationY(translationYBottom);
        }
        ValueAnimator valueAnimator = new ValueAnimator();
        valueAnimator.setIntValues(translationYBottom, 0);
        valueAnimator.setInterpolator(this.e);
        valueAnimator.setDuration(this.c);
        valueAnimator.addListener(new d());
        valueAnimator.addUpdateListener(new e(translationYBottom));
        valueAnimator.start();
    }

    private void startSlideOutAnimation(int i2) {
        ValueAnimator valueAnimator = new ValueAnimator();
        valueAnimator.setIntValues(0, getTranslationYBottom());
        valueAnimator.setInterpolator(this.e);
        valueAnimator.setDuration(this.c);
        valueAnimator.addListener(new f(i2));
        valueAnimator.addUpdateListener(new g());
        valueAnimator.start();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void updateMargins() {
        ViewGroup.LayoutParams layoutParams = this.i.getLayoutParams();
        if (!(layoutParams instanceof ViewGroup.MarginLayoutParams)) {
            Log.w(S, "Unable to update margins because layout params are not MarginLayoutParams");
            return;
        }
        if (this.i.H == null) {
            Log.w(S, "Unable to update margins because original view margins are not set");
            return;
        }
        if (this.i.getParent() == null) {
            return;
        }
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
        int i2 = this.i.H.bottom + (getAnchorView() != null ? this.s : this.p);
        int i3 = this.i.H.left + this.q;
        int i4 = this.i.H.right + this.r;
        int i5 = this.i.H.top;
        boolean z = (marginLayoutParams.bottomMargin == i2 && marginLayoutParams.leftMargin == i3 && marginLayoutParams.rightMargin == i4 && marginLayoutParams.topMargin == i5) ? false : true;
        if (z) {
            marginLayoutParams.bottomMargin = i2;
            marginLayoutParams.leftMargin = i3;
            marginLayoutParams.rightMargin = i4;
            marginLayoutParams.topMargin = i5;
            this.i.requestLayout();
        }
        if ((z || this.u != this.t) && Build.VERSION.SDK_INT >= 29 && shouldUpdateGestureInset()) {
            this.i.removeCallbacks(this.o);
            this.i.post(this.o);
        }
    }

    public void A() {
        WindowInsets rootWindowInsets;
        if (Build.VERSION.SDK_INT < 29 || (rootWindowInsets = this.i.getRootWindowInsets()) == null) {
            return;
        }
        this.t = rootWindowInsets.getMandatorySystemGestureInsets().bottom;
        updateMargins();
    }

    public void B() {
        if (isShownOrQueued()) {
            N.post(new m());
        }
    }

    public void C() {
        if (this.v) {
            showViewImpl();
            this.v = false;
        }
    }

    public void D(int i2) {
        com.google.android.material.snackbar.a.a().onDismissed(this.z);
        List<s<B>> list = this.w;
        if (list != null) {
            for (int size = list.size() - 1; size >= 0; size--) {
                this.w.get(size).onDismissed(this, i2);
            }
        }
        ViewParent parent = this.i.getParent();
        if (parent instanceof ViewGroup) {
            ((ViewGroup) parent).removeView(this.i);
        }
    }

    public void E() {
        com.google.android.material.snackbar.a.a().onShown(this.z);
        List<s<B>> list = this.w;
        if (list != null) {
            for (int size = list.size() - 1; size >= 0; size--) {
                this.w.get(size).onShown(this);
            }
        }
    }

    public boolean F() {
        AccessibilityManager accessibilityManager = this.y;
        if (accessibilityManager == null) {
            return true;
        }
        List<AccessibilityServiceInfo> enabledAccessibilityServiceList = accessibilityManager.getEnabledAccessibilityServiceList(1);
        return enabledAccessibilityServiceList != null && enabledAccessibilityServiceList.isEmpty();
    }

    public final void G() {
        if (this.i.getParent() == null) {
            ViewGroup.LayoutParams layoutParams = this.i.getLayoutParams();
            if (layoutParams instanceof CoordinatorLayout.g) {
                setUpBehavior((CoordinatorLayout.g) layoutParams);
            }
            this.i.c(this.g);
            recalculateAndUpdateMargins();
            this.i.setVisibility(4);
        }
        if (vfh.isLaidOut(this.i)) {
            showViewImpl();
        } else {
            this.v = true;
        }
    }

    @kya
    public B addCallback(@l1b s<B> sVar) {
        if (sVar == null) {
            return this;
        }
        if (this.w == null) {
            this.w = new ArrayList();
        }
        this.w.add(sVar);
        return this;
    }

    public void dismiss() {
        v(3);
    }

    @l1b
    public View getAnchorView() {
        q qVar = this.m;
        if (qVar == null) {
            return null;
        }
        return qVar.b();
    }

    public int getAnimationMode() {
        return this.i.getAnimationMode();
    }

    public Behavior getBehavior() {
        return this.x;
    }

    @kya
    public Context getContext() {
        return this.h;
    }

    public int getDuration() {
        return this.k;
    }

    @kya
    public View getView() {
        return this.i;
    }

    public boolean isAnchorViewLayoutListenerEnabled() {
        return this.n;
    }

    public boolean isGestureInsetBottomIgnored() {
        return this.l;
    }

    public boolean isShown() {
        return com.google.android.material.snackbar.a.a().isCurrent(this.z);
    }

    public boolean isShownOrQueued() {
        return com.google.android.material.snackbar.a.a().isCurrentOrNext(this.z);
    }

    @kya
    public B removeCallback(@l1b s<B> sVar) {
        List<s<B>> list;
        if (sVar == null || (list = this.w) == null) {
            return this;
        }
        list.remove(sVar);
        return this;
    }

    @kya
    public B setAnchorView(@l1b View view) {
        q qVar = this.m;
        if (qVar != null) {
            qVar.c();
        }
        this.m = view == null ? null : q.a(this, view);
        return this;
    }

    public void setAnchorViewLayoutListenerEnabled(boolean z) {
        this.n = z;
    }

    @kya
    public B setAnimationMode(int i2) {
        this.i.setAnimationMode(i2);
        return this;
    }

    @kya
    public B setBehavior(Behavior behavior) {
        this.x = behavior;
        return this;
    }

    @kya
    public B setDuration(int i2) {
        this.k = i2;
        return this;
    }

    @kya
    public B setGestureInsetBottomIgnored(boolean z) {
        this.l = z;
        return this;
    }

    public void show() {
        com.google.android.material.snackbar.a.a().show(getDuration(), this.z);
    }

    public void u() {
        this.i.post(new o());
    }

    public void v(int i2) {
        com.google.android.material.snackbar.a.a().dismiss(this.z, i2);
    }

    @kya
    public SwipeDismissBehavior<? extends View> w() {
        return new Behavior();
    }

    @zj8
    public int x() {
        return y() ? R.layout.mtrl_layout_snackbar : R.layout.design_layout_snackbar;
    }

    public boolean y() {
        TypedArray typedArrayObtainStyledAttributes = this.h.obtainStyledAttributes(R);
        int resourceId = typedArrayObtainStyledAttributes.getResourceId(0, -1);
        typedArrayObtainStyledAttributes.recycle();
        return resourceId != -1;
    }

    public final void z(int i2) {
        if (F() && this.i.getVisibility() == 0) {
            animateViewOut(i2);
        } else {
            D(i2);
        }
    }

    public BaseTransientBottomBar(@kya Context context, @kya ViewGroup viewGroup, @kya View view, @kya zw2 zw2Var) {
        this.n = false;
        this.o = new i();
        this.z = new l();
        if (viewGroup == null) {
            throw new IllegalArgumentException("Transient bottom bar must have non-null parent");
        }
        if (view == null) {
            throw new IllegalArgumentException("Transient bottom bar must have non-null content");
        }
        if (zw2Var == null) {
            throw new IllegalArgumentException("Transient bottom bar must have non-null callback");
        }
        this.g = viewGroup;
        this.j = zw2Var;
        this.h = context;
        t7g.checkAppCompatTheme(context);
        SnackbarBaseLayout snackbarBaseLayout = (SnackbarBaseLayout) LayoutInflater.from(context).inflate(x(), viewGroup, false);
        this.i = snackbarBaseLayout;
        snackbarBaseLayout.setBaseTransientBottomBar(this);
        if (view instanceof SnackbarContentLayout) {
            SnackbarContentLayout snackbarContentLayout = (SnackbarContentLayout) view;
            snackbarContentLayout.a(snackbarBaseLayout.getActionTextColorAlpha());
            snackbarContentLayout.setMaxInlineActionWidth(snackbarBaseLayout.getMaxInlineActionWidth());
        }
        snackbarBaseLayout.addView(view);
        vfh.setAccessibilityLiveRegion(snackbarBaseLayout, 1);
        vfh.setImportantForAccessibility(snackbarBaseLayout, 1);
        vfh.setFitsSystemWindows(snackbarBaseLayout, true);
        vfh.setOnApplyWindowInsetsListener(snackbarBaseLayout, new j());
        vfh.setAccessibilityDelegate(snackbarBaseLayout, new k());
        this.y = (AccessibilityManager) context.getSystemService("accessibility");
        this.c = wja.resolveThemeDuration(context, R.attr.motionDurationLong2, 250);
        this.a = wja.resolveThemeDuration(context, R.attr.motionDurationLong2, 150);
        this.b = wja.resolveThemeDuration(context, R.attr.motionDurationMedium1, 75);
        this.d = wja.resolveThemeInterpolator(context, R.attr.motionEasingEmphasizedInterpolator, K);
        this.f = wja.resolveThemeInterpolator(context, R.attr.motionEasingEmphasizedInterpolator, L);
        this.e = wja.resolveThemeInterpolator(context, R.attr.motionEasingEmphasizedInterpolator, H);
    }

    @kya
    public B setAnchorView(@me7 int i2) {
        View viewFindViewById = this.g.findViewById(i2);
        if (viewFindViewById != null) {
            return (B) setAnchorView(viewFindViewById);
        }
        throw new IllegalArgumentException("Unable to find anchor view with id: " + i2);
    }
}
