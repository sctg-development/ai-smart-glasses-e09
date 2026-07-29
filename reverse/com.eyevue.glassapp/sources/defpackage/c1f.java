package defpackage;

/* JADX INFO: loaded from: classes6.dex */
public final class c1f<T, R> extends pxe<R> {
    public final o2f<? extends T> a;
    public final fm6<? super T, ? extends R> b;

    public static final class a<T, R> implements m1f<T> {
        public final m1f<? super R> a;
        public final fm6<? super T, ? extends R> b;

        public a(m1f<? super R> m1fVar, fm6<? super T, ? extends R> fm6Var) {
            this.a = m1fVar;
            this.b = fm6Var;
        }

        @Override // defpackage.m1f, defpackage.nh2
        public void onError(Throwable th) {
            this.a.onError(th);
        }

        @Override // defpackage.m1f, defpackage.nh2
        public void onSubscribe(p84 p84Var) {
            this.a.onSubscribe(p84Var);
        }

        @Override // defpackage.m1f
        public void onSuccess(T t) {
            try {
                this.a.onSuccess(d3b.requireNonNull(this.b.apply(t), "The mapper function returned a null value."));
            } catch (Throwable th) {
                ez4.throwIfFatal(th);
                onError(th);
            }
        }
    }

    public c1f(o2f<? extends T> o2fVar, fm6<? super T, ? extends R> fm6Var) {
        this.a = o2fVar;
        this.b = fm6Var;
    }

    @Override // defpackage.pxe
    public void subscribeActual(m1f<? super R> m1fVar) {
        this.a.subscribe(new a(m1fVar, this.b));
    }
}
