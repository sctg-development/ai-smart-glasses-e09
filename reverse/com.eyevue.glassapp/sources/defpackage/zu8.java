package defpackage;

import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.util.AbstractSequentialList;
import java.util.Collection;
import java.util.Collections;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Objects;
import java.util.Set;

/* JADX INFO: loaded from: classes5.dex */
@d17(emulated = true, serializable = true)
@np4
public class zu8<K, V> extends f3<K, V> implements lw8<K, V>, Serializable {

    @g17
    @i48
    private static final long serialVersionUID = 0;
    public transient Map<K, f<K, V>> C;
    public transient int F;
    public transient int H;

    @tv1
    public transient g<K, V> f;

    @tv1
    public transient g<K, V> m;

    public class a extends AbstractSequentialList<V> {
        public final /* synthetic */ Object a;
        public final /* synthetic */ zu8 b;

        public a(final zu8 this$0, final Object val$key) {
            this.a = val$key;
            this.b = this$0;
        }

        @Override // java.util.AbstractSequentialList, java.util.AbstractList, java.util.List
        public ListIterator<V> listIterator(int index) {
            return new i(this.a, index);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public int size() {
            f fVar = (f) this.b.C.get(this.a);
            if (fVar == null) {
                return 0;
            }
            return fVar.c;
        }
    }

    public class b extends AbstractSequentialList<Map.Entry<K, V>> {
        public b() {
        }

        @Override // java.util.AbstractSequentialList, java.util.AbstractList, java.util.List
        public ListIterator<Map.Entry<K, V>> listIterator(int index) {
            return new h(index);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public int size() {
            return zu8.this.F;
        }
    }

    public class c extends sne.k<K> {
        public c() {
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(@tv1 Object key) {
            return zu8.this.containsKey(key);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public Iterator<K> iterator() {
            return new e(zu8.this, null);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean remove(@tv1 Object o) {
            return !zu8.this.removeAll(o).isEmpty();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            return zu8.this.C.size();
        }
    }

    public class d extends AbstractSequentialList<V> {

        public class a extends qng<Map.Entry<K, V>, V> {
            public final /* synthetic */ h b;
            public final /* synthetic */ d c;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(final d this$1, ListIterator backingIterator, final h val$nodeItr) {
                super(backingIterator);
                this.b = val$nodeItr;
                this.c = this$1;
            }

            @Override // defpackage.png
            @kzb
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public V a(Map.Entry<K, V> entry) {
                return entry.getValue();
            }

            @Override // defpackage.qng, java.util.ListIterator
            public void set(@kzb V value) {
                this.b.a(value);
            }
        }

        public d() {
        }

        @Override // java.util.AbstractSequentialList, java.util.AbstractList, java.util.List
        public ListIterator<V> listIterator(int index) {
            h hVar = new h(index);
            return new a(this, hVar, hVar);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public int size() {
            return zu8.this.F;
        }
    }

    public static class f<K, V> {
        public g<K, V> a;
        public g<K, V> b;
        public int c;

        public f(g<K, V> firstNode) {
            this.a = firstNode;
            this.b = firstNode;
            firstNode.f = null;
            firstNode.e = null;
            this.c = 1;
        }
    }

    public static final class g<K, V> extends y2<K, V> {

        @kzb
        public final K a;

        @kzb
        public V b;

        @tv1
        public g<K, V> c;

        @tv1
        public g<K, V> d;

        @tv1
        public g<K, V> e;

        @tv1
        public g<K, V> f;

        public g(@kzb K key, @kzb V value) {
            this.a = key;
            this.b = value;
        }

        @Override // defpackage.y2, java.util.Map.Entry
        @kzb
        public K getKey() {
            return this.a;
        }

        @Override // defpackage.y2, java.util.Map.Entry
        @kzb
        public V getValue() {
            return this.b;
        }

        @Override // defpackage.y2, java.util.Map.Entry
        @kzb
        public V setValue(@kzb V newValue) {
            V v = this.b;
            this.b = newValue;
            return v;
        }
    }

    public class h implements ListIterator<Map.Entry<K, V>> {
        public int a;

        @tv1
        public g<K, V> b;

        @tv1
        public g<K, V> c;

        @tv1
        public g<K, V> d;
        public int e;

        public h(int index) {
            this.e = zu8.this.H;
            int size = zu8.this.size();
            bqc.checkPositionIndex(index, size);
            if (index < size / 2) {
                this.b = zu8.this.f;
                while (true) {
                    int i = index - 1;
                    if (index <= 0) {
                        break;
                    }
                    next();
                    index = i;
                }
            } else {
                this.d = zu8.this.m;
                this.a = size;
                while (true) {
                    int i2 = index + 1;
                    if (index >= size) {
                        break;
                    }
                    previous();
                    index = i2;
                }
            }
            this.c = null;
        }

        private void checkForConcurrentModification() {
            if (zu8.this.H != this.e) {
                throw new ConcurrentModificationException();
            }
        }

        public void a(@kzb V value) {
            bqc.checkState(this.c != null);
            this.c.b = value;
        }

        @Override // java.util.ListIterator, java.util.Iterator
        public boolean hasNext() {
            checkForConcurrentModification();
            return this.b != null;
        }

        @Override // java.util.ListIterator
        public boolean hasPrevious() {
            checkForConcurrentModification();
            return this.d != null;
        }

        @Override // java.util.ListIterator
        public int nextIndex() {
            return this.a;
        }

        @Override // java.util.ListIterator
        public int previousIndex() {
            return this.a - 1;
        }

        @Override // java.util.ListIterator, java.util.Iterator
        public void remove() {
            checkForConcurrentModification();
            bqc.checkState(this.c != null, "no calls to next() since the last call to remove()");
            g<K, V> gVar = this.c;
            if (gVar != this.b) {
                this.d = gVar.d;
                this.a--;
            } else {
                this.b = gVar.c;
            }
            zu8.this.removeNode(gVar);
            this.c = null;
            this.e = zu8.this.H;
        }

        @Override // java.util.ListIterator
        public void add(Map.Entry<K, V> e) {
            throw new UnsupportedOperationException();
        }

        @Override // java.util.ListIterator, java.util.Iterator
        @vn1
        public g<K, V> next() {
            checkForConcurrentModification();
            g<K, V> gVar = this.b;
            if (gVar == null) {
                throw new NoSuchElementException();
            }
            this.c = gVar;
            this.d = gVar;
            this.b = gVar.c;
            this.a++;
            return gVar;
        }

        @Override // java.util.ListIterator
        @vn1
        public g<K, V> previous() {
            checkForConcurrentModification();
            g<K, V> gVar = this.d;
            if (gVar == null) {
                throw new NoSuchElementException();
            }
            this.c = gVar;
            this.b = gVar;
            this.d = gVar.d;
            this.a--;
            return gVar;
        }

        @Override // java.util.ListIterator
        public void set(Map.Entry<K, V> e) {
            throw new UnsupportedOperationException();
        }
    }

    public zu8() {
        this(12);
    }

    /* JADX INFO: Access modifiers changed from: private */
    @vn1
    public g<K, V> addNode(@kzb K key, @kzb V value, @tv1 g<K, V> nextSibling) {
        g<K, V> gVar = new g<>(key, value);
        if (this.f == null) {
            this.m = gVar;
            this.f = gVar;
            this.C.put(key, new f<>(gVar));
            this.H++;
        } else if (nextSibling == null) {
            g<K, V> gVar2 = this.m;
            Objects.requireNonNull(gVar2);
            gVar2.c = gVar;
            gVar.d = this.m;
            this.m = gVar;
            f<K, V> fVar = this.C.get(key);
            if (fVar == null) {
                this.C.put(key, new f<>(gVar));
                this.H++;
            } else {
                fVar.c++;
                g<K, V> gVar3 = fVar.b;
                gVar3.e = gVar;
                gVar.f = gVar3;
                fVar.b = gVar;
            }
        } else {
            f<K, V> fVar2 = this.C.get(key);
            Objects.requireNonNull(fVar2);
            fVar2.c++;
            gVar.d = nextSibling.d;
            gVar.f = nextSibling.f;
            gVar.c = nextSibling;
            gVar.e = nextSibling;
            g<K, V> gVar4 = nextSibling.f;
            if (gVar4 == null) {
                fVar2.a = gVar;
            } else {
                gVar4.e = gVar;
            }
            g<K, V> gVar5 = nextSibling.d;
            if (gVar5 == null) {
                this.f = gVar;
            } else {
                gVar5.c = gVar;
            }
            nextSibling.d = gVar;
            nextSibling.f = gVar;
        }
        this.F++;
        return gVar;
    }

    public static <K, V> zu8<K, V> create() {
        return new zu8<>();
    }

    private List<V> getCopy(@kzb K key) {
        return Collections.unmodifiableList(dy8.newArrayList(new i(key)));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @g17
    @i48
    private void readObject(ObjectInputStream stream) throws ClassNotFoundException, IOException {
        stream.defaultReadObject();
        this.C = yc2.create();
        int i2 = stream.readInt();
        for (int i3 = 0; i3 < i2; i3++) {
            put(stream.readObject(), stream.readObject());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void removeAllNodes(@kzb K key) {
        f48.b(new i(key));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void removeNode(g<K, V> node) {
        g<K, V> gVar = node.d;
        if (gVar != null) {
            gVar.c = node.c;
        } else {
            this.f = node.c;
        }
        g<K, V> gVar2 = node.c;
        if (gVar2 != null) {
            gVar2.d = gVar;
        } else {
            this.m = gVar;
        }
        if (node.f == null && node.e == null) {
            f<K, V> fVarRemove = this.C.remove(node.a);
            Objects.requireNonNull(fVarRemove);
            fVarRemove.c = 0;
            this.H++;
        } else {
            f<K, V> fVar = this.C.get(node.a);
            Objects.requireNonNull(fVar);
            fVar.c--;
            g<K, V> gVar3 = node.f;
            if (gVar3 == null) {
                g<K, V> gVar4 = node.e;
                Objects.requireNonNull(gVar4);
                fVar.a = gVar4;
            } else {
                gVar3.e = node.e;
            }
            g<K, V> gVar5 = node.e;
            if (gVar5 == null) {
                g<K, V> gVar6 = node.f;
                Objects.requireNonNull(gVar6);
                fVar.b = gVar6;
            } else {
                gVar5.f = node.f;
            }
        }
        this.F--;
    }

    @g17
    @i48
    private void writeObject(ObjectOutputStream stream) throws IOException {
        stream.defaultWriteObject();
        stream.writeInt(size());
        for (Map.Entry<K, V> entry : entries()) {
            stream.writeObject(entry.getKey());
            stream.writeObject(entry.getValue());
        }
    }

    @Override // defpackage.f3
    public Map<K, Collection<V>> a() {
        return new hna.a(this);
    }

    @Override // defpackage.f3, defpackage.ena
    public /* bridge */ /* synthetic */ Map asMap() {
        return super.asMap();
    }

    @Override // defpackage.f3
    public Set<K> c() {
        return new c();
    }

    @Override // defpackage.ena
    public void clear() {
        this.f = null;
        this.m = null;
        this.C.clear();
        this.F = 0;
        this.H++;
    }

    @Override // defpackage.f3, defpackage.ena
    public /* bridge */ /* synthetic */ boolean containsEntry(@tv1 Object key, @tv1 Object value) {
        return super.containsEntry(key, value);
    }

    @Override // defpackage.ena
    public boolean containsKey(@tv1 Object key) {
        return this.C.containsKey(key);
    }

    @Override // defpackage.f3, defpackage.ena
    public boolean containsValue(@tv1 Object value) {
        return values().contains(value);
    }

    @Override // defpackage.f3
    public nna<K> d() {
        return new hna.g(this);
    }

    @Override // defpackage.f3, defpackage.ena
    public /* bridge */ /* synthetic */ boolean equals(@tv1 Object object) {
        return super.equals(object);
    }

    @Override // defpackage.f3
    public Iterator<Map.Entry<K, V>> f() {
        throw new AssertionError("should never be called");
    }

    @Override // defpackage.f3, defpackage.ena
    public /* bridge */ /* synthetic */ int hashCode() {
        return super.hashCode();
    }

    @Override // defpackage.f3, defpackage.ena
    public boolean isEmpty() {
        return this.f == null;
    }

    @Override // defpackage.f3, defpackage.ena
    public /* bridge */ /* synthetic */ Set keySet() {
        return super.keySet();
    }

    @Override // defpackage.f3, defpackage.ena
    public /* bridge */ /* synthetic */ nna keys() {
        return super.keys();
    }

    @Override // defpackage.f3
    /* JADX INFO: renamed from: p, reason: merged with bridge method [inline-methods] */
    public List<Map.Entry<K, V>> b() {
        return new b();
    }

    @Override // defpackage.f3, defpackage.ena
    @vn1
    public boolean put(@kzb K key, @kzb V value) {
        addNode(key, value, null);
        return true;
    }

    @Override // defpackage.f3, defpackage.ena
    @vn1
    public /* bridge */ /* synthetic */ boolean putAll(ena multimap) {
        return super.putAll(multimap);
    }

    @Override // defpackage.f3
    /* JADX INFO: renamed from: q, reason: merged with bridge method [inline-methods] */
    public List<V> e() {
        return new d();
    }

    @Override // defpackage.f3, defpackage.ena
    @vn1
    public /* bridge */ /* synthetic */ boolean remove(@tv1 Object key, @tv1 Object value) {
        return super.remove(key, value);
    }

    @Override // defpackage.ena
    public int size() {
        return this.F;
    }

    @Override // defpackage.f3
    public /* bridge */ /* synthetic */ String toString() {
        return super.toString();
    }

    private zu8(int expectedKeys) {
        this.C = qfc.d(expectedKeys);
    }

    public static <K, V> zu8<K, V> create(int expectedKeys) {
        return new zu8<>(expectedKeys);
    }

    @Override // defpackage.f3, defpackage.ena
    public List<Map.Entry<K, V>> entries() {
        return (List) super.entries();
    }

    @Override // defpackage.ena
    public List<V> get(@kzb final K key) {
        return new a(this, key);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.f3, defpackage.ena
    @vn1
    public /* bridge */ /* synthetic */ boolean putAll(@kzb Object key, Iterable values) {
        return super.putAll(key, values);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.ena
    @vn1
    public List<V> removeAll(@tv1 Object key) {
        List<V> copy = getCopy(key);
        removeAllNodes(key);
        return copy;
    }

    @Override // defpackage.f3, defpackage.ena
    @vn1
    public List<V> replaceValues(@kzb K key, Iterable<? extends V> values) {
        List<V> copy = getCopy(key);
        i iVar = new i(key);
        Iterator<? extends V> it = values.iterator();
        while (iVar.hasNext() && it.hasNext()) {
            iVar.next();
            iVar.set(it.next());
        }
        while (iVar.hasNext()) {
            iVar.next();
            iVar.remove();
        }
        while (it.hasNext()) {
            iVar.add(it.next());
        }
        return copy;
    }

    @Override // defpackage.f3, defpackage.ena
    public List<V> values() {
        return (List) super.values();
    }

    public static <K, V> zu8<K, V> create(ena<? extends K, ? extends V> multimap) {
        return new zu8<>(multimap);
    }

    public class e implements Iterator<K> {
        public final Set<K> a;

        @tv1
        public g<K, V> b;

        @tv1
        public g<K, V> c;
        public int d;

        private e() {
            this.a = sne.newHashSetWithExpectedSize(zu8.this.keySet().size());
            this.b = zu8.this.f;
            this.d = zu8.this.H;
        }

        private void checkForConcurrentModification() {
            if (zu8.this.H != this.d) {
                throw new ConcurrentModificationException();
            }
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            checkForConcurrentModification();
            return this.b != null;
        }

        @Override // java.util.Iterator
        @kzb
        public K next() {
            g<K, V> gVar;
            checkForConcurrentModification();
            g<K, V> gVar2 = this.b;
            if (gVar2 == null) {
                throw new NoSuchElementException();
            }
            this.c = gVar2;
            this.a.add(gVar2.a);
            do {
                gVar = this.b.c;
                this.b = gVar;
                if (gVar == null) {
                    break;
                }
            } while (!this.a.add(gVar.a));
            return this.c.a;
        }

        @Override // java.util.Iterator
        public void remove() {
            checkForConcurrentModification();
            bqc.checkState(this.c != null, "no calls to next() since the last call to remove()");
            zu8.this.removeAllNodes(this.c.a);
            this.c = null;
            this.d = zu8.this.H;
        }

        public /* synthetic */ e(zu8 zu8Var, a aVar) {
            this();
        }
    }

    public class i implements ListIterator<V> {

        @kzb
        public final K a;
        public int b;

        @tv1
        public g<K, V> c;

        @tv1
        public g<K, V> d;

        @tv1
        public g<K, V> e;

        public i(K key) {
            this.a = key;
            f fVar = (f) zu8.this.C.get(key);
            this.c = fVar == null ? null : fVar.a;
        }

        @Override // java.util.ListIterator
        public void add(@kzb V value) {
            this.e = zu8.this.addNode(this.a, value, this.c);
            this.b++;
            this.d = null;
        }

        @Override // java.util.ListIterator, java.util.Iterator
        public boolean hasNext() {
            return this.c != null;
        }

        @Override // java.util.ListIterator
        public boolean hasPrevious() {
            return this.e != null;
        }

        @Override // java.util.ListIterator, java.util.Iterator
        @vn1
        @kzb
        public V next() {
            g<K, V> gVar = this.c;
            if (gVar == null) {
                throw new NoSuchElementException();
            }
            this.d = gVar;
            this.e = gVar;
            this.c = gVar.e;
            this.b++;
            return gVar.b;
        }

        @Override // java.util.ListIterator
        public int nextIndex() {
            return this.b;
        }

        @Override // java.util.ListIterator
        @vn1
        @kzb
        public V previous() {
            g<K, V> gVar = this.e;
            if (gVar == null) {
                throw new NoSuchElementException();
            }
            this.d = gVar;
            this.c = gVar;
            this.e = gVar.f;
            this.b--;
            return gVar.b;
        }

        @Override // java.util.ListIterator
        public int previousIndex() {
            return this.b - 1;
        }

        @Override // java.util.ListIterator, java.util.Iterator
        public void remove() {
            bqc.checkState(this.d != null, "no calls to next() since the last call to remove()");
            g<K, V> gVar = this.d;
            if (gVar != this.c) {
                this.e = gVar.f;
                this.b--;
            } else {
                this.c = gVar.e;
            }
            zu8.this.removeNode(gVar);
            this.d = null;
        }

        @Override // java.util.ListIterator
        public void set(@kzb V value) {
            bqc.checkState(this.d != null);
            this.d.b = value;
        }

        public i(K key, int index) {
            f fVar = (f) zu8.this.C.get(key);
            int i = fVar == null ? 0 : fVar.c;
            bqc.checkPositionIndex(index, i);
            if (index >= i / 2) {
                this.e = fVar == null ? null : fVar.b;
                this.b = i;
                while (true) {
                    int i2 = index + 1;
                    if (index >= i) {
                        break;
                    }
                    previous();
                    index = i2;
                }
            } else {
                this.c = fVar == null ? null : fVar.a;
                while (true) {
                    int i3 = index - 1;
                    if (index <= 0) {
                        break;
                    }
                    next();
                    index = i3;
                }
            }
            this.a = key;
            this.d = null;
        }
    }

    private zu8(ena<? extends K, ? extends V> multimap) {
        this(multimap.keySet().size());
        putAll(multimap);
    }
}
