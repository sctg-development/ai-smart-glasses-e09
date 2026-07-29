package defpackage;

import java.lang.Comparable;
import java.util.Iterator;

/* JADX INFO: loaded from: classes5.dex */
@g17
@np4
public abstract class g4<C extends Comparable> implements u6d<C> {
    @Override // defpackage.u6d
    public void add(p6d<C> range) {
        throw new UnsupportedOperationException();
    }

    @Override // defpackage.u6d
    public void addAll(u6d<C> other) {
        addAll(other.asRanges());
    }

    @Override // defpackage.u6d
    public void clear() {
        remove(p6d.all());
    }

    @Override // defpackage.u6d
    public boolean contains(C value) {
        return rangeContaining(value) != null;
    }

    @Override // defpackage.u6d
    public abstract boolean encloses(p6d<C> otherRange);

    @Override // defpackage.u6d
    public boolean enclosesAll(u6d<C> other) {
        return enclosesAll(other.asRanges());
    }

    @Override // defpackage.u6d
    public boolean equals(@tv1 Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof u6d) {
            return asRanges().equals(((u6d) obj).asRanges());
        }
        return false;
    }

    @Override // defpackage.u6d
    public final int hashCode() {
        return asRanges().hashCode();
    }

    @Override // defpackage.u6d
    public boolean intersects(p6d<C> otherRange) {
        return !subRangeSet(otherRange).isEmpty();
    }

    @Override // defpackage.u6d
    public boolean isEmpty() {
        return asRanges().isEmpty();
    }

    @Override // defpackage.u6d
    @tv1
    public abstract p6d<C> rangeContaining(C value);

    @Override // defpackage.u6d
    public void remove(p6d<C> range) {
        throw new UnsupportedOperationException();
    }

    @Override // defpackage.u6d
    public void removeAll(u6d<C> other) {
        removeAll(other.asRanges());
    }

    @Override // defpackage.u6d
    public final String toString() {
        return asRanges().toString();
    }

    @Override // defpackage.u6d
    public void addAll(Iterable<p6d<C>> ranges) {
        Iterator<p6d<C>> it = ranges.iterator();
        while (it.hasNext()) {
            add(it.next());
        }
    }

    @Override // defpackage.u6d
    public boolean enclosesAll(Iterable<p6d<C>> ranges) {
        Iterator<p6d<C>> it = ranges.iterator();
        while (it.hasNext()) {
            if (!encloses(it.next())) {
                return false;
            }
        }
        return true;
    }

    @Override // defpackage.u6d
    public void removeAll(Iterable<p6d<C>> ranges) {
        Iterator<p6d<C>> it = ranges.iterator();
        while (it.hasNext()) {
            remove(it.next());
        }
    }
}
