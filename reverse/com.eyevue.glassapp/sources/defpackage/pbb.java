package defpackage;

import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes6.dex */
public final class pbb<T> extends qr2<T> implements t47<T> {
    public final deb<T> a;
    public final AtomicReference<b<T>> b = new AtomicReference<>();

    public static final class a<T> extends AtomicReference<b<T>> implements o84 {
        private static final long serialVersionUID = 7463222674719692880L;
        public final wgb<? super T> a;

        public a(wgb<? super T> downstream, b<T> parent) {
            this.a = downstream;
            lazySet(parent);
        }

        @Override // defpackage.o84
        public void dispose() {
            b<T> andSet = getAndSet(null);
            if (andSet != null) {
                andSet.remove(this);
            }
        }

        @Override // defpackage.o84
        public boolean isDisposed() {
            return get() == null;
        }
    }

    public static final class b<T> extends AtomicReference<a<T>[]> implements wgb<T>, o84 {
        public static final a[] e = new a[0];
        public static final a[] f = new a[0];
        private static final long serialVersionUID = -3251430252873581268L;
        public final AtomicReference<b<T>> b;
        public Throwable d;
        public final AtomicBoolean a = new AtomicBoolean();
        public final AtomicReference<o84> c = new AtomicReference<>();

        public b(AtomicReference<b<T>> current) {
            this.b = current;
            lazySet(e);
        }

        public boolean add(a<T> inner) {
            a<T>[] aVarArr;
            a[] aVarArr2;
            do {
                aVarArr = get();
                if (aVarArr == f) {
                    return false;
                }
                int length = aVarArr.length;
                aVarArr2 = new a[length + 1];
                System.arraycopy(aVarArr, 0, aVarArr2, 0, length);
                aVarArr2[length] = inner;
            } while (!compareAndSet(aVarArr, aVarArr2));
            return true;
        }

        @Override // defpackage.o84
        public void dispose() {
            getAndSet(f);
            fra.a(this.b, this, null);
            c94.dispose(this.c);
        }

        @Override // defpackage.o84
        public boolean isDisposed() {
            return get() == f;
        }

        @Override // defpackage.wgb, defpackage.yv9
        public void onComplete() {
            this.c.lazySet(c94.DISPOSED);
            for (a<T> aVar : getAndSet(f)) {
                aVar.a.onComplete();
            }
        }

        @Override // defpackage.wgb
        public void onError(Throwable e2) {
            o84 o84Var = this.c.get();
            c94 c94Var = c94.DISPOSED;
            if (o84Var == c94Var) {
                dxd.onError(e2);
                return;
            }
            this.d = e2;
            this.c.lazySet(c94Var);
            for (a<T> aVar : getAndSet(f)) {
                aVar.a.onError(e2);
            }
        }

        @Override // defpackage.wgb
        public void onNext(T t) {
            for (a<T> aVar : get()) {
                aVar.a.onNext(t);
            }
        }

        @Override // defpackage.wgb, defpackage.yv9
        public void onSubscribe(o84 d) {
            c94.setOnce(this.c, d);
        }

        public void remove(a<T> inner) {
            a<T>[] aVarArr;
            a[] aVarArr2;
            do {
                aVarArr = get();
                int length = aVarArr.length;
                if (length == 0) {
                    return;
                }
                int i = 0;
                while (true) {
                    if (i >= length) {
                        i = -1;
                        break;
                    } else if (aVarArr[i] == inner) {
                        break;
                    } else {
                        i++;
                    }
                }
                if (i < 0) {
                    return;
                }
                aVarArr2 = e;
                if (length != 1) {
                    aVarArr2 = new a[length - 1];
                    System.arraycopy(aVarArr, 0, aVarArr2, 0, i);
                    System.arraycopy(aVarArr, i + 1, aVarArr2, i, (length - i) - 1);
                }
            } while (!compareAndSet(aVarArr, aVarArr2));
        }
    }

    public pbb(deb<T> source) {
        this.a = source;
    }

    @Override // defpackage.qr2
    public void connect(tu2<? super o84> connection) {
        b<T> bVar;
        while (true) {
            bVar = this.b.get();
            if (bVar != null && !bVar.isDisposed()) {
                break;
            }
            b<T> bVar2 = new b<>(this.b);
            if (fra.a(this.b, bVar, bVar2)) {
                bVar = bVar2;
                break;
            }
        }
        boolean z = false;
        if (!bVar.a.get() && bVar.a.compareAndSet(false, true)) {
            z = true;
        }
        try {
            connection.accept(bVar);
            if (z) {
                this.a.subscribe(bVar);
            }
        } catch (Throwable th) {
            fz4.throwIfFatal(th);
            throw bz4.wrapOrThrow(th);
        }
    }

    @Override // defpackage.qr2
    public void reset() {
        b<T> bVar = this.b.get();
        if (bVar == null || !bVar.isDisposed()) {
            return;
        }
        fra.a(this.b, bVar, null);
    }

    @Override // defpackage.t47
    public deb<T> source() {
        return this.a;
    }

    @Override // defpackage.c4b
    public void subscribeActual(wgb<? super T> observer) {
        b<T> bVar;
        while (true) {
            bVar = this.b.get();
            if (bVar != null) {
                break;
            }
            b<T> bVar2 = new b<>(this.b);
            if (fra.a(this.b, bVar, bVar2)) {
                bVar = bVar2;
                break;
            }
        }
        a<T> aVar = new a<>(observer, bVar);
        observer.onSubscribe(aVar);
        if (bVar.add(aVar)) {
            if (aVar.isDisposed()) {
                bVar.remove(aVar);
            }
        } else {
            Throwable th = bVar.d;
            if (th != null) {
                observer.onError(th);
            } else {
                observer.onComplete();
            }
        }
    }
}
