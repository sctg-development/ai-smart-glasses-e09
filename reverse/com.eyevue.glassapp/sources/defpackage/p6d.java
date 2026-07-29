package defpackage;

import java.io.Serializable;
import java.lang.Comparable;
import java.util.Comparator;
import java.util.Iterator;
import java.util.SortedSet;

/* JADX INFO: loaded from: classes5.dex */
@d17
@zj7(containerOf = {"C"})
@np4
public final class p6d<C extends Comparable> extends r6d implements rqc<C>, Serializable {
    public static final p6d<Comparable> c = new p6d<>(sd3.c(), sd3.a());
    private static final long serialVersionUID = 0;
    public final sd3<C> a;
    public final sd3<C> b;

    public static /* synthetic */ class a {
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

    public static class b extends wqb<p6d<?>> implements Serializable {
        public static final wqb<?> c = new b();
        private static final long serialVersionUID = 0;

        private b() {
        }

        @Override // defpackage.wqb, java.util.Comparator
        public int compare(p6d<?> left, p6d<?> right) {
            return ld2.start().compare(left.a, right.a).compare(left.b, right.b).result();
        }
    }

    private p6d(sd3<C> lowerBound, sd3<C> upperBound) {
        this.a = (sd3) bqc.checkNotNull(lowerBound);
        this.b = (sd3) bqc.checkNotNull(upperBound);
        if (lowerBound.compareTo((sd3) upperBound) > 0 || lowerBound == sd3.a() || upperBound == sd3.c()) {
            throw new IllegalArgumentException("Invalid range: " + toString(lowerBound, upperBound));
        }
    }

    public static int a(Comparable left, Comparable right) {
        return left.compareTo(right);
    }

    public static <C extends Comparable<?>> p6d<C> all() {
        return (p6d<C>) c;
    }

    public static <C extends Comparable<?>> p6d<C> atLeast(C endpoint) {
        return b(sd3.d(endpoint), sd3.a());
    }

    public static <C extends Comparable<?>> p6d<C> atMost(C endpoint) {
        return b(sd3.c(), sd3.b(endpoint));
    }

    public static <C extends Comparable<?>> p6d<C> b(sd3<C> lowerBound, sd3<C> upperBound) {
        return new p6d<>(lowerBound, upperBound);
    }

    public static <C extends Comparable<?>> p6d<C> closed(C lower, C upper) {
        return b(sd3.d(lower), sd3.b(upper));
    }

    public static <C extends Comparable<?>> p6d<C> closedOpen(C lower, C upper) {
        return b(sd3.d(lower), sd3.d(upper));
    }

    public static <C extends Comparable<?>> wqb<p6d<C>> d() {
        return (wqb<p6d<C>>) b.c;
    }

    public static <C extends Comparable<?>> p6d<C> downTo(C endpoint, oa1 boundType) {
        int i = a.a[boundType.ordinal()];
        if (i == 1) {
            return greaterThan(endpoint);
        }
        if (i == 2) {
            return atLeast(endpoint);
        }
        throw new AssertionError();
    }

    public static <C extends Comparable<?>> p6d<C> encloseAll(Iterable<C> values) {
        bqc.checkNotNull(values);
        if (values instanceof SortedSet) {
            SortedSet sortedSet = (SortedSet) values;
            Comparator comparator = sortedSet.comparator();
            if (wqb.natural().equals(comparator) || comparator == null) {
                return closed((Comparable) sortedSet.first(), (Comparable) sortedSet.last());
            }
        }
        Iterator<C> it = values.iterator();
        Comparable comparable = (Comparable) bqc.checkNotNull(it.next());
        Comparable comparable2 = comparable;
        while (it.hasNext()) {
            Comparable comparable3 = (Comparable) bqc.checkNotNull(it.next());
            comparable = (Comparable) wqb.natural().min(comparable, comparable3);
            comparable2 = (Comparable) wqb.natural().max(comparable2, comparable3);
        }
        return closed(comparable, comparable2);
    }

    public static <C extends Comparable<?>> p6d<C> greaterThan(C endpoint) {
        return b(sd3.b(endpoint), sd3.a());
    }

    public static <C extends Comparable<?>> p6d<C> lessThan(C endpoint) {
        return b(sd3.c(), sd3.d(endpoint));
    }

    public static <C extends Comparable<?>> p6d<C> open(C lower, C upper) {
        return b(sd3.b(lower), sd3.d(upper));
    }

    public static <C extends Comparable<?>> p6d<C> openClosed(C lower, C upper) {
        return b(sd3.b(lower), sd3.b(upper));
    }

    public static <C extends Comparable<?>> p6d<C> range(C lower, oa1 lowerType, C upper, oa1 upperType) {
        bqc.checkNotNull(lowerType);
        bqc.checkNotNull(upperType);
        oa1 oa1Var = oa1.OPEN;
        return b(lowerType == oa1Var ? sd3.b(lower) : sd3.d(lower), upperType == oa1Var ? sd3.d(upper) : sd3.b(upper));
    }

    public static <C extends Comparable<?>> p6d<C> singleton(C value) {
        return closed(value, value);
    }

    public static <C extends Comparable<?>> p6d<C> upTo(C endpoint, oa1 boundType) {
        int i = a.a[boundType.ordinal()];
        if (i == 1) {
            return lessThan(endpoint);
        }
        if (i == 2) {
            return atMost(endpoint);
        }
        throw new AssertionError();
    }

    public sd3<C> c() {
        return this.a;
    }

    public p6d<C> canonical(n74<C> domain) {
        bqc.checkNotNull(domain);
        sd3<C> sd3VarE = this.a.e(domain);
        sd3<C> sd3VarE2 = this.b.e(domain);
        return (sd3VarE == this.a && sd3VarE2 == this.b) ? this : b(sd3VarE, sd3VarE2);
    }

    public boolean contains(C value) {
        bqc.checkNotNull(value);
        return this.a.j(value) && !this.b.j(value);
    }

    public boolean containsAll(Iterable<? extends C> values) {
        if (e48.isEmpty(values)) {
            return true;
        }
        if (values instanceof SortedSet) {
            SortedSet sortedSet = (SortedSet) values;
            Comparator comparator = sortedSet.comparator();
            if (wqb.natural().equals(comparator) || comparator == null) {
                return contains((Comparable) sortedSet.first()) && contains((Comparable) sortedSet.last());
            }
        }
        Iterator<? extends C> it = values.iterator();
        while (it.hasNext()) {
            if (!contains(it.next())) {
                return false;
            }
        }
        return true;
    }

    public sd3<C> e() {
        return this.b;
    }

    public boolean encloses(p6d<C> other) {
        return this.a.compareTo((sd3) other.a) <= 0 && this.b.compareTo((sd3) other.b) >= 0;
    }

    @Override // defpackage.rqc
    public boolean equals(@tv1 Object object) {
        if (!(object instanceof p6d)) {
            return false;
        }
        p6d p6dVar = (p6d) object;
        return this.a.equals(p6dVar.a) && this.b.equals(p6dVar.b);
    }

    public p6d<C> gap(p6d<C> otherRange) {
        if (this.a.compareTo((sd3) otherRange.b) >= 0 || otherRange.a.compareTo((sd3) this.b) >= 0) {
            boolean z = this.a.compareTo((sd3) otherRange.a) < 0;
            p6d<C> p6dVar = z ? this : otherRange;
            if (!z) {
                otherRange = this;
            }
            return b(p6dVar.b, otherRange.a);
        }
        throw new IllegalArgumentException("Ranges have a nonempty intersection: " + this + ", " + otherRange);
    }

    public boolean hasLowerBound() {
        return this.a != sd3.c();
    }

    public boolean hasUpperBound() {
        return this.b != sd3.a();
    }

    public int hashCode() {
        return (this.a.hashCode() * 31) + this.b.hashCode();
    }

    public p6d<C> intersection(p6d<C> connectedRange) {
        int iCompareTo = this.a.compareTo((sd3) connectedRange.a);
        int iCompareTo2 = this.b.compareTo((sd3) connectedRange.b);
        if (iCompareTo >= 0 && iCompareTo2 <= 0) {
            return this;
        }
        if (iCompareTo <= 0 && iCompareTo2 >= 0) {
            return connectedRange;
        }
        sd3<C> sd3Var = iCompareTo >= 0 ? this.a : connectedRange.a;
        sd3<C> sd3Var2 = iCompareTo2 <= 0 ? this.b : connectedRange.b;
        bqc.checkArgument(sd3Var.compareTo((sd3) sd3Var2) <= 0, "intersection is undefined for disconnected ranges %s and %s", this, connectedRange);
        return b(sd3Var, sd3Var2);
    }

    public boolean isConnected(p6d<C> other) {
        return this.a.compareTo((sd3) other.b) <= 0 && other.a.compareTo((sd3) this.b) <= 0;
    }

    public boolean isEmpty() {
        return this.a.equals(this.b);
    }

    public oa1 lowerBoundType() {
        return this.a.l();
    }

    public C lowerEndpoint() {
        return (C) this.a.h();
    }

    public Object readResolve() {
        return equals(c) ? all() : this;
    }

    public p6d<C> span(p6d<C> other) {
        int iCompareTo = this.a.compareTo((sd3) other.a);
        int iCompareTo2 = this.b.compareTo((sd3) other.b);
        if (iCompareTo <= 0 && iCompareTo2 >= 0) {
            return this;
        }
        if (iCompareTo < 0 || iCompareTo2 > 0) {
            return b(iCompareTo <= 0 ? this.a : other.a, iCompareTo2 >= 0 ? this.b : other.b);
        }
        return other;
    }

    public String toString() {
        return toString(this.a, this.b);
    }

    public oa1 upperBoundType() {
        return this.b.m();
    }

    public C upperEndpoint() {
        return (C) this.b.h();
    }

    private static String toString(sd3<?> lowerBound, sd3<?> upperBound) {
        StringBuilder sb = new StringBuilder(16);
        lowerBound.f(sb);
        sb.append("..");
        upperBound.g(sb);
        return sb.toString();
    }

    @Override // defpackage.rqc
    @Deprecated
    public boolean apply(C input) {
        return contains(input);
    }
}
