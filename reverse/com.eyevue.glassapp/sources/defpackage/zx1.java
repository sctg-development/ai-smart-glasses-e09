package defpackage;

/* JADX INFO: loaded from: classes.dex */
@p9f({"SMAP\nCircularIntArray.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CircularIntArray.kt\nandroidx/collection/CircularIntArray\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 CollectionPlatformUtils.jvm.kt\nandroidx/collection/CollectionPlatformUtils\n*L\n1#1,213:1\n1#2:214\n26#3:215\n26#3:216\n26#3:217\n26#3:218\n26#3:219\n26#3:220\n26#3:221\n*S KotlinDebug\n*F\n+ 1 CircularIntArray.kt\nandroidx/collection/CircularIntArray\n*L\n100#1:215\n113#1:216\n139#1:217\n156#1:218\n169#1:219\n181#1:220\n193#1:221\n*E\n"})
public final class zx1 {

    @dza
    public int[] a;
    public int b;
    public int c;
    public int d;

    @gb8
    public zx1() {
        this(0, 1, null);
    }

    private final void doubleCapacity() {
        int[] iArr = this.a;
        int length = iArr.length;
        int i = this.b;
        int i2 = length - i;
        int i3 = length << 1;
        if (i3 < 0) {
            throw new RuntimeException("Max array capacity exceeded");
        }
        int[] iArr2 = new int[i3];
        q70.copyInto(iArr, iArr2, 0, i, length);
        q70.copyInto(this.a, iArr2, i2, 0, this.b);
        this.a = iArr2;
        this.b = 0;
        this.c = length;
        this.d = i3 - 1;
    }

    public final void addFirst(int i) {
        int i2 = (this.b - 1) & this.d;
        this.b = i2;
        this.a[i2] = i;
        if (i2 == this.c) {
            doubleCapacity();
        }
    }

    public final void addLast(int i) {
        int[] iArr = this.a;
        int i2 = this.c;
        iArr[i2] = i;
        int i3 = this.d & (i2 + 1);
        this.c = i3;
        if (i3 == this.b) {
            doubleCapacity();
        }
    }

    public final void clear() {
        this.c = this.b;
    }

    public final int get(int i) {
        if (i < 0 || i >= size()) {
            i82 i82Var = i82.a;
            throw new ArrayIndexOutOfBoundsException();
        }
        return this.a[this.d & (this.b + i)];
    }

    public final int getFirst() {
        int i = this.b;
        if (i != this.c) {
            return this.a[i];
        }
        i82 i82Var = i82.a;
        throw new ArrayIndexOutOfBoundsException();
    }

    public final int getLast() {
        int i = this.b;
        int i2 = this.c;
        if (i != i2) {
            return this.a[(i2 - 1) & this.d];
        }
        i82 i82Var = i82.a;
        throw new ArrayIndexOutOfBoundsException();
    }

    public final boolean isEmpty() {
        return this.b == this.c;
    }

    public final int popFirst() {
        int i = this.b;
        if (i == this.c) {
            i82 i82Var = i82.a;
            throw new ArrayIndexOutOfBoundsException();
        }
        int i2 = this.a[i];
        this.b = (i + 1) & this.d;
        return i2;
    }

    public final int popLast() {
        int i = this.b;
        int i2 = this.c;
        if (i == i2) {
            i82 i82Var = i82.a;
            throw new ArrayIndexOutOfBoundsException();
        }
        int i3 = this.d & (i2 - 1);
        int i4 = this.a[i3];
        this.c = i3;
        return i4;
    }

    public final void removeFromEnd(int i) {
        if (i <= 0) {
            return;
        }
        if (i > size()) {
            i82 i82Var = i82.a;
            throw new ArrayIndexOutOfBoundsException();
        }
        this.c = this.d & (this.c - i);
    }

    public final void removeFromStart(int i) {
        if (i <= 0) {
            return;
        }
        if (i > size()) {
            i82 i82Var = i82.a;
            throw new ArrayIndexOutOfBoundsException();
        }
        this.b = this.d & (this.b + i);
    }

    public final int size() {
        return (this.c - this.b) & this.d;
    }

    @gb8
    public zx1(int i) {
        if (i < 1) {
            throw new IllegalArgumentException("capacity must be >= 1");
        }
        if (i > 1073741824) {
            throw new IllegalArgumentException("capacity must be <= 2^30");
        }
        i = Integer.bitCount(i) != 1 ? Integer.highestOneBit(i - 1) << 1 : i;
        this.d = i - 1;
        this.a = new int[i];
    }

    public /* synthetic */ zx1(int i, int i2, oo3 oo3Var) {
        this((i2 & 1) != 0 ? 8 : i);
    }
}
