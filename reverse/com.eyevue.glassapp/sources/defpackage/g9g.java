package defpackage;

import defpackage.h9g;
import java.lang.Comparable;
import java.util.Arrays;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;

/* JADX INFO: loaded from: classes7.dex */
@p9f({"SMAP\nThreadSafeHeap.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ThreadSafeHeap.kt\nkotlinx/coroutines/internal/ThreadSafeHeap\n+ 2 Synchronized.common.kt\nkotlinx/coroutines/internal/Synchronized_commonKt\n+ 3 Synchronized.kt\nkotlinx/coroutines/internal/SynchronizedKt\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,159:1\n27#2:160\n27#2:162\n27#2:164\n27#2:166\n27#2:168\n27#2:170\n27#2:172\n16#3:161\n16#3:163\n16#3:165\n16#3:167\n16#3:169\n16#3:171\n16#3:173\n1#4:174\n*S KotlinDebug\n*F\n+ 1 ThreadSafeHeap.kt\nkotlinx/coroutines/internal/ThreadSafeHeap\n*L\n33#1:160\n41#1:162\n43#1:164\n51#1:166\n60#1:168\n63#1:170\n72#1:172\n33#1:161\n41#1:163\n43#1:165\n51#1:167\n60#1:169\n63#1:171\n72#1:173\n*E\n"})
@sx7
public class g9g<T extends h9g & Comparable<? super T>> {
    public static final /* synthetic */ AtomicIntegerFieldUpdater b = AtomicIntegerFieldUpdater.newUpdater(g9g.class, "_size$volatile");
    private volatile /* synthetic */ int _size$volatile;

    @k1b
    public T[] a;

    private final /* synthetic */ int get_size$volatile() {
        return this._size$volatile;
    }

    private final T[] realloc() {
        T[] tArr = this.a;
        if (tArr == null) {
            T[] tArr2 = (T[]) new h9g[4];
            this.a = tArr2;
            return tArr2;
        }
        if (getSize() < tArr.length) {
            return tArr;
        }
        Object[] objArrCopyOf = Arrays.copyOf(tArr, getSize() * 2);
        t08.checkNotNullExpressionValue(objArrCopyOf, "copyOf(...)");
        T[] tArr3 = (T[]) ((h9g[]) objArrCopyOf);
        this.a = tArr3;
        return tArr3;
    }

    private final void setSize(int i) {
        b.set(this, i);
    }

    private final /* synthetic */ void set_size$volatile(int i) {
        this._size$volatile = i;
    }

    /* JADX WARN: Code duplicated, block: B:10:0x002b  */
    private final void siftDownFrom(int i) {
        while (true) {
            int i2 = i * 2;
            int i3 = i2 + 1;
            if (i3 >= getSize()) {
                return;
            }
            T[] tArr = this.a;
            t08.checkNotNull(tArr);
            int i4 = i2 + 2;
            if (i4 < getSize()) {
                T t = tArr[i4];
                t08.checkNotNull(t);
                T t2 = tArr[i3];
                t08.checkNotNull(t2);
                if (((Comparable) t).compareTo(t2) >= 0) {
                    i4 = i3;
                }
            } else {
                i4 = i3;
            }
            T t3 = tArr[i];
            t08.checkNotNull(t3);
            T t4 = tArr[i4];
            t08.checkNotNull(t4);
            if (((Comparable) t3).compareTo(t4) <= 0) {
                return;
            }
            swap(i, i4);
            i = i4;
        }
    }

    private final void siftUpFrom(int i) {
        while (i > 0) {
            T[] tArr = this.a;
            t08.checkNotNull(tArr);
            int i2 = (i - 1) / 2;
            T t = tArr[i2];
            t08.checkNotNull(t);
            T t2 = tArr[i];
            t08.checkNotNull(t2);
            if (((Comparable) t).compareTo(t2) <= 0) {
                return;
            }
            swap(i, i2);
            i = i2;
        }
    }

    private final void swap(int i, int i2) {
        T[] tArr = this.a;
        t08.checkNotNull(tArr);
        T t = tArr[i2];
        t08.checkNotNull(t);
        T t2 = tArr[i];
        t08.checkNotNull(t2);
        tArr[i] = t;
        tArr[i2] = t2;
        t.setIndex(i);
        t2.setIndex(i2);
    }

    @o1d
    public final void addImpl(@dza T t) {
        t.setHeap(this);
        h9g[] h9gVarArrRealloc = realloc();
        int size = getSize();
        setSize(size + 1);
        h9gVarArrRealloc[size] = t;
        t.setIndex(size);
        siftUpFrom(size);
    }

    public final void addLast(@dza T t) {
        synchronized (this) {
            addImpl(t);
            u1h u1hVar = u1h.a;
        }
    }

    public final boolean addLastIf(@dza T t, @dza gm6<? super T, Boolean> gm6Var) {
        boolean z;
        synchronized (this) {
            try {
                if (gm6Var.invoke(firstImpl()).booleanValue()) {
                    addImpl(t);
                    z = true;
                } else {
                    z = false;
                }
                wp7.finallyStart(1);
            } catch (Throwable th) {
                wp7.finallyStart(1);
                wp7.finallyEnd(1);
                throw th;
            }
        }
        wp7.finallyEnd(1);
        return z;
    }

    @k1b
    public final T find(@dza gm6<? super T, Boolean> gm6Var) {
        T t;
        synchronized (this) {
            try {
                int size = getSize();
                int i = 0;
                while (true) {
                    t = null;
                    if (i >= size) {
                        break;
                    }
                    T[] tArr = this.a;
                    if (tArr != null) {
                        t = (Object) tArr[i];
                    }
                    t08.checkNotNull(t);
                    if (gm6Var.invoke(t).booleanValue()) {
                        break;
                    }
                    i++;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return t;
    }

    @k1b
    @o1d
    public final T firstImpl() {
        T[] tArr = this.a;
        if (tArr != null) {
            return tArr[0];
        }
        return null;
    }

    public final int getSize() {
        return b.get(this);
    }

    public final boolean isEmpty() {
        return getSize() == 0;
    }

    @k1b
    public final T peek() {
        T t;
        synchronized (this) {
            t = (T) firstImpl();
        }
        return t;
    }

    public final boolean remove(@dza T t) {
        boolean z;
        synchronized (this) {
            if (t.getHeap() == null) {
                z = false;
            } else {
                removeAtImpl(t.getIndex());
                z = true;
            }
        }
        return z;
    }

    /* JADX WARN: Code duplicated, block: B:9:0x003a  */
    @dza
    @o1d
    public final T removeAtImpl(int i) {
        T[] tArr = this.a;
        t08.checkNotNull(tArr);
        setSize(getSize() - 1);
        if (i < getSize()) {
            swap(i, getSize());
            int i2 = (i - 1) / 2;
            if (i > 0) {
                T t = tArr[i];
                t08.checkNotNull(t);
                T t2 = tArr[i2];
                t08.checkNotNull(t2);
                if (((Comparable) t).compareTo(t2) < 0) {
                    swap(i, i2);
                    siftUpFrom(i2);
                } else {
                    siftDownFrom(i);
                }
            } else {
                siftDownFrom(i);
            }
        }
        T t3 = tArr[getSize()];
        t08.checkNotNull(t3);
        t3.setHeap(null);
        t3.setIndex(-1);
        tArr[getSize()] = null;
        return t3;
    }

    @k1b
    public final T removeFirstIf(@dza gm6<? super T, Boolean> gm6Var) {
        synchronized (this) {
            int i = 1;
            try {
                h9g h9gVarFirstImpl = firstImpl();
                T t = null;
                if (h9gVarFirstImpl == null) {
                    wp7.finallyStart(2);
                    return null;
                }
                if (gm6Var.invoke(h9gVarFirstImpl).booleanValue()) {
                    t = (T) removeAtImpl(0);
                }
                wp7.finallyStart(i);
                return t;
            } finally {
                wp7.finallyStart(i);
                wp7.finallyEnd(i);
            }
        }
    }

    @k1b
    public final T removeFirstOrNull() {
        T t;
        synchronized (this) {
            t = getSize() > 0 ? (T) removeAtImpl(0) : null;
        }
        return t;
    }
}
