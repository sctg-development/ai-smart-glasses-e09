package defpackage;

import java.util.Objects;

/* JADX INFO: loaded from: classes6.dex */
public final class r56<T, R> extends oxe<R> {
    public final p1d<T> a;
    public final R b;
    public final ez0<R, ? super T, R> c;

    public static final class a<T, R> implements u76<T>, o84 {
        public final l1f<? super R> a;
        public final ez0<R, ? super T, R> b;
        public R c;
        public vof d;

        public a(l1f<? super R> actual, ez0<R, ? super T, R> reducer, R value) {
            this.a = actual;
            this.c = value;
            this.b = reducer;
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
            R r = this.c;
            if (r != null) {
                this.c = null;
                this.d = bpf.CANCELLED;
                this.a.onSuccess(r);
            }
        }

        @Override // defpackage.oof
        public void onError(Throwable e) {
            if (this.c == null) {
                dxd.onError(e);
                return;
            }
            this.c = null;
            this.d = bpf.CANCELLED;
            this.a.onError(e);
        }

        @Override // defpackage.oof
        public void onNext(T value) {
            R r = this.c;
            if (r != null) {
                try {
                    R rApply = this.b.apply(r, value);
                    Objects.requireNonNull(rApply, "The reducer returned a null value");
                    this.c = rApply;
                } catch (Throwable th) {
                    fz4.throwIfFatal(th);
                    this.d.cancel();
                    onError(th);
                }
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

    public r56(p1d<T> source, R seed, ez0<R, ? super T, R> reducer) {
        this.a = source;
        this.b = seed;
        this.c = reducer;
    }

    @Override // defpackage.oxe
    public void subscribeActual(l1f<? super R> observer) {
        this.a.subscribe(new a(observer, this.c, this.b));
    }
}
