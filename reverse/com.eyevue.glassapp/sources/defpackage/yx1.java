package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ObjectAnimator;
import android.util.Property;
import com.google.android.material.progressindicator.CircularProgressIndicatorSpec;

/* JADX INFO: loaded from: classes4.dex */
public final class yx1 extends cn7<ObjectAnimator> {
    public static final int l = 4;
    public static final int m = 5400;
    public static final int n = 667;
    public static final int o = 667;
    public static final int p = 333;
    public static final int q = 333;
    public static final int u = -20;
    public static final int v = 250;
    public static final int w = 1520;
    public ObjectAnimator d;
    public ObjectAnimator e;
    public final pe5 f;
    public final lr0 g;
    public int h;
    public float i;
    public float j;
    public sw.a k;
    public static final int[] r = {0, 1350, 2700, 4050};
    public static final int[] s = {667, 2017, 3367, 4717};
    public static final int[] t = {1000, 2350, 3700, 5050};
    public static final Property<yx1, Float> x = new c(Float.class, "animationFraction");
    public static final Property<yx1, Float> y = new d(Float.class, "completeEndFraction");

    public class a extends AnimatorListenerAdapter {
        public a() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationRepeat(Animator animator) {
            super.onAnimationRepeat(animator);
            yx1 yx1Var = yx1.this;
            yx1Var.h = (yx1Var.h + 4) % yx1.this.g.c.length;
        }
    }

    public class b extends AnimatorListenerAdapter {
        public b() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            super.onAnimationEnd(animator);
            yx1.this.cancelAnimatorImmediately();
            yx1 yx1Var = yx1.this;
            sw.a aVar = yx1Var.k;
            if (aVar != null) {
                aVar.onAnimationEnd(yx1Var.a);
            }
        }
    }

    public class c extends Property<yx1, Float> {
        public c(Class cls, String str) {
            super(cls, str);
        }

        @Override // android.util.Property
        public Float get(yx1 yx1Var) {
            return Float.valueOf(yx1Var.getAnimationFraction());
        }

        @Override // android.util.Property
        public void set(yx1 yx1Var, Float f) {
            yx1Var.j(f.floatValue());
        }
    }

    public class d extends Property<yx1, Float> {
        public d(Class cls, String str) {
            super(cls, str);
        }

        @Override // android.util.Property
        public Float get(yx1 yx1Var) {
            return Float.valueOf(yx1Var.getCompleteEndFraction());
        }

        @Override // android.util.Property
        public void set(yx1 yx1Var, Float f) {
            yx1Var.setCompleteEndFraction(f.floatValue());
        }
    }

    public yx1(@kya CircularProgressIndicatorSpec circularProgressIndicatorSpec) {
        super(1);
        this.h = 0;
        this.k = null;
        this.g = circularProgressIndicatorSpec;
        this.f = new pe5();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public float getAnimationFraction() {
        return this.i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public float getCompleteEndFraction() {
        return this.j;
    }

    private void maybeInitializeAnimators() {
        if (this.d == null) {
            ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this, x, 0.0f, 1.0f);
            this.d = objectAnimatorOfFloat;
            objectAnimatorOfFloat.setDuration(5400L);
            this.d.setInterpolator(null);
            this.d.setRepeatCount(-1);
            this.d.addListener(new a());
        }
        if (this.e == null) {
            ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(this, y, 0.0f, 1.0f);
            this.e = objectAnimatorOfFloat2;
            objectAnimatorOfFloat2.setDuration(333L);
            this.e.setInterpolator(this.f);
            this.e.addListener(new b());
        }
    }

    private void maybeUpdateSegmentColors(int i) {
        for (int i2 = 0; i2 < 4; i2++) {
            float fA = a(i, t[i2], 333);
            if (fA >= 0.0f && fA <= 1.0f) {
                int i3 = i2 + this.h;
                int[] iArr = this.g.c;
                int length = i3 % iArr.length;
                int length2 = (length + 1) % iArr.length;
                this.c[0] = f50.getInstance().evaluate(this.f.getInterpolation(fA), Integer.valueOf(ej9.compositeARGBWithAlpha(iArr[length], this.a.getAlpha())), Integer.valueOf(ej9.compositeARGBWithAlpha(this.g.c[length2], this.a.getAlpha()))).intValue();
                return;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setCompleteEndFraction(float f) {
        this.j = f;
    }

    private void updateSegmentPositions(int i) {
        float[] fArr = this.b;
        float f = this.i;
        fArr[0] = (f * 1520.0f) - 20.0f;
        fArr[1] = f * 1520.0f;
        for (int i2 = 0; i2 < 4; i2++) {
            float fA = a(i, r[i2], 667);
            float[] fArr2 = this.b;
            fArr2[1] = fArr2[1] + (this.f.getInterpolation(fA) * 250.0f);
            float fA2 = a(i, s[i2], 667);
            float[] fArr3 = this.b;
            fArr3[0] = fArr3[0] + (this.f.getInterpolation(fA2) * 250.0f);
        }
        float[] fArr4 = this.b;
        float f2 = fArr4[0];
        float f3 = fArr4[1];
        float f4 = f2 + ((f3 - f2) * this.j);
        fArr4[0] = f4;
        fArr4[0] = f4 / 360.0f;
        fArr4[1] = f3 / 360.0f;
    }

    @Override // defpackage.cn7
    public void cancelAnimatorImmediately() {
        ObjectAnimator objectAnimator = this.d;
        if (objectAnimator != null) {
            objectAnimator.cancel();
        }
    }

    @mkh
    public void i() {
        this.h = 0;
        this.c[0] = ej9.compositeARGBWithAlpha(this.g.c[0], this.a.getAlpha());
        this.j = 0.0f;
    }

    @Override // defpackage.cn7
    public void invalidateSpecValues() {
        i();
    }

    @mkh
    public void j(float f) {
        this.i = f;
        int i = (int) (f * 5400.0f);
        updateSegmentPositions(i);
        maybeUpdateSegmentColors(i);
        this.a.invalidateSelf();
    }

    @Override // defpackage.cn7
    public void registerAnimatorsCompleteCallback(@kya sw.a aVar) {
        this.k = aVar;
    }

    @Override // defpackage.cn7
    public void requestCancelAnimatorAfterCurrentCycle() {
        ObjectAnimator objectAnimator = this.e;
        if (objectAnimator == null || objectAnimator.isRunning()) {
            return;
        }
        if (this.a.isVisible()) {
            this.e.start();
        } else {
            cancelAnimatorImmediately();
        }
    }

    @Override // defpackage.cn7
    public void startAnimator() {
        maybeInitializeAnimators();
        i();
        this.d.start();
    }

    @Override // defpackage.cn7
    public void unregisterAnimatorsCompleteCallback() {
        this.k = null;
    }
}
