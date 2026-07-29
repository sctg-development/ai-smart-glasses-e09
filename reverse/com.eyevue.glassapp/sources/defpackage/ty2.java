package defpackage;

import java.lang.Comparable;
import java.util.NoSuchElementException;
import java.util.Objects;

/* JADX INFO: loaded from: classes5.dex */
@d17(emulated = true)
@np4
public abstract class ty2<C extends Comparable> extends bm7<C> {
    public final n74<C> F;

    public ty2(n74<C> domain) {
        super(wqb.natural());
        this.F = domain;
    }

    @ka4("Always throws UnsupportedOperationException")
    @Deprecated
    public static <E> bm7.a<E> builder() {
        throw new UnsupportedOperationException();
    }

    public static ty2<Integer> closed(int lower, int upper) {
        return create(p6d.closed(Integer.valueOf(lower), Integer.valueOf(upper)), n74.integers());
    }

    public static ty2<Integer> closedOpen(int lower, int upper) {
        return create(p6d.closedOpen(Integer.valueOf(lower), Integer.valueOf(upper)), n74.integers());
    }

    public static <C extends Comparable> ty2<C> create(p6d<C> range, n74<C> domain) {
        bqc.checkNotNull(range);
        bqc.checkNotNull(domain);
        try {
            p6d<C> p6dVarIntersection = !range.hasLowerBound() ? range.intersection(p6d.atLeast(domain.minValue())) : range;
            if (!range.hasUpperBound()) {
                p6dVarIntersection = p6dVarIntersection.intersection(p6d.atMost(domain.maxValue()));
            }
            if (!p6dVarIntersection.isEmpty()) {
                Comparable comparableK = range.a.k(domain);
                Objects.requireNonNull(comparableK);
                Comparable comparableI = range.b.i(domain);
                Objects.requireNonNull(comparableI);
                if (p6d.a(comparableK, comparableI) <= 0) {
                    return new gfd(p6dVarIntersection, domain);
                }
            }
            return new sr4(domain);
        } catch (NoSuchElementException e) {
            throw new IllegalArgumentException(e);
        }
    }

    public abstract ty2<C> intersection(ty2<C> other);

    @Override // defpackage.bm7
    @g17
    public bm7<C> k() {
        return new e04(this);
    }

    @Override // defpackage.bm7
    /* JADX INFO: renamed from: r, reason: merged with bridge method [inline-methods] */
    public abstract ty2<C> m(C toElement, boolean inclusive);

    public abstract p6d<C> range();

    public abstract p6d<C> range(oa1 lowerBoundType, oa1 upperBoundType);

    @Override // defpackage.bm7
    /* JADX INFO: renamed from: s, reason: merged with bridge method [inline-methods] */
    public abstract ty2<C> n(C fromElement, boolean fromInclusive, C toElement, boolean toInclusive);

    @Override // defpackage.bm7
    /* JADX INFO: renamed from: t, reason: merged with bridge method [inline-methods] */
    public abstract ty2<C> o(C fromElement, boolean inclusive);

    @Override // java.util.AbstractCollection
    public String toString() {
        return range().toString();
    }

    @Override // defpackage.bm7, defpackage.ml7, defpackage.gk7
    @g17
    @i48
    public Object writeReplace() {
        return super.writeReplace();
    }

    public static ty2<Long> closed(long lower, long upper) {
        return create(p6d.closed(Long.valueOf(lower), Long.valueOf(upper)), n74.longs());
    }

    public static ty2<Long> closedOpen(long lower, long upper) {
        return create(p6d.closedOpen(Long.valueOf(lower), Long.valueOf(upper)), n74.longs());
    }

    @Override // defpackage.bm7, java.util.NavigableSet, java.util.SortedSet
    public ty2<C> headSet(C toElement) {
        return m((Comparable) bqc.checkNotNull(toElement), false);
    }

    @Override // defpackage.bm7, java.util.NavigableSet, java.util.SortedSet
    public ty2<C> subSet(C fromElement, C toElement) {
        bqc.checkNotNull(fromElement);
        bqc.checkNotNull(toElement);
        bqc.checkArgument(comparator().compare(fromElement, toElement) <= 0);
        return n(fromElement, true, toElement, false);
    }

    @Override // defpackage.bm7, java.util.NavigableSet, java.util.SortedSet
    public ty2<C> tailSet(C fromElement) {
        return o((Comparable) bqc.checkNotNull(fromElement), true);
    }

    @Override // defpackage.bm7, java.util.NavigableSet
    @g17
    public ty2<C> headSet(C toElement, boolean inclusive) {
        return m((Comparable) bqc.checkNotNull(toElement), inclusive);
    }

    @Override // defpackage.bm7, java.util.NavigableSet
    @g17
    public ty2<C> tailSet(C fromElement, boolean inclusive) {
        return o((Comparable) bqc.checkNotNull(fromElement), inclusive);
    }

    @Override // defpackage.bm7, java.util.NavigableSet
    @g17
    public ty2<C> subSet(C fromElement, boolean fromInclusive, C toElement, boolean toInclusive) {
        bqc.checkNotNull(fromElement);
        bqc.checkNotNull(toElement);
        bqc.checkArgument(comparator().compare(fromElement, toElement) <= 0);
        return n(fromElement, fromInclusive, toElement, toInclusive);
    }
}
