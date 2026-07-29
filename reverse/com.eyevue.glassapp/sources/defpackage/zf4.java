package defpackage;

/* JADX INFO: loaded from: classes.dex */
@p9f({"SMAP\nCornerSize.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CornerSize.kt\nandroidx/compose/foundation/shape/DpCornerSize\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,122:1\n1#2:123\n*E\n"})
public final class zf4 implements s03, is7 {
    public final float a;

    public /* synthetic */ zf4(float f, oo3 oo3Var) {
        this(f);
    }

    /* JADX INFO: renamed from: component1-D9Ej5fM, reason: not valid java name */
    private final float m5613component1D9Ej5fM() {
        return this.a;
    }

    /* JADX INFO: renamed from: copy-0680j_4$default, reason: not valid java name */
    public static /* synthetic */ zf4 m5614copy0680j_4$default(zf4 zf4Var, float f, int i, Object obj) {
        if ((i & 1) != 0) {
            f = zf4Var.a;
        }
        return zf4Var.m5615copy0680j_4(f);
    }

    @dza
    /* JADX INFO: renamed from: copy-0680j_4, reason: not valid java name */
    public final zf4 m5615copy0680j_4(float f) {
        return new zf4(f, null);
    }

    public boolean equals(@k1b Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof zf4) && yf4.m5431equalsimpl0(this.a, ((zf4) obj).a);
    }

    @Override // defpackage.is7
    public /* bridge */ /* synthetic */ Object getValueOverride() {
        return yf4.m5424boximpl(m5616getValueOverrideD9Ej5fM());
    }

    /* JADX INFO: renamed from: getValueOverride-D9Ej5fM, reason: not valid java name */
    public float m5616getValueOverrideD9Ej5fM() {
        return this.a;
    }

    public int hashCode() {
        return yf4.m5432hashCodeimpl(this.a);
    }

    @Override // defpackage.s03
    /* JADX INFO: renamed from: toPx-TmRCtEA */
    public float mo3916toPxTmRCtEA(long j, @dza cz3 cz3Var) {
        return cz3Var.mo648toPx0680j_4(this.a);
    }

    @dza
    public String toString() {
        return "CornerSize(size = " + this.a + ".dp)";
    }

    private zf4(float f) {
        this.a = f;
    }
}
