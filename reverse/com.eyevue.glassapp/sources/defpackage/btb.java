package defpackage;

import androidx.compose.foundation.layout.y;

/* JADX INFO: loaded from: classes.dex */
@edf
@u55
public final class btb {
    public static final int c = 0;
    public final long a;

    @dza
    public final cub b;

    public /* synthetic */ btb(long j, cub cubVar, oo3 oo3Var) {
        this(j, cubVar);
    }

    public boolean equals(@k1b Object obj) {
        if (this == obj) {
            return true;
        }
        if (!t08.areEqual(btb.class, obj != null ? obj.getClass() : null)) {
            return false;
        }
        t08.checkNotNull(obj, "null cannot be cast to non-null type androidx.compose.foundation.OverscrollConfiguration");
        btb btbVar = (btb) obj;
        return e92.m1585equalsimpl0(this.a, btbVar.a) && t08.areEqual(this.b, btbVar.b);
    }

    @dza
    public final cub getDrawPadding() {
        return this.b;
    }

    /* JADX INFO: renamed from: getGlowColor-0d7_KjU, reason: not valid java name */
    public final long m942getGlowColor0d7_KjU() {
        return this.a;
    }

    public int hashCode() {
        return (e92.m1591hashCodeimpl(this.a) * 31) + this.b.hashCode();
    }

    @dza
    public String toString() {
        return "OverscrollConfiguration(glowColor=" + ((Object) e92.m1592toStringimpl(this.a)) + ", drawPadding=" + this.b + ')';
    }

    private btb(long j, cub cubVar) {
        this.a = j;
        this.b = cubVar;
    }

    public /* synthetic */ btb(long j, cub cubVar, int i, oo3 oo3Var) {
        this((i & 1) != 0 ? p92.Color(4284900966L) : j, (i & 2) != 0 ? y.m422PaddingValuesYgX7TsA$default(0.0f, 0.0f, 3, null) : cubVar, null);
    }
}
