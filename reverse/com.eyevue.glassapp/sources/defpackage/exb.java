package defpackage;

/* JADX INFO: loaded from: classes6.dex */
public final class exb<T> extends lxb<T> {
    public final lxb<T> a;
    public final tqc<? super T> b;

    public static abstract class a<T> implements cq2<T>, vof {
        public final tqc<? super T> a;
        public vof b;
        public boolean c;

        public a(tqc<? super T> predicate) {
            this.a = predicate;
        }

        @Override // defpackage.vof
        public final void cancel() {
            this.b.cancel();
        }

        @Override // defpackage.oof
        public final void onNext(T t) {
            if (tryOnNext(t) || this.c) {
                return;
            }
            this.b.request(1L);
        }

        @Override // defpackage.vof
        public final void request(long n) {
            this.b.request(n);
        }
    }

    public static final class b<T> extends a<T> {
        public final cq2<? super T> d;

        public b(cq2<? super T> actual, tqc<? super T> predicate) {
            super(predicate);
            this.d = actual;
        }

        @Override // defpackage.oof
        public void onComplete() {
            if (this.c) {
                return;
            }
            this.c = true;
            this.d.onComplete();
        }

        @Override // defpackage.oof
        public void onError(Throwable t) {
            if (this.c) {
                dxd.onError(t);
            } else {
                this.c = true;
                this.d.onError(t);
            }
        }

        @Override // defpackage.u76, defpackage.oof
        public void onSubscribe(vof s) {
            if (bpf.validate(this.b, s)) {
                this.b = s;
                this.d.onSubscribe(this);
            }
        }

        @Override // defpackage.cq2
        public boolean tryOnNext(T t) {
            if (!this.c) {
                try {
                    if (this.a.test(t)) {
                        return this.d.tryOnNext(t);
                    }
                } catch (Throwable th) {
                    fz4.throwIfFatal(th);
                    cancel();
                    onError(th);
                }
            }
            return false;
        }
    }

    public static final class c<T> extends a<T> {
        public final oof<? super T> d;

        public c(oof<? super T> actual, tqc<? super T> predicate) {
            super(predicate);
            this.d = actual;
        }

        @Override // defpackage.oof
        public void onComplete() {
            if (this.c) {
                return;
            }
            this.c = true;
            this.d.onComplete();
        }

        @Override // defpackage.oof
        public void onError(Throwable t) {
            if (this.c) {
                dxd.onError(t);
            } else {
                this.c = true;
                this.d.onError(t);
            }
        }

        @Override // defpackage.u76, defpackage.oof
        public void onSubscribe(vof s) {
            if (bpf.validate(this.b, s)) {
                this.b = s;
                this.d.onSubscribe(this);
            }
        }

        @Override // defpackage.cq2
        public boolean tryOnNext(T t) {
            if (!this.c) {
                try {
                    if (this.a.test(t)) {
                        this.d.onNext(t);
                        return true;
                    }
                } catch (Throwable th) {
                    fz4.throwIfFatal(th);
                    cancel();
                    onError(th);
                }
            }
            return false;
        }
    }

    public exb(lxb<T> source, tqc<? super T> predicate) {
        this.a = source;
        this.b = predicate;
    }

    @Override // defpackage.lxb
    public int parallelism() {
        return this.a.parallelism();
    }

    @Override // defpackage.lxb
    public void subscribe(oof<? super T>[] subscribers) {
        oof<?>[] oofVarArrOnSubscribe = dxd.onSubscribe(this, subscribers);
        if (a(oofVarArrOnSubscribe)) {
            int length = oofVarArrOnSubscribe.length;
            oof<? super T>[] oofVarArr = new oof[length];
            for (int i = 0; i < length; i++) {
                oof<?> oofVar = oofVarArrOnSubscribe[i];
                if (oofVar instanceof cq2) {
                    oofVarArr[i] = new b((cq2) oofVar, this.b);
                } else {
                    oofVarArr[i] = new c(oofVar, this.b);
                }
            }
            this.a.subscribe(oofVarArr);
        }
    }
}
