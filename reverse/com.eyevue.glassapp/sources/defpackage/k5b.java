package defpackage;

import io.reactivex.Observable;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes6.dex */
public final class k5b<T, R> extends Observable<R> {
    public final eeb<? extends T>[] a;
    public final Iterable<? extends eeb<? extends T>> b;
    public final fm6<? super Object[], ? extends R> c;
    public final int d;
    public final boolean e;

    public static final class a<T, R> extends AtomicReference<p84> implements vgb<T> {
        private static final long serialVersionUID = -4823716997131257941L;
        public final b<T, R> a;
        public final int b;

        public a(b<T, R> bVar, int i) {
            this.a = bVar;
            this.b = i;
        }

        public void dispose() {
            d94.dispose(this);
        }

        @Override // defpackage.vgb, defpackage.zv9, defpackage.nh2
        public void onComplete() {
            this.a.d(this.b);
        }

        @Override // defpackage.vgb, defpackage.zv9, defpackage.m1f, defpackage.nh2
        public void onError(Throwable th) {
            this.a.e(this.b, th);
        }

        @Override // defpackage.vgb
        public void onNext(T t) {
            this.a.f(this.b, t);
        }

        @Override // defpackage.vgb, defpackage.zv9, defpackage.m1f, defpackage.nh2
        public void onSubscribe(p84 p84Var) {
            d94.setOnce(this, p84Var);
        }
    }

    public static final class b<T, R> extends AtomicInteger implements p84 {
        private static final long serialVersionUID = 8567835998786448817L;
        public volatile boolean C;
        public final nb0 F = new nb0();
        public int H;
        public int L;
        public final vgb<? super R> a;
        public final fm6<? super Object[], ? extends R> b;
        public final a<T, R>[] c;
        public Object[] d;
        public final ucf<Object[]> e;
        public final boolean f;
        public volatile boolean m;

        public b(vgb<? super R> vgbVar, fm6<? super Object[], ? extends R> fm6Var, int i, int i2, boolean z) {
            this.a = vgbVar;
            this.b = fm6Var;
            this.f = z;
            this.d = new Object[i];
            a<T, R>[] aVarArr = new a[i];
            for (int i3 = 0; i3 < i; i3++) {
                aVarArr[i3] = new a<>(this, i3);
            }
            this.c = aVarArr;
            this.e = new ucf<>(i2);
        }

        public void a() {
            for (a<T, R> aVar : this.c) {
                aVar.dispose();
            }
        }

        public void b(ucf<?> ucfVar) {
            synchronized (this) {
                this.d = null;
            }
            ucfVar.clear();
        }

        public void c() {
            if (getAndIncrement() != 0) {
                return;
            }
            ucf<Object[]> ucfVar = this.e;
            vgb<? super R> vgbVar = this.a;
            boolean z = this.f;
            int iAddAndGet = 1;
            while (!this.m) {
                if (!z && this.F.get() != null) {
                    a();
                    b(ucfVar);
                    vgbVar.onError(this.F.terminate());
                    return;
                }
                boolean z2 = this.C;
                Object[] objArrPoll = ucfVar.poll();
                boolean z3 = objArrPoll == null;
                if (z2 && z3) {
                    b(ucfVar);
                    Throwable thTerminate = this.F.terminate();
                    if (thTerminate == null) {
                        vgbVar.onComplete();
                        return;
                    } else {
                        vgbVar.onError(thTerminate);
                        return;
                    }
                }
                if (z3) {
                    iAddAndGet = addAndGet(-iAddAndGet);
                    if (iAddAndGet == 0) {
                        return;
                    }
                } else {
                    try {
                        vgbVar.onNext((Object) d3b.requireNonNull(this.b.apply(objArrPoll), "The combiner returned a null value"));
                    } catch (Throwable th) {
                        ez4.throwIfFatal(th);
                        this.F.addThrowable(th);
                        a();
                        b(ucfVar);
                        vgbVar.onError(this.F.terminate());
                        return;
                    }
                }
            }
            b(ucfVar);
        }

        /* JADX WARN: Code duplicated, block: B:16:0x001b A[Catch: all -> 0x0007, TryCatch #0 {all -> 0x0007, blocks: (B:3:0x0001, B:5:0x0005, B:9:0x0009, B:14:0x0013, B:17:0x001d, B:16:0x001b), top: B:24:0x0001 }] */
        public void d(int i) {
            synchronized (this) {
                try {
                    Object[] objArr = this.d;
                    if (objArr == null) {
                        return;
                    }
                    boolean z = objArr[i] == null;
                    if (z) {
                        this.C = true;
                    } else {
                        int i2 = this.L + 1;
                        this.L = i2;
                        if (i2 == objArr.length) {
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

        @Override // defpackage.p84
        public void dispose() {
            if (this.m) {
                return;
            }
            this.m = true;
            a();
            if (getAndIncrement() == 0) {
                b(this.e);
            }
        }

        /* JADX WARN: Code duplicated, block: B:20:0x0027 A[Catch: all -> 0x0014, TryCatch #0 {all -> 0x0014, blocks: (B:7:0x000e, B:9:0x0012, B:13:0x0016, B:18:0x001f, B:21:0x0029, B:20:0x0027), top: B:30:0x000e }] */
        public void e(int i, Throwable th) {
            if (!this.F.addThrowable(th)) {
                exd.onError(th);
                return;
            }
            boolean z = true;
            if (this.f) {
                synchronized (this) {
                    try {
                        Object[] objArr = this.d;
                        if (objArr == null) {
                            return;
                        }
                        boolean z2 = objArr[i] == null;
                        if (z2) {
                            this.C = true;
                        } else {
                            int i2 = this.L + 1;
                            this.L = i2;
                            if (i2 == objArr.length) {
                                this.C = true;
                            }
                        }
                        z = z2;
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
            }
            if (z) {
                a();
            }
            c();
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

        @Override // defpackage.p84
        public boolean isDisposed() {
            return this.m;
        }

        public void subscribe(eeb<? extends T>[] eebVarArr) {
            a<T, R>[] aVarArr = this.c;
            int length = aVarArr.length;
            this.a.onSubscribe(this);
            for (int i = 0; i < length && !this.C && !this.m; i++) {
                eebVarArr[i].subscribe(aVarArr[i]);
            }
        }
    }

    public k5b(eeb<? extends T>[] eebVarArr, Iterable<? extends eeb<? extends T>> iterable, fm6<? super Object[], ? extends R> fm6Var, int i, boolean z) {
        this.a = eebVarArr;
        this.b = iterable;
        this.c = fm6Var;
        this.d = i;
        this.e = z;
    }

    @Override // io.reactivex.Observable
    public void subscribeActual(vgb<? super R> vgbVar) {
        int length;
        eeb<? extends T>[] eebVarArr = this.a;
        if (eebVarArr == null) {
            eebVarArr = new eeb[8];
            length = 0;
            for (eeb<? extends T> eebVar : this.b) {
                if (length == eebVarArr.length) {
                    eeb<? extends T>[] eebVarArr2 = new eeb[(length >> 2) + length];
                    System.arraycopy(eebVarArr, 0, eebVarArr2, 0, length);
                    eebVarArr = eebVarArr2;
                }
                eebVarArr[length] = eebVar;
                length++;
            }
        } else {
            length = eebVarArr.length;
        }
        int i = length;
        if (i == 0) {
            vr4.complete(vgbVar);
        } else {
            new b(vgbVar, this.c, i, this.d, this.e).subscribe(eebVarArr);
        }
    }
}
