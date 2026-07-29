package defpackage;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes5.dex */
public class f6d<K, V> extends tl7<K, V> {
    public mg8<K, V> a;
    public Comparator<K> b;

    public static class b<A, B, C> {
        public final List<A> a;
        public final Map<B, C> b;
        public final tl7.a.InterfaceC0697a<A, B> c;
        public og8<A, C> d;
        public og8<A, C> e;

        public static class a implements Iterable<C0355b> {
            public long a;
            public final int b;

            /* JADX INFO: renamed from: f6d$b$a$a, reason: collision with other inner class name */
            public class C0354a implements Iterator<C0355b> {
                public int a;

                public C0354a() {
                    this.a = a.this.b - 1;
                }

                @Override // java.util.Iterator
                public boolean hasNext() {
                    return this.a >= 0;
                }

                @Override // java.util.Iterator
                public void remove() {
                }

                /* JADX WARN: Can't rename method to resolve collision */
                @Override // java.util.Iterator
                public C0355b next() {
                    long j = a.this.a & ((long) (1 << this.a));
                    C0355b c0355b = new C0355b();
                    c0355b.a = j == 0;
                    c0355b.b = (int) Math.pow(2.0d, this.a);
                    this.a--;
                    return c0355b;
                }
            }

            public a(int i) {
                int i2 = i + 1;
                int iFloor = (int) Math.floor(Math.log(i2) / Math.log(2.0d));
                this.b = iFloor;
                this.a = (((long) Math.pow(2.0d, iFloor)) - 1) & ((long) i2);
            }

            @Override // java.lang.Iterable
            public Iterator<C0355b> iterator() {
                return new C0354a();
            }
        }

        /* JADX INFO: renamed from: f6d$b$b, reason: collision with other inner class name */
        public static class C0355b {
            public boolean a;
            public int b;
        }

        private b(List<A> list, Map<B, C> map, tl7.a.InterfaceC0697a<A, B> interfaceC0697a) {
            this.a = list;
            this.b = map;
            this.c = interfaceC0697a;
        }

        private mg8<A, C> buildBalancedTree(int i, int i2) {
            if (i2 == 0) {
                return lg8.getInstance();
            }
            if (i2 == 1) {
                A a2 = this.a.get(i);
                return new kg8(a2, getValue(a2), null, null);
            }
            int i3 = i2 / 2;
            int i4 = i + i3;
            mg8<A, C> mg8VarBuildBalancedTree = buildBalancedTree(i, i3);
            mg8<A, C> mg8VarBuildBalancedTree2 = buildBalancedTree(i4 + 1, i3);
            A a3 = this.a.get(i4);
            return new kg8(a3, getValue(a3), mg8VarBuildBalancedTree, mg8VarBuildBalancedTree2);
        }

        public static <A, B, C> f6d<A, C> buildFrom(List<A> list, Map<B, C> map, tl7.a.InterfaceC0697a<A, B> interfaceC0697a, Comparator<A> comparator) {
            b bVar = new b(list, map, interfaceC0697a);
            Collections.sort(list, comparator);
            int size = list.size();
            for (C0355b c0355b : new a(list.size())) {
                int i = c0355b.b;
                size -= i;
                if (c0355b.a) {
                    bVar.buildPennant(mg8.a.BLACK, i, size);
                } else {
                    bVar.buildPennant(mg8.a.BLACK, i, size);
                    int i2 = c0355b.b;
                    size -= i2;
                    bVar.buildPennant(mg8.a.RED, i2, size);
                }
            }
            mg8 lg8Var = bVar.d;
            if (lg8Var == null) {
                lg8Var = lg8.getInstance();
            }
            return new f6d<>(lg8Var, comparator);
        }

        private void buildPennant(mg8.a aVar, int i, int i2) {
            mg8<A, C> mg8VarBuildBalancedTree = buildBalancedTree(i2 + 1, i - 1);
            A a2 = this.a.get(i2);
            og8<A, C> ng8Var = aVar == mg8.a.RED ? new ng8<>(a2, getValue(a2), null, mg8VarBuildBalancedTree) : new kg8<>(a2, getValue(a2), null, mg8VarBuildBalancedTree);
            if (this.d == null) {
                this.d = ng8Var;
                this.e = ng8Var;
            } else {
                this.e.c(ng8Var);
                this.e = ng8Var;
            }
        }

        private C getValue(A a2) {
            return this.b.get(this.c.translate(a2));
        }
    }

    public static <A, B, C> f6d<A, C> buildFrom(List<A> list, Map<B, C> map, tl7.a.InterfaceC0697a<A, B> interfaceC0697a, Comparator<A> comparator) {
        return b.buildFrom(list, map, interfaceC0697a, comparator);
    }

    public static <A, B> f6d<A, B> fromMap(Map<A, B> map, Comparator<A> comparator) {
        return b.buildFrom(new ArrayList(map.keySet()), map, tl7.a.identityTranslator(), comparator);
    }

    private mg8<K, V> getNode(K k) {
        mg8<K, V> left = this.a;
        while (!left.isEmpty()) {
            int iCompare = this.b.compare(k, left.getKey());
            if (iCompare < 0) {
                left = left.getLeft();
            } else {
                if (iCompare == 0) {
                    return left;
                }
                left = left.getRight();
            }
        }
        return null;
    }

    public mg8<K, V> a() {
        return this.a;
    }

    @Override // defpackage.tl7
    public boolean containsKey(K k) {
        return getNode(k) != null;
    }

    @Override // defpackage.tl7
    public V get(K k) {
        mg8<K, V> node = getNode(k);
        if (node != null) {
            return node.getValue();
        }
        return null;
    }

    @Override // defpackage.tl7
    public Comparator<K> getComparator() {
        return this.b;
    }

    @Override // defpackage.tl7
    public K getMaxKey() {
        return this.a.getMax().getKey();
    }

    @Override // defpackage.tl7
    public K getMinKey() {
        return this.a.getMin().getKey();
    }

    @Override // defpackage.tl7
    public K getPredecessorKey(K k) {
        mg8<K, V> left = this.a;
        mg8<K, V> mg8Var = null;
        while (!left.isEmpty()) {
            int iCompare = this.b.compare(k, left.getKey());
            if (iCompare == 0) {
                if (left.getLeft().isEmpty()) {
                    if (mg8Var != null) {
                        return mg8Var.getKey();
                    }
                    return null;
                }
                mg8<K, V> left2 = left.getLeft();
                while (!left2.getRight().isEmpty()) {
                    left2 = left2.getRight();
                }
                return left2.getKey();
            }
            if (iCompare < 0) {
                left = left.getLeft();
            } else {
                mg8Var = left;
                left = left.getRight();
            }
        }
        throw new IllegalArgumentException("Couldn't find predecessor key of non-present key: " + k);
    }

    @Override // defpackage.tl7
    public K getSuccessorKey(K k) {
        mg8<K, V> right = this.a;
        mg8<K, V> mg8Var = null;
        while (!right.isEmpty()) {
            int iCompare = this.b.compare(right.getKey(), k);
            if (iCompare == 0) {
                if (right.getRight().isEmpty()) {
                    if (mg8Var != null) {
                        return mg8Var.getKey();
                    }
                    return null;
                }
                mg8<K, V> right2 = right.getRight();
                while (!right2.getLeft().isEmpty()) {
                    right2 = right2.getLeft();
                }
                return right2.getKey();
            }
            if (iCompare < 0) {
                right = right.getRight();
            } else {
                mg8Var = right;
                right = right.getLeft();
            }
        }
        throw new IllegalArgumentException("Couldn't find successor key of non-present key: " + k);
    }

    @Override // defpackage.tl7
    public void inOrderTraversal(mg8.b<K, V> bVar) {
        this.a.inOrderTraversal(bVar);
    }

    @Override // defpackage.tl7
    public int indexOf(K k) {
        mg8<K, V> left = this.a;
        int size = 0;
        while (!left.isEmpty()) {
            int iCompare = this.b.compare(k, left.getKey());
            if (iCompare == 0) {
                return size + left.getLeft().size();
            }
            if (iCompare < 0) {
                left = left.getLeft();
            } else {
                size += left.getLeft().size() + 1;
                left = left.getRight();
            }
        }
        return -1;
    }

    @Override // defpackage.tl7
    public tl7<K, V> insert(K k, V v) {
        return new f6d(this.a.insert(k, v, this.b).copy(null, null, mg8.a.BLACK, null, null), this.b);
    }

    @Override // defpackage.tl7
    public boolean isEmpty() {
        return this.a.isEmpty();
    }

    @Override // defpackage.tl7, java.lang.Iterable
    public Iterator<Map.Entry<K, V>> iterator() {
        return new ul7(this.a, null, this.b, false);
    }

    @Override // defpackage.tl7
    public Iterator<Map.Entry<K, V>> iteratorFrom(K k) {
        return new ul7(this.a, k, this.b, false);
    }

    @Override // defpackage.tl7
    public tl7<K, V> remove(K k) {
        return !containsKey(k) ? this : new f6d(this.a.remove(k, this.b).copy(null, null, mg8.a.BLACK, null, null), this.b);
    }

    @Override // defpackage.tl7
    public Iterator<Map.Entry<K, V>> reverseIterator() {
        return new ul7(this.a, null, this.b, true);
    }

    @Override // defpackage.tl7
    public Iterator<Map.Entry<K, V>> reverseIteratorFrom(K k) {
        return new ul7(this.a, k, this.b, true);
    }

    @Override // defpackage.tl7
    public int size() {
        return this.a.size();
    }

    public f6d(Comparator<K> comparator) {
        this.a = lg8.getInstance();
        this.b = comparator;
    }

    private f6d(mg8<K, V> mg8Var, Comparator<K> comparator) {
        this.a = mg8Var;
        this.b = comparator;
    }
}
