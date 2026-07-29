package defpackage;

import java.util.concurrent.TimeoutException;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes6.dex */
public final class fx9<T, U> extends b3<T, T> {
    public final p1d<U> b;
    public final nw9<? extends T> c;

    public static final class a<T> extends AtomicReference<o84> implements yv9<T> {
        private static final long serialVersionUID = 8663801314800248617L;
        public final yv9<? super T> a;

        public a(yv9<? super T> downstream) {
            this.a = downstream;
        }

        @Override // defpackage.yv9
        public void onComplete() {
            this.a.onComplete();
        }

        @Override // defpackage.yv9, defpackage.l1f
        public void onError(Throwable e) {
            this.a.onError(e);
        }

        @Override // defpackage.yv9
        public void onSubscribe(o84 d) {
            c94.setOnce(this, d);
        }

        @Override // defpackage.yv9
        public void onSuccess(T value) {
            this.a.onSuccess(value);
        }
    }

    public static final class b<T, U> extends AtomicReference<o84> implements yv9<T>, o84 {
        private static final long serialVersionUID = -5955289211445418871L;
        public final yv9<? super T> a;
        public final c<T, U> b = new c<>(this);
        public final nw9<? extends T> c;
        public final a<T> d;

        public b(yv9<? super T> actual, nw9<? extends T> fallback) {
            this.a = actual;
            this.c = fallback;
            this.d = fallback != null ? new a<>(actual) : null;
        }

        @Override // defpackage.o84
        public void dispose() {
            c94.dispose(this);
            bpf.cancel(this.b);
            a<T> aVar = this.d;
            if (aVar != null) {
                c94.dispose(aVar);
            }
        }

        @Override // defpackage.o84
        public boolean isDisposed() {
            return c94.isDisposed(get());
        }

        @Override // defpackage.yv9
        public void onComplete() {
            bpf.cancel(this.b);
            c94 c94Var = c94.DISPOSED;
            if (getAndSet(c94Var) != c94Var) {
                this.a.onComplete();
            }
        }

        @Override // defpackage.yv9, defpackage.l1f
        public void onError(Throwable e) {
            bpf.cancel(this.b);
            c94 c94Var = c94.DISPOSED;
            if (getAndSet(c94Var) != c94Var) {
                this.a.onError(e);
            } else {
                dxd.onError(e);
            }
        }

        @Override // defpackage.yv9
        public void onSubscribe(o84 d) {
            c94.setOnce(this, d);
        }

        @Override // defpackage.yv9
        public void onSuccess(T value) {
            bpf.cancel(this.b);
            c94 c94Var = c94.DISPOSED;
            if (getAndSet(c94Var) != c94Var) {
                this.a.onSuccess(value);
            }
        }

        public void otherComplete() {
            if (c94.dispose(this)) {
                nw9<? extends T> nw9Var = this.c;
                if (nw9Var == null) {
                    this.a.onError(new TimeoutException());
                } else {
                    nw9Var.subscribe(this.d);
                }
            }
        }

        public void otherError(Throwable e) {
            if (c94.dispose(this)) {
                this.a.onError(e);
            } else {
                dxd.onError(e);
            }
        }
    }

    public static final class c<T, U> extends AtomicReference<vof> implements u76<Object> {
        private static final long serialVersionUID = 8663801314800248617L;
        public final b<T, U> a;

        public c(b<T, U> parent) {
            this.a = parent;
        }

        @Override // defpackage.oof
        public void onComplete() {
            this.a.otherComplete();
        }

        @Override // defpackage.oof
        public void onError(Throwable e) {
            this.a.otherError(e);
        }

        @Override // defpackage.oof
        public void onNext(Object value) {
            get().cancel();
            this.a.otherComplete();
        }

        @Override // defpackage.u76, defpackage.oof
        public void onSubscribe(vof s) {
            bpf.setOnce(this, s, Long.MAX_VALUE);
        }
    }

    public fx9(nw9<T> source, p1d<U> other, nw9<? extends T> fallback) {
        super(source);
        this.b = other;
        this.c = fallback;
    }

    @Override // defpackage.fr9
    public void subscribeActual(yv9<? super T> observer) {
        b bVar = new b(observer, this.c);
        observer.onSubscribe(bVar);
        this.b.subscribe(bVar.b);
        this.a.subscribe(bVar);
    }
}
