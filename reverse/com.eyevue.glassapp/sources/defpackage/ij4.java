package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.util.Property;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public abstract class ij4 extends Drawable implements sw {
    public static final boolean X = false;
    public static final int Y = 500;
    public static final Property<ij4, Float> Z = new c(Float.class, "growFraction");
    public float C;
    public List<sw.a> F;
    public sw.a H;
    public boolean L;
    public float M;
    public int Q;
    public final Context a;
    public final lr0 b;
    public ValueAnimator d;
    public ValueAnimator e;
    public boolean f;
    public boolean m;
    public final Paint N = new Paint();
    public zy c = new zy();

    public class a extends AnimatorListenerAdapter {
        public a() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            super.onAnimationStart(animator);
            ij4.this.dispatchAnimationStart();
        }
    }

    public class b extends AnimatorListenerAdapter {
        public b() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            super.onAnimationEnd(animator);
            ij4.super.setVisible(false, false);
            ij4.this.dispatchAnimationEnd();
        }
    }

    public class c extends Property<ij4, Float> {
        public c(Class cls, String str) {
            super(cls, str);
        }

        @Override // android.util.Property
        public Float get(ij4 ij4Var) {
            return Float.valueOf(ij4Var.d());
        }

        @Override // android.util.Property
        public void set(ij4 ij4Var, Float f) {
            ij4Var.f(f.floatValue());
        }
    }

    public ij4(@kya Context context, @kya lr0 lr0Var) {
        this.a = context;
        this.b = lr0Var;
        setAlpha(255);
    }

    private void cancelAnimatorsWithoutCallbacks(@kya ValueAnimator... valueAnimatorArr) {
        boolean z = this.L;
        this.L = true;
        for (ValueAnimator valueAnimator : valueAnimatorArr) {
            valueAnimator.cancel();
        }
        this.L = z;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void dispatchAnimationEnd() {
        sw.a aVar = this.H;
        if (aVar != null) {
            aVar.onAnimationEnd(this);
        }
        List<sw.a> list = this.F;
        if (list == null || this.L) {
            return;
        }
        Iterator<sw.a> it = list.iterator();
        while (it.hasNext()) {
            it.next().onAnimationEnd(this);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void dispatchAnimationStart() {
        sw.a aVar = this.H;
        if (aVar != null) {
            aVar.onAnimationStart(this);
        }
        List<sw.a> list = this.F;
        if (list == null || this.L) {
            return;
        }
        Iterator<sw.a> it = list.iterator();
        while (it.hasNext()) {
            it.next().onAnimationStart(this);
        }
    }

    private void endAnimatorsWithoutCallbacks(@kya ValueAnimator... valueAnimatorArr) {
        boolean z = this.L;
        this.L = true;
        for (ValueAnimator valueAnimator : valueAnimatorArr) {
            valueAnimator.end();
        }
        this.L = z;
    }

    private void maybeInitializeAnimators() {
        if (this.d == null) {
            ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this, Z, 0.0f, 1.0f);
            this.d = objectAnimatorOfFloat;
            objectAnimatorOfFloat.setDuration(500L);
            this.d.setInterpolator(qy.b);
            setShowAnimator(this.d);
        }
        if (this.e == null) {
            ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(this, Z, 1.0f, 0.0f);
            this.e = objectAnimatorOfFloat2;
            objectAnimatorOfFloat2.setDuration(500L);
            this.e.setInterpolator(qy.b);
            setHideAnimator(this.e);
        }
    }

    private void setHideAnimator(@kya ValueAnimator valueAnimator) {
        ValueAnimator valueAnimator2 = this.e;
        if (valueAnimator2 != null && valueAnimator2.isRunning()) {
            throw new IllegalArgumentException("Cannot set hideAnimator while the current hideAnimator is running.");
        }
        this.e = valueAnimator;
        valueAnimator.addListener(new b());
    }

    private void setShowAnimator(@kya ValueAnimator valueAnimator) {
        ValueAnimator valueAnimator2 = this.d;
        if (valueAnimator2 != null && valueAnimator2.isRunning()) {
            throw new IllegalArgumentException("Cannot set showAnimator while the current showAnimator is running.");
        }
        this.d = valueAnimator;
        valueAnimator.addListener(new a());
    }

    public void clearAnimationCallbacks() {
        this.F.clear();
        this.F = null;
    }

    public float d() {
        if (this.b.isShowAnimationEnabled() || this.b.isHideAnimationEnabled()) {
            return (this.m || this.f) ? this.C : this.M;
        }
        return 1.0f;
    }

    @kya
    public ValueAnimator e() {
        return this.e;
    }

    public void f(@it5(from = 0.0d, to = 1.0d) float f) {
        if (this.M != f) {
            this.M = f;
            invalidateSelf();
        }
    }

    public void g(@kya sw.a aVar) {
        this.H = aVar;
    }

    @Override // android.graphics.drawable.Drawable
    public int getAlpha() {
        return this.Q;
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return -3;
    }

    @mkh
    public void h(boolean z, @it5(from = 0.0d, to = 1.0d) float f) {
        this.m = z;
        this.C = f;
    }

    public boolean hideNow() {
        return setVisible(false, false, false);
    }

    @mkh
    public void i(boolean z, @it5(from = 0.0d, to = 1.0d) float f) {
        this.f = z;
        this.C = f;
    }

    public boolean isHiding() {
        ValueAnimator valueAnimator = this.e;
        return (valueAnimator != null && valueAnimator.isRunning()) || this.m;
    }

    public boolean isRunning() {
        return isShowing() || isHiding();
    }

    public boolean isShowing() {
        ValueAnimator valueAnimator = this.d;
        return (valueAnimator != null && valueAnimator.isRunning()) || this.f;
    }

    public boolean j(boolean z, boolean z2, boolean z3) {
        maybeInitializeAnimators();
        if (!isVisible() && !z) {
            return false;
        }
        ValueAnimator valueAnimator = z ? this.d : this.e;
        ValueAnimator valueAnimator2 = z ? this.e : this.d;
        if (!z3) {
            if (valueAnimator2.isRunning()) {
                cancelAnimatorsWithoutCallbacks(valueAnimator2);
            }
            if (valueAnimator.isRunning()) {
                valueAnimator.end();
            } else {
                endAnimatorsWithoutCallbacks(valueAnimator);
            }
            return super.setVisible(z, false);
        }
        if (z3 && valueAnimator.isRunning()) {
            return false;
        }
        boolean z4 = !z || super.setVisible(z, false);
        if (!(z ? this.b.isShowAnimationEnabled() : this.b.isHideAnimationEnabled())) {
            endAnimatorsWithoutCallbacks(valueAnimator);
            return z4;
        }
        if (z2 || !valueAnimator.isPaused()) {
            valueAnimator.start();
        } else {
            valueAnimator.resume();
        }
        return z4;
    }

    public void registerAnimationCallback(@kya sw.a aVar) {
        if (this.F == null) {
            this.F = new ArrayList();
        }
        if (this.F.contains(aVar)) {
            return;
        }
        this.F.add(aVar);
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i) {
        this.Q = i;
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(@l1b ColorFilter colorFilter) {
        this.N.setColorFilter(colorFilter);
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public boolean setVisible(boolean z, boolean z2) {
        return setVisible(z, z2, true);
    }

    public void start() {
        j(true, true, false);
    }

    public void stop() {
        j(false, true, false);
    }

    public boolean unregisterAnimationCallback(@kya sw.a aVar) {
        List<sw.a> list = this.F;
        if (list == null || !list.contains(aVar)) {
            return false;
        }
        this.F.remove(aVar);
        if (!this.F.isEmpty()) {
            return true;
        }
        this.F = null;
        return true;
    }

    public boolean setVisible(boolean z, boolean z2, boolean z3) {
        return j(z, z2, z3 && this.c.getSystemAnimatorDurationScale(this.a.getContentResolver()) > 0.0f);
    }
}
