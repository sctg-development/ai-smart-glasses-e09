package defpackage;

/* JADX INFO: loaded from: classes7.dex */
public final class zn7<T> {
    public final int a;
    public final T b;

    public zn7(int i, T t) {
        this.a = i;
        this.b = t;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ zn7 copy$default(zn7 zn7Var, int i, Object obj, int i2, Object obj2) {
        if ((i2 & 1) != 0) {
            i = zn7Var.a;
        }
        if ((i2 & 2) != 0) {
            obj = zn7Var.b;
        }
        return zn7Var.copy(i, obj);
    }

    public final int component1() {
        return this.a;
    }

    public final T component2() {
        return this.b;
    }

    @dza
    public final zn7<T> copy(int i, T t) {
        return new zn7<>(i, t);
    }

    public boolean equals(@k1b Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof zn7)) {
            return false;
        }
        zn7 zn7Var = (zn7) obj;
        return this.a == zn7Var.a && t08.areEqual(this.b, zn7Var.b);
    }

    public final int getIndex() {
        return this.a;
    }

    public final T getValue() {
        return this.b;
    }

    public int hashCode() {
        int iHashCode = Integer.hashCode(this.a) * 31;
        T t = this.b;
        return iHashCode + (t == null ? 0 : t.hashCode());
    }

    @dza
    public String toString() {
        return "IndexedValue(index=" + this.a + ", value=" + this.b + ')';
    }
}
