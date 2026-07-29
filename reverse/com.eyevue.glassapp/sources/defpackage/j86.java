package defpackage;

import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes6.dex */
public final class j86<T> extends n1<T, T> {
    public final long c;

    public static final class a<T> extends AtomicBoolean implements v76<T>, vof {
        private static final long serialVersionUID = -5636543848937116287L;
        public final oof<? super T> a;
        public final long b;
        public boolean c;
        public vof d;
        public long e;

        public a(oof<? super T> oofVar, long j) {
            this.a = oofVar;
            this.b = j;
            this.e = j;
        }

        @Override // defpackage.vof
        public void cancel() {
            this.d.cancel();
        }

        @Override // defpackage.oof
        public void onComplete() {
            if (this.c) {
                return;
            }
            this.c = true;
            this.a.onComplete();
        }

        @Override // defpackage.oof
        public void onError(Throwable th) {
            if (this.c) {
                exd.onError(th);
                return;
            }
            this.c = true;
            this.d.cancel();
            this.a.onError(th);
        }

        @Override // defpackage.oof
        public void onNext(T t) {
            if (this.c) {
                return;
            }
            long j = this.e;
            long j2 = j - 1;
            this.e = j2;
            if (j > 0) {
                boolean z = j2 == 0;
                this.a.onNext(t);
                if (z) {
                    this.d.cancel();
                    onComplete();
                }
            }
        }

        @Override // defpackage.v76, defpackage.oof
        public void onSubscribe(vof vofVar) {
            if (cpf.validate(this.d, vofVar)) {
                this.d = vofVar;
                if (this.b != 0) {
                    this.a.onSubscribe(this);
                    return;
                }
                vofVar.cancel();
                this.c = true;
                ps4.complete(this.a);
            }
        }

        @Override // defpackage.vof
        public void request(long j) {
            if (cpf.validate(j)) {
                if (get() || !compareAndSet(false, true) || j < this.b) {
                    this.d.request(j);
                } else {
                    this.d.request(Long.MAX_VALUE);
                }
            }
        }
    }

    public j86(ww5<T> ww5Var, long j) {
        super(ww5Var);
        this.c = j;
    }

    @Override // defpackage.ww5
    public void subscribeActual(oof<? super T> oofVar) {
        this.b.subscribe((v76) new a(oofVar, this.c));
    }
}
