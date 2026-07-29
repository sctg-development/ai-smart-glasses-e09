package defpackage;

import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes6.dex */
public final class bs9<T> extends fr9<T> {
    public final gw9<T> a;

    public static final class a<T> extends AtomicReference<o84> implements bt9<T>, o84 {
        private static final long serialVersionUID = -2467358622224974244L;
        public final yv9<? super T> a;

        public a(yv9<? super T> downstream) {
            this.a = downstream;
        }

        @Override // defpackage.o84
        public void dispose() {
            c94.dispose(this);
        }

        @Override // defpackage.bt9, defpackage.o84
        public boolean isDisposed() {
            return c94.isDisposed(get());
        }

        @Override // defpackage.bt9
        public void onComplete() {
            o84 andSet;
            o84 o84Var = get();
            c94 c94Var = c94.DISPOSED;
            if (o84Var == c94Var || (andSet = getAndSet(c94Var)) == c94Var) {
                return;
            }
            try {
                this.a.onComplete();
            } finally {
                if (andSet != null) {
                    andSet.dispose();
                }
            }
        }

        @Override // defpackage.bt9
        public void onError(Throwable t) {
            if (tryOnError(t)) {
                return;
            }
            dxd.onError(t);
        }

        @Override // defpackage.bt9
        public void onSuccess(T value) {
            o84 andSet;
            o84 o84Var = get();
            c94 c94Var = c94.DISPOSED;
            if (o84Var == c94Var || (andSet = getAndSet(c94Var)) == c94Var) {
                return;
            }
            try {
                if (value == null) {
                    this.a.onError(bz4.createNullPointerException("onSuccess called with a null value."));
                } else {
                    this.a.onSuccess(value);
                }
                if (andSet != null) {
                    andSet.dispose();
                }
            } catch (Throwable th) {
                if (andSet != null) {
                    andSet.dispose();
                }
                throw th;
            }
        }

        @Override // defpackage.bt9
        public void setCancellable(io1 c) {
            setDisposable(new po1(c));
        }

        @Override // defpackage.bt9
        public void setDisposable(o84 d) {
            c94.set(this, d);
        }

        @Override // java.util.concurrent.atomic.AtomicReference
        public String toString() {
            return String.format("%s{%s}", a.class.getSimpleName(), super.toString());
        }

        @Override // defpackage.bt9
        public boolean tryOnError(Throwable t) {
            o84 andSet;
            if (t == null) {
                t = bz4.createNullPointerException("onError called with a null Throwable.");
            }
            o84 o84Var = get();
            c94 c94Var = c94.DISPOSED;
            if (o84Var == c94Var || (andSet = getAndSet(c94Var)) == c94Var) {
                return false;
            }
            try {
                this.a.onError(t);
            } finally {
                if (andSet != null) {
                    andSet.dispose();
                }
            }
        }
    }

    public bs9(gw9<T> source) {
        this.a = source;
    }

    @Override // defpackage.fr9
    public void subscribeActual(yv9<? super T> observer) {
        a aVar = new a(observer);
        observer.onSubscribe(aVar);
        try {
            this.a.subscribe(aVar);
        } catch (Throwable th) {
            fz4.throwIfFatal(th);
            aVar.onError(th);
        }
    }
}
