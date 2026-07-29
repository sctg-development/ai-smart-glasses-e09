package defpackage;

import java.util.Objects;
import java.util.Optional;

/* JADX INFO: loaded from: classes6.dex */
public final class ayb<T, R> extends lxb<R> {
    public final lxb<T> a;
    public final im6<? super T, Optional<? extends R>> b;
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

    public static final class b<T, R> implements cq2<T>, vof {
        public final cq2<? super R> a;
        public final im6<? super T, Optional<? extends R>> b;
        public final ez0<? super Long, ? super Throwable, bxb> c;
        public vof d;
        public boolean e;

        public b(cq2<? super R> actual, im6<? super T, Optional<? extends R>> mapper, ez0<? super Long, ? super Throwable, bxb> errorHandler) {
            this.a = actual;
            this.b = mapper;
            this.c = errorHandler;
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
        public void onError(Throwable t) {
            if (this.e) {
                dxd.onError(t);
            } else {
                this.e = true;
                this.a.onError(t);
            }
        }

        @Override // defpackage.oof
        public void onNext(T t) {
            if (tryOnNext(t) || this.e) {
                return;
            }
            this.d.request(1L);
        }

        @Override // defpackage.u76, defpackage.oof
        public void onSubscribe(vof s) {
            if (bpf.validate(this.d, s)) {
                this.d = s;
                this.a.onSubscribe(this);
            }
        }

        @Override // defpackage.vof
        public void request(long n) {
            this.d.request(n);
        }

        @Override // defpackage.cq2
        public boolean tryOnNext(T t) {
            int i;
            if (this.e) {
                return false;
            }
            long j = 0;
            do {
                try {
                    Optional<? extends R> optionalApply = this.b.apply(t);
                    Objects.requireNonNull(optionalApply, "The mapper returned a null Optional");
                    Optional<? extends R> optional = optionalApply;
                    return optional.isPresent() && this.a.tryOnNext(optional.get());
                } catch (Throwable th) {
                    fz4.throwIfFatal(th);
                    try {
                        j++;
                        bxb bxbVarApply = this.c.apply(Long.valueOf(j), th);
                        Objects.requireNonNull(bxbVarApply, "The errorHandler returned a null ParallelFailureHandling");
                        i = a.a[bxbVarApply.ordinal()];
                    } catch (Throwable th2) {
                        fz4.throwIfFatal(th2);
                        cancel();
                        onError(new an2(th, th2));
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

    public static final class c<T, R> implements cq2<T>, vof {
        public final oof<? super R> a;
        public final im6<? super T, Optional<? extends R>> b;
        public final ez0<? super Long, ? super Throwable, bxb> c;
        public vof d;
        public boolean e;

        public c(oof<? super R> actual, im6<? super T, Optional<? extends R>> mapper, ez0<? super Long, ? super Throwable, bxb> errorHandler) {
            this.a = actual;
            this.b = mapper;
            this.c = errorHandler;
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
        public void onError(Throwable t) {
            if (this.e) {
                dxd.onError(t);
            } else {
                this.e = true;
                this.a.onError(t);
            }
        }

        @Override // defpackage.oof
        public void onNext(T t) {
            if (tryOnNext(t) || this.e) {
                return;
            }
            this.d.request(1L);
        }

        @Override // defpackage.u76, defpackage.oof
        public void onSubscribe(vof s) {
            if (bpf.validate(this.d, s)) {
                this.d = s;
                this.a.onSubscribe(this);
            }
        }

        @Override // defpackage.vof
        public void request(long n) {
            this.d.request(n);
        }

        @Override // defpackage.cq2
        public boolean tryOnNext(T t) {
            int i;
            if (this.e) {
                return false;
            }
            long j = 0;
            do {
                try {
                    Optional<? extends R> optionalApply = this.b.apply(t);
                    Objects.requireNonNull(optionalApply, "The mapper returned a null Optional");
                    Optional<? extends R> optional = optionalApply;
                    if (!optional.isPresent()) {
                        return false;
                    }
                    this.a.onNext(optional.get());
                    return true;
                } catch (Throwable th) {
                    fz4.throwIfFatal(th);
                    try {
                        j++;
                        bxb bxbVarApply = this.c.apply(Long.valueOf(j), th);
                        Objects.requireNonNull(bxbVarApply, "The errorHandler returned a null ParallelFailureHandling");
                        i = a.a[bxbVarApply.ordinal()];
                    } catch (Throwable th2) {
                        fz4.throwIfFatal(th2);
                        cancel();
                        onError(new an2(th, th2));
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

    public ayb(lxb<T> source, im6<? super T, Optional<? extends R>> mapper, ez0<? super Long, ? super Throwable, bxb> errorHandler) {
        this.a = source;
        this.b = mapper;
        this.c = errorHandler;
    }

    @Override // defpackage.lxb
    public int parallelism() {
        return this.a.parallelism();
    }

    @Override // defpackage.lxb
    public void subscribe(oof<? super R>[] subscribers) {
        if (a(subscribers)) {
            int length = subscribers.length;
            oof<? super T>[] oofVarArr = new oof[length];
            for (int i = 0; i < length; i++) {
                oof<? super R> oofVar = subscribers[i];
                if (oofVar instanceof cq2) {
                    oofVarArr[i] = new b((cq2) oofVar, this.b, this.c);
                } else {
                    oofVarArr[i] = new c(oofVar, this.b, this.c);
                }
            }
            this.a.subscribe(oofVarArr);
        }
    }
}
