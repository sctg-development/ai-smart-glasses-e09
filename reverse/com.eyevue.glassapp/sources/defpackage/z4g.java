package defpackage;

/* JADX INFO: loaded from: classes.dex */
@ddf(parameters = 0)
public final class z4g {
    public static final int b = 8;

    @dza
    public final ec9<dl1, d5g> a;

    public z4g() {
        this(0, 1, null);
    }

    @k1b
    public final d5g get(@dza c5g c5gVar) {
        d5g d5gVar = this.a.get(new dl1(c5gVar));
        if (d5gVar == null || d5gVar.getMultiParagraph().getIntrinsics().getHasStaleResolvedFonts()) {
            return null;
        }
        return d5gVar;
    }

    @k1b
    public final d5g put(@dza c5g c5gVar, @dza d5g d5gVar) {
        return this.a.put(new dl1(c5gVar), d5gVar);
    }

    @k1b
    public final d5g remove(@dza c5g c5gVar) {
        return this.a.remove(new dl1(c5gVar));
    }

    public z4g(int i) {
        this.a = new ec9<>(i);
    }

    public /* synthetic */ z4g(int i, int i2, oo3 oo3Var) {
        this((i2 & 1) != 0 ? s5g.a : i);
    }
}
