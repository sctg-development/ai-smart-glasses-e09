package defpackage;

import java.util.Objects;

/* JADX INFO: loaded from: classes6.dex */
public final class edb<T> extends w3<T, T> {
    public final ez0<T, T, T> b;

    public static final class a<T> implements wgb<T>, o84 {
        public final wgb<? super T> a;
        public final ez0<T, T, T> b;
        public o84 c;
        public T d;
        public boolean e;

        public a(wgb<? super T> actual, ez0<T, T, T> accumulator) {
            this.a = actual;
            this.b = accumulator;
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
            if (this.e) {
                return;
            }
            this.e = true;
            this.a.onComplete();
        }

        @Override // defpackage.wgb
        public void onError(Throwable t) {
            if (this.e) {
                dxd.onError(t);
            } else {
                this.e = true;
                this.a.onError(t);
            }
        }

        /* JADX WARN: Type inference failed for: r4v2, types: [T, java.lang.Object] */
        @Override // defpackage.wgb
        public void onNext(T t) {
            if (this.e) {
                return;
            }
            wgb<? super T> wgbVar = this.a;
            T t2 = this.d;
            if (t2 == null) {
                this.d = t;
                wgbVar.onNext(t);
                return;
            }
            try {
                T tApply = this.b.apply(t2, t);
                Objects.requireNonNull(tApply, "The value returned by the accumulator is null");
                this.d = tApply;
                wgbVar.onNext(tApply);
            } catch (Throwable th) {
                fz4.throwIfFatal(th);
                this.c.dispose();
                onError(th);
            }
        }

        @Override // defpackage.wgb, defpackage.yv9
        public void onSubscribe(o84 d) {
            if (c94.validate(this.c, d)) {
                this.c = d;
                this.a.onSubscribe(this);
            }
        }
    }

    public edb(deb<T> source, ez0<T, T, T> accumulator) {
        super(source);
        this.b = accumulator;
    }

    @Override // defpackage.c4b
    public void subscribeActual(wgb<? super T> t) {
        this.a.subscribe(new a(t, this.b));
    }
}
