package defpackage;

import java.util.Objects;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes6.dex */
public final class yt9<T, R> extends b3<T, R> {
    public final im6<? super T, ? extends nw9<? extends R>> b;
    public final im6<? super Throwable, ? extends nw9<? extends R>> c;
    public final sqf<? extends nw9<? extends R>> d;

    public static final class a<T, R> extends AtomicReference<o84> implements yv9<T>, o84 {
        private static final long serialVersionUID = 4375739915521278546L;
        public final yv9<? super R> a;
        public final im6<? super T, ? extends nw9<? extends R>> b;
        public final im6<? super Throwable, ? extends nw9<? extends R>> c;
        public final sqf<? extends nw9<? extends R>> d;
        public o84 e;

        /* JADX INFO: renamed from: yt9$a$a, reason: collision with other inner class name */
        public final class C0805a implements yv9<R> {
            public C0805a() {
            }

            @Override // defpackage.yv9
            public void onComplete() {
                a.this.a.onComplete();
            }

            @Override // defpackage.yv9, defpackage.l1f
            public void onError(Throwable e) {
                a.this.a.onError(e);
            }

            @Override // defpackage.yv9
            public void onSubscribe(o84 d) {
                c94.setOnce(a.this, d);
            }

            @Override // defpackage.yv9
            public void onSuccess(R value) {
                a.this.a.onSuccess(value);
            }
        }

        public a(yv9<? super R> actual, im6<? super T, ? extends nw9<? extends R>> onSuccessMapper, im6<? super Throwable, ? extends nw9<? extends R>> onErrorMapper, sqf<? extends nw9<? extends R>> onCompleteSupplier) {
            this.a = actual;
            this.b = onSuccessMapper;
            this.c = onErrorMapper;
            this.d = onCompleteSupplier;
        }

        @Override // defpackage.o84
        public void dispose() {
            c94.dispose(this);
            this.e.dispose();
        }

        @Override // defpackage.o84
        public boolean isDisposed() {
            return c94.isDisposed(get());
        }

        @Override // defpackage.yv9
        public void onComplete() {
            try {
                nw9<? extends R> nw9Var = this.d.get();
                Objects.requireNonNull(nw9Var, "The onCompleteSupplier returned a null MaybeSource");
                nw9<? extends R> nw9Var2 = nw9Var;
                if (isDisposed()) {
                    return;
                }
                nw9Var2.subscribe(new C0805a());
            } catch (Throwable th) {
                fz4.throwIfFatal(th);
                this.a.onError(th);
            }
        }

        @Override // defpackage.yv9, defpackage.l1f
        public void onError(Throwable e) {
            try {
                nw9<? extends R> nw9VarApply = this.c.apply(e);
                Objects.requireNonNull(nw9VarApply, "The onErrorMapper returned a null MaybeSource");
                nw9<? extends R> nw9Var = nw9VarApply;
                if (isDisposed()) {
                    return;
                }
                nw9Var.subscribe(new C0805a());
            } catch (Throwable th) {
                fz4.throwIfFatal(th);
                this.a.onError(new an2(e, th));
            }
        }

        @Override // defpackage.yv9
        public void onSubscribe(o84 d) {
            if (c94.validate(this.e, d)) {
                this.e = d;
                this.a.onSubscribe(this);
            }
        }

        @Override // defpackage.yv9
        public void onSuccess(T value) {
            try {
                nw9<? extends R> nw9VarApply = this.b.apply(value);
                Objects.requireNonNull(nw9VarApply, "The onSuccessMapper returned a null MaybeSource");
                nw9<? extends R> nw9Var = nw9VarApply;
                if (isDisposed()) {
                    return;
                }
                nw9Var.subscribe(new C0805a());
            } catch (Throwable th) {
                fz4.throwIfFatal(th);
                this.a.onError(th);
            }
        }
    }

    public yt9(nw9<T> source, im6<? super T, ? extends nw9<? extends R>> onSuccessMapper, im6<? super Throwable, ? extends nw9<? extends R>> onErrorMapper, sqf<? extends nw9<? extends R>> onCompleteSupplier) {
        super(source);
        this.b = onSuccessMapper;
        this.c = onErrorMapper;
        this.d = onCompleteSupplier;
    }

    @Override // defpackage.fr9
    public void subscribeActual(yv9<? super R> observer) {
        this.a.subscribe(new a(observer, this.b, this.c, this.d));
    }
}
