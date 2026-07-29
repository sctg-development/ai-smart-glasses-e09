package defpackage;

import java.lang.reflect.Array;
import java.util.Map;
import java.util.Objects;

/* JADX INFO: loaded from: classes5.dex */
@d17
@zj7(containerOf = {"R", "C", b15.X4})
@np4
public final class bz3<R, C, V> extends qfd<R, C, V> {
    public final int[] C;
    public final V[][] F;
    public final int[] H;
    public final int[] L;
    public final uk7<R, Integer> c;
    public final uk7<C, Integer> d;
    public final uk7<R, uk7<C, V>> e;
    public final uk7<C, uk7<R, V>> f;
    public final int[] m;

    public final class b extends d<R, V> {
        public final int m;

        public b(int columnIndex) {
            super(bz3.this.C[columnIndex]);
            this.m = columnIndex;
        }

        @Override // defpackage.uk7
        public boolean h() {
            return true;
        }

        @Override // bz3.d
        @tv1
        public V l(int i) {
            return (V) bz3.this.F[i][this.m];
        }

        @Override // bz3.d
        public uk7<R, Integer> m() {
            return bz3.this.c;
        }

        @Override // bz3.d, uk7.b, defpackage.uk7
        @g17
        @i48
        public Object writeReplace() {
            return super.writeReplace();
        }
    }

    public final class c extends d<C, uk7<R, V>> {
        @Override // defpackage.uk7
        public boolean h() {
            return false;
        }

        @Override // bz3.d
        public uk7<C, Integer> m() {
            return bz3.this.d;
        }

        @Override // bz3.d
        /* JADX INFO: renamed from: n, reason: merged with bridge method [inline-methods] */
        public uk7<R, V> l(int keyIndex) {
            return new b(keyIndex);
        }

        @Override // bz3.d, uk7.b, defpackage.uk7
        @g17
        @i48
        public Object writeReplace() {
            return super.writeReplace();
        }

        private c() {
            super(bz3.this.C.length);
        }
    }

    public static abstract class d<K, V> extends uk7.b<K, V> {
        public final int f;

        public class a extends d2<Map.Entry<K, V>> {
            public int c = -1;
            public final int d;

            public a() {
                this.d = d.this.m().size();
            }

            @Override // defpackage.d2
            @tv1
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public Map.Entry<K, V> computeNext() {
                int i = this.c;
                while (true) {
                    this.c = i + 1;
                    int i2 = this.c;
                    if (i2 >= this.d) {
                        return a();
                    }
                    Object objL = d.this.l(i2);
                    if (objL != null) {
                        return lg9.immutableEntry(d.this.k(this.c), objL);
                    }
                    i = this.c;
                }
            }
        }

        public d(int size) {
            this.f = size;
        }

        private boolean isFull() {
            return this.f == m().size();
        }

        @Override // uk7.b, defpackage.uk7
        public ml7<K> d() {
            return isFull() ? m().keySet() : super.d();
        }

        @Override // defpackage.uk7, java.util.Map
        @tv1
        public V get(@tv1 Object key) {
            Integer num = m().get(key);
            if (num == null) {
                return null;
            }
            return l(num.intValue());
        }

        @Override // uk7.b
        public i3h<Map.Entry<K, V>> j() {
            return new a();
        }

        public K k(int index) {
            return m().keySet().asList().get(index);
        }

        @tv1
        public abstract V l(int keyIndex);

        public abstract uk7<K, Integer> m();

        @Override // java.util.Map
        public int size() {
            return this.f;
        }

        @Override // uk7.b, defpackage.uk7
        @g17
        @i48
        public Object writeReplace() {
            return super.writeReplace();
        }
    }

    public final class e extends d<C, V> {
        public final int m;

        public e(int rowIndex) {
            super(bz3.this.m[rowIndex]);
            this.m = rowIndex;
        }

        @Override // defpackage.uk7
        public boolean h() {
            return true;
        }

        @Override // bz3.d
        @tv1
        public V l(int i) {
            return (V) bz3.this.F[this.m][i];
        }

        @Override // bz3.d
        public uk7<C, Integer> m() {
            return bz3.this.d;
        }

        @Override // bz3.d, uk7.b, defpackage.uk7
        @g17
        @i48
        public Object writeReplace() {
            return super.writeReplace();
        }
    }

    public final class f extends d<R, uk7<C, V>> {
        @Override // defpackage.uk7
        public boolean h() {
            return false;
        }

        @Override // bz3.d
        public uk7<R, Integer> m() {
            return bz3.this.c;
        }

        @Override // bz3.d
        /* JADX INFO: renamed from: n, reason: merged with bridge method [inline-methods] */
        public uk7<C, V> l(int keyIndex) {
            return new e(keyIndex);
        }

        @Override // bz3.d, uk7.b, defpackage.uk7
        @g17
        @i48
        public Object writeReplace() {
            return super.writeReplace();
        }

        private f() {
            super(bz3.this.m.length);
        }
    }

    public bz3(qk7<lvf.a<R, C, V>> qk7Var, ml7<R> ml7Var, ml7<C> ml7Var2) {
        this.F = (V[][]) ((Object[][]) Array.newInstance((Class<?>) Object.class, ml7Var.size(), ml7Var2.size()));
        uk7<R, Integer> uk7VarP = lg9.p(ml7Var);
        this.c = uk7VarP;
        uk7<C, Integer> uk7VarP2 = lg9.p(ml7Var2);
        this.d = uk7VarP2;
        this.m = new int[uk7VarP.size()];
        this.C = new int[uk7VarP2.size()];
        int[] iArr = new int[qk7Var.size()];
        int[] iArr2 = new int[qk7Var.size()];
        for (int i = 0; i < qk7Var.size(); i++) {
            lvf.a<R, C, V> aVar = qk7Var.get(i);
            R rowKey = aVar.getRowKey();
            C columnKey = aVar.getColumnKey();
            Integer num = this.c.get(rowKey);
            Objects.requireNonNull(num);
            int iIntValue = num.intValue();
            Integer num2 = this.d.get(columnKey);
            Objects.requireNonNull(num2);
            int iIntValue2 = num2.intValue();
            k(rowKey, columnKey, this.F[iIntValue][iIntValue2], aVar.getValue());
            this.F[iIntValue][iIntValue2] = aVar.getValue();
            int[] iArr3 = this.m;
            iArr3[iIntValue] = iArr3[iIntValue] + 1;
            int[] iArr4 = this.C;
            iArr4[iIntValue2] = iArr4[iIntValue2] + 1;
            iArr[i] = iIntValue;
            iArr2[i] = iIntValue2;
        }
        this.H = iArr;
        this.L = iArr2;
        this.e = new f();
        this.f = new c();
    }

    @Override // defpackage.em7, defpackage.k5, defpackage.lvf
    @tv1
    public V get(@tv1 Object rowKey, @tv1 Object columnKey) {
        Integer num = this.c.get(rowKey);
        Integer num2 = this.d.get(columnKey);
        if (num == null || num2 == null) {
            return null;
        }
        return this.F[num.intValue()][num2.intValue()];
    }

    @Override // defpackage.qfd
    public lvf.a<R, C, V> getCell(int index) {
        int i = this.H[index];
        int i2 = this.L[index];
        R r = rowKeySet().asList().get(i);
        C c2 = columnKeySet().asList().get(i2);
        V v = this.F[i][i2];
        Objects.requireNonNull(v);
        return em7.f(r, c2, v);
    }

    @Override // defpackage.qfd
    public V getValue(int index) {
        V v = this.F[this.H[index]][this.L[index]];
        Objects.requireNonNull(v);
        return v;
    }

    @Override // defpackage.lvf
    public int size() {
        return this.H.length;
    }

    @Override // defpackage.qfd, defpackage.em7
    @g17
    @i48
    public Object writeReplace() {
        return em7.b.a(this, this.H, this.L);
    }

    @Override // defpackage.em7, defpackage.lvf
    public uk7<C, Map<R, V>> columnMap() {
        return uk7.copyOf((Map) this.f);
    }

    @Override // defpackage.em7, defpackage.lvf
    public uk7<R, Map<C, V>> rowMap() {
        return uk7.copyOf((Map) this.e);
    }
}
