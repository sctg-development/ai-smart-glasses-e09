package defpackage;

/* JADX INFO: loaded from: classes6.dex */
public final class vob<T> {
    public static final int f = -1640531527;
    public final float a;
    public int b;
    public int c;
    public int d;
    public T[] e;

    public vob() {
        this(16, 0.75f);
    }

    public static int a(int x) {
        int i = x * (-1640531527);
        return i ^ (i >>> 16);
    }

    public boolean add(T value) {
        T t;
        T[] tArr = this.e;
        int i = this.b;
        int iA = a(value.hashCode()) & i;
        T t2 = tArr[iA];
        if (t2 != null) {
            if (t2.equals(value)) {
                return false;
            }
            do {
                iA = (iA + 1) & i;
                t = tArr[iA];
                if (t == null) {
                }
            } while (!t.equals(value));
            return false;
        }
        tArr[iA] = value;
        int i2 = this.c + 1;
        this.c = i2;
        if (i2 >= this.d) {
            b();
        }
        return true;
    }

    public void b() {
        T t;
        T[] tArr = this.e;
        int length = tArr.length;
        int i = length << 1;
        int i2 = i - 1;
        T[] tArr2 = (T[]) new Object[i];
        int i3 = this.c;
        while (true) {
            int i4 = i3 - 1;
            if (i3 == 0) {
                this.b = i2;
                this.d = (int) (i * this.a);
                this.e = tArr2;
                return;
            }
            do {
                length--;
                t = tArr[length];
            } while (t == null);
            int iA = a(t.hashCode()) & i2;
            if (tArr2[iA] != null) {
                do {
                    iA = (iA + 1) & i2;
                } while (tArr2[iA] != null);
            }
            tArr2[iA] = tArr[length];
            i3 = i4;
        }
    }

    public boolean c(int pos, T[] a, int m) {
        int i;
        T t;
        this.c--;
        while (true) {
            int i2 = pos + 1;
            while (true) {
                i = i2 & m;
                t = a[i];
                if (t != null) {
                    int iA = a(t.hashCode()) & m;
                    if (pos > i) {
                        if (pos >= iA && iA > i) {
                            break;
                        }
                        i2 = i + 1;
                    } else {
                        if (pos >= iA || iA > i) {
                            break;
                        }
                        i2 = i + 1;
                    }
                } else {
                    a[pos] = null;
                    return true;
                }
            }
            a[pos] = t;
            pos = i;
        }
    }

    public Object[] keys() {
        return this.e;
    }

    public boolean remove(T value) {
        T t;
        T[] tArr = this.e;
        int i = this.b;
        int iA = a(value.hashCode()) & i;
        T t2 = tArr[iA];
        if (t2 == null) {
            return false;
        }
        if (t2.equals(value)) {
            return c(iA, tArr, i);
        }
        do {
            iA = (iA + 1) & i;
            t = tArr[iA];
            if (t == null) {
                return false;
            }
        } while (!t.equals(value));
        return c(iA, tArr, i);
    }

    public int size() {
        return this.c;
    }

    public vob(int capacity) {
        this(capacity, 0.75f);
    }

    public vob(int i, float f2) {
        this.a = f2;
        int iRoundToPowerOfTwo = coc.roundToPowerOfTwo(i);
        this.b = iRoundToPowerOfTwo - 1;
        this.d = (int) (f2 * iRoundToPowerOfTwo);
        this.e = (T[]) new Object[iRoundToPowerOfTwo];
    }
}
