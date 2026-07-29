package defpackage;

import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes6.dex */
public final class t2f<T, U> extends pxe<T> {
    public final o2f<T> a;
    public final p1d<U> b;

    public static final class a<T> extends AtomicReference<p84> implements m1f<T>, p84 {
        private static final long serialVersionUID = -622603812305745221L;
        public final m1f<? super T> a;
        public final b b = new b(this);

        public a(m1f<? super T> m1fVar) {
            this.a = m1fVar;
        }

        public void a(Throwable th) {
            p84 andSet;
            p84 p84Var = get();
            d94 d94Var = d94.DISPOSED;
            if (p84Var == d94Var || (andSet = getAndSet(d94Var)) == d94Var) {
                exd.onError(th);
                return;
            }
            if (andSet != null) {
                andSet.dispose();
            }
            this.a.onError(th);
        }

        @Override // defpackage.p84
        public void dispose() {
            d94.dispose(this);
            this.b.dispose();
        }

        @Override // defpackage.p84
        public boolean isDisposed() {
            return d94.isDisposed(get());
        }

        @Override // defpackage.m1f, defpackage.nh2
        public void onError(Throwable th) {
            this.b.dispose();
            p84 p84Var = get();
            d94 d94Var = d94.DISPOSED;
            if (p84Var == d94Var || getAndSet(d94Var) == d94Var) {
                exd.onError(th);
            } else {
                this.a.onError(th);
            }
        }

        @Override // defpackage.m1f, defpackage.nh2
        public void onSubscribe(p84 p84Var) {
            d94.setOnce(this, p84Var);
        }

        @Override // defpackage.m1f
        public void onSuccess(T t) {
            this.b.dispose();
            d94 d94Var = d94.DISPOSED;
            if (getAndSet(d94Var) != d94Var) {
                this.a.onSuccess(t);
            }
        }
    }

    public static final class b extends AtomicReference<vof> implements v76<Object> {
        private static final long serialVersionUID = 5170026210238877381L;
        public final a<?> a;

        public b(a<?> aVar) {
            this.a = aVar;
        }

        public void dispose() {
            cpf.cancel(this);
        }

        @Override // defpackage.oof
        public void onComplete() {
            vof vofVar = get();
            cpf cpfVar = cpf.CANCELLED;
            if (vofVar != cpfVar) {
                lazySet(cpfVar);
                this.a.a(new CancellationException());
            }
        }

        @Override // defpackage.oof
        public void onError(Throwable th) {
            this.a.a(th);
        }

        @Override // defpackage.oof
        public void onNext(Object obj) {
            if (cpf.cancel(this)) {
                this.a.a(new CancellationException());
            }
        }

        @Override // defpackage.v76, defpackage.oof
        public void onSubscribe(vof vofVar) {
            cpf.setOnce(this, vofVar, Long.MAX_VALUE);
        }
    }

    public t2f(o2f<T> o2fVar, p1d<U> p1dVar) {
        this.a = o2fVar;
        this.b = p1dVar;
    }

    @Override // defpackage.pxe
    public void subscribeActual(m1f<? super T> m1fVar) {
        a aVar = new a(m1fVar);
        m1fVar.onSubscribe(aVar);
        this.b.subscribe(aVar.b);
        this.a.subscribe(aVar);
    }
}
