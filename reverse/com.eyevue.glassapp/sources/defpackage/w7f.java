package defpackage;

/* JADX INFO: loaded from: classes.dex */
@ddf(parameters = 0)
public final class w7f<T> {
    public static final int d = 8;
    public int a;

    @dza
    public int[] b = new int[16];

    @dza
    public eph<T>[] c = new eph[16];

    private final int find(T t, int i) {
        int i2 = this.a - 1;
        int i3 = 0;
        while (i3 <= i2) {
            int i4 = (i3 + i2) >>> 1;
            int i5 = this.b[i4];
            if (i5 < i) {
                i3 = i4 + 1;
            } else {
                if (i5 <= i) {
                    eph<T> ephVar = this.c[i4];
                    return t == (ephVar != null ? ephVar.get() : null) ? i4 : findExactIndex(i4, t, i);
                }
                i2 = i4 - 1;
            }
        }
        return -(i3 + 1);
    }

    private final int findExactIndex(int i, T t, int i2) {
        int i3 = i - 1;
        while (true) {
            if (-1 >= i3 || this.b[i3] != i2) {
                break;
            }
            eph<T> ephVar = this.c[i3];
            if ((ephVar != null ? ephVar.get() : null) == t) {
                return i3;
            }
            i3--;
        }
        int i4 = i + 1;
        int i5 = this.a;
        while (i4 < i5) {
            if (this.b[i4] != i2) {
                return -(i4 + 1);
            }
            eph<T> ephVar2 = this.c[i4];
            if ((ephVar2 != null ? ephVar2.get() : null) == t) {
                return i4;
            }
            i4++;
        }
        i4 = this.a;
        return -(i4 + 1);
    }

    public final boolean add(@dza T t) {
        int iFind;
        int i = this.a;
        int iIdentityHashCode = he.identityHashCode(t);
        if (i > 0) {
            iFind = find(t, iIdentityHashCode);
            if (iFind >= 0) {
                return false;
            }
        } else {
            iFind = -1;
        }
        int i2 = -(iFind + 1);
        eph<T>[] ephVarArr = this.c;
        int length = ephVarArr.length;
        if (i == length) {
            int i3 = length * 2;
            eph<T>[] ephVarArr2 = new eph[i3];
            int[] iArr = new int[i3];
            int i4 = i2 + 1;
            q70.copyInto(ephVarArr, ephVarArr2, i4, i2, i);
            q70.copyInto$default(this.c, ephVarArr2, 0, 0, i2, 6, (Object) null);
            q70.copyInto(this.b, iArr, i4, i2, i);
            q70.copyInto$default(this.b, iArr, 0, 0, i2, 6, (Object) null);
            this.c = ephVarArr2;
            this.b = iArr;
        } else {
            int i5 = i2 + 1;
            q70.copyInto(ephVarArr, ephVarArr, i5, i2, i);
            int[] iArr2 = this.b;
            q70.copyInto(iArr2, iArr2, i5, i2, i);
        }
        this.c[i2] = new eph<>(t);
        this.b[i2] = iIdentityHashCode;
        this.a++;
        return true;
    }

    @dza
    public final int[] getHashes$runtime_release() {
        return this.b;
    }

    public final int getSize$runtime_release() {
        return this.a;
    }

    @dza
    public final eph<T>[] getValues$runtime_release() {
        return this.c;
    }

    @c0g
    public final boolean isValid$runtime_release() {
        eph<T> ephVar;
        int i = this.a;
        eph<T>[] ephVarArr = this.c;
        int[] iArr = this.b;
        int length = ephVarArr.length;
        if (i > length) {
            return false;
        }
        int i2 = Integer.MIN_VALUE;
        int i3 = 0;
        while (i3 < i) {
            int i4 = iArr[i3];
            if (i4 < i2 || (ephVar = ephVarArr[i3]) == null) {
                return false;
            }
            T t = ephVar.get();
            if (t != null && i4 != he.identityHashCode(t)) {
                return false;
            }
            i3++;
            i2 = i4;
        }
        while (i < length) {
            if (iArr[i] != 0 || ephVarArr[i] != null) {
                return false;
            }
            i++;
        }
        return true;
    }

    public final void removeIf(@dza gm6<? super T, Boolean> gm6Var) {
        int size$runtime_release = getSize$runtime_release();
        int i = 0;
        int i2 = 0;
        while (true) {
            if (i >= size$runtime_release) {
                break;
            }
            eph<T> ephVar = getValues$runtime_release()[i];
            T t = ephVar != null ? ephVar.get() : null;
            if (t != null && !gm6Var.invoke(t).booleanValue()) {
                if (i2 != i) {
                    getValues$runtime_release()[i2] = ephVar;
                    getHashes$runtime_release()[i2] = getHashes$runtime_release()[i];
                }
                i2++;
            }
            i++;
        }
        for (int i3 = i2; i3 < size$runtime_release; i3++) {
            getValues$runtime_release()[i3] = null;
            getHashes$runtime_release()[i3] = 0;
        }
        if (i2 != size$runtime_release) {
            setSize$runtime_release(i2);
        }
    }

    public final void setHashes$runtime_release(@dza int[] iArr) {
        this.b = iArr;
    }

    public final void setSize$runtime_release(int i) {
        this.a = i;
    }

    public final void setValues$runtime_release(@dza eph<T>[] ephVarArr) {
        this.c = ephVarArr;
    }
}
