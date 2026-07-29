package defpackage;

/* JADX INFO: loaded from: classes.dex */
@ddf(parameters = 0)
public final class vy extends wy {
    public static final int g = 8;
    public float b;
    public float c;
    public float d;
    public float e;
    public final int f;

    public vy(float f, float f2, float f3, float f4) {
        super(null);
        this.b = f;
        this.c = f2;
        this.d = f3;
        this.e = f4;
        this.f = 4;
    }

    public boolean equals(@k1b Object obj) {
        if (obj instanceof vy) {
            vy vyVar = (vy) obj;
            if (vyVar.b == this.b && vyVar.c == this.c && vyVar.d == this.d && vyVar.e == this.e) {
                return true;
            }
        }
        return false;
    }

    @Override // defpackage.wy
    public float get$animation_core_release(int i) {
        if (i == 0) {
            return this.b;
        }
        if (i == 1) {
            return this.c;
        }
        if (i == 2) {
            return this.d;
        }
        if (i != 3) {
            return 0.0f;
        }
        return this.e;
    }

    @Override // defpackage.wy
    public int getSize$animation_core_release() {
        return this.f;
    }

    public final float getV1() {
        return this.b;
    }

    public final float getV2() {
        return this.c;
    }

    public final float getV3() {
        return this.d;
    }

    public final float getV4() {
        return this.e;
    }

    public int hashCode() {
        return (((((Float.hashCode(this.b) * 31) + Float.hashCode(this.c)) * 31) + Float.hashCode(this.d)) * 31) + Float.hashCode(this.e);
    }

    @Override // defpackage.wy
    public void reset$animation_core_release() {
        this.b = 0.0f;
        this.c = 0.0f;
        this.d = 0.0f;
        this.e = 0.0f;
    }

    @Override // defpackage.wy
    public void set$animation_core_release(int i, float f) {
        if (i == 0) {
            this.b = f;
            return;
        }
        if (i == 1) {
            this.c = f;
        } else if (i == 2) {
            this.d = f;
        } else {
            if (i != 3) {
                return;
            }
            this.e = f;
        }
    }

    public final void setV1$animation_core_release(float f) {
        this.b = f;
    }

    public final void setV2$animation_core_release(float f) {
        this.c = f;
    }

    public final void setV3$animation_core_release(float f) {
        this.d = f;
    }

    public final void setV4$animation_core_release(float f) {
        this.e = f;
    }

    @dza
    public String toString() {
        return "AnimationVector4D: v1 = " + this.b + ", v2 = " + this.c + ", v3 = " + this.d + ", v4 = " + this.e;
    }

    @Override // defpackage.wy
    @dza
    public vy newVector$animation_core_release() {
        return new vy(0.0f, 0.0f, 0.0f, 0.0f);
    }
}
