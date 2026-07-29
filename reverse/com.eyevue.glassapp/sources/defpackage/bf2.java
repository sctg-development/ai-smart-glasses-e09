package defpackage;

import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes6.dex */
public final class bf2 extends ie2 {
    public final sh2 a;

    public static final class a extends AtomicReference<p84> implements tf2, p84 {
        private static final long serialVersionUID = -2467358622224974244L;
        public final nh2 a;

        public a(nh2 nh2Var) {
            this.a = nh2Var;
        }

        @Override // defpackage.p84
        public void dispose() {
            d94.dispose(this);
        }

        @Override // defpackage.tf2, defpackage.p84
        public boolean isDisposed() {
            return d94.isDisposed(get());
        }

        @Override // defpackage.tf2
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

        @Override // defpackage.tf2
        public void onError(Throwable th) {
            if (tryOnError(th)) {
                return;
            }
            exd.onError(th);
        }

        @Override // defpackage.tf2
        public void setCancellable(ho1 ho1Var) {
            setDisposable(new qo1(ho1Var));
        }

        @Override // defpackage.tf2
        public void setDisposable(p84 p84Var) {
            d94.set(this, p84Var);
        }

        @Override // java.util.concurrent.atomic.AtomicReference
        public String toString() {
            return String.format("%s{%s}", a.class.getSimpleName(), super.toString());
        }

        @Override // defpackage.tf2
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

    public bf2(sh2 sh2Var) {
        this.a = sh2Var;
    }

    @Override // defpackage.ie2
    public void subscribeActual(nh2 nh2Var) {
        a aVar = new a(nh2Var);
        nh2Var.onSubscribe(aVar);
        try {
            this.a.subscribe(aVar);
        } catch (Throwable th) {
            ez4.throwIfFatal(th);
            aVar.onError(th);
        }
    }
}
