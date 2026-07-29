package defpackage;

import java.util.Collection;

/* JADX INFO: loaded from: classes6.dex */
public final class tfb<T, U extends Collection<? super T>> extends w3<T, U> {
    public final sqf<U> b;

    public static final class a<T, U extends Collection<? super T>> implements wgb<T>, o84 {
        public final wgb<? super U> a;
        public o84 b;
        public U c;

        public a(wgb<? super U> actual, U collection) {
            this.a = actual;
            this.c = collection;
        }

        @Override // defpackage.o84
        public void dispose() {
            this.b.dispose();
        }

        @Override // defpackage.o84
        public boolean isDisposed() {
            return this.b.isDisposed();
        }

        @Override // defpackage.wgb, defpackage.yv9
        public void onComplete() {
            U u = this.c;
            this.c = null;
            this.a.onNext(u);
            this.a.onComplete();
        }

        @Override // defpackage.wgb
        public void onError(Throwable t) {
            this.c = null;
            this.a.onError(t);
        }

        @Override // defpackage.wgb
        public void onNext(T t) {
            this.c.add(t);
        }

        @Override // defpackage.wgb, defpackage.yv9
        public void onSubscribe(o84 d) {
            if (c94.validate(this.b, d)) {
                this.b = d;
                this.a.onSubscribe(this);
            }
        }
    }

    public tfb(deb<T> source, sqf<U> collectionSupplier) {
        super(source);
        this.b = collectionSupplier;
    }

    @Override // defpackage.c4b
    public void subscribeActual(wgb<? super U> t) {
        try {
            this.a.subscribe(new a(t, (Collection) bz4.nullCheck(this.b.get(), "The collectionSupplier returned a null Collection.")));
        } catch (Throwable th) {
            fz4.throwIfFatal(th);
            ur4.error(th, t);
        }
    }
}
