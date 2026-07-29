package defpackage;

import java.util.Arrays;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes6.dex */
public final class ja6<T, R> extends ww5<R> {
    public final p1d<? extends T>[] b;
    public final Iterable<? extends p1d<? extends T>> c;
    public final fm6<? super Object[], ? extends R> d;
    public final int e;
    public final boolean f;

    public static final class a<T, R> extends AtomicInteger implements vof {
        private static final long serialVersionUID = -2434867452883857743L;
        public final Object[] C;
        public final oof<? super R> a;
        public final b<T, R>[] b;
        public final fm6<? super Object[], ? extends R> c;
        public final AtomicLong d;
        public final nb0 e;
        public final boolean f;
        public volatile boolean m;

        public a(oof<? super R> oofVar, fm6<? super Object[], ? extends R> fm6Var, int i, int i2, boolean z) {
            this.a = oofVar;
            this.c = fm6Var;
            this.f = z;
            b<T, R>[] bVarArr = new b[i];
            for (int i3 = 0; i3 < i; i3++) {
                bVarArr[i3] = new b<>(this, i2);
            }
            this.C = new Object[i];
            this.b = bVarArr;
            this.d = new AtomicLong();
            this.e = new nb0();
        }

        public void a() {
            for (b<T, R> bVar : this.b) {
                bVar.cancel();
            }
        }

        public void b() {
            if (getAndIncrement() != 0) {
                return;
            }
            oof<? super R> oofVar = this.a;
            b<T, R>[] bVarArr = this.b;
            int length = bVarArr.length;
            Object[] objArr = this.C;
            int iAddAndGet = 1;
            do {
                long j = this.d.get();
                long j2 = 0;
                while (j != j2) {
                    if (this.m) {
                        return;
                    }
                    if (!this.f && this.e.get() != null) {
                        a();
                        oofVar.onError(this.e.terminate());
                        return;
                    }
                    boolean z = false;
                    for (int i = 0; i < length; i++) {
                        b<T, R> bVar = bVarArr[i];
                        if (objArr[i] == null) {
                            try {
                                boolean z2 = bVar.f;
                                fxe<T> fxeVar = bVar.d;
                                T tPoll = fxeVar != null ? fxeVar.poll() : null;
                                boolean z3 = tPoll == null;
                                if (z2 && z3) {
                                    a();
                                    if (this.e.get() != null) {
                                        oofVar.onError(this.e.terminate());
                                        return;
                                    } else {
                                        oofVar.onComplete();
                                        return;
                                    }
                                }
                                if (z3) {
                                    z = true;
                                } else {
                                    objArr[i] = tPoll;
                                }
                            } catch (Throwable th) {
                                ez4.throwIfFatal(th);
                                this.e.addThrowable(th);
                                if (!this.f) {
                                    a();
                                    oofVar.onError(this.e.terminate());
                                    return;
                                }
                            }
                        }
                    }
                    if (z) {
                        break;
                    }
                    try {
                        oofVar.onNext((Object) d3b.requireNonNull(this.c.apply(objArr.clone()), "The zipper returned a null value"));
                        j2++;
                        Arrays.fill(objArr, (Object) null);
                    } catch (Throwable th2) {
                        ez4.throwIfFatal(th2);
                        a();
                        this.e.addThrowable(th2);
                        oofVar.onError(this.e.terminate());
                        return;
                    }
                }
                if (j == j2) {
                    if (this.m) {
                        return;
                    }
                    if (!this.f && this.e.get() != null) {
                        a();
                        oofVar.onError(this.e.terminate());
                        return;
                    }
                    for (int i2 = 0; i2 < length; i2++) {
                        b<T, R> bVar2 = bVarArr[i2];
                        if (objArr[i2] == null) {
                            try {
                                boolean z4 = bVar2.f;
                                fxe<T> fxeVar2 = bVar2.d;
                                T tPoll2 = fxeVar2 != null ? fxeVar2.poll() : null;
                                boolean z5 = tPoll2 == null;
                                if (z4 && z5) {
                                    a();
                                    if (this.e.get() != null) {
                                        oofVar.onError(this.e.terminate());
                                        return;
                                    } else {
                                        oofVar.onComplete();
                                        return;
                                    }
                                }
                                if (!z5) {
                                    objArr[i2] = tPoll2;
                                }
                            } catch (Throwable th3) {
                                ez4.throwIfFatal(th3);
                                this.e.addThrowable(th3);
                                if (!this.f) {
                                    a();
                                    oofVar.onError(this.e.terminate());
                                    return;
                                }
                            }
                        }
                    }
                }
                if (j2 != 0) {
                    for (b<T, R> bVar3 : bVarArr) {
                        bVar3.request(j2);
                    }
                    if (j != Long.MAX_VALUE) {
                        this.d.addAndGet(-j2);
                    }
                }
                iAddAndGet = addAndGet(-iAddAndGet);
            } while (iAddAndGet != 0);
        }

        public void c(b<T, R> bVar, Throwable th) {
            if (!this.e.addThrowable(th)) {
                exd.onError(th);
            } else {
                bVar.f = true;
                b();
            }
        }

        @Override // defpackage.vof
        public void cancel() {
            if (this.m) {
                return;
            }
            this.m = true;
            a();
        }

        public void d(p1d<? extends T>[] p1dVarArr, int i) {
            b<T, R>[] bVarArr = this.b;
            for (int i2 = 0; i2 < i && !this.m; i2++) {
                if (!this.f && this.e.get() != null) {
                    return;
                }
                p1dVarArr[i2].subscribe(bVarArr[i2]);
            }
        }

        @Override // defpackage.vof
        public void request(long j) {
            if (cpf.validate(j)) {
                xm0.add(this.d, j);
                b();
            }
        }
    }

    public static final class b<T, R> extends AtomicReference<vof> implements v76<T>, vof {
        private static final long serialVersionUID = -4627193790118206028L;
        public final a<T, R> a;
        public final int b;
        public final int c;
        public fxe<T> d;
        public long e;
        public volatile boolean f;
        public int m;

        public b(a<T, R> aVar, int i) {
            this.a = aVar;
            this.b = i;
            this.c = i - (i >> 2);
        }

        @Override // defpackage.vof
        public void cancel() {
            cpf.cancel(this);
        }

        @Override // defpackage.oof
        public void onComplete() {
            this.f = true;
            this.a.b();
        }

        @Override // defpackage.oof
        public void onError(Throwable th) {
            this.a.c(this, th);
        }

        @Override // defpackage.oof
        public void onNext(T t) {
            if (this.m != 2) {
                this.d.offer(t);
            }
            this.a.b();
        }

        @Override // defpackage.v76, defpackage.oof
        public void onSubscribe(vof vofVar) {
            if (cpf.setOnce(this, vofVar)) {
                if (vofVar instanceof s5d) {
                    s5d s5dVar = (s5d) vofVar;
                    int iRequestFusion = s5dVar.requestFusion(7);
                    if (iRequestFusion == 1) {
                        this.m = iRequestFusion;
                        this.d = s5dVar;
                        this.f = true;
                        this.a.b();
                        return;
                    }
                    if (iRequestFusion == 2) {
                        this.m = iRequestFusion;
                        this.d = s5dVar;
                        vofVar.request(this.b);
                        return;
                    }
                }
                this.d = new scf(this.b);
                vofVar.request(this.b);
            }
        }

        @Override // defpackage.vof
        public void request(long j) {
            if (this.m != 1) {
                long j2 = this.e + j;
                if (j2 < this.c) {
                    this.e = j2;
                } else {
                    this.e = 0L;
                    get().request(j2);
                }
            }
        }
    }

    public ja6(p1d<? extends T>[] p1dVarArr, Iterable<? extends p1d<? extends T>> iterable, fm6<? super Object[], ? extends R> fm6Var, int i, boolean z) {
        this.b = p1dVarArr;
        this.c = iterable;
        this.d = fm6Var;
        this.e = i;
        this.f = z;
    }

    @Override // defpackage.ww5
    public void subscribeActual(oof<? super R> oofVar) {
        int length;
        p1d<? extends T>[] p1dVarArr = this.b;
        if (p1dVarArr == null) {
            p1dVarArr = new p1d[8];
            length = 0;
            for (p1d<? extends T> p1dVar : this.c) {
                if (length == p1dVarArr.length) {
                    p1d<? extends T>[] p1dVarArr2 = new p1d[(length >> 2) + length];
                    System.arraycopy(p1dVarArr, 0, p1dVarArr2, 0, length);
                    p1dVarArr = p1dVarArr2;
                }
                p1dVarArr[length] = p1dVar;
                length++;
            }
        } else {
            length = p1dVarArr.length;
        }
        int i = length;
        if (i == 0) {
            ps4.complete(oofVar);
            return;
        }
        a aVar = new a(oofVar, this.d, i, this.e, this.f);
        oofVar.onSubscribe(aVar);
        aVar.d(p1dVarArr, i);
    }
}
