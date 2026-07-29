package defpackage;

import io.reactivex.Observable;
import java.util.Arrays;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes6.dex */
public final class rgb<T, R> extends Observable<R> {
    public final eeb<? extends T>[] a;
    public final Iterable<? extends eeb<? extends T>> b;
    public final fm6<? super Object[], ? extends R> c;
    public final int d;
    public final boolean e;

    public static final class a<T, R> extends AtomicInteger implements p84 {
        private static final long serialVersionUID = 2983708048395377667L;
        public final vgb<? super R> a;
        public final fm6<? super Object[], ? extends R> b;
        public final b<T, R>[] c;
        public final T[] d;
        public final boolean e;
        public volatile boolean f;

        public a(vgb<? super R> vgbVar, fm6<? super Object[], ? extends R> fm6Var, int i, boolean z) {
            this.a = vgbVar;
            this.b = fm6Var;
            this.c = new b[i];
            this.d = (T[]) new Object[i];
            this.e = z;
        }

        public void a() {
            d();
            b();
        }

        public void b() {
            for (b<T, R> bVar : this.c) {
                bVar.dispose();
            }
        }

        public boolean c(boolean z, boolean z2, vgb<? super R> vgbVar, boolean z3, b<?, ?> bVar) {
            if (this.f) {
                a();
                return true;
            }
            if (!z) {
                return false;
            }
            if (z3) {
                if (!z2) {
                    return false;
                }
                Throwable th = bVar.d;
                this.f = true;
                a();
                if (th != null) {
                    vgbVar.onError(th);
                } else {
                    vgbVar.onComplete();
                }
                return true;
            }
            Throwable th2 = bVar.d;
            if (th2 != null) {
                this.f = true;
                a();
                vgbVar.onError(th2);
                return true;
            }
            if (!z2) {
                return false;
            }
            this.f = true;
            a();
            vgbVar.onComplete();
            return true;
        }

        public void d() {
            for (b<T, R> bVar : this.c) {
                bVar.b.clear();
            }
        }

        @Override // defpackage.p84
        public void dispose() {
            if (this.f) {
                return;
            }
            this.f = true;
            b();
            if (getAndIncrement() == 0) {
                d();
            }
        }

        public void drain() {
            Throwable th;
            if (getAndIncrement() != 0) {
                return;
            }
            b<T, R>[] bVarArr = this.c;
            vgb<? super R> vgbVar = this.a;
            T[] tArr = this.d;
            boolean z = this.e;
            int iAddAndGet = 1;
            while (true) {
                int i = 0;
                int i2 = 0;
                for (b<T, R> bVar : bVarArr) {
                    if (tArr[i2] == null) {
                        boolean z2 = bVar.c;
                        T tPoll = bVar.b.poll();
                        boolean z3 = tPoll == null;
                        if (c(z2, z3, vgbVar, z, bVar)) {
                            return;
                        }
                        if (z3) {
                            i++;
                        } else {
                            tArr[i2] = tPoll;
                        }
                    } else if (bVar.c && !z && (th = bVar.d) != null) {
                        this.f = true;
                        a();
                        vgbVar.onError(th);
                        return;
                    }
                    i2++;
                }
                if (i != 0) {
                    iAddAndGet = addAndGet(-iAddAndGet);
                    if (iAddAndGet == 0) {
                        return;
                    }
                } else {
                    try {
                        vgbVar.onNext((Object) d3b.requireNonNull(this.b.apply(tArr.clone()), "The zipper returned a null value"));
                        Arrays.fill(tArr, (Object) null);
                    } catch (Throwable th2) {
                        ez4.throwIfFatal(th2);
                        a();
                        vgbVar.onError(th2);
                        return;
                    }
                }
            }
        }

        @Override // defpackage.p84
        public boolean isDisposed() {
            return this.f;
        }

        public void subscribe(eeb<? extends T>[] eebVarArr, int i) {
            b<T, R>[] bVarArr = this.c;
            int length = bVarArr.length;
            for (int i2 = 0; i2 < length; i2++) {
                bVarArr[i2] = new b<>(this, i);
            }
            lazySet(0);
            this.a.onSubscribe(this);
            for (int i3 = 0; i3 < length && !this.f; i3++) {
                eebVarArr[i3].subscribe(bVarArr[i3]);
            }
        }
    }

    public static final class b<T, R> implements vgb<T> {
        public final a<T, R> a;
        public final ucf<T> b;
        public volatile boolean c;
        public Throwable d;
        public final AtomicReference<p84> e = new AtomicReference<>();

        public b(a<T, R> aVar, int i) {
            this.a = aVar;
            this.b = new ucf<>(i);
        }

        public void dispose() {
            d94.dispose(this.e);
        }

        @Override // defpackage.vgb, defpackage.zv9, defpackage.nh2
        public void onComplete() {
            this.c = true;
            this.a.drain();
        }

        @Override // defpackage.vgb, defpackage.zv9, defpackage.m1f, defpackage.nh2
        public void onError(Throwable th) {
            this.d = th;
            this.c = true;
            this.a.drain();
        }

        @Override // defpackage.vgb
        public void onNext(T t) {
            this.b.offer(t);
            this.a.drain();
        }

        @Override // defpackage.vgb, defpackage.zv9, defpackage.m1f, defpackage.nh2
        public void onSubscribe(p84 p84Var) {
            d94.setOnce(this.e, p84Var);
        }
    }

    public rgb(eeb<? extends T>[] eebVarArr, Iterable<? extends eeb<? extends T>> iterable, fm6<? super Object[], ? extends R> fm6Var, int i, boolean z) {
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
        if (length == 0) {
            vr4.complete(vgbVar);
        } else {
            new a(vgbVar, this.c, length, this.e).subscribe(eebVarArr, this.d);
        }
    }
}
