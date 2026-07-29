package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ObjectAnimator;
import android.util.Property;
import com.google.android.material.progressindicator.LinearProgressIndicatorSpec;
import java.util.Arrays;

/* JADX INFO: loaded from: classes4.dex */
public final class ut8 extends cn7<ObjectAnimator> {
    public static final int j = 667;
    public static final int k = 333;
    public static final Property<ut8, Float> l = new b(Float.class, "animationFraction");
    public ObjectAnimator d;
    public pe5 e;
    public final lr0 f;
    public int g;
    public boolean h;
    public float i;

    public class a extends AnimatorListenerAdapter {
        public a() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationRepeat(Animator animator) {
            super.onAnimationRepeat(animator);
            ut8 ut8Var = ut8.this;
            ut8Var.g = (ut8Var.g + 1) % ut8.this.f.c.length;
            ut8.this.h = true;
        }
    }

    public class b extends Property<ut8, Float> {
        public b(Class cls, String str) {
            super(cls, str);
        }

        @Override // android.util.Property
        public Float get(ut8 ut8Var) {
            return Float.valueOf(ut8Var.getAnimationFraction());
        }

        @Override // android.util.Property
        public void set(ut8 ut8Var, Float f) {
            ut8Var.i(f.floatValue());
        }
    }

    public ut8(@kya LinearProgressIndicatorSpec linearProgressIndicatorSpec) {
        super(3);
        this.g = 1;
        this.f = linearProgressIndicatorSpec;
        this.e = new pe5();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public float getAnimationFraction() {
        return this.i;
    }

    private void maybeInitializeAnimators() {
        if (this.d == null) {
            ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this, l, 0.0f, 1.0f);
            this.d = objectAnimatorOfFloat;
            objectAnimatorOfFloat.setDuration(333L);
            this.d.setInterpolator(null);
            this.d.setRepeatCount(-1);
            this.d.addListener(new a());
        }
    }

    private void maybeUpdateSegmentColors() {
        if (!this.h || this.b[3] >= 1.0f) {
            return;
        }
        int[] iArr = this.c;
        iArr[2] = iArr[1];
        iArr[1] = iArr[0];
        iArr[0] = ej9.compositeARGBWithAlpha(this.f.c[this.g], this.a.getAlpha());
        this.h = false;
    }

    private void updateSegmentPositions(int i) {
        this.b[0] = 0.0f;
        float fA = a(i, 0, 667);
        float[] fArr = this.b;
        float interpolation = this.e.getInterpolation(fA);
        fArr[2] = interpolation;
        fArr[1] = interpolation;
        float[] fArr2 = this.b;
        float interpolation2 = this.e.getInterpolation(fA + 0.49925038f);
        fArr2[4] = interpolation2;
        fArr2[3] = interpolation2;
        this.b[5] = 1.0f;
    }

    @Override // defpackage.cn7
    public void cancelAnimatorImmediately() {
        ObjectAnimator objectAnimator = this.d;
        if (objectAnimator != null) {
            objectAnimator.cancel();
        }
    }

    @mkh
    public void h() {
        this.h = true;
        this.g = 1;
        Arrays.fill(this.c, ej9.compositeARGBWithAlpha(this.f.c[0], this.a.getAlpha()));
    }

    @mkh
    public void i(float f) {
        this.i = f;
        updateSegmentPositions((int) (f * 333.0f));
        maybeUpdateSegmentColors();
        this.a.invalidateSelf();
    }

    @Override // defpackage.cn7
    public void invalidateSpecValues() {
        h();
    }

    @Override // defpackage.cn7
    public void registerAnimatorsCompleteCallback(@l1b sw.a aVar) {
    }

    @Override // defpackage.cn7
    public void requestCancelAnimatorAfterCurrentCycle() {
    }

    @Override // defpackage.cn7
    public void startAnimator() {
        maybeInitializeAnimators();
        h();
        this.d.start();
    }

    @Override // defpackage.cn7
    public void unregisterAnimatorsCompleteCallback() {
    }
}
