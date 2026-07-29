package defpackage;

import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes6.dex */
public final class r7b<T> extends oxe<T> implements po6<T> {
    public final deb<T> a;
    public final long b;
    public final T c;

    public static final class a<T> implements wgb<T>, o84 {
        public final l1f<? super T> a;
        public final long b;
        public final T c;
        public o84 d;
        public long e;
        public boolean f;

        public a(l1f<? super T> actual, long index, T defaultValue) {
            this.a = actual;
            this.b = index;
            this.c = defaultValue;
        }

        @Override // defpackage.o84
        public void dispose() {
            this.d.dispose();
        }

        @Override // defpackage.o84
        public boolean isDisposed() {
            return this.d.isDisposed();
        }

        @Override // defpackage.wgb, defpackage.yv9
        public void onComplete() {
            if (this.f) {
                return;
            }
            this.f = true;
            T t = this.c;
            if (t != null) {
                this.a.onSuccess(t);
            } else {
                this.a.onError(new NoSuchElementException());
            }
        }

        @Override // defpackage.wgb
        public void onError(Throwable t) {
            if (this.f) {
                dxd.onError(t);
            } else {
                this.f = true;
                this.a.onError(t);
            }
        }

        @Override // defpackage.wgb
        public void onNext(T t) {
            if (this.f) {
                return;
            }
            long j = this.e;
            if (j != this.b) {
                this.e = j + 1;
                return;
            }
            this.f = true;
            this.d.dispose();
            this.a.onSuccess(t);
        }

        @Override // defpackage.wgb, defpackage.yv9
        public void onSubscribe(o84 d) {
            if (c94.validate(this.d, d)) {
                this.d = d;
                this.a.onSubscribe(this);
            }
        }
    }

    public r7b(deb<T> source, long index, T defaultValue) {
        this.a = source;
        this.b = index;
        this.c = defaultValue;
    }

    @Override // defpackage.po6
    public c4b<T> fuseToObservable() {
        return dxd.onAssembly(new n7b(this.a, this.b, this.c, true));
    }

    @Override // defpackage.oxe
    public void subscribeActual(l1f<? super T> t) {
        this.a.subscribe(new a(t, this.b, this.c));
    }
}
