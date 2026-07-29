package defpackage;

import io.reactivex.Observable;
import java.util.Collection;
import java.util.concurrent.Callable;

/* JADX INFO: loaded from: classes6.dex */
public final class ufb<T, U extends Collection<? super T>> extends pxe<U> implements qo6<U> {
    public final eeb<T> a;
    public final Callable<U> b;

    public static final class a<T, U extends Collection<? super T>> implements vgb<T>, p84 {
        public final m1f<? super U> a;
        public U b;
        public p84 c;

        public a(m1f<? super U> m1fVar, U u) {
            this.a = m1fVar;
            this.b = u;
        }

        @Override // defpackage.p84
        public void dispose() {
            this.c.dispose();
        }

        @Override // defpackage.p84
        public boolean isDisposed() {
            return this.c.isDisposed();
        }

        @Override // defpackage.vgb, defpackage.zv9, defpackage.nh2
        public void onComplete() {
            U u = this.b;
            this.b = null;
            this.a.onSuccess(u);
        }

        @Override // defpackage.vgb, defpackage.zv9, defpackage.m1f, defpackage.nh2
        public void onError(Throwable th) {
            this.b = null;
            this.a.onError(th);
        }

        @Override // defpackage.vgb
        public void onNext(T t) {
            this.b.add(t);
        }

        @Override // defpackage.vgb, defpackage.zv9, defpackage.m1f, defpackage.nh2
        public void onSubscribe(p84 p84Var) {
            if (d94.validate(this.c, p84Var)) {
                this.c = p84Var;
                this.a.onSubscribe(this);
            }
        }
    }

    public ufb(eeb<T> eebVar, int i) {
        this.a = eebVar;
        this.b = ho6.createArrayList(i);
    }

    @Override // defpackage.qo6
    public Observable<U> fuseToObservable() {
        return exd.onAssembly(new sfb(this.a, this.b));
    }

    @Override // defpackage.pxe
    public void subscribeActual(m1f<? super U> m1fVar) {
        try {
            this.a.subscribe(new a(m1fVar, (Collection) d3b.requireNonNull(this.b.call(), "The collectionSupplier returned a null collection. Null values are generally not allowed in 2.x operators and sources.")));
        } catch (Throwable th) {
            ez4.throwIfFatal(th);
            vr4.error(th, m1fVar);
        }
    }

    public ufb(eeb<T> eebVar, Callable<U> callable) {
        this.a = eebVar;
        this.b = callable;
    }
}
