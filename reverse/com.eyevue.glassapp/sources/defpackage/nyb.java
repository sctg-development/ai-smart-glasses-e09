package defpackage;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes6.dex */
public final class nyb<T> extends vw5<T> {
    public final lxb<List<T>> b;
    public final Comparator<? super T> c;

    public static final class a<T> extends AtomicReference<vof> implements u76<List<T>> {
        private static final long serialVersionUID = 6751017204873808094L;
        public final b<T> a;
        public final int b;

        public a(b<T> parent, int index) {
            this.a = parent;
            this.b = index;
        }

        public void a() {
            bpf.cancel(this);
        }

        @Override // defpackage.oof
        public void onComplete() {
        }

        @Override // defpackage.oof
        public void onError(Throwable t) {
            this.a.c(t);
        }

        @Override // defpackage.u76, defpackage.oof
        public void onSubscribe(vof s) {
            bpf.setOnce(this, s, Long.MAX_VALUE);
        }

        @Override // defpackage.oof
        public void onNext(List<T> t) {
            this.a.d(t, this.b);
        }
    }

    public static final class b<T> extends AtomicInteger implements vof {
        private static final long serialVersionUID = 3481980673745556697L;
        public final oof<? super T> a;
        public final a<T>[] b;
        public final List<T>[] c;
        public final int[] d;
        public final Comparator<? super T> e;
        public volatile boolean m;
        public final AtomicLong f = new AtomicLong();
        public final AtomicInteger C = new AtomicInteger();
        public final AtomicReference<Throwable> F = new AtomicReference<>();

        public b(oof<? super T> actual, int n, Comparator<? super T> comparator) {
            this.a = actual;
            this.e = comparator;
            a<T>[] aVarArr = new a[n];
            for (int i = 0; i < n; i++) {
                aVarArr[i] = new a<>(this, i);
            }
            this.b = aVarArr;
            this.c = new List[n];
            this.d = new int[n];
            this.C.lazySet(n);
        }

        public void a() {
            for (a<T> aVar : this.b) {
                aVar.a();
            }
        }

        public void b() {
            int i;
            if (getAndIncrement() != 0) {
                return;
            }
            oof<? super T> oofVar = this.a;
            List<T>[] listArr = this.c;
            int[] iArr = this.d;
            int length = iArr.length;
            int iAddAndGet = 1;
            do {
                long j = this.f.get();
                long j2 = 0;
                while (true) {
                    i = 0;
                    if (j2 != j) {
                        if (this.m) {
                            Arrays.fill(listArr, (Object) null);
                            return;
                        }
                        Throwable th = this.F.get();
                        if (th != null) {
                            a();
                            Arrays.fill(listArr, (Object) null);
                            oofVar.onError(th);
                            return;
                        }
                        int i2 = -1;
                        T t = null;
                        while (i < length) {
                            List<T> list = listArr[i];
                            int i3 = iArr[i];
                            if (list.size() != i3) {
                                if (t == null) {
                                    t = list.get(i3);
                                } else {
                                    T t2 = list.get(i3);
                                    try {
                                        if (this.e.compare(t, t2) > 0) {
                                            t = t2;
                                        }
                                    } catch (Throwable th2) {
                                        fz4.throwIfFatal(th2);
                                        a();
                                        Arrays.fill(listArr, (Object) null);
                                        if (!fra.a(this.F, null, th2)) {
                                            dxd.onError(th2);
                                        }
                                        oofVar.onError(this.F.get());
                                        return;
                                    }
                                }
                                i2 = i;
                            }
                            i++;
                        }
                        if (t == null) {
                            Arrays.fill(listArr, (Object) null);
                            oofVar.onComplete();
                            return;
                        } else {
                            oofVar.onNext(t);
                            iArr[i2] = iArr[i2] + 1;
                            j2++;
                        }
                    }
                }
                if (this.m) {
                    Arrays.fill(listArr, (Object) null);
                    return;
                }
                Throwable th3 = this.F.get();
                if (th3 != null) {
                    a();
                    Arrays.fill(listArr, (Object) null);
                    oofVar.onError(th3);
                    return;
                }
                while (true) {
                    if (i >= length) {
                        Arrays.fill(listArr, (Object) null);
                        oofVar.onComplete();
                        return;
                    } else if (iArr[i] != listArr[i].size()) {
                        break;
                    } else {
                        i++;
                    }
                }
                if (j2 != 0) {
                    wm0.produced(this.f, j2);
                }
                iAddAndGet = addAndGet(-iAddAndGet);
            } while (iAddAndGet != 0);
        }

        public void c(Throwable e) {
            if (fra.a(this.F, null, e)) {
                b();
            } else if (e != this.F.get()) {
                dxd.onError(e);
            }
        }

        @Override // defpackage.vof
        public void cancel() {
            if (this.m) {
                return;
            }
            this.m = true;
            a();
            if (getAndIncrement() == 0) {
                Arrays.fill(this.c, (Object) null);
            }
        }

        public void d(List<T> value, int index) {
            this.c[index] = value;
            if (this.C.decrementAndGet() == 0) {
                b();
            }
        }

        @Override // defpackage.vof
        public void request(long n) {
            if (bpf.validate(n)) {
                wm0.add(this.f, n);
                if (this.C.get() == 0) {
                    b();
                }
            }
        }
    }

    public nyb(lxb<List<T>> source, Comparator<? super T> comparator) {
        this.b = source;
        this.c = comparator;
    }

    @Override // defpackage.vw5
    public void subscribeActual(oof<? super T> s) {
        b bVar = new b(s, this.b.parallelism(), this.c);
        s.onSubscribe(bVar);
        this.b.subscribe(bVar.b);
    }
}
