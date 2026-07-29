package defpackage;

import java.util.Objects;

/* JADX INFO: loaded from: classes6.dex */
public final class gxb<T> extends lxb<T> {
    public final lxb<T> a;
    public final tqc<? super T> b;
    public final ez0<? super Long, ? super Throwable, bxb> c;

    public static /* synthetic */ class a {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[bxb.values().length];
            a = iArr;
            try {
                iArr[bxb.RETRY.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[bxb.SKIP.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                a[bxb.STOP.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    public static abstract class b<T> implements cq2<T>, vof {
        public final tqc<? super T> a;
        public final ez0<? super Long, ? super Throwable, bxb> b;
        public vof c;
        public boolean d;

        public b(tqc<? super T> predicate, ez0<? super Long, ? super Throwable, bxb> errorHandler) {
            this.a = predicate;
            this.b = errorHandler;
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
        public final void request(long n) {
            this.c.request(n);
        }
    }

    public static final class c<T> extends b<T> {
        public final cq2<? super T> e;

        public c(cq2<? super T> actual, tqc<? super T> predicate, ez0<? super Long, ? super Throwable, bxb> errorHandler) {
            super(predicate, errorHandler);
            this.e = actual;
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
        public void onError(Throwable t) {
            if (this.d) {
                dxd.onError(t);
            } else {
                this.d = true;
                this.e.onError(t);
            }
        }

        @Override // defpackage.u76, defpackage.oof
        public void onSubscribe(vof s) {
            if (bpf.validate(this.c, s)) {
                this.c = s;
                this.e.onSubscribe(this);
            }
        }

        @Override // defpackage.cq2
        public boolean tryOnNext(T t) {
            int i;
            if (!this.d) {
                long j = 0;
                do {
                    try {
                        return this.a.test(t) && this.e.tryOnNext(t);
                    } catch (Throwable th) {
                        fz4.throwIfFatal(th);
                        try {
                            j++;
                            bxb bxbVarApply = this.b.apply(Long.valueOf(j), th);
                            Objects.requireNonNull(bxbVarApply, "The errorHandler returned a null ParallelFailureHandling");
                            i = a.a[bxbVarApply.ordinal()];
                        } catch (Throwable th2) {
                            fz4.throwIfFatal(th2);
                            cancel();
                            onError(new an2(th, th2));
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

        public d(oof<? super T> actual, tqc<? super T> predicate, ez0<? super Long, ? super Throwable, bxb> errorHandler) {
            super(predicate, errorHandler);
            this.e = actual;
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
        public void onError(Throwable t) {
            if (this.d) {
                dxd.onError(t);
            } else {
                this.d = true;
                this.e.onError(t);
            }
        }

        @Override // defpackage.u76, defpackage.oof
        public void onSubscribe(vof s) {
            if (bpf.validate(this.c, s)) {
                this.c = s;
                this.e.onSubscribe(this);
            }
        }

        @Override // defpackage.cq2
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
                        fz4.throwIfFatal(th);
                        try {
                            j++;
                            bxb bxbVarApply = this.b.apply(Long.valueOf(j), th);
                            Objects.requireNonNull(bxbVarApply, "The errorHandler returned a null ParallelFailureHandling");
                            i = a.a[bxbVarApply.ordinal()];
                        } catch (Throwable th2) {
                            fz4.throwIfFatal(th2);
                            cancel();
                            onError(new an2(th, th2));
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

    public gxb(lxb<T> source, tqc<? super T> predicate, ez0<? super Long, ? super Throwable, bxb> errorHandler) {
        this.a = source;
        this.b = predicate;
        this.c = errorHandler;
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
                    oofVarArr[i] = new c((cq2) oofVar, this.b, this.c);
                } else {
                    oofVarArr[i] = new d(oofVar, this.b, this.c);
                }
            }
            this.a.subscribe(oofVarArr);
        }
    }
}
