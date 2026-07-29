package defpackage;

import java.util.Objects;

/* JADX INFO: loaded from: classes6.dex */
public final class r66<T> extends m1<T, T> {
    public final ez0<T, T, T> c;

    public static final class a<T> implements u76<T>, vof {
        public final oof<? super T> a;
        public final ez0<T, T, T> b;
        public vof c;
        public T d;
        public boolean e;

        public a(oof<? super T> actual, ez0<T, T, T> accumulator) {
            this.a = actual;
            this.b = accumulator;
        }

        @Override // defpackage.vof
        public void cancel() {
            this.c.cancel();
        }

        @Override // defpackage.oof
        public void onComplete() {
            if (this.e) {
                return;
            }
            this.e = true;
            this.a.onComplete();
        }

        @Override // defpackage.oof
        public void onError(Throwable t) {
            if (this.e) {
                dxd.onError(t);
            } else {
                this.e = true;
                this.a.onError(t);
            }
        }

        /* JADX WARN: Type inference failed for: r4v2, types: [T, java.lang.Object] */
        @Override // defpackage.oof
        public void onNext(T t) {
            if (this.e) {
                return;
            }
            oof<? super T> oofVar = this.a;
            T t2 = this.d;
            if (t2 == null) {
                this.d = t;
                oofVar.onNext(t);
                return;
            }
            try {
                T tApply = this.b.apply(t2, t);
                Objects.requireNonNull(tApply, "The value returned by the accumulator is null");
                this.d = tApply;
                oofVar.onNext(tApply);
            } catch (Throwable th) {
                fz4.throwIfFatal(th);
                this.c.cancel();
                onError(th);
            }
        }

        @Override // defpackage.u76, defpackage.oof
        public void onSubscribe(vof s) {
            if (bpf.validate(this.c, s)) {
                this.c = s;
                this.a.onSubscribe(this);
            }
        }

        @Override // defpackage.vof
        public void request(long n) {
            this.c.request(n);
        }
    }

    public r66(vw5<T> source, ez0<T, T, T> accumulator) {
        super(source);
        this.c = accumulator;
    }

    @Override // defpackage.vw5
    public void subscribeActual(oof<? super T> s) {
        this.b.subscribe((u76) new a(s, this.c));
    }
}
