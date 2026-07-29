package defpackage;

import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes6.dex */
public final class cf2 extends he2 {
    public final rh2 a;

    public static final class a extends AtomicReference<o84> implements sf2, o84 {
        private static final long serialVersionUID = -2467358622224974244L;
        public final mh2 a;

        public a(mh2 downstream) {
            this.a = downstream;
        }

        @Override // defpackage.o84
        public void dispose() {
            c94.dispose(this);
        }

        @Override // defpackage.sf2, defpackage.o84
        public boolean isDisposed() {
            return c94.isDisposed(get());
        }

        @Override // defpackage.sf2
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

        @Override // defpackage.sf2
        public void onError(Throwable t) {
            if (tryOnError(t)) {
                return;
            }
            dxd.onError(t);
        }

        @Override // defpackage.sf2
        public void setCancellable(io1 c) {
            setDisposable(new po1(c));
        }

        @Override // defpackage.sf2
        public void setDisposable(o84 d) {
            c94.set(this, d);
        }

        @Override // java.util.concurrent.atomic.AtomicReference
        public String toString() {
            return String.format("%s{%s}", a.class.getSimpleName(), super.toString());
        }

        @Override // defpackage.sf2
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

    public cf2(rh2 source) {
        this.a = source;
    }

    @Override // defpackage.he2
    public void subscribeActual(mh2 observer) {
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
