package defpackage;

import java.lang.ref.Reference;
import java.lang.ref.ReferenceQueue;
import java.lang.ref.WeakReference;
import java.math.RoundingMode;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.concurrent.ConcurrentMap;
import java.util.concurrent.Semaphore;
import java.util.concurrent.atomic.AtomicReferenceArray;
import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReadWriteLock;
import java.util.concurrent.locks.ReentrantLock;
import java.util.concurrent.locks.ReentrantReadWriteLock;

/* JADX INFO: loaded from: classes5.dex */
@kp4
@g17
@i48
public abstract class nmf<L> {
    public static final int a = 1024;
    public static final int b = -1;

    public static class b<L> extends f<L> {
        public final Object[] d;

        @Override // defpackage.nmf
        public L getAt(int i) {
            return (L) this.d[i];
        }

        @Override // defpackage.nmf
        public int size() {
            return this.d.length;
        }

        private b(int stripes, qqf<L> supplier) {
            super(stripes);
            int i = 0;
            bqc.checkArgument(stripes <= 1073741824, "Stripes must be <= 2^30)");
            this.d = new Object[this.c + 1];
            while (true) {
                Object[] objArr = this.d;
                if (i >= objArr.length) {
                    return;
                }
                objArr[i] = supplier.get();
                i++;
            }
        }
    }

    @nkh
    public static class c<L> extends f<L> {
        public final ConcurrentMap<Integer, L> d;
        public final qqf<L> e;
        public final int f;

        public c(int stripes, qqf<L> supplier) {
            super(stripes);
            int i = this.c;
            this.f = i == -1 ? Integer.MAX_VALUE : i + 1;
            this.e = supplier;
            this.d = new yf9().weakValues().makeMap();
        }

        @Override // defpackage.nmf
        public L getAt(int i) {
            if (this.f != Integer.MAX_VALUE) {
                bqc.checkElementIndex(i, size());
            }
            L l = this.d.get(Integer.valueOf(i));
            if (l != null) {
                return l;
            }
            L l2 = this.e.get();
            return (L) tia.firstNonNull(this.d.putIfAbsent(Integer.valueOf(i), l2), l2);
        }

        @Override // defpackage.nmf
        public int size() {
            return this.f;
        }
    }

    public static class d extends ReentrantLock {
        public long a;
        public long b;
        public long c;

        public d() {
            super(false);
        }
    }

    public static class e extends Semaphore {
        public long a;
        public long b;
        public long c;

        public e(int permits) {
            super(permits, false);
        }
    }

    public static abstract class f<L> extends nmf<L> {
        public final int c;

        public f(int stripes) {
            super();
            bqc.checkArgument(stripes > 0, "Stripes must be positive");
            this.c = stripes > 1073741824 ? -1 : nmf.ceilToPowerOfTwo(stripes) - 1;
        }

        @Override // defpackage.nmf
        public final int g(Object key) {
            return nmf.smear(key.hashCode()) & this.c;
        }

        @Override // defpackage.nmf
        public final L get(Object key) {
            return getAt(g(key));
        }
    }

    @nkh
    public static class g<L> extends f<L> {
        public final AtomicReferenceArray<a<? extends L>> d;
        public final qqf<L> e;
        public final int f;
        public final ReferenceQueue<L> g;

        public static final class a<L> extends WeakReference<L> {
            public final int a;

            public a(L referent, int index, ReferenceQueue<L> queue) {
                super(referent, queue);
                this.a = index;
            }
        }

        public g(int stripes, qqf<L> supplier) {
            super(stripes);
            this.g = new ReferenceQueue<>();
            int i = this.c;
            int i2 = i == -1 ? Integer.MAX_VALUE : i + 1;
            this.f = i2;
            this.d = new AtomicReferenceArray<>(i2);
            this.e = supplier;
        }

        private void drainQueue() {
            while (true) {
                Reference<? extends L> referencePoll = this.g.poll();
                if (referencePoll == null) {
                    return;
                }
                a aVar = (a) referencePoll;
                omf.a(this.d, aVar.a, aVar, null);
            }
        }

        @Override // defpackage.nmf
        public L getAt(int index) {
            if (this.f != Integer.MAX_VALUE) {
                bqc.checkElementIndex(index, size());
            }
            a<? extends L> aVar = this.d.get(index);
            L l = aVar == null ? null : aVar.get();
            if (l != null) {
                return l;
            }
            L l2 = this.e.get();
            a aVar2 = new a(l2, index, this.g);
            while (!omf.a(this.d, index, aVar, aVar2)) {
                aVar = this.d.get(index);
                L l3 = aVar == null ? null : aVar.get();
                if (l3 != null) {
                    return l3;
                }
            }
            drainQueue();
            return l2;
        }

        @Override // defpackage.nmf
        public int size() {
            return this.f;
        }
    }

    public static final class h extends rf6 {
        public final Condition a;
        public final j b;

        public h(Condition delegate, j strongReference) {
            this.a = delegate;
            this.b = strongReference;
        }

        @Override // defpackage.rf6
        public Condition a() {
            return this.a;
        }
    }

    public static final class i extends rg6 {
        public final Lock a;
        public final j b;

        public i(Lock delegate, j strongReference) {
            this.a = delegate;
            this.b = strongReference;
        }

        @Override // defpackage.rg6
        public Lock a() {
            return this.a;
        }

        @Override // defpackage.rg6, java.util.concurrent.locks.Lock
        public Condition newCondition() {
            return new h(this.a.newCondition(), this.b);
        }
    }

    public static final class j implements ReadWriteLock {
        public final ReadWriteLock a = new ReentrantReadWriteLock();

        @Override // java.util.concurrent.locks.ReadWriteLock
        public Lock readLock() {
            return new i(this.a.readLock(), this);
        }

        @Override // java.util.concurrent.locks.ReadWriteLock
        public Lock writeLock() {
            return new i(this.a.writeLock(), this);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static int ceilToPowerOfTwo(int x) {
        return 1 << cu7.log2(x, RoundingMode.CEILING);
    }

    public static <L> nmf<L> f(int stripes, qqf<L> supplier) {
        return new b(stripes, supplier);
    }

    public static <L> nmf<L> h(int stripes, qqf<L> supplier) {
        return stripes < 1024 ? new g(stripes, supplier) : new c(stripes, supplier);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Lock lambda$lazyWeakLock$0() {
        return new ReentrantLock(false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Semaphore lambda$lazyWeakSemaphore$2(int i2) {
        return new Semaphore(i2, false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Semaphore lambda$semaphore$1(int i2) {
        return new e(i2);
    }

    public static nmf<Lock> lazyWeakLock(int stripes) {
        return h(stripes, new qqf() { // from class: lmf
            @Override // defpackage.qqf
            public final Object get() {
                return nmf.lambda$lazyWeakLock$0();
            }
        });
    }

    public static nmf<ReadWriteLock> lazyWeakReadWriteLock(int stripes) {
        return h(stripes, new qqf() { // from class: hmf
            @Override // defpackage.qqf
            public final Object get() {
                return new nmf.j();
            }
        });
    }

    public static nmf<Semaphore> lazyWeakSemaphore(int stripes, final int permits) {
        return h(stripes, new qqf() { // from class: kmf
            @Override // defpackage.qqf
            public final Object get() {
                return nmf.lambda$lazyWeakSemaphore$2(permits);
            }
        });
    }

    public static nmf<Lock> lock(int stripes) {
        return f(stripes, new qqf() { // from class: imf
            @Override // defpackage.qqf
            public final Object get() {
                return new nmf.d();
            }
        });
    }

    public static nmf<ReadWriteLock> readWriteLock(int stripes) {
        return f(stripes, new qqf() { // from class: mmf
            @Override // defpackage.qqf
            public final Object get() {
                return new ReentrantReadWriteLock();
            }
        });
    }

    public static nmf<Semaphore> semaphore(int stripes, final int permits) {
        return f(stripes, new qqf() { // from class: jmf
            @Override // defpackage.qqf
            public final Object get() {
                return nmf.lambda$semaphore$1(permits);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static int smear(int hashCode) {
        int i2 = hashCode ^ ((hashCode >>> 20) ^ (hashCode >>> 12));
        return (i2 >>> 4) ^ ((i2 >>> 7) ^ i2);
    }

    public Iterable<L> bulkGet(Iterable<? extends Object> keys) {
        ArrayList arrayListNewArrayList = dy8.newArrayList(keys);
        if (arrayListNewArrayList.isEmpty()) {
            return qk7.of();
        }
        int[] iArr = new int[arrayListNewArrayList.size()];
        for (int i2 = 0; i2 < arrayListNewArrayList.size(); i2++) {
            iArr[i2] = g(arrayListNewArrayList.get(i2));
        }
        Arrays.sort(iArr);
        int i3 = iArr[0];
        arrayListNewArrayList.set(0, getAt(i3));
        for (int i4 = 1; i4 < arrayListNewArrayList.size(); i4++) {
            int i5 = iArr[i4];
            if (i5 == i3) {
                arrayListNewArrayList.set(i4, arrayListNewArrayList.get(i4 - 1));
            } else {
                arrayListNewArrayList.set(i4, getAt(i5));
                i3 = i5;
            }
        }
        return Collections.unmodifiableList(arrayListNewArrayList);
    }

    public abstract int g(Object key);

    public abstract L get(Object key);

    public abstract L getAt(int index);

    public abstract int size();

    private nmf() {
    }
}
