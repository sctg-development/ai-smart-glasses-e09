package defpackage;

import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes6.dex */
public final class u2f<T, U> extends oxe<T> {
    public final n2f<T> a;
    public final p1d<U> b;

    public static final class a<T> extends AtomicReference<o84> implements l1f<T>, o84 {
        private static final long serialVersionUID = -622603812305745221L;
        public final l1f<? super T> a;
        public final b b = new b(this);

        public a(l1f<? super T> downstream) {
            this.a = downstream;
        }

        public void a(Throwable e) {
            o84 andSet;
            o84 o84Var = get();
            c94 c94Var = c94.DISPOSED;
            if (o84Var == c94Var || (andSet = getAndSet(c94Var)) == c94Var) {
                dxd.onError(e);
                return;
            }
            if (andSet != null) {
                andSet.dispose();
            }
            this.a.onError(e);
        }

        @Override // defpackage.o84
        public void dispose() {
            c94.dispose(this);
            this.b.dispose();
        }

        @Override // defpackage.o84
        public boolean isDisposed() {
            return c94.isDisposed(get());
        }

        @Override // defpackage.l1f
        public void onError(Throwable e) {
            this.b.dispose();
            o84 o84Var = get();
            c94 c94Var = c94.DISPOSED;
            if (o84Var == c94Var || getAndSet(c94Var) == c94Var) {
                dxd.onError(e);
            } else {
                this.a.onError(e);
            }
        }

        @Override // defpackage.l1f
        public void onSubscribe(o84 d) {
            c94.setOnce(this, d);
        }

        @Override // defpackage.l1f
        public void onSuccess(T value) {
            this.b.dispose();
            c94 c94Var = c94.DISPOSED;
            if (getAndSet(c94Var) != c94Var) {
                this.a.onSuccess(value);
            }
        }
    }

    public static final class b extends AtomicReference<vof> implements u76<Object> {
        private static final long serialVersionUID = 5170026210238877381L;
        public final a<?> a;

        public b(a<?> parent) {
            this.a = parent;
        }

        public void dispose() {
            bpf.cancel(this);
        }

        @Override // defpackage.oof
        public void onComplete() {
            vof vofVar = get();
            bpf bpfVar = bpf.CANCELLED;
            if (vofVar != bpfVar) {
                lazySet(bpfVar);
                this.a.a(new CancellationException());
            }
        }

        @Override // defpackage.oof
        public void onError(Throwable t) {
            this.a.a(t);
        }

        @Override // defpackage.oof
        public void onNext(Object t) {
            if (bpf.cancel(this)) {
                this.a.a(new CancellationException());
            }
        }

        @Override // defpackage.u76, defpackage.oof
        public void onSubscribe(vof s) {
            bpf.setOnce(this, s, Long.MAX_VALUE);
        }
    }

    public u2f(n2f<T> source, p1d<U> other) {
        this.a = source;
        this.b = other;
    }

    @Override // defpackage.oxe
    public void subscribeActual(l1f<? super T> observer) {
        a aVar = new a(observer);
        observer.onSubscribe(aVar);
        this.b.subscribe(aVar.b);
        this.a.subscribe(aVar);
    }
}
