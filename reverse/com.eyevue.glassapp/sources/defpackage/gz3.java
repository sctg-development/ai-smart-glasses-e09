package defpackage;

/* JADX INFO: loaded from: classes.dex */
@p9f({"SMAP\nAndroidDensity.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AndroidDensity.android.kt\nandroidx/compose/ui/unit/DensityWithConverter\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,57:1\n1#2:58\n*E\n"})
public final class gz3 implements cz3 {
    public final float a;
    public final float b;

    @dza
    public final id6 c;

    public gz3(float f, float f2, @dza id6 id6Var) {
        this.a = f;
        this.b = f2;
        this.c = id6Var;
    }

    private final id6 component3() {
        return this.c;
    }

    public static /* synthetic */ gz3 copy$default(gz3 gz3Var, float f, float f2, id6 id6Var, int i, Object obj) {
        if ((i & 1) != 0) {
            f = gz3Var.a;
        }
        if ((i & 2) != 0) {
            f2 = gz3Var.b;
        }
        if ((i & 4) != 0) {
            id6Var = gz3Var.c;
        }
        return gz3Var.copy(f, f2, id6Var);
    }

    public final float component1() {
        return this.a;
    }

    public final float component2() {
        return this.b;
    }

    @dza
    public final gz3 copy(float f, float f2, @dza id6 id6Var) {
        return new gz3(f, f2, id6Var);
    }

    public boolean equals(@k1b Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof gz3)) {
            return false;
        }
        gz3 gz3Var = (gz3) obj;
        return Float.compare(this.a, gz3Var.a) == 0 && Float.compare(this.b, gz3Var.b) == 0 && t08.areEqual(this.c, gz3Var.c);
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
        return (((Float.hashCode(this.a) * 31) + Float.hashCode(this.b)) * 31) + this.c.hashCode();
    }

    @Override // defpackage.ld6
    /* JADX INFO: renamed from: toDp-GaN1DYA */
    public float mo643toDpGaN1DYA(long j) {
        if (f7g.m1773equalsimpl0(d7g.m1255getTypeUIouoOA(j), f7g.b.m1778getSpUIouoOA())) {
            return yf4.m5426constructorimpl(this.c.convertSpToDp(d7g.m1256getValueimpl(j)));
        }
        throw new IllegalStateException("Only Sp can convert to Px");
    }

    @Override // defpackage.ld6
    /* JADX INFO: renamed from: toSp-0xMU5do */
    public long mo650toSp0xMU5do(float f) {
        return e7g.getSp(this.c.convertDpToSp(f));
    }

    @dza
    public String toString() {
        return "DensityWithConverter(density=" + this.a + ", fontScale=" + this.b + ", converter=" + this.c + ')';
    }
}
