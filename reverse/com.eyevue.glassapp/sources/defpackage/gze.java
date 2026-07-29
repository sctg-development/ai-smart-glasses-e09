package defpackage;

/* JADX INFO: loaded from: classes6.dex */
public final class gze<T> extends pxe<T> {
    public final o2f<T> a;
    public final su2<? super T> b;

    public final class a implements m1f<T> {
        public final m1f<? super T> a;

        public a(m1f<? super T> m1fVar) {
            this.a = m1fVar;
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
                gze.this.b.accept(t);
                this.a.onSuccess(t);
            } catch (Throwable th) {
                ez4.throwIfFatal(th);
                this.a.onError(th);
            }
        }
    }

    public gze(o2f<T> o2fVar, su2<? super T> su2Var) {
        this.a = o2fVar;
        this.b = su2Var;
    }

    @Override // defpackage.pxe
    public void subscribeActual(m1f<? super T> m1fVar) {
        this.a.subscribe(new a(m1fVar));
    }
}
