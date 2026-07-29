package defpackage;

import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes6.dex */
public final class n7b<T> extends w3<T, T> {
    public final long b;
    public final T c;
    public final boolean d;

    public static final class a<T> implements wgb<T>, o84 {
        public final wgb<? super T> a;
        public final long b;
        public final T c;
        public final boolean d;
        public o84 e;
        public long f;
        public boolean m;

        public a(wgb<? super T> actual, long index, T defaultValue, boolean errorOnFewer) {
            this.a = actual;
            this.b = index;
            this.c = defaultValue;
            this.d = errorOnFewer;
        }

        @Override // defpackage.o84
        public void dispose() {
            this.e.dispose();
        }

        @Override // defpackage.o84
        public boolean isDisposed() {
            return this.e.isDisposed();
        }

        @Override // defpackage.wgb, defpackage.yv9
        public void onComplete() {
            if (this.m) {
                return;
            }
            this.m = true;
            T t = this.c;
            if (t == null && this.d) {
                this.a.onError(new NoSuchElementException());
                return;
            }
            if (t != null) {
                this.a.onNext(t);
            }
            this.a.onComplete();
        }

        @Override // defpackage.wgb
        public void onError(Throwable t) {
            if (this.m) {
                dxd.onError(t);
            } else {
                this.m = true;
                this.a.onError(t);
            }
        }

        @Override // defpackage.wgb
        public void onNext(T t) {
            if (this.m) {
                return;
            }
            long j = this.f;
            if (j != this.b) {
                this.f = j + 1;
                return;
            }
            this.m = true;
            this.e.dispose();
            this.a.onNext(t);
            this.a.onComplete();
        }

        @Override // defpackage.wgb, defpackage.yv9
        public void onSubscribe(o84 d) {
            if (c94.validate(this.e, d)) {
                this.e = d;
                this.a.onSubscribe(this);
            }
        }
    }

    public n7b(deb<T> source, long index, T defaultValue, boolean errorOnFewer) {
        super(source);
        this.b = index;
        this.c = defaultValue;
        this.d = errorOnFewer;
    }

    @Override // defpackage.c4b
    public void subscribeActual(wgb<? super T> t) {
        this.a.subscribe(new a(t, this.b, this.c, this.d));
    }
}
