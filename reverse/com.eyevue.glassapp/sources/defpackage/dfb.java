package defpackage;

/* JADX INFO: loaded from: classes6.dex */
public final class dfb<T> extends w3<T, T> {
    public final tqc<? super T> b;

    public static final class a<T> implements wgb<T>, o84 {
        public final wgb<? super T> a;
        public final tqc<? super T> b;
        public o84 c;
        public boolean d;

        public a(wgb<? super T> downstream, tqc<? super T> predicate) {
            this.a = downstream;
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
            this.a.onComplete();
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
            this.a.onNext(t);
            try {
                if (this.b.test(t)) {
                    this.d = true;
                    this.c.dispose();
                    this.a.onComplete();
                }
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

    public dfb(deb<T> source, tqc<? super T> predicate) {
        super(source);
        this.b = predicate;
    }

    @Override // defpackage.c4b
    public void subscribeActual(wgb<? super T> observer) {
        this.a.subscribe(new a(observer, this.b));
    }
}
