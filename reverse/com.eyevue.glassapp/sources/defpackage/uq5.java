package defpackage;

/* JADX INFO: loaded from: classes.dex */
@bk7
@p9f({"SMAP\nWindowInsets.kt\nKotlin\n*S Kotlin\n*F\n+ 1 WindowInsets.kt\nandroidx/compose/foundation/layout/FixedDpInsets\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,748:1\n1#2:749\n*E\n"})
public final class uq5 implements ysh {
    public final float b;
    public final float c;
    public final float d;
    public final float e;

    public /* synthetic */ uq5(float f, float f2, float f3, float f4, oo3 oo3Var) {
        this(f, f2, f3, f4);
    }

    public boolean equals(@k1b Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof uq5)) {
            return false;
        }
        uq5 uq5Var = (uq5) obj;
        return yf4.m5431equalsimpl0(this.b, uq5Var.b) && yf4.m5431equalsimpl0(this.c, uq5Var.c) && yf4.m5431equalsimpl0(this.d, uq5Var.d) && yf4.m5431equalsimpl0(this.e, uq5Var.e);
    }

    @Override // defpackage.ysh
    public int getBottom(@dza cz3 cz3Var) {
        return cz3Var.mo642roundToPx0680j_4(this.e);
    }

    @Override // defpackage.ysh
    public int getLeft(@dza cz3 cz3Var, @dza ti8 ti8Var) {
        return cz3Var.mo642roundToPx0680j_4(this.b);
    }

    @Override // defpackage.ysh
    public int getRight(@dza cz3 cz3Var, @dza ti8 ti8Var) {
        return cz3Var.mo642roundToPx0680j_4(this.d);
    }

    @Override // defpackage.ysh
    public int getTop(@dza cz3 cz3Var) {
        return cz3Var.mo642roundToPx0680j_4(this.c);
    }

    public int hashCode() {
        return (((((yf4.m5432hashCodeimpl(this.b) * 31) + yf4.m5432hashCodeimpl(this.c)) * 31) + yf4.m5432hashCodeimpl(this.d)) * 31) + yf4.m5432hashCodeimpl(this.e);
    }

    @dza
    public String toString() {
        return "Insets(left=" + ((Object) yf4.m5437toStringimpl(this.b)) + ", top=" + ((Object) yf4.m5437toStringimpl(this.c)) + ", right=" + ((Object) yf4.m5437toStringimpl(this.d)) + ", bottom=" + ((Object) yf4.m5437toStringimpl(this.e)) + ')';
    }

    private uq5(float f, float f2, float f3, float f4) {
        this.b = f;
        this.c = f2;
        this.d = f3;
        this.e = f4;
    }
}
