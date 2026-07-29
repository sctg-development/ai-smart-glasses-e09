package defpackage;

import java.util.Collection;

/* JADX INFO: loaded from: classes6.dex */
public final class m96<T, U extends Collection<? super T>> extends m1<T, U> {
    public final sqf<U> c;

    public static final class a<T, U extends Collection<? super T>> extends kw3<U> implements u76<T>, vof {
        private static final long serialVersionUID = -8134157938864266736L;
        public vof L;

        /* JADX WARN: Multi-variable type inference failed */
        public a(oof<? super U> actual, U collection) {
            super(actual);
            this.b = collection;
        }

        @Override // defpackage.kw3, defpackage.vof
        public void cancel() {
            super.cancel();
            this.L.cancel();
        }

        @Override // defpackage.oof
        public void onComplete() {
            complete(this.b);
        }

        @Override // defpackage.oof
        public void onError(Throwable t) {
            this.b = null;
            this.a.onError(t);
        }

        @Override // defpackage.oof
        public void onNext(T t) {
            Collection collection = (Collection) this.b;
            if (collection != null) {
                collection.add(t);
            }
        }

        @Override // defpackage.u76, defpackage.oof
        public void onSubscribe(vof s) {
            if (bpf.validate(this.L, s)) {
                this.L = s;
                this.a.onSubscribe(this);
                s.request(Long.MAX_VALUE);
            }
        }
    }

    public m96(vw5<T> source, sqf<U> collectionSupplier) {
        super(source);
        this.c = collectionSupplier;
    }

    @Override // defpackage.vw5
    public void subscribeActual(oof<? super U> s) {
        try {
            this.b.subscribe((u76) new a(s, (Collection) bz4.nullCheck(this.c.get(), "The collectionSupplier returned a null Collection.")));
        } catch (Throwable th) {
            fz4.throwIfFatal(th);
            os4.error(th, s);
        }
    }
}
