package defpackage;

/* JADX INFO: loaded from: classes.dex */
@ddf(parameters = 1)
public final class d0h implements pt5 {
    public static final int b = 0;

    @dza
    public final bff<Float> a;

    public d0h(@dza bff<Float> bffVar) {
        this.a = bffVar;
    }

    @Override // defpackage.pt5
    public float getFloatValue() {
        return this.a.getValue().floatValue();
    }

    @dza
    public String toString() {
        return "UnboxedFloatState(baseState=" + this.a + ")@" + hashCode();
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // defpackage.pt5, defpackage.bff
    @dza
    public Float getValue() {
        return this.a.getValue();
    }
}
