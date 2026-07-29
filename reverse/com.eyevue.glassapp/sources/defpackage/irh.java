package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class irh {
    public final float a;
    public final float b;

    public irh(float f, float f2) {
        this.a = f;
        this.b = f2;
    }

    public static /* synthetic */ irh copy$default(irh irhVar, float f, float f2, int i, Object obj) {
        if ((i & 1) != 0) {
            f = irhVar.a;
        }
        if ((i & 2) != 0) {
            f2 = irhVar.b;
        }
        return irhVar.copy(f, f2);
    }

    public final float component1() {
        return this.a;
    }

    public final float component2() {
        return this.b;
    }

    @dza
    public final irh copy(float f, float f2) {
        return new irh(f, f2);
    }

    public boolean equals(@k1b Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof irh)) {
            return false;
        }
        irh irhVar = (irh) obj;
        return Float.compare(this.a, irhVar.a) == 0 && Float.compare(this.b, irhVar.b) == 0;
    }

    public final float getX() {
        return this.a;
    }

    public final float getY() {
        return this.b;
    }

    public int hashCode() {
        return (Float.hashCode(this.a) * 31) + Float.hashCode(this.b);
    }

    @dza
    public String toString() {
        return "WhitePoint(x=" + this.a + ", y=" + this.b + ')';
    }

    @dza
    @x3f(3)
    public final float[] toXyz$ui_graphics_release() {
        float f = this.a;
        float f2 = this.b;
        return new float[]{f / f2, 1.0f, ((1.0f - f) - f2) / f2};
    }

    public irh(float f, float f2, float f3) {
        this(f, f2, f3, f + f2 + f3);
    }

    private irh(float f, float f2, float f3, float f4) {
        this(f / f4, f2 / f4);
    }
}
