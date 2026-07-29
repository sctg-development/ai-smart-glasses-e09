package defpackage;

import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes6.dex */
public final class g36<T> extends pxe<T> {
    public final p1d<T> a;
    public final T b;

    public static final class a<T> implements v76<T>, p84 {
        public final m1f<? super T> a;
        public final T b;
        public vof c;
        public T d;

        public a(m1f<? super T> m1fVar, T t) {
            this.a = m1fVar;
            this.b = t;
        }

        @Override // defpackage.p84
        public void dispose() {
            this.c.cancel();
            this.c = cpf.CANCELLED;
        }

        @Override // defpackage.p84
        public boolean isDisposed() {
            return this.c == cpf.CANCELLED;
        }

        @Override // defpackage.oof
        public void onComplete() {
            this.c = cpf.CANCELLED;
            T t = this.d;
            if (t != null) {
                this.d = null;
                this.a.onSuccess(t);
                return;
            }
            T t2 = this.b;
            if (t2 != null) {
                this.a.onSuccess(t2);
            } else {
                this.a.onError(new NoSuchElementException());
            }
        }

        @Override // defpackage.oof
        public void onError(Throwable th) {
            this.c = cpf.CANCELLED;
            this.d = null;
            this.a.onError(th);
        }

        @Override // defpackage.oof
        public void onNext(T t) {
            this.d = t;
        }

        @Override // defpackage.v76, defpackage.oof
        public void onSubscribe(vof vofVar) {
            if (cpf.validate(this.c, vofVar)) {
                this.c = vofVar;
                this.a.onSubscribe(this);
                vofVar.request(Long.MAX_VALUE);
            }
        }
    }

    public g36(p1d<T> p1dVar, T t) {
        this.a = p1dVar;
        this.b = t;
    }

    @Override // defpackage.pxe
    public void subscribeActual(m1f<? super T> m1fVar) {
        this.a.subscribe(new a(m1fVar, this.b));
    }
}
