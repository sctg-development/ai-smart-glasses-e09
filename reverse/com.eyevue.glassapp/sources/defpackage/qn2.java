package defpackage;

/* JADX INFO: loaded from: classes.dex */
@edf
public abstract class qn2<T> {
    public static final int b = 0;

    @dza
    public final pah<T> a;

    public /* synthetic */ qn2(dm6 dm6Var, oo3 oo3Var) {
        this(dm6Var);
    }

    public static /* synthetic */ void getCurrent$annotations() {
    }

    @fb8(name = "getCurrent")
    @q8d
    @rk2
    public final T getCurrent(@k1b jm2 jm2Var, int i) {
        return (T) jm2Var.consume(this);
    }

    @dza
    public pah<T> getDefaultValueHolder$runtime_release() {
        return this.a;
    }

    @dza
    public abstract pah<T> updatedStateOf$runtime_release(@dza yzc<T> yzcVar, @k1b pah<T> pahVar);

    private qn2(dm6<? extends T> dm6Var) {
        this.a = new nq8(dm6Var);
    }
}
