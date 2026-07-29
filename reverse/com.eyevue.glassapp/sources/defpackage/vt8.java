package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.util.Property;
import android.view.animation.Interpolator;
import com.google.android.material.R;
import com.google.android.material.progressindicator.LinearProgressIndicatorSpec;
import java.util.Arrays;

/* JADX INFO: loaded from: classes4.dex */
public final class vt8 extends cn7<ObjectAnimator> {
    public static final int l = 1800;
    public static final int[] m = {533, 567, 850, 750};
    public static final int[] n = {1267, 1000, 333, 0};
    public static final Property<vt8, Float> o = new c(Float.class, "animationFraction");
    public ObjectAnimator d;
    public ObjectAnimator e;
    public final Interpolator[] f;
    public final lr0 g;
    public int h;
    public boolean i;
    public float j;
    public sw.a k;

    public class a extends AnimatorListenerAdapter {
        public a() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationRepeat(Animator animator) {
            super.onAnimationRepeat(animator);
            vt8 vt8Var = vt8.this;
            vt8Var.h = (vt8Var.h + 1) % vt8.this.g.c.length;
            vt8.this.i = true;
        }
    }

    public class b extends AnimatorListenerAdapter {
        public b() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            super.onAnimationEnd(animator);
            vt8.this.cancelAnimatorImmediately();
            vt8 vt8Var = vt8.this;
            sw.a aVar = vt8Var.k;
            if (aVar != null) {
                aVar.onAnimationEnd(vt8Var.a);
            }
        }
    }

    public class c extends Property<vt8, Float> {
        public c(Class cls, String str) {
            super(cls, str);
        }

        @Override // android.util.Property
        public Float get(vt8 vt8Var) {
            return Float.valueOf(vt8Var.getAnimationFraction());
        }

        @Override // android.util.Property
        public void set(vt8 vt8Var, Float f) {
            vt8Var.i(f.floatValue());
        }
    }

    public vt8(@kya Context context, @kya LinearProgressIndicatorSpec linearProgressIndicatorSpec) {
        super(2);
        this.h = 0;
        this.k = null;
        this.g = linearProgressIndicatorSpec;
        this.f = new Interpolator[]{ry.loadInterpolator(context, R.anim.linear_indeterminate_line1_head_interpolator), ry.loadInterpolator(context, R.anim.linear_indeterminate_line1_tail_interpolator), ry.loadInterpolator(context, R.anim.linear_indeterminate_line2_head_interpolator), ry.loadInterpolator(context, R.anim.linear_indeterminate_line2_tail_interpolator)};
    }

    /* JADX INFO: Access modifiers changed from: private */
    public float getAnimationFraction() {
        return this.j;
    }

    private void maybeInitializeAnimators() {
        if (this.d == null) {
            ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this, o, 0.0f, 1.0f);
            this.d = objectAnimatorOfFloat;
            objectAnimatorOfFloat.setDuration(1800L);
            this.d.setInterpolator(null);
            this.d.setRepeatCount(-1);
            this.d.addListener(new a());
        }
        if (this.e == null) {
            ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(this, o, 1.0f);
            this.e = objectAnimatorOfFloat2;
            objectAnimatorOfFloat2.setDuration(1800L);
            this.e.setInterpolator(null);
            this.e.addListener(new b());
        }
    }

    private void maybeUpdateSegmentColors() {
        if (this.i) {
            Arrays.fill(this.c, ej9.compositeARGBWithAlpha(this.g.c[this.h], this.a.getAlpha()));
            this.i = false;
        }
    }

    private void updateSegmentPositions(int i) {
        for (int i2 = 0; i2 < 4; i2++) {
            this.b[i2] = Math.max(0.0f, Math.min(1.0f, this.f[i2].getInterpolation(a(i, n[i2], m[i2]))));
        }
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
        this.h = 0;
        int iCompositeARGBWithAlpha = ej9.compositeARGBWithAlpha(this.g.c[0], this.a.getAlpha());
        int[] iArr = this.c;
        iArr[0] = iCompositeARGBWithAlpha;
        iArr[1] = iCompositeARGBWithAlpha;
    }

    @mkh
    public void i(float f) {
        this.j = f;
        updateSegmentPositions((int) (f * 1800.0f));
        maybeUpdateSegmentColors();
        this.a.invalidateSelf();
    }

    @Override // defpackage.cn7
    public void invalidateSpecValues() {
        h();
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
        cancelAnimatorImmediately();
        if (this.a.isVisible()) {
            this.e.setFloatValues(this.j, 1.0f);
            this.e.setDuration((long) ((1.0f - this.j) * 1800.0f));
            this.e.start();
        }
    }

    @Override // defpackage.cn7
    public void startAnimator() {
        maybeInitializeAnimators();
        h();
        this.d.start();
    }

    @Override // defpackage.cn7
    public void unregisterAnimatorsCompleteCallback() {
        this.k = null;
    }
}
