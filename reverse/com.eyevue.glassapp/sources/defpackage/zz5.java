package defpackage;

import java.util.Collection;
import java.util.Objects;

/* JADX INFO: loaded from: classes6.dex */
public final class zz5<T, K> extends m1<T, T> {
    public final im6<? super T, K> c;
    public final sqf<? extends Collection<? super K>> d;

    public static final class a<T, K> extends lt0<T, T> {
        public final Collection<? super K> f;
        public final im6<? super T, K> m;

        public a(oof<? super T> actual, im6<? super T, K> keySelector, Collection<? super K> collection) {
            super(actual);
            this.m = keySelector;
            this.f = collection;
        }

        @Override // defpackage.lt0, defpackage.exe
        public void clear() {
            this.f.clear();
            super.clear();
        }

        @Override // defpackage.lt0, defpackage.oof
        public void onComplete() {
            if (this.d) {
                return;
            }
            this.d = true;
            this.f.clear();
            this.a.onComplete();
        }

        @Override // defpackage.lt0, defpackage.oof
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
                K kApply = this.m.apply(t);
                Objects.requireNonNull(kApply, "The keySelector returned a null key");
                if (this.f.add(kApply)) {
                    this.a.onNext((Object) t);
                } else {
                    this.b.request(1L);
                }
            } catch (Throwable th) {
                c(th);
            }
        }

        @Override // defpackage.exe
        @h1b
        public T poll() throws Throwable {
            T tPoll;
            while (true) {
                tPoll = this.c.poll();
                if (tPoll == null) {
                    break;
                }
                Collection<? super K> collection = this.f;
                K kApply = this.m.apply(tPoll);
                Objects.requireNonNull(kApply, "The keySelector returned a null key");
                if (collection.add(kApply)) {
                    break;
                }
                if (this.e == 2) {
                    this.b.request(1L);
                }
            }
            return tPoll;
        }

        @Override // defpackage.l5d
        public int requestFusion(int mode) {
            return d(mode);
        }
    }

    public zz5(vw5<T> source, im6<? super T, K> keySelector, sqf<? extends Collection<? super K>> collectionSupplier) {
        super(source);
        this.c = keySelector;
        this.d = collectionSupplier;
    }

    @Override // defpackage.vw5
    public void subscribeActual(oof<? super T> subscriber) {
        try {
            this.b.subscribe((u76) new a(subscriber, this.c, (Collection) bz4.nullCheck(this.d.get(), "The collectionSupplier returned a null Collection.")));
        } catch (Throwable th) {
            fz4.throwIfFatal(th);
            os4.error(th, subscriber);
        }
    }
}
