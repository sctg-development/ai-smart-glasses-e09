package defpackage;

/* JADX INFO: loaded from: classes6.dex */
public final class g06<T> extends n1<T, T> {
    public final su2<? super T> c;
    public final su2<? super Throwable> d;
    public final j8 e;
    public final j8 f;

    public static final class a<T> extends it0<T, T> {
        public final j8 C;
        public final j8 F;
        public final su2<? super T> f;
        public final su2<? super Throwable> m;

        public a(dq2<? super T> dq2Var, su2<? super T> su2Var, su2<? super Throwable> su2Var2, j8 j8Var, j8 j8Var2) {
            super(dq2Var);
            this.f = su2Var;
            this.m = su2Var2;
            this.C = j8Var;
            this.F = j8Var2;
        }

        @Override // defpackage.it0, defpackage.oof
        public void onComplete() {
            if (this.d) {
                return;
            }
            try {
                this.C.run();
                this.d = true;
                this.a.onComplete();
                try {
                    this.F.run();
                } catch (Throwable th) {
                    ez4.throwIfFatal(th);
                    exd.onError(th);
                }
            } catch (Throwable th2) {
                c(th2);
            }
        }

        @Override // defpackage.it0, defpackage.oof
        public void onError(Throwable th) {
            if (this.d) {
                exd.onError(th);
                return;
            }
            this.d = true;
            try {
                this.m.accept(th);
                this.a.onError(th);
            } catch (Throwable th2) {
                ez4.throwIfFatal(th2);
                this.a.onError(new zm2(th, th2));
            }
            try {
                this.F.run();
            } catch (Throwable th3) {
                ez4.throwIfFatal(th3);
                exd.onError(th3);
            }
        }

        /* JADX WARN: Type inference incomplete: some casts might be missing */
        @Override // defpackage.oof
        public void onNext(T t) {
            if (this.d) {
                return;
            }
            if (this.e != 0) {
                this.a.onNext(null);
                return;
            }
            try {
                this.f.accept(t);
                this.a.onNext((Object) t);
            } catch (Throwable th) {
                c(th);
            }
        }

        @Override // defpackage.fxe
        @g1b
        public T poll() throws Exception {
            try {
                T tPoll = this.c.poll();
                if (tPoll != null) {
                    try {
                        this.f.accept(tPoll);
                        this.F.run();
                    } catch (Throwable th) {
                        try {
                            ez4.throwIfFatal(th);
                            try {
                                this.m.accept(th);
                                throw az4.throwIfThrowable(th);
                            } catch (Throwable th2) {
                                throw new zm2(th, th2);
                            }
                        } catch (Throwable th3) {
                            this.F.run();
                            throw th3;
                        }
                    }
                } else if (this.e == 1) {
                    this.C.run();
                    this.F.run();
                }
                return tPoll;
            } catch (Throwable th4) {
                ez4.throwIfFatal(th4);
                try {
                    this.m.accept(th4);
                    throw az4.throwIfThrowable(th4);
                } catch (Throwable th5) {
                    throw new zm2(th4, th5);
                }
            }
        }

        @Override // defpackage.m5d
        public int requestFusion(int i) {
            return d(i);
        }

        /* JADX WARN: Type inference incomplete: some casts might be missing */
        @Override // defpackage.dq2
        public boolean tryOnNext(T t) {
            if (this.d) {
                return false;
            }
            try {
                this.f.accept(t);
                return this.a.tryOnNext((Object) t);
            } catch (Throwable th) {
                c(th);
                return false;
            }
        }
    }

    public static final class b<T> extends mt0<T, T> {
        public final j8 C;
        public final j8 F;
        public final su2<? super T> f;
        public final su2<? super Throwable> m;

        public b(oof<? super T> oofVar, su2<? super T> su2Var, su2<? super Throwable> su2Var2, j8 j8Var, j8 j8Var2) {
            super(oofVar);
            this.f = su2Var;
            this.m = su2Var2;
            this.C = j8Var;
            this.F = j8Var2;
        }

        @Override // defpackage.mt0, defpackage.oof
        public void onComplete() {
            if (this.d) {
                return;
            }
            try {
                this.C.run();
                this.d = true;
                this.a.onComplete();
                try {
                    this.F.run();
                } catch (Throwable th) {
                    ez4.throwIfFatal(th);
                    exd.onError(th);
                }
            } catch (Throwable th2) {
                c(th2);
            }
        }

        @Override // defpackage.mt0, defpackage.oof
        public void onError(Throwable th) {
            if (this.d) {
                exd.onError(th);
                return;
            }
            this.d = true;
            try {
                this.m.accept(th);
                this.a.onError(th);
            } catch (Throwable th2) {
                ez4.throwIfFatal(th2);
                this.a.onError(new zm2(th, th2));
            }
            try {
                this.F.run();
            } catch (Throwable th3) {
                ez4.throwIfFatal(th3);
                exd.onError(th3);
            }
        }

        /* JADX WARN: Type inference incomplete: some casts might be missing */
        @Override // defpackage.oof
        public void onNext(T t) {
            if (this.d) {
                return;
            }
            if (this.e != 0) {
                this.a.onNext(null);
                return;
            }
            try {
                this.f.accept(t);
                this.a.onNext((Object) t);
            } catch (Throwable th) {
                c(th);
            }
        }

        @Override // defpackage.fxe
        @g1b
        public T poll() throws Exception {
            try {
                T tPoll = this.c.poll();
                if (tPoll != null) {
                    try {
                        this.f.accept(tPoll);
                        this.F.run();
                    } catch (Throwable th) {
                        try {
                            ez4.throwIfFatal(th);
                            try {
                                this.m.accept(th);
                                throw az4.throwIfThrowable(th);
                            } catch (Throwable th2) {
                                throw new zm2(th, th2);
                            }
                        } catch (Throwable th3) {
                            this.F.run();
                            throw th3;
                        }
                    }
                } else if (this.e == 1) {
                    this.C.run();
                    this.F.run();
                }
                return tPoll;
            } catch (Throwable th4) {
                ez4.throwIfFatal(th4);
                try {
                    this.m.accept(th4);
                    throw az4.throwIfThrowable(th4);
                } catch (Throwable th5) {
                    throw new zm2(th4, th5);
                }
            }
        }

        @Override // defpackage.m5d
        public int requestFusion(int i) {
            return d(i);
        }
    }

    public g06(ww5<T> ww5Var, su2<? super T> su2Var, su2<? super Throwable> su2Var2, j8 j8Var, j8 j8Var2) {
        super(ww5Var);
        this.c = su2Var;
        this.d = su2Var2;
        this.e = j8Var;
        this.f = j8Var2;
    }

    @Override // defpackage.ww5
    public void subscribeActual(oof<? super T> oofVar) {
        if (oofVar instanceof dq2) {
            this.b.subscribe((v76) new a((dq2) oofVar, this.c, this.d, this.e, this.f));
        } else {
            this.b.subscribe((v76) new b(oofVar, this.c, this.d, this.e, this.f));
        }
    }
}
