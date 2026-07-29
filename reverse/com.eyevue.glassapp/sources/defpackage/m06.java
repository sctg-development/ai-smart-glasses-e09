package defpackage;

/* JADX INFO: loaded from: classes6.dex */
public final class m06<T> extends gr9<T> implements mo6<T> {
    public final ww5<T> a;
    public final long b;

    public static final class a<T> implements v76<T>, p84 {
        public final zv9<? super T> a;
        public final long b;
        public vof c;
        public long d;
        public boolean e;

        public a(zv9<? super T> zv9Var, long j) {
            this.a = zv9Var;
            this.b = j;
        }

        @Override // defpackage.p84
        public void dispose() {
            this.c.cancel();
            this.c = cpf.CANCELLED;
        }

        @Override // defpackage.p84
        public boolean isDisposed() {
            return this.c == cpf.CANCELLED;
        }

        @Override // defpackage.oof
        public void onComplete() {
            this.c = cpf.CANCELLED;
            if (this.e) {
                return;
            }
            this.e = true;
            this.a.onComplete();
        }

        @Override // defpackage.oof
        public void onError(Throwable th) {
            if (this.e) {
                exd.onError(th);
                return;
            }
            this.e = true;
            this.c = cpf.CANCELLED;
            this.a.onError(th);
        }

        @Override // defpackage.oof
        public void onNext(T t) {
            if (this.e) {
                return;
            }
            long j = this.d;
            if (j != this.b) {
                this.d = j + 1;
                return;
            }
            this.e = true;
            this.c.cancel();
            this.c = cpf.CANCELLED;
            this.a.onSuccess(t);
        }

        @Override // defpackage.v76, defpackage.oof
        public void onSubscribe(vof vofVar) {
            if (cpf.validate(this.c, vofVar)) {
                this.c = vofVar;
                this.a.onSubscribe(this);
                vofVar.request(Long.MAX_VALUE);
            }
        }
    }

    public m06(ww5<T> ww5Var, long j) {
        this.a = ww5Var;
        this.b = j;
    }

    @Override // defpackage.mo6
    public ww5<T> fuseToFlowable() {
        return exd.onAssembly(new k06(this.a, this.b, null, false));
    }

    @Override // defpackage.gr9
    public void subscribeActual(zv9<? super T> zv9Var) {
        this.a.subscribe((v76) new a(zv9Var, this.b));
    }
}
