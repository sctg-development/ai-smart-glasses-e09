package defpackage;

import java.util.Arrays;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes6.dex */
public final class ka6<T, R> extends vw5<R> {
    public final p1d<? extends T>[] b;
    public final Iterable<? extends p1d<? extends T>> c;
    public final im6<? super Object[], ? extends R> d;
    public final int e;
    public final boolean f;

    public static final class a<T, R> extends AtomicInteger implements vof {
        private static final long serialVersionUID = -2434867452883857743L;
        public final Object[] C;
        public final oof<? super R> a;
        public final b<T, R>[] b;
        public final im6<? super Object[], ? extends R> c;
        public final AtomicLong d;
        public final mb0 e;
        public final boolean f;
        public volatile boolean m;

        public a(oof<? super R> actual, im6<? super Object[], ? extends R> zipper, int n, int prefetch, boolean delayErrors) {
            this.a = actual;
            this.c = zipper;
            this.f = delayErrors;
            b<T, R>[] bVarArr = new b[n];
            for (int i = 0; i < n; i++) {
                bVarArr[i] = new b<>(this, prefetch);
            }
            this.C = new Object[n];
            this.b = bVarArr;
            this.d = new AtomicLong();
            this.e = new mb0();
        }

        public void a() {
            for (b<T, R> bVar : this.b) {
                bVar.cancel();
            }
        }

        public void b() {
            T tPoll;
            T tPoll2;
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
                        this.e.tryTerminateConsumer(oofVar);
                        return;
                    }
                    boolean z = false;
                    for (int i = 0; i < length; i++) {
                        b<T, R> bVar = bVarArr[i];
                        if (objArr[i] == null) {
                            boolean z2 = bVar.f;
                            exe<T> exeVar = bVar.d;
                            if (exeVar != null) {
                                try {
                                    tPoll2 = exeVar.poll();
                                } catch (Throwable th) {
                                    fz4.throwIfFatal(th);
                                    this.e.tryAddThrowableOrReport(th);
                                    if (!this.f) {
                                        a();
                                        this.e.tryTerminateConsumer(oofVar);
                                        return;
                                    } else {
                                        tPoll2 = null;
                                        z2 = true;
                                    }
                                }
                            } else {
                                tPoll2 = null;
                            }
                            boolean z3 = tPoll2 == null;
                            if (z2 && z3) {
                                a();
                                this.e.tryTerminateConsumer(oofVar);
                                return;
                            } else if (z3) {
                                z = true;
                            } else {
                                objArr[i] = tPoll2;
                            }
                        }
                    }
                    if (z) {
                        break;
                    }
                    try {
                        R rApply = this.c.apply(objArr.clone());
                        Objects.requireNonNull(rApply, "The zipper returned a null value");
                        oofVar.onNext(rApply);
                        j2++;
                        Arrays.fill(objArr, (Object) null);
                    } catch (Throwable th2) {
                        fz4.throwIfFatal(th2);
                        a();
                        this.e.tryAddThrowableOrReport(th2);
                        this.e.tryTerminateConsumer(oofVar);
                        return;
                    }
                }
                if (j == j2) {
                    if (this.m) {
                        return;
                    }
                    if (!this.f && this.e.get() != null) {
                        a();
                        this.e.tryTerminateConsumer(oofVar);
                        return;
                    }
                    for (int i2 = 0; i2 < length; i2++) {
                        b<T, R> bVar2 = bVarArr[i2];
                        if (objArr[i2] == null) {
                            boolean z4 = bVar2.f;
                            exe<T> exeVar2 = bVar2.d;
                            if (exeVar2 != null) {
                                try {
                                    tPoll = exeVar2.poll();
                                } catch (Throwable th3) {
                                    fz4.throwIfFatal(th3);
                                    this.e.tryAddThrowableOrReport(th3);
                                    if (!this.f) {
                                        a();
                                        this.e.tryTerminateConsumer(oofVar);
                                        return;
                                    } else {
                                        tPoll = null;
                                        z4 = true;
                                    }
                                }
                            } else {
                                tPoll = null;
                            }
                            boolean z5 = tPoll == null;
                            if (z4 && z5) {
                                a();
                                this.e.tryTerminateConsumer(oofVar);
                                return;
                            } else if (!z5) {
                                objArr[i2] = tPoll;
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

        public void c(b<T, R> inner, Throwable e) {
            if (this.e.tryAddThrowableOrReport(e)) {
                inner.f = true;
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

        public void d(p1d<? extends T>[] sources, int n) {
            b<T, R>[] bVarArr = this.b;
            for (int i = 0; i < n && !this.m; i++) {
                if (!this.f && this.e.get() != null) {
                    return;
                }
                sources[i].subscribe(bVarArr[i]);
            }
        }

        @Override // defpackage.vof
        public void request(long n) {
            if (bpf.validate(n)) {
                wm0.add(this.d, n);
                b();
            }
        }
    }

    public static final class b<T, R> extends AtomicReference<vof> implements u76<T>, vof {
        private static final long serialVersionUID = -4627193790118206028L;
        public final a<T, R> a;
        public final int b;
        public final int c;
        public exe<T> d;
        public long e;
        public volatile boolean f;
        public int m;

        public b(a<T, R> parent, int prefetch) {
            this.a = parent;
            this.b = prefetch;
            this.c = prefetch - (prefetch >> 2);
        }

        @Override // defpackage.vof
        public void cancel() {
            bpf.cancel(this);
        }

        @Override // defpackage.oof
        public void onComplete() {
            this.f = true;
            this.a.b();
        }

        @Override // defpackage.oof
        public void onError(Throwable t) {
            this.a.c(this, t);
        }

        @Override // defpackage.oof
        public void onNext(T t) {
            if (this.m != 2) {
                this.d.offer(t);
            }
            this.a.b();
        }

        @Override // defpackage.u76, defpackage.oof
        public void onSubscribe(vof s) {
            if (bpf.setOnce(this, s)) {
                if (s instanceof r5d) {
                    r5d r5dVar = (r5d) s;
                    int iRequestFusion = r5dVar.requestFusion(7);
                    if (iRequestFusion == 1) {
                        this.m = iRequestFusion;
                        this.d = r5dVar;
                        this.f = true;
                        this.a.b();
                        return;
                    }
                    if (iRequestFusion == 2) {
                        this.m = iRequestFusion;
                        this.d = r5dVar;
                        s.request(this.b);
                        return;
                    }
                }
                this.d = new rcf(this.b);
                s.request(this.b);
            }
        }

        @Override // defpackage.vof
        public void request(long n) {
            if (this.m != 1) {
                long j = this.e + n;
                if (j < this.c) {
                    this.e = j;
                } else {
                    this.e = 0L;
                    get().request(j);
                }
            }
        }
    }

    public ka6(p1d<? extends T>[] sources, Iterable<? extends p1d<? extends T>> sourcesIterable, im6<? super Object[], ? extends R> zipper, int bufferSize, boolean delayError) {
        this.b = sources;
        this.c = sourcesIterable;
        this.d = zipper;
        this.e = bufferSize;
        this.f = delayError;
    }

    @Override // defpackage.vw5
    public void subscribeActual(oof<? super R> s) {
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
            os4.complete(s);
            return;
        }
        a aVar = new a(s, this.d, i, this.e, this.f);
        s.onSubscribe(aVar);
        aVar.d(p1dVarArr, i);
    }
}
