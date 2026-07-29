package com.google.android.material.progressindicator;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.os.SystemClock;
import android.util.AttributeSet;
import android.view.View;
import android.widget.ProgressBar;
import com.google.android.material.R;
import defpackage.dn7;
import defpackage.ej9;
import defpackage.fpd;
import defpackage.ij4;
import defpackage.kya;
import defpackage.l1b;
import defpackage.lr0;
import defpackage.m92;
import defpackage.mkh;
import defpackage.nj4;
import defpackage.qb0;
import defpackage.qnf;
import defpackage.sw;
import defpackage.t7g;
import defpackage.v1d;
import defpackage.vfh;
import defpackage.wp9;
import defpackage.z04;
import defpackage.zy;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.Arrays;

/* JADX INFO: loaded from: classes4.dex */
public abstract class BaseProgressIndicator<S extends lr0> extends ProgressBar {
    public static final int g1 = 0;
    public static final int h1 = 1;
    public static final int i1 = 2;
    public static final int j1 = 0;
    public static final int k1 = 1;
    public static final int l1 = 2;
    public static final int m1 = R.style.Widget_MaterialComponents_ProgressIndicator;
    public static final float n1 = 0.2f;
    public static final int o1 = 255;
    public static final int p1 = 1000;
    public zy C;
    public boolean F;
    public int H;
    public final Runnable L;
    public final Runnable M;
    public final sw.a N;
    public final sw.a Q;
    public S a;
    public int b;
    public boolean c;
    public boolean d;
    public final int e;
    public final int f;
    public long m;

    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            BaseProgressIndicator.this.internalShow();
        }
    }

    public class b implements Runnable {
        public b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            BaseProgressIndicator.this.internalHide();
            BaseProgressIndicator.this.m = -1L;
        }
    }

    public class c extends sw.a {
        public c() {
        }

        @Override // sw.a
        public void onAnimationEnd(Drawable drawable) {
            BaseProgressIndicator.this.setIndeterminate(false);
            BaseProgressIndicator baseProgressIndicator = BaseProgressIndicator.this;
            baseProgressIndicator.setProgressCompat(baseProgressIndicator.b, BaseProgressIndicator.this.c);
        }
    }

    public class d extends sw.a {
        public d() {
        }

        @Override // sw.a
        public void onAnimationEnd(Drawable drawable) {
            super.onAnimationEnd(drawable);
            if (BaseProgressIndicator.this.F) {
                return;
            }
            BaseProgressIndicator baseProgressIndicator = BaseProgressIndicator.this;
            baseProgressIndicator.setVisibility(baseProgressIndicator.H);
        }
    }

    @fpd({fpd.a.LIBRARY_GROUP})
    @Retention(RetentionPolicy.SOURCE)
    public @interface e {
    }

    @fpd({fpd.a.LIBRARY_GROUP})
    @Retention(RetentionPolicy.SOURCE)
    public @interface f {
    }

    public BaseProgressIndicator(@kya Context context, @l1b AttributeSet attributeSet, @qb0 int i, @qnf int i2) {
        super(wp9.wrap(context, attributeSet, i, m1), attributeSet, i);
        this.m = -1L;
        this.F = false;
        this.H = 4;
        this.L = new a();
        this.M = new b();
        this.N = new c();
        this.Q = new d();
        Context context2 = getContext();
        this.a = (S) i(context2, attributeSet);
        TypedArray typedArrayObtainStyledAttributes = t7g.obtainStyledAttributes(context2, attributeSet, R.styleable.BaseProgressIndicator, i, i2, new int[0]);
        this.e = typedArrayObtainStyledAttributes.getInt(R.styleable.BaseProgressIndicator_showDelay, -1);
        this.f = Math.min(typedArrayObtainStyledAttributes.getInt(R.styleable.BaseProgressIndicator_minHideDelay, -1), 1000);
        typedArrayObtainStyledAttributes.recycle();
        this.C = new zy();
        this.d = true;
    }

    @l1b
    private nj4<S> getCurrentDrawingDelegate() {
        if (isIndeterminate()) {
            if (getIndeterminateDrawable() == null) {
                return null;
            }
            return getIndeterminateDrawable().l();
        }
        if (getProgressDrawable() == null) {
            return null;
        }
        return getProgressDrawable().m();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void internalHide() {
        ((ij4) getCurrentDrawable()).setVisible(false, false, true);
        if (isNoLongerNeedToBeVisible()) {
            setVisibility(4);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void internalShow() {
        if (this.f > 0) {
            this.m = SystemClock.uptimeMillis();
        }
        setVisibility(0);
    }

    private boolean isNoLongerNeedToBeVisible() {
        return (getProgressDrawable() == null || !getProgressDrawable().isVisible()) && (getIndeterminateDrawable() == null || !getIndeterminateDrawable().isVisible());
    }

    private void registerAnimationCallbacks() {
        if (getProgressDrawable() != null && getIndeterminateDrawable() != null) {
            getIndeterminateDrawable().k().registerAnimatorsCompleteCallback(this.N);
        }
        if (getProgressDrawable() != null) {
            getProgressDrawable().registerAnimationCallback(this.Q);
        }
        if (getIndeterminateDrawable() != null) {
            getIndeterminateDrawable().registerAnimationCallback(this.Q);
        }
    }

    private void unregisterAnimationCallbacks() {
        if (getIndeterminateDrawable() != null) {
            getIndeterminateDrawable().unregisterAnimationCallback(this.Q);
            getIndeterminateDrawable().k().unregisterAnimatorsCompleteCallback();
        }
        if (getProgressDrawable() != null) {
            getProgressDrawable().unregisterAnimationCallback(this.Q);
        }
    }

    @Override // android.widget.ProgressBar
    @l1b
    public Drawable getCurrentDrawable() {
        return isIndeterminate() ? getIndeterminateDrawable() : getProgressDrawable();
    }

    public int getHideAnimationBehavior() {
        return this.a.f;
    }

    @kya
    public int[] getIndicatorColor() {
        return this.a.c;
    }

    public int getShowAnimationBehavior() {
        return this.a.e;
    }

    @m92
    public int getTrackColor() {
        return this.a.d;
    }

    @v1d
    public int getTrackCornerRadius() {
        return this.a.b;
    }

    @v1d
    public int getTrackThickness() {
        return this.a.a;
    }

    public void h(boolean z) {
        if (this.d) {
            ((ij4) getCurrentDrawable()).setVisible(k(), false, z);
        }
    }

    public void hide() {
        if (getVisibility() != 0) {
            removeCallbacks(this.L);
            return;
        }
        removeCallbacks(this.M);
        long jUptimeMillis = SystemClock.uptimeMillis() - this.m;
        int i = this.f;
        if (jUptimeMillis >= i) {
            this.M.run();
        } else {
            postDelayed(this.M, ((long) i) - jUptimeMillis);
        }
    }

    public abstract S i(@kya Context context, @kya AttributeSet attributeSet);

    @Override // android.view.View
    public void invalidate() {
        super.invalidate();
        if (getCurrentDrawable() != null) {
            getCurrentDrawable().invalidateSelf();
        }
    }

    public boolean j() {
        View view = this;
        while (view.getVisibility() == 0) {
            Object parent = view.getParent();
            if (parent == null) {
                return getWindowVisibility() == 0;
            }
            if (!(parent instanceof View)) {
                return true;
            }
            view = (View) parent;
        }
        return false;
    }

    public boolean k() {
        return vfh.isAttachedToWindow(this) && getWindowVisibility() == 0 && j();
    }

    @Override // android.widget.ProgressBar, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        registerAnimationCallbacks();
        if (k()) {
            internalShow();
        }
    }

    @Override // android.widget.ProgressBar, android.view.View
    public void onDetachedFromWindow() {
        removeCallbacks(this.M);
        removeCallbacks(this.L);
        ((ij4) getCurrentDrawable()).hideNow();
        unregisterAnimationCallbacks();
        super.onDetachedFromWindow();
    }

    @Override // android.widget.ProgressBar, android.view.View
    public synchronized void onDraw(@kya Canvas canvas) {
        try {
            int iSave = canvas.save();
            if (getPaddingLeft() != 0 || getPaddingTop() != 0) {
                canvas.translate(getPaddingLeft(), getPaddingTop());
            }
            if (getPaddingRight() != 0 || getPaddingBottom() != 0) {
                canvas.clipRect(0, 0, getWidth() - (getPaddingLeft() + getPaddingRight()), getHeight() - (getPaddingTop() + getPaddingBottom()));
            }
            getCurrentDrawable().draw(canvas);
            canvas.restoreToCount(iSave);
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // android.widget.ProgressBar, android.view.View
    public synchronized void onMeasure(int i, int i2) {
        try {
            nj4<S> currentDrawingDelegate = getCurrentDrawingDelegate();
            if (currentDrawingDelegate == null) {
                return;
            }
            setMeasuredDimension(currentDrawingDelegate.getPreferredWidth() < 0 ? View.getDefaultSize(getSuggestedMinimumWidth(), i) : currentDrawingDelegate.getPreferredWidth() + getPaddingLeft() + getPaddingRight(), currentDrawingDelegate.getPreferredHeight() < 0 ? View.getDefaultSize(getSuggestedMinimumHeight(), i2) : currentDrawingDelegate.getPreferredHeight() + getPaddingTop() + getPaddingBottom());
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // android.view.View
    public void onVisibilityChanged(@kya View view, int i) {
        super.onVisibilityChanged(view, i);
        h(i == 0);
    }

    @Override // android.view.View
    public void onWindowVisibilityChanged(int i) {
        super.onWindowVisibilityChanged(i);
        h(false);
    }

    @fpd({fpd.a.LIBRARY_GROUP})
    @mkh
    public void setAnimatorDurationScaleProvider(@kya zy zyVar) {
        this.C = zyVar;
        if (getProgressDrawable() != null) {
            getProgressDrawable().c = zyVar;
        }
        if (getIndeterminateDrawable() != null) {
            getIndeterminateDrawable().c = zyVar;
        }
    }

    public void setHideAnimationBehavior(int i) {
        this.a.f = i;
        invalidate();
    }

    @Override // android.widget.ProgressBar
    public synchronized void setIndeterminate(boolean z) {
        try {
            if (z == isIndeterminate()) {
                return;
            }
            ij4 ij4Var = (ij4) getCurrentDrawable();
            if (ij4Var != null) {
                ij4Var.hideNow();
            }
            super.setIndeterminate(z);
            ij4 ij4Var2 = (ij4) getCurrentDrawable();
            if (ij4Var2 != null) {
                ij4Var2.setVisible(k(), false, false);
            }
            if ((ij4Var2 instanceof dn7) && k()) {
                ((dn7) ij4Var2).k().startAnimator();
            }
            this.F = false;
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // android.widget.ProgressBar
    public void setIndeterminateDrawable(@l1b Drawable drawable) {
        if (drawable == null) {
            super.setIndeterminateDrawable(null);
        } else {
            if (!(drawable instanceof dn7)) {
                throw new IllegalArgumentException("Cannot set framework drawable as indeterminate drawable.");
            }
            ((ij4) drawable).hideNow();
            super.setIndeterminateDrawable(drawable);
        }
    }

    public void setIndicatorColor(@m92 int... iArr) {
        if (iArr.length == 0) {
            iArr = new int[]{ej9.getColor(getContext(), R.attr.colorPrimary, -1)};
        }
        if (Arrays.equals(getIndicatorColor(), iArr)) {
            return;
        }
        this.a.c = iArr;
        getIndeterminateDrawable().k().invalidateSpecValues();
        invalidate();
    }

    @Override // android.widget.ProgressBar
    public synchronized void setProgress(int i) {
        if (isIndeterminate()) {
            return;
        }
        setProgressCompat(i, false);
    }

    public void setProgressCompat(int i, boolean z) {
        if (!isIndeterminate()) {
            super.setProgress(i);
            if (getProgressDrawable() == null || z) {
                return;
            }
            getProgressDrawable().jumpToCurrentState();
            return;
        }
        if (getProgressDrawable() != null) {
            this.b = i;
            this.c = z;
            this.F = true;
            if (!getIndeterminateDrawable().isVisible() || this.C.getSystemAnimatorDurationScale(getContext().getContentResolver()) == 0.0f) {
                this.N.onAnimationEnd(getIndeterminateDrawable());
            } else {
                getIndeterminateDrawable().k().requestCancelAnimatorAfterCurrentCycle();
            }
        }
    }

    @Override // android.widget.ProgressBar
    public void setProgressDrawable(@l1b Drawable drawable) {
        if (drawable == null) {
            super.setProgressDrawable(null);
        } else {
            if (!(drawable instanceof z04)) {
                throw new IllegalArgumentException("Cannot set framework drawable as progress drawable.");
            }
            z04 z04Var = (z04) drawable;
            z04Var.hideNow();
            super.setProgressDrawable(z04Var);
            z04Var.o(getProgress() / getMax());
        }
    }

    public void setShowAnimationBehavior(int i) {
        this.a.e = i;
        invalidate();
    }

    public void setTrackColor(@m92 int i) {
        S s = this.a;
        if (s.d != i) {
            s.d = i;
            invalidate();
        }
    }

    public void setTrackCornerRadius(@v1d int i) {
        S s = this.a;
        if (s.b != i) {
            s.b = Math.min(i, s.a / 2);
        }
    }

    public void setTrackThickness(@v1d int i) {
        S s = this.a;
        if (s.a != i) {
            s.a = i;
            requestLayout();
        }
    }

    public void setVisibilityAfterHide(int i) {
        if (i != 0 && i != 4 && i != 8) {
            throw new IllegalArgumentException("The component's visibility must be one of VISIBLE, INVISIBLE, and GONE defined in View.");
        }
        this.H = i;
    }

    public void show() {
        if (this.e <= 0) {
            this.L.run();
        } else {
            removeCallbacks(this.L);
            postDelayed(this.L, this.e);
        }
    }

    @Override // android.widget.ProgressBar
    @l1b
    public dn7<S> getIndeterminateDrawable() {
        return (dn7) super.getIndeterminateDrawable();
    }

    @Override // android.widget.ProgressBar
    @l1b
    public z04<S> getProgressDrawable() {
        return (z04) super.getProgressDrawable();
    }
}
