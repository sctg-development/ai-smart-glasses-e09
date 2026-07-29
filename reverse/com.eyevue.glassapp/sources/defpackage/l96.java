package defpackage;

import java.util.Collection;
import java.util.concurrent.Callable;

/* JADX INFO: loaded from: classes6.dex */
public final class l96<T, U extends Collection<? super T>> extends n1<T, U> {
    public final Callable<U> c;

    public static final class a<T, U extends Collection<? super T>> extends lw3<U> implements v76<T>, vof {
        private static final long serialVersionUID = -8134157938864266736L;
        public vof L;

        /* JADX WARN: Multi-variable type inference failed */
        public a(oof<? super U> oofVar, U u) {
            super(oofVar);
            this.b = u;
        }

        @Override // defpackage.lw3, defpackage.vof
        public void cancel() {
            super.cancel();
            this.L.cancel();
        }

        @Override // defpackage.oof
        public void onComplete() {
            complete(this.b);
        }

        @Override // defpackage.oof
        public void onError(Throwable th) {
            this.b = null;
            this.a.onError(th);
        }

        @Override // defpackage.oof
        public void onNext(T t) {
            Collection collection = (Collection) this.b;
            if (collection != null) {
                collection.add(t);
            }
        }

        @Override // defpackage.v76, defpackage.oof
        public void onSubscribe(vof vofVar) {
            if (cpf.validate(this.L, vofVar)) {
                this.L = vofVar;
                this.a.onSubscribe(this);
                vofVar.request(Long.MAX_VALUE);
            }
        }
    }

    public l96(ww5<T> ww5Var, Callable<U> callable) {
        super(ww5Var);
        this.c = callable;
    }

    @Override // defpackage.ww5
    public void subscribeActual(oof<? super U> oofVar) {
        try {
            this.b.subscribe((v76) new a(oofVar, (Collection) d3b.requireNonNull(this.c.call(), "The collectionSupplier returned a null collection. Null values are generally not allowed in 2.x operators and sources.")));
        } catch (Throwable th) {
            ez4.throwIfFatal(th);
            ps4.error(th, oofVar);
        }
    }
}
