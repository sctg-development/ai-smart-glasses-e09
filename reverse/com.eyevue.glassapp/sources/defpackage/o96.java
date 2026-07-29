package defpackage;

import java.util.Collection;

/* JADX INFO: loaded from: classes6.dex */
public final class o96<T, U extends Collection<? super T>> extends oxe<U> implements lo6<U> {
    public final vw5<T> a;
    public final sqf<U> b;

    public static final class a<T, U extends Collection<? super T>> implements u76<T>, o84 {
        public final l1f<? super U> a;
        public vof b;
        public U c;

        public a(l1f<? super U> actual, U collection) {
            this.a = actual;
            this.c = collection;
        }

        @Override // defpackage.o84
        public void dispose() {
            this.b.cancel();
            this.b = bpf.CANCELLED;
        }

        @Override // defpackage.o84
        public boolean isDisposed() {
            return this.b == bpf.CANCELLED;
        }

        @Override // defpackage.oof
        public void onComplete() {
            this.b = bpf.CANCELLED;
            this.a.onSuccess(this.c);
        }

        @Override // defpackage.oof
        public void onError(Throwable t) {
            this.c = null;
            this.b = bpf.CANCELLED;
            this.a.onError(t);
        }

        @Override // defpackage.oof
        public void onNext(T t) {
            this.c.add(t);
        }

        @Override // defpackage.u76, defpackage.oof
        public void onSubscribe(vof s) {
            if (bpf.validate(this.b, s)) {
                this.b = s;
                this.a.onSubscribe(this);
                s.request(Long.MAX_VALUE);
            }
        }
    }

    public o96(vw5<T> source) {
        this(source, q60.asSupplier());
    }

    @Override // defpackage.lo6
    public vw5<U> fuseToFlowable() {
        return dxd.onAssembly(new m96(this.a, this.b));
    }

    @Override // defpackage.oxe
    public void subscribeActual(l1f<? super U> observer) {
        try {
            this.a.subscribe((u76) new a(observer, (Collection) bz4.nullCheck(this.b.get(), "The collectionSupplier returned a null Collection.")));
        } catch (Throwable th) {
            fz4.throwIfFatal(th);
            ur4.error(th, observer);
        }
    }

    public o96(vw5<T> source, sqf<U> collectionSupplier) {
        this.a = source;
        this.b = collectionSupplier;
    }
}
