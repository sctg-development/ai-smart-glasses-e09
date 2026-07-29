package defpackage;

import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes6.dex */
public final class f76<T> extends oxe<T> implements lo6<T> {
    public final vw5<T> a;
    public final T b;

    public static final class a<T> implements u76<T>, o84 {
        public final l1f<? super T> a;
        public final T b;
        public vof c;
        public boolean d;
        public T e;

        public a(l1f<? super T> actual, T defaultValue) {
            this.a = actual;
            this.b = defaultValue;
        }

        @Override // defpackage.o84
        public void dispose() {
            this.c.cancel();
            this.c = bpf.CANCELLED;
        }

        @Override // defpackage.o84
        public boolean isDisposed() {
            return this.c == bpf.CANCELLED;
        }

        @Override // defpackage.oof
        public void onComplete() {
            if (this.d) {
                return;
            }
            this.d = true;
            this.c = bpf.CANCELLED;
            T t = this.e;
            this.e = null;
            if (t == null) {
                t = this.b;
            }
            if (t != null) {
                this.a.onSuccess(t);
            } else {
                this.a.onError(new NoSuchElementException());
            }
        }

        @Override // defpackage.oof
        public void onError(Throwable t) {
            if (this.d) {
                dxd.onError(t);
                return;
            }
            this.d = true;
            this.c = bpf.CANCELLED;
            this.a.onError(t);
        }

        @Override // defpackage.oof
        public void onNext(T t) {
            if (this.d) {
                return;
            }
            if (this.e == null) {
                this.e = t;
                return;
            }
            this.d = true;
            this.c.cancel();
            this.c = bpf.CANCELLED;
            this.a.onError(new IllegalArgumentException("Sequence contains more than one element!"));
        }

        @Override // defpackage.u76, defpackage.oof
        public void onSubscribe(vof s) {
            if (bpf.validate(this.c, s)) {
                this.c = s;
                this.a.onSubscribe(this);
                s.request(Long.MAX_VALUE);
            }
        }
    }

    public f76(vw5<T> source, T defaultValue) {
        this.a = source;
        this.b = defaultValue;
    }

    @Override // defpackage.lo6
    public vw5<T> fuseToFlowable() {
        return dxd.onAssembly(new b76(this.a, this.b, true));
    }

    @Override // defpackage.oxe
    public void subscribeActual(l1f<? super T> observer) {
        this.a.subscribe((u76) new a(observer, this.b));
    }
}
