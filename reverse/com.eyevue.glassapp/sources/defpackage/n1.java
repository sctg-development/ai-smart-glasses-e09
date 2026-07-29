package defpackage;

/* JADX INFO: loaded from: classes6.dex */
public abstract class n1<T, R> extends ww5<R> implements w47<T> {
    public final ww5<T> b;

    public n1(ww5<T> ww5Var) {
        this.b = (ww5) d3b.requireNonNull(ww5Var, "source is null");
    }

    @Override // defpackage.w47
    public final p1d<T> source() {
        return this.b;
    }
}
