package defpackage;

/* JADX INFO: loaded from: classes6.dex */
public final class odb<T> extends gr9<T> {
    public final eeb<T> a;

    public static final class a<T> implements vgb<T>, p84 {
        public final zv9<? super T> a;
        public p84 b;
        public T c;
        public boolean d;

        public a(zv9<? super T> zv9Var) {
            this.a = zv9Var;
        }

        @Override // defpackage.p84
        public void dispose() {
            this.b.dispose();
        }

        @Override // defpackage.p84
        public boolean isDisposed() {
            return this.b.isDisposed();
        }

        @Override // defpackage.vgb, defpackage.zv9, defpackage.nh2
        public void onComplete() {
            if (this.d) {
                return;
            }
            this.d = true;
            T t = this.c;
            this.c = null;
            if (t == null) {
                this.a.onComplete();
            } else {
                this.a.onSuccess(t);
            }
        }

        @Override // defpackage.vgb, defpackage.zv9, defpackage.m1f, defpackage.nh2
        public void onError(Throwable th) {
            if (this.d) {
                exd.onError(th);
            } else {
                this.d = true;
                this.a.onError(th);
            }
        }

        @Override // defpackage.vgb
        public void onNext(T t) {
            if (this.d) {
                return;
            }
            if (this.c == null) {
                this.c = t;
                return;
            }
            this.d = true;
            this.b.dispose();
            this.a.onError(new IllegalArgumentException("Sequence contains more than one element!"));
        }

        @Override // defpackage.vgb, defpackage.zv9, defpackage.m1f, defpackage.nh2
        public void onSubscribe(p84 p84Var) {
            if (d94.validate(this.b, p84Var)) {
                this.b = p84Var;
                this.a.onSubscribe(this);
            }
        }
    }

    public odb(eeb<T> eebVar) {
        this.a = eebVar;
    }

    @Override // defpackage.gr9
    public void subscribeActual(zv9<? super T> zv9Var) {
        this.a.subscribe(new a(zv9Var));
    }
}
