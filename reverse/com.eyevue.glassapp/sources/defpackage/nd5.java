package defpackage;

/* JADX INFO: loaded from: classes.dex */
@bk7
public final class nd5 {
    public static final int c = 0;
    public final float a;

    @dza
    public final dl5<Float> b;

    public nd5(float f, @dza dl5<Float> dl5Var) {
        this.a = f;
        this.b = dl5Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ nd5 copy$default(nd5 nd5Var, float f, dl5 dl5Var, int i, Object obj) {
        if ((i & 1) != 0) {
            f = nd5Var.a;
        }
        if ((i & 2) != 0) {
            dl5Var = nd5Var.b;
        }
        return nd5Var.copy(f, dl5Var);
    }

    public final float component1() {
        return this.a;
    }

    @dza
    public final dl5<Float> component2() {
        return this.b;
    }

    @dza
    public final nd5 copy(float f, @dza dl5<Float> dl5Var) {
        return new nd5(f, dl5Var);
    }

    public boolean equals(@k1b Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof nd5)) {
            return false;
        }
        nd5 nd5Var = (nd5) obj;
        return Float.compare(this.a, nd5Var.a) == 0 && t08.areEqual(this.b, nd5Var.b);
    }

    public final float getAlpha() {
        return this.a;
    }

    @dza
    public final dl5<Float> getAnimationSpec() {
        return this.b;
    }

    public int hashCode() {
        return (Float.hashCode(this.a) * 31) + this.b.hashCode();
    }

    @dza
    public String toString() {
        return "Fade(alpha=" + this.a + ", animationSpec=" + this.b + ')';
    }
}
