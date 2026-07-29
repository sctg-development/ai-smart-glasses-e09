package defpackage;

/* JADX INFO: loaded from: classes5.dex */
@g17
@np4
public final class e04<E> extends bm7<E> {
    public final bm7<E> F;

    public e04(bm7<E> forward) {
        super(wqb.from(forward.comparator()).reverse());
        this.F = forward;
    }

    @Override // defpackage.bm7, java.util.NavigableSet
    @tv1
    public E ceiling(E element) {
        return this.F.floor(element);
    }

    @Override // defpackage.gk7, java.util.AbstractCollection, java.util.Collection
    public boolean contains(@tv1 Object object) {
        return this.F.contains(object);
    }

    @Override // defpackage.bm7, java.util.NavigableSet
    @tv1
    public E floor(E element) {
        return this.F.ceiling(element);
    }

    @Override // defpackage.bm7, java.util.NavigableSet
    @tv1
    public E higher(E element) {
        return this.F.lower(element);
    }

    @Override // defpackage.bm7
    public int indexOf(@tv1 Object target) {
        int iIndexOf = this.F.indexOf(target);
        return iIndexOf == -1 ? iIndexOf : (size() - 1) - iIndexOf;
    }

    @Override // defpackage.gk7
    public boolean isPartialView() {
        return this.F.isPartialView();
    }

    @Override // defpackage.bm7
    @g17("NavigableSet")
    public bm7<E> k() {
        throw new AssertionError("should never be called");
    }

    @Override // defpackage.bm7, java.util.NavigableSet
    @tv1
    public E lower(E element) {
        return this.F.higher(element);
    }

    @Override // defpackage.bm7
    public bm7<E> m(E toElement, boolean inclusive) {
        return this.F.tailSet((Object) toElement, inclusive).descendingSet();
    }

    @Override // defpackage.bm7
    public bm7<E> n(E fromElement, boolean fromInclusive, E toElement, boolean toInclusive) {
        return this.F.subSet((Object) toElement, toInclusive, (Object) fromElement, fromInclusive).descendingSet();
    }

    @Override // defpackage.bm7
    public bm7<E> o(E fromElement, boolean inclusive) {
        return this.F.headSet((Object) fromElement, inclusive).descendingSet();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public int size() {
        return this.F.size();
    }

    @Override // defpackage.bm7, defpackage.ml7, defpackage.gk7
    @i48
    public Object writeReplace() {
        return super.writeReplace();
    }

    @Override // defpackage.bm7, java.util.NavigableSet
    @g17("NavigableSet")
    public i3h<E> descendingIterator() {
        return this.F.iterator();
    }

    @Override // defpackage.bm7, java.util.NavigableSet
    @g17("NavigableSet")
    public bm7<E> descendingSet() {
        return this.F;
    }

    @Override // defpackage.bm7, defpackage.ml7, defpackage.gk7, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
    public i3h<E> iterator() {
        return this.F.descendingIterator();
    }
}
