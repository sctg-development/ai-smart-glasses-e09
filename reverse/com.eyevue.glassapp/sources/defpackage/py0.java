package defpackage;

import java.lang.reflect.Array;
import java.util.concurrent.atomic.AtomicReference;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReadWriteLock;
import java.util.concurrent.locks.ReentrantReadWriteLock;

/* JADX INFO: loaded from: classes5.dex */
public final class py0<T> extends eof<T> {
    public static final Object[] C = new Object[0];
    public static final a[] F = new a[0];
    public static final a[] H = new a[0];
    public final AtomicReference<Object> a;
    public final AtomicReference<a<T>[]> b;
    public final ReadWriteLock c;
    public final Lock d;
    public final Lock e;
    public final AtomicReference<Throwable> f;
    public long m;

    public static final class a<T> implements p84, c40.a<Object> {
        public long C;
        public final vgb<? super T> a;
        public final py0<T> b;
        public boolean c;
        public boolean d;
        public c40<Object> e;
        public boolean f;
        public volatile boolean m;

        public a(vgb<? super T> vgbVar, py0<T> py0Var) {
            this.a = vgbVar;
            this.b = py0Var;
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
                    py0<T> py0Var = this.b;
                    Lock lock = py0Var.d;
                    lock.lock();
                    this.C = py0Var.m;
                    Object obj = py0Var.a.get();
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

        @Override // defpackage.p84
        public void dispose() {
            if (this.m) {
                return;
            }
            this.m = true;
            this.b.b(this);
        }

        @Override // defpackage.p84
        public boolean isDisposed() {
            return this.m;
        }

        @Override // c40.a, defpackage.sqc
        public boolean test(Object obj) {
            return this.m || j0b.accept(obj, this.a);
        }
    }

    public py0() {
        ReentrantReadWriteLock reentrantReadWriteLock = new ReentrantReadWriteLock();
        this.c = reentrantReadWriteLock;
        this.d = reentrantReadWriteLock.readLock();
        this.e = reentrantReadWriteLock.writeLock();
        this.b = new AtomicReference<>(F);
        this.a = new AtomicReference<>();
        this.f = new AtomicReference<>();
    }

    @yv1
    @hya
    public static <T> py0<T> create() {
        return new py0<>();
    }

    @yv1
    @hya
    public static <T> py0<T> createDefault(T t) {
        return new py0<>(t);
    }

    public boolean a(a<T> aVar) {
        a<T>[] aVarArr;
        a[] aVarArr2;
        do {
            aVarArr = this.b.get();
            if (aVarArr == H) {
                return false;
            }
            int length = aVarArr.length;
            aVarArr2 = new a[length + 1];
            System.arraycopy(aVarArr, 0, aVarArr2, 0, length);
            aVarArr2[length] = aVar;
        } while (!fra.a(this.b, aVarArr, aVarArr2));
        return true;
    }

    public void b(a<T> aVar) {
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
                aVarArr2 = F;
            } else {
                a[] aVarArr3 = new a[length - 1];
                System.arraycopy(aVarArr, 0, aVarArr3, 0, i);
                System.arraycopy(aVarArr, i + 1, aVarArr3, i, (length - i) - 1);
                aVarArr2 = aVarArr3;
            }
        } while (!fra.a(this.b, aVarArr, aVarArr2));
    }

    public void c(Object obj) {
        this.e.lock();
        this.m++;
        this.a.lazySet(obj);
        this.e.unlock();
    }

    public int d() {
        return this.b.get().length;
    }

    public a<T>[] e(Object obj) {
        AtomicReference<a<T>[]> atomicReference = this.b;
        a<T>[] aVarArr = H;
        a<T>[] andSet = atomicReference.getAndSet(aVarArr);
        if (andSet != aVarArr) {
            c(obj);
        }
        return andSet;
    }

    @Override // defpackage.eof
    @g1b
    public Throwable getThrowable() {
        Object obj = this.a.get();
        if (j0b.isError(obj)) {
            return j0b.getError(obj);
        }
        return null;
    }

    @g1b
    public T getValue() {
        Object obj = this.a.get();
        if (j0b.isComplete(obj) || j0b.isError(obj)) {
            return null;
        }
        return (T) j0b.getValue(obj);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Deprecated
    public Object[] getValues() {
        Object[] objArr = C;
        Object[] values = getValues(objArr);
        return values == objArr ? new Object[0] : values;
    }

    @Override // defpackage.eof
    public boolean hasComplete() {
        return j0b.isComplete(this.a.get());
    }

    @Override // defpackage.eof
    public boolean hasObservers() {
        return this.b.get().length != 0;
    }

    @Override // defpackage.eof
    public boolean hasThrowable() {
        return j0b.isError(this.a.get());
    }

    public boolean hasValue() {
        Object obj = this.a.get();
        return (obj == null || j0b.isComplete(obj) || j0b.isError(obj)) ? false : true;
    }

    @Override // defpackage.vgb, defpackage.zv9, defpackage.nh2
    public void onComplete() {
        if (fra.a(this.f, null, az4.a)) {
            Object objComplete = j0b.complete();
            for (a<T> aVar : e(objComplete)) {
                aVar.c(objComplete, this.m);
            }
        }
    }

    @Override // defpackage.vgb, defpackage.zv9, defpackage.m1f, defpackage.nh2
    public void onError(Throwable th) {
        d3b.requireNonNull(th, "onError called with null. Null values are generally not allowed in 2.x operators and sources.");
        if (!fra.a(this.f, null, th)) {
            exd.onError(th);
            return;
        }
        Object objError = j0b.error(th);
        for (a<T> aVar : e(objError)) {
            aVar.c(objError, this.m);
        }
    }

    @Override // defpackage.vgb
    public void onNext(T t) {
        d3b.requireNonNull(t, "onNext called with null. Null values are generally not allowed in 2.x operators and sources.");
        if (this.f.get() != null) {
            return;
        }
        Object next = j0b.next(t);
        c(next);
        for (a<T> aVar : this.b.get()) {
            aVar.c(next, this.m);
        }
    }

    @Override // defpackage.vgb, defpackage.zv9, defpackage.m1f, defpackage.nh2
    public void onSubscribe(p84 p84Var) {
        if (this.f.get() != null) {
            p84Var.dispose();
        }
    }

    @Override // io.reactivex.Observable
    public void subscribeActual(vgb<? super T> vgbVar) {
        a<T> aVar = new a<>(vgbVar, this);
        vgbVar.onSubscribe(aVar);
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
        if (th == az4.a) {
            vgbVar.onComplete();
        } else {
            vgbVar.onError(th);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Deprecated
    public T[] getValues(T[] tArr) {
        Object obj = this.a.get();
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

    public py0(T t) {
        this();
        this.a.lazySet(d3b.requireNonNull(t, "defaultValue is null"));
    }
}
