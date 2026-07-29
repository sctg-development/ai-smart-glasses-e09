package defpackage;

import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.Serializable;
import java.lang.Comparable;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.Objects;
import java.util.stream.Collector;

/* JADX INFO: loaded from: classes5.dex */
@g17
@np4
public final class ll7<C extends Comparable> extends g4<C> implements Serializable {
    public static final ll7<Comparable<?>> c = new ll7<>(qk7.of());
    public static final ll7<Comparable<?>> d = new ll7<>(qk7.of(p6d.all()));
    public final transient qk7<p6d<C>> a;

    @tv1
    @jm8
    public transient ll7<C> b;

    public class a extends qk7<p6d<C>> {
        public final /* synthetic */ int d;
        public final /* synthetic */ int e;
        public final /* synthetic */ p6d f;
        public final /* synthetic */ ll7 m;

        public a(final ll7 this$0, final int val$length, final int val$fromIndex, final p6d val$range) {
            this.d = val$length;
            this.e = val$fromIndex;
            this.f = val$range;
            this.m = this$0;
        }

        @Override // defpackage.gk7
        public boolean isPartialView() {
            return true;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public int size() {
            return this.d;
        }

        @Override // defpackage.qk7, defpackage.gk7
        @g17
        @i48
        public Object writeReplace() {
            return super.writeReplace();
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.util.List
        public p6d<C> get(int index) {
            bqc.checkElementIndex(index, this.d);
            return (index == 0 || index == this.d + (-1)) ? ((p6d) this.m.a.get(index + this.e)).intersection(this.f) : (p6d) this.m.a.get(index + this.e);
        }
    }

    public final class b extends bm7<C> {
        public final n74<C> F;

        @tv1
        @jm8
        public transient Integer H;

        public class a extends d2<C> {
            public final Iterator<p6d<C>> c;
            public Iterator<C> d = f48.d();

            public a() {
                this.c = ll7.this.a.iterator();
            }

            @Override // defpackage.d2
            @tv1
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public C computeNext() {
                while (!this.d.hasNext()) {
                    if (!this.c.hasNext()) {
                        return (C) a();
                    }
                    this.d = ty2.create(this.c.next(), b.this.F).iterator();
                }
                return this.d.next();
            }
        }

        /* JADX INFO: renamed from: ll7$b$b, reason: collision with other inner class name */
        public class C0507b extends d2<C> {
            public final Iterator<p6d<C>> c;
            public Iterator<C> d = f48.d();

            public C0507b() {
                this.c = ll7.this.a.reverse().iterator();
            }

            @Override // defpackage.d2
            @tv1
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public C computeNext() {
                while (!this.d.hasNext()) {
                    if (!this.c.hasNext()) {
                        return (C) a();
                    }
                    this.d = ty2.create(this.c.next(), b.this.F).descendingIterator();
                }
                return this.d.next();
            }
        }

        public b(n74<C> domain) {
            super(wqb.natural());
            this.F = domain;
        }

        @i48
        private void readObject(ObjectInputStream stream) throws InvalidObjectException {
            throw new InvalidObjectException("Use SerializedForm");
        }

        @Override // defpackage.gk7, java.util.AbstractCollection, java.util.Collection
        public boolean contains(@tv1 Object o) {
            if (o == null) {
                return false;
            }
            try {
                return ll7.this.contains((Comparable) o);
            } catch (ClassCastException unused) {
                return false;
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // defpackage.bm7
        public int indexOf(@tv1 Object target) {
            if (!contains(target)) {
                return -1;
            }
            Objects.requireNonNull(target);
            Comparable comparable = (Comparable) target;
            i3h it = ll7.this.a.iterator();
            long size = 0;
            while (it.hasNext()) {
                p6d p6dVar = (p6d) it.next();
                if (p6dVar.contains(comparable)) {
                    return y08.saturatedCast(size + ((long) ty2.create(p6dVar, this.F).indexOf(comparable)));
                }
                size += (long) ty2.create(p6dVar, this.F).size();
            }
            throw new AssertionError("impossible");
        }

        @Override // defpackage.gk7
        public boolean isPartialView() {
            return ll7.this.a.isPartialView();
        }

        @Override // defpackage.bm7
        public bm7<C> k() {
            return new e04(this);
        }

        @Override // defpackage.bm7
        /* JADX INFO: renamed from: s, reason: merged with bridge method [inline-methods] */
        public bm7<C> m(C toElement, boolean inclusive) {
            return t(p6d.upTo(toElement, oa1.a(inclusive)));
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            Integer numValueOf = this.H;
            if (numValueOf == null) {
                i3h it = ll7.this.a.iterator();
                long size = 0;
                while (it.hasNext()) {
                    size += (long) ty2.create((p6d) it.next(), this.F).size();
                    if (size >= 2147483647L) {
                        break;
                    }
                }
                numValueOf = Integer.valueOf(y08.saturatedCast(size));
                this.H = numValueOf;
            }
            return numValueOf.intValue();
        }

        public bm7<C> t(p6d<C> range) {
            return ll7.this.subRangeSet((p6d) range).asSet(this.F);
        }

        @Override // java.util.AbstractCollection
        public String toString() {
            return ll7.this.a.toString();
        }

        @Override // defpackage.bm7
        /* JADX INFO: renamed from: u, reason: merged with bridge method [inline-methods] */
        public bm7<C> n(C fromElement, boolean fromInclusive, C toElement, boolean toInclusive) {
            return (fromInclusive || toInclusive || p6d.a(fromElement, toElement) != 0) ? t(p6d.range(fromElement, oa1.a(fromInclusive), toElement, oa1.a(toInclusive))) : bm7.of();
        }

        @Override // defpackage.bm7
        /* JADX INFO: renamed from: v, reason: merged with bridge method [inline-methods] */
        public bm7<C> o(C fromElement, boolean inclusive) {
            return t(p6d.downTo(fromElement, oa1.a(inclusive)));
        }

        @Override // defpackage.bm7, defpackage.ml7, defpackage.gk7
        @i48
        public Object writeReplace() {
            return new c(ll7.this.a, this.F);
        }

        @Override // defpackage.bm7, java.util.NavigableSet
        @g17("NavigableSet")
        public i3h<C> descendingIterator() {
            return new C0507b();
        }

        @Override // defpackage.bm7, defpackage.ml7, defpackage.gk7, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
        public i3h<C> iterator() {
            return new a();
        }
    }

    public static class c<C extends Comparable> implements Serializable {
        public final qk7<p6d<C>> a;
        public final n74<C> b;

        public c(qk7<p6d<C>> ranges, n74<C> domain) {
            this.a = ranges;
            this.b = domain;
        }

        public Object readResolve() {
            return new ll7(this.a).asSet(this.b);
        }
    }

    public static class d<C extends Comparable<?>> {
        public final List<p6d<C>> a = dy8.newArrayList();

        @vn1
        public d<C> a(d<C> builder) {
            addAll(builder.a);
            return this;
        }

        @vn1
        public d<C> add(p6d<C> range) {
            bqc.checkArgument(!range.isEmpty(), "range must not be empty, but was %s", range);
            this.a.add(range);
            return this;
        }

        @vn1
        public d<C> addAll(u6d<C> ranges) {
            return addAll(ranges.asRanges());
        }

        public ll7<C> build() {
            qk7.a aVar = new qk7.a(this.a.size());
            Collections.sort(this.a, p6d.d());
            k5c k5cVarPeekingIterator = f48.peekingIterator(this.a.iterator());
            while (k5cVarPeekingIterator.hasNext()) {
                p6d p6dVarSpan = (p6d) k5cVarPeekingIterator.next();
                while (k5cVarPeekingIterator.hasNext()) {
                    p6d<C> p6dVar = (p6d) k5cVarPeekingIterator.peek();
                    if (!p6dVarSpan.isConnected(p6dVar)) {
                        break;
                    }
                    bqc.checkArgument(p6dVarSpan.intersection(p6dVar).isEmpty(), "Overlapping ranges not permitted but found %s overlapping %s", p6dVarSpan, p6dVar);
                    p6dVarSpan = p6dVarSpan.span((p6d) k5cVarPeekingIterator.next());
                }
                aVar.add(p6dVarSpan);
            }
            qk7 qk7VarBuild = aVar.build();
            if (qk7VarBuild.isEmpty()) {
                return ll7.of();
            }
            return (qk7VarBuild.size() == 1 && ((p6d) e48.getOnlyElement(qk7VarBuild)).equals(p6d.all())) ? ll7.b() : new ll7<>(qk7VarBuild);
        }

        @vn1
        public d<C> addAll(Iterable<p6d<C>> ranges) {
            Iterator<p6d<C>> it = ranges.iterator();
            while (it.hasNext()) {
                add(it.next());
            }
            return this;
        }
    }

    public final class e extends qk7<p6d<C>> {
        public final boolean d;
        public final boolean e;
        public final int f;

        /* JADX WARN: Multi-variable type inference failed */
        public e() {
            boolean zHasLowerBound = ((p6d) ll7.this.a.get(0)).hasLowerBound();
            this.d = zHasLowerBound;
            boolean zHasUpperBound = ((p6d) e48.getLast(ll7.this.a)).hasUpperBound();
            this.e = zHasUpperBound;
            int size = ll7.this.a.size();
            size = zHasLowerBound ? size : size - 1;
            this.f = zHasUpperBound ? size + 1 : size;
        }

        @Override // defpackage.gk7
        public boolean isPartialView() {
            return true;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public int size() {
            return this.f;
        }

        @Override // defpackage.qk7, defpackage.gk7
        @i48
        public Object writeReplace() {
            return super.writeReplace();
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.util.List
        public p6d<C> get(int i) {
            sd3<C> sd3VarC;
            bqc.checkElementIndex(i, this.f);
            if (this.d) {
                sd3VarC = i == 0 ? sd3.c() : ((p6d) ll7.this.a.get(i - 1)).b;
            } else {
                sd3VarC = ((p6d) ll7.this.a.get(i)).b;
            }
            return p6d.b(sd3VarC, (this.e && i == this.f + (-1)) ? sd3.a() : ((p6d) ll7.this.a.get(i + (!this.d ? 1 : 0))).a);
        }
    }

    public static final class f<C extends Comparable> implements Serializable {
        public final qk7<p6d<C>> a;

        public f(qk7<p6d<C>> ranges) {
            this.a = ranges;
        }

        public Object readResolve() {
            if (this.a.isEmpty()) {
                return ll7.of();
            }
            return this.a.equals(qk7.of(p6d.all())) ? ll7.b() : new ll7(this.a);
        }
    }

    public ll7(qk7<p6d<C>> ranges) {
        this.a = ranges;
    }

    public static <C extends Comparable> ll7<C> b() {
        return d;
    }

    public static <C extends Comparable<?>> d<C> builder() {
        return new d<>();
    }

    public static <C extends Comparable> ll7<C> copyOf(u6d<C> rangeSet) {
        bqc.checkNotNull(rangeSet);
        if (rangeSet.isEmpty()) {
            return of();
        }
        if (rangeSet.encloses(p6d.all())) {
            return b();
        }
        if (rangeSet instanceof ll7) {
            ll7<C> ll7Var = (ll7) rangeSet;
            if (!ll7Var.c()) {
                return ll7Var;
            }
        }
        return new ll7<>(qk7.copyOf((Collection) rangeSet.asRanges()));
    }

    private qk7<p6d<C>> intersectRanges(final p6d<C> range) {
        if (this.a.isEmpty() || range.isEmpty()) {
            return qk7.of();
        }
        if (range.encloses(span())) {
            return this.a;
        }
        int iBinarySearch = range.hasLowerBound() ? y8f.binarySearch(this.a, new il7(), range.a, y8f.c.d, y8f.b.b) : 0;
        int iBinarySearch2 = (range.hasUpperBound() ? y8f.binarySearch(this.a, new jl7(), range.b, y8f.c.c, y8f.b.b) : this.a.size()) - iBinarySearch;
        return iBinarySearch2 == 0 ? qk7.of() : new a(this, iBinarySearch2, iBinarySearch, range);
    }

    public static <C extends Comparable> ll7<C> of() {
        return c;
    }

    @i48
    private void readObject(ObjectInputStream stream) throws InvalidObjectException {
        throw new InvalidObjectException("Use SerializedForm");
    }

    @ye7
    public static <E extends Comparable<? super E>> Collector<p6d<E>, ?, ll7<E>> toImmutableRangeSet() {
        return y72.Q();
    }

    public static <C extends Comparable<?>> ll7<C> unionOf(Iterable<p6d<C>> ranges) {
        return copyOf(qrg.create(ranges));
    }

    @Override // defpackage.g4, defpackage.u6d
    @ka4("Always throws UnsupportedOperationException")
    @Deprecated
    public void add(p6d<C> range) {
        throw new UnsupportedOperationException();
    }

    @Override // defpackage.g4, defpackage.u6d
    @ka4("Always throws UnsupportedOperationException")
    @Deprecated
    public void addAll(u6d<C> other) {
        throw new UnsupportedOperationException();
    }

    public bm7<C> asSet(n74<C> domain) {
        bqc.checkNotNull(domain);
        if (isEmpty()) {
            return bm7.of();
        }
        p6d<C> p6dVarCanonical = span().canonical(domain);
        if (!p6dVarCanonical.hasLowerBound()) {
            throw new IllegalArgumentException("Neither the DiscreteDomain nor this range set are bounded below");
        }
        if (!p6dVarCanonical.hasUpperBound()) {
            try {
                domain.maxValue();
            } catch (NoSuchElementException unused) {
                throw new IllegalArgumentException("Neither the DiscreteDomain nor this range set are bounded above");
            }
        }
        return new b(domain);
    }

    public boolean c() {
        return this.a.isPartialView();
    }

    @Override // defpackage.g4, defpackage.u6d
    public /* bridge */ /* synthetic */ void clear() {
        super.clear();
    }

    @Override // defpackage.g4, defpackage.u6d
    public /* bridge */ /* synthetic */ boolean contains(Comparable value) {
        return super.contains(value);
    }

    public ll7<C> difference(u6d<C> other) {
        qrg qrgVarCreate = qrg.create(this);
        qrgVarCreate.removeAll(other);
        return copyOf(qrgVarCreate);
    }

    @Override // defpackage.g4, defpackage.u6d
    public boolean encloses(p6d<C> otherRange) {
        int iBinarySearch = y8f.binarySearch(this.a, new jl7(), otherRange.a, wqb.natural(), y8f.c.a, y8f.b.a);
        return iBinarySearch != -1 && this.a.get(iBinarySearch).encloses(otherRange);
    }

    @Override // defpackage.g4, defpackage.u6d
    public /* bridge */ /* synthetic */ boolean enclosesAll(u6d other) {
        return super.enclosesAll(other);
    }

    @Override // defpackage.g4, defpackage.u6d
    public /* bridge */ /* synthetic */ boolean equals(@tv1 Object obj) {
        return super.equals(obj);
    }

    public ll7<C> intersection(u6d<C> other) {
        qrg qrgVarCreate = qrg.create(this);
        qrgVarCreate.removeAll(other.complement());
        return copyOf(qrgVarCreate);
    }

    @Override // defpackage.g4, defpackage.u6d
    public boolean intersects(p6d<C> otherRange) {
        int iBinarySearch = y8f.binarySearch(this.a, new jl7(), otherRange.a, wqb.natural(), y8f.c.a, y8f.b.b);
        if (iBinarySearch < this.a.size() && this.a.get(iBinarySearch).isConnected(otherRange) && !this.a.get(iBinarySearch).intersection(otherRange).isEmpty()) {
            return true;
        }
        if (iBinarySearch > 0) {
            int i = iBinarySearch - 1;
            if (this.a.get(i).isConnected(otherRange) && !this.a.get(i).intersection(otherRange).isEmpty()) {
                return true;
            }
        }
        return false;
    }

    @Override // defpackage.g4, defpackage.u6d
    public boolean isEmpty() {
        return this.a.isEmpty();
    }

    @Override // defpackage.g4, defpackage.u6d
    @tv1
    public p6d<C> rangeContaining(C value) {
        int iBinarySearch = y8f.binarySearch(this.a, new jl7(), sd3.d(value), wqb.natural(), y8f.c.a, y8f.b.a);
        if (iBinarySearch == -1) {
            return null;
        }
        p6d<C> p6dVar = this.a.get(iBinarySearch);
        if (p6dVar.contains(value)) {
            return p6dVar;
        }
        return null;
    }

    @Override // defpackage.g4, defpackage.u6d
    @ka4("Always throws UnsupportedOperationException")
    @Deprecated
    public void remove(p6d<C> range) {
        throw new UnsupportedOperationException();
    }

    @Override // defpackage.g4, defpackage.u6d
    @ka4("Always throws UnsupportedOperationException")
    @Deprecated
    public void removeAll(u6d<C> other) {
        throw new UnsupportedOperationException();
    }

    @Override // defpackage.u6d
    public p6d<C> span() {
        if (this.a.isEmpty()) {
            throw new NoSuchElementException();
        }
        sd3<C> sd3Var = this.a.get(0).a;
        qk7<p6d<C>> qk7Var = this.a;
        return p6d.b(sd3Var, qk7Var.get(qk7Var.size() - 1).b);
    }

    public ll7<C> union(u6d<C> other) {
        return unionOf(e48.concat(asRanges(), other.asRanges()));
    }

    @i48
    public Object writeReplace() {
        return new f(this.a);
    }

    public static <C extends Comparable> ll7<C> of(p6d<C> range) {
        bqc.checkNotNull(range);
        if (range.isEmpty()) {
            return of();
        }
        return range.equals(p6d.all()) ? b() : new ll7<>(qk7.of(range));
    }

    @Override // defpackage.g4, defpackage.u6d
    @ka4("Always throws UnsupportedOperationException")
    @Deprecated
    public void addAll(Iterable<p6d<C>> other) {
        throw new UnsupportedOperationException();
    }

    @Override // defpackage.u6d
    public ml7<p6d<C>> asDescendingSetOfRanges() {
        return this.a.isEmpty() ? ml7.of() : new ofd(this.a.reverse(), p6d.d().reverse());
    }

    @Override // defpackage.u6d
    public ml7<p6d<C>> asRanges() {
        return this.a.isEmpty() ? ml7.of() : new ofd(this.a, p6d.d());
    }

    @Override // defpackage.u6d
    public ll7<C> complement() {
        ll7<C> ll7Var = this.b;
        if (ll7Var != null) {
            return ll7Var;
        }
        if (this.a.isEmpty()) {
            ll7<C> ll7VarB = b();
            this.b = ll7VarB;
            return ll7VarB;
        }
        if (this.a.size() == 1 && this.a.get(0).equals(p6d.all())) {
            ll7<C> ll7VarOf = of();
            this.b = ll7VarOf;
            return ll7VarOf;
        }
        ll7<C> ll7Var2 = new ll7<>(new e(), this);
        this.b = ll7Var2;
        return ll7Var2;
    }

    @Override // defpackage.g4, defpackage.u6d
    public /* bridge */ /* synthetic */ boolean enclosesAll(Iterable ranges) {
        return super.enclosesAll(ranges);
    }

    @Override // defpackage.g4, defpackage.u6d
    @ka4("Always throws UnsupportedOperationException")
    @Deprecated
    public void removeAll(Iterable<p6d<C>> other) {
        throw new UnsupportedOperationException();
    }

    @Override // defpackage.u6d
    public ll7<C> subRangeSet(p6d<C> range) {
        if (!isEmpty()) {
            p6d<C> p6dVarSpan = span();
            if (range.encloses(p6dVarSpan)) {
                return this;
            }
            if (range.isConnected(p6dVarSpan)) {
                return new ll7<>(intersectRanges(range));
            }
        }
        return of();
    }

    private ll7(qk7<p6d<C>> ranges, ll7<C> complement) {
        this.a = ranges;
        this.b = complement;
    }

    public static <C extends Comparable<?>> ll7<C> copyOf(Iterable<p6d<C>> ranges) {
        return new d().addAll(ranges).build();
    }
}
