package defpackage;

import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.Serializable;
import java.lang.Comparable;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.function.Function;
import java.util.stream.Collector;

/* JADX INFO: loaded from: classes5.dex */
@g17
@np4
public class kl7<K extends Comparable<?>, V> implements t6d<K, V>, Serializable {
    public static final kl7<Comparable<?>, Object> c = new kl7<>(qk7.of(), qk7.of());
    private static final long serialVersionUID = 0;
    public final transient qk7<p6d<K>> a;
    public final transient qk7<V> b;

    public class a extends qk7<p6d<K>> {
        public final /* synthetic */ int d;
        public final /* synthetic */ int e;
        public final /* synthetic */ p6d f;
        public final /* synthetic */ kl7 m;

        public a(final kl7 this$0, final int val$len, final int val$off, final p6d val$range) {
            this.d = val$len;
            this.e = val$off;
            this.f = val$range;
            this.m = this$0;
        }

        @Override // defpackage.gk7
        public boolean isPartialView() {
            return true;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public int size() {
            return this.d;
        }

        @Override // defpackage.qk7, defpackage.gk7
        @i48
        public Object writeReplace() {
            return super.writeReplace();
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.util.List
        public p6d<K> get(int index) {
            bqc.checkElementIndex(index, this.d);
            return (index == 0 || index == this.d + (-1)) ? ((p6d) this.m.a.get(index + this.e)).intersection(this.f) : (p6d) this.m.a.get(index + this.e);
        }
    }

    public class b extends kl7<K, V> {
        public final /* synthetic */ p6d d;
        public final /* synthetic */ kl7 e;
        public final /* synthetic */ kl7 f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(final kl7 this$0, qk7 ranges, qk7 values, final p6d val$range, final kl7 val$outer) {
            super(ranges, values);
            this.d = val$range;
            this.e = val$outer;
            this.f = this$0;
        }

        @Override // defpackage.kl7, defpackage.t6d
        public /* bridge */ /* synthetic */ Map asDescendingMapOfRanges() {
            return super.asDescendingMapOfRanges();
        }

        @Override // defpackage.kl7, defpackage.t6d
        public /* bridge */ /* synthetic */ Map asMapOfRanges() {
            return super.asMapOfRanges();
        }

        @Override // defpackage.kl7
        @i48
        public Object writeReplace() {
            return super.writeReplace();
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference fix 'apply assigned field type' failed
        java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
        	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
        	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
        	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
         */
        @Override // defpackage.kl7, defpackage.t6d
        public kl7<K, V> subRangeMap(p6d<K> subRange) {
            return this.d.isConnected(subRange) ? this.e.subRangeMap((p6d) subRange.intersection(this.d)) : kl7.of();
        }
    }

    @ma4
    public static final class c<K extends Comparable<?>, V> {
        public final List<Map.Entry<p6d<K>, V>> a = dy8.newArrayList();

        @vn1
        public c<K, V> a(c<K, V> builder) {
            this.a.addAll(builder.a);
            return this;
        }

        public kl7<K, V> build() {
            Collections.sort(this.a, p6d.d().a());
            qk7.a aVar = new qk7.a(this.a.size());
            qk7.a aVar2 = new qk7.a(this.a.size());
            for (int i = 0; i < this.a.size(); i++) {
                p6d<K> key = this.a.get(i).getKey();
                if (i > 0) {
                    p6d<K> key2 = this.a.get(i - 1).getKey();
                    if (key.isConnected(key2) && !key.intersection(key2).isEmpty()) {
                        throw new IllegalArgumentException("Overlapping ranges: range " + key2 + " overlaps with entry " + key);
                    }
                }
                aVar.add(key);
                aVar2.add(this.a.get(i).getValue());
            }
            return new kl7<>(aVar.build(), aVar2.build());
        }

        @vn1
        public c<K, V> put(p6d<K> range, V value) {
            bqc.checkNotNull(range);
            bqc.checkNotNull(value);
            bqc.checkArgument(!range.isEmpty(), "Range must not be empty, but was %s", range);
            this.a.add(lg9.immutableEntry(range, value));
            return this;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @vn1
        public c<K, V> putAll(t6d<K, ? extends V> rangeMap) {
            for (Map.Entry entry : rangeMap.asMapOfRanges().entrySet()) {
                put((p6d) entry.getKey(), entry.getValue());
            }
            return this;
        }
    }

    public static class d<K extends Comparable<?>, V> implements Serializable {
        private static final long serialVersionUID = 0;
        public final uk7<p6d<K>, V> a;

        public d(uk7<p6d<K>, V> mapOfRanges) {
            this.a = mapOfRanges;
        }

        public Object a() {
            c cVar = new c();
            i3h<Map.Entry<p6d<K>, V>> it = this.a.entrySet().iterator();
            while (it.hasNext()) {
                Map.Entry<p6d<K>, V> next = it.next();
                cVar.put(next.getKey(), next.getValue());
            }
            return cVar.build();
        }

        public Object readResolve() {
            return this.a.isEmpty() ? kl7.of() : a();
        }
    }

    public kl7(qk7<p6d<K>> ranges, qk7<V> values) {
        this.a = ranges;
        this.b = values;
    }

    public static <K extends Comparable<?>, V> c<K, V> builder() {
        return new c<>();
    }

    public static <K extends Comparable<?>, V> kl7<K, V> copyOf(t6d<K, ? extends V> rangeMap) {
        if (rangeMap instanceof kl7) {
            return (kl7) rangeMap;
        }
        Map<p6d<K>, ? extends V> mapAsMapOfRanges = rangeMap.asMapOfRanges();
        qk7.a aVar = new qk7.a(mapAsMapOfRanges.size());
        qk7.a aVar2 = new qk7.a(mapAsMapOfRanges.size());
        for (Map.Entry entry : mapAsMapOfRanges.entrySet()) {
            aVar.add((p6d) entry.getKey());
            aVar2.add(entry.getValue());
        }
        return new kl7<>(aVar.build(), aVar2.build());
    }

    public static <K extends Comparable<?>, V> kl7<K, V> of() {
        return (kl7<K, V>) c;
    }

    @i48
    private void readObject(ObjectInputStream stream) throws InvalidObjectException {
        throw new InvalidObjectException("Use SerializedForm");
    }

    @ye7
    public static <T, K extends Comparable<? super K>, V> Collector<T, ?, kl7<K, V>> toImmutableRangeMap(Function<? super T, p6d<K>> keyFunction, Function<? super T, ? extends V> valueFunction) {
        return y72.P(keyFunction, valueFunction);
    }

    @Override // defpackage.t6d
    @ka4("Always throws UnsupportedOperationException")
    @Deprecated
    public final void clear() {
        throw new UnsupportedOperationException();
    }

    @Override // defpackage.t6d
    public boolean equals(@tv1 Object o) {
        if (o instanceof t6d) {
            return asMapOfRanges().equals(((t6d) o).asMapOfRanges());
        }
        return false;
    }

    @Override // defpackage.t6d
    @tv1
    public V get(K key) {
        int iBinarySearch = y8f.binarySearch(this.a, new jl7(), sd3.d(key), y8f.c.a, y8f.b.a);
        if (iBinarySearch != -1 && this.a.get(iBinarySearch).contains(key)) {
            return this.b.get(iBinarySearch);
        }
        return null;
    }

    @Override // defpackage.t6d
    @tv1
    public Map.Entry<p6d<K>, V> getEntry(K key) {
        int iBinarySearch = y8f.binarySearch(this.a, new jl7(), sd3.d(key), y8f.c.a, y8f.b.a);
        if (iBinarySearch == -1) {
            return null;
        }
        p6d<K> p6dVar = this.a.get(iBinarySearch);
        if (p6dVar.contains(key)) {
            return lg9.immutableEntry(p6dVar, this.b.get(iBinarySearch));
        }
        return null;
    }

    @Override // defpackage.t6d
    public int hashCode() {
        return asMapOfRanges().hashCode();
    }

    @Override // defpackage.t6d
    @ka4("Always throws UnsupportedOperationException")
    @Deprecated
    public final void put(p6d<K> range, V value) {
        throw new UnsupportedOperationException();
    }

    @Override // defpackage.t6d
    @ka4("Always throws UnsupportedOperationException")
    @Deprecated
    public final void putAll(t6d<K, ? extends V> rangeMap) {
        throw new UnsupportedOperationException();
    }

    @Override // defpackage.t6d
    @ka4("Always throws UnsupportedOperationException")
    @Deprecated
    public final void putCoalescing(p6d<K> range, V value) {
        throw new UnsupportedOperationException();
    }

    @Override // defpackage.t6d
    @ka4("Always throws UnsupportedOperationException")
    @Deprecated
    public final void remove(p6d<K> range) {
        throw new UnsupportedOperationException();
    }

    @Override // defpackage.t6d
    public p6d<K> span() {
        if (this.a.isEmpty()) {
            throw new NoSuchElementException();
        }
        p6d<K> p6dVar = this.a.get(0);
        qk7<p6d<K>> qk7Var = this.a;
        return p6d.b(p6dVar.a, qk7Var.get(qk7Var.size() - 1).b);
    }

    @Override // defpackage.t6d
    public String toString() {
        return asMapOfRanges().toString();
    }

    public Object writeReplace() {
        return new d(asMapOfRanges());
    }

    public static <K extends Comparable<?>, V> kl7<K, V> of(p6d<K> range, V value) {
        return new kl7<>(qk7.of(range), qk7.of(value));
    }

    @Override // defpackage.t6d
    public uk7<p6d<K>, V> asDescendingMapOfRanges() {
        return this.a.isEmpty() ? uk7.of() : new rl7(new ofd(this.a.reverse(), p6d.d().reverse()), this.b.reverse());
    }

    @Override // defpackage.t6d
    public uk7<p6d<K>, V> asMapOfRanges() {
        return this.a.isEmpty() ? uk7.of() : new rl7(new ofd(this.a, p6d.d()), this.b);
    }

    @Override // defpackage.t6d
    public kl7<K, V> subRangeMap(final p6d<K> range) {
        if (((p6d) bqc.checkNotNull(range)).isEmpty()) {
            return of();
        }
        if (this.a.isEmpty() || range.encloses(span())) {
            return this;
        }
        qk7<p6d<K>> qk7Var = this.a;
        il7 il7Var = new il7();
        Comparable comparable = range.a;
        y8f.c cVar = y8f.c.d;
        y8f.b bVar = y8f.b.b;
        int iBinarySearch = y8f.binarySearch(qk7Var, il7Var, comparable, cVar, bVar);
        int iBinarySearch2 = y8f.binarySearch(this.a, new jl7(), range.b, y8f.c.a, bVar);
        return iBinarySearch >= iBinarySearch2 ? of() : new b(this, new a(this, iBinarySearch2 - iBinarySearch, iBinarySearch, range), this.b.subList(iBinarySearch, iBinarySearch2), range, this);
    }
}
