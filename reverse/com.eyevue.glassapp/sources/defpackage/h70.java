package defpackage;

import java.io.Serializable;
import java.lang.reflect.Array;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes5.dex */
@d17(emulated = true)
@np4
public final class h70<R, C, V> extends k5<R, C, V> implements Serializable {
    private static final long serialVersionUID = 0;

    @tv1
    @jm8
    public transient h70<R, C, V>.f C;

    @tv1
    @jm8
    public transient h70<R, C, V>.h F;
    public final qk7<R> c;
    public final qk7<C> d;
    public final uk7<R, Integer> e;
    public final uk7<C, Integer> f;
    public final V[][] m;

    public class a extends a2<lvf.a<R, C, V>> {
        public a(int size) {
            super(size);
        }

        @Override // defpackage.a2
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public lvf.a<R, C, V> get(final int index) {
            return h70.this.getCell(index);
        }
    }

    public class b extends owf.b<R, C, V> {
        public final int a;
        public final int b;
        public final /* synthetic */ int c;
        public final /* synthetic */ h70 d;

        public b(final h70 this$0, final int val$index) {
            this.c = val$index;
            this.d = this$0;
            this.a = val$index / this$0.d.size();
            this.b = val$index % this$0.d.size();
        }

        @Override // lvf.a
        public C getColumnKey() {
            return (C) this.d.d.get(this.b);
        }

        @Override // lvf.a
        public R getRowKey() {
            return (R) this.d.c.get(this.a);
        }

        @Override // lvf.a
        @tv1
        public V getValue() {
            return (V) this.d.at(this.a, this.b);
        }
    }

    public class c extends a2<V> {
        public c(int size) {
            super(size);
        }

        @Override // defpackage.a2
        @tv1
        public V get(int i) {
            return (V) h70.this.getValue(i);
        }
    }

    public static abstract class d<K, V> extends lg9.a0<K, V> {
        public final uk7<K, Integer> a;

        public class a extends y2<K, V> {
            public final /* synthetic */ int a;
            public final /* synthetic */ d b;

            public a(final d this$0, final int val$index) {
                this.a = val$index;
                this.b = this$0;
            }

            @Override // defpackage.y2, java.util.Map.Entry
            public K getKey() {
                return (K) this.b.c(this.a);
            }

            @Override // defpackage.y2, java.util.Map.Entry
            @kzb
            public V getValue() {
                return (V) this.b.e(this.a);
            }

            @Override // defpackage.y2, java.util.Map.Entry
            @kzb
            public V setValue(@kzb V v) {
                return (V) this.b.f(this.a, v);
            }
        }

        public class b extends a2<Map.Entry<K, V>> {
            public b(int size) {
                super(size);
            }

            @Override // defpackage.a2
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public Map.Entry<K, V> get(final int index) {
                return d.this.b(index);
            }
        }

        public /* synthetic */ d(uk7 uk7Var, a aVar) {
            this(uk7Var);
        }

        @Override // lg9.a0
        public Iterator<Map.Entry<K, V>> a() {
            return new b(size());
        }

        public Map.Entry<K, V> b(final int index) {
            bqc.checkElementIndex(index, size());
            return new a(this, index);
        }

        public K c(int index) {
            return this.a.keySet().asList().get(index);
        }

        @Override // lg9.a0, java.util.AbstractMap, java.util.Map
        public void clear() {
            throw new UnsupportedOperationException();
        }

        @Override // java.util.AbstractMap, java.util.Map
        public boolean containsKey(@tv1 Object key) {
            return this.a.containsKey(key);
        }

        public abstract String d();

        @kzb
        public abstract V e(int index);

        @kzb
        public abstract V f(int index, @kzb V newValue);

        @Override // java.util.AbstractMap, java.util.Map
        @tv1
        public V get(@tv1 Object key) {
            Integer num = this.a.get(key);
            if (num == null) {
                return null;
            }
            return e(num.intValue());
        }

        @Override // java.util.AbstractMap, java.util.Map
        public boolean isEmpty() {
            return this.a.isEmpty();
        }

        @Override // java.util.AbstractMap, java.util.Map
        public Set<K> keySet() {
            return this.a.keySet();
        }

        @Override // java.util.AbstractMap, java.util.Map
        @tv1
        public V put(K key, @kzb V value) {
            Integer num = this.a.get(key);
            if (num != null) {
                return f(num.intValue(), value);
            }
            throw new IllegalArgumentException(d() + com.blankj.utilcode.util.f.z + key + " not in " + this.a.keySet());
        }

        @Override // java.util.AbstractMap, java.util.Map
        @tv1
        public V remove(@tv1 Object key) {
            throw new UnsupportedOperationException();
        }

        @Override // lg9.a0, java.util.AbstractMap, java.util.Map
        public int size() {
            return this.a.size();
        }

        private d(uk7<K, Integer> keyIndex) {
            this.a = keyIndex;
        }
    }

    public class e extends d<R, V> {
        public final int b;

        public e(int columnIndex) {
            super(h70.this.e, null);
            this.b = columnIndex;
        }

        @Override // h70.d
        public String d() {
            return "Row";
        }

        @Override // h70.d
        @tv1
        public V e(int i) {
            return (V) h70.this.at(i, this.b);
        }

        @Override // h70.d
        @tv1
        public V f(int i, @tv1 V v) {
            return (V) h70.this.set(i, this.b, v);
        }
    }

    public class f extends d<C, Map<R, V>> {
        public /* synthetic */ f(h70 h70Var, a aVar) {
            this();
        }

        @Override // h70.d
        public String d() {
            return "Column";
        }

        @Override // h70.d
        /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
        public Map<R, V> e(int index) {
            return new e(index);
        }

        @Override // h70.d
        /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
        public Map<R, V> f(int index, Map<R, V> newValue) {
            throw new UnsupportedOperationException();
        }

        private f() {
            super(h70.this.f, null);
        }

        @Override // h70.d, java.util.AbstractMap, java.util.Map
        @tv1
        public Map<R, V> put(C key, Map<R, V> value) {
            throw new UnsupportedOperationException();
        }
    }

    public class g extends d<C, V> {
        public final int b;

        public g(int rowIndex) {
            super(h70.this.f, null);
            this.b = rowIndex;
        }

        @Override // h70.d
        public String d() {
            return "Column";
        }

        @Override // h70.d
        @tv1
        public V e(int i) {
            return (V) h70.this.at(this.b, i);
        }

        @Override // h70.d
        @tv1
        public V f(int i, @tv1 V v) {
            return (V) h70.this.set(this.b, i, v);
        }
    }

    public class h extends d<R, Map<C, V>> {
        public /* synthetic */ h(h70 h70Var, a aVar) {
            this();
        }

        @Override // h70.d
        public String d() {
            return "Row";
        }

        @Override // h70.d
        /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
        public Map<C, V> e(int index) {
            return new g(index);
        }

        @Override // h70.d
        /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
        public Map<C, V> f(int index, Map<C, V> newValue) {
            throw new UnsupportedOperationException();
        }

        private h() {
            super(h70.this.e, null);
        }

        @Override // h70.d, java.util.AbstractMap, java.util.Map
        @tv1
        public Map<C, V> put(R key, Map<C, V> value) {
            throw new UnsupportedOperationException();
        }
    }

    private h70(Iterable<? extends R> iterable, Iterable<? extends C> iterable2) {
        qk7<R> qk7VarCopyOf = qk7.copyOf(iterable);
        this.c = qk7VarCopyOf;
        qk7<C> qk7VarCopyOf2 = qk7.copyOf(iterable2);
        this.d = qk7VarCopyOf2;
        bqc.checkArgument(qk7VarCopyOf.isEmpty() == qk7VarCopyOf2.isEmpty());
        this.e = lg9.p(qk7VarCopyOf);
        this.f = lg9.p(qk7VarCopyOf2);
        this.m = (V[][]) ((Object[][]) Array.newInstance((Class<?>) Object.class, qk7VarCopyOf.size(), qk7VarCopyOf2.size()));
        eraseAll();
    }

    public static <R, C, V> h70<R, C, V> create(Iterable<? extends R> rowKeys, Iterable<? extends C> columnKeys) {
        return new h70<>(rowKeys, columnKeys);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public lvf.a<R, C, V> getCell(final int index) {
        return new b(this, index);
    }

    /* JADX INFO: Access modifiers changed from: private */
    @tv1
    public V getValue(int index) {
        return at(index / this.d.size(), index % this.d.size());
    }

    @Override // defpackage.k5
    public Iterator<lvf.a<R, C, V>> a() {
        return new a(size());
    }

    @tv1
    public V at(int rowIndex, int columnIndex) {
        bqc.checkElementIndex(rowIndex, this.c.size());
        bqc.checkElementIndex(columnIndex, this.d.size());
        return this.m[rowIndex][columnIndex];
    }

    @Override // defpackage.k5, defpackage.lvf
    public Set<lvf.a<R, C, V>> cellSet() {
        return super.cellSet();
    }

    @Override // defpackage.k5, defpackage.lvf
    @ka4("Always throws UnsupportedOperationException")
    @Deprecated
    public void clear() {
        throw new UnsupportedOperationException();
    }

    @Override // defpackage.lvf
    public Map<R, V> column(C columnKey) {
        bqc.checkNotNull(columnKey);
        Integer num = this.f.get(columnKey);
        return num == null ? Collections.emptyMap() : new e(num.intValue());
    }

    public qk7<C> columnKeyList() {
        return this.d;
    }

    @Override // defpackage.lvf
    public Map<C, Map<R, V>> columnMap() {
        h70<R, C, V>.f fVar = this.C;
        if (fVar != null) {
            return fVar;
        }
        h70<R, C, V>.f fVar2 = new f(this, null);
        this.C = fVar2;
        return fVar2;
    }

    @Override // defpackage.k5, defpackage.lvf
    public boolean contains(@tv1 Object rowKey, @tv1 Object columnKey) {
        return containsRow(rowKey) && containsColumn(columnKey);
    }

    @Override // defpackage.k5, defpackage.lvf
    public boolean containsColumn(@tv1 Object columnKey) {
        return this.f.containsKey(columnKey);
    }

    @Override // defpackage.k5, defpackage.lvf
    public boolean containsRow(@tv1 Object rowKey) {
        return this.e.containsKey(rowKey);
    }

    @Override // defpackage.k5, defpackage.lvf
    public boolean containsValue(@tv1 Object value) {
        for (V[] vArr : this.m) {
            for (V v : vArr) {
                if (v3b.equal(value, v)) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // defpackage.k5
    public Iterator<V> d() {
        return new c(size());
    }

    @Override // defpackage.k5, defpackage.lvf
    public /* bridge */ /* synthetic */ boolean equals(@tv1 Object obj) {
        return super.equals(obj);
    }

    @vn1
    @tv1
    public V erase(@tv1 Object rowKey, @tv1 Object columnKey) {
        Integer num = this.e.get(rowKey);
        Integer num2 = this.f.get(columnKey);
        if (num == null || num2 == null) {
            return null;
        }
        return set(num.intValue(), num2.intValue(), null);
    }

    public void eraseAll() {
        for (V[] vArr : this.m) {
            Arrays.fill(vArr, (Object) null);
        }
    }

    @Override // defpackage.k5, defpackage.lvf
    @tv1
    public V get(@tv1 Object rowKey, @tv1 Object columnKey) {
        Integer num = this.e.get(rowKey);
        Integer num2 = this.f.get(columnKey);
        if (num == null || num2 == null) {
            return null;
        }
        return at(num.intValue(), num2.intValue());
    }

    @Override // defpackage.k5, defpackage.lvf
    public /* bridge */ /* synthetic */ int hashCode() {
        return super.hashCode();
    }

    @Override // defpackage.k5, defpackage.lvf
    public boolean isEmpty() {
        return this.c.isEmpty() || this.d.isEmpty();
    }

    @Override // defpackage.k5, defpackage.lvf
    @vn1
    @tv1
    public V put(R rowKey, C columnKey, @tv1 V value) {
        bqc.checkNotNull(rowKey);
        bqc.checkNotNull(columnKey);
        Integer num = this.e.get(rowKey);
        bqc.checkArgument(num != null, "Row %s not in %s", rowKey, this.c);
        Integer num2 = this.f.get(columnKey);
        bqc.checkArgument(num2 != null, "Column %s not in %s", columnKey, this.d);
        return set(num.intValue(), num2.intValue(), value);
    }

    @Override // defpackage.k5, defpackage.lvf
    public void putAll(lvf<? extends R, ? extends C, ? extends V> table) {
        super.putAll(table);
    }

    @Override // defpackage.k5, defpackage.lvf
    @ka4("Always throws UnsupportedOperationException")
    @vn1
    @Deprecated
    @tv1
    public V remove(@tv1 Object rowKey, @tv1 Object columnKey) {
        throw new UnsupportedOperationException();
    }

    @Override // defpackage.lvf
    public Map<C, V> row(R rowKey) {
        bqc.checkNotNull(rowKey);
        Integer num = this.e.get(rowKey);
        return num == null ? Collections.emptyMap() : new g(num.intValue());
    }

    public qk7<R> rowKeyList() {
        return this.c;
    }

    @Override // defpackage.lvf
    public Map<R, Map<C, V>> rowMap() {
        h70<R, C, V>.h hVar = this.F;
        if (hVar != null) {
            return hVar;
        }
        h70<R, C, V>.h hVar2 = new h(this, null);
        this.F = hVar2;
        return hVar2;
    }

    @vn1
    @tv1
    public V set(int rowIndex, int columnIndex, @tv1 V value) {
        bqc.checkElementIndex(rowIndex, this.c.size());
        bqc.checkElementIndex(columnIndex, this.d.size());
        V[] vArr = this.m[rowIndex];
        V v = vArr[columnIndex];
        vArr[columnIndex] = value;
        return v;
    }

    @Override // defpackage.lvf
    public int size() {
        return this.c.size() * this.d.size();
    }

    @g17
    public V[][] toArray(Class<V> cls) {
        V[][] vArr = (V[][]) ((Object[][]) Array.newInstance((Class<?>) cls, this.c.size(), this.d.size()));
        for (int i = 0; i < this.c.size(); i++) {
            V[] vArr2 = this.m[i];
            System.arraycopy(vArr2, 0, vArr[i], 0, vArr2.length);
        }
        return vArr;
    }

    @Override // defpackage.k5
    public /* bridge */ /* synthetic */ String toString() {
        return super.toString();
    }

    @Override // defpackage.k5, defpackage.lvf
    public Collection<V> values() {
        return super.values();
    }

    public static <R, C, V> h70<R, C, V> create(lvf<R, C, ? extends V> table) {
        return table instanceof h70 ? new h70<>((h70) table) : new h70<>(table);
    }

    @Override // defpackage.k5, defpackage.lvf
    public ml7<C> columnKeySet() {
        return this.f.keySet();
    }

    @Override // defpackage.k5, defpackage.lvf
    public ml7<R> rowKeySet() {
        return this.e.keySet();
    }

    /* JADX WARN: Multi-variable type inference failed */
    private h70(lvf<R, C, ? extends V> table) {
        this(table.rowKeySet(), table.columnKeySet());
        putAll(table);
    }

    private h70(h70<R, C, V> h70Var) {
        qk7<R> qk7Var = h70Var.c;
        this.c = qk7Var;
        qk7<C> qk7Var2 = h70Var.d;
        this.d = qk7Var2;
        this.e = h70Var.e;
        this.f = h70Var.f;
        V[][] vArr = (V[][]) ((Object[][]) Array.newInstance((Class<?>) Object.class, qk7Var.size(), qk7Var2.size()));
        this.m = vArr;
        for (int i = 0; i < this.c.size(); i++) {
            V[] vArr2 = h70Var.m[i];
            System.arraycopy(vArr2, 0, vArr[i], 0, vArr2.length);
        }
    }
}
