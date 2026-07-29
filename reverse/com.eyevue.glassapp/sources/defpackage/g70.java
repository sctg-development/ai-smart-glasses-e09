package defpackage;

import java.util.AbstractMap;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes5.dex */
public class g70<K, V> extends tl7<K, V> {
    public final K[] a;
    public final V[] b;
    public final Comparator<K> c;

    public class a implements Iterator<Map.Entry<K, V>> {
        public int a;
        public final /* synthetic */ int b;
        public final /* synthetic */ boolean c;

        public a(int i, boolean z) {
            this.b = i;
            this.c = z;
            this.a = i;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            if (this.c) {
                if (this.a < 0) {
                    return false;
                }
            } else if (this.a >= g70.this.a.length) {
                return false;
            }
            return true;
        }

        @Override // java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException("Can't remove elements from ImmutableSortedMap");
        }

        @Override // java.util.Iterator
        public Map.Entry<K, V> next() {
            Object obj = g70.this.a[this.a];
            Object[] objArr = g70.this.b;
            int i = this.a;
            Object obj2 = objArr[i];
            this.a = this.c ? i - 1 : i + 1;
            return new AbstractMap.SimpleImmutableEntry(obj, obj2);
        }
    }

    public g70(Comparator<K> comparator) {
        this.a = (K[]) new Object[0];
        this.b = (V[]) new Object[0];
        this.c = comparator;
    }

    private static <T> T[] addToArray(T[] tArr, int i, T t) {
        int length = tArr.length + 1;
        T[] tArr2 = (T[]) new Object[length];
        System.arraycopy(tArr, 0, tArr2, 0, i);
        tArr2[i] = t;
        System.arraycopy(tArr, i, tArr2, i + 1, (length - i) - 1);
        return tArr2;
    }

    public static <A, B, C> g70<A, C> buildFrom(List<A> list, Map<B, C> map, tl7.a.InterfaceC0697a<A, B> interfaceC0697a, Comparator<A> comparator) {
        Collections.sort(list, comparator);
        int size = list.size();
        Object[] objArr = new Object[size];
        Object[] objArr2 = new Object[size];
        int i = 0;
        for (A a2 : list) {
            objArr[i] = a2;
            objArr2[i] = map.get(interfaceC0697a.translate(a2));
            i++;
        }
        return new g70<>(comparator, objArr, objArr2);
    }

    private int findKey(K k) {
        int i = 0;
        for (K k2 : this.a) {
            if (this.c.compare(k, k2) == 0) {
                return i;
            }
            i++;
        }
        return -1;
    }

    private int findKeyOrInsertPosition(K k) {
        int i = 0;
        while (true) {
            K[] kArr = this.a;
            if (i >= kArr.length || this.c.compare(kArr[i], k) >= 0) {
                break;
            }
            i++;
        }
        return i;
    }

    public static <K, V> g70<K, V> fromMap(Map<K, V> map, Comparator<K> comparator) {
        return buildFrom(new ArrayList(map.keySet()), map, tl7.a.identityTranslator(), comparator);
    }

    private Iterator<Map.Entry<K, V>> iterator(int i, boolean z) {
        return new a(i, z);
    }

    private static <T> T[] removeFromArray(T[] tArr, int i) {
        int length = tArr.length - 1;
        T[] tArr2 = (T[]) new Object[length];
        System.arraycopy(tArr, 0, tArr2, 0, i);
        System.arraycopy(tArr, i + 1, tArr2, i, length - i);
        return tArr2;
    }

    private static <T> T[] replaceInArray(T[] tArr, int i, T t) {
        int length = tArr.length;
        T[] tArr2 = (T[]) new Object[length];
        System.arraycopy(tArr, 0, tArr2, 0, length);
        tArr2[i] = t;
        return tArr2;
    }

    @Override // defpackage.tl7
    public boolean containsKey(K k) {
        return findKey(k) != -1;
    }

    @Override // defpackage.tl7
    public V get(K k) {
        int iFindKey = findKey(k);
        if (iFindKey != -1) {
            return this.b[iFindKey];
        }
        return null;
    }

    @Override // defpackage.tl7
    public Comparator<K> getComparator() {
        return this.c;
    }

    @Override // defpackage.tl7
    public K getMaxKey() {
        K[] kArr = this.a;
        if (kArr.length > 0) {
            return kArr[kArr.length - 1];
        }
        return null;
    }

    @Override // defpackage.tl7
    public K getMinKey() {
        K[] kArr = this.a;
        if (kArr.length > 0) {
            return kArr[0];
        }
        return null;
    }

    @Override // defpackage.tl7
    public K getPredecessorKey(K k) {
        int iFindKey = findKey(k);
        if (iFindKey == -1) {
            throw new IllegalArgumentException("Can't find predecessor of nonexistent key");
        }
        if (iFindKey > 0) {
            return this.a[iFindKey - 1];
        }
        return null;
    }

    @Override // defpackage.tl7
    public K getSuccessorKey(K k) {
        int iFindKey = findKey(k);
        if (iFindKey == -1) {
            throw new IllegalArgumentException("Can't find successor of nonexistent key");
        }
        K[] kArr = this.a;
        if (iFindKey < kArr.length - 1) {
            return kArr[iFindKey + 1];
        }
        return null;
    }

    @Override // defpackage.tl7
    public void inOrderTraversal(mg8.b<K, V> bVar) {
        int i = 0;
        while (true) {
            K[] kArr = this.a;
            if (i >= kArr.length) {
                return;
            }
            bVar.visitEntry(kArr[i], this.b[i]);
            i++;
        }
    }

    @Override // defpackage.tl7
    public int indexOf(K k) {
        return findKey(k);
    }

    @Override // defpackage.tl7
    public tl7<K, V> insert(K k, V v) {
        int iFindKey = findKey(k);
        if (iFindKey != -1) {
            K[] kArr = this.a;
            if (kArr[iFindKey] == k && this.b[iFindKey] == v) {
                return this;
            }
            return new g70(this.c, replaceInArray(kArr, iFindKey, k), replaceInArray(this.b, iFindKey, v));
        }
        if (this.a.length <= 25) {
            int iFindKeyOrInsertPosition = findKeyOrInsertPosition(k);
            return new g70(this.c, addToArray(this.a, iFindKeyOrInsertPosition, k), addToArray(this.b, iFindKeyOrInsertPosition, v));
        }
        HashMap map = new HashMap(this.a.length + 1);
        int i = 0;
        while (true) {
            K[] kArr2 = this.a;
            if (i >= kArr2.length) {
                map.put(k, v);
                return f6d.fromMap(map, this.c);
            }
            map.put(kArr2[i], this.b[i]);
            i++;
        }
    }

    @Override // defpackage.tl7
    public boolean isEmpty() {
        return this.a.length == 0;
    }

    @Override // defpackage.tl7
    public Iterator<Map.Entry<K, V>> iteratorFrom(K k) {
        return iterator(findKeyOrInsertPosition(k), false);
    }

    @Override // defpackage.tl7
    public tl7<K, V> remove(K k) {
        int iFindKey = findKey(k);
        if (iFindKey == -1) {
            return this;
        }
        return new g70(this.c, removeFromArray(this.a, iFindKey), removeFromArray(this.b, iFindKey));
    }

    @Override // defpackage.tl7
    public Iterator<Map.Entry<K, V>> reverseIterator() {
        return iterator(this.a.length - 1, true);
    }

    @Override // defpackage.tl7
    public Iterator<Map.Entry<K, V>> reverseIteratorFrom(K k) {
        int iFindKeyOrInsertPosition = findKeyOrInsertPosition(k);
        K[] kArr = this.a;
        return (iFindKeyOrInsertPosition >= kArr.length || this.c.compare(kArr[iFindKeyOrInsertPosition], k) != 0) ? iterator(iFindKeyOrInsertPosition - 1, true) : iterator(iFindKeyOrInsertPosition, true);
    }

    @Override // defpackage.tl7
    public int size() {
        return this.a.length;
    }

    @Override // defpackage.tl7, java.lang.Iterable
    public Iterator<Map.Entry<K, V>> iterator() {
        return iterator(0, false);
    }

    private g70(Comparator<K> comparator, K[] kArr, V[] vArr) {
        this.a = kArr;
        this.b = vArr;
        this.c = comparator;
    }
}
