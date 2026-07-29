package defpackage;

/* JADX INFO: loaded from: classes.dex */
@ddf(parameters = 1)
public final class f0h implements u89 {
    public static final int b = 0;

    @dza
    public final bff<Long> a;

    public f0h(@dza bff<Long> bffVar) {
        this.a = bffVar;
    }

    @Override // defpackage.u89
    public long getLongValue() {
        return this.a.getValue().longValue();
    }

    @dza
    public String toString() {
        return "UnboxedLongState(baseState=" + this.a + ")@" + hashCode();
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // defpackage.u89, defpackage.bff
    @dza
    public Long getValue() {
        return this.a.getValue();
    }
}
