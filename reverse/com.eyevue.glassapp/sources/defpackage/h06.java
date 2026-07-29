package defpackage;

/* JADX INFO: loaded from: classes6.dex */
public final class h06<T> extends m1<T, T> {
    public final tu2<? super T> c;
    public final tu2<? super Throwable> d;
    public final k8 e;
    public final k8 f;

    public static final class a<T> extends ht0<T, T> {
        public final k8 C;
        public final k8 F;
        public final tu2<? super T> f;
        public final tu2<? super Throwable> m;

        public a(cq2<? super T> actual, tu2<? super T> onNext, tu2<? super Throwable> onError, k8 onComplete, k8 onAfterTerminate) {
            super(actual);
            this.f = onNext;
            this.m = onError;
            this.C = onComplete;
            this.F = onAfterTerminate;
        }

        @Override // defpackage.ht0, defpackage.oof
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
                    fz4.throwIfFatal(th);
                    dxd.onError(th);
                }
            } catch (Throwable th2) {
                c(th2);
            }
        }

        @Override // defpackage.ht0, defpackage.oof
        public void onError(Throwable t) {
            if (this.d) {
                dxd.onError(t);
                return;
            }
            this.d = true;
            try {
                this.m.accept(t);
                this.a.onError(t);
            } catch (Throwable th) {
                fz4.throwIfFatal(th);
                this.a.onError(new an2(t, th));
            }
            try {
                this.F.run();
            } catch (Throwable th2) {
                fz4.throwIfFatal(th2);
                dxd.onError(th2);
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

        @Override // defpackage.exe
        @h1b
        public T poll() throws Exception {
            try {
                T tPoll = this.c.poll();
                if (tPoll != null) {
                    try {
                        this.f.accept(tPoll);
                        this.F.run();
                    } catch (Throwable th) {
                        try {
                            fz4.throwIfFatal(th);
                            try {
                                this.m.accept(th);
                                throw bz4.throwIfThrowable(th);
                            } catch (Throwable th2) {
                                fz4.throwIfFatal(th2);
                                throw new an2(th, th2);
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
                fz4.throwIfFatal(th4);
                try {
                    this.m.accept(th4);
                    throw bz4.throwIfThrowable(th4);
                } catch (Throwable th5) {
                    fz4.throwIfFatal(th5);
                    throw new an2(th4, th5);
                }
            }
        }

        @Override // defpackage.l5d
        public int requestFusion(int mode) {
            return d(mode);
        }

        /* JADX WARN: Type inference incomplete: some casts might be missing */
        @Override // defpackage.cq2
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

    public static final class b<T> extends lt0<T, T> {
        public final k8 C;
        public final k8 F;
        public final tu2<? super T> f;
        public final tu2<? super Throwable> m;

        public b(oof<? super T> actual, tu2<? super T> onNext, tu2<? super Throwable> onError, k8 onComplete, k8 onAfterTerminate) {
            super(actual);
            this.f = onNext;
            this.m = onError;
            this.C = onComplete;
            this.F = onAfterTerminate;
        }

        @Override // defpackage.lt0, defpackage.oof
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
                    fz4.throwIfFatal(th);
                    dxd.onError(th);
                }
            } catch (Throwable th2) {
                c(th2);
            }
        }

        @Override // defpackage.lt0, defpackage.oof
        public void onError(Throwable t) {
            if (this.d) {
                dxd.onError(t);
                return;
            }
            this.d = true;
            try {
                this.m.accept(t);
                this.a.onError(t);
            } catch (Throwable th) {
                fz4.throwIfFatal(th);
                this.a.onError(new an2(t, th));
            }
            try {
                this.F.run();
            } catch (Throwable th2) {
                fz4.throwIfFatal(th2);
                dxd.onError(th2);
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

        @Override // defpackage.exe
        @h1b
        public T poll() throws Exception {
            try {
                T tPoll = this.c.poll();
                if (tPoll != null) {
                    try {
                        this.f.accept(tPoll);
                        this.F.run();
                    } catch (Throwable th) {
                        try {
                            fz4.throwIfFatal(th);
                            try {
                                this.m.accept(th);
                                throw bz4.throwIfThrowable(th);
                            } catch (Throwable th2) {
                                fz4.throwIfFatal(th2);
                                throw new an2(th, th2);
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
                fz4.throwIfFatal(th4);
                try {
                    this.m.accept(th4);
                    throw bz4.throwIfThrowable(th4);
                } catch (Throwable th5) {
                    fz4.throwIfFatal(th5);
                    throw new an2(th4, th5);
                }
            }
        }

        @Override // defpackage.l5d
        public int requestFusion(int mode) {
            return d(mode);
        }
    }

    public h06(vw5<T> source, tu2<? super T> onNext, tu2<? super Throwable> onError, k8 onComplete, k8 onAfterTerminate) {
        super(source);
        this.c = onNext;
        this.d = onError;
        this.e = onComplete;
        this.f = onAfterTerminate;
    }

    @Override // defpackage.vw5
    public void subscribeActual(oof<? super T> s) {
        if (s instanceof cq2) {
            this.b.subscribe((u76) new a((cq2) s, this.c, this.d, this.e, this.f));
        } else {
            this.b.subscribe((u76) new b(s, this.c, this.d, this.e, this.f));
        }
    }
}
