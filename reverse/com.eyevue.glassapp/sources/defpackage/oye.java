package defpackage;

import java.util.Objects;

/* JADX INFO: loaded from: classes6.dex */
public final class oye<T, R> extends fr9<R> {
    public final oxe<T> a;
    public final im6<? super T, oza<R>> b;

    public static final class a<T, R> implements l1f<T>, o84 {
        public final yv9<? super R> a;
        public final im6<? super T, oza<R>> b;
        public o84 c;

        public a(yv9<? super R> downstream, im6<? super T, oza<R>> selector) {
            this.a = downstream;
            this.b = selector;
        }

        @Override // defpackage.o84
        public void dispose() {
            this.c.dispose();
        }

        @Override // defpackage.o84
        public boolean isDisposed() {
            return this.c.isDisposed();
        }

        @Override // defpackage.l1f
        public void onError(Throwable e) {
            this.a.onError(e);
        }

        @Override // defpackage.l1f
        public void onSubscribe(o84 d) {
            if (c94.validate(this.c, d)) {
                this.c = d;
                this.a.onSubscribe(this);
            }
        }

        @Override // defpackage.l1f
        public void onSuccess(T t) {
            try {
                oza<R> ozaVarApply = this.b.apply(t);
                Objects.requireNonNull(ozaVarApply, "The selector returned a null Notification");
                oza<R> ozaVar = ozaVarApply;
                if (ozaVar.isOnNext()) {
                    this.a.onSuccess(ozaVar.getValue());
                } else if (ozaVar.isOnComplete()) {
                    this.a.onComplete();
                } else {
                    this.a.onError(ozaVar.getError());
                }
            } catch (Throwable th) {
                fz4.throwIfFatal(th);
                this.a.onError(th);
            }
        }
    }

    public oye(oxe<T> source, im6<? super T, oza<R>> selector) {
        this.a = source;
        this.b = selector;
    }

    @Override // defpackage.fr9
    public void subscribeActual(yv9<? super R> observer) {
        this.a.subscribe(new a(observer, this.b));
    }
}
