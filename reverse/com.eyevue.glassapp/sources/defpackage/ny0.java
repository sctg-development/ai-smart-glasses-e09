package defpackage;

import java.lang.reflect.Array;
import java.util.concurrent.atomic.AtomicReference;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantReadWriteLock;

/* JADX INFO: loaded from: classes5.dex */
public final class ny0<T> extends vfd<T> {
    public static final Object[] f = new Object[0];
    public static final a[] m = new a[0];
    public final AtomicReference<T> a;
    public final AtomicReference<a<T>[]> b;
    public final Lock c;
    public final Lock d;
    public long e;

    public static final class a<T> implements o84, b40.a<T> {
        public long C;
        public final wgb<? super T> a;
        public final ny0<T> b;
        public boolean c;
        public boolean d;
        public b40<T> e;
        public boolean f;
        public volatile boolean m;

        public a(wgb<? super T> wgbVar, ny0<T> ny0Var) {
            this.a = wgbVar;
            this.b = ny0Var;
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
                    ny0<T> ny0Var = this.b;
                    Lock lock = ny0Var.c;
                    lock.lock();
                    this.C = ny0Var.e;
                    T t = ny0Var.a.get();
                    lock.unlock();
                    this.d = t != null;
                    this.c = true;
                    if (t != null) {
                        test(t);
                        b();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        public void b() {
            b40<T> b40Var;
            while (!this.m) {
                synchronized (this) {
                    try {
                        b40Var = this.e;
                        if (b40Var == null) {
                            this.d = false;
                            return;
                        }
                        this.e = null;
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                b40Var.c(this);
            }
        }

        public void c(T t, long j) {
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
                            b40<T> b40Var = this.e;
                            if (b40Var == null) {
                                b40Var = new b40<>(4);
                                this.e = b40Var;
                            }
                            b40Var.b(t);
                            return;
                        }
                        this.c = true;
                        this.f = true;
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
            test(t);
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

        @Override // b40.a, defpackage.tqc
        public boolean test(T t) {
            if (this.m) {
                return false;
            }
            this.a.onNext(t);
            return false;
        }
    }

    public ny0() {
        ReentrantReadWriteLock reentrantReadWriteLock = new ReentrantReadWriteLock();
        this.c = reentrantReadWriteLock.readLock();
        this.d = reentrantReadWriteLock.writeLock();
        this.b = new AtomicReference<>(m);
        this.a = new AtomicReference<>();
    }

    @iya
    @zv1
    public static <T> ny0<T> create() {
        return new ny0<>();
    }

    @iya
    @zv1
    public static <T> ny0<T> createDefault(@iya T t) {
        return new ny0<>(t);
    }

    public void a(a<T> aVar) {
        a<T>[] aVarArr;
        a[] aVarArr2;
        do {
            aVarArr = this.b.get();
            int length = aVarArr.length;
            aVarArr2 = new a[length + 1];
            System.arraycopy(aVarArr, 0, aVarArr2, 0, length);
            aVarArr2[length] = aVar;
        } while (!fra.a(this.b, aVarArr, aVarArr2));
    }

    @Override // defpackage.vfd, defpackage.tu2
    public void accept(@iya T t) {
        if (t == null) {
            throw new NullPointerException("value == null");
        }
        c(t);
        for (a<T> aVar : this.b.get()) {
            aVar.c(t, this.e);
        }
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
                aVarArr2 = m;
            } else {
                a[] aVarArr3 = new a[length - 1];
                System.arraycopy(aVarArr, 0, aVarArr3, 0, i);
                System.arraycopy(aVarArr, i + 1, aVarArr3, i, (length - i) - 1);
                aVarArr2 = aVarArr3;
            }
        } while (!fra.a(this.b, aVarArr, aVarArr2));
    }

    public void c(@iya T t) {
        this.d.lock();
        this.e++;
        this.a.lazySet(t);
        this.d.unlock();
    }

    public int d() {
        return this.b.get().length;
    }

    @h1b
    public T getValue() {
        return this.a.get();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Deprecated
    public Object[] getValues() {
        Object[] objArr = f;
        Object[] values = getValues(objArr);
        return values == objArr ? new Object[0] : values;
    }

    @Override // defpackage.vfd
    public boolean hasObservers() {
        return this.b.get().length != 0;
    }

    public boolean hasValue() {
        return this.a.get() != null;
    }

    @Override // defpackage.c4b
    public void subscribeActual(wgb<? super T> wgbVar) {
        a<T> aVar = new a<>(wgbVar, this);
        wgbVar.onSubscribe(aVar);
        a(aVar);
        if (aVar.m) {
            b(aVar);
        } else {
            aVar.a();
        }
    }

    @Deprecated
    public T[] getValues(T[] tArr) {
        T t = this.a.get();
        if (t == null) {
            if (tArr.length != 0) {
                tArr[0] = null;
            }
            return tArr;
        }
        if (tArr.length != 0) {
            tArr[0] = t;
            if (tArr.length == 1) {
                return tArr;
            }
            tArr[1] = null;
            return tArr;
        }
        T[] tArr2 = (T[]) ((Object[]) Array.newInstance(tArr.getClass().getComponentType(), 1));
        tArr2[0] = t;
        return tArr2;
    }

    public ny0(@iya T t) {
        this();
        if (t != null) {
            this.a.lazySet(t);
            return;
        }
        throw new NullPointerException("defaultValue == null");
    }
}
