package defpackage;

/* JADX INFO: loaded from: classes.dex */
@ddf(parameters = 2)
public final class zo2<T> extends uzc<T> {
    public static final int e = 0;

    @dza
    public final ap2<T> d;

    public static final class a extends ah8 implements dm6<T> {
        public static final a a = new a();

        public a() {
            super(0);
        }

        @Override // defpackage.dm6
        public final T invoke() {
            qm2.composeRuntimeError("Unexpected call to default provider");
            throw new bg8();
        }
    }

    public zo2(@dza gm6<? super rn2, ? extends T> gm6Var) {
        super(a.a);
        this.d = new ap2<>(gm6Var);
    }

    @Override // defpackage.uzc
    @dza
    public yzc<T> defaultProvidedValue$runtime_release(T t) {
        return new yzc<>(this, t, t == null, null, null, null, true);
    }

    @Override // defpackage.qn2
    @dza
    public ap2<T> getDefaultValueHolder$runtime_release() {
        return this.d;
    }
}
