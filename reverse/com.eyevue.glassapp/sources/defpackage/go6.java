package defpackage;

import java.io.Serializable;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
@d17
@vp4
public final class go6 {

    public static class b<E> implements bn6<Object, E>, Serializable {
        private static final long serialVersionUID = 0;

        @szb
        public final E a;

        public b(@szb E value) {
            this.a = value;
        }

        @Override // defpackage.bn6
        @szb
        public E apply(@tv1 Object from) {
            return this.a;
        }

        @Override // defpackage.bn6
        public boolean equals(@tv1 Object obj) {
            if (obj instanceof b) {
                return v3b.equal(this.a, ((b) obj).a);
            }
            return false;
        }

        public int hashCode() {
            E e = this.a;
            if (e == null) {
                return 0;
            }
            return e.hashCode();
        }

        public String toString() {
            return "Functions.constant(" + this.a + wja.d;
        }
    }

    public static class c<K, V> implements bn6<K, V>, Serializable {
        private static final long serialVersionUID = 0;
        public final Map<K, ? extends V> a;

        @szb
        public final V b;

        public c(Map<K, ? extends V> map, @szb V defaultValue) {
            this.a = (Map) bqc.checkNotNull(map);
            this.b = defaultValue;
        }

        @Override // defpackage.bn6
        @szb
        public V apply(@szb K k) {
            V v = this.a.get(k);
            return (v != null || this.a.containsKey(k)) ? (V) y1b.a(v) : this.b;
        }

        @Override // defpackage.bn6
        public boolean equals(@tv1 Object o) {
            if (!(o instanceof c)) {
                return false;
            }
            c cVar = (c) o;
            return this.a.equals(cVar.a) && v3b.equal(this.b, cVar.b);
        }

        public int hashCode() {
            return v3b.hashCode(this.a, this.b);
        }

        public String toString() {
            return "Functions.forMap(" + this.a + ", defaultValue=" + this.b + wja.d;
        }
    }

    public static class d<A, B, C> implements bn6<A, C>, Serializable {
        private static final long serialVersionUID = 0;
        public final bn6<B, C> a;
        public final bn6<A, ? extends B> b;

        public d(bn6<B, C> g, bn6<A, ? extends B> f) {
            this.a = (bn6) bqc.checkNotNull(g);
            this.b = (bn6) bqc.checkNotNull(f);
        }

        @Override // defpackage.bn6
        @szb
        public C apply(@szb A a) {
            return (C) this.a.apply(this.b.apply(a));
        }

        @Override // defpackage.bn6
        public boolean equals(@tv1 Object obj) {
            if (!(obj instanceof d)) {
                return false;
            }
            d dVar = (d) obj;
            return this.b.equals(dVar.b) && this.a.equals(dVar.a);
        }

        public int hashCode() {
            return this.b.hashCode() ^ this.a.hashCode();
        }

        public String toString() {
            return this.a + wja.c + this.b + wja.d;
        }
    }

    public static class e<K, V> implements bn6<K, V>, Serializable {
        private static final long serialVersionUID = 0;
        public final Map<K, V> a;

        public e(Map<K, V> map) {
            this.a = (Map) bqc.checkNotNull(map);
        }

        @Override // defpackage.bn6
        @szb
        public V apply(@szb K k) {
            V v = this.a.get(k);
            bqc.checkArgument(v != null || this.a.containsKey(k), "Key '%s' not present in map", k);
            return (V) y1b.a(v);
        }

        @Override // defpackage.bn6
        public boolean equals(@tv1 Object o) {
            if (o instanceof e) {
                return this.a.equals(((e) o).a);
            }
            return false;
        }

        public int hashCode() {
            return this.a.hashCode();
        }

        public String toString() {
            return "Functions.forMap(" + this.a + wja.d;
        }
    }

    public enum f implements bn6<Object, Object> {
        INSTANCE;

        @Override // defpackage.bn6
        @tv1
        public Object apply(@tv1 Object o) {
            return o;
        }

        @Override // java.lang.Enum
        public String toString() {
            return "Functions.identity()";
        }
    }

    public static class g<T> implements bn6<T, Boolean>, Serializable {
        private static final long serialVersionUID = 0;
        public final rqc<T> a;

        @Override // defpackage.bn6
        public boolean equals(@tv1 Object obj) {
            if (obj instanceof g) {
                return this.a.equals(((g) obj).a);
            }
            return false;
        }

        public int hashCode() {
            return this.a.hashCode();
        }

        public String toString() {
            return "Functions.forPredicate(" + this.a + wja.d;
        }

        private g(rqc<T> predicate) {
            this.a = (rqc) bqc.checkNotNull(predicate);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // defpackage.bn6
        public Boolean apply(@szb T t) {
            return Boolean.valueOf(this.a.apply(t));
        }
    }

    public static class h<F, T> implements bn6<F, T>, Serializable {
        private static final long serialVersionUID = 0;
        public final qqf<T> a;

        @Override // defpackage.bn6
        @szb
        public T apply(@szb F input) {
            return this.a.get();
        }

        @Override // defpackage.bn6
        public boolean equals(@tv1 Object obj) {
            if (obj instanceof h) {
                return this.a.equals(((h) obj).a);
            }
            return false;
        }

        public int hashCode() {
            return this.a.hashCode();
        }

        public String toString() {
            return "Functions.forSupplier(" + this.a + wja.d;
        }

        private h(qqf<T> supplier) {
            this.a = (qqf) bqc.checkNotNull(supplier);
        }
    }

    public enum i implements bn6<Object, String> {
        INSTANCE;

        @Override // java.lang.Enum
        public String toString() {
            return "Functions.toStringFunction()";
        }

        @Override // defpackage.bn6
        public String apply(Object o) {
            bqc.checkNotNull(o);
            return o.toString();
        }
    }

    private go6() {
    }

    public static <A, B, C> bn6<A, C> compose(bn6<B, C> g2, bn6<A, ? extends B> f2) {
        return new d(g2, f2);
    }

    public static <E> bn6<Object, E> constant(@szb E value) {
        return new b(value);
    }

    public static <K, V> bn6<K, V> forMap(Map<K, V> map) {
        return new e(map);
    }

    public static <T> bn6<T, Boolean> forPredicate(rqc<T> predicate) {
        return new g(predicate);
    }

    public static <F, T> bn6<F, T> forSupplier(qqf<T> supplier) {
        return new h(supplier);
    }

    public static <E> bn6<E, E> identity() {
        return f.INSTANCE;
    }

    public static bn6<Object, String> toStringFunction() {
        return i.INSTANCE;
    }

    public static <K, V> bn6<K, V> forMap(Map<K, ? extends V> map, @szb V defaultValue) {
        return new c(map, defaultValue);
    }
}
