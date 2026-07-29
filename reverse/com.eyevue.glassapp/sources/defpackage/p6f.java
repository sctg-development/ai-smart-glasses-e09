package defpackage;

/* JADX INFO: loaded from: classes.dex */
@ddf(parameters = 0)
public final class p6f {
    public static final int f = 8;
    public int a;

    @dza
    public int[] b = new int[16];

    @dza
    public int[] c = new int[16];

    @dza
    public int[] d;
    public int e;

    public p6f() {
        int[] iArr = new int[16];
        int i = 0;
        while (i < 16) {
            int i2 = i + 1;
            iArr[i] = i2;
            i = i2;
        }
        this.d = iArr;
    }

    private final int allocateHandle() {
        int length = this.d.length;
        if (this.e >= length) {
            int i = length * 2;
            int[] iArr = new int[i];
            int i2 = 0;
            while (i2 < i) {
                int i3 = i2 + 1;
                iArr[i2] = i3;
                i2 = i3;
            }
            q70.copyInto$default(this.d, iArr, 0, 0, 0, 14, (Object) null);
            this.d = iArr;
        }
        int i4 = this.e;
        this.e = this.d[i4];
        return i4;
    }

    private final void ensure(int i) {
        int[] iArr = this.b;
        int length = iArr.length;
        if (i <= length) {
            return;
        }
        int i2 = length * 2;
        int[] iArr2 = new int[i2];
        int[] iArr3 = new int[i2];
        q70.copyInto$default(iArr, iArr2, 0, 0, 0, 14, (Object) null);
        q70.copyInto$default(this.c, iArr3, 0, 0, 0, 14, (Object) null);
        this.b = iArr2;
        this.c = iArr3;
    }

    private final void freeHandle(int i) {
        this.d[i] = this.e;
        this.e = i;
    }

    public static /* synthetic */ int lowestOrDefault$default(p6f p6fVar, int i, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = 0;
        }
        return p6fVar.lowestOrDefault(i);
    }

    private final void shiftDown(int i) {
        int i2;
        int[] iArr = this.b;
        int i3 = this.a >> 1;
        while (i < i3) {
            int i4 = (i + 1) << 1;
            int i5 = i4 - 1;
            if (i4 >= this.a || (i2 = iArr[i4]) >= iArr[i5]) {
                if (iArr[i5] >= iArr[i]) {
                    return;
                }
                swap(i5, i);
                i = i5;
            } else {
                if (i2 >= iArr[i]) {
                    return;
                }
                swap(i4, i);
                i = i4;
            }
        }
    }

    private final void shiftUp(int i) {
        int[] iArr = this.b;
        int i2 = iArr[i];
        while (i > 0) {
            int i3 = ((i + 1) >> 1) - 1;
            if (iArr[i3] <= i2) {
                return;
            }
            swap(i3, i);
            i = i3;
        }
    }

    private final void swap(int i, int i2) {
        int[] iArr = this.b;
        int[] iArr2 = this.c;
        int[] iArr3 = this.d;
        int i3 = iArr[i];
        iArr[i] = iArr[i2];
        iArr[i2] = i3;
        int i4 = iArr2[i];
        iArr2[i] = iArr2[i2];
        iArr2[i2] = i4;
        iArr3[iArr2[i]] = i;
        iArr3[iArr2[i2]] = i2;
    }

    public final int add(int i) {
        ensure(this.a + 1);
        int i2 = this.a;
        this.a = i2 + 1;
        int iAllocateHandle = allocateHandle();
        this.b[i2] = i;
        this.c[i2] = iAllocateHandle;
        this.d[iAllocateHandle] = i2;
        shiftUp(i2);
        return iAllocateHandle;
    }

    public final int getSize() {
        return this.a;
    }

    public final int lowestOrDefault(int i) {
        return this.a > 0 ? this.b[0] : i;
    }

    public final void remove(int i) {
        int i2 = this.d[i];
        swap(i2, this.a - 1);
        this.a--;
        shiftUp(i2);
        shiftDown(i2);
        freeHandle(i);
    }

    @c0g
    public final void validate() {
        int i = this.a;
        int i2 = 1;
        while (i2 < i) {
            int i3 = i2 + 1;
            int[] iArr = this.b;
            if (iArr[(i3 >> 1) - 1] > iArr[i2]) {
                throw new IllegalStateException(("Index " + i2 + " is out of place").toString());
            }
            i2 = i3;
        }
    }

    @c0g
    public final void validateHandle(int i, int i2) {
        int i3 = this.d[i];
        if (this.c[i3] != i) {
            throw new IllegalStateException(("Index for handle " + i + " is corrupted").toString());
        }
        if (this.b[i3] == i2) {
            return;
        }
        throw new IllegalStateException(("Value for handle " + i + " was " + this.b[i3] + " but was supposed to be " + i2).toString());
    }
}
