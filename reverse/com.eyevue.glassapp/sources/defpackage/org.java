package defpackage;

import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.util.Comparator;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.NavigableSet;
import java.util.NoSuchElementException;
import java.util.Objects;
import java.util.Set;

/* JADX INFO: loaded from: classes5.dex */
@d17(emulated = true)
@np4
public final class org<E> extends x4<E> implements Serializable {

    @g17
    @i48
    private static final long serialVersionUID = 1;
    public final transient g<f<E>> e;
    public final transient hq6<E> f;
    public final transient f<E> m;

    public class a extends ona.f<E> {
        public final /* synthetic */ f a;
        public final /* synthetic */ org b;

        public a(final org this$0, final f val$baseEntry) {
            this.a = val$baseEntry;
            this.b = this$0;
        }

        @Override // nna.a
        public int getCount() {
            int iQ = this.a.q();
            return iQ == 0 ? this.b.count(getElement()) : iQ;
        }

        @Override // nna.a
        @kzb
        public E getElement() {
            return (E) this.a.r();
        }
    }

    public class b implements Iterator<nna.a<E>> {

        @tv1
        public f<E> a;

        @tv1
        public nna.a<E> b;

        public b() {
            this.a = org.this.firstNode();
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            if (this.a == null) {
                return false;
            }
            if (!org.this.f.p(this.a.r())) {
                return true;
            }
            this.a = null;
            return false;
        }

        @Override // java.util.Iterator
        public void remove() {
            bqc.checkState(this.b != null, "no calls to next() since the last call to remove()");
            org.this.setCount(this.b.getElement(), 0);
            this.b = null;
        }

        @Override // java.util.Iterator
        public nna.a<E> next() {
            if (!hasNext()) {
                throw new NoSuchElementException();
            }
            org orgVar = org.this;
            f<E> fVar = this.a;
            Objects.requireNonNull(fVar);
            nna.a<E> aVarWrapEntry = orgVar.wrapEntry(fVar);
            this.b = aVarWrapEntry;
            if (this.a.succ() == org.this.m) {
                this.a = null;
            } else {
                this.a = this.a.succ();
            }
            return aVarWrapEntry;
        }
    }

    public class c implements Iterator<nna.a<E>> {

        @tv1
        public f<E> a;

        @tv1
        public nna.a<E> b = null;

        public c() {
            this.a = org.this.lastNode();
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            if (this.a == null) {
                return false;
            }
            if (!org.this.f.q(this.a.r())) {
                return true;
            }
            this.a = null;
            return false;
        }

        @Override // java.util.Iterator
        public void remove() {
            bqc.checkState(this.b != null, "no calls to next() since the last call to remove()");
            org.this.setCount(this.b.getElement(), 0);
            this.b = null;
        }

        @Override // java.util.Iterator
        public nna.a<E> next() {
            if (!hasNext()) {
                throw new NoSuchElementException();
            }
            Objects.requireNonNull(this.a);
            nna.a<E> aVarWrapEntry = org.this.wrapEntry(this.a);
            this.b = aVarWrapEntry;
            if (this.a.pred() == org.this.m) {
                this.a = null;
            } else {
                this.a = this.a.pred();
            }
            return aVarWrapEntry;
        }
    }

    public static /* synthetic */ class d {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[oa1.values().length];
            a = iArr;
            try {
                iArr[oa1.OPEN.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[oa1.CLOSED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static abstract class e {
        public static final e a = new a("SIZE", 0);
        public static final e b = new b("DISTINCT", 1);
        public static final /* synthetic */ e[] c = $values();

        public final enum a extends e {
            public a(String $enum$name, int $enum$ordinal) {
                super($enum$name, $enum$ordinal, null);
            }

            @Override // org.e
            public int a(f<?> node) {
                return node.b;
            }

            @Override // org.e
            public long b(@tv1 f<?> root) {
                if (root == null) {
                    return 0L;
                }
                return root.d;
            }
        }

        public final enum b extends e {
            public b(String $enum$name, int $enum$ordinal) {
                super($enum$name, $enum$ordinal, null);
            }

            @Override // org.e
            public int a(f<?> node) {
                return 1;
            }

            @Override // org.e
            public long b(@tv1 f<?> root) {
                if (root == null) {
                    return 0L;
                }
                return root.c;
            }
        }

        private static /* synthetic */ e[] $values() {
            return new e[]{a, b};
        }

        private e(String $enum$name, int $enum$ordinal) {
            super($enum$name, $enum$ordinal);
        }

        public static e valueOf(String name) {
            return (e) Enum.valueOf(e.class, name);
        }

        public static e[] values() {
            return (e[]) c.clone();
        }

        public abstract int a(f<?> node);

        public abstract long b(@tv1 f<?> root);

        public /* synthetic */ e(String str, int i, a aVar) {
            this(str, i);
        }
    }

    public static final class g<T> {

        @tv1
        public T a;

        private g() {
        }

        public void a() {
            this.a = null;
        }

        public void checkAndSet(@tv1 T expected, @tv1 T newValue) {
            if (this.a != expected) {
                throw new ConcurrentModificationException();
            }
            this.a = newValue;
        }

        @tv1
        public T get() {
            return this.a;
        }

        public /* synthetic */ g(a aVar) {
            this();
        }
    }

    public org(g<f<E>> rootReference, hq6<E> range, f<E> endLink) {
        super(range.b());
        this.e = rootReference;
        this.f = range;
        this.m = endLink;
    }

    private long aggregateAboveRange(e aggr, @tv1 f<E> node) {
        long jB;
        long jAggregateAboveRange;
        if (node == null) {
            return 0L;
        }
        int iCompare = comparator().compare(w1b.a(this.f.i()), node.r());
        if (iCompare > 0) {
            return aggregateAboveRange(aggr, node.g);
        }
        if (iCompare == 0) {
            int i = d.a[this.f.h().ordinal()];
            if (i != 1) {
                if (i == 2) {
                    return aggr.b(node.g);
                }
                throw new AssertionError();
            }
            jB = aggr.a(node);
            jAggregateAboveRange = aggr.b(node.g);
        } else {
            jB = aggr.b(node.g) + ((long) aggr.a(node));
            jAggregateAboveRange = aggregateAboveRange(aggr, node.f);
        }
        return jB + jAggregateAboveRange;
    }

    private long aggregateBelowRange(e aggr, @tv1 f<E> node) {
        long jB;
        long jAggregateBelowRange;
        if (node == null) {
            return 0L;
        }
        int iCompare = comparator().compare(w1b.a(this.f.g()), node.r());
        if (iCompare < 0) {
            return aggregateBelowRange(aggr, node.f);
        }
        if (iCompare == 0) {
            int i = d.a[this.f.f().ordinal()];
            if (i != 1) {
                if (i == 2) {
                    return aggr.b(node.f);
                }
                throw new AssertionError();
            }
            jB = aggr.a(node);
            jAggregateBelowRange = aggr.b(node.f);
        } else {
            jB = aggr.b(node.f) + ((long) aggr.a(node));
            jAggregateBelowRange = aggregateBelowRange(aggr, node.g);
        }
        return jB + jAggregateBelowRange;
    }

    private long aggregateForEntries(e aggr) {
        f<E> fVar = this.e.get();
        long jB = aggr.b(fVar);
        if (this.f.j()) {
            jB -= aggregateBelowRange(aggr, fVar);
        }
        return this.f.k() ? jB - aggregateAboveRange(aggr, fVar) : jB;
    }

    public static <E extends Comparable> org<E> create() {
        return new org<>(wqb.natural());
    }

    /* JADX INFO: Access modifiers changed from: private */
    @tv1
    public f<E> firstNode() {
        f<E> fVarSucc;
        f<E> fVar = this.e.get();
        if (fVar == null) {
            return null;
        }
        if (this.f.j()) {
            Object objA = w1b.a(this.f.g());
            fVarSucc = fVar.ceiling(comparator(), objA);
            if (fVarSucc == null) {
                return null;
            }
            if (this.f.f() == oa1.OPEN && comparator().compare(objA, fVarSucc.r()) == 0) {
                fVarSucc = fVarSucc.succ();
            }
        } else {
            fVarSucc = this.m.succ();
        }
        if (fVarSucc == this.m || !this.f.c(fVarSucc.r())) {
            return null;
        }
        return fVarSucc;
    }

    /* JADX INFO: Access modifiers changed from: private */
    @tv1
    public f<E> lastNode() {
        f<E> fVarPred;
        f<E> fVar = this.e.get();
        if (fVar == null) {
            return null;
        }
        if (this.f.k()) {
            Object objA = w1b.a(this.f.i());
            fVarPred = fVar.floor(comparator(), objA);
            if (fVarPred == null) {
                return null;
            }
            if (this.f.h() == oa1.OPEN && comparator().compare(objA, fVarPred.r()) == 0) {
                fVarPred = fVarPred.pred();
            }
        } else {
            fVarPred = this.m.pred();
        }
        if (fVarPred == this.m || !this.f.c(fVarPred.r())) {
            return null;
        }
        return fVarPred;
    }

    public static int o(@tv1 f<?> node) {
        if (node == null) {
            return 0;
        }
        return node.c;
    }

    @g17
    @i48
    private void readObject(ObjectInputStream stream) throws ClassNotFoundException, IOException {
        stream.defaultReadObject();
        Object object = stream.readObject();
        Objects.requireNonNull(object);
        Comparator comparator = (Comparator) object;
        die.a(x4.class, "comparator").b(this, comparator);
        die.a(org.class, "range").b(this, hq6.a(comparator));
        die.a(org.class, "rootReference").b(this, new g(null));
        f fVar = new f();
        die.a(org.class, "header").b(this, fVar);
        successor(fVar, fVar);
        die.f(this, stream);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static <T> void successor(f<T> a2, f<T> b2) {
        a2.i = b2;
        b2.h = a2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public nna.a<E> wrapEntry(final f<E> baseEntry) {
        return new a(this, baseEntry);
    }

    @g17
    @i48
    private void writeObject(ObjectOutputStream stream) throws IOException {
        stream.defaultWriteObject();
        stream.writeObject(elementSet().comparator());
        die.k(this, stream);
    }

    @Override // defpackage.g3, defpackage.nna
    @vn1
    public int add(@kzb E element, int occurrences) {
        a82.b(occurrences, "occurrences");
        if (occurrences == 0) {
            return count(element);
        }
        bqc.checkArgument(this.f.c(element));
        f<E> fVar = this.e.get();
        if (fVar != null) {
            int[] iArr = new int[1];
            this.e.checkAndSet(fVar, fVar.o(comparator(), element, occurrences, iArr));
            return iArr[0];
        }
        comparator().compare(element, element);
        f<E> fVar2 = new f<>(element, occurrences);
        f<E> fVar3 = this.m;
        successor(fVar3, fVar2, fVar3);
        this.e.checkAndSet(fVar, fVar2);
        return 0;
    }

    @Override // defpackage.g3
    public int b() {
        return y08.saturatedCast(aggregateForEntries(e.b));
    }

    @Override // defpackage.g3
    public Iterator<E> c() {
        return ona.c(d());
    }

    @Override // defpackage.g3, java.util.AbstractCollection, java.util.Collection
    public void clear() {
        if (this.f.j() || this.f.k()) {
            f48.b(d());
            return;
        }
        f<E> fVarSucc = this.m.succ();
        while (true) {
            f<E> fVar = this.m;
            if (fVarSucc == fVar) {
                successor(fVar, fVar);
                this.e.a();
                return;
            }
            f<E> fVarSucc2 = fVarSucc.succ();
            fVarSucc.b = 0;
            fVarSucc.f = null;
            fVarSucc.g = null;
            fVarSucc.h = null;
            fVarSucc.i = null;
            fVarSucc = fVarSucc2;
        }
    }

    @Override // defpackage.x4, defpackage.a9f, defpackage.w8f
    public /* bridge */ /* synthetic */ Comparator comparator() {
        return super.comparator();
    }

    @Override // defpackage.g3, java.util.AbstractCollection, java.util.Collection, defpackage.nna
    public /* bridge */ /* synthetic */ boolean contains(@tv1 Object element) {
        return super.contains(element);
    }

    @Override // defpackage.nna
    public int count(@tv1 Object element) {
        try {
            f<E> fVar = this.e.get();
            if (this.f.c(element) && fVar != null) {
                return fVar.p(comparator(), element);
            }
        } catch (ClassCastException | NullPointerException unused) {
        }
        return 0;
    }

    @Override // defpackage.g3
    public Iterator<nna.a<E>> d() {
        return new b();
    }

    @Override // defpackage.x4, defpackage.a9f
    public /* bridge */ /* synthetic */ a9f descendingMultiset() {
        return super.descendingMultiset();
    }

    @Override // defpackage.x4, defpackage.g3, defpackage.nna
    public /* bridge */ /* synthetic */ NavigableSet elementSet() {
        return super.elementSet();
    }

    @Override // defpackage.g3, defpackage.nna
    public /* bridge */ /* synthetic */ Set entrySet() {
        return super.entrySet();
    }

    @Override // defpackage.x4, defpackage.a9f
    @tv1
    public /* bridge */ /* synthetic */ nna.a firstEntry() {
        return super.firstEntry();
    }

    @Override // defpackage.x4
    public Iterator<nna.a<E>> g() {
        return new c();
    }

    @Override // defpackage.a9f
    public a9f<E> headMultiset(@kzb E upperBound, oa1 boundType) {
        return new org(this.e, this.f.l(hq6.r(comparator(), upperBound, boundType)), this.m);
    }

    @Override // defpackage.g3, java.util.AbstractCollection, java.util.Collection
    public /* bridge */ /* synthetic */ boolean isEmpty() {
        return super.isEmpty();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, defpackage.nna, defpackage.w8f
    public Iterator<E> iterator() {
        return ona.f(this);
    }

    @Override // defpackage.x4, defpackage.a9f
    @tv1
    public /* bridge */ /* synthetic */ nna.a lastEntry() {
        return super.lastEntry();
    }

    @Override // defpackage.x4, defpackage.a9f
    @tv1
    public /* bridge */ /* synthetic */ nna.a pollFirstEntry() {
        return super.pollFirstEntry();
    }

    @Override // defpackage.x4, defpackage.a9f
    @tv1
    public /* bridge */ /* synthetic */ nna.a pollLastEntry() {
        return super.pollLastEntry();
    }

    @Override // defpackage.g3, defpackage.nna
    @vn1
    public int remove(@tv1 Object element, int occurrences) {
        a82.b(occurrences, "occurrences");
        if (occurrences == 0) {
            return count(element);
        }
        f<E> fVar = this.e.get();
        int[] iArr = new int[1];
        try {
            if (this.f.c(element) && fVar != null) {
                this.e.checkAndSet(fVar, fVar.s(comparator(), element, occurrences, iArr));
                return iArr[0];
            }
        } catch (ClassCastException | NullPointerException unused) {
        }
        return 0;
    }

    @Override // defpackage.g3, defpackage.nna
    @vn1
    public int setCount(@kzb E element, int count) {
        a82.b(count, "count");
        if (!this.f.c(element)) {
            bqc.checkArgument(count == 0);
            return 0;
        }
        f<E> fVar = this.e.get();
        if (fVar == null) {
            if (count > 0) {
                add(element, count);
            }
            return 0;
        }
        int[] iArr = new int[1];
        this.e.checkAndSet(fVar, fVar.u(comparator(), element, count, iArr));
        return iArr[0];
    }

    @Override // java.util.AbstractCollection, java.util.Collection, defpackage.nna
    public int size() {
        return y08.saturatedCast(aggregateForEntries(e.a));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.x4, defpackage.a9f
    public /* bridge */ /* synthetic */ a9f subMultiset(@kzb Object fromElement, oa1 fromBoundType, @kzb Object toElement, oa1 toBoundType) {
        return super.subMultiset(fromElement, fromBoundType, toElement, toBoundType);
    }

    @Override // defpackage.a9f
    public a9f<E> tailMultiset(@kzb E lowerBound, oa1 boundType) {
        return new org(this.e, this.f.l(hq6.d(comparator(), lowerBound, boundType)), this.m);
    }

    public static <E> org<E> create(@tv1 Comparator<? super E> comparator) {
        return comparator == null ? new org<>(wqb.natural()) : new org<>(comparator);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static <T> void successor(f<T> a2, f<T> b2, f<T> c2) {
        successor(a2, b2);
        successor(b2, c2);
    }

    public static <E extends Comparable> org<E> create(Iterable<? extends E> elements) {
        org<E> orgVarCreate = create();
        e48.addAll(orgVarCreate, elements);
        return orgVarCreate;
    }

    public org(Comparator<? super E> comparator) {
        super(comparator);
        this.f = hq6.a(comparator);
        f<E> fVar = new f<>();
        this.m = fVar;
        successor(fVar, fVar);
        this.e = new g<>(null);
    }

    public static final class f<E> {

        @tv1
        public final E a;
        public int b;
        public int c;
        public long d;
        public int e;

        @tv1
        public f<E> f;

        @tv1
        public f<E> g;

        @tv1
        public f<E> h;

        @tv1
        public f<E> i;

        public f(@kzb E elem, int elemCount) {
            bqc.checkArgument(elemCount > 0);
            this.a = elem;
            this.b = elemCount;
            this.d = elemCount;
            this.c = 1;
            this.e = 1;
            this.f = null;
            this.g = null;
        }

        private f<E> addLeftChild(@kzb E e, int count) {
            this.f = new f<>(e, count);
            org.successor(pred(), this.f, this);
            this.e = Math.max(2, this.e);
            this.c++;
            this.d += (long) count;
            return this;
        }

        private f<E> addRightChild(@kzb E e, int count) {
            f<E> fVar = new f<>(e, count);
            this.g = fVar;
            org.successor(this, fVar, succ());
            this.e = Math.max(2, this.e);
            this.c++;
            this.d += (long) count;
            return this;
        }

        private int balanceFactor() {
            return height(this.f) - height(this.g);
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX WARN: Multi-variable type inference failed */
        @tv1
        public f<E> ceiling(Comparator<? super E> comparator, @kzb E e) {
            int iCompare = comparator.compare(e, r());
            if (iCompare < 0) {
                f<E> fVar = this.f;
                return fVar == null ? this : (f) tia.firstNonNull(fVar.ceiling(comparator, e), this);
            }
            if (iCompare == 0) {
                return this;
            }
            f<E> fVar2 = this.g;
            if (fVar2 == null) {
                return null;
            }
            return fVar2.ceiling(comparator, e);
        }

        @tv1
        private f<E> deleteMe() {
            int i = this.b;
            this.b = 0;
            org.successor(pred(), succ());
            f<E> fVar = this.f;
            if (fVar == null) {
                return this.g;
            }
            f<E> fVar2 = this.g;
            if (fVar2 == null) {
                return fVar;
            }
            if (fVar.e >= fVar2.e) {
                f<E> fVarPred = pred();
                fVarPred.f = this.f.removeMax(fVarPred);
                fVarPred.g = this.g;
                fVarPred.c = this.c - 1;
                fVarPred.d = this.d - ((long) i);
                return fVarPred.rebalance();
            }
            f<E> fVarSucc = succ();
            fVarSucc.g = this.g.removeMin(fVarSucc);
            fVarSucc.f = this.f;
            fVarSucc.c = this.c - 1;
            fVarSucc.d = this.d - ((long) i);
            return fVarSucc.rebalance();
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX WARN: Multi-variable type inference failed */
        @tv1
        public f<E> floor(Comparator<? super E> comparator, @kzb E e) {
            int iCompare = comparator.compare(e, r());
            if (iCompare > 0) {
                f<E> fVar = this.g;
                return fVar == null ? this : (f) tia.firstNonNull(fVar.floor(comparator, e), this);
            }
            if (iCompare == 0) {
                return this;
            }
            f<E> fVar2 = this.f;
            if (fVar2 == null) {
                return null;
            }
            return fVar2.floor(comparator, e);
        }

        private static int height(@tv1 f<?> node) {
            if (node == null) {
                return 0;
            }
            return node.e;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public f<E> pred() {
            f<E> fVar = this.h;
            Objects.requireNonNull(fVar);
            return fVar;
        }

        private f<E> rebalance() {
            int iBalanceFactor = balanceFactor();
            if (iBalanceFactor == -2) {
                Objects.requireNonNull(this.g);
                if (this.g.balanceFactor() > 0) {
                    this.g = this.g.rotateRight();
                }
                return rotateLeft();
            }
            if (iBalanceFactor != 2) {
                recomputeHeight();
                return this;
            }
            Objects.requireNonNull(this.f);
            if (this.f.balanceFactor() < 0) {
                this.f = this.f.rotateLeft();
            }
            return rotateRight();
        }

        private void recompute() {
            recomputeMultiset();
            recomputeHeight();
        }

        private void recomputeHeight() {
            this.e = Math.max(height(this.f), height(this.g)) + 1;
        }

        private void recomputeMultiset() {
            this.c = org.o(this.f) + 1 + org.o(this.g);
            this.d = ((long) this.b) + totalCount(this.f) + totalCount(this.g);
        }

        @tv1
        private f<E> removeMax(f<E> node) {
            f<E> fVar = this.g;
            if (fVar == null) {
                return this.f;
            }
            this.g = fVar.removeMax(node);
            this.c--;
            this.d -= (long) node.b;
            return rebalance();
        }

        @tv1
        private f<E> removeMin(f<E> node) {
            f<E> fVar = this.f;
            if (fVar == null) {
                return this.g;
            }
            this.f = fVar.removeMin(node);
            this.c--;
            this.d -= (long) node.b;
            return rebalance();
        }

        private f<E> rotateLeft() {
            bqc.checkState(this.g != null);
            f<E> fVar = this.g;
            this.g = fVar.f;
            fVar.f = this;
            fVar.d = this.d;
            fVar.c = this.c;
            recompute();
            fVar.recomputeHeight();
            return fVar;
        }

        private f<E> rotateRight() {
            bqc.checkState(this.f != null);
            f<E> fVar = this.f;
            this.f = fVar.g;
            fVar.g = this;
            fVar.d = this.d;
            fVar.c = this.c;
            recompute();
            fVar.recomputeHeight();
            return fVar;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public f<E> succ() {
            f<E> fVar = this.i;
            Objects.requireNonNull(fVar);
            return fVar;
        }

        private static long totalCount(@tv1 f<?> node) {
            if (node == null) {
                return 0L;
            }
            return node.d;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public f<E> o(Comparator<? super E> comparator, @kzb E e, int count, int[] result) {
            int iCompare = comparator.compare(e, r());
            if (iCompare < 0) {
                f<E> fVar = this.f;
                if (fVar == null) {
                    result[0] = 0;
                    return addLeftChild(e, count);
                }
                int i = fVar.e;
                f<E> fVarO = fVar.o(comparator, e, count, result);
                this.f = fVarO;
                if (result[0] == 0) {
                    this.c++;
                }
                this.d += (long) count;
                return fVarO.e == i ? this : rebalance();
            }
            if (iCompare <= 0) {
                int i2 = this.b;
                result[0] = i2;
                long j = count;
                bqc.checkArgument(((long) i2) + j <= 2147483647L);
                this.b += count;
                this.d += j;
                return this;
            }
            f<E> fVar2 = this.g;
            if (fVar2 == null) {
                result[0] = 0;
                return addRightChild(e, count);
            }
            int i3 = fVar2.e;
            f<E> fVarO2 = fVar2.o(comparator, e, count, result);
            this.g = fVarO2;
            if (result[0] == 0) {
                this.c++;
            }
            this.d += (long) count;
            return fVarO2.e == i3 ? this : rebalance();
        }

        /* JADX WARN: Multi-variable type inference failed */
        public int p(Comparator<? super E> comparator, @kzb E e) {
            int iCompare = comparator.compare(e, r());
            if (iCompare < 0) {
                f<E> fVar = this.f;
                if (fVar == null) {
                    return 0;
                }
                return fVar.p(comparator, e);
            }
            if (iCompare <= 0) {
                return this.b;
            }
            f<E> fVar2 = this.g;
            if (fVar2 == null) {
                return 0;
            }
            return fVar2.p(comparator, e);
        }

        public int q() {
            return this.b;
        }

        @kzb
        public E r() {
            return (E) w1b.a(this.a);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @tv1
        public f<E> s(Comparator<? super E> comparator, @kzb E e, int count, int[] result) {
            int iCompare = comparator.compare(e, r());
            if (iCompare < 0) {
                f<E> fVar = this.f;
                if (fVar == null) {
                    result[0] = 0;
                    return this;
                }
                this.f = fVar.s(comparator, e, count, result);
                int i = result[0];
                if (i > 0) {
                    if (count >= i) {
                        this.c--;
                        this.d -= (long) i;
                    } else {
                        this.d -= (long) count;
                    }
                }
                return i == 0 ? this : rebalance();
            }
            if (iCompare <= 0) {
                int i2 = this.b;
                result[0] = i2;
                if (count >= i2) {
                    return deleteMe();
                }
                this.b = i2 - count;
                this.d -= (long) count;
                return this;
            }
            f<E> fVar2 = this.g;
            if (fVar2 == null) {
                result[0] = 0;
                return this;
            }
            this.g = fVar2.s(comparator, e, count, result);
            int i3 = result[0];
            if (i3 > 0) {
                if (count >= i3) {
                    this.c--;
                    this.d -= (long) i3;
                } else {
                    this.d -= (long) count;
                }
            }
            return rebalance();
        }

        /* JADX WARN: Multi-variable type inference failed */
        @tv1
        public f<E> t(Comparator<? super E> comparator, @kzb E e, int expectedCount, int newCount, int[] result) {
            int iCompare = comparator.compare(e, r());
            if (iCompare < 0) {
                f<E> fVar = this.f;
                if (fVar == null) {
                    result[0] = 0;
                    return (expectedCount != 0 || newCount <= 0) ? this : addLeftChild(e, newCount);
                }
                this.f = fVar.t(comparator, e, expectedCount, newCount, result);
                int i = result[0];
                if (i == expectedCount) {
                    if (newCount == 0 && i != 0) {
                        this.c--;
                    } else if (newCount > 0 && i == 0) {
                        this.c++;
                    }
                    this.d += (long) (newCount - i);
                }
                return rebalance();
            }
            if (iCompare <= 0) {
                int i2 = this.b;
                result[0] = i2;
                if (expectedCount == i2) {
                    if (newCount == 0) {
                        return deleteMe();
                    }
                    this.d += (long) (newCount - i2);
                    this.b = newCount;
                }
                return this;
            }
            f<E> fVar2 = this.g;
            if (fVar2 == null) {
                result[0] = 0;
                return (expectedCount != 0 || newCount <= 0) ? this : addRightChild(e, newCount);
            }
            this.g = fVar2.t(comparator, e, expectedCount, newCount, result);
            int i3 = result[0];
            if (i3 == expectedCount) {
                if (newCount == 0 && i3 != 0) {
                    this.c--;
                } else if (newCount > 0 && i3 == 0) {
                    this.c++;
                }
                this.d += (long) (newCount - i3);
            }
            return rebalance();
        }

        public String toString() {
            return ona.immutableEntry(r(), q()).toString();
        }

        /* JADX WARN: Multi-variable type inference failed */
        @tv1
        public f<E> u(Comparator<? super E> comparator, @kzb E e, int count, int[] result) {
            int iCompare = comparator.compare(e, r());
            if (iCompare < 0) {
                f<E> fVar = this.f;
                if (fVar == null) {
                    result[0] = 0;
                    return count > 0 ? addLeftChild(e, count) : this;
                }
                this.f = fVar.u(comparator, e, count, result);
                if (count == 0 && result[0] != 0) {
                    this.c--;
                } else if (count > 0 && result[0] == 0) {
                    this.c++;
                }
                this.d += (long) (count - result[0]);
                return rebalance();
            }
            if (iCompare <= 0) {
                int i = this.b;
                result[0] = i;
                if (count == 0) {
                    return deleteMe();
                }
                this.d += (long) (count - i);
                this.b = count;
                return this;
            }
            f<E> fVar2 = this.g;
            if (fVar2 == null) {
                result[0] = 0;
                return count > 0 ? addRightChild(e, count) : this;
            }
            this.g = fVar2.u(comparator, e, count, result);
            if (count == 0 && result[0] != 0) {
                this.c--;
            } else if (count > 0 && result[0] == 0) {
                this.c++;
            }
            this.d += (long) (count - result[0]);
            return rebalance();
        }

        public f() {
            this.a = null;
            this.b = 1;
        }
    }

    @Override // defpackage.g3, defpackage.nna
    @vn1
    public boolean setCount(@kzb E element, int oldCount, int newCount) {
        a82.b(newCount, "newCount");
        a82.b(oldCount, "oldCount");
        bqc.checkArgument(this.f.c(element));
        f<E> fVar = this.e.get();
        if (fVar != null) {
            int[] iArr = new int[1];
            this.e.checkAndSet(fVar, fVar.t(comparator(), element, oldCount, newCount, iArr));
            return iArr[0] == oldCount;
        }
        if (oldCount != 0) {
            return false;
        }
        if (newCount > 0) {
            add(element, newCount);
        }
        return true;
    }
}
