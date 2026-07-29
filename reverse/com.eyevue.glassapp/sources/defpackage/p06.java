package defpackage;

import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes6.dex */
public final class p06<T> extends pxe<T> implements mo6<T> {
    public final ww5<T> a;
    public final long b;
    public final T c;

    public static final class a<T> implements v76<T>, p84 {
        public final m1f<? super T> a;
        public final long b;
        public final T c;
        public vof d;
        public long e;
        public boolean f;

        public a(m1f<? super T> m1fVar, long j, T t) {
            this.a = m1fVar;
            this.b = j;
            this.c = t;
        }

        @Override // defpackage.p84
        public void dispose() {
            this.d.cancel();
            this.d = cpf.CANCELLED;
        }

        @Override // defpackage.p84
        public boolean isDisposed() {
            return this.d == cpf.CANCELLED;
        }

        @Override // defpackage.oof
        public void onComplete() {
            this.d = cpf.CANCELLED;
            if (this.f) {
                return;
            }
            this.f = true;
            T t = this.c;
            if (t != null) {
                this.a.onSuccess(t);
            } else {
                this.a.onError(new NoSuchElementException());
            }
        }

        @Override // defpackage.oof
        public void onError(Throwable th) {
            if (this.f) {
                exd.onError(th);
                return;
            }
            this.f = true;
            this.d = cpf.CANCELLED;
            this.a.onError(th);
        }

        @Override // defpackage.oof
        public void onNext(T t) {
            if (this.f) {
                return;
            }
            long j = this.e;
            if (j != this.b) {
                this.e = j + 1;
                return;
            }
            this.f = true;
            this.d.cancel();
            this.d = cpf.CANCELLED;
            this.a.onSuccess(t);
        }

        @Override // defpackage.v76, defpackage.oof
        public void onSubscribe(vof vofVar) {
            if (cpf.validate(this.d, vofVar)) {
                this.d = vofVar;
                this.a.onSubscribe(this);
                vofVar.request(Long.MAX_VALUE);
            }
        }
    }

    public p06(ww5<T> ww5Var, long j, T t) {
        this.a = ww5Var;
        this.b = j;
        this.c = t;
    }

    @Override // defpackage.mo6
    public ww5<T> fuseToFlowable() {
        return exd.onAssembly(new k06(this.a, this.b, this.c, true));
    }

    @Override // defpackage.pxe
    public void subscribeActual(m1f<? super T> m1fVar) {
        this.a.subscribe((v76) new a(m1fVar, this.b, this.c));
    }
}
