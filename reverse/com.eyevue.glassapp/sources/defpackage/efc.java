package defpackage;

/* JADX INFO: loaded from: classes.dex */
@bk7
@p9f({"SMAP\nPlaceholder.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Placeholder.kt\nandroidx/compose/ui/text/Placeholder\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,137:1\n1#2:138\n*E\n"})
public final class efc {
    public static final int d = 0;
    public final long a;
    public final long b;
    public final int c;

    public /* synthetic */ efc(long j, long j2, int i, oo3 oo3Var) {
        this(j, j2, i);
    }

    /* JADX INFO: renamed from: copy-K8Q-__8$default, reason: not valid java name */
    public static /* synthetic */ efc m1676copyK8Q__8$default(efc efcVar, long j, long j2, int i, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            j = efcVar.a;
        }
        long j3 = j;
        if ((i2 & 2) != 0) {
            j2 = efcVar.b;
        }
        long j4 = j2;
        if ((i2 & 4) != 0) {
            i = efcVar.c;
        }
        return efcVar.m1677copyK8Q__8(j3, j4, i);
    }

    @dza
    /* JADX INFO: renamed from: copy-K8Q-__8, reason: not valid java name */
    public final efc m1677copyK8Q__8(long j, long j2, int i) {
        return new efc(j, j2, i, null);
    }

    public boolean equals(@k1b Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof efc)) {
            return false;
        }
        efc efcVar = (efc) obj;
        return d7g.m1253equalsimpl0(this.a, efcVar.a) && d7g.m1253equalsimpl0(this.b, efcVar.b) && lfc.m3065equalsimpl0(this.c, efcVar.c);
    }

    /* JADX INFO: renamed from: getHeight-XSAIIZE, reason: not valid java name */
    public final long m1678getHeightXSAIIZE() {
        return this.b;
    }

    /* JADX INFO: renamed from: getPlaceholderVerticalAlign-J6kI3mc, reason: not valid java name */
    public final int m1679getPlaceholderVerticalAlignJ6kI3mc() {
        return this.c;
    }

    /* JADX INFO: renamed from: getWidth-XSAIIZE, reason: not valid java name */
    public final long m1680getWidthXSAIIZE() {
        return this.a;
    }

    public int hashCode() {
        return (((d7g.m1257hashCodeimpl(this.a) * 31) + d7g.m1257hashCodeimpl(this.b)) * 31) + lfc.m3066hashCodeimpl(this.c);
    }

    @dza
    public String toString() {
        return "Placeholder(width=" + ((Object) d7g.m1263toStringimpl(this.a)) + ", height=" + ((Object) d7g.m1263toStringimpl(this.b)) + ", placeholderVerticalAlign=" + ((Object) lfc.m3067toStringimpl(this.c)) + ')';
    }

    private efc(long j, long j2, int i) {
        this.a = j;
        this.b = j2;
        this.c = i;
        if (e7g.m1565isUnspecifiedR2X_6o(j)) {
            throw new IllegalArgumentException("width cannot be TextUnit.Unspecified");
        }
        if (e7g.m1565isUnspecifiedR2X_6o(j2)) {
            throw new IllegalArgumentException("height cannot be TextUnit.Unspecified");
        }
    }
}
