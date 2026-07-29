package defpackage;

import android.content.res.Resources;
import android.os.SystemClock;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.AnimationUtils;
import android.view.animation.Interpolator;

/* JADX INFO: loaded from: classes3.dex */
public abstract class nh0 implements View.OnTouchListener {
    public static final float g1 = 0.0f;
    public static final float h1 = Float.MAX_VALUE;
    public static final float i1 = 0.0f;
    public static final int j1 = 0;
    public static final int k1 = 1;
    public static final int l1 = 2;
    public static final int m1 = 0;
    public static final int n1 = 1;
    public static final int o1 = 1;
    public static final int p1 = 315;
    public static final int q1 = 1575;
    public static final float r1 = Float.MAX_VALUE;
    public static final float s1 = 0.2f;
    public static final float t1 = 1.0f;
    public static final int u1 = ViewConfiguration.getTapTimeout();
    public static final int v1 = 500;
    public static final int w1 = 500;
    public int C;
    public boolean M;
    public boolean N;
    public boolean Q;
    public boolean X;
    public boolean Y;
    public boolean Z;
    public final View c;
    public Runnable d;
    public int m;
    public final a a = new a();
    public final Interpolator b = new AccelerateInterpolator();
    public float[] e = {0.0f, 0.0f};
    public float[] f = {Float.MAX_VALUE, Float.MAX_VALUE};
    public float[] F = {0.0f, 0.0f};
    public float[] H = {0.0f, 0.0f};
    public float[] L = {Float.MAX_VALUE, Float.MAX_VALUE};

    public static class a {
        public int a;
        public int b;
        public float c;
        public float d;
        public float j;
        public int k;
        public long e = Long.MIN_VALUE;
        public long i = -1;
        public long f = 0;
        public int g = 0;
        public int h = 0;

        private float getValueAt(long j) {
            long j2 = this.e;
            if (j < j2) {
                return 0.0f;
            }
            long j3 = this.i;
            if (j3 < 0 || j < j3) {
                return nh0.b((j - j2) / this.a, 0.0f, 1.0f) * 0.5f;
            }
            float f = this.j;
            return (1.0f - f) + (f * nh0.b((j - j3) / this.k, 0.0f, 1.0f));
        }

        private float interpolateValue(float f) {
            return ((-4.0f) * f * f) + (f * 4.0f);
        }

        public void computeScrollDelta() {
            if (this.f == 0) {
                throw new RuntimeException("Cannot compute scroll delta before calling start()");
            }
            long jCurrentAnimationTimeMillis = AnimationUtils.currentAnimationTimeMillis();
            float fInterpolateValue = interpolateValue(getValueAt(jCurrentAnimationTimeMillis));
            long j = jCurrentAnimationTimeMillis - this.f;
            this.f = jCurrentAnimationTimeMillis;
            float f = j * fInterpolateValue;
            this.g = (int) (this.c * f);
            this.h = (int) (f * this.d);
        }

        public int getDeltaX() {
            return this.g;
        }

        public int getDeltaY() {
            return this.h;
        }

        public int getHorizontalDirection() {
            float f = this.c;
            return (int) (f / Math.abs(f));
        }

        public int getVerticalDirection() {
            float f = this.d;
            return (int) (f / Math.abs(f));
        }

        public boolean isFinished() {
            return this.i > 0 && AnimationUtils.currentAnimationTimeMillis() > this.i + ((long) this.k);
        }

        public void requestStop() {
            long jCurrentAnimationTimeMillis = AnimationUtils.currentAnimationTimeMillis();
            this.k = nh0.c((int) (jCurrentAnimationTimeMillis - this.e), 0, this.b);
            this.j = getValueAt(jCurrentAnimationTimeMillis);
            this.i = jCurrentAnimationTimeMillis;
        }

        public void setRampDownDuration(int i) {
            this.b = i;
        }

        public void setRampUpDuration(int i) {
            this.a = i;
        }

        public void setTargetVelocity(float f, float f2) {
            this.c = f;
            this.d = f2;
        }

        public void start() {
            long jCurrentAnimationTimeMillis = AnimationUtils.currentAnimationTimeMillis();
            this.e = jCurrentAnimationTimeMillis;
            this.i = -1L;
            this.f = jCurrentAnimationTimeMillis;
            this.j = 0.5f;
            this.g = 0;
            this.h = 0;
        }
    }

    public class b implements Runnable {
        public b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            nh0 nh0Var = nh0.this;
            if (nh0Var.X) {
                if (nh0Var.N) {
                    nh0Var.N = false;
                    nh0Var.a.start();
                }
                a aVar = nh0.this.a;
                if (aVar.isFinished() || !nh0.this.d()) {
                    nh0.this.X = false;
                    return;
                }
                nh0 nh0Var2 = nh0.this;
                if (nh0Var2.Q) {
                    nh0Var2.Q = false;
                    nh0Var2.a();
                }
                aVar.computeScrollDelta();
                nh0.this.scrollTargetBy(aVar.getDeltaX(), aVar.getDeltaY());
                vfh.postOnAnimation(nh0.this.c, this);
            }
        }
    }

    public nh0(@kya View view) {
        this.c = view;
        float f = Resources.getSystem().getDisplayMetrics().density;
        float f2 = (int) ((1575.0f * f) + 0.5f);
        setMaximumVelocity(f2, f2);
        float f3 = (int) ((f * 315.0f) + 0.5f);
        setMinimumVelocity(f3, f3);
        setEdgeType(1);
        setMaximumEdges(Float.MAX_VALUE, Float.MAX_VALUE);
        setRelativeEdges(0.2f, 0.2f);
        setRelativeVelocity(1.0f, 1.0f);
        setActivationDelay(u1);
        setRampUpDuration(500);
        setRampDownDuration(500);
    }

    public static float b(float f, float f2, float f3) {
        if (f > f3) {
            return f3;
        }
        return f < f2 ? f2 : f;
    }

    public static int c(int i, int i2, int i3) {
        if (i > i3) {
            return i3;
        }
        return i < i2 ? i2 : i;
    }

    private float computeTargetVelocity(int i, float f, float f2, float f3) {
        float edgeValue = getEdgeValue(this.e[i], f2, this.f[i], f);
        if (edgeValue == 0.0f) {
            return 0.0f;
        }
        float f4 = this.F[i];
        float f5 = this.H[i];
        float f6 = this.L[i];
        float f7 = f4 * f3;
        return edgeValue > 0.0f ? b(edgeValue * f7, f5, f6) : -b((-edgeValue) * f7, f5, f6);
    }

    private float constrainEdgeValue(float f, float f2) {
        if (f2 == 0.0f) {
            return 0.0f;
        }
        int i = this.m;
        if (i == 0 || i == 1) {
            if (f < f2) {
                if (f >= 0.0f) {
                    return 1.0f - (f / f2);
                }
                if (this.X && i == 1) {
                    return 1.0f;
                }
            }
        } else if (i == 2 && f < 0.0f) {
            return f / (-f2);
        }
        return 0.0f;
    }

    private float getEdgeValue(float f, float f2, float f3, float f4) {
        float interpolation;
        float fB = b(f * f2, 0.0f, f3);
        float fConstrainEdgeValue = constrainEdgeValue(f2 - f4, fB) - constrainEdgeValue(f4, fB);
        if (fConstrainEdgeValue < 0.0f) {
            interpolation = -this.b.getInterpolation(-fConstrainEdgeValue);
        } else {
            if (fConstrainEdgeValue <= 0.0f) {
                return 0.0f;
            }
            interpolation = this.b.getInterpolation(fConstrainEdgeValue);
        }
        return b(interpolation, -1.0f, 1.0f);
    }

    private void requestStop() {
        if (this.N) {
            this.X = false;
        } else {
            this.a.requestStop();
        }
    }

    private void startAnimating() {
        int i;
        if (this.d == null) {
            this.d = new b();
        }
        this.X = true;
        this.N = true;
        if (this.M || (i = this.C) <= 0) {
            this.d.run();
        } else {
            vfh.postOnAnimationDelayed(this.c, this.d, i);
        }
        this.M = true;
    }

    public void a() {
        long jUptimeMillis = SystemClock.uptimeMillis();
        MotionEvent motionEventObtain = MotionEvent.obtain(jUptimeMillis, jUptimeMillis, 3, 0.0f, 0.0f, 0);
        this.c.onTouchEvent(motionEventObtain);
        motionEventObtain.recycle();
    }

    public abstract boolean canTargetScrollHorizontally(int i);

    public abstract boolean canTargetScrollVertically(int i);

    public boolean d() {
        a aVar = this.a;
        int verticalDirection = aVar.getVerticalDirection();
        int horizontalDirection = aVar.getHorizontalDirection();
        return (verticalDirection != 0 && canTargetScrollVertically(verticalDirection)) || (horizontalDirection != 0 && canTargetScrollHorizontally(horizontalDirection));
    }

    public boolean isEnabled() {
        return this.Y;
    }

    public boolean isExclusive() {
        return this.Z;
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0016  */
    @Override // android.view.View.OnTouchListener
    public boolean onTouch(View view, MotionEvent motionEvent) {
        if (!this.Y) {
            return false;
        }
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked != 0) {
            if (actionMasked == 1) {
                requestStop();
            } else if (actionMasked != 2) {
                if (actionMasked == 3) {
                    requestStop();
                }
            }
            return this.Z && this.X;
        }
        this.Q = true;
        this.M = false;
        this.a.setTargetVelocity(computeTargetVelocity(0, motionEvent.getX(), view.getWidth(), this.c.getWidth()), computeTargetVelocity(1, motionEvent.getY(), view.getHeight(), this.c.getHeight()));
        if (!this.X && d()) {
            startAnimating();
        }
        if (this.Z) {
            return false;
        }
    }

    public abstract void scrollTargetBy(int i, int i2);

    @kya
    public nh0 setActivationDelay(int i) {
        this.C = i;
        return this;
    }

    @kya
    public nh0 setEdgeType(int i) {
        this.m = i;
        return this;
    }

    public nh0 setEnabled(boolean z) {
        if (this.Y && !z) {
            requestStop();
        }
        this.Y = z;
        return this;
    }

    public nh0 setExclusive(boolean z) {
        this.Z = z;
        return this;
    }

    @kya
    public nh0 setMaximumEdges(float f, float f2) {
        float[] fArr = this.f;
        fArr[0] = f;
        fArr[1] = f2;
        return this;
    }

    @kya
    public nh0 setMaximumVelocity(float f, float f2) {
        float[] fArr = this.L;
        fArr[0] = f / 1000.0f;
        fArr[1] = f2 / 1000.0f;
        return this;
    }

    @kya
    public nh0 setMinimumVelocity(float f, float f2) {
        float[] fArr = this.H;
        fArr[0] = f / 1000.0f;
        fArr[1] = f2 / 1000.0f;
        return this;
    }

    @kya
    public nh0 setRampDownDuration(int i) {
        this.a.setRampDownDuration(i);
        return this;
    }

    @kya
    public nh0 setRampUpDuration(int i) {
        this.a.setRampUpDuration(i);
        return this;
    }

    @kya
    public nh0 setRelativeEdges(float f, float f2) {
        float[] fArr = this.e;
        fArr[0] = f;
        fArr[1] = f2;
        return this;
    }

    @kya
    public nh0 setRelativeVelocity(float f, float f2) {
        float[] fArr = this.F;
        fArr[0] = f / 1000.0f;
        fArr[1] = f2 / 1000.0f;
        return this;
    }
}
