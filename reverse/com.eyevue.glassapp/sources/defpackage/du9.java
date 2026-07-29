package defpackage;

import java.util.NoSuchElementException;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes6.dex */
public final class du9<T, R> extends pxe<R> {
    public final ow9<T> a;
    public final fm6<? super T, ? extends o2f<? extends R>> b;

    public static final class a<T, R> extends AtomicReference<p84> implements zv9<T>, p84 {
        private static final long serialVersionUID = 4827726964688405508L;
        public final m1f<? super R> a;
        public final fm6<? super T, ? extends o2f<? extends R>> b;

        public a(m1f<? super R> m1fVar, fm6<? super T, ? extends o2f<? extends R>> fm6Var) {
            this.a = m1fVar;
            this.b = fm6Var;
        }

        @Override // defpackage.p84
        public void dispose() {
            d94.dispose(this);
        }

        @Override // defpackage.p84
        public boolean isDisposed() {
            return d94.isDisposed(get());
        }

        @Override // defpackage.zv9, defpackage.nh2
        public void onComplete() {
            this.a.onError(new NoSuchElementException());
        }

        @Override // defpackage.zv9, defpackage.m1f, defpackage.nh2
        public void onError(Throwable th) {
            this.a.onError(th);
        }

        @Override // defpackage.zv9, defpackage.m1f, defpackage.nh2
        public void onSubscribe(p84 p84Var) {
            if (d94.setOnce(this, p84Var)) {
                this.a.onSubscribe(this);
            }
        }

        @Override // defpackage.zv9, defpackage.m1f
        public void onSuccess(T t) {
            try {
                o2f o2fVar = (o2f) d3b.requireNonNull(this.b.apply(t), "The mapper returned a null SingleSource");
                if (isDisposed()) {
                    return;
                }
                o2fVar.subscribe(new b(this, this.a));
            } catch (Throwable th) {
                ez4.throwIfFatal(th);
                onError(th);
            }
        }
    }

    public static final class b<R> implements m1f<R> {
        public final AtomicReference<p84> a;
        public final m1f<? super R> b;

        public b(AtomicReference<p84> atomicReference, m1f<? super R> m1fVar) {
            this.a = atomicReference;
            this.b = m1fVar;
        }

        @Override // defpackage.m1f, defpackage.nh2
        public void onError(Throwable th) {
            this.b.onError(th);
        }

        @Override // defpackage.m1f, defpackage.nh2
        public void onSubscribe(p84 p84Var) {
            d94.replace(this.a, p84Var);
        }

        @Override // defpackage.m1f
        public void onSuccess(R r) {
            this.b.onSuccess(r);
        }
    }

    public du9(ow9<T> ow9Var, fm6<? super T, ? extends o2f<? extends R>> fm6Var) {
        this.a = ow9Var;
        this.b = fm6Var;
    }

    @Override // defpackage.pxe
    public void subscribeActual(m1f<? super R> m1fVar) {
        this.a.subscribe(new a(m1fVar, this.b));
    }
}
