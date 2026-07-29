package defpackage;

import io.reactivex.Observable;

/* JADX INFO: loaded from: classes6.dex */
public final class f4b<T> extends pxe<Boolean> implements qo6<Boolean> {
    public final eeb<T> a;
    public final sqc<? super T> b;

    public static final class a<T> implements vgb<T>, p84 {
        public final m1f<? super Boolean> a;
        public final sqc<? super T> b;
        public p84 c;
        public boolean d;

        public a(m1f<? super Boolean> m1fVar, sqc<? super T> sqcVar) {
            this.a = m1fVar;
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
            this.a.onSuccess(Boolean.TRUE);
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
                this.a.onSuccess(Boolean.FALSE);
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

    public f4b(eeb<T> eebVar, sqc<? super T> sqcVar) {
        this.a = eebVar;
        this.b = sqcVar;
    }

    @Override // defpackage.qo6
    public Observable<Boolean> fuseToObservable() {
        return exd.onAssembly(new d4b(this.a, this.b));
    }

    @Override // defpackage.pxe
    public void subscribeActual(m1f<? super Boolean> m1fVar) {
        this.a.subscribe(new a(m1fVar, this.b));
    }
}
