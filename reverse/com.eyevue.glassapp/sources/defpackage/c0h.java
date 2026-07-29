package defpackage;

/* JADX INFO: loaded from: classes.dex */
@ddf(parameters = 1)
public final class c0h implements pd4 {
    public static final int b = 0;

    @dza
    public final bff<Double> a;

    public c0h(@dza bff<Double> bffVar) {
        this.a = bffVar;
    }

    @Override // defpackage.pd4
    public double getDoubleValue() {
        return this.a.getValue().doubleValue();
    }

    @dza
    public String toString() {
        return "UnboxedDoubleState(baseState=" + this.a + ")@" + hashCode();
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // defpackage.pd4, defpackage.bff
    @dza
    public Double getValue() {
        return this.a.getValue();
    }
}
