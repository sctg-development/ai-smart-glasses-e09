package defpackage;

import java.util.Objects;

/* JADX INFO: loaded from: classes6.dex */
public final class gdb<T, R> extends w3<T, R> {
    public final ez0<R, ? super T, R> b;
    public final sqf<R> c;

    public static final class a<T, R> implements wgb<T>, o84 {
        public final wgb<? super R> a;
        public final ez0<R, ? super T, R> b;
        public R c;
        public o84 d;
        public boolean e;

        public a(wgb<? super R> actual, ez0<R, ? super T, R> accumulator, R value) {
            this.a = actual;
            this.b = accumulator;
            this.c = value;
        }

        @Override // defpackage.o84
        public void dispose() {
            this.d.dispose();
        }

        @Override // defpackage.o84
        public boolean isDisposed() {
            return this.d.isDisposed();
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

        @Override // defpackage.wgb
        public void onNext(T t) {
            if (this.e) {
                return;
            }
            try {
                R rApply = this.b.apply(this.c, t);
                Objects.requireNonNull(rApply, "The accumulator returned a null value");
                this.c = rApply;
                this.a.onNext(rApply);
            } catch (Throwable th) {
                fz4.throwIfFatal(th);
                this.d.dispose();
                onError(th);
            }
        }

        @Override // defpackage.wgb, defpackage.yv9
        public void onSubscribe(o84 o84Var) {
            if (c94.validate(this.d, o84Var)) {
                this.d = o84Var;
                this.a.onSubscribe(this);
                this.a.onNext(this.c);
            }
        }
    }

    public gdb(deb<T> source, sqf<R> seedSupplier, ez0<R, ? super T, R> accumulator) {
        super(source);
        this.b = accumulator;
        this.c = seedSupplier;
    }

    @Override // defpackage.c4b
    public void subscribeActual(wgb<? super R> t) {
        try {
            R r = this.c.get();
            Objects.requireNonNull(r, "The seed supplied is null");
            this.a.subscribe(new a(t, this.b, r));
        } catch (Throwable th) {
            fz4.throwIfFatal(th);
            ur4.error(th, t);
        }
    }
}
