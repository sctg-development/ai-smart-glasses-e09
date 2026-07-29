package defpackage;

import java.util.Objects;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes6.dex */
public final class tze<T, R> extends oxe<R> {
    public final n2f<? extends T> a;
    public final im6<? super T, ? extends n2f<? extends R>> b;

    public static final class a<T, R> extends AtomicReference<o84> implements l1f<T>, o84 {
        private static final long serialVersionUID = 3258103020495908596L;
        public final l1f<? super R> a;
        public final im6<? super T, ? extends n2f<? extends R>> b;

        /* JADX INFO: renamed from: tze$a$a, reason: collision with other inner class name */
        public static final class C0703a<R> implements l1f<R> {
            public final AtomicReference<o84> a;
            public final l1f<? super R> b;

            public C0703a(AtomicReference<o84> parent, l1f<? super R> downstream) {
                this.a = parent;
                this.b = downstream;
            }

            @Override // defpackage.l1f
            public void onError(final Throwable e) {
                this.b.onError(e);
            }

            @Override // defpackage.l1f
            public void onSubscribe(final o84 d) {
                c94.replace(this.a, d);
            }

            @Override // defpackage.l1f
            public void onSuccess(final R value) {
                this.b.onSuccess(value);
            }
        }

        public a(l1f<? super R> actual, im6<? super T, ? extends n2f<? extends R>> mapper) {
            this.a = actual;
            this.b = mapper;
        }

        @Override // defpackage.o84
        public void dispose() {
            c94.dispose(this);
        }

        @Override // defpackage.o84
        public boolean isDisposed() {
            return c94.isDisposed(get());
        }

        @Override // defpackage.l1f
        public void onError(Throwable e) {
            this.a.onError(e);
        }

        @Override // defpackage.l1f
        public void onSubscribe(o84 d) {
            if (c94.setOnce(this, d)) {
                this.a.onSubscribe(this);
            }
        }

        @Override // defpackage.l1f
        public void onSuccess(T value) {
            try {
                n2f<? extends R> n2fVarApply = this.b.apply(value);
                Objects.requireNonNull(n2fVarApply, "The single returned by the mapper is null");
                n2f<? extends R> n2fVar = n2fVarApply;
                if (isDisposed()) {
                    return;
                }
                n2fVar.subscribe(new C0703a(this, this.a));
            } catch (Throwable th) {
                fz4.throwIfFatal(th);
                this.a.onError(th);
            }
        }
    }

    public tze(n2f<? extends T> source, im6<? super T, ? extends n2f<? extends R>> mapper) {
        this.b = mapper;
        this.a = source;
    }

    @Override // defpackage.oxe
    public void subscribeActual(l1f<? super R> downstream) {
        this.a.subscribe(new a(downstream, this.b));
    }
}
