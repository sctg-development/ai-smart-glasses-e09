package defpackage;

import java.lang.Comparable;
import java.util.AbstractMap;
import java.util.AbstractSet;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Set;
import java.util.SortedMap;
import java.util.TreeMap;

/* JADX INFO: loaded from: classes5.dex */
public class l5f<K extends Comparable<K>, V> extends AbstractMap<K, V> {
    public final int a;
    public List<l5f<K, V>.e> b;
    public Map<K, V> c;
    public boolean d;
    public volatile l5f<K, V>.g e;
    public Map<K, V> f;
    public volatile l5f<K, V>.c m;

    /* JADX INFO: Add missing generic type declarations: [FieldDescriptorType] */
    public class a<FieldDescriptorType> extends l5f<FieldDescriptorType, Object> {
        public a(int arraySize) {
            super(arraySize, null);
        }

        @Override // defpackage.l5f
        public void makeImmutable() {
            if (!isImmutable()) {
                for (int i = 0; i < getNumArrayEntries(); i++) {
                    Map.Entry<FieldDescriptorType, Object> arrayEntryAt = getArrayEntryAt(i);
                    if (((ch5.c) arrayEntryAt.getKey()).isRepeated()) {
                        arrayEntryAt.setValue(Collections.unmodifiableList((List) arrayEntryAt.getValue()));
                    }
                }
                for (Map.Entry<FieldDescriptorType, Object> entry : getOverflowEntries()) {
                    if (((ch5.c) entry.getKey()).isRepeated()) {
                        entry.setValue(Collections.unmodifiableList((List) entry.getValue()));
                    }
                }
            }
            super.makeImmutable();
        }

        @Override // defpackage.l5f, java.util.AbstractMap, java.util.Map
        public /* bridge */ /* synthetic */ Object put(Object key, Object value) {
            return super.put((Comparable) key, value);
        }
    }

    public class b implements Iterator<Map.Entry<K, V>> {
        public int a;
        public Iterator<Map.Entry<K, V>> b;

        private b() {
            this.a = l5f.this.b.size();
        }

        private Iterator<Map.Entry<K, V>> getOverflowIterator() {
            if (this.b == null) {
                this.b = l5f.this.f.entrySet().iterator();
            }
            return this.b;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            int i = this.a;
            return (i > 0 && i <= l5f.this.b.size()) || getOverflowIterator().hasNext();
        }

        @Override // java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException();
        }

        @Override // java.util.Iterator
        public Map.Entry<K, V> next() {
            if (getOverflowIterator().hasNext()) {
                return getOverflowIterator().next();
            }
            List list = l5f.this.b;
            int i = this.a - 1;
            this.a = i;
            return (Map.Entry) list.get(i);
        }

        public /* synthetic */ b(l5f l5fVar, a aVar) {
            this();
        }
    }

    public class c extends l5f<K, V>.g {
        private c() {
            super(l5f.this, null);
        }

        @Override // l5f.g, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public Iterator<Map.Entry<K, V>> iterator() {
            return new b(l5f.this, null);
        }

        public /* synthetic */ c(l5f l5fVar, a aVar) {
            this();
        }
    }

    public static class d {
        public static final Iterator<Object> a = new a();
        public static final Iterable<Object> b = new b();

        public class a implements Iterator<Object> {
            @Override // java.util.Iterator
            public boolean hasNext() {
                return false;
            }

            @Override // java.util.Iterator
            public Object next() {
                throw new NoSuchElementException();
            }

            @Override // java.util.Iterator
            public void remove() {
                throw new UnsupportedOperationException();
            }
        }

        public class b implements Iterable<Object> {
            @Override // java.lang.Iterable
            public Iterator<Object> iterator() {
                return d.a;
            }
        }

        private d() {
        }

        public static <T> Iterable<T> b() {
            return (Iterable<T>) b;
        }
    }

    public class e implements Map.Entry<K, V>, Comparable<l5f<K, V>.e> {
        public final K a;
        public V b;

        public e(final l5f this$0, Map.Entry<K, V> copy) {
            this(copy.getKey(), copy.getValue());
        }

        @Override // java.util.Map.Entry
        public boolean equals(Object o) {
            if (o == this) {
                return true;
            }
            if (!(o instanceof Map.Entry)) {
                return false;
            }
            Map.Entry entry = (Map.Entry) o;
            return equals(this.a, entry.getKey()) && equals(this.b, entry.getValue());
        }

        @Override // java.util.Map.Entry
        public V getValue() {
            return this.b;
        }

        @Override // java.util.Map.Entry
        public int hashCode() {
            K k = this.a;
            int iHashCode = k == null ? 0 : k.hashCode();
            V v = this.b;
            return iHashCode ^ (v != null ? v.hashCode() : 0);
        }

        @Override // java.util.Map.Entry
        public V setValue(V newValue) {
            l5f.this.checkMutable();
            V v = this.b;
            this.b = newValue;
            return v;
        }

        public String toString() {
            return this.a + "=" + this.b;
        }

        public e(K key, V value) {
            this.a = key;
            this.b = value;
        }

        @Override // java.lang.Comparable
        public int compareTo(l5f<K, V>.e other) {
            return getKey().compareTo(other.getKey());
        }

        @Override // java.util.Map.Entry
        public K getKey() {
            return this.a;
        }

        private boolean equals(Object o1, Object o2) {
            if (o1 == null) {
                return o2 == null;
            }
            return o1.equals(o2);
        }
    }

    public class f implements Iterator<Map.Entry<K, V>> {
        public int a;
        public boolean b;
        public Iterator<Map.Entry<K, V>> c;

        private f() {
            this.a = -1;
        }

        private Iterator<Map.Entry<K, V>> getOverflowIterator() {
            if (this.c == null) {
                this.c = l5f.this.c.entrySet().iterator();
            }
            return this.c;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            if (this.a + 1 >= l5f.this.b.size()) {
                return !l5f.this.c.isEmpty() && getOverflowIterator().hasNext();
            }
            return true;
        }

        @Override // java.util.Iterator
        public void remove() {
            if (!this.b) {
                throw new IllegalStateException("remove() was called before next()");
            }
            this.b = false;
            l5f.this.checkMutable();
            if (this.a >= l5f.this.b.size()) {
                getOverflowIterator().remove();
                return;
            }
            l5f l5fVar = l5f.this;
            int i = this.a;
            this.a = i - 1;
            l5fVar.removeArrayEntryAt(i);
        }

        @Override // java.util.Iterator
        public Map.Entry<K, V> next() {
            this.b = true;
            int i = this.a + 1;
            this.a = i;
            return i < l5f.this.b.size() ? (Map.Entry) l5f.this.b.get(this.a) : getOverflowIterator().next();
        }

        public /* synthetic */ f(l5f l5fVar, a aVar) {
            this();
        }
    }

    public class g extends AbstractSet<Map.Entry<K, V>> {
        private g() {
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public void clear() {
            l5f.this.clear();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(Object o) {
            Map.Entry entry = (Map.Entry) o;
            Object obj = l5f.this.get(entry.getKey());
            Object value = entry.getValue();
            return obj == value || (obj != null && obj.equals(value));
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public Iterator<Map.Entry<K, V>> iterator() {
            return new f(l5f.this, null);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean remove(Object o) {
            Map.Entry entry = (Map.Entry) o;
            if (!contains(entry)) {
                return false;
            }
            l5f.this.remove(entry.getKey());
            return true;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            return l5f.this.size();
        }

        public /* synthetic */ g(l5f l5fVar, a aVar) {
            this();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean add(Map.Entry<K, V> entry) {
            if (contains(entry)) {
                return false;
            }
            l5f.this.put((Comparable) entry.getKey(), (Object) entry.getValue());
            return true;
        }
    }

    public /* synthetic */ l5f(int i, a aVar) {
        this(i);
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0026  */
    /* JADX WARN: Code duplicated, block: B:17:0x0042  */
    /* JADX WARN: Code duplicated, block: B:21:0x0040 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:22:0x0046 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:23:0x003c A[SYNTHETIC] */
    private int binarySearchInArray(K key) {
        int i;
        int i2;
        int i3;
        int iCompareTo;
        int size = this.b.size();
        int i4 = size - 1;
        if (i4 < 0) {
            i = 0;
            while (i <= i4) {
                i3 = (i + i4) / 2;
                iCompareTo = key.compareTo(this.b.get(i3).getKey());
                if (iCompareTo < 0) {
                    i4 = i3 - 1;
                } else {
                    if (iCompareTo > 0) {
                        return i3;
                    }
                    i = i3 + 1;
                }
            }
            i2 = i + 1;
        } else {
            int iCompareTo2 = key.compareTo(this.b.get(i4).getKey());
            if (iCompareTo2 > 0) {
                i2 = size + 1;
            } else {
                if (iCompareTo2 == 0) {
                    return i4;
                }
                i = 0;
                while (i <= i4) {
                    i3 = (i + i4) / 2;
                    iCompareTo = key.compareTo(this.b.get(i3).getKey());
                    if (iCompareTo < 0) {
                        i4 = i3 - 1;
                    } else {
                        if (iCompareTo > 0) {
                            return i3;
                        }
                        i = i3 + 1;
                    }
                }
                i2 = i + 1;
            }
        }
        return -i2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void checkMutable() {
        if (this.d) {
            throw new UnsupportedOperationException();
        }
    }

    private void ensureEntryArrayMutable() {
        checkMutable();
        if (!this.b.isEmpty() || (this.b instanceof ArrayList)) {
            return;
        }
        this.b = new ArrayList(this.a);
    }

    private SortedMap<K, V> getOverflowEntriesMutable() {
        checkMutable();
        if (this.c.isEmpty() && !(this.c instanceof TreeMap)) {
            TreeMap treeMap = new TreeMap();
            this.c = treeMap;
            this.f = treeMap.descendingMap();
        }
        return (SortedMap) this.c;
    }

    public static <FieldDescriptorType extends ch5.c<FieldDescriptorType>> l5f<FieldDescriptorType, Object> h(int arraySize) {
        return new a(arraySize);
    }

    public static <K extends Comparable<K>, V> l5f<K, V> i(int arraySize) {
        return new l5f<>(arraySize);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public V removeArrayEntryAt(int index) {
        checkMutable();
        V value = this.b.remove(index).getValue();
        if (!this.c.isEmpty()) {
            Iterator<Map.Entry<K, V>> it = getOverflowEntriesMutable().entrySet().iterator();
            this.b.add(new e(this, it.next()));
            it.remove();
        }
        return value;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public void clear() {
        checkMutable();
        if (!this.b.isEmpty()) {
            this.b.clear();
        }
        if (this.c.isEmpty()) {
            return;
        }
        this.c.clear();
    }

    @Override // java.util.AbstractMap, java.util.Map
    public boolean containsKey(Object o) {
        Comparable comparable = (Comparable) o;
        return binarySearchInArray(comparable) >= 0 || this.c.containsKey(comparable);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Set<Map.Entry<K, V>> entrySet() {
        if (this.e == null) {
            this.e = new g(this, null);
        }
        return this.e;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof l5f)) {
            return super.equals(o);
        }
        l5f l5fVar = (l5f) o;
        int size = size();
        if (size != l5fVar.size()) {
            return false;
        }
        int numArrayEntries = getNumArrayEntries();
        if (numArrayEntries != l5fVar.getNumArrayEntries()) {
            return entrySet().equals(l5fVar.entrySet());
        }
        for (int i = 0; i < numArrayEntries; i++) {
            if (!getArrayEntryAt(i).equals(l5fVar.getArrayEntryAt(i))) {
                return false;
            }
        }
        if (numArrayEntries != size) {
            return this.c.equals(l5fVar.c);
        }
        return true;
    }

    public Set<Map.Entry<K, V>> f() {
        if (this.m == null) {
            this.m = new c(this, null);
        }
        return this.m;
    }

    public Iterable<Map.Entry<K, V>> g() {
        return this.f.isEmpty() ? d.b() : this.f.entrySet();
    }

    @Override // java.util.AbstractMap, java.util.Map
    public V get(Object o) {
        Comparable comparable = (Comparable) o;
        int iBinarySearchInArray = binarySearchInArray(comparable);
        return iBinarySearchInArray >= 0 ? this.b.get(iBinarySearchInArray).getValue() : this.c.get(comparable);
    }

    public Map.Entry<K, V> getArrayEntryAt(int index) {
        return this.b.get(index);
    }

    public int getNumArrayEntries() {
        return this.b.size();
    }

    public int getNumOverflowEntries() {
        return this.c.size();
    }

    public Iterable<Map.Entry<K, V>> getOverflowEntries() {
        return this.c.isEmpty() ? d.b() : this.c.entrySet();
    }

    @Override // java.util.AbstractMap, java.util.Map
    public int hashCode() {
        int numArrayEntries = getNumArrayEntries();
        int iHashCode = 0;
        for (int i = 0; i < numArrayEntries; i++) {
            iHashCode += this.b.get(i).hashCode();
        }
        return getNumOverflowEntries() > 0 ? iHashCode + this.c.hashCode() : iHashCode;
    }

    public boolean isImmutable() {
        return this.d;
    }

    public void makeImmutable() {
        if (this.d) {
            return;
        }
        this.c = this.c.isEmpty() ? Collections.emptyMap() : Collections.unmodifiableMap(this.c);
        this.f = this.f.isEmpty() ? Collections.emptyMap() : Collections.unmodifiableMap(this.f);
        this.d = true;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public V remove(Object o) {
        checkMutable();
        Comparable comparable = (Comparable) o;
        int iBinarySearchInArray = binarySearchInArray(comparable);
        if (iBinarySearchInArray >= 0) {
            return removeArrayEntryAt(iBinarySearchInArray);
        }
        if (this.c.isEmpty()) {
            return null;
        }
        return this.c.remove(comparable);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public int size() {
        return this.b.size() + this.c.size();
    }

    private l5f(int arraySize) {
        this.a = arraySize;
        this.b = Collections.emptyList();
        this.c = Collections.emptyMap();
        this.f = Collections.emptyMap();
    }

    @Override // java.util.AbstractMap, java.util.Map
    public V put(K k, V v) {
        checkMutable();
        int iBinarySearchInArray = binarySearchInArray(k);
        if (iBinarySearchInArray >= 0) {
            return this.b.get(iBinarySearchInArray).setValue(v);
        }
        ensureEntryArrayMutable();
        int i = -(iBinarySearchInArray + 1);
        if (i >= this.a) {
            return getOverflowEntriesMutable().put(k, v);
        }
        int size = this.b.size();
        int i2 = this.a;
        if (size == i2) {
            l5f<K, V>.e eVarRemove = this.b.remove(i2 - 1);
            getOverflowEntriesMutable().put(eVarRemove.getKey(), eVarRemove.getValue());
        }
        this.b.add(i, new e(k, v));
        return null;
    }
}
