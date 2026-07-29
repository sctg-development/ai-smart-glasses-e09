package defpackage;

import androidx.compose.ui.graphics.f;

/* JADX INFO: loaded from: classes.dex */
@bk7
public final class z3e {
    public static final int d = 0;
    public final float a;
    public final long b;

    @dza
    public final dl5<Float> c;

    public /* synthetic */ z3e(float f, long j, dl5 dl5Var, oo3 oo3Var) {
        this(f, j, dl5Var);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: copy-bnNdC4k$default, reason: not valid java name */
    public static /* synthetic */ z3e m5577copybnNdC4k$default(z3e z3eVar, float f, long j, dl5 dl5Var, int i, Object obj) {
        if ((i & 1) != 0) {
            f = z3eVar.a;
        }
        if ((i & 2) != 0) {
            j = z3eVar.b;
        }
        if ((i & 4) != 0) {
            dl5Var = z3eVar.c;
        }
        return z3eVar.m5579copybnNdC4k(f, j, dl5Var);
    }

    public final float component1() {
        return this.a;
    }

    /* JADX INFO: renamed from: component2-SzJe1aQ, reason: not valid java name */
    public final long m5578component2SzJe1aQ() {
        return this.b;
    }

    @dza
    public final dl5<Float> component3() {
        return this.c;
    }

    @dza
    /* JADX INFO: renamed from: copy-bnNdC4k, reason: not valid java name */
    public final z3e m5579copybnNdC4k(float f, long j, @dza dl5<Float> dl5Var) {
        return new z3e(f, j, dl5Var, null);
    }

    public boolean equals(@k1b Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof z3e)) {
            return false;
        }
        z3e z3eVar = (z3e) obj;
        return Float.compare(this.a, z3eVar.a) == 0 && f.m621equalsimpl0(this.b, z3eVar.b) && t08.areEqual(this.c, z3eVar.c);
    }

    @dza
    public final dl5<Float> getAnimationSpec() {
        return this.c;
    }

    public final float getScale() {
        return this.a;
    }

    /* JADX INFO: renamed from: getTransformOrigin-SzJe1aQ, reason: not valid java name */
    public final long m5580getTransformOriginSzJe1aQ() {
        return this.b;
    }

    public int hashCode() {
        return (((Float.hashCode(this.a) * 31) + f.m624hashCodeimpl(this.b)) * 31) + this.c.hashCode();
    }

    @dza
    public String toString() {
        return "Scale(scale=" + this.a + ", transformOrigin=" + ((Object) f.m625toStringimpl(this.b)) + ", animationSpec=" + this.c + ')';
    }

    private z3e(float f, long j, dl5<Float> dl5Var) {
        this.a = f;
        this.b = j;
        this.c = dl5Var;
    }
}
