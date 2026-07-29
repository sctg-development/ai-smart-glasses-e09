package defpackage;

import android.view.Choreographer;

/* JADX INFO: loaded from: classes3.dex */
public class rb9 extends xp0 implements Choreographer.FrameCallback {

    @l1b
    public s99 H;
    public float c = 1.0f;
    public boolean d = false;
    public long e = 0;
    public float f = 0.0f;
    public int m = 0;
    public float C = -2.1474836E9f;
    public float F = 2.1474836E9f;

    @mkh
    public boolean L = false;

    private float getFrameDurationNs() {
        s99 s99Var = this.H;
        if (s99Var == null) {
            return Float.MAX_VALUE;
        }
        return (1.0E9f / s99Var.getFrameRate()) / Math.abs(this.c);
    }

    private boolean isReversed() {
        return getSpeed() < 0.0f;
    }

    private void verifyFrame() {
        if (this.H == null) {
            return;
        }
        float f = this.f;
        if (f < this.C || f > this.F) {
            throw new IllegalStateException(String.format("Frame must be [%f,%f]. It is %f", Float.valueOf(this.C), Float.valueOf(this.F), Float.valueOf(this.f)));
        }
    }

    @Override // defpackage.xp0
    public void a() {
        super.a();
        b(isReversed());
    }

    @Override // android.animation.ValueAnimator, android.animation.Animator
    @be9
    public void cancel() {
        a();
        g();
    }

    public void clearComposition() {
        this.H = null;
        this.C = -2.1474836E9f;
        this.F = 2.1474836E9f;
    }

    @Override // android.view.Choreographer.FrameCallback
    public void doFrame(long j) {
        f();
        if (this.H == null || !isRunning()) {
            return;
        }
        ig8.beginSection("LottieValueAnimator#doFrame");
        long j2 = this.e;
        float frameDurationNs = (j2 != 0 ? j - j2 : 0L) / getFrameDurationNs();
        float f = this.f;
        if (isReversed()) {
            frameDurationNs = -frameDurationNs;
        }
        float f2 = f + frameDurationNs;
        this.f = f2;
        boolean zContains = pfa.contains(f2, getMinFrame(), getMaxFrame());
        this.f = pfa.clamp(this.f, getMinFrame(), getMaxFrame());
        this.e = j;
        e();
        if (!zContains) {
            if (getRepeatCount() == -1 || this.m < getRepeatCount()) {
                c();
                this.m++;
                if (getRepeatMode() == 2) {
                    this.d = !this.d;
                    reverseAnimationSpeed();
                } else {
                    this.f = isReversed() ? getMaxFrame() : getMinFrame();
                }
                this.e = j;
            } else {
                this.f = this.c < 0.0f ? getMinFrame() : getMaxFrame();
                g();
                b(isReversed());
            }
        }
        verifyFrame();
        ig8.endSection("LottieValueAnimator#doFrame");
    }

    @be9
    public void endAnimation() {
        g();
        b(isReversed());
    }

    public void f() {
        if (isRunning()) {
            h(false);
            Choreographer.getInstance().postFrameCallback(this);
        }
    }

    @be9
    public void g() {
        h(true);
    }

    @Override // android.animation.ValueAnimator
    @it5(from = 0.0d, to = 1.0d)
    public float getAnimatedFraction() {
        float minFrame;
        float maxFrame;
        float minFrame2;
        if (this.H == null) {
            return 0.0f;
        }
        if (isReversed()) {
            minFrame = getMaxFrame() - this.f;
            maxFrame = getMaxFrame();
            minFrame2 = getMinFrame();
        } else {
            minFrame = this.f - getMinFrame();
            maxFrame = getMaxFrame();
            minFrame2 = getMinFrame();
        }
        return minFrame / (maxFrame - minFrame2);
    }

    @Override // android.animation.ValueAnimator
    public Object getAnimatedValue() {
        return Float.valueOf(getAnimatedValueAbsolute());
    }

    @it5(from = 0.0d, to = 1.0d)
    public float getAnimatedValueAbsolute() {
        s99 s99Var = this.H;
        if (s99Var == null) {
            return 0.0f;
        }
        return (this.f - s99Var.getStartFrame()) / (this.H.getEndFrame() - this.H.getStartFrame());
    }

    @Override // android.animation.ValueAnimator, android.animation.Animator
    public long getDuration() {
        s99 s99Var = this.H;
        if (s99Var == null) {
            return 0L;
        }
        return (long) s99Var.getDuration();
    }

    public float getFrame() {
        return this.f;
    }

    public float getMaxFrame() {
        s99 s99Var = this.H;
        if (s99Var == null) {
            return 0.0f;
        }
        float f = this.F;
        return f == 2.1474836E9f ? s99Var.getEndFrame() : f;
    }

    public float getMinFrame() {
        s99 s99Var = this.H;
        if (s99Var == null) {
            return 0.0f;
        }
        float f = this.C;
        return f == -2.1474836E9f ? s99Var.getStartFrame() : f;
    }

    public float getSpeed() {
        return this.c;
    }

    @be9
    public void h(boolean z) {
        Choreographer.getInstance().removeFrameCallback(this);
        if (z) {
            this.L = false;
        }
    }

    @Override // android.animation.ValueAnimator, android.animation.Animator
    public boolean isRunning() {
        return this.L;
    }

    @be9
    public void pauseAnimation() {
        g();
    }

    @be9
    public void playAnimation() {
        this.L = true;
        d(isReversed());
        setFrame((int) (isReversed() ? getMaxFrame() : getMinFrame()));
        this.e = 0L;
        this.m = 0;
        f();
    }

    @be9
    public void resumeAnimation() {
        this.L = true;
        f();
        this.e = 0L;
        if (isReversed() && getFrame() == getMinFrame()) {
            this.f = getMaxFrame();
        } else {
            if (isReversed() || getFrame() != getMaxFrame()) {
                return;
            }
            this.f = getMinFrame();
        }
    }

    public void reverseAnimationSpeed() {
        setSpeed(-getSpeed());
    }

    public void setComposition(s99 s99Var) {
        boolean z = this.H == null;
        this.H = s99Var;
        if (z) {
            setMinAndMaxFrames(Math.max(this.C, s99Var.getStartFrame()), Math.min(this.F, s99Var.getEndFrame()));
        } else {
            setMinAndMaxFrames((int) s99Var.getStartFrame(), (int) s99Var.getEndFrame());
        }
        float f = this.f;
        this.f = 0.0f;
        setFrame((int) f);
        e();
    }

    public void setFrame(float f) {
        if (this.f == f) {
            return;
        }
        this.f = pfa.clamp(f, getMinFrame(), getMaxFrame());
        this.e = 0L;
        e();
    }

    public void setMaxFrame(float f) {
        setMinAndMaxFrames(this.C, f);
    }

    public void setMinAndMaxFrames(float f, float f2) {
        if (f > f2) {
            throw new IllegalArgumentException(String.format("minFrame (%s) must be <= maxFrame (%s)", Float.valueOf(f), Float.valueOf(f2)));
        }
        s99 s99Var = this.H;
        float startFrame = s99Var == null ? -3.4028235E38f : s99Var.getStartFrame();
        s99 s99Var2 = this.H;
        float endFrame = s99Var2 == null ? Float.MAX_VALUE : s99Var2.getEndFrame();
        float fClamp = pfa.clamp(f, startFrame, endFrame);
        float fClamp2 = pfa.clamp(f2, startFrame, endFrame);
        if (fClamp == this.C && fClamp2 == this.F) {
            return;
        }
        this.C = fClamp;
        this.F = fClamp2;
        setFrame((int) pfa.clamp(this.f, fClamp, fClamp2));
    }

    public void setMinFrame(int i) {
        setMinAndMaxFrames(i, (int) this.F);
    }

    @Override // android.animation.ValueAnimator
    public void setRepeatMode(int i) {
        super.setRepeatMode(i);
        if (i == 2 || !this.d) {
            return;
        }
        this.d = false;
        reverseAnimationSpeed();
    }

    public void setSpeed(float f) {
        this.c = f;
    }
}
