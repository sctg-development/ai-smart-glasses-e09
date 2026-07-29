package defpackage;

import java.util.Objects;

/* JADX INFO: loaded from: classes6.dex */
public final class p56<T> extends fr9<T> implements v47<T>, lo6<T> {
    public final vw5<T> a;
    public final ez0<T, T, T> b;

    public static final class a<T> implements u76<T>, o84 {
        public final yv9<? super T> a;
        public final ez0<T, T, T> b;
        public T c;
        public vof d;
        public boolean e;

        public a(yv9<? super T> actual, ez0<T, T, T> reducer) {
            this.a = actual;
            this.b = reducer;
        }

        @Override // defpackage.o84
        public void dispose() {
            this.d.cancel();
            this.e = true;
        }

        @Override // defpackage.o84
        public boolean isDisposed() {
            return this.e;
        }

        @Override // defpackage.oof
        public void onComplete() {
            if (this.e) {
                return;
            }
            this.e = true;
            T t = this.c;
            if (t != null) {
                this.a.onSuccess(t);
            } else {
                this.a.onComplete();
            }
        }

        @Override // defpackage.oof
        public void onError(Throwable t) {
            if (this.e) {
                dxd.onError(t);
            } else {
                this.e = true;
                this.a.onError(t);
            }
        }

        @Override // defpackage.oof
        public void onNext(T t) {
            if (this.e) {
                return;
            }
            T t2 = this.c;
            if (t2 == null) {
                this.c = t;
                return;
            }
            try {
                T tApply = this.b.apply(t2, t);
                Objects.requireNonNull(tApply, "The reducer returned a null value");
                this.c = tApply;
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

    public p56(vw5<T> source, ez0<T, T, T> reducer) {
        this.a = source;
        this.b = reducer;
    }

    @Override // defpackage.lo6
    public vw5<T> fuseToFlowable() {
        return dxd.onAssembly(new n56(this.a, this.b));
    }

    @Override // defpackage.v47
    public p1d<T> source() {
        return this.a;
    }

    @Override // defpackage.fr9
    public void subscribeActual(yv9<? super T> observer) {
        this.a.subscribe((u76) new a(observer, this.b));
    }
}
