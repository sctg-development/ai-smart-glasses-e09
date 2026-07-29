package defpackage;

/* JADX INFO: loaded from: classes7.dex */
public final class js1<T> extends is1<T, T> {
    public /* synthetic */ js1(iu5 iu5Var, y03 y03Var, int i, pe1 pe1Var, int i2, oo3 oo3Var) {
        this(iu5Var, (i2 & 2) != 0 ? tr4.a : y03Var, (i2 & 4) != 0 ? -3 : i, (i2 & 8) != 0 ? pe1.SUSPEND : pe1Var);
    }

    @Override // defpackage.es1
    @dza
    public es1<T> d(@dza y03 y03Var, int i, @dza pe1 pe1Var) {
        return new js1(this.d, y03Var, i, pe1Var);
    }

    @Override // defpackage.es1
    @dza
    public iu5<T> dropChannelOperators() {
        return (iu5<T>) this.d;
    }

    /* JADX WARN: Type inference incomplete: some casts might be missing */
    @Override // defpackage.is1
    @k1b
    public Object g(@dza dv5<? super T> dv5Var, @dza uy2<? super u1h> uy2Var) {
        Object objCollect = this.d.collect((dv5<? super S>) dv5Var, uy2Var);
        return objCollect == w08.getCOROUTINE_SUSPENDED() ? objCollect : u1h.a;
    }

    public js1(@dza iu5<? extends T> iu5Var, @dza y03 y03Var, int i, @dza pe1 pe1Var) {
        super(iu5Var, y03Var, i, pe1Var);
    }
}
