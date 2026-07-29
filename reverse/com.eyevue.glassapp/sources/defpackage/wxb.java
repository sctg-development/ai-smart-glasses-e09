package defpackage;

import java.util.Objects;

/* JADX INFO: loaded from: classes6.dex */
public final class wxb<T, R> extends lxb<R> {
    public final lxb<T> a;
    public final im6<? super T, ? extends R> b;

    public static final class a<T, R> implements cq2<T>, vof {
        public final cq2<? super R> a;
        public final im6<? super T, ? extends R> b;
        public vof c;
        public boolean d;

        public a(cq2<? super R> actual, im6<? super T, ? extends R> mapper) {
            this.a = actual;
            this.b = mapper;
        }

        @Override // defpackage.vof
        public void cancel() {
            this.c.cancel();
        }

        @Override // defpackage.oof
        public void onComplete() {
            if (this.d) {
                return;
            }
            this.d = true;
            this.a.onComplete();
        }

        @Override // defpackage.oof
        public void onError(Throwable t) {
            if (this.d) {
                dxd.onError(t);
            } else {
                this.d = true;
                this.a.onError(t);
            }
        }

        @Override // defpackage.oof
        public void onNext(T t) {
            if (this.d) {
                return;
            }
            try {
                R rApply = this.b.apply(t);
                Objects.requireNonNull(rApply, "The mapper returned a null value");
                this.a.onNext(rApply);
            } catch (Throwable th) {
                fz4.throwIfFatal(th);
                cancel();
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

        @Override // defpackage.cq2
        public boolean tryOnNext(T t) {
            if (this.d) {
                return false;
            }
            try {
                R rApply = this.b.apply(t);
                Objects.requireNonNull(rApply, "The mapper returned a null value");
                return this.a.tryOnNext(rApply);
            } catch (Throwable th) {
                fz4.throwIfFatal(th);
                cancel();
                onError(th);
                return false;
            }
        }
    }

    public static final class b<T, R> implements u76<T>, vof {
        public final oof<? super R> a;
        public final im6<? super T, ? extends R> b;
        public vof c;
        public boolean d;

        public b(oof<? super R> actual, im6<? super T, ? extends R> mapper) {
            this.a = actual;
            this.b = mapper;
        }

        @Override // defpackage.vof
        public void cancel() {
            this.c.cancel();
        }

        @Override // defpackage.oof
        public void onComplete() {
            if (this.d) {
                return;
            }
            this.d = true;
            this.a.onComplete();
        }

        @Override // defpackage.oof
        public void onError(Throwable t) {
            if (this.d) {
                dxd.onError(t);
            } else {
                this.d = true;
                this.a.onError(t);
            }
        }

        @Override // defpackage.oof
        public void onNext(T t) {
            if (this.d) {
                return;
            }
            try {
                R rApply = this.b.apply(t);
                Objects.requireNonNull(rApply, "The mapper returned a null value");
                this.a.onNext(rApply);
            } catch (Throwable th) {
                fz4.throwIfFatal(th);
                cancel();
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

    public wxb(lxb<T> source, im6<? super T, ? extends R> mapper) {
        this.a = source;
        this.b = mapper;
    }

    @Override // defpackage.lxb
    public int parallelism() {
        return this.a.parallelism();
    }

    @Override // defpackage.lxb
    public void subscribe(oof<? super R>[] subscribers) {
        oof<?>[] oofVarArrOnSubscribe = dxd.onSubscribe(this, subscribers);
        if (a(oofVarArrOnSubscribe)) {
            int length = oofVarArrOnSubscribe.length;
            oof<? super T>[] oofVarArr = new oof[length];
            for (int i = 0; i < length; i++) {
                oof<?> oofVar = oofVarArrOnSubscribe[i];
                if (oofVar instanceof cq2) {
                    oofVarArr[i] = new a((cq2) oofVar, this.b);
                } else {
                    oofVarArr[i] = new b(oofVar, this.b);
                }
            }
            this.a.subscribe(oofVarArr);
        }
    }
}
