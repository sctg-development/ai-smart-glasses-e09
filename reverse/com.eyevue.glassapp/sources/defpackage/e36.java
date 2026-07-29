package defpackage;

/* JADX INFO: loaded from: classes6.dex */
public final class e36<T> extends gr9<T> {
    public final p1d<T> a;

    public static final class a<T> implements v76<T>, p84 {
        public final zv9<? super T> a;
        public vof b;
        public T c;

        public a(zv9<? super T> zv9Var) {
            this.a = zv9Var;
        }

        @Override // defpackage.p84
        public void dispose() {
            this.b.cancel();
            this.b = cpf.CANCELLED;
        }

        @Override // defpackage.p84
        public boolean isDisposed() {
            return this.b == cpf.CANCELLED;
        }

        @Override // defpackage.oof
        public void onComplete() {
            this.b = cpf.CANCELLED;
            T t = this.c;
            if (t == null) {
                this.a.onComplete();
            } else {
                this.c = null;
                this.a.onSuccess(t);
            }
        }

        @Override // defpackage.oof
        public void onError(Throwable th) {
            this.b = cpf.CANCELLED;
            this.c = null;
            this.a.onError(th);
        }

        @Override // defpackage.oof
        public void onNext(T t) {
            this.c = t;
        }

        @Override // defpackage.v76, defpackage.oof
        public void onSubscribe(vof vofVar) {
            if (cpf.validate(this.b, vofVar)) {
                this.b = vofVar;
                this.a.onSubscribe(this);
                vofVar.request(Long.MAX_VALUE);
            }
        }
    }

    public e36(p1d<T> p1dVar) {
        this.a = p1dVar;
    }

    @Override // defpackage.gr9
    public void subscribeActual(zv9<? super T> zv9Var) {
        this.a.subscribe(new a(zv9Var));
    }
}
