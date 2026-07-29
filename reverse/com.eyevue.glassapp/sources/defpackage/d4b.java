package defpackage;

/* JADX INFO: loaded from: classes6.dex */
public final class d4b<T> extends x3<T, Boolean> {
    public final sqc<? super T> b;

    public static final class a<T> implements vgb<T>, p84 {
        public final vgb<? super Boolean> a;
        public final sqc<? super T> b;
        public p84 c;
        public boolean d;

        public a(vgb<? super Boolean> vgbVar, sqc<? super T> sqcVar) {
            this.a = vgbVar;
            this.b = sqcVar;
        }

        @Override // defpackage.p84
        public void dispose() {
            this.c.dispose();
        }

        @Override // defpackage.p84
        public boolean isDisposed() {
            return this.c.isDisposed();
        }

        @Override // defpackage.vgb, defpackage.zv9, defpackage.nh2
        public void onComplete() {
            if (this.d) {
                return;
            }
            this.d = true;
            this.a.onNext(Boolean.TRUE);
            this.a.onComplete();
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
            try {
                if (this.b.test(t)) {
                    return;
                }
                this.d = true;
                this.c.dispose();
                this.a.onNext(Boolean.FALSE);
                this.a.onComplete();
            } catch (Throwable th) {
                ez4.throwIfFatal(th);
                this.c.dispose();
                onError(th);
            }
        }

        @Override // defpackage.vgb, defpackage.zv9, defpackage.m1f, defpackage.nh2
        public void onSubscribe(p84 p84Var) {
            if (d94.validate(this.c, p84Var)) {
                this.c = p84Var;
                this.a.onSubscribe(this);
            }
        }
    }

    public d4b(eeb<T> eebVar, sqc<? super T> sqcVar) {
        super(eebVar);
        this.b = sqcVar;
    }

    @Override // io.reactivex.Observable
    public void subscribeActual(vgb<? super Boolean> vgbVar) {
        this.a.subscribe(new a(vgbVar, this.b));
    }
}
