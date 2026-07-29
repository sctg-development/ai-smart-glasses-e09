package defpackage;

/* JADX INFO: loaded from: classes.dex */
@ddf(parameters = 1)
public final class e0h implements cv7 {
    public static final int b = 0;

    @dza
    public final bff<Integer> a;

    public e0h(@dza bff<Integer> bffVar) {
        this.a = bffVar;
    }

    @Override // defpackage.cv7
    public int getIntValue() {
        return this.a.getValue().intValue();
    }

    @dza
    public String toString() {
        return "UnboxedIntState(baseState=" + this.a + ")@" + hashCode();
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // defpackage.cv7, defpackage.bff
    @dza
    public Integer getValue() {
        return this.a.getValue();
    }
}
