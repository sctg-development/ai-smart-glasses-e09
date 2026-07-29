package defpackage;

import java.lang.reflect.Array;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReadWriteLock;
import java.util.concurrent.locks.ReentrantReadWriteLock;

/* JADX INFO: loaded from: classes6.dex */
public final class ly0<T> extends b56<T> {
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

    public static final class a<T> extends AtomicLong implements vof, c40.a<Object> {
        private static final long serialVersionUID = 3293175281126227086L;
        public long C;
        public final oof<? super T> a;
        public final ly0<T> b;
        public boolean c;
        public boolean d;
        public c40<Object> e;
        public boolean f;
        public volatile boolean m;

        public a(oof<? super T> oofVar, ly0<T> ly0Var) {
            this.a = oofVar;
            this.b = ly0Var;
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
                    ly0<T> ly0Var = this.b;
                    Lock lock = ly0Var.d;
                    lock.lock();
                    this.C = ly0Var.C;
                    Object obj = ly0Var.f.get();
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
            c40<Object> c40Var;
            while (!this.m) {
                synchronized (this) {
                    try {
                        c40Var = this.e;
                        if (c40Var == null) {
                            this.d = false;
                            return;
                        }
                        this.e = null;
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                c40Var.forEachWhile(this);
            }
        }

        public void c(Object obj, long j) {
            if (this.m) {
                return;
            }
            if (!this.f) {
                synchronized (this) {
                    try {
                        if (this.m) {
                            return;
                        }
                        if (this.C == j) {
                            return;
                        }
                        if (this.d) {
                            c40<Object> c40Var = this.e;
                            if (c40Var == null) {
                                c40Var = new c40<>(4);
                                this.e = c40Var;
                            }
                            c40Var.add(obj);
                            return;
                        }
                        this.c = true;
                        this.f = true;
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
            test(obj);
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
        public void request(long j) {
            if (cpf.validate(j)) {
                xm0.add(this, j);
            }
        }

        @Override // c40.a, defpackage.sqc
        public boolean test(Object obj) {
            if (this.m) {
                return true;
            }
            if (j0b.isComplete(obj)) {
                this.a.onComplete();
                return true;
            }
            if (j0b.isError(obj)) {
                this.a.onError(j0b.getError(obj));
                return true;
            }
            long j = get();
            if (j == 0) {
                cancel();
                this.a.onError(new rfa("Could not deliver value due to lack of requests"));
                return true;
            }
            this.a.onNext((Object) j0b.getValue(obj));
            if (j == Long.MAX_VALUE) {
                return false;
            }
            decrementAndGet();
            return false;
        }
    }

    public ly0() {
        this.f = new AtomicReference<>();
        ReentrantReadWriteLock reentrantReadWriteLock = new ReentrantReadWriteLock();
        this.c = reentrantReadWriteLock;
        this.d = reentrantReadWriteLock.readLock();
        this.e = reentrantReadWriteLock.writeLock();
        this.b = new AtomicReference<>(H);
        this.m = new AtomicReference<>();
    }

    @yv1
    @hya
    public static <T> ly0<T> create() {
        return new ly0<>();
    }

    @yv1
    @hya
    public static <T> ly0<T> createDefault(T t) {
        d3b.requireNonNull(t, "defaultValue is null");
        return new ly0<>(t);
    }

    public boolean b(a<T> aVar) {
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
            aVarArr2[length] = aVar;
        } while (!fra.a(this.b, aVarArr, aVarArr2));
        return true;
    }

    public void c(a<T> aVar) {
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
                } else if (aVarArr[i] == aVar) {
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

    public void d(Object obj) {
        Lock lock = this.e;
        lock.lock();
        this.C++;
        this.f.lazySet(obj);
        lock.unlock();
    }

    public int e() {
        return this.b.get().length;
    }

    public a<T>[] f(Object obj) {
        a<T>[] andSet = this.b.get();
        a<T>[] aVarArr = L;
        if (andSet != aVarArr && (andSet = this.b.getAndSet(aVarArr)) != aVarArr) {
            d(obj);
        }
        return andSet;
    }

    @Override // defpackage.b56
    @g1b
    public Throwable getThrowable() {
        Object obj = this.f.get();
        if (j0b.isError(obj)) {
            return j0b.getError(obj);
        }
        return null;
    }

    @g1b
    public T getValue() {
        Object obj = this.f.get();
        if (j0b.isComplete(obj) || j0b.isError(obj)) {
            return null;
        }
        return (T) j0b.getValue(obj);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Deprecated
    public Object[] getValues() {
        Object[] objArr = F;
        Object[] values = getValues(objArr);
        return values == objArr ? new Object[0] : values;
    }

    @Override // defpackage.b56
    public boolean hasComplete() {
        return j0b.isComplete(this.f.get());
    }

    @Override // defpackage.b56
    public boolean hasSubscribers() {
        return this.b.get().length != 0;
    }

    @Override // defpackage.b56
    public boolean hasThrowable() {
        return j0b.isError(this.f.get());
    }

    public boolean hasValue() {
        Object obj = this.f.get();
        return (obj == null || j0b.isComplete(obj) || j0b.isError(obj)) ? false : true;
    }

    public boolean offer(T t) {
        if (t == null) {
            onError(new NullPointerException("onNext called with null. Null values are generally not allowed in 2.x operators and sources."));
            return true;
        }
        a<T>[] aVarArr = this.b.get();
        for (a<T> aVar : aVarArr) {
            if (aVar.isFull()) {
                return false;
            }
        }
        Object next = j0b.next(t);
        d(next);
        for (a<T> aVar2 : aVarArr) {
            aVar2.c(next, this.C);
        }
        return true;
    }

    @Override // defpackage.oof
    public void onComplete() {
        if (fra.a(this.m, null, az4.a)) {
            Object objComplete = j0b.complete();
            for (a<T> aVar : f(objComplete)) {
                aVar.c(objComplete, this.C);
            }
        }
    }

    @Override // defpackage.oof
    public void onError(Throwable th) {
        d3b.requireNonNull(th, "onError called with null. Null values are generally not allowed in 2.x operators and sources.");
        if (!fra.a(this.m, null, th)) {
            exd.onError(th);
            return;
        }
        Object objError = j0b.error(th);
        for (a<T> aVar : f(objError)) {
            aVar.c(objError, this.C);
        }
    }

    @Override // defpackage.oof
    public void onNext(T t) {
        d3b.requireNonNull(t, "onNext called with null. Null values are generally not allowed in 2.x operators and sources.");
        if (this.m.get() != null) {
            return;
        }
        Object next = j0b.next(t);
        d(next);
        for (a<T> aVar : this.b.get()) {
            aVar.c(next, this.C);
        }
    }

    @Override // defpackage.oof
    public void onSubscribe(vof vofVar) {
        if (this.m.get() != null) {
            vofVar.cancel();
        } else {
            vofVar.request(Long.MAX_VALUE);
        }
    }

    @Override // defpackage.ww5
    public void subscribeActual(oof<? super T> oofVar) {
        a<T> aVar = new a<>(oofVar, this);
        oofVar.onSubscribe(aVar);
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
        if (th == az4.a) {
            oofVar.onComplete();
        } else {
            oofVar.onError(th);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Deprecated
    public T[] getValues(T[] tArr) {
        Object obj = this.f.get();
        if (obj != null && !j0b.isComplete(obj) && !j0b.isError(obj)) {
            Object value = j0b.getValue(obj);
            if (tArr.length != 0) {
                tArr[0] = value;
                if (tArr.length == 1) {
                    return tArr;
                }
                tArr[1] = 0;
                return tArr;
            }
            T[] tArr2 = (T[]) ((Object[]) Array.newInstance(tArr.getClass().getComponentType(), 1));
            tArr2[0] = value;
            return tArr2;
        }
        if (tArr.length != 0) {
            tArr[0] = 0;
        }
        return tArr;
    }

    public ly0(T t) {
        this();
        this.f.lazySet(d3b.requireNonNull(t, "defaultValue is null"));
    }
}
