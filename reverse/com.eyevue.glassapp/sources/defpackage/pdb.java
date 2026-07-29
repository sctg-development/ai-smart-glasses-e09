package defpackage;

/* JADX INFO: loaded from: classes6.dex */
public final class pdb<T> extends fr9<T> {
    public final deb<T> a;

    public static final class a<T> implements wgb<T>, o84 {
        public final yv9<? super T> a;
        public o84 b;
        public T c;
        public boolean d;

        public a(yv9<? super T> downstream) {
            this.a = downstream;
        }

        @Override // defpackage.o84
        public void dispose() {
            this.b.dispose();
        }

        @Override // defpackage.o84
        public boolean isDisposed() {
            return this.b.isDisposed();
        }

        @Override // defpackage.wgb, defpackage.yv9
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
            if (this.c == null) {
                this.c = t;
                return;
            }
            this.d = true;
            this.b.dispose();
            this.a.onError(new IllegalArgumentException("Sequence contains more than one element!"));
        }

        @Override // defpackage.wgb, defpackage.yv9
        public void onSubscribe(o84 d) {
            if (c94.validate(this.b, d)) {
                this.b = d;
                this.a.onSubscribe(this);
            }
        }
    }

    public pdb(deb<T> source) {
        this.a = source;
    }

    @Override // defpackage.fr9
    public void subscribeActual(yv9<? super T> t) {
        this.a.subscribe(new a(t));
    }
}
