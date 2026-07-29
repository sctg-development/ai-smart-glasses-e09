package defpackage;

import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.Serializable;
import java.lang.Comparable;
import java.util.NoSuchElementException;
import java.util.Set;
import okhttp3.HttpUrl;

/* JADX INFO: loaded from: classes5.dex */
@d17(emulated = true)
@np4
public final class sr4<C extends Comparable> extends ty2<C> {

    @g17
    @i48
    public static final class b<C extends Comparable> implements Serializable {
        private static final long serialVersionUID = 0;
        public final n74<C> a;

        private Object readResolve() {
            return new sr4(this.a);
        }

        private b(n74<C> domain) {
            this.a = domain;
        }
    }

    public sr4(n74<C> domain) {
        super(domain);
    }

    @g17
    @i48
    private void readObject(ObjectInputStream stream) throws InvalidObjectException {
        throw new InvalidObjectException("Use SerializedForm");
    }

    @Override // defpackage.ml7, defpackage.gk7
    public qk7<C> asList() {
        return qk7.of();
    }

    @Override // defpackage.gk7, java.util.AbstractCollection, java.util.Collection
    public boolean contains(@tv1 Object object) {
        return false;
    }

    @Override // defpackage.ml7, java.util.Collection, java.util.Set
    public boolean equals(@tv1 Object object) {
        if (object instanceof Set) {
            return ((Set) object).isEmpty();
        }
        return false;
    }

    @Override // defpackage.ml7, java.util.Collection, java.util.Set
    public int hashCode() {
        return 0;
    }

    @Override // defpackage.ml7
    @g17
    public boolean i() {
        return true;
    }

    @Override // defpackage.bm7
    @g17
    public int indexOf(@tv1 Object target) {
        return -1;
    }

    @Override // defpackage.ty2
    public ty2<C> intersection(ty2<C> other) {
        return this;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean isEmpty() {
        return true;
    }

    @Override // defpackage.gk7
    public boolean isPartialView() {
        return false;
    }

    @Override // defpackage.ty2, defpackage.bm7
    @g17
    public bm7<C> k() {
        return bm7.l(wqb.natural().reverse());
    }

    @Override // defpackage.ty2, defpackage.bm7
    /* JADX INFO: renamed from: r */
    public ty2<C> m(C toElement, boolean inclusive) {
        return this;
    }

    @Override // defpackage.ty2
    public p6d<C> range() {
        throw new NoSuchElementException();
    }

    @Override // defpackage.ty2, defpackage.bm7
    /* JADX INFO: renamed from: s */
    public ty2<C> n(C fromElement, boolean fromInclusive, C toElement, boolean toInclusive) {
        return this;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public int size() {
        return 0;
    }

    @Override // defpackage.ty2, defpackage.bm7
    /* JADX INFO: renamed from: t */
    public ty2<C> o(C fromElement, boolean fromInclusive) {
        return this;
    }

    @Override // defpackage.ty2, java.util.AbstractCollection
    public String toString() {
        return HttpUrl.PATH_SEGMENT_ENCODE_SET_URI;
    }

    @Override // defpackage.ty2, defpackage.bm7, defpackage.ml7, defpackage.gk7
    @g17
    @i48
    public Object writeReplace() {
        return new b(this.F);
    }

    @Override // defpackage.bm7, java.util.NavigableSet
    @g17
    public i3h<C> descendingIterator() {
        return f48.d();
    }

    @Override // defpackage.bm7, java.util.SortedSet
    public C first() {
        throw new NoSuchElementException();
    }

    @Override // defpackage.bm7, defpackage.ml7, defpackage.gk7, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
    public i3h<C> iterator() {
        return f48.d();
    }

    @Override // defpackage.bm7, java.util.SortedSet
    public C last() {
        throw new NoSuchElementException();
    }

    @Override // defpackage.ty2
    public p6d<C> range(oa1 lowerBoundType, oa1 upperBoundType) {
        throw new NoSuchElementException();
    }
}
