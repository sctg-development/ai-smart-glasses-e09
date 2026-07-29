package defpackage;

/* JADX INFO: loaded from: classes.dex */
@ddf(parameters = 1)
@p9f({"SMAP\nPagerSnapDistance.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PagerSnapDistance.kt\nandroidx/compose/foundation/pager/PagerSnapDistanceMaxPages\n+ 2 PagerSnapDistance.kt\nandroidx/compose/foundation/pager/PagerSnapDistanceKt\n*L\n1#1,109:1\n105#2,4:110\n*S KotlinDebug\n*F\n+ 1 PagerSnapDistance.kt\nandroidx/compose/foundation/pager/PagerSnapDistanceMaxPages\n*L\n78#1:110,4\n*E\n"})
public final class ivb implements gvb {
    public static final int c = 0;
    public final int b;

    public ivb(int i) {
        this.b = i;
    }

    @Override // defpackage.gvb
    public int calculateTargetPage(int i, int i2, float f, int i3, int i4) {
        long j = i;
        return y6d.coerceIn(i2, (int) y6d.coerceAtLeast(j - ((long) this.b), 0L), (int) y6d.coerceAtMost(j + ((long) this.b), 2147483647L));
    }

    public boolean equals(@k1b Object obj) {
        return (obj instanceof ivb) && this.b == ((ivb) obj).b;
    }

    public int hashCode() {
        return Integer.hashCode(this.b);
    }
}
