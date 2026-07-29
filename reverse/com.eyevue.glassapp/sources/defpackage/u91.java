package defpackage;

/* JADX INFO: loaded from: classes.dex */
@bk7
public final class u91 {
    public static final int c = 0;
    public final float a;

    @dza
    public final qc1 b;

    public /* synthetic */ u91(float f, qc1 qc1Var, oo3 oo3Var) {
        this(f, qc1Var);
    }

    /* JADX INFO: renamed from: copy-D5KLDUw$default, reason: not valid java name */
    public static /* synthetic */ u91 m4634copyD5KLDUw$default(u91 u91Var, float f, qc1 qc1Var, int i, Object obj) {
        if ((i & 1) != 0) {
            f = u91Var.a;
        }
        if ((i & 2) != 0) {
            qc1Var = u91Var.b;
        }
        return u91Var.m4635copyD5KLDUw(f, qc1Var);
    }

    @dza
    /* JADX INFO: renamed from: copy-D5KLDUw, reason: not valid java name */
    public final u91 m4635copyD5KLDUw(float f, @dza qc1 qc1Var) {
        return new u91(f, qc1Var, null);
    }

    public boolean equals(@k1b Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof u91)) {
            return false;
        }
        u91 u91Var = (u91) obj;
        return yf4.m5431equalsimpl0(this.a, u91Var.a) && t08.areEqual(this.b, u91Var.b);
    }

    @dza
    public final qc1 getBrush() {
        return this.b;
    }

    /* JADX INFO: renamed from: getWidth-D9Ej5fM, reason: not valid java name */
    public final float m4636getWidthD9Ej5fM() {
        return this.a;
    }

    public int hashCode() {
        return (yf4.m5432hashCodeimpl(this.a) * 31) + this.b.hashCode();
    }

    @dza
    public String toString() {
        return "BorderStroke(width=" + ((Object) yf4.m5437toStringimpl(this.a)) + ", brush=" + this.b + ')';
    }

    private u91(float f, qc1 qc1Var) {
        this.a = f;
        this.b = qc1Var;
    }
}
