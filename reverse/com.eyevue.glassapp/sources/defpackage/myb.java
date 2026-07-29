package defpackage;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes6.dex */
public final class myb<T> extends ww5<T> {
    public final mxb<List<T>> b;
    public final Comparator<? super T> c;

    public static final class a<T> extends AtomicReference<vof> implements v76<List<T>> {
        private static final long serialVersionUID = 6751017204873808094L;
        public final b<T> a;
        public final int b;

        public a(b<T> bVar, int i) {
            this.a = bVar;
            this.b = i;
        }

        public void a() {
            cpf.cancel(this);
        }

        @Override // defpackage.oof
        public void onComplete() {
        }

        @Override // defpackage.oof
        public void onError(Throwable th) {
            this.a.c(th);
        }

        @Override // defpackage.v76, defpackage.oof
        public void onSubscribe(vof vofVar) {
            cpf.setOnce(this, vofVar, Long.MAX_VALUE);
        }

        @Override // defpackage.oof
        public void onNext(List<T> list) {
            this.a.d(list, this.b);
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

        public b(oof<? super T> oofVar, int i, Comparator<? super T> comparator) {
            this.a = oofVar;
            this.e = comparator;
            a<T>[] aVarArr = new a[i];
            for (int i2 = 0; i2 < i; i2++) {
                aVarArr[i2] = new a<>(this, i2);
            }
            this.b = aVarArr;
            this.c = new List[i];
            this.d = new int[i];
            this.C.lazySet(i);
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
            int i2 = 1;
            while (true) {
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
                        int i3 = -1;
                        T t = null;
                        while (i < length) {
                            List<T> list = listArr[i];
                            int i4 = iArr[i];
                            if (list.size() != i4) {
                                if (t == null) {
                                    t = list.get(i4);
                                } else {
                                    T t2 = list.get(i4);
                                    try {
                                        if (this.e.compare(t, t2) > 0) {
                                            t = t2;
                                        }
                                    } catch (Throwable th2) {
                                        ez4.throwIfFatal(th2);
                                        a();
                                        Arrays.fill(listArr, (Object) null);
                                        if (!fra.a(this.F, null, th2)) {
                                            exd.onError(th2);
                                        }
                                        oofVar.onError(this.F.get());
                                        return;
                                    }
                                }
                                i3 = i;
                            }
                            i++;
                        }
                        if (t == null) {
                            Arrays.fill(listArr, (Object) null);
                            oofVar.onComplete();
                            return;
                        } else {
                            oofVar.onNext(t);
                            iArr[i3] = iArr[i3] + 1;
                            j2++;
                        }
                    }
                }
                if (j2 == j) {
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
                    } else {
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
                    }
                }
                if (j2 != 0 && j != Long.MAX_VALUE) {
                    this.f.addAndGet(-j2);
                }
                int iAddAndGet = get();
                if (iAddAndGet == i2 && (iAddAndGet = addAndGet(-i2)) == 0) {
                    return;
                } else {
                    i2 = iAddAndGet;
                }
            }
        }

        public void c(Throwable th) {
            if (fra.a(this.F, null, th)) {
                b();
            } else if (th != this.F.get()) {
                exd.onError(th);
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

        public void d(List<T> list, int i) {
            this.c[i] = list;
            if (this.C.decrementAndGet() == 0) {
                b();
            }
        }

        @Override // defpackage.vof
        public void request(long j) {
            if (cpf.validate(j)) {
                xm0.add(this.f, j);
                if (this.C.get() == 0) {
                    b();
                }
            }
        }
    }

    public myb(mxb<List<T>> mxbVar, Comparator<? super T> comparator) {
        this.b = mxbVar;
        this.c = comparator;
    }

    @Override // defpackage.ww5
    public void subscribeActual(oof<? super T> oofVar) {
        b bVar = new b(oofVar, this.b.parallelism(), this.c);
        oofVar.onSubscribe(bVar);
        this.b.subscribe(bVar.b);
    }
}
