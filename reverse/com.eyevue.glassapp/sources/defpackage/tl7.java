package defpackage;

import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes5.dex */
public abstract class tl7<K, V> implements Iterable<Map.Entry<K, V>> {

    public static class a {
        public static final int a = 25;
        public static final InterfaceC0697a b = new InterfaceC0697a() { // from class: sl7
            @Override // tl7.a.InterfaceC0697a
            public final Object translate(Object obj) {
                return tl7.a.lambda$static$0(obj);
            }
        };

        /* JADX INFO: renamed from: tl7$a$a, reason: collision with other inner class name */
        public interface InterfaceC0697a<C, D> {
            D translate(C c);
        }

        public static <A, B, C> tl7<A, C> buildFrom(List<A> list, Map<B, C> map, InterfaceC0697a<A, B> interfaceC0697a, Comparator<A> comparator) {
            return list.size() < 25 ? g70.buildFrom(list, map, interfaceC0697a, comparator) : f6d.buildFrom(list, map, interfaceC0697a, comparator);
        }

        public static <K, V> tl7<K, V> emptyMap(Comparator<K> comparator) {
            return new g70(comparator);
        }

        public static <A, B> tl7<A, B> fromMap(Map<A, B> map, Comparator<A> comparator) {
            return map.size() < 25 ? g70.fromMap(map, comparator) : f6d.fromMap(map, comparator);
        }

        public static <A> InterfaceC0697a<A, A> identityTranslator() {
            return b;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static /* synthetic */ Object lambda$static$0(Object obj) {
            return obj;
        }
    }

    public abstract boolean containsKey(K k);

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof tl7)) {
            return false;
        }
        tl7 tl7Var = (tl7) obj;
        if (!getComparator().equals(tl7Var.getComparator()) || size() != tl7Var.size()) {
            return false;
        }
        Iterator<Map.Entry<K, V>> it = iterator();
        Iterator<Map.Entry<K, V>> it2 = tl7Var.iterator();
        while (it.hasNext()) {
            if (!it.next().equals(it2.next())) {
                return false;
            }
        }
        return true;
    }

    public abstract V get(K k);

    public abstract Comparator<K> getComparator();

    public abstract K getMaxKey();

    public abstract K getMinKey();

    public abstract K getPredecessorKey(K k);

    public abstract K getSuccessorKey(K k);

    public int hashCode() {
        int iHashCode = getComparator().hashCode();
        Iterator<Map.Entry<K, V>> it = iterator();
        while (it.hasNext()) {
            iHashCode = (iHashCode * 31) + it.next().hashCode();
        }
        return iHashCode;
    }

    public abstract void inOrderTraversal(mg8.b<K, V> bVar);

    public abstract int indexOf(K k);

    public abstract tl7<K, V> insert(K k, V v);

    public abstract boolean isEmpty();

    @Override // java.lang.Iterable
    public abstract Iterator<Map.Entry<K, V>> iterator();

    public abstract Iterator<Map.Entry<K, V>> iteratorFrom(K k);

    public abstract tl7<K, V> remove(K k);

    public abstract Iterator<Map.Entry<K, V>> reverseIterator();

    public abstract Iterator<Map.Entry<K, V>> reverseIteratorFrom(K k);

    public abstract int size();

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(getClass().getSimpleName());
        sb.append("{");
        boolean z = true;
        for (Map.Entry<K, V> entry : this) {
            if (z) {
                z = false;
            } else {
                sb.append(", ");
            }
            sb.append(wja.c);
            sb.append(entry.getKey());
            sb.append("=>");
            sb.append(entry.getValue());
            sb.append(wja.d);
        }
        sb.append("};");
        return sb.toString();
    }
}
