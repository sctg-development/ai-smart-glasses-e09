package defpackage;

import java.io.ObjectStreamException;
import java.io.Serializable;
import java.util.AbstractMap;
import java.util.AbstractSet;
import java.util.Arrays;
import java.util.Comparator;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Set;

/* JADX INFO: loaded from: classes3.dex */
public final class yu8<K, V> extends AbstractMap<K, V> implements Serializable {
    public static final Comparator<Comparable> F = new a();
    public static final /* synthetic */ boolean H = false;
    public yu8<K, V>.e C;
    public Comparator<? super K> a;
    public g<K, V>[] b;
    public final g<K, V> c;
    public int d;
    public int e;
    public int f;
    public yu8<K, V>.d m;

    public class a implements Comparator<Comparable> {
        @Override // java.util.Comparator
        public int compare(Comparable comparable, Comparable comparable2) {
            return comparable.compareTo(comparable2);
        }
    }

    public static final class b<K, V> {
        public g<K, V> a;
        public int b;
        public int c;
        public int d;

        public void a(g<K, V> gVar) {
            gVar.c = null;
            gVar.a = null;
            gVar.b = null;
            gVar.F = 1;
            int i = this.b;
            if (i > 0) {
                int i2 = this.d;
                if ((i2 & 1) == 0) {
                    this.d = i2 + 1;
                    this.b = i - 1;
                    this.c++;
                }
            }
            gVar.a = this.a;
            this.a = gVar;
            int i3 = this.d;
            int i4 = i3 + 1;
            this.d = i4;
            int i5 = this.b;
            if (i5 > 0 && (i4 & 1) == 0) {
                this.d = i3 + 2;
                this.b = i5 - 1;
                this.c++;
            }
            int i6 = 4;
            while (true) {
                int i7 = i6 - 1;
                if ((this.d & i7) != i7) {
                    return;
                }
                int i8 = this.c;
                if (i8 == 0) {
                    g<K, V> gVar2 = this.a;
                    g<K, V> gVar3 = gVar2.a;
                    g<K, V> gVar4 = gVar3.a;
                    gVar3.a = gVar4.a;
                    this.a = gVar3;
                    gVar3.b = gVar4;
                    gVar3.c = gVar2;
                    gVar3.F = gVar2.F + 1;
                    gVar4.a = gVar3;
                    gVar2.a = gVar3;
                } else if (i8 == 1) {
                    g<K, V> gVar5 = this.a;
                    g<K, V> gVar6 = gVar5.a;
                    this.a = gVar6;
                    gVar6.c = gVar5;
                    gVar6.F = gVar5.F + 1;
                    gVar5.a = gVar6;
                    this.c = 0;
                } else if (i8 == 2) {
                    this.c = 0;
                }
                i6 *= 2;
            }
        }

        public void b(int i) {
            this.b = ((Integer.highestOneBit(i) * 2) - 1) - i;
            this.d = 0;
            this.c = 0;
            this.a = null;
        }

        public g<K, V> c() {
            g<K, V> gVar = this.a;
            if (gVar.a == null) {
                return gVar;
            }
            throw new IllegalStateException();
        }
    }

    public static class c<K, V> {
        public g<K, V> a;

        public void a(g<K, V> gVar) {
            g<K, V> gVar2 = null;
            while (gVar != null) {
                gVar.a = gVar2;
                gVar2 = gVar;
                gVar = gVar.b;
            }
            this.a = gVar2;
        }

        public g<K, V> next() {
            g<K, V> gVar = this.a;
            if (gVar == null) {
                return null;
            }
            g<K, V> gVar2 = gVar.a;
            gVar.a = null;
            g<K, V> gVar3 = gVar.c;
            while (true) {
                g<K, V> gVar4 = gVar2;
                gVar2 = gVar3;
                if (gVar2 == null) {
                    this.a = gVar4;
                    return gVar;
                }
                gVar2.a = gVar4;
                gVar3 = gVar2.b;
            }
        }
    }

    public final class d extends AbstractSet<Map.Entry<K, V>> {

        public class a extends yu8<K, V>.f<Map.Entry<K, V>> {
            public a() {
                super();
            }

            @Override // java.util.Iterator
            public Map.Entry<K, V> next() {
                return a();
            }
        }

        public d() {
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public void clear() {
            yu8.this.clear();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(Object obj) {
            return (obj instanceof Map.Entry) && yu8.this.c((Map.Entry) obj) != null;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public Iterator<Map.Entry<K, V>> iterator() {
            return new a();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean remove(Object obj) {
            g<K, V> gVarC;
            if (!(obj instanceof Map.Entry) || (gVarC = yu8.this.c((Map.Entry) obj)) == null) {
                return false;
            }
            yu8.this.e(gVarC, true);
            return true;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            return yu8.this.d;
        }
    }

    public final class e extends AbstractSet<K> {

        public class a extends yu8<K, V>.f<K> {
            public a() {
                super();
            }

            @Override // java.util.Iterator
            public K next() {
                return a().f;
            }
        }

        public e() {
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public void clear() {
            yu8.this.clear();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(Object obj) {
            return yu8.this.containsKey(obj);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public Iterator<K> iterator() {
            return new a();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean remove(Object obj) {
            return yu8.this.f(obj) != null;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            return yu8.this.d;
        }
    }

    public abstract class f<T> implements Iterator<T> {
        public g<K, V> a;
        public g<K, V> b = null;
        public int c;

        public f() {
            this.a = yu8.this.c.d;
            this.c = yu8.this.e;
        }

        public final g<K, V> a() {
            g<K, V> gVar = this.a;
            yu8 yu8Var = yu8.this;
            if (gVar == yu8Var.c) {
                throw new NoSuchElementException();
            }
            if (yu8Var.e != this.c) {
                throw new ConcurrentModificationException();
            }
            this.a = gVar.d;
            this.b = gVar;
            return gVar;
        }

        @Override // java.util.Iterator
        public final boolean hasNext() {
            return this.a != yu8.this.c;
        }

        @Override // java.util.Iterator
        public final void remove() {
            g<K, V> gVar = this.b;
            if (gVar == null) {
                throw new IllegalStateException();
            }
            yu8.this.e(gVar, true);
            this.b = null;
            this.c = yu8.this.e;
        }
    }

    public yu8() {
        this(null);
    }

    public static <K, V> g<K, V>[] a(g<K, V>[] gVarArr) {
        int length = gVarArr.length;
        g<K, V>[] gVarArr2 = new g[length * 2];
        c cVar = new c();
        b bVar = new b();
        b bVar2 = new b();
        for (int i = 0; i < length; i++) {
            g<K, V> gVar = gVarArr[i];
            if (gVar != null) {
                cVar.a(gVar);
                int i2 = 0;
                int i3 = 0;
                while (true) {
                    g<K, V> next = cVar.next();
                    if (next == null) {
                        break;
                    }
                    if ((next.m & length) == 0) {
                        i2++;
                    } else {
                        i3++;
                    }
                }
                bVar.b(i2);
                bVar2.b(i3);
                cVar.a(gVar);
                while (true) {
                    g<K, V> next2 = cVar.next();
                    if (next2 == null) {
                        break;
                    }
                    if ((next2.m & length) == 0) {
                        bVar.a(next2);
                    } else {
                        bVar2.a(next2);
                    }
                }
                gVarArr2[i] = i2 > 0 ? bVar.c() : null;
                gVarArr2[i + length] = i3 > 0 ? bVar2.c() : null;
            }
        }
        return gVarArr2;
    }

    private void doubleCapacity() {
        g<K, V>[] gVarArrA = a(this.b);
        this.b = gVarArrA;
        this.f = (gVarArrA.length / 2) + (gVarArrA.length / 4);
    }

    private boolean equal(Object obj, Object obj2) {
        return obj == obj2 || (obj != null && obj.equals(obj2));
    }

    private void rebalance(g<K, V> gVar, boolean z) {
        while (gVar != null) {
            g<K, V> gVar2 = gVar.b;
            g<K, V> gVar3 = gVar.c;
            int i = gVar2 != null ? gVar2.F : 0;
            int i2 = gVar3 != null ? gVar3.F : 0;
            int i3 = i - i2;
            if (i3 == -2) {
                g<K, V> gVar4 = gVar3.b;
                g<K, V> gVar5 = gVar3.c;
                int i4 = (gVar4 != null ? gVar4.F : 0) - (gVar5 != null ? gVar5.F : 0);
                if (i4 == -1 || (i4 == 0 && !z)) {
                    rotateLeft(gVar);
                } else {
                    rotateRight(gVar3);
                    rotateLeft(gVar);
                }
                if (z) {
                    return;
                }
            } else if (i3 == 2) {
                g<K, V> gVar6 = gVar2.b;
                g<K, V> gVar7 = gVar2.c;
                int i5 = (gVar6 != null ? gVar6.F : 0) - (gVar7 != null ? gVar7.F : 0);
                if (i5 == 1 || (i5 == 0 && !z)) {
                    rotateRight(gVar);
                } else {
                    rotateLeft(gVar2);
                    rotateRight(gVar);
                }
                if (z) {
                    return;
                }
            } else if (i3 == 0) {
                gVar.F = i + 1;
                if (z) {
                    return;
                }
            } else {
                gVar.F = Math.max(i, i2) + 1;
                if (!z) {
                    return;
                }
            }
            gVar = gVar.a;
        }
    }

    private void replaceInParent(g<K, V> gVar, g<K, V> gVar2) {
        g<K, V> gVar3 = gVar.a;
        gVar.a = null;
        if (gVar2 != null) {
            gVar2.a = gVar3;
        }
        if (gVar3 == null) {
            int i = gVar.m;
            g<K, V>[] gVarArr = this.b;
            gVarArr[i & (gVarArr.length - 1)] = gVar2;
        } else if (gVar3.b == gVar) {
            gVar3.b = gVar2;
        } else {
            gVar3.c = gVar2;
        }
    }

    private void rotateLeft(g<K, V> gVar) {
        g<K, V> gVar2 = gVar.b;
        g<K, V> gVar3 = gVar.c;
        g<K, V> gVar4 = gVar3.b;
        g<K, V> gVar5 = gVar3.c;
        gVar.c = gVar4;
        if (gVar4 != null) {
            gVar4.a = gVar;
        }
        replaceInParent(gVar, gVar3);
        gVar3.b = gVar;
        gVar.a = gVar3;
        int iMax = Math.max(gVar2 != null ? gVar2.F : 0, gVar4 != null ? gVar4.F : 0) + 1;
        gVar.F = iMax;
        gVar3.F = Math.max(iMax, gVar5 != null ? gVar5.F : 0) + 1;
    }

    private void rotateRight(g<K, V> gVar) {
        g<K, V> gVar2 = gVar.b;
        g<K, V> gVar3 = gVar.c;
        g<K, V> gVar4 = gVar2.b;
        g<K, V> gVar5 = gVar2.c;
        gVar.b = gVar5;
        if (gVar5 != null) {
            gVar5.a = gVar;
        }
        replaceInParent(gVar, gVar2);
        gVar2.c = gVar;
        gVar.a = gVar2;
        int iMax = Math.max(gVar3 != null ? gVar3.F : 0, gVar5 != null ? gVar5.F : 0) + 1;
        gVar.F = iMax;
        gVar2.F = Math.max(iMax, gVar4 != null ? gVar4.F : 0) + 1;
    }

    private static int secondaryHash(int i) {
        int i2 = i ^ ((i >>> 20) ^ (i >>> 12));
        return (i2 >>> 4) ^ ((i2 >>> 7) ^ i2);
    }

    private Object writeReplace() throws ObjectStreamException {
        return new LinkedHashMap(this);
    }

    public g<K, V> b(K k, boolean z) {
        int iCompareTo;
        g<K, V> gVar;
        Comparator<? super K> comparator = this.a;
        g<K, V>[] gVarArr = this.b;
        int iSecondaryHash = secondaryHash(k.hashCode());
        int length = (gVarArr.length - 1) & iSecondaryHash;
        g<K, V> gVar2 = gVarArr[length];
        if (gVar2 != null) {
            Comparable comparable = comparator == F ? (Comparable) k : null;
            while (true) {
                iCompareTo = comparable != null ? comparable.compareTo(gVar2.f) : comparator.compare(k, gVar2.f);
                if (iCompareTo == 0) {
                    return gVar2;
                }
                g<K, V> gVar3 = iCompareTo < 0 ? gVar2.b : gVar2.c;
                if (gVar3 == null) {
                    break;
                }
                gVar2 = gVar3;
            }
        } else {
            iCompareTo = 0;
        }
        g<K, V> gVar4 = gVar2;
        int i = iCompareTo;
        if (!z) {
            return null;
        }
        g<K, V> gVar5 = this.c;
        if (gVar4 != null) {
            gVar = new g<>(gVar4, k, iSecondaryHash, gVar5, gVar5.e);
            if (i < 0) {
                gVar4.b = gVar;
            } else {
                gVar4.c = gVar;
            }
            rebalance(gVar4, true);
        } else {
            if (comparator == F && !(k instanceof Comparable)) {
                throw new ClassCastException(k.getClass().getName() + " is not Comparable");
            }
            gVar = new g<>(gVar4, k, iSecondaryHash, gVar5, gVar5.e);
            gVarArr[length] = gVar;
        }
        int i2 = this.d;
        this.d = i2 + 1;
        if (i2 > this.f) {
            doubleCapacity();
        }
        this.e++;
        return gVar;
    }

    public g<K, V> c(Map.Entry<?, ?> entry) {
        g<K, V> gVarD = d(entry.getKey());
        if (gVarD == null || !equal(gVarD.C, entry.getValue())) {
            return null;
        }
        return gVarD;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public void clear() {
        Arrays.fill(this.b, (Object) null);
        this.d = 0;
        this.e++;
        g<K, V> gVar = this.c;
        g<K, V> gVar2 = gVar.d;
        while (gVar2 != gVar) {
            g<K, V> gVar3 = gVar2.d;
            gVar2.e = null;
            gVar2.d = null;
            gVar2 = gVar3;
        }
        gVar.e = gVar;
        gVar.d = gVar;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public boolean containsKey(Object obj) {
        return d(obj) != null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public g<K, V> d(Object obj) {
        if (obj == 0) {
            return null;
        }
        try {
            return b(obj, false);
        } catch (ClassCastException unused) {
            return null;
        }
    }

    public void e(g<K, V> gVar, boolean z) {
        int i;
        if (z) {
            g<K, V> gVar2 = gVar.e;
            gVar2.d = gVar.d;
            gVar.d.e = gVar2;
            gVar.e = null;
            gVar.d = null;
        }
        g<K, V> gVar3 = gVar.b;
        g<K, V> gVar4 = gVar.c;
        g<K, V> gVar5 = gVar.a;
        int i2 = 0;
        if (gVar3 == null || gVar4 == null) {
            if (gVar3 != null) {
                replaceInParent(gVar, gVar3);
                gVar.b = null;
            } else if (gVar4 != null) {
                replaceInParent(gVar, gVar4);
                gVar.c = null;
            } else {
                replaceInParent(gVar, null);
            }
            rebalance(gVar5, false);
            this.d--;
            this.e++;
            return;
        }
        g<K, V> gVarLast = gVar3.F > gVar4.F ? gVar3.last() : gVar4.first();
        e(gVarLast, false);
        g<K, V> gVar6 = gVar.b;
        if (gVar6 != null) {
            i = gVar6.F;
            gVarLast.b = gVar6;
            gVar6.a = gVarLast;
            gVar.b = null;
        } else {
            i = 0;
        }
        g<K, V> gVar7 = gVar.c;
        if (gVar7 != null) {
            i2 = gVar7.F;
            gVarLast.c = gVar7;
            gVar7.a = gVarLast;
            gVar.c = null;
        }
        gVarLast.F = Math.max(i, i2) + 1;
        replaceInParent(gVar, gVarLast);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Set<Map.Entry<K, V>> entrySet() {
        yu8<K, V>.d dVar = this.m;
        if (dVar != null) {
            return dVar;
        }
        yu8<K, V>.d dVar2 = new d();
        this.m = dVar2;
        return dVar2;
    }

    public g<K, V> f(Object obj) {
        g<K, V> gVarD = d(obj);
        if (gVarD != null) {
            e(gVarD, true);
        }
        return gVarD;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public V get(Object obj) {
        g<K, V> gVarD = d(obj);
        if (gVarD != null) {
            return gVarD.C;
        }
        return null;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Set<K> keySet() {
        yu8<K, V>.e eVar = this.C;
        if (eVar != null) {
            return eVar;
        }
        yu8<K, V>.e eVar2 = new e();
        this.C = eVar2;
        return eVar2;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public V put(K k, V v) {
        if (k == null) {
            throw new NullPointerException("key == null");
        }
        g<K, V> gVarB = b(k, true);
        V v2 = gVarB.C;
        gVarB.C = v;
        return v2;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public V remove(Object obj) {
        g<K, V> gVarF = f(obj);
        if (gVarF != null) {
            return gVarF.C;
        }
        return null;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public int size() {
        return this.d;
    }

    public yu8(Comparator<? super K> comparator) {
        this.d = 0;
        this.e = 0;
        this.a = comparator == null ? F : comparator;
        this.c = new g<>();
        g<K, V>[] gVarArr = new g[16];
        this.b = gVarArr;
        this.f = (gVarArr.length / 2) + (gVarArr.length / 4);
    }

    public static final class g<K, V> implements Map.Entry<K, V> {
        public V C;
        public int F;
        public g<K, V> a;
        public g<K, V> b;
        public g<K, V> c;
        public g<K, V> d;
        public g<K, V> e;
        public final K f;
        public final int m;

        public g() {
            this.f = null;
            this.m = -1;
            this.e = this;
            this.d = this;
        }

        @Override // java.util.Map.Entry
        public boolean equals(Object obj) {
            if (!(obj instanceof Map.Entry)) {
                return false;
            }
            Map.Entry entry = (Map.Entry) obj;
            K k = this.f;
            if (k == null) {
                if (entry.getKey() != null) {
                    return false;
                }
            } else if (!k.equals(entry.getKey())) {
                return false;
            }
            V v = this.C;
            if (v == null) {
                if (entry.getValue() != null) {
                    return false;
                }
            } else if (!v.equals(entry.getValue())) {
                return false;
            }
            return true;
        }

        public g<K, V> first() {
            g<K, V> gVar = this;
            for (g<K, V> gVar2 = this.b; gVar2 != null; gVar2 = gVar2.b) {
                gVar = gVar2;
            }
            return gVar;
        }

        @Override // java.util.Map.Entry
        public K getKey() {
            return this.f;
        }

        @Override // java.util.Map.Entry
        public V getValue() {
            return this.C;
        }

        @Override // java.util.Map.Entry
        public int hashCode() {
            K k = this.f;
            int iHashCode = k == null ? 0 : k.hashCode();
            V v = this.C;
            return iHashCode ^ (v != null ? v.hashCode() : 0);
        }

        public g<K, V> last() {
            g<K, V> gVar = this;
            for (g<K, V> gVar2 = this.c; gVar2 != null; gVar2 = gVar2.c) {
                gVar = gVar2;
            }
            return gVar;
        }

        @Override // java.util.Map.Entry
        public V setValue(V v) {
            V v2 = this.C;
            this.C = v;
            return v2;
        }

        public String toString() {
            return this.f + "=" + this.C;
        }

        public g(g<K, V> gVar, K k, int i, g<K, V> gVar2, g<K, V> gVar3) {
            this.a = gVar;
            this.f = k;
            this.m = i;
            this.F = 1;
            this.d = gVar2;
            this.e = gVar3;
            gVar3.d = this;
            gVar2.e = this;
        }
    }
}
