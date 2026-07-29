package defpackage;

/* JADX INFO: loaded from: classes6.dex */
public final class fxb<T> extends mxb<T> {
    public final mxb<T> a;
    public final sqc<? super T> b;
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

    public static abstract class b<T> implements dq2<T>, vof {
        public final sqc<? super T> a;
        public final fz0<? super Long, ? super Throwable, cxb> b;
        public vof c;
        public boolean d;

        public b(sqc<? super T> sqcVar, fz0<? super Long, ? super Throwable, cxb> fz0Var) {
            this.a = sqcVar;
            this.b = fz0Var;
        }

        @Override // defpackage.vof
        public final void cancel() {
            this.c.cancel();
        }

        @Override // defpackage.oof
        public final void onNext(T t) {
            if (tryOnNext(t) || this.d) {
                return;
            }
            this.c.request(1L);
        }

        @Override // defpackage.vof
        public final void request(long j) {
            this.c.request(j);
        }
    }

    public static final class c<T> extends b<T> {
        public final dq2<? super T> e;

        public c(dq2<? super T> dq2Var, sqc<? super T> sqcVar, fz0<? super Long, ? super Throwable, cxb> fz0Var) {
            super(sqcVar, fz0Var);
            this.e = dq2Var;
        }

        @Override // defpackage.oof
        public void onComplete() {
            if (this.d) {
                return;
            }
            this.d = true;
            this.e.onComplete();
        }

        @Override // defpackage.oof
        public void onError(Throwable th) {
            if (this.d) {
                exd.onError(th);
            } else {
                this.d = true;
                this.e.onError(th);
            }
        }

        @Override // defpackage.v76, defpackage.oof
        public void onSubscribe(vof vofVar) {
            if (cpf.validate(this.c, vofVar)) {
                this.c = vofVar;
                this.e.onSubscribe(this);
            }
        }

        @Override // defpackage.dq2
        public boolean tryOnNext(T t) {
            int i;
            if (!this.d) {
                long j = 0;
                do {
                    try {
                        return this.a.test(t) && this.e.tryOnNext(t);
                    } catch (Throwable th) {
                        ez4.throwIfFatal(th);
                        try {
                            j++;
                            i = a.a[((cxb) d3b.requireNonNull(this.b.apply(Long.valueOf(j), th), "The errorHandler returned a null item")).ordinal()];
                        } catch (Throwable th2) {
                            ez4.throwIfFatal(th2);
                            cancel();
                            onError(new zm2(th, th2));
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
            return false;
        }
    }

    public static final class d<T> extends b<T> {
        public final oof<? super T> e;

        public d(oof<? super T> oofVar, sqc<? super T> sqcVar, fz0<? super Long, ? super Throwable, cxb> fz0Var) {
            super(sqcVar, fz0Var);
            this.e = oofVar;
        }

        @Override // defpackage.oof
        public void onComplete() {
            if (this.d) {
                return;
            }
            this.d = true;
            this.e.onComplete();
        }

        @Override // defpackage.oof
        public void onError(Throwable th) {
            if (this.d) {
                exd.onError(th);
            } else {
                this.d = true;
                this.e.onError(th);
            }
        }

        @Override // defpackage.v76, defpackage.oof
        public void onSubscribe(vof vofVar) {
            if (cpf.validate(this.c, vofVar)) {
                this.c = vofVar;
                this.e.onSubscribe(this);
            }
        }

        @Override // defpackage.dq2
        public boolean tryOnNext(T t) {
            int i;
            if (!this.d) {
                long j = 0;
                do {
                    try {
                        if (!this.a.test(t)) {
                            return false;
                        }
                        this.e.onNext(t);
                        return true;
                    } catch (Throwable th) {
                        ez4.throwIfFatal(th);
                        try {
                            j++;
                            i = a.a[((cxb) d3b.requireNonNull(this.b.apply(Long.valueOf(j), th), "The errorHandler returned a null item")).ordinal()];
                        } catch (Throwable th2) {
                            ez4.throwIfFatal(th2);
                            cancel();
                            onError(new zm2(th, th2));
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
            return false;
        }
    }

    public fxb(mxb<T> mxbVar, sqc<? super T> sqcVar, fz0<? super Long, ? super Throwable, cxb> fz0Var) {
        this.a = mxbVar;
        this.b = sqcVar;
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
                    oofVarArr2[i] = new c((dq2) oofVar, this.b, this.c);
                } else {
                    oofVarArr2[i] = new d(oofVar, this.b, this.c);
                }
            }
            this.a.subscribe(oofVarArr2);
        }
    }
}
