package defpackage;

import java.util.Objects;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes6.dex */
public final class l5b<T, R> extends c4b<R> {
    public final deb<? extends T>[] a;
    public final Iterable<? extends deb<? extends T>> b;
    public final im6<? super Object[], ? extends R> c;
    public final int d;
    public final boolean e;

    public static final class a<T, R> extends AtomicReference<o84> implements wgb<T> {
        private static final long serialVersionUID = -4823716997131257941L;
        public final b<T, R> a;
        public final int b;

        public a(b<T, R> parent, int index) {
            this.a = parent;
            this.b = index;
        }

        public void dispose() {
            c94.dispose(this);
        }

        @Override // defpackage.wgb, defpackage.yv9
        public void onComplete() {
            this.a.d(this.b);
        }

        @Override // defpackage.wgb
        public void onError(Throwable t) {
            this.a.e(this.b, t);
        }

        @Override // defpackage.wgb
        public void onNext(T t) {
            this.a.f(this.b, t);
        }

        @Override // defpackage.wgb, defpackage.yv9
        public void onSubscribe(o84 d) {
            c94.setOnce(this, d);
        }
    }

    public static final class b<T, R> extends AtomicInteger implements o84 {
        private static final long serialVersionUID = 8567835998786448817L;
        public volatile boolean C;
        public final mb0 F = new mb0();
        public int H;
        public int L;
        public final wgb<? super R> a;
        public final im6<? super Object[], ? extends R> b;
        public final a<T, R>[] c;
        public Object[] d;
        public final tcf<Object[]> e;
        public final boolean f;
        public volatile boolean m;

        public b(wgb<? super R> actual, im6<? super Object[], ? extends R> combiner, int count, int bufferSize, boolean delayError) {
            this.a = actual;
            this.b = combiner;
            this.f = delayError;
            this.d = new Object[count];
            a<T, R>[] aVarArr = new a[count];
            for (int i = 0; i < count; i++) {
                aVarArr[i] = new a<>(this, i);
            }
            this.c = aVarArr;
            this.e = new tcf<>(bufferSize);
        }

        public void a() {
            for (a<T, R> aVar : this.c) {
                aVar.dispose();
            }
        }

        public void b(tcf<?> q) {
            synchronized (this) {
                this.d = null;
            }
            q.clear();
        }

        public void c() {
            if (getAndIncrement() != 0) {
                return;
            }
            tcf<Object[]> tcfVar = this.e;
            wgb<? super R> wgbVar = this.a;
            boolean z = this.f;
            int iAddAndGet = 1;
            while (!this.m) {
                if (!z && this.F.get() != null) {
                    a();
                    b(tcfVar);
                    this.F.tryTerminateConsumer(wgbVar);
                    return;
                }
                boolean z2 = this.C;
                Object[] objArrPoll = tcfVar.poll();
                boolean z3 = objArrPoll == null;
                if (z2 && z3) {
                    b(tcfVar);
                    this.F.tryTerminateConsumer(wgbVar);
                    return;
                }
                if (z3) {
                    iAddAndGet = addAndGet(-iAddAndGet);
                    if (iAddAndGet == 0) {
                        return;
                    }
                } else {
                    try {
                        R rApply = this.b.apply(objArrPoll);
                        Objects.requireNonNull(rApply, "The combiner returned a null value");
                        wgbVar.onNext(rApply);
                    } catch (Throwable th) {
                        fz4.throwIfFatal(th);
                        this.F.tryAddThrowableOrReport(th);
                        a();
                        b(tcfVar);
                        this.F.tryTerminateConsumer(wgbVar);
                        return;
                    }
                }
            }
            b(tcfVar);
            this.F.tryTerminateAndReport();
        }

        /* JADX WARN: Code duplicated, block: B:16:0x001b A[Catch: all -> 0x0007, TryCatch #0 {all -> 0x0007, blocks: (B:3:0x0001, B:5:0x0005, B:9:0x0009, B:14:0x0013, B:17:0x001d, B:16:0x001b), top: B:24:0x0001 }] */
        public void d(int index) {
            synchronized (this) {
                try {
                    Object[] objArr = this.d;
                    if (objArr == null) {
                        return;
                    }
                    boolean z = objArr[index] == null;
                    if (z) {
                        this.C = true;
                    } else {
                        int i = this.L + 1;
                        this.L = i;
                        if (i == objArr.length) {
                            this.C = true;
                        }
                    }
                    if (z) {
                        a();
                    }
                    c();
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        @Override // defpackage.o84
        public void dispose() {
            if (this.m) {
                return;
            }
            this.m = true;
            a();
            c();
        }

        /* JADX WARN: Code duplicated, block: B:20:0x0027 A[Catch: all -> 0x0014, TryCatch #0 {all -> 0x0014, blocks: (B:7:0x000e, B:9:0x0012, B:13:0x0016, B:18:0x001f, B:21:0x0029, B:20:0x0027), top: B:29:0x000e }] */
        public void e(int index, Throwable ex) {
            if (this.F.tryAddThrowableOrReport(ex)) {
                boolean z = true;
                if (this.f) {
                    synchronized (this) {
                        try {
                            Object[] objArr = this.d;
                            if (objArr == null) {
                                return;
                            }
                            boolean z2 = objArr[index] == null;
                            if (z2) {
                                this.C = true;
                            } else {
                                int i = this.L + 1;
                                this.L = i;
                                if (i == objArr.length) {
                                    this.C = true;
                                }
                            }
                            z = z2;
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                }
                if (z) {
                    a();
                }
                c();
            }
        }

        public void f(int i, T t) {
            boolean z;
            synchronized (this) {
                try {
                    Object[] objArr = this.d;
                    if (objArr == null) {
                        return;
                    }
                    Object obj = objArr[i];
                    int i2 = this.H;
                    if (obj == null) {
                        i2++;
                        this.H = i2;
                    }
                    objArr[i] = t;
                    if (i2 == objArr.length) {
                        this.e.offer((Object[]) objArr.clone());
                        z = true;
                    } else {
                        z = false;
                    }
                    if (z) {
                        c();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        @Override // defpackage.o84
        public boolean isDisposed() {
            return this.m;
        }

        public void subscribe(deb<? extends T>[] sources) {
            a<T, R>[] aVarArr = this.c;
            int length = aVarArr.length;
            this.a.onSubscribe(this);
            for (int i = 0; i < length && !this.C && !this.m; i++) {
                sources[i].subscribe(aVarArr[i]);
            }
        }
    }

    public l5b(deb<? extends T>[] sources, Iterable<? extends deb<? extends T>> sourcesIterable, im6<? super Object[], ? extends R> combiner, int bufferSize, boolean delayError) {
        this.a = sources;
        this.b = sourcesIterable;
        this.c = combiner;
        this.d = bufferSize;
        this.e = delayError;
    }

    @Override // defpackage.c4b
    public void subscribeActual(wgb<? super R> observer) {
        int length;
        deb<? extends T>[] debVarArr = this.a;
        if (debVarArr == null) {
            debVarArr = new deb[8];
            try {
                length = 0;
                for (deb<? extends T> debVar : this.b) {
                    if (length == debVarArr.length) {
                        deb<? extends T>[] debVarArr2 = new deb[(length >> 2) + length];
                        System.arraycopy(debVarArr, 0, debVarArr2, 0, length);
                        debVarArr = debVarArr2;
                    }
                    int i = length + 1;
                    Objects.requireNonNull(debVar, "The Iterator returned a null ObservableSource");
                    debVarArr[length] = debVar;
                    length = i;
                }
            } catch (Throwable th) {
                fz4.throwIfFatal(th);
                ur4.error(th, observer);
                return;
            }
        } else {
            length = debVarArr.length;
        }
        int i2 = length;
        if (i2 == 0) {
            ur4.complete(observer);
        } else {
            new b(observer, this.c, i2, this.d, this.e).subscribe(debVarArr);
        }
    }
}
