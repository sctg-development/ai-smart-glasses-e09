package defpackage;

import java.util.Objects;
import java.util.concurrent.atomic.AtomicReference;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReadWriteLock;
import java.util.concurrent.locks.ReentrantReadWriteLock;

/* JADX INFO: loaded from: classes3.dex */
public final class oy0<T> extends fof<T> {
    public static final a[] C = new a[0];
    public static final a[] F = new a[0];
    public final AtomicReference<Object> a;
    public final AtomicReference<a<T>[]> b;
    public final ReadWriteLock c;
    public final Lock d;
    public final Lock e;
    public final AtomicReference<Throwable> f;
    public long m;

    public static final class a<T> implements o84, d40.a<Object> {
        public long C;
        public final wgb<? super T> a;
        public final oy0<T> b;
        public boolean c;
        public boolean d;
        public d40<Object> e;
        public boolean f;
        public volatile boolean m;

        public a(wgb<? super T> actual, oy0<T> state) {
            this.a = actual;
            this.b = state;
        }

        public void a() {
            if (this.m) {
                return;
            }
            synchronized (this) {
                try {
                    if (this.m) {
                        return;
                    }
                    if (this.c) {
                        return;
                    }
                    oy0<T> oy0Var = this.b;
                    Lock lock = oy0Var.d;
                    lock.lock();
                    this.C = oy0Var.m;
                    Object obj = oy0Var.a.get();
                    lock.unlock();
                    this.d = obj != null;
                    this.c = true;
                    if (obj == null || test(obj)) {
                        return;
                    }
                    b();
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        public void b() {
            d40<Object> d40Var;
            while (!this.m) {
                synchronized (this) {
                    try {
                        d40Var = this.e;
                        if (d40Var == null) {
                            this.d = false;
                            return;
                        }
                        this.e = null;
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                d40Var.forEachWhile(this);
            }
        }

        public void c(Object value, long stateIndex) {
            if (this.m) {
                return;
            }
            if (!this.f) {
                synchronized (this) {
                    try {
                        if (this.m) {
                            return;
                        }
                        if (this.C == stateIndex) {
                            return;
                        }
                        if (this.d) {
                            d40<Object> d40Var = this.e;
                            if (d40Var == null) {
                                d40Var = new d40<>(4);
                                this.e = d40Var;
                            }
                            d40Var.add(value);
                            return;
                        }
                        this.c = true;
                        this.f = true;
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
            test(value);
        }

        @Override // defpackage.o84
        public void dispose() {
            if (this.m) {
                return;
            }
            this.m = true;
            this.b.b(this);
        }

        @Override // defpackage.o84
        public boolean isDisposed() {
            return this.m;
        }

        @Override // d40.a, defpackage.tqc
        public boolean test(Object o) {
            return this.m || k0b.accept(o, this.a);
        }
    }

    public oy0(T defaultValue) {
        ReentrantReadWriteLock reentrantReadWriteLock = new ReentrantReadWriteLock();
        this.c = reentrantReadWriteLock;
        this.d = reentrantReadWriteLock.readLock();
        this.e = reentrantReadWriteLock.writeLock();
        this.b = new AtomicReference<>(C);
        this.a = new AtomicReference<>(defaultValue);
        this.f = new AtomicReference<>();
    }

    @iya
    @zv1
    public static <T> oy0<T> create() {
        return new oy0<>(null);
    }

    @iya
    @zv1
    public static <T> oy0<T> createDefault(T defaultValue) {
        Objects.requireNonNull(defaultValue, "defaultValue is null");
        return new oy0<>(defaultValue);
    }

    public boolean a(a<T> rs) {
        a<T>[] aVarArr;
        a[] aVarArr2;
        do {
            aVarArr = this.b.get();
            if (aVarArr == F) {
                return false;
            }
            int length = aVarArr.length;
            aVarArr2 = new a[length + 1];
            System.arraycopy(aVarArr, 0, aVarArr2, 0, length);
            aVarArr2[length] = rs;
        } while (!fra.a(this.b, aVarArr, aVarArr2));
        return true;
    }

    public void b(a<T> rs) {
        a<T>[] aVarArr;
        a[] aVarArr2;
        do {
            aVarArr = this.b.get();
            int length = aVarArr.length;
            if (length == 0) {
                return;
            }
            int i = 0;
            while (true) {
                if (i >= length) {
                    i = -1;
                    break;
                } else if (aVarArr[i] == rs) {
                    break;
                } else {
                    i++;
                }
            }
            if (i < 0) {
                return;
            }
            if (length == 1) {
                aVarArr2 = C;
            } else {
                a[] aVarArr3 = new a[length - 1];
                System.arraycopy(aVarArr, 0, aVarArr3, 0, i);
                System.arraycopy(aVarArr, i + 1, aVarArr3, i, (length - i) - 1);
                aVarArr2 = aVarArr3;
            }
        } while (!fra.a(this.b, aVarArr, aVarArr2));
    }

    public void c(Object o) {
        this.e.lock();
        this.m++;
        this.a.lazySet(o);
        this.e.unlock();
    }

    @zv1
    public int d() {
        return this.b.get().length;
    }

    public a<T>[] e(Object terminalValue) {
        c(terminalValue);
        return this.b.getAndSet(F);
    }

    @Override // defpackage.fof
    @h1b
    @zv1
    public Throwable getThrowable() {
        Object obj = this.a.get();
        if (k0b.isError(obj)) {
            return k0b.getError(obj);
        }
        return null;
    }

    @h1b
    @zv1
    public T getValue() {
        Object obj = this.a.get();
        if (k0b.isComplete(obj) || k0b.isError(obj)) {
            return null;
        }
        return (T) k0b.getValue(obj);
    }

    @Override // defpackage.fof
    @zv1
    public boolean hasComplete() {
        return k0b.isComplete(this.a.get());
    }

    @Override // defpackage.fof
    @zv1
    public boolean hasObservers() {
        return this.b.get().length != 0;
    }

    @Override // defpackage.fof
    @zv1
    public boolean hasThrowable() {
        return k0b.isError(this.a.get());
    }

    @zv1
    public boolean hasValue() {
        Object obj = this.a.get();
        return (obj == null || k0b.isComplete(obj) || k0b.isError(obj)) ? false : true;
    }

    @Override // defpackage.wgb, defpackage.yv9
    public void onComplete() {
        if (fra.a(this.f, null, bz4.a)) {
            Object objComplete = k0b.complete();
            for (a<T> aVar : e(objComplete)) {
                aVar.c(objComplete, this.m);
            }
        }
    }

    @Override // defpackage.wgb
    public void onError(Throwable t) {
        bz4.nullCheck(t, "onError called with a null Throwable.");
        if (!fra.a(this.f, null, t)) {
            dxd.onError(t);
            return;
        }
        Object objError = k0b.error(t);
        for (a<T> aVar : e(objError)) {
            aVar.c(objError, this.m);
        }
    }

    @Override // defpackage.wgb
    public void onNext(T t) {
        bz4.nullCheck(t, "onNext called with a null value.");
        if (this.f.get() != null) {
            return;
        }
        Object next = k0b.next(t);
        c(next);
        for (a<T> aVar : this.b.get()) {
            aVar.c(next, this.m);
        }
    }

    @Override // defpackage.wgb, defpackage.yv9
    public void onSubscribe(o84 d) {
        if (this.f.get() != null) {
            d.dispose();
        }
    }

    @Override // defpackage.c4b
    public void subscribeActual(wgb<? super T> observer) {
        a<T> aVar = new a<>(observer, this);
        observer.onSubscribe(aVar);
        if (a(aVar)) {
            if (aVar.m) {
                b(aVar);
                return;
            } else {
                aVar.a();
                return;
            }
        }
        Throwable th = this.f.get();
        if (th == bz4.a) {
            observer.onComplete();
        } else {
            observer.onError(th);
        }
    }
}
