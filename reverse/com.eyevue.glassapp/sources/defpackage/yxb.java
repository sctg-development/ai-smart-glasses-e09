package defpackage;

/* JADX INFO: loaded from: classes6.dex */
public final class yxb<T, R> extends mxb<R> {
    public final mxb<T> a;
    public final fm6<? super T, ? extends R> b;
    public final fz0<? super Long, ? super Throwable, cxb> c;

    public static /* synthetic */ class a {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[cxb.values().length];
            a = iArr;
            try {
                iArr[cxb.RETRY.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[cxb.SKIP.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                a[cxb.STOP.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    public static final class b<T, R> implements dq2<T>, vof {
        public final dq2<? super R> a;
        public final fm6<? super T, ? extends R> b;
        public final fz0<? super Long, ? super Throwable, cxb> c;
        public vof d;
        public boolean e;

        public b(dq2<? super R> dq2Var, fm6<? super T, ? extends R> fm6Var, fz0<? super Long, ? super Throwable, cxb> fz0Var) {
            this.a = dq2Var;
            this.b = fm6Var;
            this.c = fz0Var;
        }

        @Override // defpackage.vof
        public void cancel() {
            this.d.cancel();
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
        public void onError(Throwable th) {
            if (this.e) {
                exd.onError(th);
            } else {
                this.e = true;
                this.a.onError(th);
            }
        }

        @Override // defpackage.oof
        public void onNext(T t) {
            if (tryOnNext(t) || this.e) {
                return;
            }
            this.d.request(1L);
        }

        @Override // defpackage.v76, defpackage.oof
        public void onSubscribe(vof vofVar) {
            if (cpf.validate(this.d, vofVar)) {
                this.d = vofVar;
                this.a.onSubscribe(this);
            }
        }

        @Override // defpackage.vof
        public void request(long j) {
            this.d.request(j);
        }

        @Override // defpackage.dq2
        public boolean tryOnNext(T t) {
            int i;
            if (this.e) {
                return false;
            }
            long j = 0;
            do {
                try {
                    return this.a.tryOnNext(d3b.requireNonNull(this.b.apply(t), "The mapper returned a null value"));
                } catch (Throwable th) {
                    ez4.throwIfFatal(th);
                    try {
                        j++;
                        i = a.a[((cxb) d3b.requireNonNull(this.c.apply(Long.valueOf(j), th), "The errorHandler returned a null item")).ordinal()];
                    } catch (Throwable th2) {
                        ez4.throwIfFatal(th2);
                        cancel();
                        onError(new zm2(th, th2));
                        return false;
                    }
                }
            } while (i == 1);
            if (i != 2) {
                if (i != 3) {
                    cancel();
                    onError(th);
                    return false;
                }
                cancel();
                onComplete();
            }
            return false;
        }
    }

    public static final class c<T, R> implements dq2<T>, vof {
        public final oof<? super R> a;
        public final fm6<? super T, ? extends R> b;
        public final fz0<? super Long, ? super Throwable, cxb> c;
        public vof d;
        public boolean e;

        public c(oof<? super R> oofVar, fm6<? super T, ? extends R> fm6Var, fz0<? super Long, ? super Throwable, cxb> fz0Var) {
            this.a = oofVar;
            this.b = fm6Var;
            this.c = fz0Var;
        }

        @Override // defpackage.vof
        public void cancel() {
            this.d.cancel();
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
        public void onError(Throwable th) {
            if (this.e) {
                exd.onError(th);
            } else {
                this.e = true;
                this.a.onError(th);
            }
        }

        @Override // defpackage.oof
        public void onNext(T t) {
            if (tryOnNext(t) || this.e) {
                return;
            }
            this.d.request(1L);
        }

        @Override // defpackage.v76, defpackage.oof
        public void onSubscribe(vof vofVar) {
            if (cpf.validate(this.d, vofVar)) {
                this.d = vofVar;
                this.a.onSubscribe(this);
            }
        }

        @Override // defpackage.vof
        public void request(long j) {
            this.d.request(j);
        }

        @Override // defpackage.dq2
        public boolean tryOnNext(T t) {
            int i;
            if (this.e) {
                return false;
            }
            long j = 0;
            do {
                try {
                    this.a.onNext(d3b.requireNonNull(this.b.apply(t), "The mapper returned a null value"));
                    return true;
                } catch (Throwable th) {
                    ez4.throwIfFatal(th);
                    try {
                        j++;
                        i = a.a[((cxb) d3b.requireNonNull(this.c.apply(Long.valueOf(j), th), "The errorHandler returned a null item")).ordinal()];
                    } catch (Throwable th2) {
                        ez4.throwIfFatal(th2);
                        cancel();
                        onError(new zm2(th, th2));
                        return false;
                    }
                }
            } while (i == 1);
            if (i != 2) {
                if (i != 3) {
                    cancel();
                    onError(th);
                    return false;
                }
                cancel();
                onComplete();
            }
            return false;
        }
    }

    public yxb(mxb<T> mxbVar, fm6<? super T, ? extends R> fm6Var, fz0<? super Long, ? super Throwable, cxb> fz0Var) {
        this.a = mxbVar;
        this.b = fm6Var;
        this.c = fz0Var;
    }

    @Override // defpackage.mxb
    public int parallelism() {
        return this.a.parallelism();
    }

    @Override // defpackage.mxb
    public void subscribe(oof<? super R>[] oofVarArr) {
        if (a(oofVarArr)) {
            int length = oofVarArr.length;
            oof<? super T>[] oofVarArr2 = new oof[length];
            for (int i = 0; i < length; i++) {
                oof<? super R> oofVar = oofVarArr[i];
                if (oofVar instanceof dq2) {
                    oofVarArr2[i] = new b((dq2) oofVar, this.b, this.c);
                } else {
                    oofVarArr2[i] = new c(oofVar, this.b, this.c);
                }
            }
            this.a.subscribe(oofVarArr2);
        }
    }
}
