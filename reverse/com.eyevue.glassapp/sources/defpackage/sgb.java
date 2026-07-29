package defpackage;

import java.util.Arrays;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes6.dex */
public final class sgb<T, R> extends c4b<R> {
    public final deb<? extends T>[] a;
    public final Iterable<? extends deb<? extends T>> b;
    public final im6<? super Object[], ? extends R> c;
    public final int d;
    public final boolean e;

    public static final class a<T, R> extends AtomicInteger implements o84 {
        private static final long serialVersionUID = 2983708048395377667L;
        public final wgb<? super R> a;
        public final im6<? super Object[], ? extends R> b;
        public final b<T, R>[] c;
        public final T[] d;
        public final boolean e;
        public volatile boolean f;

        public a(wgb<? super R> wgbVar, im6<? super Object[], ? extends R> im6Var, int i, boolean z) {
            this.a = wgbVar;
            this.b = im6Var;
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

        public boolean c(boolean d, boolean empty, wgb<? super R> a, boolean delayError, b<?, ?> source) {
            if (this.f) {
                a();
                return true;
            }
            if (!d) {
                return false;
            }
            if (delayError) {
                if (!empty) {
                    return false;
                }
                Throwable th = source.d;
                this.f = true;
                a();
                if (th != null) {
                    a.onError(th);
                } else {
                    a.onComplete();
                }
                return true;
            }
            Throwable th2 = source.d;
            if (th2 != null) {
                this.f = true;
                a();
                a.onError(th2);
                return true;
            }
            if (!empty) {
                return false;
            }
            this.f = true;
            a();
            a.onComplete();
            return true;
        }

        public void d() {
            for (b<T, R> bVar : this.c) {
                bVar.b.clear();
            }
        }

        @Override // defpackage.o84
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
            wgb<? super R> wgbVar = this.a;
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
                        if (c(z2, z3, wgbVar, z, bVar)) {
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
                        wgbVar.onError(th);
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
                        R rApply = this.b.apply(tArr.clone());
                        Objects.requireNonNull(rApply, "The zipper returned a null value");
                        wgbVar.onNext(rApply);
                        Arrays.fill(tArr, (Object) null);
                    } catch (Throwable th2) {
                        fz4.throwIfFatal(th2);
                        a();
                        wgbVar.onError(th2);
                        return;
                    }
                }
            }
        }

        @Override // defpackage.o84
        public boolean isDisposed() {
            return this.f;
        }

        public void subscribe(deb<? extends T>[] sources, int bufferSize) {
            b<T, R>[] bVarArr = this.c;
            int length = bVarArr.length;
            for (int i = 0; i < length; i++) {
                bVarArr[i] = new b<>(this, bufferSize);
            }
            lazySet(0);
            this.a.onSubscribe(this);
            for (int i2 = 0; i2 < length && !this.f; i2++) {
                sources[i2].subscribe(bVarArr[i2]);
            }
        }
    }

    public static final class b<T, R> implements wgb<T> {
        public final a<T, R> a;
        public final tcf<T> b;
        public volatile boolean c;
        public Throwable d;
        public final AtomicReference<o84> e = new AtomicReference<>();

        public b(a<T, R> parent, int bufferSize) {
            this.a = parent;
            this.b = new tcf<>(bufferSize);
        }

        public void dispose() {
            c94.dispose(this.e);
        }

        @Override // defpackage.wgb, defpackage.yv9
        public void onComplete() {
            this.c = true;
            this.a.drain();
        }

        @Override // defpackage.wgb
        public void onError(Throwable t) {
            this.d = t;
            this.c = true;
            this.a.drain();
        }

        @Override // defpackage.wgb
        public void onNext(T t) {
            this.b.offer(t);
            this.a.drain();
        }

        @Override // defpackage.wgb, defpackage.yv9
        public void onSubscribe(o84 d) {
            c94.setOnce(this.e, d);
        }
    }

    public sgb(deb<? extends T>[] sources, Iterable<? extends deb<? extends T>> sourcesIterable, im6<? super Object[], ? extends R> zipper, int bufferSize, boolean delayError) {
        this.a = sources;
        this.b = sourcesIterable;
        this.c = zipper;
        this.d = bufferSize;
        this.e = delayError;
    }

    @Override // defpackage.c4b
    public void subscribeActual(wgb<? super R> observer) {
        int length;
        deb<? extends T>[] debVarArr = this.a;
        if (debVarArr == null) {
            debVarArr = new deb[8];
            length = 0;
            for (deb<? extends T> debVar : this.b) {
                if (length == debVarArr.length) {
                    deb<? extends T>[] debVarArr2 = new deb[(length >> 2) + length];
                    System.arraycopy(debVarArr, 0, debVarArr2, 0, length);
                    debVarArr = debVarArr2;
                }
                debVarArr[length] = debVar;
                length++;
            }
        } else {
            length = debVarArr.length;
        }
        if (length == 0) {
            ur4.complete(observer);
        } else {
            new a(observer, this.c, length, this.e).subscribe(debVarArr, this.d);
        }
    }
}
