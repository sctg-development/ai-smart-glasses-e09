package defpackage;

import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.util.Arrays;
import java.util.Collection;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Objects;
import java.util.Set;

/* JADX INFO: loaded from: classes5.dex */
@d17(emulated = true, serializable = true)
@np4
public final class tu8<K, V> extends uu8<K, V> {
    public static final int H = 16;
    public static final int L = 2;

    @nkh
    public static final double M = 1.0d;

    @g17
    @i48
    private static final long serialVersionUID = 1;

    @nkh
    public transient int C;
    public transient b<K, V> F;

    public class a implements Iterator<Map.Entry<K, V>> {
        public b<K, V> a;

        @tv1
        public b<K, V> b;

        public a() {
            this.a = tu8.this.F.getSuccessorInMultimap();
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.a != tu8.this.F;
        }

        @Override // java.util.Iterator
        public void remove() {
            bqc.checkState(this.b != null, "no calls to next() since the last call to remove()");
            tu8.this.remove(this.b.getKey(), this.b.getValue());
            this.b = null;
        }

        @Override // java.util.Iterator
        public Map.Entry<K, V> next() {
            if (!hasNext()) {
                throw new NoSuchElementException();
            }
            b<K, V> bVar = this.a;
            this.b = bVar;
            this.a = bVar.getSuccessorInMultimap();
            return bVar;
        }
    }

    @nkh
    public static final class b<K, V> extends kk7<K, V> implements d<K, V> {

        @tv1
        public b<K, V> C;
        public final int c;

        @tv1
        public b<K, V> d;

        @tv1
        public d<K, V> e;

        @tv1
        public d<K, V> f;

        @tv1
        public b<K, V> m;

        public b(@kzb K key, @kzb V value, int smearedValueHash, @tv1 b<K, V> nextInValueBucket) {
            super(key, value);
            this.c = smearedValueHash;
            this.d = nextInValueBucket;
        }

        public static <K, V> b<K, V> b() {
            return new b<>(null, null, 0, null);
        }

        public boolean a(@tv1 Object v, int smearedVHash) {
            return this.c == smearedVHash && v3b.equal(getValue(), v);
        }

        public b<K, V> getPredecessorInMultimap() {
            b<K, V> bVar = this.m;
            Objects.requireNonNull(bVar);
            return bVar;
        }

        @Override // tu8.d
        public d<K, V> getPredecessorInValueSet() {
            d<K, V> dVar = this.e;
            Objects.requireNonNull(dVar);
            return dVar;
        }

        public b<K, V> getSuccessorInMultimap() {
            b<K, V> bVar = this.C;
            Objects.requireNonNull(bVar);
            return bVar;
        }

        @Override // tu8.d
        public d<K, V> getSuccessorInValueSet() {
            d<K, V> dVar = this.f;
            Objects.requireNonNull(dVar);
            return dVar;
        }

        public void setPredecessorInMultimap(b<K, V> multimapPredecessor) {
            this.m = multimapPredecessor;
        }

        @Override // tu8.d
        public void setPredecessorInValueSet(d<K, V> entry) {
            this.e = entry;
        }

        public void setSuccessorInMultimap(b<K, V> multimapSuccessor) {
            this.C = multimapSuccessor;
        }

        @Override // tu8.d
        public void setSuccessorInValueSet(d<K, V> entry) {
            this.f = entry;
        }
    }

    @nkh
    public final class c extends sne.k<V> implements d<K, V> {

        @kzb
        public final K a;

        @nkh
        public b<K, V>[] b;
        public int c = 0;
        public int d = 0;
        public d<K, V> e = this;
        public d<K, V> f = this;

        public class a implements Iterator<V> {
            public d<K, V> a;

            @tv1
            public b<K, V> b;
            public int c;

            public a() {
                this.a = c.this.e;
                this.c = c.this.d;
            }

            private void checkForComodification() {
                if (c.this.d != this.c) {
                    throw new ConcurrentModificationException();
                }
            }

            @Override // java.util.Iterator
            public boolean hasNext() {
                checkForComodification();
                return this.a != c.this;
            }

            @Override // java.util.Iterator
            @kzb
            public V next() {
                if (!hasNext()) {
                    throw new NoSuchElementException();
                }
                b<K, V> bVar = (b) this.a;
                V value = bVar.getValue();
                this.b = bVar;
                this.a = bVar.getSuccessorInValueSet();
                return value;
            }

            @Override // java.util.Iterator
            public void remove() {
                checkForComodification();
                bqc.checkState(this.b != null, "no calls to next() since the last call to remove()");
                c.this.remove(this.b.getValue());
                this.c = c.this.d;
                this.b = null;
            }
        }

        public c(K key, int expectedValues) {
            this.a = key;
            this.b = new b[q57.a(expectedValues, 1.0d)];
        }

        private int mask() {
            return this.b.length - 1;
        }

        private void rehashIfNecessary() {
            if (q57.b(this.c, this.b.length, 1.0d)) {
                int length = this.b.length * 2;
                b<K, V>[] bVarArr = new b[length];
                this.b = bVarArr;
                int i = length - 1;
                for (d<K, V> successorInValueSet = this.e; successorInValueSet != this; successorInValueSet = successorInValueSet.getSuccessorInValueSet()) {
                    b<K, V> bVar = (b) successorInValueSet;
                    int i2 = bVar.c & i;
                    bVar.d = bVarArr[i2];
                    bVarArr[i2] = bVar;
                }
            }
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean add(@kzb V value) {
            int iD = q57.d(value);
            int iMask = mask() & iD;
            b<K, V> bVar = this.b[iMask];
            for (b<K, V> bVar2 = bVar; bVar2 != null; bVar2 = bVar2.d) {
                if (bVar2.a(value, iD)) {
                    return false;
                }
            }
            b<K, V> bVar3 = new b<>(this.a, value, iD, bVar);
            tu8.succeedsInValueSet(this.f, bVar3);
            tu8.succeedsInValueSet(bVar3, this);
            tu8.succeedsInMultimap(tu8.this.F.getPredecessorInMultimap(), bVar3);
            tu8.succeedsInMultimap(bVar3, tu8.this.F);
            this.b[iMask] = bVar3;
            this.c++;
            this.d++;
            rehashIfNecessary();
            return true;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public void clear() {
            Arrays.fill(this.b, (Object) null);
            this.c = 0;
            for (d<K, V> successorInValueSet = this.e; successorInValueSet != this; successorInValueSet = successorInValueSet.getSuccessorInValueSet()) {
                tu8.deleteFromMultimap((b) successorInValueSet);
            }
            tu8.succeedsInValueSet(this, this);
            this.d++;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(@tv1 Object o) {
            int iD = q57.d(o);
            for (b<K, V> bVar = this.b[mask() & iD]; bVar != null; bVar = bVar.d) {
                if (bVar.a(o, iD)) {
                    return true;
                }
            }
            return false;
        }

        @Override // tu8.d
        public d<K, V> getPredecessorInValueSet() {
            return this.f;
        }

        @Override // tu8.d
        public d<K, V> getSuccessorInValueSet() {
            return this.e;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public Iterator<V> iterator() {
            return new a();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        @vn1
        public boolean remove(@tv1 Object o) {
            int iD = q57.d(o);
            int iMask = mask() & iD;
            b<K, V> bVar = null;
            for (b<K, V> bVar2 = this.b[iMask]; bVar2 != null; bVar2 = bVar2.d) {
                if (bVar2.a(o, iD)) {
                    if (bVar == null) {
                        this.b[iMask] = bVar2.d;
                    } else {
                        bVar.d = bVar2.d;
                    }
                    tu8.deleteFromValueSet(bVar2);
                    tu8.deleteFromMultimap(bVar2);
                    this.c--;
                    this.d++;
                    return true;
                }
                bVar = bVar2;
            }
            return false;
        }

        @Override // tu8.d
        public void setPredecessorInValueSet(d<K, V> entry) {
            this.f = entry;
        }

        @Override // tu8.d
        public void setSuccessorInValueSet(d<K, V> entry) {
            this.e = entry;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            return this.c;
        }
    }

    public interface d<K, V> {
        d<K, V> getPredecessorInValueSet();

        d<K, V> getSuccessorInValueSet();

        void setPredecessorInValueSet(d<K, V> entry);

        void setSuccessorInValueSet(d<K, V> entry);
    }

    private tu8(int keyCapacity, int valueSetCapacity) {
        super(qfc.f(keyCapacity));
        this.C = 2;
        a82.b(valueSetCapacity, "expectedValuesPerKey");
        this.C = valueSetCapacity;
        b<K, V> bVarB = b.b();
        this.F = bVarB;
        succeedsInMultimap(bVarB, bVarB);
    }

    public static <K, V> tu8<K, V> create() {
        return new tu8<>(16, 2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static <K, V> void deleteFromMultimap(b<K, V> entry) {
        succeedsInMultimap(entry.getPredecessorInMultimap(), entry.getSuccessorInMultimap());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static <K, V> void deleteFromValueSet(d<K, V> entry) {
        succeedsInValueSet(entry.getPredecessorInValueSet(), entry.getSuccessorInValueSet());
    }

    /* JADX WARN: Multi-variable type inference failed */
    @g17
    @i48
    private void readObject(ObjectInputStream stream) throws ClassNotFoundException, IOException {
        stream.defaultReadObject();
        b<K, V> bVarB = b.b();
        this.F = bVarB;
        succeedsInMultimap(bVarB, bVarB);
        this.C = 2;
        int i = stream.readInt();
        Map mapF = qfc.f(12);
        for (int i2 = 0; i2 < i; i2++) {
            Object object = stream.readObject();
            mapF.put(object, q(object));
        }
        int i3 = stream.readInt();
        for (int i4 = 0; i4 < i3; i4++) {
            Object object2 = stream.readObject();
            Object object3 = stream.readObject();
            Collection collection = (Collection) mapF.get(object2);
            Objects.requireNonNull(collection);
            collection.add(object3);
        }
        u(mapF);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static <K, V> void succeedsInMultimap(b<K, V> pred, b<K, V> succ) {
        pred.setSuccessorInMultimap(succ);
        succ.setPredecessorInMultimap(pred);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static <K, V> void succeedsInValueSet(d<K, V> pred, d<K, V> succ) {
        pred.setSuccessorInValueSet(succ);
        succ.setPredecessorInValueSet(pred);
    }

    @g17
    @i48
    private void writeObject(ObjectOutputStream stream) throws IOException {
        stream.defaultWriteObject();
        stream.writeInt(keySet().size());
        Iterator<K> it = keySet().iterator();
        while (it.hasNext()) {
            stream.writeObject(it.next());
        }
        stream.writeInt(size());
        for (Map.Entry<K, V> entry : entries()) {
            stream.writeObject(entry.getKey());
            stream.writeObject(entry.getValue());
        }
    }

    @Override // defpackage.s4, defpackage.f3, defpackage.ena
    public /* bridge */ /* synthetic */ Map asMap() {
        return super.asMap();
    }

    @Override // defpackage.u2, defpackage.ena
    public void clear() {
        super.clear();
        b<K, V> bVar = this.F;
        succeedsInMultimap(bVar, bVar);
    }

    @Override // defpackage.f3, defpackage.ena
    public /* bridge */ /* synthetic */ boolean containsEntry(@tv1 Object key, @tv1 Object value) {
        return super.containsEntry(key, value);
    }

    @Override // defpackage.u2, defpackage.ena
    public /* bridge */ /* synthetic */ boolean containsKey(@tv1 Object key) {
        return super.containsKey(key);
    }

    @Override // defpackage.f3, defpackage.ena
    public /* bridge */ /* synthetic */ boolean containsValue(@tv1 Object value) {
        return super.containsValue(value);
    }

    @Override // defpackage.s4, defpackage.f3, defpackage.ena
    public /* bridge */ /* synthetic */ boolean equals(@tv1 Object object) {
        return super.equals(object);
    }

    @Override // defpackage.u2, defpackage.f3
    public Iterator<Map.Entry<K, V>> f() {
        return new a();
    }

    @Override // defpackage.u2, defpackage.f3
    public Iterator<V> g() {
        return lg9.G(f());
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.s4, defpackage.u2, defpackage.ena
    public /* bridge */ /* synthetic */ Set get(@kzb Object key) {
        return super.get(key);
    }

    @Override // defpackage.f3, defpackage.ena
    public /* bridge */ /* synthetic */ int hashCode() {
        return super.hashCode();
    }

    @Override // defpackage.f3, defpackage.ena
    public /* bridge */ /* synthetic */ boolean isEmpty() {
        return super.isEmpty();
    }

    @Override // defpackage.f3, defpackage.ena
    public Set<K> keySet() {
        return super.keySet();
    }

    @Override // defpackage.f3, defpackage.ena
    public /* bridge */ /* synthetic */ nna keys() {
        return super.keys();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.s4, defpackage.u2, defpackage.f3, defpackage.ena
    @vn1
    public /* bridge */ /* synthetic */ boolean put(@kzb Object key, @kzb Object value) {
        return super.put(key, value);
    }

    @Override // defpackage.f3, defpackage.ena
    @vn1
    public /* bridge */ /* synthetic */ boolean putAll(ena multimap) {
        return super.putAll(multimap);
    }

    @Override // defpackage.u2
    public Collection<V> q(@kzb K key) {
        return new c(key, this.C);
    }

    @Override // defpackage.f3, defpackage.ena
    @vn1
    public /* bridge */ /* synthetic */ boolean remove(@tv1 Object key, @tv1 Object value) {
        return super.remove(key, value);
    }

    @Override // defpackage.s4, defpackage.u2, defpackage.ena
    @vn1
    public /* bridge */ /* synthetic */ Set removeAll(@tv1 Object key) {
        return super.removeAll(key);
    }

    @Override // defpackage.u2, defpackage.ena
    public /* bridge */ /* synthetic */ int size() {
        return super.size();
    }

    @Override // defpackage.f3
    public /* bridge */ /* synthetic */ String toString() {
        return super.toString();
    }

    @Override // defpackage.u2, defpackage.f3, defpackage.ena
    public Collection<V> values() {
        return super.values();
    }

    @Override // defpackage.s4, defpackage.u2
    /* JADX INFO: renamed from: y */
    public Set<V> p() {
        return qfc.g(this.C);
    }

    public static <K, V> tu8<K, V> create(int expectedKeys, int expectedValuesPerKey) {
        return new tu8<>(lg9.k(expectedKeys), lg9.k(expectedValuesPerKey));
    }

    @Override // defpackage.s4, defpackage.u2, defpackage.f3, defpackage.ena
    public Set<Map.Entry<K, V>> entries() {
        return super.entries();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.f3, defpackage.ena
    @vn1
    public /* bridge */ /* synthetic */ boolean putAll(@kzb Object key, Iterable values) {
        return super.putAll(key, values);
    }

    @Override // defpackage.s4, defpackage.u2, defpackage.f3, defpackage.ena
    @vn1
    public Set<V> replaceValues(@kzb K key, Iterable<? extends V> values) {
        return super.replaceValues((Object) key, (Iterable) values);
    }

    public static <K, V> tu8<K, V> create(ena<? extends K, ? extends V> multimap) {
        tu8<K, V> tu8VarCreate = create(multimap.keySet().size(), 2);
        tu8VarCreate.putAll(multimap);
        return tu8VarCreate;
    }
}
