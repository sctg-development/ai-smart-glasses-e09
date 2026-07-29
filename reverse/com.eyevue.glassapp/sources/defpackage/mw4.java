package defpackage;

import java.io.Serializable;

/* JADX INFO: loaded from: classes3.dex */
@d17
@vp4
public abstract class mw4<T> {

    public static final class b extends mw4<Object> implements Serializable {
        public static final b a = new b();
        private static final long serialVersionUID = 1;

        private Object readResolve() {
            return a;
        }

        @Override // defpackage.mw4
        public boolean a(Object a2, Object b) {
            return a2.equals(b);
        }

        @Override // defpackage.mw4
        public int b(Object o) {
            return o.hashCode();
        }
    }

    public static final class c<T> implements rqc<T>, Serializable {
        private static final long serialVersionUID = 0;
        public final mw4<T> a;

        @tv1
        public final T b;

        public c(mw4<T> equivalence, @tv1 T target) {
            this.a = (mw4) bqc.checkNotNull(equivalence);
            this.b = target;
        }

        @Override // defpackage.rqc
        public boolean apply(@tv1 T input) {
            return this.a.equivalent(input, this.b);
        }

        @Override // defpackage.rqc
        public boolean equals(@tv1 Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof c)) {
                return false;
            }
            c cVar = (c) obj;
            return this.a.equals(cVar.a) && v3b.equal(this.b, cVar.b);
        }

        public int hashCode() {
            return v3b.hashCode(this.a, this.b);
        }

        public String toString() {
            return this.a + ".equivalentTo(" + this.b + wja.d;
        }
    }

    public static final class d extends mw4<Object> implements Serializable {
        public static final d a = new d();
        private static final long serialVersionUID = 1;

        private Object readResolve() {
            return a;
        }

        @Override // defpackage.mw4
        public boolean a(Object a2, Object b) {
            return false;
        }

        @Override // defpackage.mw4
        public int b(Object o) {
            return System.identityHashCode(o);
        }
    }

    public static final class e<T> implements Serializable {
        private static final long serialVersionUID = 0;
        public final mw4<? super T> a;

        @szb
        public final T b;

        public boolean equals(@tv1 Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof e)) {
                return false;
            }
            e eVar = (e) obj;
            if (this.a.equals(eVar.a)) {
                return this.a.equivalent(this.b, eVar.b);
            }
            return false;
        }

        @szb
        public T get() {
            return this.b;
        }

        public int hashCode() {
            return this.a.hash(this.b);
        }

        public String toString() {
            return this.a + ".wrap(" + this.b + wja.d;
        }

        private e(mw4<? super T> equivalence, @szb T reference) {
            this.a = (mw4) bqc.checkNotNull(equivalence);
            this.b = reference;
        }
    }

    public static mw4<Object> equals() {
        return b.a;
    }

    public static mw4<Object> identity() {
        return d.a;
    }

    @de6
    public abstract boolean a(T a2, T b2);

    @de6
    public abstract int b(T t);

    public final boolean equivalent(@tv1 T a2, @tv1 T b2) {
        if (a2 == b2) {
            return true;
        }
        if (a2 == null || b2 == null) {
            return false;
        }
        return a(a2, b2);
    }

    public final rqc<T> equivalentTo(@tv1 T target) {
        return new c(this, target);
    }

    public final int hash(@tv1 T t) {
        if (t == null) {
            return 0;
        }
        return b(t);
    }

    public final <F> mw4<F> onResultOf(bn6<? super F, ? extends T> function) {
        return new fo6(function, this);
    }

    @d17(serializable = true)
    public final <S extends T> mw4<Iterable<S>> pairwise() {
        return new gwb(this);
    }

    public final <S extends T> e<S> wrap(@szb S reference) {
        return new e<>(reference);
    }
}
