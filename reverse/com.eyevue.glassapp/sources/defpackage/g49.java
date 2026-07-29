package defpackage;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceArray;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* JADX INFO: loaded from: classes7.dex */
@p9f({"SMAP\nLockFreeTaskQueue.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LockFreeTaskQueue.kt\nkotlinx/coroutines/internal/LockFreeTaskQueueCore\n+ 2 LockFreeTaskQueue.kt\nkotlinx/coroutines/internal/LockFreeTaskQueueCore$Companion\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,304:1\n295#2,3:305\n295#2,3:308\n295#2,3:311\n295#2,3:314\n295#2,3:317\n295#2,3:321\n295#2,3:324\n1#3:320\n*S KotlinDebug\n*F\n+ 1 LockFreeTaskQueue.kt\nkotlinx/coroutines/internal/LockFreeTaskQueueCore\n*L\n87#1:305,3\n88#1:308,3\n103#1:311,3\n163#1:314,3\n196#1:317,3\n227#1:321,3\n243#1:324,3\n*E\n"})
public final class g49<E> {
    public static final int h = 8;
    public static final int i = 30;
    public static final int j = 1073741823;
    public static final int k = 0;
    public static final long l = 1073741823;
    public static final int m = 30;
    public static final long n = 1152921503533105152L;
    public static final int o = 60;
    public static final long p = 1152921504606846976L;
    public static final int q = 61;
    public static final long r = 2305843009213693952L;
    public static final int s = 1024;
    public static final int u = 0;
    public static final int v = 1;
    public static final int w = 2;
    private volatile /* synthetic */ Object _next$volatile;
    private volatile /* synthetic */ long _state$volatile;
    public final int a;
    public final boolean b;
    public final int c;
    public final /* synthetic */ AtomicReferenceArray d;

    @dza
    public static final a e = new a(null);
    public static final /* synthetic */ AtomicReferenceFieldUpdater f = AtomicReferenceFieldUpdater.newUpdater(g49.class, Object.class, "_next$volatile");
    public static final /* synthetic */ AtomicLongFieldUpdater g = AtomicLongFieldUpdater.newUpdater(g49.class, "_state$volatile");

    @dza
    @cb8
    public static final usf t = new usf("REMOVE_FROZEN");

    public static final class a {
        public /* synthetic */ a(oo3 oo3Var) {
            this();
        }

        public final int addFailReason(long j) {
            return (j & g49.r) != 0 ? 2 : 1;
        }

        public final long updateHead(long j, int i) {
            return wo(j, g49.l) | ((long) i);
        }

        public final long updateTail(long j, int i) {
            return wo(j, g49.n) | (((long) i) << 30);
        }

        public final <T> T withState(long j, @dza wm6<? super Integer, ? super Integer, ? extends T> wm6Var) {
            return wm6Var.invoke(Integer.valueOf((int) (g49.l & j)), Integer.valueOf((int) ((j & g49.n) >> 30)));
        }

        public final long wo(long j, long j2) {
            return j & (~j2);
        }

        private a() {
        }
    }

    public static final class b {

        @cb8
        public final int a;

        public b(int i) {
            this.a = i;
        }
    }

    public g49(int i2, boolean z) {
        this.a = i2;
        this.b = z;
        int i3 = i2 - 1;
        this.c = i3;
        this.d = new AtomicReferenceArray(i2);
        if (i3 > 1073741823) {
            throw new IllegalStateException("Check failed.");
        }
        if ((i2 & i3) != 0) {
            throw new IllegalStateException("Check failed.");
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final g49<E> allocateNextCopy(long j2) {
        g49<E> g49Var = new g49<>(this.a * 2, this.b);
        int i2 = (int) (l & j2);
        int i3 = (int) ((n & j2) >> 30);
        while (true) {
            int i4 = this.c;
            if ((i2 & i4) == (i4 & i3)) {
                g.set(g49Var, e.wo(j2, p));
                return g49Var;
            }
            Object bVar = getArray().get(this.c & i2);
            if (bVar == null) {
                bVar = new b(i2);
            }
            g49Var.getArray().set(g49Var.c & i2, bVar);
            i2++;
        }
    }

    private final g49<E> allocateOrGetNextCopy(long j2) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f;
        while (true) {
            g49<E> g49Var = (g49) atomicReferenceFieldUpdater.get(this);
            if (g49Var != null) {
                return g49Var;
            }
            j4.a(f, this, null, allocateNextCopy(j2));
        }
    }

    private final g49<E> fillPlaceholder(int i2, E e2) {
        Object obj = getArray().get(this.c & i2);
        if (!(obj instanceof b) || ((b) obj).a != i2) {
            return null;
        }
        getArray().set(i2 & this.c, e2);
        return this;
    }

    private final /* synthetic */ AtomicReferenceArray getArray() {
        return this.d;
    }

    private final /* synthetic */ Object get_next$volatile() {
        return this._next$volatile;
    }

    private final /* synthetic */ long get_state$volatile() {
        return this._state$volatile;
    }

    private final /* synthetic */ void loop$atomicfu(Object obj, AtomicLongFieldUpdater atomicLongFieldUpdater, gm6<? super Long, u1h> gm6Var) {
        while (true) {
            gm6Var.invoke(Long.valueOf(atomicLongFieldUpdater.get(obj)));
        }
    }

    private final long markFrozen() {
        long j2;
        long j3;
        AtomicLongFieldUpdater atomicLongFieldUpdater = g;
        do {
            j2 = atomicLongFieldUpdater.get(this);
            if ((j2 & p) != 0) {
                return j2;
            }
            j3 = j2 | p;
        } while (!atomicLongFieldUpdater.compareAndSet(this, j2, j3));
        return j3;
    }

    private final g49<E> removeSlowPath(int i2, int i3) {
        long j2;
        int i4;
        AtomicLongFieldUpdater atomicLongFieldUpdater = g;
        do {
            j2 = atomicLongFieldUpdater.get(this);
            i4 = (int) (l & j2);
            if ((p & j2) != 0) {
                return next();
            }
        } while (!g.compareAndSet(this, j2, e.updateHead(j2, i3)));
        getArray().set(this.c & i4, null);
        return null;
    }

    private final /* synthetic */ void set_next$volatile(Object obj) {
        this._next$volatile = obj;
    }

    private final /* synthetic */ void set_state$volatile(long j2) {
        this._state$volatile = j2;
    }

    private final /* synthetic */ void update$atomicfu(Object obj, AtomicLongFieldUpdater atomicLongFieldUpdater, gm6<? super Long, Long> gm6Var) {
        long j2;
        do {
            j2 = atomicLongFieldUpdater.get(obj);
        } while (!atomicLongFieldUpdater.compareAndSet(obj, j2, gm6Var.invoke(Long.valueOf(j2)).longValue()));
    }

    private final /* synthetic */ long updateAndGet$atomicfu(Object obj, AtomicLongFieldUpdater atomicLongFieldUpdater, gm6<? super Long, Long> gm6Var) {
        long j2;
        Long lInvoke;
        do {
            j2 = atomicLongFieldUpdater.get(obj);
            lInvoke = gm6Var.invoke(Long.valueOf(j2));
        } while (!atomicLongFieldUpdater.compareAndSet(obj, j2, lInvoke.longValue()));
        return lInvoke.longValue();
    }

    public final int addLast(@dza E e2) {
        AtomicLongFieldUpdater atomicLongFieldUpdater = g;
        while (true) {
            long j2 = atomicLongFieldUpdater.get(this);
            if ((3458764513820540928L & j2) != 0) {
                return e.addFailReason(j2);
            }
            int i2 = (int) (l & j2);
            int i3 = (int) ((n & j2) >> 30);
            int i4 = this.c;
            if (((i3 + 2) & i4) == (i2 & i4)) {
                return 1;
            }
            if (!this.b && getArray().get(i3 & i4) != null) {
                int i5 = this.a;
                if (i5 < 1024 || ((i3 - i2) & 1073741823) > (i5 >> 1)) {
                    return 1;
                }
            } else if (g.compareAndSet(this, j2, e.updateTail(j2, (i3 + 1) & 1073741823))) {
                getArray().set(i3 & i4, e2);
                g49<E> g49VarFillPlaceholder = this;
                while ((g.get(g49VarFillPlaceholder) & p) != 0 && (g49VarFillPlaceholder = g49VarFillPlaceholder.next().fillPlaceholder(i3, e2)) != null) {
                }
                return 0;
            }
        }
    }

    public final boolean close() {
        long j2;
        AtomicLongFieldUpdater atomicLongFieldUpdater = g;
        do {
            j2 = atomicLongFieldUpdater.get(this);
            if ((j2 & r) != 0) {
                return true;
            }
            if ((p & j2) != 0) {
                return false;
            }
        } while (!atomicLongFieldUpdater.compareAndSet(this, j2, j2 | r));
        return true;
    }

    public final int getSize() {
        long j2 = g.get(this);
        return (((int) ((j2 & n) >> 30)) - ((int) (l & j2))) & 1073741823;
    }

    public final boolean isClosed() {
        return (g.get(this) & r) != 0;
    }

    public final boolean isEmpty() {
        long j2 = g.get(this);
        return ((int) (l & j2)) == ((int) ((j2 & n) >> 30));
    }

    @dza
    public final <R> List<R> map(@dza gm6<? super E, ? extends R> gm6Var) {
        ArrayList arrayList = new ArrayList(this.a);
        long j2 = g.get(this);
        int i2 = (int) (l & j2);
        int i3 = (int) ((j2 & n) >> 30);
        while (true) {
            int i4 = this.c;
            if ((i2 & i4) == (i4 & i3)) {
                return arrayList;
            }
            a05 a05Var = (Object) getArray().get(this.c & i2);
            if (a05Var != null && !(a05Var instanceof b)) {
                arrayList.add(gm6Var.invoke(a05Var));
            }
            i2++;
        }
    }

    @dza
    public final g49<E> next() {
        return allocateOrGetNextCopy(markFrozen());
    }

    @k1b
    public final Object removeFirstOrNull() {
        AtomicLongFieldUpdater atomicLongFieldUpdater = g;
        while (true) {
            long j2 = atomicLongFieldUpdater.get(this);
            if ((p & j2) != 0) {
                return t;
            }
            int i2 = (int) (l & j2);
            int i3 = (int) ((n & j2) >> 30);
            int i4 = this.c;
            if ((i3 & i4) == (i4 & i2)) {
                return null;
            }
            Object obj = getArray().get(this.c & i2);
            if (obj == null) {
                if (this.b) {
                    return null;
                }
            } else {
                if (obj instanceof b) {
                    return null;
                }
                int i5 = (i2 + 1) & 1073741823;
                if (g.compareAndSet(this, j2, e.updateHead(j2, i5))) {
                    getArray().set(this.c & i2, null);
                    return obj;
                }
                if (this.b) {
                    g49<E> g49VarRemoveSlowPath = this;
                    do {
                        g49VarRemoveSlowPath = g49VarRemoveSlowPath.removeSlowPath(i2, i5);
                    } while (g49VarRemoveSlowPath != null);
                    return obj;
                }
            }
        }
    }

    private final /* synthetic */ void loop$atomicfu(Object obj, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater, gm6<Object, u1h> gm6Var) {
        while (true) {
            gm6Var.invoke(atomicReferenceFieldUpdater.get(obj));
        }
    }
}
