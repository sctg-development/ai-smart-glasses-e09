package defpackage;

import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLongArray;

/* JADX INFO: loaded from: classes6.dex */
public final class rxb<T> extends mxb<T> {
    public final p1d<? extends T> a;
    public final int b;
    public final int c;

    public static final class a<T> extends AtomicInteger implements v76<T> {
        private static final long serialVersionUID = -4470634016609963609L;
        public Throwable C;
        public volatile boolean F;
        public int H;
        public volatile boolean L;
        public final AtomicInteger M = new AtomicInteger();
        public int N;
        public int Q;
        public final oof<? super T>[] a;
        public final AtomicLongArray b;
        public final long[] c;
        public final int d;
        public final int e;
        public vof f;
        public fxe<T> m;

        /* JADX INFO: renamed from: rxb$a$a, reason: collision with other inner class name */
        public final class C0633a implements vof {
            public final int a;
            public final int b;

            public C0633a(int i, int i2) {
                this.a = i;
                this.b = i2;
            }

            @Override // defpackage.vof
            public void cancel() {
                if (a.this.b.compareAndSet(this.a + this.b, 0L, 1L)) {
                    a aVar = a.this;
                    int i = this.b;
                    aVar.a(i + i);
                }
            }

            @Override // defpackage.vof
            public void request(long j) {
                long j2;
                if (cpf.validate(j)) {
                    AtomicLongArray atomicLongArray = a.this.b;
                    do {
                        j2 = atomicLongArray.get(this.a);
                        if (j2 == Long.MAX_VALUE) {
                            return;
                        }
                    } while (!atomicLongArray.compareAndSet(this.a, j2, xm0.addCap(j2, j)));
                    if (a.this.M.get() == this.b) {
                        a.this.b();
                    }
                }
            }
        }

        public a(oof<? super T>[] oofVarArr, int i) {
            this.a = oofVarArr;
            this.d = i;
            this.e = i - (i >> 2);
            int length = oofVarArr.length;
            int i2 = length + length;
            AtomicLongArray atomicLongArray = new AtomicLongArray(i2 + 1);
            this.b = atomicLongArray;
            atomicLongArray.lazySet(i2, length);
            this.c = new long[length];
        }

        public void a(int i) {
            if (this.b.decrementAndGet(i) == 0) {
                this.L = true;
                this.f.cancel();
                if (getAndIncrement() == 0) {
                    this.m.clear();
                }
            }
        }

        public void b() {
            if (getAndIncrement() != 0) {
                return;
            }
            if (this.Q == 1) {
                d();
            } else {
                c();
            }
        }

        public void c() {
            Throwable th;
            fxe<T> fxeVar = this.m;
            oof<? super T>[] oofVarArr = this.a;
            AtomicLongArray atomicLongArray = this.b;
            long[] jArr = this.c;
            int length = jArr.length;
            int i = this.H;
            int i2 = this.N;
            int iAddAndGet = 1;
            while (true) {
                int i3 = 0;
                int i4 = 0;
                do {
                    if (this.L) {
                        fxeVar.clear();
                        return;
                    }
                    boolean z = this.F;
                    if (z && (th = this.C) != null) {
                        fxeVar.clear();
                        int length2 = oofVarArr.length;
                        while (i3 < length2) {
                            oofVarArr[i3].onError(th);
                            i3++;
                        }
                        return;
                    }
                    boolean zIsEmpty = fxeVar.isEmpty();
                    if (z && zIsEmpty) {
                        int length3 = oofVarArr.length;
                        while (i3 < length3) {
                            oofVarArr[i3].onComplete();
                            i3++;
                        }
                        return;
                    }
                    if (zIsEmpty) {
                        break;
                    }
                    long j = atomicLongArray.get(i);
                    long j2 = jArr[i];
                    if (j == j2 || atomicLongArray.get(length + i) != 0) {
                        i4++;
                    } else {
                        try {
                            T tPoll = fxeVar.poll();
                            if (tPoll == null) {
                                break;
                            }
                            oofVarArr[i].onNext(tPoll);
                            jArr[i] = j2 + 1;
                            i2++;
                            if (i2 == this.e) {
                                this.f.request(i2);
                                i2 = 0;
                            }
                            i4 = 0;
                        } catch (Throwable th2) {
                            ez4.throwIfFatal(th2);
                            this.f.cancel();
                            int length4 = oofVarArr.length;
                            while (i3 < length4) {
                                oofVarArr[i3].onError(th2);
                                i3++;
                            }
                            return;
                        }
                    }
                    i++;
                    if (i == length) {
                        i = 0;
                    }
                } while (i4 != length);
                int i5 = get();
                if (i5 == iAddAndGet) {
                    this.H = i;
                    this.N = i2;
                    iAddAndGet = addAndGet(-iAddAndGet);
                    if (iAddAndGet == 0) {
                        return;
                    }
                } else {
                    iAddAndGet = i5;
                }
            }
        }

        public void d() {
            fxe<T> fxeVar = this.m;
            oof<? super T>[] oofVarArr = this.a;
            AtomicLongArray atomicLongArray = this.b;
            long[] jArr = this.c;
            int length = jArr.length;
            int i = this.H;
            int iAddAndGet = 1;
            while (true) {
                int i2 = 0;
                int i3 = 0;
                do {
                    if (this.L) {
                        fxeVar.clear();
                        return;
                    }
                    if (fxeVar.isEmpty()) {
                        int length2 = oofVarArr.length;
                        while (i2 < length2) {
                            oofVarArr[i2].onComplete();
                            i2++;
                        }
                        return;
                    }
                    long j = atomicLongArray.get(i);
                    long j2 = jArr[i];
                    if (j == j2 || atomicLongArray.get(length + i) != 0) {
                        i3++;
                    } else {
                        try {
                            T tPoll = fxeVar.poll();
                            if (tPoll == null) {
                                int length3 = oofVarArr.length;
                                while (i2 < length3) {
                                    oofVarArr[i2].onComplete();
                                    i2++;
                                }
                                return;
                            }
                            oofVarArr[i].onNext(tPoll);
                            jArr[i] = j2 + 1;
                            i3 = 0;
                        } catch (Throwable th) {
                            ez4.throwIfFatal(th);
                            this.f.cancel();
                            int length4 = oofVarArr.length;
                            while (i2 < length4) {
                                oofVarArr[i2].onError(th);
                                i2++;
                            }
                            return;
                        }
                    }
                    i++;
                    if (i == length) {
                        i = 0;
                    }
                } while (i3 != length);
                int i4 = get();
                if (i4 == iAddAndGet) {
                    this.H = i;
                    iAddAndGet = addAndGet(-iAddAndGet);
                    if (iAddAndGet == 0) {
                        return;
                    }
                } else {
                    iAddAndGet = i4;
                }
            }
        }

        public void e() {
            oof<? super T>[] oofVarArr = this.a;
            int length = oofVarArr.length;
            int i = 0;
            while (i < length && !this.L) {
                int i2 = i + 1;
                this.M.lazySet(i2);
                oofVarArr[i].onSubscribe(new C0633a(i, length));
                i = i2;
            }
        }

        @Override // defpackage.oof
        public void onComplete() {
            this.F = true;
            b();
        }

        @Override // defpackage.oof
        public void onError(Throwable th) {
            this.C = th;
            this.F = true;
            b();
        }

        @Override // defpackage.oof
        public void onNext(T t) {
            if (this.Q != 0 || this.m.offer(t)) {
                b();
            } else {
                this.f.cancel();
                onError(new rfa("Queue is full?"));
            }
        }

        @Override // defpackage.v76, defpackage.oof
        public void onSubscribe(vof vofVar) {
            if (cpf.validate(this.f, vofVar)) {
                this.f = vofVar;
                if (vofVar instanceof s5d) {
                    s5d s5dVar = (s5d) vofVar;
                    int iRequestFusion = s5dVar.requestFusion(7);
                    if (iRequestFusion == 1) {
                        this.Q = iRequestFusion;
                        this.m = s5dVar;
                        this.F = true;
                        e();
                        b();
                        return;
                    }
                    if (iRequestFusion == 2) {
                        this.Q = iRequestFusion;
                        this.m = s5dVar;
                        e();
                        vofVar.request(this.d);
                        return;
                    }
                }
                this.m = new scf(this.d);
                e();
                vofVar.request(this.d);
            }
        }
    }

    public rxb(p1d<? extends T> p1dVar, int i, int i2) {
        this.a = p1dVar;
        this.b = i;
        this.c = i2;
    }

    @Override // defpackage.mxb
    public int parallelism() {
        return this.b;
    }

    @Override // defpackage.mxb
    public void subscribe(oof<? super T>[] oofVarArr) {
        if (a(oofVarArr)) {
            this.a.subscribe(new a(oofVarArr, this.c));
        }
    }
}
