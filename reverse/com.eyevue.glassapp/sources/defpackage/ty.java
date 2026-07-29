package defpackage;

/* JADX INFO: loaded from: classes.dex */
@ddf(parameters = 0)
public final class ty extends wy {
    public static final int e = 8;
    public float b;
    public float c;
    public final int d;

    public ty(float f, float f2) {
        super(null);
        this.b = f;
        this.c = f2;
        this.d = 2;
    }

    public boolean equals(@k1b Object obj) {
        if (obj instanceof ty) {
            ty tyVar = (ty) obj;
            if (tyVar.b == this.b && tyVar.c == this.c) {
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
        if (i != 1) {
            return 0.0f;
        }
        return this.c;
    }

    @Override // defpackage.wy
    public int getSize$animation_core_release() {
        return this.d;
    }

    public final float getV1() {
        return this.b;
    }

    public final float getV2() {
        return this.c;
    }

    public int hashCode() {
        return (Float.hashCode(this.b) * 31) + Float.hashCode(this.c);
    }

    @Override // defpackage.wy
    public void reset$animation_core_release() {
        this.b = 0.0f;
        this.c = 0.0f;
    }

    @Override // defpackage.wy
    public void set$animation_core_release(int i, float f) {
        if (i == 0) {
            this.b = f;
        } else {
            if (i != 1) {
                return;
            }
            this.c = f;
        }
    }

    public final void setV1$animation_core_release(float f) {
        this.b = f;
    }

    public final void setV2$animation_core_release(float f) {
        this.c = f;
    }

    @dza
    public String toString() {
        return "AnimationVector2D: v1 = " + this.b + ", v2 = " + this.c;
    }

    @Override // defpackage.wy
    @dza
    public ty newVector$animation_core_release() {
        return new ty(0.0f, 0.0f);
    }
}
