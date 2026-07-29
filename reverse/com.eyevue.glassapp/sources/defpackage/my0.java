package defpackage;

import java.util.Objects;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReadWriteLock;
import java.util.concurrent.locks.ReentrantReadWriteLock;

/* JADX INFO: loaded from: classes3.dex */
public final class my0<T> extends a56<T> {
    public static final Object[] F = new Object[0];
    public static final a[] H = new a[0];
    public static final a[] L = new a[0];
    public long C;
    public final AtomicReference<a<T>[]> b;
    public final ReadWriteLock c;
    public final Lock d;
    public final Lock e;
    public final AtomicReference<Object> f;
    public final AtomicReference<Throwable> m;

    public static final class a<T> extends AtomicLong implements vof, d40.a<Object> {
        private static final long serialVersionUID = 3293175281126227086L;
        public long C;
        public final oof<? super T> a;
        public final my0<T> b;
        public boolean c;
        public boolean d;
        public d40<Object> e;
        public boolean f;
        public volatile boolean m;

        public a(oof<? super T> actual, my0<T> state) {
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
                    my0<T> my0Var = this.b;
                    Lock lock = my0Var.d;
                    lock.lock();
                    this.C = my0Var.C;
                    Object obj = my0Var.f.get();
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

        @Override // defpackage.vof
        public void cancel() {
            if (this.m) {
                return;
            }
            this.m = true;
            this.b.c(this);
        }

        public boolean isFull() {
            return get() == 0;
        }

        @Override // defpackage.vof
        public void request(long n) {
            if (bpf.validate(n)) {
                wm0.add(this, n);
            }
        }

        @Override // d40.a, defpackage.tqc
        public boolean test(Object obj) {
            if (this.m) {
                return true;
            }
            if (k0b.isComplete(obj)) {
                this.a.onComplete();
                return true;
            }
            if (k0b.isError(obj)) {
                this.a.onError(k0b.getError(obj));
                return true;
            }
            long j = get();
            if (j == 0) {
                cancel();
                this.a.onError(new qfa("Could not deliver value due to lack of requests"));
                return true;
            }
            this.a.onNext((Object) k0b.getValue(obj));
            if (j == Long.MAX_VALUE) {
                return false;
            }
            decrementAndGet();
            return false;
        }
    }

    public my0() {
        this.f = new AtomicReference<>();
        ReentrantReadWriteLock reentrantReadWriteLock = new ReentrantReadWriteLock();
        this.c = reentrantReadWriteLock;
        this.d = reentrantReadWriteLock.readLock();
        this.e = reentrantReadWriteLock.writeLock();
        this.b = new AtomicReference<>(H);
        this.m = new AtomicReference<>();
    }

    @iya
    @zv1
    public static <T> my0<T> create() {
        return new my0<>();
    }

    @iya
    @zv1
    public static <T> my0<T> createDefault(T defaultValue) {
        Objects.requireNonNull(defaultValue, "defaultValue is null");
        return new my0<>(defaultValue);
    }

    public boolean b(a<T> rs) {
        a<T>[] aVarArr;
        a[] aVarArr2;
        do {
            aVarArr = this.b.get();
            if (aVarArr == L) {
                return false;
            }
            int length = aVarArr.length;
            aVarArr2 = new a[length + 1];
            System.arraycopy(aVarArr, 0, aVarArr2, 0, length);
            aVarArr2[length] = rs;
        } while (!fra.a(this.b, aVarArr, aVarArr2));
        return true;
    }

    public void c(a<T> rs) {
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
                aVarArr2 = H;
            } else {
                a[] aVarArr3 = new a[length - 1];
                System.arraycopy(aVarArr, 0, aVarArr3, 0, i);
                System.arraycopy(aVarArr, i + 1, aVarArr3, i, (length - i) - 1);
                aVarArr2 = aVarArr3;
            }
        } while (!fra.a(this.b, aVarArr, aVarArr2));
    }

    public void d(Object o) {
        Lock lock = this.e;
        lock.lock();
        this.C++;
        this.f.lazySet(o);
        lock.unlock();
    }

    @zv1
    public int e() {
        return this.b.get().length;
    }

    public a<T>[] f(Object terminalValue) {
        d(terminalValue);
        return this.b.getAndSet(L);
    }

    @Override // defpackage.a56
    @h1b
    @zv1
    public Throwable getThrowable() {
        Object obj = this.f.get();
        if (k0b.isError(obj)) {
            return k0b.getError(obj);
        }
        return null;
    }

    @h1b
    @zv1
    public T getValue() {
        Object obj = this.f.get();
        if (k0b.isComplete(obj) || k0b.isError(obj)) {
            return null;
        }
        return (T) k0b.getValue(obj);
    }

    @Override // defpackage.a56
    @zv1
    public boolean hasComplete() {
        return k0b.isComplete(this.f.get());
    }

    @Override // defpackage.a56
    @zv1
    public boolean hasSubscribers() {
        return this.b.get().length != 0;
    }

    @Override // defpackage.a56
    @zv1
    public boolean hasThrowable() {
        return k0b.isError(this.f.get());
    }

    @zv1
    public boolean hasValue() {
        Object obj = this.f.get();
        return (obj == null || k0b.isComplete(obj) || k0b.isError(obj)) ? false : true;
    }

    @zv1
    public boolean offer(@iya T t) {
        bz4.nullCheck(t, "offer called with a null value.");
        a<T>[] aVarArr = this.b.get();
        for (a<T> aVar : aVarArr) {
            if (aVar.isFull()) {
                return false;
            }
        }
        Object next = k0b.next(t);
        d(next);
        for (a<T> aVar2 : aVarArr) {
            aVar2.c(next, this.C);
        }
        return true;
    }

    @Override // defpackage.oof
    public void onComplete() {
        if (fra.a(this.m, null, bz4.a)) {
            Object objComplete = k0b.complete();
            for (a<T> aVar : f(objComplete)) {
                aVar.c(objComplete, this.C);
            }
        }
    }

    @Override // defpackage.oof
    public void onError(@iya Throwable t) {
        bz4.nullCheck(t, "onError called with a null Throwable.");
        if (!fra.a(this.m, null, t)) {
            dxd.onError(t);
            return;
        }
        Object objError = k0b.error(t);
        for (a<T> aVar : f(objError)) {
            aVar.c(objError, this.C);
        }
    }

    @Override // defpackage.oof
    public void onNext(@iya T t) {
        bz4.nullCheck(t, "onNext called with a null value.");
        if (this.m.get() != null) {
            return;
        }
        Object next = k0b.next(t);
        d(next);
        for (a<T> aVar : this.b.get()) {
            aVar.c(next, this.C);
        }
    }

    @Override // defpackage.oof
    public void onSubscribe(@iya vof s) {
        if (this.m.get() != null) {
            s.cancel();
        } else {
            s.request(Long.MAX_VALUE);
        }
    }

    @Override // defpackage.vw5
    public void subscribeActual(@iya oof<? super T> s) {
        a<T> aVar = new a<>(s, this);
        s.onSubscribe(aVar);
        if (b(aVar)) {
            if (aVar.m) {
                c(aVar);
                return;
            } else {
                aVar.a();
                return;
            }
        }
        Throwable th = this.m.get();
        if (th == bz4.a) {
            s.onComplete();
        } else {
            s.onError(th);
        }
    }

    public my0(T defaultValue) {
        this();
        this.f.lazySet(defaultValue);
    }
}
