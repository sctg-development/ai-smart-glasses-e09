package defpackage;

import java.util.Collection;

/* JADX INFO: loaded from: classes6.dex */
public final class vfb<T, U extends Collection<? super T>> extends oxe<U> implements po6<U> {
    public final deb<T> a;
    public final sqf<U> b;

    public static final class a<T, U extends Collection<? super T>> implements wgb<T>, o84 {
        public final l1f<? super U> a;
        public U b;
        public o84 c;

        public a(l1f<? super U> actual, U collection) {
            this.a = actual;
            this.b = collection;
        }

        @Override // defpackage.o84
        public void dispose() {
            this.c.dispose();
        }

        @Override // defpackage.o84
        public boolean isDisposed() {
            return this.c.isDisposed();
        }

        @Override // defpackage.wgb, defpackage.yv9
        public void onComplete() {
            U u = this.b;
            this.b = null;
            this.a.onSuccess(u);
        }

        @Override // defpackage.wgb
        public void onError(Throwable t) {
            this.b = null;
            this.a.onError(t);
        }

        @Override // defpackage.wgb
        public void onNext(T t) {
            this.b.add(t);
        }

        @Override // defpackage.wgb, defpackage.yv9
        public void onSubscribe(o84 d) {
            if (c94.validate(this.c, d)) {
                this.c = d;
                this.a.onSubscribe(this);
            }
        }
    }

    public vfb(deb<T> source, final int defaultCapacityHint) {
        this.a = source;
        this.b = io6.createArrayList(defaultCapacityHint);
    }

    @Override // defpackage.po6
    public c4b<U> fuseToObservable() {
        return dxd.onAssembly(new tfb(this.a, this.b));
    }

    @Override // defpackage.oxe
    public void subscribeActual(l1f<? super U> t) {
        try {
            this.a.subscribe(new a(t, (Collection) bz4.nullCheck(this.b.get(), "The collectionSupplier returned a null Collection.")));
        } catch (Throwable th) {
            fz4.throwIfFatal(th);
            ur4.error(th, t);
        }
    }

    public vfb(deb<T> source, sqf<U> collectionSupplier) {
        this.a = source;
        this.b = collectionSupplier;
    }
}
