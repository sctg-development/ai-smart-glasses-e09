package defpackage;

import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.Serializable;
import java.lang.Comparable;
import java.util.Collection;
import java.util.Objects;

/* JADX INFO: loaded from: classes5.dex */
@d17(emulated = true)
@np4
public final class gfd<C extends Comparable> extends ty2<C> {
    private static final long serialVersionUID = 0;
    public final p6d<C> H;

    public class a extends o4<C> {
        public final C b;

        public a(Comparable comparable) {
            super(comparable);
            this.b = (C) gfd.this.last();
        }

        @Override // defpackage.o4
        @tv1
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public C a(C c) {
            if (gfd.equalsOrThrow(c, this.b)) {
                return null;
            }
            return (C) gfd.this.F.next(c);
        }
    }

    public class b extends o4<C> {
        public final C b;

        public b(Comparable comparable) {
            super(comparable);
            this.b = (C) gfd.this.first();
        }

        @Override // defpackage.o4
        @tv1
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public C a(C c) {
            if (gfd.equalsOrThrow(c, this.b)) {
                return null;
            }
            return (C) gfd.this.F.previous(c);
        }
    }

    public class c extends ck7<C> {
        public c() {
        }

        @Override // defpackage.ck7
        /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
        public bm7<C> h() {
            return gfd.this;
        }

        @Override // defpackage.ck7, defpackage.qk7, defpackage.gk7
        @g17
        @i48
        public Object writeReplace() {
            return super.writeReplace();
        }

        @Override // java.util.List
        public C get(int i) {
            bqc.checkElementIndex(i, size());
            gfd gfdVar = gfd.this;
            return (C) gfdVar.F.a(gfdVar.first(), i);
        }
    }

    @g17
    @i48
    public static final class d<C extends Comparable> implements Serializable {
        public final p6d<C> a;
        public final n74<C> b;

        public /* synthetic */ d(p6d p6dVar, n74 n74Var, a aVar) {
            this(p6dVar, n74Var);
        }

        private Object readResolve() {
            return new gfd(this.a, this.b);
        }

        private d(p6d<C> range, n74<C> domain) {
            this.a = range;
            this.b = domain;
        }
    }

    public gfd(p6d<C> range, n74<C> domain) {
        super(domain);
        this.H = range;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static boolean equalsOrThrow(Comparable<?> left, @tv1 Comparable<?> right) {
        return right != null && p6d.a(left, right) == 0;
    }

    private ty2<C> intersectionInCurrentDomain(p6d<C> other) {
        return this.H.isConnected(other) ? ty2.create(this.H.intersection(other), this.F) : new sr4(this.F);
    }

    @g17
    @i48
    private void readObject(ObjectInputStream stream) throws InvalidObjectException {
        throw new InvalidObjectException("Use SerializedForm");
    }

    @Override // defpackage.gk7, java.util.AbstractCollection, java.util.Collection
    public boolean contains(@tv1 Object object) {
        if (object == null) {
            return false;
        }
        try {
            return this.H.contains((Comparable) object);
        } catch (ClassCastException unused) {
            return false;
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean containsAll(Collection<?> targets) {
        return p82.b(this, targets);
    }

    @Override // defpackage.ml7, java.util.Collection, java.util.Set
    public boolean equals(@tv1 Object object) {
        if (object == this) {
            return true;
        }
        if (object instanceof gfd) {
            gfd gfdVar = (gfd) object;
            if (this.F.equals(gfdVar.F)) {
                return first().equals(gfdVar.first()) && last().equals(gfdVar.last());
            }
        }
        return super.equals(object);
    }

    @Override // defpackage.ml7
    public qk7<C> h() {
        return this.F.a ? new c() : super.h();
    }

    @Override // defpackage.ml7, java.util.Collection, java.util.Set
    public int hashCode() {
        return sne.b(this);
    }

    @Override // defpackage.bm7
    @g17
    public int indexOf(@tv1 Object target) {
        if (!contains(target)) {
            return -1;
        }
        Objects.requireNonNull(target);
        return (int) this.F.distance(first(), (Comparable) target);
    }

    @Override // defpackage.ty2
    public ty2<C> intersection(ty2<C> other) {
        bqc.checkNotNull(other);
        bqc.checkArgument(this.F.equals(other.F));
        if (other.isEmpty()) {
            return other;
        }
        Comparable comparable = (Comparable) wqb.natural().max(first(), other.first());
        Comparable comparable2 = (Comparable) wqb.natural().min(last(), other.last());
        return comparable.compareTo(comparable2) <= 0 ? ty2.create(p6d.closed(comparable, comparable2), this.F) : new sr4(this.F);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean isEmpty() {
        return false;
    }

    @Override // defpackage.gk7
    public boolean isPartialView() {
        return false;
    }

    @Override // defpackage.ty2, defpackage.bm7
    /* JADX INFO: renamed from: r */
    public ty2<C> m(C toElement, boolean inclusive) {
        return intersectionInCurrentDomain(p6d.upTo(toElement, oa1.a(inclusive)));
    }

    @Override // defpackage.ty2
    public p6d<C> range() {
        oa1 oa1Var = oa1.CLOSED;
        return range(oa1Var, oa1Var);
    }

    @Override // defpackage.ty2, defpackage.bm7
    /* JADX INFO: renamed from: s */
    public ty2<C> n(C fromElement, boolean fromInclusive, C toElement, boolean toInclusive) {
        return (fromElement.compareTo(toElement) != 0 || fromInclusive || toInclusive) ? intersectionInCurrentDomain(p6d.range(fromElement, oa1.a(fromInclusive), toElement, oa1.a(toInclusive))) : new sr4(this.F);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public int size() {
        long jDistance = this.F.distance(first(), last());
        if (jDistance >= 2147483647L) {
            return Integer.MAX_VALUE;
        }
        return ((int) jDistance) + 1;
    }

    @Override // defpackage.ty2, defpackage.bm7
    /* JADX INFO: renamed from: t */
    public ty2<C> o(C fromElement, boolean inclusive) {
        return intersectionInCurrentDomain(p6d.downTo(fromElement, oa1.a(inclusive)));
    }

    @Override // defpackage.ty2, defpackage.bm7, defpackage.ml7, defpackage.gk7
    @g17
    @i48
    public Object writeReplace() {
        return new d(this.H, this.F, null);
    }

    @Override // defpackage.bm7, java.util.NavigableSet
    @g17
    public i3h<C> descendingIterator() {
        return new b(last());
    }

    @Override // defpackage.bm7, java.util.SortedSet
    public C first() {
        Comparable comparableK = this.H.a.k(this.F);
        Objects.requireNonNull(comparableK);
        return (C) comparableK;
    }

    @Override // defpackage.bm7, defpackage.ml7, defpackage.gk7, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
    public i3h<C> iterator() {
        return new a(first());
    }

    @Override // defpackage.bm7, java.util.SortedSet
    public C last() {
        Comparable comparableI = this.H.b.i(this.F);
        Objects.requireNonNull(comparableI);
        return (C) comparableI;
    }

    @Override // defpackage.ty2
    public p6d<C> range(oa1 lowerBoundType, oa1 upperBoundType) {
        return p6d.b(this.H.a.n(lowerBoundType, this.F), this.H.b.o(upperBoundType, this.F));
    }
}
