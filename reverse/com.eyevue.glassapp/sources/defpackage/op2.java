package defpackage;

import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes5.dex */
@g17
@i48
@np4
public final class op2<E> extends g3<E> implements Serializable {
    private static final long serialVersionUID = 1;
    public final transient ConcurrentMap<E, AtomicInteger> c;

    public class a extends lh6<E> {
        public final /* synthetic */ Set a;
        public final /* synthetic */ op2 b;

        public a(final op2 this$0, final Set val$delegate) {
            this.a = val$delegate;
            this.b = this$0;
        }

        @Override // defpackage.pf6, java.util.Collection, java.util.Set
        public boolean contains(@tv1 Object object) {
            return object != null && p82.d(this.a, object);
        }

        @Override // defpackage.pf6, java.util.Collection, java.util.Set
        public boolean containsAll(Collection<?> collection) {
            return e(collection);
        }

        @Override // defpackage.lh6, defpackage.pf6, defpackage.ch6
        public Set<E> m() {
            return this.a;
        }

        @Override // defpackage.pf6, java.util.Collection
        public boolean remove(@tv1 Object object) {
            return object != null && p82.e(this.a, object);
        }

        @Override // defpackage.pf6, java.util.Collection, java.util.Set
        public boolean removeAll(Collection<?> c) {
            return h(c);
        }
    }

    public class b extends d2<nna.a<E>> {
        public final Iterator<Map.Entry<E, AtomicInteger>> c;

        public b() {
            this.c = op2.this.c.entrySet().iterator();
        }

        @Override // defpackage.d2
        @tv1
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public nna.a<E> computeNext() {
            while (this.c.hasNext()) {
                Map.Entry<E, AtomicInteger> next = this.c.next();
                int i = next.getValue().get();
                if (i != 0) {
                    return ona.immutableEntry(next.getKey(), i);
                }
            }
            return a();
        }
    }

    public class c extends hg6<nna.a<E>> {

        @tv1
        public nna.a<E> a;
        public final /* synthetic */ Iterator b;
        public final /* synthetic */ op2 c;

        public c(final op2 this$0, final Iterator val$readOnlyIterator) {
            this.b = val$readOnlyIterator;
            this.c = this$0;
        }

        @Override // defpackage.hg6, defpackage.ch6
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Iterator<nna.a<E>> m() {
            return this.b;
        }

        @Override // defpackage.hg6, java.util.Iterator
        public void remove() {
            bqc.checkState(this.a != null, "no calls to next() since the last call to remove()");
            this.c.setCount(this.a.getElement(), 0);
            this.a = null;
        }

        @Override // defpackage.hg6, java.util.Iterator
        public nna.a<E> next() {
            nna.a<E> aVar = (nna.a) super.next();
            this.a = aVar;
            return aVar;
        }
    }

    public class d extends g3<E>.b {
        private d() {
            super();
        }

        private List<nna.a<E>> snapshot() {
            ArrayList arrayListNewArrayListWithExpectedSize = dy8.newArrayListWithExpectedSize(size());
            f48.addAll(arrayListNewArrayListWithExpectedSize, iterator());
            return arrayListNewArrayListWithExpectedSize;
        }

        @Override // g3.b, ona.i
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public op2<E> a() {
            return op2.this;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public Object[] toArray() {
            return snapshot().toArray();
        }

        public /* synthetic */ d(op2 op2Var, a aVar) {
            this();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public <T> T[] toArray(T[] tArr) {
            return (T[]) snapshot().toArray(tArr);
        }
    }

    public static class e {
        public static final die.b<? super op2<?>> a = die.a(op2.class, "countMap");

        private e() {
        }
    }

    @nkh
    public op2(ConcurrentMap<E, AtomicInteger> countMap) {
        bqc.checkArgument(countMap.isEmpty(), "the backing map (%s) must be empty", countMap);
        this.c = countMap;
    }

    public static <E> op2<E> create() {
        return new op2<>(new ConcurrentHashMap());
    }

    @i48
    private void readObject(ObjectInputStream stream) throws ClassNotFoundException, IOException {
        stream.defaultReadObject();
        Object object = stream.readObject();
        Objects.requireNonNull(object);
        e.a.b(this, (ConcurrentMap) object);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private List<E> snapshot() {
        ArrayList arrayListNewArrayListWithExpectedSize = dy8.newArrayListWithExpectedSize(size());
        for (nna.a aVar : entrySet()) {
            Object element = aVar.getElement();
            for (int count = aVar.getCount(); count > 0; count--) {
                arrayListNewArrayListWithExpectedSize.add(element);
            }
        }
        return arrayListNewArrayListWithExpectedSize;
    }

    private void writeObject(ObjectOutputStream stream) throws IOException {
        stream.defaultWriteObject();
        stream.writeObject(this.c);
    }

    @Override // defpackage.g3
    public Set<E> a() {
        return new a(this, this.c.keySet());
    }

    @Override // defpackage.g3, defpackage.nna
    @vn1
    public int add(E element, int occurrences) {
        AtomicInteger atomicIntegerPutIfAbsent;
        int i;
        AtomicInteger atomicInteger;
        bqc.checkNotNull(element);
        if (occurrences == 0) {
            return count(element);
        }
        a82.d(occurrences, "occurrences");
        do {
            atomicIntegerPutIfAbsent = (AtomicInteger) lg9.y(this.c, element);
            if (atomicIntegerPutIfAbsent == null && (atomicIntegerPutIfAbsent = this.c.putIfAbsent(element, new AtomicInteger(occurrences))) == null) {
                return 0;
            }
            do {
                i = atomicIntegerPutIfAbsent.get();
                if (i == 0) {
                    atomicInteger = new AtomicInteger(occurrences);
                    if (this.c.putIfAbsent(element, atomicInteger) == null) {
                        break;
                    }
                } else {
                    try {
                    } catch (ArithmeticException unused) {
                        throw new IllegalArgumentException("Overflow adding " + occurrences + " occurrences to a count of " + i);
                    }
                }
            } while (!atomicIntegerPutIfAbsent.compareAndSet(i, cu7.checkedAdd(i, occurrences)));
            return i;
        } while (!this.c.replace(element, atomicIntegerPutIfAbsent, atomicInteger));
        return 0;
    }

    @Override // defpackage.g3
    public int b() {
        return this.c.size();
    }

    @Override // defpackage.g3
    public Iterator<E> c() {
        throw new AssertionError("should never be called");
    }

    @Override // defpackage.g3, java.util.AbstractCollection, java.util.Collection
    public void clear() {
        this.c.clear();
    }

    @Override // defpackage.g3, java.util.AbstractCollection, java.util.Collection, defpackage.nna
    public /* bridge */ /* synthetic */ boolean contains(@tv1 Object element) {
        return super.contains(element);
    }

    @Override // defpackage.nna
    public int count(@tv1 Object element) {
        AtomicInteger atomicInteger = (AtomicInteger) lg9.y(this.c, element);
        if (atomicInteger == null) {
            return 0;
        }
        return atomicInteger.get();
    }

    @Override // defpackage.g3
    @Deprecated
    public Set<nna.a<E>> createEntrySet() {
        return new d(this, null);
    }

    @Override // defpackage.g3
    public Iterator<nna.a<E>> d() {
        return new c(this, new b());
    }

    @Override // defpackage.g3, defpackage.nna
    public /* bridge */ /* synthetic */ Set elementSet() {
        return super.elementSet();
    }

    @Override // defpackage.g3, defpackage.nna
    public /* bridge */ /* synthetic */ Set entrySet() {
        return super.entrySet();
    }

    @Override // defpackage.g3, java.util.AbstractCollection, java.util.Collection
    public boolean isEmpty() {
        return this.c.isEmpty();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, defpackage.nna, defpackage.w8f
    public Iterator<E> iterator() {
        return ona.f(this);
    }

    @Override // defpackage.g3, defpackage.nna
    @vn1
    public int remove(@tv1 Object element, int occurrences) {
        int i;
        int iMax;
        if (occurrences == 0) {
            return count(element);
        }
        a82.d(occurrences, "occurrences");
        AtomicInteger atomicInteger = (AtomicInteger) lg9.y(this.c, element);
        if (atomicInteger == null) {
            return 0;
        }
        do {
            i = atomicInteger.get();
            if (i == 0) {
                return 0;
            }
            iMax = Math.max(0, i - occurrences);
        } while (!atomicInteger.compareAndSet(i, iMax));
        if (iMax == 0) {
            this.c.remove(element, atomicInteger);
        }
        return i;
    }

    @vn1
    public boolean removeExactly(@tv1 Object element, int occurrences) {
        int i;
        int i2;
        if (occurrences == 0) {
            return true;
        }
        a82.d(occurrences, "occurrences");
        AtomicInteger atomicInteger = (AtomicInteger) lg9.y(this.c, element);
        if (atomicInteger == null) {
            return false;
        }
        do {
            i = atomicInteger.get();
            if (i < occurrences) {
                return false;
            }
            i2 = i - occurrences;
        } while (!atomicInteger.compareAndSet(i, i2));
        if (i2 == 0) {
            this.c.remove(element, atomicInteger);
        }
        return true;
    }

    @Override // defpackage.g3, defpackage.nna
    @vn1
    public int setCount(E element, int count) {
        AtomicInteger atomicIntegerPutIfAbsent;
        AtomicInteger atomicInteger;
        bqc.checkNotNull(element);
        a82.b(count, "count");
        do {
            atomicIntegerPutIfAbsent = (AtomicInteger) lg9.y(this.c, element);
            if (atomicIntegerPutIfAbsent != null || (count != 0 && (atomicIntegerPutIfAbsent = this.c.putIfAbsent(element, new AtomicInteger(count))) != null)) {
                while (true) {
                    int i = atomicIntegerPutIfAbsent.get();
                    if (i == 0) {
                        break;
                    }
                    if (atomicIntegerPutIfAbsent.compareAndSet(i, count)) {
                        if (count == 0) {
                            this.c.remove(element, atomicIntegerPutIfAbsent);
                        }
                        return i;
                    }
                }
                if (count != 0) {
                    atomicInteger = new AtomicInteger(count);
                    if (this.c.putIfAbsent(element, atomicInteger) == null) {
                        break;
                    }
                } else {
                    return 0;
                }
            } else {
                return 0;
            }
        } while (!this.c.replace(element, atomicIntegerPutIfAbsent, atomicInteger));
        return 0;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, defpackage.nna
    public int size() {
        Iterator<AtomicInteger> it = this.c.values().iterator();
        long j = 0;
        while (it.hasNext()) {
            j += (long) it.next().get();
        }
        return y08.saturatedCast(j);
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public Object[] toArray() {
        return snapshot().toArray();
    }

    public static <E> op2<E> create(Iterable<? extends E> elements) {
        op2<E> op2VarCreate = create();
        e48.addAll(op2VarCreate, elements);
        return op2VarCreate;
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public <T> T[] toArray(T[] tArr) {
        return (T[]) snapshot().toArray(tArr);
    }

    public static <E> op2<E> create(ConcurrentMap<E, AtomicInteger> countMap) {
        return new op2<>(countMap);
    }

    @Override // defpackage.g3, defpackage.nna
    @vn1
    public boolean setCount(E element, int expectedOldCount, int newCount) {
        bqc.checkNotNull(element);
        a82.b(expectedOldCount, "oldCount");
        a82.b(newCount, "newCount");
        AtomicInteger atomicInteger = (AtomicInteger) lg9.y(this.c, element);
        if (atomicInteger == null) {
            if (expectedOldCount != 0) {
                return false;
            }
            return newCount == 0 || this.c.putIfAbsent(element, new AtomicInteger(newCount)) == null;
        }
        int i = atomicInteger.get();
        if (i == expectedOldCount) {
            if (i == 0) {
                if (newCount == 0) {
                    this.c.remove(element, atomicInteger);
                    return true;
                }
                AtomicInteger atomicInteger2 = new AtomicInteger(newCount);
                return this.c.putIfAbsent(element, atomicInteger2) == null || this.c.replace(element, atomicInteger, atomicInteger2);
            }
            if (atomicInteger.compareAndSet(i, newCount)) {
                if (newCount == 0) {
                    this.c.remove(element, atomicInteger);
                }
                return true;
            }
        }
        return false;
    }
}
