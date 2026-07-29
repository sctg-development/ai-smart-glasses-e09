package defpackage;

import java.util.Objects;

/* JADX INFO: loaded from: classes6.dex */
public final class n56<T> extends m1<T, T> {
    public final ez0<T, T, T> c;

    public static final class a<T> extends kw3<T> implements u76<T> {
        private static final long serialVersionUID = -4663883003264602070L;
        public final ez0<T, T, T> L;
        public vof M;

        public a(oof<? super T> actual, ez0<T, T, T> reducer) {
            super(actual);
            this.L = reducer;
        }

        @Override // defpackage.kw3, defpackage.vof
        public void cancel() {
            super.cancel();
            this.M.cancel();
            this.M = bpf.CANCELLED;
        }

        @Override // defpackage.oof
        public void onComplete() {
            vof vofVar = this.M;
            bpf bpfVar = bpf.CANCELLED;
            if (vofVar == bpfVar) {
                return;
            }
            this.M = bpfVar;
            T t = this.b;
            if (t != null) {
                complete(t);
            } else {
                this.a.onComplete();
            }
        }

        @Override // defpackage.oof
        public void onError(Throwable t) {
            vof vofVar = this.M;
            bpf bpfVar = bpf.CANCELLED;
            if (vofVar == bpfVar) {
                dxd.onError(t);
            } else {
                this.M = bpfVar;
                this.a.onError(t);
            }
        }

        @Override // defpackage.oof
        public void onNext(T t) {
            if (this.M == bpf.CANCELLED) {
                return;
            }
            T t2 = this.b;
            if (t2 == null) {
                this.b = t;
                return;
            }
            try {
                T tApply = this.L.apply(t2, t);
                Objects.requireNonNull(tApply, "The reducer returned a null value");
                this.b = tApply;
            } catch (Throwable th) {
                fz4.throwIfFatal(th);
                this.M.cancel();
                onError(th);
            }
        }

        @Override // defpackage.u76, defpackage.oof
        public void onSubscribe(vof s) {
            if (bpf.validate(this.M, s)) {
                this.M = s;
                this.a.onSubscribe(this);
                s.request(Long.MAX_VALUE);
            }
        }
    }

    public n56(vw5<T> source, ez0<T, T, T> reducer) {
        super(source);
        this.c = reducer;
    }

    @Override // defpackage.vw5
    public void subscribeActual(oof<? super T> s) {
        this.b.subscribe((u76) new a(s, this.c));
    }
}
