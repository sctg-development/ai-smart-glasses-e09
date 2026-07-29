package defpackage;

/* JADX INFO: loaded from: classes.dex */
@ddf(parameters = 0)
public final class uy extends wy {
    public static final int f = 8;
    public float b;
    public float c;
    public float d;
    public final int e;

    public uy(float f2, float f3, float f4) {
        super(null);
        this.b = f2;
        this.c = f3;
        this.d = f4;
        this.e = 3;
    }

    public boolean equals(@k1b Object obj) {
        if (obj instanceof uy) {
            uy uyVar = (uy) obj;
            if (uyVar.b == this.b && uyVar.c == this.c && uyVar.d == this.d) {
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
        if (i != 2) {
            return 0.0f;
        }
        return this.d;
    }

    @Override // defpackage.wy
    public int getSize$animation_core_release() {
        return this.e;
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

    public int hashCode() {
        return (((Float.hashCode(this.b) * 31) + Float.hashCode(this.c)) * 31) + Float.hashCode(this.d);
    }

    @Override // defpackage.wy
    public void reset$animation_core_release() {
        this.b = 0.0f;
        this.c = 0.0f;
        this.d = 0.0f;
    }

    @Override // defpackage.wy
    public void set$animation_core_release(int i, float f2) {
        if (i == 0) {
            this.b = f2;
        } else if (i == 1) {
            this.c = f2;
        } else {
            if (i != 2) {
                return;
            }
            this.d = f2;
        }
    }

    public final void setV1$animation_core_release(float f2) {
        this.b = f2;
    }

    public final void setV2$animation_core_release(float f2) {
        this.c = f2;
    }

    public final void setV3$animation_core_release(float f2) {
        this.d = f2;
    }

    @dza
    public String toString() {
        return "AnimationVector3D: v1 = " + this.b + ", v2 = " + this.c + ", v3 = " + this.d;
    }

    @Override // defpackage.wy
    @dza
    public uy newVector$animation_core_release() {
        return new uy(0.0f, 0.0f, 0.0f);
    }
}
