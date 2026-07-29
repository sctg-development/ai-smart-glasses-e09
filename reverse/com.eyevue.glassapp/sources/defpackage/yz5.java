package defpackage;

import java.util.Collection;
import java.util.concurrent.Callable;

/* JADX INFO: loaded from: classes6.dex */
public final class yz5<T, K> extends n1<T, T> {
    public final fm6<? super T, K> c;
    public final Callable<? extends Collection<? super K>> d;

    public static final class a<T, K> extends mt0<T, T> {
        public final Collection<? super K> f;
        public final fm6<? super T, K> m;

        public a(oof<? super T> oofVar, fm6<? super T, K> fm6Var, Collection<? super K> collection) {
            super(oofVar);
            this.m = fm6Var;
            this.f = collection;
        }

        @Override // defpackage.mt0, defpackage.fxe
        public void clear() {
            this.f.clear();
            super.clear();
        }

        @Override // defpackage.mt0, defpackage.oof
        public void onComplete() {
            if (this.d) {
                return;
            }
            this.d = true;
            this.f.clear();
            this.a.onComplete();
        }

        @Override // defpackage.mt0, defpackage.oof
        public void onError(Throwable th) {
            if (this.d) {
                exd.onError(th);
                return;
            }
            this.d = true;
            this.f.clear();
            this.a.onError(th);
        }

        /* JADX WARN: Type inference incomplete: some casts might be missing */
        @Override // defpackage.oof
        public void onNext(T t) {
            if (this.d) {
                return;
            }
            if (this.e != 0) {
                this.a.onNext(null);
                return;
            }
            try {
                if (this.f.add(d3b.requireNonNull(this.m.apply(t), "The keySelector returned a null key"))) {
                    this.a.onNext((Object) t);
                } else {
                    this.b.request(1L);
                }
            } catch (Throwable th) {
                c(th);
            }
        }

        @Override // defpackage.fxe
        @g1b
        public T poll() throws Exception {
            T tPoll;
            while (true) {
                tPoll = this.c.poll();
                if (tPoll == null || this.f.add((Object) d3b.requireNonNull(this.m.apply(tPoll), "The keySelector returned a null key"))) {
                    break;
                }
                if (this.e == 2) {
                    this.b.request(1L);
                }
            }
            return tPoll;
        }

        @Override // defpackage.m5d
        public int requestFusion(int i) {
            return d(i);
        }
    }

    public yz5(ww5<T> ww5Var, fm6<? super T, K> fm6Var, Callable<? extends Collection<? super K>> callable) {
        super(ww5Var);
        this.c = fm6Var;
        this.d = callable;
    }

    @Override // defpackage.ww5
    public void subscribeActual(oof<? super T> oofVar) {
        try {
            this.b.subscribe((v76) new a(oofVar, this.c, (Collection) d3b.requireNonNull(this.d.call(), "The collectionSupplier returned a null collection. Null values are generally not allowed in 2.x operators and sources.")));
        } catch (Throwable th) {
            ez4.throwIfFatal(th);
            ps4.error(th, oofVar);
        }
    }
}
