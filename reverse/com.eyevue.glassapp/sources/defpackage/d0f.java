package defpackage;

import java.util.Objects;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes6.dex */
public final class d0f<T, R> extends oxe<R> {
    public final n2f<T> a;
    public final im6<? super T, ? extends n2f<? extends R>> b;
    public final im6<? super Throwable, ? extends n2f<? extends R>> c;

    public static final class a<T, R> extends AtomicReference<o84> implements l1f<T>, o84 {
        private static final long serialVersionUID = 4375739915521278546L;
        public final l1f<? super R> a;
        public final im6<? super T, ? extends n2f<? extends R>> b;
        public final im6<? super Throwable, ? extends n2f<? extends R>> c;
        public o84 d;

        /* JADX INFO: renamed from: d0f$a$a, reason: collision with other inner class name */
        public final class C0313a implements l1f<R> {
            public C0313a() {
            }

            @Override // defpackage.l1f
            public void onError(Throwable e) {
                a.this.a.onError(e);
            }

            @Override // defpackage.l1f
            public void onSubscribe(o84 d) {
                c94.setOnce(a.this, d);
            }

            @Override // defpackage.l1f
            public void onSuccess(R value) {
                a.this.a.onSuccess(value);
            }
        }

        public a(l1f<? super R> actual, im6<? super T, ? extends n2f<? extends R>> onSuccessMapper, im6<? super Throwable, ? extends n2f<? extends R>> onErrorMapper) {
            this.a = actual;
            this.b = onSuccessMapper;
            this.c = onErrorMapper;
        }

        @Override // defpackage.o84
        public void dispose() {
            c94.dispose(this);
            this.d.dispose();
        }

        @Override // defpackage.o84
        public boolean isDisposed() {
            return c94.isDisposed(get());
        }

        @Override // defpackage.l1f
        public void onError(Throwable e) {
            try {
                n2f<? extends R> n2fVarApply = this.c.apply(e);
                Objects.requireNonNull(n2fVarApply, "The onErrorMapper returned a null SingleSource");
                n2f<? extends R> n2fVar = n2fVarApply;
                if (isDisposed()) {
                    return;
                }
                n2fVar.subscribe(new C0313a());
            } catch (Throwable th) {
                fz4.throwIfFatal(th);
                this.a.onError(new an2(e, th));
            }
        }

        @Override // defpackage.l1f
        public void onSubscribe(o84 d) {
            if (c94.validate(this.d, d)) {
                this.d = d;
                this.a.onSubscribe(this);
            }
        }

        @Override // defpackage.l1f
        public void onSuccess(T value) {
            try {
                n2f<? extends R> n2fVarApply = this.b.apply(value);
                Objects.requireNonNull(n2fVarApply, "The onSuccessMapper returned a null SingleSource");
                n2f<? extends R> n2fVar = n2fVarApply;
                if (isDisposed()) {
                    return;
                }
                n2fVar.subscribe(new C0313a());
            } catch (Throwable th) {
                fz4.throwIfFatal(th);
                this.a.onError(th);
            }
        }
    }

    public d0f(n2f<T> source, im6<? super T, ? extends n2f<? extends R>> onSuccessMapper, im6<? super Throwable, ? extends n2f<? extends R>> onErrorMapper) {
        this.a = source;
        this.b = onSuccessMapper;
        this.c = onErrorMapper;
    }

    @Override // defpackage.oxe
    public void subscribeActual(l1f<? super R> observer) {
        this.a.subscribe(new a(observer, this.b, this.c));
    }
}
