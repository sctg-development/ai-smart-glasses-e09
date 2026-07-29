package defpackage;

/* JADX INFO: loaded from: classes.dex */
@ddf(parameters = 2)
public final class vm4<T> extends uzc<T> {
    public static final int e = 0;

    @dza
    public final h7f<T> d;

    public vm4(@dza h7f<T> h7fVar, @dza dm6<? extends T> dm6Var) {
        super(dm6Var);
        this.d = h7fVar;
    }

    @Override // defpackage.uzc
    @dza
    public yzc<T> defaultProvidedValue$runtime_release(T t) {
        return new yzc<>(this, t, t == null, this.d, null, null, true);
    }
}
