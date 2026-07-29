package defpackage;

/* JADX INFO: loaded from: classes.dex */
@ddf(parameters = 1)
public final class rs implements ngc {
    public static final int c = 0;
    public final int b;

    public rs(int i) {
        this.b = i;
    }

    private final int component1() {
        return this.b;
    }

    public static /* synthetic */ rs copy$default(rs rsVar, int i, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = rsVar.b;
        }
        return rsVar.copy(i);
    }

    @dza
    public final rs copy(int i) {
        return new rs(i);
    }

    public boolean equals(@k1b Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof rs) && this.b == ((rs) obj).b;
    }

    public int hashCode() {
        return Integer.hashCode(this.b);
    }

    @Override // defpackage.ngc
    @dza
    public rd6 interceptFontWeight(@dza rd6 rd6Var) {
        int i = this.b;
        return (i == 0 || i == Integer.MAX_VALUE) ? rd6Var : new rd6(y6d.coerceIn(rd6Var.getWeight() + this.b, 1, 1000));
    }

    @dza
    public String toString() {
        return "AndroidFontResolveInterceptor(fontWeightAdjustment=" + this.b + ')';
    }
}
