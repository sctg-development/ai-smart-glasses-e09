package defpackage;

import java.util.Objects;

/* JADX INFO: loaded from: classes6.dex */
public final class qab<T, R> extends w3<T, deb<? extends R>> {
    public final im6<? super T, ? extends deb<? extends R>> b;
    public final im6<? super Throwable, ? extends deb<? extends R>> c;
    public final sqf<? extends deb<? extends R>> d;

    public static final class a<T, R> implements wgb<T>, o84 {
        public final wgb<? super deb<? extends R>> a;
        public final im6<? super T, ? extends deb<? extends R>> b;
        public final im6<? super Throwable, ? extends deb<? extends R>> c;
        public final sqf<? extends deb<? extends R>> d;
        public o84 e;

        public a(wgb<? super deb<? extends R>> actual, im6<? super T, ? extends deb<? extends R>> onNextMapper, im6<? super Throwable, ? extends deb<? extends R>> onErrorMapper, sqf<? extends deb<? extends R>> onCompleteSupplier) {
            this.a = actual;
            this.b = onNextMapper;
            this.c = onErrorMapper;
            this.d = onCompleteSupplier;
        }

        @Override // defpackage.o84
        public void dispose() {
            this.e.dispose();
        }

        @Override // defpackage.o84
        public boolean isDisposed() {
            return this.e.isDisposed();
        }

        @Override // defpackage.wgb, defpackage.yv9
        public void onComplete() {
            try {
                deb<? extends R> debVar = this.d.get();
                Objects.requireNonNull(debVar, "The onComplete ObservableSource returned is null");
                this.a.onNext(debVar);
                this.a.onComplete();
            } catch (Throwable th) {
                fz4.throwIfFatal(th);
                this.a.onError(th);
            }
        }

        @Override // defpackage.wgb
        public void onError(Throwable t) {
            try {
                deb<? extends R> debVarApply = this.c.apply(t);
                Objects.requireNonNull(debVarApply, "The onError ObservableSource returned is null");
                this.a.onNext(debVarApply);
                this.a.onComplete();
            } catch (Throwable th) {
                fz4.throwIfFatal(th);
                this.a.onError(new an2(t, th));
            }
        }

        @Override // defpackage.wgb
        public void onNext(T t) {
            try {
                deb<? extends R> debVarApply = this.b.apply(t);
                Objects.requireNonNull(debVarApply, "The onNext ObservableSource returned is null");
                this.a.onNext(debVarApply);
            } catch (Throwable th) {
                fz4.throwIfFatal(th);
                this.a.onError(th);
            }
        }

        @Override // defpackage.wgb, defpackage.yv9
        public void onSubscribe(o84 d) {
            if (c94.validate(this.e, d)) {
                this.e = d;
                this.a.onSubscribe(this);
            }
        }
    }

    public qab(deb<T> source, im6<? super T, ? extends deb<? extends R>> onNextMapper, im6<? super Throwable, ? extends deb<? extends R>> onErrorMapper, sqf<? extends deb<? extends R>> onCompleteSupplier) {
        super(source);
        this.b = onNextMapper;
        this.c = onErrorMapper;
        this.d = onCompleteSupplier;
    }

    @Override // defpackage.c4b
    public void subscribeActual(wgb<? super deb<? extends R>> t) {
        this.a.subscribe(new a(t, this.b, this.c, this.d));
    }
}
