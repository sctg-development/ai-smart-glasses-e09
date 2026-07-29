package defpackage;

/* JADX INFO: loaded from: classes.dex */
@ddf(parameters = 0)
public final class sy extends wy {
    public static final int d = 8;
    public float b;
    public final int c;

    public sy(float f) {
        super(null);
        this.b = f;
        this.c = 1;
    }

    public boolean equals(@k1b Object obj) {
        return (obj instanceof sy) && ((sy) obj).b == this.b;
    }

    @Override // defpackage.wy
    public float get$animation_core_release(int i) {
        if (i == 0) {
            return this.b;
        }
        return 0.0f;
    }

    @Override // defpackage.wy
    public int getSize$animation_core_release() {
        return this.c;
    }

    public final float getValue() {
        return this.b;
    }

    public int hashCode() {
        return Float.hashCode(this.b);
    }

    @Override // defpackage.wy
    public void reset$animation_core_release() {
        this.b = 0.0f;
    }

    @Override // defpackage.wy
    public void set$animation_core_release(int i, float f) {
        if (i == 0) {
            this.b = f;
        }
    }

    public final void setValue$animation_core_release(float f) {
        this.b = f;
    }

    @dza
    public String toString() {
        return "AnimationVector1D: value = " + this.b;
    }

    @Override // defpackage.wy
    @dza
    public sy newVector$animation_core_release() {
        return new sy(0.0f);
    }
}
