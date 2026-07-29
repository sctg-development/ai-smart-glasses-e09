package defpackage;

import io.reactivex.Observable;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes6.dex */
public final class kdb<T> extends pxe<Boolean> implements qo6<Boolean> {
    public final eeb<? extends T> a;
    public final eeb<? extends T> b;
    public final iz0<? super T, ? super T> c;
    public final int d;

    public static final class a<T> extends AtomicInteger implements p84 {
        private static final long serialVersionUID = -6178010334400373240L;
        public T C;
        public T F;
        public final m1f<? super Boolean> a;
        public final iz0<? super T, ? super T> b;
        public final t50 c = new t50(2);
        public final eeb<? extends T> d;
        public final eeb<? extends T> e;
        public final b<T>[] f;
        public volatile boolean m;

        public a(m1f<? super Boolean> m1fVar, int i, eeb<? extends T> eebVar, eeb<? extends T> eebVar2, iz0<? super T, ? super T> iz0Var) {
            this.a = m1fVar;
            this.d = eebVar;
            this.e = eebVar2;
            this.b = iz0Var;
            this.f = new b[]{new b<>(this, 0, i), new b<>(this, 1, i)};
        }

        public void a(ucf<T> ucfVar, ucf<T> ucfVar2) {
            this.m = true;
            ucfVar.clear();
            ucfVar2.clear();
        }

        public void b() {
            Throwable th;
            Throwable th2;
            if (getAndIncrement() != 0) {
                return;
            }
            b<T>[] bVarArr = this.f;
            b<T> bVar = bVarArr[0];
            ucf<T> ucfVar = bVar.b;
            b<T> bVar2 = bVarArr[1];
            ucf<T> ucfVar2 = bVar2.b;
            int iAddAndGet = 1;
            while (!this.m) {
                boolean z = bVar.d;
                if (z && (th2 = bVar.e) != null) {
                    a(ucfVar, ucfVar2);
                    this.a.onError(th2);
                    return;
                }
                boolean z2 = bVar2.d;
                if (z2 && (th = bVar2.e) != null) {
                    a(ucfVar, ucfVar2);
                    this.a.onError(th);
                    return;
                }
                if (this.C == null) {
                    this.C = ucfVar.poll();
                }
                boolean z3 = this.C == null;
                if (this.F == null) {
                    this.F = ucfVar2.poll();
                }
                T t = this.F;
                boolean z4 = t == null;
                if (z && z2 && z3 && z4) {
                    this.a.onSuccess(Boolean.TRUE);
                    return;
                }
                if (z && z2 && z3 != z4) {
                    a(ucfVar, ucfVar2);
                    this.a.onSuccess(Boolean.FALSE);
                    return;
                }
                if (!z3 && !z4) {
                    try {
                        if (!this.b.test(this.C, t)) {
                            a(ucfVar, ucfVar2);
                            this.a.onSuccess(Boolean.FALSE);
                            return;
                        } else {
                            this.C = null;
                            this.F = null;
                        }
                    } catch (Throwable th3) {
                        ez4.throwIfFatal(th3);
                        a(ucfVar, ucfVar2);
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
            ucfVar.clear();
            ucfVar2.clear();
        }

        public boolean c(p84 p84Var, int i) {
            return this.c.setResource(i, p84Var);
        }

        public void d() {
            b<T>[] bVarArr = this.f;
            this.d.subscribe(bVarArr[0]);
            this.e.subscribe(bVarArr[1]);
        }

        @Override // defpackage.p84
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

        @Override // defpackage.p84
        public boolean isDisposed() {
            return this.m;
        }
    }

    public static final class b<T> implements vgb<T> {
        public final a<T> a;
        public final ucf<T> b;
        public final int c;
        public volatile boolean d;
        public Throwable e;

        public b(a<T> aVar, int i, int i2) {
            this.a = aVar;
            this.c = i;
            this.b = new ucf<>(i2);
        }

        @Override // defpackage.vgb, defpackage.zv9, defpackage.nh2
        public void onComplete() {
            this.d = true;
            this.a.b();
        }

        @Override // defpackage.vgb, defpackage.zv9, defpackage.m1f, defpackage.nh2
        public void onError(Throwable th) {
            this.e = th;
            this.d = true;
            this.a.b();
        }

        @Override // defpackage.vgb
        public void onNext(T t) {
            this.b.offer(t);
            this.a.b();
        }

        @Override // defpackage.vgb, defpackage.zv9, defpackage.m1f, defpackage.nh2
        public void onSubscribe(p84 p84Var) {
            this.a.c(p84Var, this.c);
        }
    }

    public kdb(eeb<? extends T> eebVar, eeb<? extends T> eebVar2, iz0<? super T, ? super T> iz0Var, int i) {
        this.a = eebVar;
        this.b = eebVar2;
        this.c = iz0Var;
        this.d = i;
    }

    @Override // defpackage.qo6
    public Observable<Boolean> fuseToObservable() {
        return exd.onAssembly(new idb(this.a, this.b, this.c, this.d));
    }

    @Override // defpackage.pxe
    public void subscribeActual(m1f<? super Boolean> m1fVar) {
        a aVar = new a(m1fVar, this.d, this.a, this.b, this.c);
        m1fVar.onSubscribe(aVar);
        aVar.d();
    }
}
