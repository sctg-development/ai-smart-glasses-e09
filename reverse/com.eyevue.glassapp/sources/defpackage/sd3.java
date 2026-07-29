package defpackage;

import java.io.Serializable;
import java.lang.Comparable;
import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes5.dex */
@d17
@np4
public abstract class sd3<C extends Comparable> implements Comparable<sd3<C>>, Serializable {
    private static final long serialVersionUID = 0;
    public final C a;

    public static /* synthetic */ class a {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[oa1.values().length];
            a = iArr;
            try {
                iArr[oa1.CLOSED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[oa1.OPEN.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    public static final class b extends sd3<Comparable<?>> {
        public static final b b = new b();
        private static final long serialVersionUID = 0;

        private b() {
            super("");
        }

        private Object readResolve() {
            return b;
        }

        @Override // defpackage.sd3
        public void f(StringBuilder sb) {
            throw new AssertionError();
        }

        @Override // defpackage.sd3
        public void g(StringBuilder sb) {
            sb.append("+∞)");
        }

        @Override // defpackage.sd3
        public Comparable<?> h() {
            throw new IllegalStateException("range unbounded on this side");
        }

        @Override // defpackage.sd3
        public int hashCode() {
            return System.identityHashCode(this);
        }

        @Override // defpackage.sd3
        public Comparable<?> i(n74<Comparable<?>> domain) {
            return domain.maxValue();
        }

        @Override // defpackage.sd3
        public boolean j(Comparable<?> value) {
            return false;
        }

        @Override // defpackage.sd3
        public Comparable<?> k(n74<Comparable<?>> domain) {
            throw new AssertionError();
        }

        @Override // defpackage.sd3
        public oa1 l() {
            throw new AssertionError("this statement should be unreachable");
        }

        @Override // defpackage.sd3
        public oa1 m() {
            throw new IllegalStateException();
        }

        @Override // defpackage.sd3
        public sd3<Comparable<?>> n(oa1 boundType, n74<Comparable<?>> domain) {
            throw new AssertionError("this statement should be unreachable");
        }

        @Override // defpackage.sd3
        public sd3<Comparable<?>> o(oa1 boundType, n74<Comparable<?>> domain) {
            throw new IllegalStateException();
        }

        public String toString() {
            return "+∞";
        }

        @Override // defpackage.sd3, java.lang.Comparable
        public int compareTo(sd3<Comparable<?>> o) {
            return o == this ? 0 : 1;
        }
    }

    public static final class c<C extends Comparable> extends sd3<C> {
        private static final long serialVersionUID = 0;

        public c(C endpoint) {
            super((Comparable) bqc.checkNotNull(endpoint));
        }

        @Override // defpackage.sd3, java.lang.Comparable
        public /* bridge */ /* synthetic */ int compareTo(Object that) {
            return super.compareTo((sd3) that);
        }

        @Override // defpackage.sd3
        public sd3<C> e(n74<C> domain) {
            Comparable comparableK = k(domain);
            return comparableK != null ? sd3.d(comparableK) : sd3.a();
        }

        @Override // defpackage.sd3
        public void f(StringBuilder sb) {
            sb.append('(');
            sb.append(this.a);
        }

        @Override // defpackage.sd3
        public void g(StringBuilder sb) {
            sb.append(this.a);
            sb.append(g2.l);
        }

        @Override // defpackage.sd3
        public int hashCode() {
            return ~this.a.hashCode();
        }

        @Override // defpackage.sd3
        public C i(n74<C> domain) {
            return this.a;
        }

        @Override // defpackage.sd3
        public boolean j(C value) {
            return p6d.a(this.a, value) < 0;
        }

        @Override // defpackage.sd3
        @tv1
        public C k(n74<C> n74Var) {
            return (C) n74Var.next(this.a);
        }

        @Override // defpackage.sd3
        public oa1 l() {
            return oa1.OPEN;
        }

        @Override // defpackage.sd3
        public oa1 m() {
            return oa1.CLOSED;
        }

        @Override // defpackage.sd3
        public sd3<C> n(oa1 boundType, n74<C> domain) {
            int i = a.a[boundType.ordinal()];
            if (i == 1) {
                Comparable next = domain.next(this.a);
                return next == null ? sd3.c() : sd3.d(next);
            }
            if (i == 2) {
                return this;
            }
            throw new AssertionError();
        }

        @Override // defpackage.sd3
        public sd3<C> o(oa1 boundType, n74<C> domain) {
            int i = a.a[boundType.ordinal()];
            if (i == 1) {
                return this;
            }
            if (i != 2) {
                throw new AssertionError();
            }
            Comparable next = domain.next(this.a);
            return next == null ? sd3.a() : sd3.d(next);
        }

        public String toString() {
            return rc4.b + this.a + kj1.h;
        }
    }

    public static final class d extends sd3<Comparable<?>> {
        public static final d b = new d();
        private static final long serialVersionUID = 0;

        private d() {
            super("");
        }

        private Object readResolve() {
            return b;
        }

        @Override // defpackage.sd3
        public sd3<Comparable<?>> e(n74<Comparable<?>> domain) {
            try {
                return sd3.d(domain.minValue());
            } catch (NoSuchElementException unused) {
                return this;
            }
        }

        @Override // defpackage.sd3
        public void f(StringBuilder sb) {
            sb.append("(-∞");
        }

        @Override // defpackage.sd3
        public void g(StringBuilder sb) {
            throw new AssertionError();
        }

        @Override // defpackage.sd3
        public Comparable<?> h() {
            throw new IllegalStateException("range unbounded on this side");
        }

        @Override // defpackage.sd3
        public int hashCode() {
            return System.identityHashCode(this);
        }

        @Override // defpackage.sd3
        public Comparable<?> i(n74<Comparable<?>> domain) {
            throw new AssertionError();
        }

        @Override // defpackage.sd3
        public boolean j(Comparable<?> value) {
            return true;
        }

        @Override // defpackage.sd3
        public Comparable<?> k(n74<Comparable<?>> domain) {
            return domain.minValue();
        }

        @Override // defpackage.sd3
        public oa1 l() {
            throw new IllegalStateException();
        }

        @Override // defpackage.sd3
        public oa1 m() {
            throw new AssertionError("this statement should be unreachable");
        }

        @Override // defpackage.sd3
        public sd3<Comparable<?>> n(oa1 boundType, n74<Comparable<?>> domain) {
            throw new IllegalStateException();
        }

        @Override // defpackage.sd3
        public sd3<Comparable<?>> o(oa1 boundType, n74<Comparable<?>> domain) {
            throw new AssertionError("this statement should be unreachable");
        }

        public String toString() {
            return "-∞";
        }

        @Override // defpackage.sd3, java.lang.Comparable
        public int compareTo(sd3<Comparable<?>> o) {
            return o == this ? 0 : -1;
        }
    }

    public static final class e<C extends Comparable> extends sd3<C> {
        private static final long serialVersionUID = 0;

        public e(C endpoint) {
            super((Comparable) bqc.checkNotNull(endpoint));
        }

        @Override // defpackage.sd3, java.lang.Comparable
        public /* bridge */ /* synthetic */ int compareTo(Object that) {
            return super.compareTo((sd3) that);
        }

        @Override // defpackage.sd3
        public void f(StringBuilder sb) {
            sb.append(g2.k);
            sb.append(this.a);
        }

        @Override // defpackage.sd3
        public void g(StringBuilder sb) {
            sb.append(this.a);
            sb.append(')');
        }

        @Override // defpackage.sd3
        public int hashCode() {
            return this.a.hashCode();
        }

        @Override // defpackage.sd3
        @tv1
        public C i(n74<C> n74Var) {
            return (C) n74Var.previous(this.a);
        }

        @Override // defpackage.sd3
        public boolean j(C value) {
            return p6d.a(this.a, value) <= 0;
        }

        @Override // defpackage.sd3
        public C k(n74<C> domain) {
            return this.a;
        }

        @Override // defpackage.sd3
        public oa1 l() {
            return oa1.CLOSED;
        }

        @Override // defpackage.sd3
        public oa1 m() {
            return oa1.OPEN;
        }

        @Override // defpackage.sd3
        public sd3<C> n(oa1 boundType, n74<C> domain) {
            int i = a.a[boundType.ordinal()];
            if (i == 1) {
                return this;
            }
            if (i != 2) {
                throw new AssertionError();
            }
            Comparable comparablePrevious = domain.previous(this.a);
            return comparablePrevious == null ? sd3.c() : new c(comparablePrevious);
        }

        @Override // defpackage.sd3
        public sd3<C> o(oa1 boundType, n74<C> domain) {
            int i = a.a[boundType.ordinal()];
            if (i == 1) {
                Comparable comparablePrevious = domain.previous(this.a);
                return comparablePrevious == null ? sd3.a() : new c(comparablePrevious);
            }
            if (i == 2) {
                return this;
            }
            throw new AssertionError();
        }

        public String toString() {
            return kj1.h + this.a + rc4.b;
        }
    }

    public sd3(C endpoint) {
        this.a = endpoint;
    }

    public static <C extends Comparable> sd3<C> a() {
        return b.b;
    }

    public static <C extends Comparable> sd3<C> b(C endpoint) {
        return new c(endpoint);
    }

    public static <C extends Comparable> sd3<C> c() {
        return d.b;
    }

    public static <C extends Comparable> sd3<C> d(C endpoint) {
        return new e(endpoint);
    }

    public sd3<C> e(n74<C> domain) {
        return this;
    }

    public boolean equals(@tv1 Object obj) {
        if (!(obj instanceof sd3)) {
            return false;
        }
        try {
            return compareTo((sd3) obj) == 0;
        } catch (ClassCastException unused) {
            return false;
        }
    }

    public abstract void f(StringBuilder sb);

    public abstract void g(StringBuilder sb);

    public C h() {
        return this.a;
    }

    public abstract int hashCode();

    @tv1
    public abstract C i(n74<C> domain);

    public abstract boolean j(C value);

    @tv1
    public abstract C k(n74<C> domain);

    public abstract oa1 l();

    public abstract oa1 m();

    public abstract sd3<C> n(oa1 boundType, n74<C> domain);

    public abstract sd3<C> o(oa1 boundType, n74<C> domain);

    @Override // java.lang.Comparable
    public int compareTo(sd3<C> that) {
        if (that == c()) {
            return 1;
        }
        if (that == a()) {
            return -1;
        }
        int iA = p6d.a(this.a, that.a);
        return iA != 0 ? iA : Boolean.compare(this instanceof c, that instanceof c);
    }
}
