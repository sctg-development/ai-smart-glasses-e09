package defpackage;

/* JADX INFO: loaded from: classes5.dex */
@d17(emulated = true, serializable = true)
@np4
public final class mfd<E> extends ml7<E> {
    public static final Object[] M;
    public static final mfd<Object> N;
    public final transient int C;

    @nkh
    public final transient Object[] F;
    public final transient int H;
    public final transient int L;

    @nkh
    public final transient Object[] m;

    static {
        Object[] objArr = new Object[0];
        M = objArr;
        N = new mfd<>(objArr, 0, objArr, 0, 0);
    }

    public mfd(Object[] elements, int hashCode, Object[] table, int mask, int size) {
        this.m = elements;
        this.C = hashCode;
        this.F = table;
        this.H = mask;
        this.L = size;
    }

    @Override // defpackage.gk7
    public int a(Object[] dst, int offset) {
        System.arraycopy(this.m, 0, dst, offset, this.L);
        return offset + this.L;
    }

    @Override // defpackage.gk7
    public Object[] b() {
        return this.m;
    }

    @Override // defpackage.gk7
    public int c() {
        return this.L;
    }

    @Override // defpackage.gk7, java.util.AbstractCollection, java.util.Collection
    public boolean contains(@tv1 Object target) {
        Object[] objArr = this.F;
        if (target == null || objArr.length == 0) {
            return false;
        }
        int iD = q57.d(target);
        while (true) {
            int i = iD & this.H;
            Object obj = objArr[i];
            if (obj == null) {
                return false;
            }
            if (obj.equals(target)) {
                return true;
            }
            iD = i + 1;
        }
    }

    @Override // defpackage.gk7
    public int d() {
        return 0;
    }

    @Override // defpackage.ml7
    public qk7<E> h() {
        return qk7.f(this.m, this.L);
    }

    @Override // defpackage.ml7, java.util.Collection, java.util.Set
    public int hashCode() {
        return this.C;
    }

    @Override // defpackage.ml7
    public boolean i() {
        return true;
    }

    @Override // defpackage.gk7
    public boolean isPartialView() {
        return false;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public int size() {
        return this.L;
    }

    @Override // defpackage.ml7, defpackage.gk7
    @g17
    @i48
    public Object writeReplace() {
        return super.writeReplace();
    }

    @Override // defpackage.ml7, defpackage.gk7, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
    public i3h<E> iterator() {
        return asList().iterator();
    }
}
