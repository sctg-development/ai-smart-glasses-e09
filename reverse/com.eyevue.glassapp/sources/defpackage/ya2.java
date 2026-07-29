package defpackage;

/* JADX INFO: loaded from: classes.dex */
@p9f({"SMAP\nTextForegroundStyle.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TextForegroundStyle.kt\nandroidx/compose/ui/text/style/ColorStyle\n+ 2 Color.kt\nandroidx/compose/ui/graphics/ColorKt\n*L\n1#1,149:1\n696#2:150\n*S KotlinDebug\n*F\n+ 1 TextForegroundStyle.kt\nandroidx/compose/ui/text/style/ColorStyle\n*L\n94#1:150\n*E\n"})
public final class ya2 implements x3g {
    public final long b;

    public /* synthetic */ ya2(long j, oo3 oo3Var) {
        this(j);
    }

    /* JADX INFO: renamed from: copy-8_81llA$default, reason: not valid java name */
    public static /* synthetic */ ya2 m5386copy8_81llA$default(ya2 ya2Var, long j, int i, Object obj) {
        if ((i & 1) != 0) {
            j = ya2Var.b;
        }
        return ya2Var.m5388copy8_81llA(j);
    }

    /* JADX INFO: renamed from: component1-0d7_KjU, reason: not valid java name */
    public final long m5387component10d7_KjU() {
        return this.b;
    }

    @dza
    /* JADX INFO: renamed from: copy-8_81llA, reason: not valid java name */
    public final ya2 m5388copy8_81llA(long j) {
        return new ya2(j, null);
    }

    public boolean equals(@k1b Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof ya2) && e92.m1585equalsimpl0(this.b, ((ya2) obj).b);
    }

    @Override // defpackage.x3g
    public float getAlpha() {
        return e92.m1586getAlphaimpl(mo4488getColor0d7_KjU());
    }

    @Override // defpackage.x3g
    @k1b
    public qc1 getBrush() {
        return null;
    }

    @Override // defpackage.x3g
    /* JADX INFO: renamed from: getColor-0d7_KjU */
    public long mo4488getColor0d7_KjU() {
        return this.b;
    }

    /* JADX INFO: renamed from: getValue-0d7_KjU, reason: not valid java name */
    public final long m5389getValue0d7_KjU() {
        return this.b;
    }

    public int hashCode() {
        return e92.m1591hashCodeimpl(this.b);
    }

    @dza
    public String toString() {
        return "ColorStyle(value=" + ((Object) e92.m1592toStringimpl(this.b)) + ')';
    }

    private ya2(long j) {
        this.b = j;
        if (j == 16) {
            throw new IllegalArgumentException("ColorStyle value must be specified, use TextForegroundStyle.Unspecified instead.");
        }
    }
}
