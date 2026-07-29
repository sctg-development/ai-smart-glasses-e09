package defpackage;

import android.graphics.PointF;
import android.view.animation.Interpolator;

/* JADX INFO: loaded from: classes3.dex */
public class pf8<T> {
    public static final float q = -3987645.8f;
    public static final int r = 784923401;

    @l1b
    public final s99 a;

    @l1b
    public final T b;

    @l1b
    public T c;

    @l1b
    public final Interpolator d;

    @l1b
    public final Interpolator e;

    @l1b
    public final Interpolator f;
    public final float g;

    @l1b
    public Float h;
    public float i;
    public float j;
    public int k;
    public int l;
    public float m;
    public float n;
    public PointF o;
    public PointF p;

    public pf8(s99 s99Var, @l1b T t, @l1b T t2, @l1b Interpolator interpolator, float f, @l1b Float f2) {
        this.i = -3987645.8f;
        this.j = -3987645.8f;
        this.k = r;
        this.l = r;
        this.m = Float.MIN_VALUE;
        this.n = Float.MIN_VALUE;
        this.o = null;
        this.p = null;
        this.a = s99Var;
        this.b = t;
        this.c = t2;
        this.d = interpolator;
        this.e = null;
        this.f = null;
        this.g = f;
        this.h = f2;
    }

    public boolean containsProgress(@it5(from = 0.0d, to = 1.0d) float f) {
        return f >= getStartProgress() && f < getEndProgress();
    }

    public float getEndProgress() {
        if (this.a == null) {
            return 1.0f;
        }
        if (this.n == Float.MIN_VALUE) {
            if (this.h == null) {
                this.n = 1.0f;
            } else {
                this.n = getStartProgress() + ((this.h.floatValue() - this.g) / this.a.getDurationFrames());
            }
        }
        return this.n;
    }

    public float getEndValueFloat() {
        if (this.j == -3987645.8f) {
            this.j = ((Float) this.c).floatValue();
        }
        return this.j;
    }

    public int getEndValueInt() {
        if (this.l == 784923401) {
            this.l = ((Integer) this.c).intValue();
        }
        return this.l;
    }

    public float getStartProgress() {
        s99 s99Var = this.a;
        if (s99Var == null) {
            return 0.0f;
        }
        if (this.m == Float.MIN_VALUE) {
            this.m = (this.g - s99Var.getStartFrame()) / this.a.getDurationFrames();
        }
        return this.m;
    }

    public float getStartValueFloat() {
        if (this.i == -3987645.8f) {
            this.i = ((Float) this.b).floatValue();
        }
        return this.i;
    }

    public int getStartValueInt() {
        if (this.k == 784923401) {
            this.k = ((Integer) this.b).intValue();
        }
        return this.k;
    }

    public boolean isStatic() {
        return this.d == null && this.e == null && this.f == null;
    }

    public String toString() {
        return "Keyframe{startValue=" + this.b + ", endValue=" + this.c + ", startFrame=" + this.g + ", endFrame=" + this.h + ", interpolator=" + this.d + '}';
    }

    public pf8(s99 s99Var, @l1b T t, @l1b T t2, @l1b Interpolator interpolator, @l1b Interpolator interpolator2, float f, @l1b Float f2) {
        this.i = -3987645.8f;
        this.j = -3987645.8f;
        this.k = r;
        this.l = r;
        this.m = Float.MIN_VALUE;
        this.n = Float.MIN_VALUE;
        this.o = null;
        this.p = null;
        this.a = s99Var;
        this.b = t;
        this.c = t2;
        this.d = null;
        this.e = interpolator;
        this.f = interpolator2;
        this.g = f;
        this.h = f2;
    }

    public pf8(s99 s99Var, @l1b T t, @l1b T t2, @l1b Interpolator interpolator, @l1b Interpolator interpolator2, @l1b Interpolator interpolator3, float f, @l1b Float f2) {
        this.i = -3987645.8f;
        this.j = -3987645.8f;
        this.k = r;
        this.l = r;
        this.m = Float.MIN_VALUE;
        this.n = Float.MIN_VALUE;
        this.o = null;
        this.p = null;
        this.a = s99Var;
        this.b = t;
        this.c = t2;
        this.d = interpolator;
        this.e = interpolator2;
        this.f = interpolator3;
        this.g = f;
        this.h = f2;
    }

    public pf8(T t) {
        this.i = -3987645.8f;
        this.j = -3987645.8f;
        this.k = r;
        this.l = r;
        this.m = Float.MIN_VALUE;
        this.n = Float.MIN_VALUE;
        this.o = null;
        this.p = null;
        this.a = null;
        this.b = t;
        this.c = t;
        this.d = null;
        this.e = null;
        this.f = null;
        this.g = Float.MIN_VALUE;
        this.h = Float.valueOf(Float.MAX_VALUE);
    }
}
