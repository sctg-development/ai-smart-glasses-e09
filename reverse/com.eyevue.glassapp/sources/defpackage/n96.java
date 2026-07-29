package defpackage;

import java.util.Collection;
import java.util.concurrent.Callable;

/* JADX INFO: loaded from: classes6.dex */
public final class n96<T, U extends Collection<? super T>> extends pxe<U> implements mo6<U> {
    public final ww5<T> a;
    public final Callable<U> b;

    public static final class a<T, U extends Collection<? super T>> implements v76<T>, p84 {
        public final m1f<? super U> a;
        public vof b;
        public U c;

        public a(m1f<? super U> m1fVar, U u) {
            this.a = m1fVar;
            this.c = u;
        }

        @Override // defpackage.p84
        public void dispose() {
            this.b.cancel();
            this.b = cpf.CANCELLED;
        }

        @Override // defpackage.p84
        public boolean isDisposed() {
            return this.b == cpf.CANCELLED;
        }

        @Override // defpackage.oof
        public void onComplete() {
            this.b = cpf.CANCELLED;
            this.a.onSuccess(this.c);
        }

        @Override // defpackage.oof
        public void onError(Throwable th) {
            this.c = null;
            this.b = cpf.CANCELLED;
            this.a.onError(th);
        }

        @Override // defpackage.oof
        public void onNext(T t) {
            this.c.add(t);
        }

        @Override // defpackage.v76, defpackage.oof
        public void onSubscribe(vof vofVar) {
            if (cpf.validate(this.b, vofVar)) {
                this.b = vofVar;
                this.a.onSubscribe(this);
                vofVar.request(Long.MAX_VALUE);
            }
        }
    }

    public n96(ww5<T> ww5Var) {
        this(ww5Var, r60.asCallable());
    }

    @Override // defpackage.mo6
    public ww5<U> fuseToFlowable() {
        return exd.onAssembly(new l96(this.a, this.b));
    }

    @Override // defpackage.pxe
    public void subscribeActual(m1f<? super U> m1fVar) {
        try {
            this.a.subscribe((v76) new a(m1fVar, (Collection) d3b.requireNonNull(this.b.call(), "The collectionSupplier returned a null collection. Null values are generally not allowed in 2.x operators and sources.")));
        } catch (Throwable th) {
            ez4.throwIfFatal(th);
            vr4.error(th, m1fVar);
        }
    }

    public n96(ww5<T> ww5Var, Callable<U> callable) {
        this.a = ww5Var;
        this.b = callable;
    }
}
