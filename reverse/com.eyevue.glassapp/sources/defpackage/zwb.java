package defpackage;

/* JADX INFO: loaded from: classes6.dex */
public final class zwb<T> extends mxb<T> {
    public final mxb<T> a;
    public final su2<? super T> b;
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

    public static final class b<T> implements dq2<T>, vof {
        public final dq2<? super T> a;
        public final su2<? super T> b;
        public final fz0<? super Long, ? super Throwable, cxb> c;
        public vof d;
        public boolean e;

        public b(dq2<? super T> dq2Var, su2<? super T> su2Var, fz0<? super Long, ? super Throwable, cxb> fz0Var) {
            this.a = dq2Var;
            this.b = su2Var;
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
                    this.b.accept(t);
                    return this.a.tryOnNext(t);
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

    public static final class c<T> implements dq2<T>, vof {
        public final oof<? super T> a;
        public final su2<? super T> b;
        public final fz0<? super Long, ? super Throwable, cxb> c;
        public vof d;
        public boolean e;

        public c(oof<? super T> oofVar, su2<? super T> su2Var, fz0<? super Long, ? super Throwable, cxb> fz0Var) {
            this.a = oofVar;
            this.b = su2Var;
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
            if (tryOnNext(t)) {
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
                    this.b.accept(t);
                    this.a.onNext(t);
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

    public zwb(mxb<T> mxbVar, su2<? super T> su2Var, fz0<? super Long, ? super Throwable, cxb> fz0Var) {
        this.a = mxbVar;
        this.b = su2Var;
        this.c = fz0Var;
    }

    @Override // defpackage.mxb
    public int parallelism() {
        return this.a.parallelism();
    }

    @Override // defpackage.mxb
    public void subscribe(oof<? super T>[] oofVarArr) {
        if (a(oofVarArr)) {
            int length = oofVarArr.length;
            oof<? super T>[] oofVarArr2 = new oof[length];
            for (int i = 0; i < length; i++) {
                oof<? super T> oofVar = oofVarArr[i];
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
