package defpackage;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.EnumMap;
import java.util.EnumSet;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.SortedSet;
import java.util.TreeMap;
import java.util.TreeSet;

/* JADX INFO: loaded from: classes5.dex */
@d17
@np4
public abstract class fna<K0, V0> {
    public static final int a = 8;

    public class a extends k<Object> {
        public final /* synthetic */ int b;

        public a(final int val$expectedKeys) {
            this.b = val$expectedKeys;
        }

        @Override // fna.k
        public <K, V> Map<K, Collection<V>> a() {
            return qfc.d(this.b);
        }
    }

    public class b extends k<Object> {
        public final /* synthetic */ int b;

        public b(final int val$expectedKeys) {
            this.b = val$expectedKeys;
        }

        @Override // fna.k
        public <K, V> Map<K, Collection<V>> a() {
            return qfc.f(this.b);
        }
    }

    public class c extends k<K0> {
        public final /* synthetic */ Comparator b;

        public c(final Comparator val$comparator) {
            this.b = val$comparator;
        }

        @Override // fna.k
        public <K extends K0, V> Map<K, Collection<V>> a() {
            return new TreeMap(this.b);
        }
    }

    public class d extends k<K0> {
        public final /* synthetic */ Class b;

        public d(final Class val$keyClass) {
            this.b = val$keyClass;
        }

        @Override // fna.k
        public <K extends K0, V> Map<K, Collection<V>> a() {
            return new EnumMap(this.b);
        }
    }

    public static final class e<V> implements qqf<List<V>>, Serializable {
        public final int a;

        public e(int expectedValuesPerKey) {
            this.a = a82.b(expectedValuesPerKey, "expectedValuesPerKey");
        }

        @Override // defpackage.qqf
        public List<V> get() {
            return new ArrayList(this.a);
        }
    }

    public static final class f<V extends Enum<V>> implements qqf<Set<V>>, Serializable {
        public final Class<V> a;

        public f(Class<V> clazz) {
            this.a = (Class) bqc.checkNotNull(clazz);
        }

        @Override // defpackage.qqf
        public Set<V> get() {
            return EnumSet.noneOf(this.a);
        }
    }

    public static final class g<V> implements qqf<Set<V>>, Serializable {
        public final int a;

        public g(int expectedValuesPerKey) {
            this.a = a82.b(expectedValuesPerKey, "expectedValuesPerKey");
        }

        @Override // defpackage.qqf
        public Set<V> get() {
            return qfc.e(this.a);
        }
    }

    public static final class h<V> implements qqf<Set<V>>, Serializable {
        public final int a;

        public h(int expectedValuesPerKey) {
            this.a = a82.b(expectedValuesPerKey, "expectedValuesPerKey");
        }

        @Override // defpackage.qqf
        public Set<V> get() {
            return qfc.g(this.a);
        }
    }

    public enum i implements qqf<List<?>> {
        INSTANCE;

        public static <V> qqf<List<V>> instance() {
            return INSTANCE;
        }

        @Override // defpackage.qqf
        public List<?> get() {
            return new LinkedList();
        }
    }

    public static abstract class k<K0> {
        public static final int a = 2;

        public class a extends j<K0, Object> {
            public final /* synthetic */ int b;
            public final /* synthetic */ k c;

            public a(final k this$0, final int val$expectedValuesPerKey) {
                this.b = val$expectedValuesPerKey;
                this.c = this$0;
            }

            @Override // fna.j, defpackage.fna
            public <K extends K0, V> lw8<K, V> build() {
                return hna.newListMultimap(this.c.a(), new e(this.b));
            }
        }

        public class b extends j<K0, Object> {
            public b() {
            }

            @Override // fna.j, defpackage.fna
            public <K extends K0, V> lw8<K, V> build() {
                return hna.newListMultimap(k.this.a(), i.instance());
            }
        }

        public class c extends l<K0, Object> {
            public final /* synthetic */ int b;
            public final /* synthetic */ k c;

            public c(final k this$0, final int val$expectedValuesPerKey) {
                this.b = val$expectedValuesPerKey;
                this.c = this$0;
            }

            @Override // fna.l, defpackage.fna
            public <K extends K0, V> one<K, V> build() {
                return hna.newSetMultimap(this.c.a(), new g(this.b));
            }
        }

        public class d extends l<K0, Object> {
            public final /* synthetic */ int b;
            public final /* synthetic */ k c;

            public d(final k this$0, final int val$expectedValuesPerKey) {
                this.b = val$expectedValuesPerKey;
                this.c = this$0;
            }

            @Override // fna.l, defpackage.fna
            public <K extends K0, V> one<K, V> build() {
                return hna.newSetMultimap(this.c.a(), new h(this.b));
            }
        }

        public class f extends l<K0, V0> {
            public final /* synthetic */ Class b;
            public final /* synthetic */ k c;

            public f(final k this$0, final Class val$valueClass) {
                this.b = val$valueClass;
                this.c = this$0;
            }

            @Override // fna.l, defpackage.fna
            public <K extends K0, V extends V0> one<K, V> build() {
                return hna.newSetMultimap(this.c.a(), new f(this.b));
            }
        }

        public abstract <K extends K0, V> Map<K, Collection<V>> a();

        public j<K0, Object> arrayListValues() {
            return arrayListValues(2);
        }

        public <V0 extends Enum<V0>> l<K0, V0> enumSetValues(Class<V0> valueClass) {
            bqc.checkNotNull(valueClass, "valueClass");
            return new f(this, valueClass);
        }

        public l<K0, Object> hashSetValues() {
            return hashSetValues(2);
        }

        public l<K0, Object> linkedHashSetValues() {
            return linkedHashSetValues(2);
        }

        public j<K0, Object> linkedListValues() {
            return new b();
        }

        public m<K0, Comparable> treeSetValues() {
            return treeSetValues(wqb.natural());
        }

        public class e extends m<K0, V0> {
            public final /* synthetic */ Comparator b;
            public final /* synthetic */ k c;

            public e(final k this$0, final Comparator val$comparator) {
                this.b = val$comparator;
                this.c = this$0;
            }

            @Override // fna.m, fna.l, defpackage.fna
            public <K extends K0, V extends V0> d9f<K, V> build() {
                return hna.newSortedSetMultimap(this.c.a(), new n(this.b));
            }
        }

        public j<K0, Object> arrayListValues(int expectedValuesPerKey) {
            a82.b(expectedValuesPerKey, "expectedValuesPerKey");
            return new a(this, expectedValuesPerKey);
        }

        public l<K0, Object> hashSetValues(int expectedValuesPerKey) {
            a82.b(expectedValuesPerKey, "expectedValuesPerKey");
            return new c(this, expectedValuesPerKey);
        }

        public l<K0, Object> linkedHashSetValues(int expectedValuesPerKey) {
            a82.b(expectedValuesPerKey, "expectedValuesPerKey");
            return new d(this, expectedValuesPerKey);
        }

        public <V0> m<K0, V0> treeSetValues(Comparator<V0> comparator) {
            bqc.checkNotNull(comparator, "comparator");
            return new e(this, comparator);
        }
    }

    public static final class n<V> implements qqf<SortedSet<V>>, Serializable {
        public final Comparator<? super V> a;

        public n(Comparator<? super V> comparator) {
            this.a = (Comparator) bqc.checkNotNull(comparator);
        }

        @Override // defpackage.qqf
        public SortedSet<V> get() {
            return new TreeSet(this.a);
        }
    }

    public /* synthetic */ fna(a aVar) {
        this();
    }

    public static <K0 extends Enum<K0>> k<K0> enumKeys(Class<K0> keyClass) {
        bqc.checkNotNull(keyClass);
        return new d(keyClass);
    }

    public static k<Object> hashKeys() {
        return hashKeys(8);
    }

    public static k<Object> linkedHashKeys() {
        return linkedHashKeys(8);
    }

    public static k<Comparable> treeKeys() {
        return treeKeys(wqb.natural());
    }

    public abstract <K extends K0, V extends V0> ena<K, V> build();

    public <K extends K0, V extends V0> ena<K, V> build(ena<? extends K, ? extends V> multimap) {
        ena<K, V> enaVarBuild = build();
        enaVarBuild.putAll(multimap);
        return enaVarBuild;
    }

    public static abstract class j<K0, V0> extends fna<K0, V0> {
        public j() {
            super(null);
        }

        @Override // defpackage.fna
        public abstract <K extends K0, V extends V0> lw8<K, V> build();

        @Override // defpackage.fna
        public <K extends K0, V extends V0> lw8<K, V> build(ena<? extends K, ? extends V> multimap) {
            return (lw8) super.build((ena) multimap);
        }
    }

    public static abstract class l<K0, V0> extends fna<K0, V0> {
        public l() {
            super(null);
        }

        @Override // defpackage.fna
        public abstract <K extends K0, V extends V0> one<K, V> build();

        @Override // defpackage.fna
        public <K extends K0, V extends V0> one<K, V> build(ena<? extends K, ? extends V> multimap) {
            return (one) super.build((ena) multimap);
        }
    }

    private fna() {
    }

    public static k<Object> hashKeys(int expectedKeys) {
        a82.b(expectedKeys, "expectedKeys");
        return new a(expectedKeys);
    }

    public static k<Object> linkedHashKeys(int expectedKeys) {
        a82.b(expectedKeys, "expectedKeys");
        return new b(expectedKeys);
    }

    public static <K0> k<K0> treeKeys(Comparator<K0> comparator) {
        bqc.checkNotNull(comparator);
        return new c(comparator);
    }

    public static abstract class m<K0, V0> extends l<K0, V0> {
        @Override // fna.l, defpackage.fna
        public abstract <K extends K0, V extends V0> d9f<K, V> build();

        @Override // fna.l, defpackage.fna
        public <K extends K0, V extends V0> d9f<K, V> build(ena<? extends K, ? extends V> multimap) {
            return (d9f) super.build((ena) multimap);
        }
    }
}
