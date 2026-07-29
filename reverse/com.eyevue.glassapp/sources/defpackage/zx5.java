package defpackage;

import java.util.Objects;

/* JADX INFO: loaded from: classes6.dex */
public final class zx5<T, U> extends oxe<U> implements lo6<U> {
    public final vw5<T> a;
    public final sqf<? extends U> b;
    public final az0<? super U, ? super T> c;

    public static final class a<T, U> implements u76<T>, o84 {
        public final l1f<? super U> a;
        public final az0<? super U, ? super T> b;
        public final U c;
        public vof d;
        public boolean e;

        public a(l1f<? super U> actual, U u, az0<? super U, ? super T> collector) {
            this.a = actual;
            this.b = collector;
            this.c = u;
        }

        @Override // defpackage.o84
        public void dispose() {
            this.d.cancel();
            this.d = bpf.CANCELLED;
        }

        @Override // defpackage.o84
        public boolean isDisposed() {
            return this.d == bpf.CANCELLED;
        }

        @Override // defpackage.oof
        public void onComplete() {
            if (this.e) {
                return;
            }
            this.e = true;
            this.d = bpf.CANCELLED;
            this.a.onSuccess(this.c);
        }

        @Override // defpackage.oof
        public void onError(Throwable t) {
            if (this.e) {
                dxd.onError(t);
                return;
            }
            this.e = true;
            this.d = bpf.CANCELLED;
            this.a.onError(t);
        }

        @Override // defpackage.oof
        public void onNext(T t) {
            if (this.e) {
                return;
            }
            try {
                this.b.accept(this.c, t);
            } catch (Throwable th) {
                fz4.throwIfFatal(th);
                this.d.cancel();
                onError(th);
            }
        }

        @Override // defpackage.u76, defpackage.oof
        public void onSubscribe(vof s) {
            if (bpf.validate(this.d, s)) {
                this.d = s;
                this.a.onSubscribe(this);
                s.request(Long.MAX_VALUE);
            }
        }
    }

    public zx5(vw5<T> source, sqf<? extends U> initialSupplier, az0<? super U, ? super T> collector) {
        this.a = source;
        this.b = initialSupplier;
        this.c = collector;
    }

    @Override // defpackage.lo6
    public vw5<U> fuseToFlowable() {
        return dxd.onAssembly(new xx5(this.a, this.b, this.c));
    }

    @Override // defpackage.oxe
    public void subscribeActual(l1f<? super U> observer) {
        try {
            U u = this.b.get();
            Objects.requireNonNull(u, "The initialSupplier returned a null value");
            this.a.subscribe((u76) new a(observer, u, this.c));
        } catch (Throwable th) {
            fz4.throwIfFatal(th);
            ur4.error(th, observer);
        }
    }
}
