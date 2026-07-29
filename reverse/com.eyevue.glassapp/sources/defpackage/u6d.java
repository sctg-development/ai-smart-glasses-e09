package defpackage;

import java.lang.Comparable;
import java.util.Set;

/* JADX INFO: loaded from: classes5.dex */
@g17
@ma4("Use ImmutableRangeSet or TreeRangeSet")
@np4
public interface u6d<C extends Comparable> {
    void add(p6d<C> range);

    void addAll(Iterable<p6d<C>> ranges);

    void addAll(u6d<C> other);

    Set<p6d<C>> asDescendingSetOfRanges();

    Set<p6d<C>> asRanges();

    void clear();

    u6d<C> complement();

    boolean contains(C value);

    boolean encloses(p6d<C> otherRange);

    boolean enclosesAll(Iterable<p6d<C>> other);

    boolean enclosesAll(u6d<C> other);

    boolean equals(@tv1 Object obj);

    int hashCode();

    boolean intersects(p6d<C> otherRange);

    boolean isEmpty();

    @tv1
    p6d<C> rangeContaining(C value);

    void remove(p6d<C> range);

    void removeAll(Iterable<p6d<C>> ranges);

    void removeAll(u6d<C> other);

    p6d<C> span();

    u6d<C> subRangeSet(p6d<C> view);

    String toString();
}
