package defpackage;

/* JADX INFO: loaded from: classes6.dex */
public final class g4b<T> extends oxe<Boolean> implements po6<Boolean> {
    public final deb<T> a;
    public final tqc<? super T> b;

    public static final class a<T> implements wgb<T>, o84 {
        public final l1f<? super Boolean> a;
        public final tqc<? super T> b;
        public o84 c;
        public boolean d;

        public a(l1f<? super Boolean> actual, tqc<? super T> predicate) {
            this.a = actual;
            this.b = predicate;
        }

        @Override // defpackage.o84
        public void dispose() {
            this.c.dispose();
        }

        @Override // defpackage.o84
        public boolean isDisposed() {
            return this.c.isDisposed();
        }

        @Override // defpackage.wgb, defpackage.yv9
        public void onComplete() {
            if (this.d) {
                return;
            }
            this.d = true;
            this.a.onSuccess(Boolean.TRUE);
        }

        @Override // defpackage.wgb
        public void onError(Throwable t) {
            if (this.d) {
                dxd.onError(t);
            } else {
                this.d = true;
                this.a.onError(t);
            }
        }

        @Override // defpackage.wgb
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
                fz4.throwIfFatal(th);
                this.c.dispose();
                onError(th);
            }
        }

        @Override // defpackage.wgb, defpackage.yv9
        public void onSubscribe(o84 d) {
            if (c94.validate(this.c, d)) {
                this.c = d;
                this.a.onSubscribe(this);
            }
        }
    }

    public g4b(deb<T> source, tqc<? super T> predicate) {
        this.a = source;
        this.b = predicate;
    }

    @Override // defpackage.po6
    public c4b<Boolean> fuseToObservable() {
        return dxd.onAssembly(new e4b(this.a, this.b));
    }

    @Override // defpackage.oxe
    public void subscribeActual(l1f<? super Boolean> t) {
        this.a.subscribe(new a(t, this.b));
    }
}
