package defpackage;

/* JADX INFO: loaded from: classes.dex */
@ddf(parameters = 0)
public final class nq8<T> implements pah<T> {
    public static final int b = 8;

    @dza
    public final kk8 a;

    public nq8(@dza dm6<? extends T> dm6Var) {
        this.a = mm8.lazy(dm6Var);
    }

    private final T getCurrent() {
        return (T) this.a.getValue();
    }

    @Override // defpackage.pah
    public T readValue(@dza r9c r9cVar) {
        return getCurrent();
    }

    @Override // defpackage.pah
    @dza
    public yzc<T> toProvided(@dza qn2<T> qn2Var) {
        qm2.composeRuntimeError("Cannot produce a provider from a lazy value holder");
        throw new bg8();
    }
}
