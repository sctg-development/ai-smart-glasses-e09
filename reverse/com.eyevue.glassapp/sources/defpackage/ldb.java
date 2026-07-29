package defpackage;

import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes6.dex */
public final class ldb<T> extends oxe<Boolean> implements po6<Boolean> {
    public final deb<? extends T> a;
    public final deb<? extends T> b;
    public final hz0<? super T, ? super T> c;
    public final int d;

    public static final class a<T> extends AtomicInteger implements o84 {
        private static final long serialVersionUID = -6178010334400373240L;
        public T C;
        public T F;
        public final l1f<? super Boolean> a;
        public final hz0<? super T, ? super T> b;
        public final s50 c = new s50(2);
        public final deb<? extends T> d;
        public final deb<? extends T> e;
        public final b<T>[] f;
        public volatile boolean m;

        public a(l1f<? super Boolean> actual, int bufferSize, deb<? extends T> first, deb<? extends T> second, hz0<? super T, ? super T> comparer) {
            this.a = actual;
            this.d = first;
            this.e = second;
            this.b = comparer;
            this.f = new b[]{new b<>(this, 0, bufferSize), new b<>(this, 1, bufferSize)};
        }

        public void a(tcf<T> q1, tcf<T> q2) {
            this.m = true;
            q1.clear();
            q2.clear();
        }

        public void b() {
            Throwable th;
            Throwable th2;
            if (getAndIncrement() != 0) {
                return;
            }
            b<T>[] bVarArr = this.f;
            b<T> bVar = bVarArr[0];
            tcf<T> tcfVar = bVar.b;
            b<T> bVar2 = bVarArr[1];
            tcf<T> tcfVar2 = bVar2.b;
            int iAddAndGet = 1;
            while (!this.m) {
                boolean z = bVar.d;
                if (z && (th2 = bVar.e) != null) {
                    a(tcfVar, tcfVar2);
                    this.a.onError(th2);
                    return;
                }
                boolean z2 = bVar2.d;
                if (z2 && (th = bVar2.e) != null) {
                    a(tcfVar, tcfVar2);
                    this.a.onError(th);
                    return;
                }
                if (this.C == null) {
                    this.C = tcfVar.poll();
                }
                boolean z3 = this.C == null;
                if (this.F == null) {
                    this.F = tcfVar2.poll();
                }
                T t = this.F;
                boolean z4 = t == null;
                if (z && z2 && z3 && z4) {
                    this.a.onSuccess(Boolean.TRUE);
                    return;
                }
                if (z && z2 && z3 != z4) {
                    a(tcfVar, tcfVar2);
                    this.a.onSuccess(Boolean.FALSE);
                    return;
                }
                if (!z3 && !z4) {
                    try {
                        if (!this.b.test(this.C, t)) {
                            a(tcfVar, tcfVar2);
                            this.a.onSuccess(Boolean.FALSE);
                            return;
                        } else {
                            this.C = null;
                            this.F = null;
                        }
                    } catch (Throwable th3) {
                        fz4.throwIfFatal(th3);
                        a(tcfVar, tcfVar2);
                        this.a.onError(th3);
                        return;
                    }
                }
                if (z3 || z4) {
                    iAddAndGet = addAndGet(-iAddAndGet);
                    if (iAddAndGet == 0) {
                        return;
                    }
                }
            }
            tcfVar.clear();
            tcfVar2.clear();
        }

        public boolean c(o84 d, int index) {
            return this.c.setResource(index, d);
        }

        public void d() {
            b<T>[] bVarArr = this.f;
            this.d.subscribe(bVarArr[0]);
            this.e.subscribe(bVarArr[1]);
        }

        @Override // defpackage.o84
        public void dispose() {
            if (this.m) {
                return;
            }
            this.m = true;
            this.c.dispose();
            if (getAndIncrement() == 0) {
                b<T>[] bVarArr = this.f;
                bVarArr[0].b.clear();
                bVarArr[1].b.clear();
            }
        }

        @Override // defpackage.o84
        public boolean isDisposed() {
            return this.m;
        }
    }

    public static final class b<T> implements wgb<T> {
        public final a<T> a;
        public final tcf<T> b;
        public final int c;
        public volatile boolean d;
        public Throwable e;

        public b(a<T> parent, int index, int bufferSize) {
            this.a = parent;
            this.c = index;
            this.b = new tcf<>(bufferSize);
        }

        @Override // defpackage.wgb, defpackage.yv9
        public void onComplete() {
            this.d = true;
            this.a.b();
        }

        @Override // defpackage.wgb
        public void onError(Throwable t) {
            this.e = t;
            this.d = true;
            this.a.b();
        }

        @Override // defpackage.wgb
        public void onNext(T t) {
            this.b.offer(t);
            this.a.b();
        }

        @Override // defpackage.wgb, defpackage.yv9
        public void onSubscribe(o84 d) {
            this.a.c(d, this.c);
        }
    }

    public ldb(deb<? extends T> first, deb<? extends T> second, hz0<? super T, ? super T> comparer, int bufferSize) {
        this.a = first;
        this.b = second;
        this.c = comparer;
        this.d = bufferSize;
    }

    @Override // defpackage.po6
    public c4b<Boolean> fuseToObservable() {
        return dxd.onAssembly(new jdb(this.a, this.b, this.c, this.d));
    }

    @Override // defpackage.oxe
    public void subscribeActual(l1f<? super Boolean> observer) {
        a aVar = new a(observer, this.d, this.a, this.b, this.c);
        observer.onSubscribe(aVar);
        aVar.d();
    }
}
