package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class dz3 implements cz3 {
    public final float a;
    public final float b;

    public dz3(float f, float f2) {
        this.a = f;
        this.b = f2;
    }

    public static /* synthetic */ dz3 copy$default(dz3 dz3Var, float f, float f2, int i, Object obj) {
        if ((i & 1) != 0) {
            f = dz3Var.a;
        }
        if ((i & 2) != 0) {
            f2 = dz3Var.b;
        }
        return dz3Var.copy(f, f2);
    }

    public final float component1() {
        return this.a;
    }

    public final float component2() {
        return this.b;
    }

    @dza
    public final dz3 copy(float f, float f2) {
        return new dz3(f, f2);
    }

    public boolean equals(@k1b Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof dz3)) {
            return false;
        }
        dz3 dz3Var = (dz3) obj;
        return Float.compare(this.a, dz3Var.a) == 0 && Float.compare(this.b, dz3Var.b) == 0;
    }

    @Override // defpackage.cz3
    public float getDensity() {
        return this.a;
    }

    @Override // defpackage.ld6
    public float getFontScale() {
        return this.b;
    }

    public int hashCode() {
        return (Float.hashCode(this.a) * 31) + Float.hashCode(this.b);
    }

    @dza
    public String toString() {
        return "DensityImpl(density=" + this.a + ", fontScale=" + this.b + ')';
    }
}
