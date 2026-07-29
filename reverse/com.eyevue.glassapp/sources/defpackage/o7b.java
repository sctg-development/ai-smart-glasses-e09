package defpackage;

import io.reactivex.Observable;

/* JADX INFO: loaded from: classes6.dex */
public final class o7b<T> extends gr9<T> implements qo6<T> {
    public final eeb<T> a;
    public final long b;

    public static final class a<T> implements vgb<T>, p84 {
        public final zv9<? super T> a;
        public final long b;
        public p84 c;
        public long d;
        public boolean e;

        public a(zv9<? super T> zv9Var, long j) {
            this.a = zv9Var;
            this.b = j;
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
            if (this.e) {
                return;
            }
            this.e = true;
            this.a.onComplete();
        }

        @Override // defpackage.vgb, defpackage.zv9, defpackage.m1f, defpackage.nh2
        public void onError(Throwable th) {
            if (this.e) {
                exd.onError(th);
            } else {
                this.e = true;
                this.a.onError(th);
            }
        }

        @Override // defpackage.vgb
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
            this.c.dispose();
            this.a.onSuccess(t);
        }

        @Override // defpackage.vgb, defpackage.zv9, defpackage.m1f, defpackage.nh2
        public void onSubscribe(p84 p84Var) {
            if (d94.validate(this.c, p84Var)) {
                this.c = p84Var;
                this.a.onSubscribe(this);
            }
        }
    }

    public o7b(eeb<T> eebVar, long j) {
        this.a = eebVar;
        this.b = j;
    }

    @Override // defpackage.qo6
    public Observable<T> fuseToObservable() {
        return exd.onAssembly(new m7b(this.a, this.b, null, false));
    }

    @Override // defpackage.gr9
    public void subscribeActual(zv9<? super T> zv9Var) {
        this.a.subscribe(new a(zv9Var, this.b));
    }
}
