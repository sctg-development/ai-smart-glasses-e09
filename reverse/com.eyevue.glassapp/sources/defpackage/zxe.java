package defpackage;

import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes6.dex */
public final class zxe<T> extends pxe<T> {
    public final r1f<T> a;

    public static final class a<T> extends AtomicReference<p84> implements nze<T>, p84 {
        private static final long serialVersionUID = -2467358622224974244L;
        public final m1f<? super T> a;

        public a(m1f<? super T> m1fVar) {
            this.a = m1fVar;
        }

        @Override // defpackage.p84
        public void dispose() {
            d94.dispose(this);
        }

        @Override // defpackage.nze, defpackage.p84
        public boolean isDisposed() {
            return d94.isDisposed(get());
        }

        @Override // defpackage.nze
        public void onError(Throwable th) {
            if (tryOnError(th)) {
                return;
            }
            exd.onError(th);
        }

        @Override // defpackage.nze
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

        @Override // defpackage.nze
        public void setCancellable(ho1 ho1Var) {
            setDisposable(new qo1(ho1Var));
        }

        @Override // defpackage.nze
        public void setDisposable(p84 p84Var) {
            d94.set(this, p84Var);
        }

        @Override // java.util.concurrent.atomic.AtomicReference
        public String toString() {
            return String.format("%s{%s}", a.class.getSimpleName(), super.toString());
        }

        @Override // defpackage.nze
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

    public zxe(r1f<T> r1fVar) {
        this.a = r1fVar;
    }

    @Override // defpackage.pxe
    public void subscribeActual(m1f<? super T> m1fVar) {
        a aVar = new a(m1fVar);
        m1fVar.onSubscribe(aVar);
        try {
            this.a.subscribe(aVar);
        } catch (Throwable th) {
            ez4.throwIfFatal(th);
            aVar.onError(th);
        }
    }
}
