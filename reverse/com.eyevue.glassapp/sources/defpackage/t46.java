package defpackage;

import java.util.Objects;

/* JADX INFO: loaded from: classes6.dex */
public final class t46<T> extends m1<T, T> {
    public final im6<? super Throwable, ? extends p1d<? extends T>> c;

    public static final class a<T> extends wof implements u76<T> {
        private static final long serialVersionUID = 4063763155303814625L;
        public final oof<? super T> F;
        public final im6<? super Throwable, ? extends p1d<? extends T>> H;
        public boolean L;
        public boolean M;
        public long N;

        public a(oof<? super T> actual, im6<? super Throwable, ? extends p1d<? extends T>> nextSupplier) {
            super(false);
            this.F = actual;
            this.H = nextSupplier;
        }

        @Override // defpackage.oof
        public void onComplete() {
            if (this.M) {
                return;
            }
            this.M = true;
            this.L = true;
            this.F.onComplete();
        }

        @Override // defpackage.oof
        public void onError(Throwable t) {
            if (this.L) {
                if (this.M) {
                    dxd.onError(t);
                    return;
                } else {
                    this.F.onError(t);
                    return;
                }
            }
            this.L = true;
            try {
                p1d<? extends T> p1dVarApply = this.H.apply(t);
                Objects.requireNonNull(p1dVarApply, "The nextSupplier returned a null Publisher");
                p1d<? extends T> p1dVar = p1dVarApply;
                long j = this.N;
                if (j != 0) {
                    produced(j);
                }
                p1dVar.subscribe(this);
            } catch (Throwable th) {
                fz4.throwIfFatal(th);
                this.F.onError(new an2(t, th));
            }
        }

        @Override // defpackage.oof
        public void onNext(T t) {
            if (this.M) {
                return;
            }
            if (!this.L) {
                this.N++;
            }
            this.F.onNext(t);
        }

        @Override // defpackage.u76, defpackage.oof
        public void onSubscribe(vof s) {
            setSubscription(s);
        }
    }

    public t46(vw5<T> source, im6<? super Throwable, ? extends p1d<? extends T>> nextSupplier) {
        super(source);
        this.c = nextSupplier;
    }

    @Override // defpackage.vw5
    public void subscribeActual(oof<? super T> s) {
        a aVar = new a(s, this.c);
        s.onSubscribe(aVar);
        this.b.subscribe((u76) aVar);
    }
}
