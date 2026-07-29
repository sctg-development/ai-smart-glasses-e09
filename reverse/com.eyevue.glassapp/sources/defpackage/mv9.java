package defpackage;

/* JADX INFO: loaded from: classes6.dex */
public final class mv9<T, R> extends c3<T, R> {
    public final jw9<? extends R, ? super T> b;

    public mv9(ow9<T> ow9Var, jw9<? extends R, ? super T> jw9Var) {
        super(ow9Var);
        this.b = jw9Var;
    }

    @Override // defpackage.gr9
    public void subscribeActual(zv9<? super R> zv9Var) {
        try {
            this.a.subscribe((zv9) d3b.requireNonNull(this.b.apply(zv9Var), "The operator returned a null MaybeObserver"));
        } catch (Throwable th) {
            ez4.throwIfFatal(th);
            vr4.error(th, zv9Var);
        }
    }
}
