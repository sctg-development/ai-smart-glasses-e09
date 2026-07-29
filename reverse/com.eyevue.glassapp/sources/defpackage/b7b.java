package defpackage;

import java.util.Collection;
import java.util.Objects;

/* JADX INFO: loaded from: classes6.dex */
public final class b7b<T, K> extends w3<T, T> {
    public final im6<? super T, K> b;
    public final sqf<? extends Collection<? super K>> c;

    public static final class a<T, K> extends jt0<T, T> {
        public final Collection<? super K> f;
        public final im6<? super T, K> m;

        public a(wgb<? super T> actual, im6<? super T, K> keySelector, Collection<? super K> collection) {
            super(actual);
            this.m = keySelector;
            this.f = collection;
        }

        @Override // defpackage.jt0, defpackage.exe
        public void clear() {
            this.f.clear();
            super.clear();
        }

        @Override // defpackage.jt0, defpackage.wgb, defpackage.yv9
        public void onComplete() {
            if (this.d) {
                return;
            }
            this.d = true;
            this.f.clear();
            this.a.onComplete();
        }

        @Override // defpackage.jt0, defpackage.wgb
        public void onError(Throwable e) {
            if (this.d) {
                dxd.onError(e);
                return;
            }
            this.d = true;
            this.f.clear();
            this.a.onError(e);
        }

        /* JADX WARN: Type inference incomplete: some casts might be missing */
        @Override // defpackage.wgb
        public void onNext(T t) {
            if (this.d) {
                return;
            }
            if (this.e != 0) {
                this.a.onNext(null);
                return;
            }
            try {
                K kApply = this.m.apply(t);
                Objects.requireNonNull(kApply, "The keySelector returned a null key");
                if (this.f.add(kApply)) {
                    this.a.onNext((Object) t);
                }
            } catch (Throwable th) {
                c(th);
            }
        }

        @Override // defpackage.exe
        @h1b
        public T poll() throws Throwable {
            T tPoll;
            Collection<? super K> collection;
            K kApply;
            do {
                tPoll = this.c.poll();
                if (tPoll == null) {
                    break;
                }
                collection = this.f;
                kApply = this.m.apply(tPoll);
                Objects.requireNonNull(kApply, "The keySelector returned a null key");
            } while (!collection.add(kApply));
            return tPoll;
        }

        @Override // defpackage.l5d
        public int requestFusion(int mode) {
            return d(mode);
        }
    }

    public b7b(deb<T> source, im6<? super T, K> keySelector, sqf<? extends Collection<? super K>> collectionSupplier) {
        super(source);
        this.b = keySelector;
        this.c = collectionSupplier;
    }

    @Override // defpackage.c4b
    public void subscribeActual(wgb<? super T> observer) {
        try {
            this.a.subscribe(new a(observer, this.b, (Collection) bz4.nullCheck(this.c.get(), "The collectionSupplier returned a null Collection.")));
        } catch (Throwable th) {
            fz4.throwIfFatal(th);
            ur4.error(th, observer);
        }
    }
}
