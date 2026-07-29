package defpackage;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes3.dex */
@d17(emulated = true)
@vp4
public final class vqc {

    public static class b<T> implements rqc<T>, Serializable {
        private static final long serialVersionUID = 0;
        public final List<? extends rqc<? super T>> a;

        @Override // defpackage.rqc
        public boolean apply(@szb T t) {
            for (int i = 0; i < this.a.size(); i++) {
                if (!this.a.get(i).apply(t)) {
                    return false;
                }
            }
            return true;
        }

        @Override // defpackage.rqc
        public boolean equals(@tv1 Object obj) {
            if (obj instanceof b) {
                return this.a.equals(((b) obj).a);
            }
            return false;
        }

        public int hashCode() {
            return this.a.hashCode() + 306654252;
        }

        public String toString() {
            return vqc.toStringHelper("and", this.a);
        }

        private b(List<? extends rqc<? super T>> components) {
            this.a = components;
        }
    }

    public static class c<A, B> implements rqc<A>, Serializable {
        private static final long serialVersionUID = 0;
        public final rqc<B> a;
        public final bn6<A, ? extends B> b;

        @Override // defpackage.rqc
        public boolean apply(@szb A a) {
            return this.a.apply(this.b.apply(a));
        }

        @Override // defpackage.rqc
        public boolean equals(@tv1 Object obj) {
            if (!(obj instanceof c)) {
                return false;
            }
            c cVar = (c) obj;
            return this.b.equals(cVar.b) && this.a.equals(cVar.a);
        }

        public int hashCode() {
            return this.b.hashCode() ^ this.a.hashCode();
        }

        public String toString() {
            return this.a + wja.c + this.b + wja.d;
        }

        private c(rqc<B> p, bn6<A, ? extends B> f) {
            this.a = (rqc) bqc.checkNotNull(p);
            this.b = (bn6) bqc.checkNotNull(f);
        }
    }

    @g17
    public static class d extends e {
        private static final long serialVersionUID = 0;

        public d(String string) {
            super(pfc.a(string));
        }

        @Override // vqc.e
        public String toString() {
            return "Predicates.containsPattern(" + this.a.pattern() + wja.d;
        }
    }

    @g17
    public static class e implements rqc<CharSequence>, Serializable {
        private static final long serialVersionUID = 0;
        public final lc2 a;

        public e(lc2 pattern) {
            this.a = (lc2) bqc.checkNotNull(pattern);
        }

        @Override // defpackage.rqc
        public boolean equals(@tv1 Object obj) {
            if (!(obj instanceof e)) {
                return false;
            }
            e eVar = (e) obj;
            return v3b.equal(this.a.pattern(), eVar.a.pattern()) && this.a.flags() == eVar.a.flags();
        }

        public int hashCode() {
            return v3b.hashCode(this.a.pattern(), Integer.valueOf(this.a.flags()));
        }

        public String toString() {
            return "Predicates.contains(" + tia.toStringHelper(this.a).add("pattern", this.a.pattern()).add("pattern.flags", this.a.flags()).toString() + wja.d;
        }

        @Override // defpackage.rqc
        public boolean apply(CharSequence t) {
            return this.a.matcher(t).find();
        }
    }

    public static class f<T> implements rqc<T>, Serializable {
        private static final long serialVersionUID = 0;
        public final Collection<?> a;

        @Override // defpackage.rqc
        public boolean apply(@szb T t) {
            try {
                return this.a.contains(t);
            } catch (ClassCastException | NullPointerException unused) {
                return false;
            }
        }

        @Override // defpackage.rqc
        public boolean equals(@tv1 Object obj) {
            if (obj instanceof f) {
                return this.a.equals(((f) obj).a);
            }
            return false;
        }

        public int hashCode() {
            return this.a.hashCode();
        }

        public String toString() {
            return "Predicates.in(" + this.a + wja.d;
        }

        private f(Collection<?> target) {
            this.a = (Collection) bqc.checkNotNull(target);
        }
    }

    @g17
    public static class g<T> implements rqc<T>, Serializable {

        @i48
        private static final long serialVersionUID = 0;
        public final Class<?> a;

        @Override // defpackage.rqc
        public boolean apply(@szb T o) {
            return this.a.isInstance(o);
        }

        @Override // defpackage.rqc
        public boolean equals(@tv1 Object obj) {
            return (obj instanceof g) && this.a == ((g) obj).a;
        }

        public int hashCode() {
            return this.a.hashCode();
        }

        public String toString() {
            return "Predicates.instanceOf(" + this.a.getName() + wja.d;
        }

        private g(Class<?> clazz) {
            this.a = (Class) bqc.checkNotNull(clazz);
        }
    }

    public static class h implements rqc<Object>, Serializable {
        private static final long serialVersionUID = 0;
        public final Object a;

        public <T> rqc<T> a() {
            return this;
        }

        @Override // defpackage.rqc
        public boolean apply(@tv1 Object o) {
            return this.a.equals(o);
        }

        @Override // defpackage.rqc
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
            return "Predicates.equalTo(" + this.a + wja.d;
        }

        private h(Object target) {
            this.a = target;
        }
    }

    public static class i<T> implements rqc<T>, Serializable {
        private static final long serialVersionUID = 0;
        public final rqc<T> a;

        public i(rqc<T> predicate) {
            this.a = (rqc) bqc.checkNotNull(predicate);
        }

        @Override // defpackage.rqc
        public boolean apply(@szb T t) {
            return !this.a.apply(t);
        }

        @Override // defpackage.rqc
        public boolean equals(@tv1 Object obj) {
            if (obj instanceof i) {
                return this.a.equals(((i) obj).a);
            }
            return false;
        }

        public int hashCode() {
            return ~this.a.hashCode();
        }

        public String toString() {
            return "Predicates.not(" + this.a + wja.d;
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static abstract class j implements rqc<Object> {
        public static final j a = new a("ALWAYS_TRUE", 0);
        public static final j b = new b("ALWAYS_FALSE", 1);
        public static final j c = new c("IS_NULL", 2);
        public static final j d = new d("NOT_NULL", 3);
        public static final /* synthetic */ j[] e = $values();

        public final enum a extends j {
            public a(String $enum$name, int $enum$ordinal) {
                super($enum$name, $enum$ordinal);
            }

            @Override // defpackage.rqc
            public boolean apply(@tv1 Object o) {
                return true;
            }

            @Override // java.lang.Enum
            public String toString() {
                return "Predicates.alwaysTrue()";
            }
        }

        public final enum b extends j {
            public b(String $enum$name, int $enum$ordinal) {
                super($enum$name, $enum$ordinal);
            }

            @Override // defpackage.rqc
            public boolean apply(@tv1 Object o) {
                return false;
            }

            @Override // java.lang.Enum
            public String toString() {
                return "Predicates.alwaysFalse()";
            }
        }

        public final enum c extends j {
            public c(String $enum$name, int $enum$ordinal) {
                super($enum$name, $enum$ordinal);
            }

            @Override // defpackage.rqc
            public boolean apply(@tv1 Object o) {
                return o == null;
            }

            @Override // java.lang.Enum
            public String toString() {
                return "Predicates.isNull()";
            }
        }

        public final enum d extends j {
            public d(String $enum$name, int $enum$ordinal) {
                super($enum$name, $enum$ordinal);
            }

            @Override // defpackage.rqc
            public boolean apply(@tv1 Object o) {
                return o != null;
            }

            @Override // java.lang.Enum
            public String toString() {
                return "Predicates.notNull()";
            }
        }

        private static /* synthetic */ j[] $values() {
            return new j[]{a, b, c, d};
        }

        private j(String $enum$name, int $enum$ordinal) {
            super($enum$name, $enum$ordinal);
        }

        public static j valueOf(String name) {
            return (j) Enum.valueOf(j.class, name);
        }

        public static j[] values() {
            return (j[]) e.clone();
        }

        public <T> rqc<T> a() {
            return this;
        }
    }

    public static class k<T> implements rqc<T>, Serializable {
        private static final long serialVersionUID = 0;
        public final List<? extends rqc<? super T>> a;

        @Override // defpackage.rqc
        public boolean apply(@szb T t) {
            for (int i = 0; i < this.a.size(); i++) {
                if (this.a.get(i).apply(t)) {
                    return true;
                }
            }
            return false;
        }

        @Override // defpackage.rqc
        public boolean equals(@tv1 Object obj) {
            if (obj instanceof k) {
                return this.a.equals(((k) obj).a);
            }
            return false;
        }

        public int hashCode() {
            return this.a.hashCode() + 87855567;
        }

        public String toString() {
            return vqc.toStringHelper("or", this.a);
        }

        private k(List<? extends rqc<? super T>> components) {
            this.a = components;
        }
    }

    @g17
    @i48
    public static class l implements rqc<Class<?>>, Serializable {
        private static final long serialVersionUID = 0;
        public final Class<?> a;

        @Override // defpackage.rqc
        public boolean equals(@tv1 Object obj) {
            return (obj instanceof l) && this.a == ((l) obj).a;
        }

        public int hashCode() {
            return this.a.hashCode();
        }

        public String toString() {
            return "Predicates.subtypeOf(" + this.a.getName() + wja.d;
        }

        private l(Class<?> clazz) {
            this.a = (Class) bqc.checkNotNull(clazz);
        }

        @Override // defpackage.rqc
        public boolean apply(Class<?> input) {
            return this.a.isAssignableFrom(input);
        }
    }

    private vqc() {
    }

    @d17(serializable = true)
    public static <T> rqc<T> alwaysFalse() {
        return j.b.a();
    }

    @d17(serializable = true)
    public static <T> rqc<T> alwaysTrue() {
        return j.a.a();
    }

    public static <T> rqc<T> and(Iterable<? extends rqc<? super T>> components) {
        return new b(b(components));
    }

    private static <T> List<rqc<? super T>> asList(rqc<? super T> first, rqc<? super T> second) {
        return Arrays.asList(first, second);
    }

    public static <T> List<T> b(Iterable<T> iterable) {
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = iterable.iterator();
        while (it.hasNext()) {
            arrayList.add(bqc.checkNotNull(it.next()));
        }
        return arrayList;
    }

    public static <A, B> rqc<A> compose(rqc<B> predicate, bn6<A, ? extends B> function) {
        return new c(predicate, function);
    }

    @g17("java.util.regex.Pattern")
    public static rqc<CharSequence> contains(Pattern pattern) {
        return new e(new p68(pattern));
    }

    @g17
    public static rqc<CharSequence> containsPattern(String pattern) {
        return new d(pattern);
    }

    private static <T> List<T> defensiveCopy(T... array) {
        return b(Arrays.asList(array));
    }

    public static <T> rqc<T> equalTo(@szb T target) {
        return target == null ? isNull() : new h(target).a();
    }

    public static <T> rqc<T> in(Collection<? extends T> target) {
        return new f(target);
    }

    @g17
    public static <T> rqc<T> instanceOf(Class<?> clazz) {
        return new g(clazz);
    }

    @d17(serializable = true)
    public static <T> rqc<T> isNull() {
        return j.c.a();
    }

    public static <T> rqc<T> not(rqc<T> predicate) {
        return new i(predicate);
    }

    @d17(serializable = true)
    public static <T> rqc<T> notNull() {
        return j.d.a();
    }

    public static <T> rqc<T> or(Iterable<? extends rqc<? super T>> components) {
        return new k(b(components));
    }

    @g17
    @i48
    public static rqc<Class<?>> subtypeOf(Class<?> clazz) {
        return new l(clazz);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static String toStringHelper(String methodName, Iterable<?> components) {
        StringBuilder sb = new StringBuilder("Predicates.");
        sb.append(methodName);
        sb.append('(');
        boolean z = true;
        for (Object obj : components) {
            if (!z) {
                sb.append(g2.g);
            }
            sb.append(obj);
            z = false;
        }
        sb.append(')');
        return sb.toString();
    }

    @SafeVarargs
    public static <T> rqc<T> and(rqc<? super T>... components) {
        return new b(defensiveCopy(components));
    }

    @SafeVarargs
    public static <T> rqc<T> or(rqc<? super T>... components) {
        return new k(defensiveCopy(components));
    }

    public static <T> rqc<T> and(rqc<? super T> first, rqc<? super T> second) {
        return new b(asList((rqc) bqc.checkNotNull(first), (rqc) bqc.checkNotNull(second)));
    }

    public static <T> rqc<T> or(rqc<? super T> first, rqc<? super T> second) {
        return new k(asList((rqc) bqc.checkNotNull(first), (rqc) bqc.checkNotNull(second)));
    }
}
