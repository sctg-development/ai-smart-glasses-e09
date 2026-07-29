package defpackage;

import java.util.Objects;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes6.dex */
public final class hu9<T, R> extends b3<T, R> {
    public final im6<? super T, ? extends nw9<? extends R>> b;

    public static final class a<T, R> extends AtomicReference<o84> implements yv9<T>, o84 {
        private static final long serialVersionUID = 4375739915521278546L;
        public final yv9<? super R> a;
        public final im6<? super T, ? extends nw9<? extends R>> b;
        public o84 c;

        /* JADX INFO: renamed from: hu9$a$a, reason: collision with other inner class name */
        public final class C0409a implements yv9<R> {
            public C0409a() {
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

        public a(yv9<? super R> actual, im6<? super T, ? extends nw9<? extends R>> mapper) {
            this.a = actual;
            this.b = mapper;
        }

        @Override // defpackage.o84
        public void dispose() {
            c94.dispose(this);
            this.c.dispose();
        }

        @Override // defpackage.o84
        public boolean isDisposed() {
            return c94.isDisposed(get());
        }

        @Override // defpackage.yv9
        public void onComplete() {
            this.a.onComplete();
        }

        @Override // defpackage.yv9, defpackage.l1f
        public void onError(Throwable e) {
            this.a.onError(e);
        }

        @Override // defpackage.yv9
        public void onSubscribe(o84 d) {
            if (c94.validate(this.c, d)) {
                this.c = d;
                this.a.onSubscribe(this);
            }
        }

        @Override // defpackage.yv9
        public void onSuccess(T value) {
            try {
                nw9<? extends R> nw9VarApply = this.b.apply(value);
                Objects.requireNonNull(nw9VarApply, "The mapper returned a null MaybeSource");
                nw9<? extends R> nw9Var = nw9VarApply;
                if (isDisposed()) {
                    return;
                }
                nw9Var.subscribe(new C0409a());
            } catch (Throwable th) {
                fz4.throwIfFatal(th);
                this.a.onError(th);
            }
        }
    }

    public hu9(nw9<T> source, im6<? super T, ? extends nw9<? extends R>> mapper) {
        super(source);
        this.b = mapper;
    }

    @Override // defpackage.fr9
    public void subscribeActual(yv9<? super R> observer) {
        this.a.subscribe(new a(observer, this.b));
    }
}
