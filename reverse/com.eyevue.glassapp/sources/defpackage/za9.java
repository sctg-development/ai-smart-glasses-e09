package defpackage;

/* JADX INFO: loaded from: classes3.dex */
public class za9<T> {
    public float a;
    public float b;
    public T c;
    public T d;
    public float e;
    public float f;
    public float g;

    public float getEndFrame() {
        return this.b;
    }

    public T getEndValue() {
        return this.d;
    }

    public float getInterpolatedKeyframeProgress() {
        return this.f;
    }

    public float getLinearKeyframeProgress() {
        return this.e;
    }

    public float getOverallProgress() {
        return this.g;
    }

    public float getStartFrame() {
        return this.a;
    }

    public T getStartValue() {
        return this.c;
    }

    @fpd({fpd.a.LIBRARY})
    public za9<T> set(float f, float f2, T t, T t2, float f3, float f4, float f5) {
        this.a = f;
        this.b = f2;
        this.c = t;
        this.d = t2;
        this.e = f3;
        this.f = f4;
        this.g = f5;
        return this;
    }
}
