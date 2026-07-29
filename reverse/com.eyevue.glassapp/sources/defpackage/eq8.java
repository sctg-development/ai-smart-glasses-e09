package defpackage;

/* JADX INFO: loaded from: classes.dex */
@ddf(parameters = 0)
public final class eq8 {
    public static final int b = 8;

    @dza
    public final d08<fp8> a;

    public eq8(@dza d08<fp8> d08Var) {
        this.a = d08Var;
    }

    @dza
    public final d08<fp8> getIntervals() {
        return this.a;
    }

    public final boolean isFullSpan(int i) {
        if (i < 0 || i >= this.a.getSize()) {
            return false;
        }
        d08.a<fp8> aVar = this.a.get(i);
        gm6<Integer, pdf> span = aVar.getValue().getSpan();
        return span != null && span.invoke(Integer.valueOf(i - aVar.getStartIndex())) == pdf.b.getFullLine();
    }
}
