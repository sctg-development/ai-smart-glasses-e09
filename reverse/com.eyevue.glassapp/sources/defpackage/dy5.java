package defpackage;

import java.util.Objects;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes6.dex */
public final class dy5<T, R> extends vw5<R> {

    @h1b
    public final p1d<? extends T>[] b;

    @h1b
    public final Iterable<? extends p1d<? extends T>> c;
    public final im6<? super Object[], ? extends R> d;
    public final int e;
    public final boolean f;

    public static final class a<T, R> extends pt0<R> {
        private static final long serialVersionUID = -5082275438355852221L;
        public int C;
        public int F;
        public volatile boolean H;
        public final AtomicLong L;
        public volatile boolean M;
        public final mb0 N;
        public final oof<? super R> a;
        public final im6<? super Object[], ? extends R> b;
        public final b<T>[] c;
        public final tcf<Object> d;
        public final Object[] e;
        public final boolean f;
        public boolean m;

        public a(oof<? super R> actual, im6<? super Object[], ? extends R> combiner, int n, int bufferSize, boolean delayErrors) {
            this.a = actual;
            this.b = combiner;
            b<T>[] bVarArr = new b[n];
            for (int i = 0; i < n; i++) {
                bVarArr[i] = new b<>(this, i, bufferSize);
            }
            this.c = bVarArr;
            this.e = new Object[n];
            this.d = new tcf<>(bufferSize);
            this.L = new AtomicLong();
            this.N = new mb0();
            this.f = delayErrors;
        }

        public void a() {
            for (b<T> bVar : this.c) {
                bVar.cancel();
            }
        }

        public boolean b(boolean d, boolean empty, oof<?> a, tcf<?> q) {
            if (this.H) {
                a();
                q.clear();
                this.N.tryTerminateAndReport();
                return true;
            }
            if (!d) {
                return false;
            }
            if (this.f) {
                if (!empty) {
                    return false;
                }
                a();
                this.N.tryTerminateConsumer(a);
                return true;
            }
            Throwable thTerminate = bz4.terminate(this.N);
            if (thTerminate != null && thTerminate != bz4.a) {
                a();
                q.clear();
                a.onError(thTerminate);
                return true;
            }
            if (!empty) {
                return false;
            }
            a();
            a.onComplete();
            return true;
        }

        public void c() {
            oof<? super R> oofVar = this.a;
            tcf<?> tcfVar = this.d;
            int iAddAndGet = 1;
            do {
                long j = this.L.get();
                long j2 = 0;
                while (j2 != j) {
                    boolean z = this.M;
                    Object objPoll = tcfVar.poll();
                    boolean z2 = objPoll == null;
                    if (b(z, z2, oofVar, tcfVar)) {
                        return;
                    }
                    if (z2) {
                        break;
                    }
                    try {
                        R rApply = this.b.apply((Object[]) tcfVar.poll());
                        Objects.requireNonNull(rApply, "The combiner returned a null value");
                        oofVar.onNext(rApply);
                        ((b) objPoll).requestOne();
                        j2++;
                    } catch (Throwable th) {
                        fz4.throwIfFatal(th);
                        a();
                        bz4.addThrowable(this.N, th);
                        oofVar.onError(bz4.terminate(this.N));
                        return;
                    }
                }
                if (j2 == j && b(this.M, tcfVar.isEmpty(), oofVar, tcfVar)) {
                    return;
                }
                if (j2 != 0 && j != Long.MAX_VALUE) {
                    this.L.addAndGet(-j2);
                }
                iAddAndGet = addAndGet(-iAddAndGet);
            } while (iAddAndGet != 0);
        }

        @Override // defpackage.vof
        public void cancel() {
            this.H = true;
            a();
            drain();
        }

        @Override // defpackage.exe
        public void clear() {
            this.d.clear();
        }

        public void d() {
            oof<? super R> oofVar = this.a;
            tcf<Object> tcfVar = this.d;
            int iAddAndGet = 1;
            while (!this.H) {
                Throwable th = this.N.get();
                if (th != null) {
                    tcfVar.clear();
                    oofVar.onError(th);
                    return;
                }
                boolean z = this.M;
                boolean zIsEmpty = tcfVar.isEmpty();
                if (!zIsEmpty) {
                    oofVar.onNext(null);
                }
                if (z && zIsEmpty) {
                    oofVar.onComplete();
                    return;
                } else {
                    iAddAndGet = addAndGet(-iAddAndGet);
                    if (iAddAndGet == 0) {
                        return;
                    }
                }
            }
            tcfVar.clear();
        }

        public void drain() {
            if (getAndIncrement() != 0) {
                return;
            }
            if (this.m) {
                d();
            } else {
                c();
            }
        }

        public void e(int index) {
            int i;
            synchronized (this) {
                try {
                    Object[] objArr = this.e;
                    if (objArr[index] != null && (i = this.F + 1) != objArr.length) {
                        this.F = i;
                    } else {
                        this.M = true;
                        drain();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        public void f(int index, Throwable e) {
            if (!bz4.addThrowable(this.N, e)) {
                dxd.onError(e);
            } else {
                if (this.f) {
                    e(index);
                    return;
                }
                a();
                this.M = true;
                drain();
            }
        }

        public void g(int index, T value) {
            boolean z;
            synchronized (this) {
                try {
                    Object[] objArr = this.e;
                    int i = this.C;
                    if (objArr[index] == null) {
                        i++;
                        this.C = i;
                    }
                    objArr[index] = value;
                    if (objArr.length == i) {
                        this.d.offer(this.c[index], objArr.clone());
                        z = false;
                    } else {
                        z = true;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            if (z) {
                this.c[index].requestOne();
            } else {
                drain();
            }
        }

        public void h(p1d<? extends T>[] sources, int n) {
            b<T>[] bVarArr = this.c;
            for (int i = 0; i < n && !this.M && !this.H; i++) {
                sources[i].subscribe(bVarArr[i]);
            }
        }

        @Override // defpackage.exe
        public boolean isEmpty() {
            return this.d.isEmpty();
        }

        @Override // defpackage.exe
        @h1b
        public R poll() throws Throwable {
            Object objPoll = this.d.poll();
            if (objPoll == null) {
                return null;
            }
            R rApply = this.b.apply((Object[]) this.d.poll());
            Objects.requireNonNull(rApply, "The combiner returned a null value");
            ((b) objPoll).requestOne();
            return rApply;
        }

        @Override // defpackage.vof
        public void request(long n) {
            if (bpf.validate(n)) {
                wm0.add(this.L, n);
                drain();
            }
        }

        @Override // defpackage.l5d
        public int requestFusion(int requestedMode) {
            if ((requestedMode & 4) != 0) {
                return 0;
            }
            int i = requestedMode & 2;
            this.m = i != 0;
            return i;
        }
    }

    public static final class b<T> extends AtomicReference<vof> implements u76<T> {
        private static final long serialVersionUID = -8730235182291002949L;
        public final a<T, ?> a;
        public final int b;
        public final int c;
        public final int d;
        public int e;

        public b(a<T, ?> parent, int index, int prefetch) {
            this.a = parent;
            this.b = index;
            this.c = prefetch;
            this.d = prefetch - (prefetch >> 2);
        }

        public void cancel() {
            bpf.cancel(this);
        }

        @Override // defpackage.oof
        public void onComplete() {
            this.a.e(this.b);
        }

        @Override // defpackage.oof
        public void onError(Throwable t) {
            this.a.f(this.b, t);
        }

        @Override // defpackage.oof
        public void onNext(T t) {
            this.a.g(this.b, t);
        }

        @Override // defpackage.u76, defpackage.oof
        public void onSubscribe(vof s) {
            bpf.setOnce(this, s, this.c);
        }

        public void requestOne() {
            int i = this.e + 1;
            if (i != this.d) {
                this.e = i;
            } else {
                this.e = 0;
                get().request(i);
            }
        }
    }

    public final class c implements im6<T, R> {
        public c() {
        }

        @Override // defpackage.im6
        public R apply(T t) throws Throwable {
            return dy5.this.d.apply(new Object[]{t});
        }
    }

    public dy5(@iya p1d<? extends T>[] array, @iya im6<? super Object[], ? extends R> combiner, int bufferSize, boolean delayErrors) {
        this.b = array;
        this.c = null;
        this.d = combiner;
        this.e = bufferSize;
        this.f = delayErrors;
    }

    @Override // defpackage.vw5
    public void subscribeActual(oof<? super R> s) {
        int length;
        p1d<? extends T>[] p1dVarArr = this.b;
        if (p1dVarArr == null) {
            p1dVarArr = new p1d[8];
            try {
                length = 0;
                for (p1d<? extends T> p1dVar : this.c) {
                    if (length == p1dVarArr.length) {
                        p1d<? extends T>[] p1dVarArr2 = new p1d[(length >> 2) + length];
                        System.arraycopy(p1dVarArr, 0, p1dVarArr2, 0, length);
                        p1dVarArr = p1dVarArr2;
                    }
                    int i = length + 1;
                    Objects.requireNonNull(p1dVar, "The Iterator returned a null Publisher");
                    p1dVarArr[length] = p1dVar;
                    length = i;
                }
            } catch (Throwable th) {
                fz4.throwIfFatal(th);
                os4.error(th, s);
                return;
            }
        } else {
            length = p1dVarArr.length;
        }
        int i2 = length;
        if (i2 == 0) {
            os4.complete(s);
        } else {
            if (i2 == 1) {
                p1dVarArr[0].subscribe(new n36.b(s, new c()));
                return;
            }
            a aVar = new a(s, this.d, i2, this.e, this.f);
            s.onSubscribe(aVar);
            aVar.h(p1dVarArr, i2);
        }
    }

    public dy5(@iya Iterable<? extends p1d<? extends T>> iterable, @iya im6<? super Object[], ? extends R> combiner, int bufferSize, boolean delayErrors) {
        this.b = null;
        this.c = iterable;
        this.d = combiner;
        this.e = bufferSize;
        this.f = delayErrors;
    }
}
