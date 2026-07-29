package defpackage;

import java.util.Collection;
import java.util.concurrent.Callable;

/* JADX INFO: loaded from: classes6.dex */
public final class a7b<T, K> extends x3<T, T> {
    public final fm6<? super T, K> b;
    public final Callable<? extends Collection<? super K>> c;

    public static final class a<T, K> extends kt0<T, T> {
        public final Collection<? super K> f;
        public final fm6<? super T, K> m;

        public a(vgb<? super T> vgbVar, fm6<? super T, K> fm6Var, Collection<? super K> collection) {
            super(vgbVar);
            this.m = fm6Var;
            this.f = collection;
        }

        @Override // defpackage.kt0, defpackage.fxe
        public void clear() {
            this.f.clear();
            super.clear();
        }

        @Override // defpackage.kt0, defpackage.vgb, defpackage.zv9, defpackage.nh2
        public void onComplete() {
            if (this.d) {
                return;
            }
            this.d = true;
            this.f.clear();
            this.a.onComplete();
        }

        @Override // defpackage.kt0, defpackage.vgb, defpackage.zv9, defpackage.m1f, defpackage.nh2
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
        @Override // defpackage.vgb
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
                }
            } catch (Throwable th) {
                c(th);
            }
        }

        @Override // defpackage.fxe
        @g1b
        public T poll() throws Exception {
            T tPoll;
            do {
                tPoll = this.c.poll();
                if (tPoll == null) {
                    break;
                }
            } while (!this.f.add((Object) d3b.requireNonNull(this.m.apply(tPoll), "The keySelector returned a null key")));
            return tPoll;
        }

        @Override // defpackage.m5d
        public int requestFusion(int i) {
            return d(i);
        }
    }

    public a7b(eeb<T> eebVar, fm6<? super T, K> fm6Var, Callable<? extends Collection<? super K>> callable) {
        super(eebVar);
        this.b = fm6Var;
        this.c = callable;
    }

    @Override // io.reactivex.Observable
    public void subscribeActual(vgb<? super T> vgbVar) {
        try {
            this.a.subscribe(new a(vgbVar, this.b, (Collection) d3b.requireNonNull(this.c.call(), "The collectionSupplier returned a null collection. Null values are generally not allowed in 2.x operators and sources.")));
        } catch (Throwable th) {
            ez4.throwIfFatal(th);
            vr4.error(th, vgbVar);
        }
    }
}
