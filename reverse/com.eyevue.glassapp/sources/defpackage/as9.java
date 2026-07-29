package defpackage;

import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes6.dex */
public final class as9<T> extends gr9<T> {
    public final hw9<T> a;

    public static final class a<T> extends AtomicReference<p84> implements ct9<T>, p84 {
        private static final long serialVersionUID = -2467358622224974244L;
        public final zv9<? super T> a;

        public a(zv9<? super T> zv9Var) {
            this.a = zv9Var;
        }

        @Override // defpackage.p84
        public void dispose() {
            d94.dispose(this);
        }

        @Override // defpackage.ct9, defpackage.p84
        public boolean isDisposed() {
            return d94.isDisposed(get());
        }

        @Override // defpackage.ct9
        public void onComplete() {
            p84 andSet;
            p84 p84Var = get();
            d94 d94Var = d94.DISPOSED;
            if (p84Var == d94Var || (andSet = getAndSet(d94Var)) == d94Var) {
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

        @Override // defpackage.ct9
        public void onError(Throwable th) {
            if (tryOnError(th)) {
                return;
            }
            exd.onError(th);
        }

        @Override // defpackage.ct9
        public void onSuccess(T t) {
            p84 andSet;
            p84 p84Var = get();
            d94 d94Var = d94.DISPOSED;
            if (p84Var == d94Var || (andSet = getAndSet(d94Var)) == d94Var) {
                return;
            }
            try {
                if (t == null) {
                    this.a.onError(new NullPointerException("onSuccess called with null. Null values are generally not allowed in 2.x operators and sources."));
                } else {
                    this.a.onSuccess(t);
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

        @Override // defpackage.ct9
        public void setCancellable(ho1 ho1Var) {
            setDisposable(new qo1(ho1Var));
        }

        @Override // defpackage.ct9
        public void setDisposable(p84 p84Var) {
            d94.set(this, p84Var);
        }

        @Override // java.util.concurrent.atomic.AtomicReference
        public String toString() {
            return String.format("%s{%s}", a.class.getSimpleName(), super.toString());
        }

        @Override // defpackage.ct9
        public boolean tryOnError(Throwable th) {
            p84 andSet;
            if (th == null) {
                th = new NullPointerException("onError called with null. Null values are generally not allowed in 2.x operators and sources.");
            }
            p84 p84Var = get();
            d94 d94Var = d94.DISPOSED;
            if (p84Var == d94Var || (andSet = getAndSet(d94Var)) == d94Var) {
                return false;
            }
            try {
                this.a.onError(th);
            } finally {
                if (andSet != null) {
                    andSet.dispose();
                }
            }
        }
    }

    public as9(hw9<T> hw9Var) {
        this.a = hw9Var;
    }

    @Override // defpackage.gr9
    public void subscribeActual(zv9<? super T> zv9Var) {
        a aVar = new a(zv9Var);
        zv9Var.onSubscribe(aVar);
        try {
            this.a.subscribe(aVar);
        } catch (Throwable th) {
            ez4.throwIfFatal(th);
            aVar.onError(th);
        }
    }
}
