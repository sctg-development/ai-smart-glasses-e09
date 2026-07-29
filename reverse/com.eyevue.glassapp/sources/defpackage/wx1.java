package defpackage;

/* JADX INFO: loaded from: classes.dex */
@p9f({"SMAP\nCircularArray.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CircularArray.kt\nandroidx/collection/CircularArray\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 CollectionPlatformUtils.jvm.kt\nandroidx/collection/CollectionPlatformUtils\n*L\n1#1,270:1\n1#2:271\n26#3:272\n26#3:273\n26#3:274\n26#3:275\n26#3:276\n26#3:277\n26#3:278\n*S KotlinDebug\n*F\n+ 1 CircularArray.kt\nandroidx/collection/CircularArray\n*L\n104#1:272\n122#1:273\n152#1:274\n187#1:275\n221#1:276\n235#1:277\n249#1:278\n*E\n"})
public final class wx1<E> {

    @dza
    public E[] a;
    public int b;
    public int c;
    public int d;

    @gb8
    public wx1() {
        this(0, 1, null);
    }

    private final void doubleCapacity() {
        E[] eArr = this.a;
        int length = eArr.length;
        int i = this.b;
        int i2 = length - i;
        int i3 = length << 1;
        if (i3 < 0) {
            throw new RuntimeException("Max array capacity exceeded");
        }
        E[] eArr2 = (E[]) new Object[i3];
        q70.copyInto(eArr, eArr2, 0, i, length);
        q70.copyInto(this.a, eArr2, i2, 0, this.b);
        this.a = eArr2;
        this.b = 0;
        this.c = length;
        this.d = i3 - 1;
    }

    public final void addFirst(E e) {
        int i = (this.b - 1) & this.d;
        this.b = i;
        this.a[i] = e;
        if (i == this.c) {
            doubleCapacity();
        }
    }

    public final void addLast(E e) {
        E[] eArr = this.a;
        int i = this.c;
        eArr[i] = e;
        int i2 = this.d & (i + 1);
        this.c = i2;
        if (i2 == this.b) {
            doubleCapacity();
        }
    }

    public final void clear() {
        removeFromStart(size());
    }

    public final E get(int i) {
        if (i < 0 || i >= size()) {
            i82 i82Var = i82.a;
            throw new ArrayIndexOutOfBoundsException();
        }
        E e = this.a[this.d & (this.b + i)];
        t08.checkNotNull(e);
        return e;
    }

    public final E getFirst() {
        int i = this.b;
        if (i == this.c) {
            i82 i82Var = i82.a;
            throw new ArrayIndexOutOfBoundsException();
        }
        E e = this.a[i];
        t08.checkNotNull(e);
        return e;
    }

    public final E getLast() {
        int i = this.b;
        int i2 = this.c;
        if (i == i2) {
            i82 i82Var = i82.a;
            throw new ArrayIndexOutOfBoundsException();
        }
        E e = this.a[(i2 - 1) & this.d];
        t08.checkNotNull(e);
        return e;
    }

    public final boolean isEmpty() {
        return this.b == this.c;
    }

    public final E popFirst() {
        int i = this.b;
        if (i == this.c) {
            i82 i82Var = i82.a;
            throw new ArrayIndexOutOfBoundsException();
        }
        E[] eArr = this.a;
        E e = eArr[i];
        eArr[i] = null;
        this.b = (i + 1) & this.d;
        return e;
    }

    public final E popLast() {
        int i = this.b;
        int i2 = this.c;
        if (i == i2) {
            i82 i82Var = i82.a;
            throw new ArrayIndexOutOfBoundsException();
        }
        int i3 = this.d & (i2 - 1);
        E[] eArr = this.a;
        E e = eArr[i3];
        eArr[i3] = null;
        this.c = i3;
        return e;
    }

    public final void removeFromEnd(int i) {
        if (i <= 0) {
            return;
        }
        if (i > size()) {
            i82 i82Var = i82.a;
            throw new ArrayIndexOutOfBoundsException();
        }
        int i2 = this.c;
        int i3 = i < i2 ? i2 - i : 0;
        for (int i4 = i3; i4 < i2; i4++) {
            this.a[i4] = null;
        }
        int i5 = this.c;
        int i6 = i5 - i3;
        int i7 = i - i6;
        this.c = i5 - i6;
        if (i7 > 0) {
            int length = this.a.length;
            this.c = length;
            int i8 = length - i7;
            for (int i9 = i8; i9 < length; i9++) {
                this.a[i9] = null;
            }
            this.c = i8;
        }
    }

    public final void removeFromStart(int i) {
        if (i <= 0) {
            return;
        }
        if (i > size()) {
            i82 i82Var = i82.a;
            throw new ArrayIndexOutOfBoundsException();
        }
        int length = this.a.length;
        int i2 = this.b;
        if (i < length - i2) {
            length = i2 + i;
        }
        while (i2 < length) {
            this.a[i2] = null;
            i2++;
        }
        int i3 = this.b;
        int i4 = length - i3;
        int i5 = i - i4;
        this.b = this.d & (i3 + i4);
        if (i5 > 0) {
            for (int i6 = 0; i6 < i5; i6++) {
                this.a[i6] = null;
            }
            this.b = i5;
        }
    }

    public final int size() {
        return (this.c - this.b) & this.d;
    }

    @gb8
    public wx1(int i) {
        if (i < 1) {
            throw new IllegalArgumentException("capacity must be >= 1");
        }
        if (i > 1073741824) {
            throw new IllegalArgumentException("capacity must be <= 2^30");
        }
        i = Integer.bitCount(i) != 1 ? Integer.highestOneBit(i - 1) << 1 : i;
        this.d = i - 1;
        this.a = (E[]) new Object[i];
    }

    public /* synthetic */ wx1(int i, int i2, oo3 oo3Var) {
        this((i2 & 1) != 0 ? 8 : i);
    }
}
