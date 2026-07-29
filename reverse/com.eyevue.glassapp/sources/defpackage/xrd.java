package defpackage;

import java.util.Arrays;
import java.util.Iterator;
import java.util.RandomAccess;

/* JADX INFO: loaded from: classes7.dex */
@p9f({"SMAP\nSlidingWindow.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SlidingWindow.kt\nkotlin/collections/RingBuffer\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,206:1\n204#1:208\n204#1:209\n204#1:210\n1#2:207\n*S KotlinDebug\n*F\n+ 1 SlidingWindow.kt\nkotlin/collections/RingBuffer\n*L\n106#1:208\n175#1:209\n188#1:210\n*E\n"})
public final class xrd<T> extends l2<T> implements RandomAccess {

    @dza
    public final Object[] a;
    public final int b;
    public int c;
    public int d;

    @p9f({"SMAP\nSlidingWindow.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SlidingWindow.kt\nkotlin/collections/RingBuffer$iterator$1\n+ 2 SlidingWindow.kt\nkotlin/collections/RingBuffer\n*L\n1#1,206:1\n204#2:207\n*S KotlinDebug\n*F\n+ 1 SlidingWindow.kt\nkotlin/collections/RingBuffer$iterator$1\n*L\n121#1:207\n*E\n"})
    public static final class a extends e2<T> {
        public int c;
        public int d;
        public final /* synthetic */ xrd<T> e;

        public a(xrd<T> xrdVar) {
            this.e = xrdVar;
            this.c = xrdVar.size();
            this.d = xrdVar.c;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // defpackage.e2
        public void a() {
            if (this.c == 0) {
                b();
                return;
            }
            c(this.e.a[this.d]);
            this.d = (this.d + 1) % this.e.b;
            this.c--;
        }
    }

    public xrd(@dza Object[] objArr, int i) {
        t08.checkNotNullParameter(objArr, "buffer");
        this.a = objArr;
        if (i < 0) {
            throw new IllegalArgumentException(("ring buffer filled size should not be negative but it is " + i).toString());
        }
        if (i <= objArr.length) {
            this.b = objArr.length;
            this.d = i;
            return;
        }
        throw new IllegalArgumentException(("ring buffer filled size: " + i + " cannot be larger than the buffer size: " + objArr.length).toString());
    }

    private final int forward(int i, int i2) {
        return (i + i2) % this.b;
    }

    @Override // java.util.Collection, java.util.List
    public final void add(T t) {
        if (isFull()) {
            throw new IllegalStateException("ring buffer is full");
        }
        this.a[(this.c + size()) % this.b] = t;
        this.d = size() + 1;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @dza
    public final xrd<T> expanded(int i) {
        Object[] array;
        int i2 = this.b;
        int iCoerceAtMost = y6d.coerceAtMost(i2 + (i2 >> 1) + 1, i);
        if (this.c == 0) {
            array = Arrays.copyOf(this.a, iCoerceAtMost);
            t08.checkNotNullExpressionValue(array, "copyOf(...)");
        } else {
            array = toArray(new Object[iCoerceAtMost]);
        }
        return new xrd<>(array, size());
    }

    @Override // defpackage.l2, java.util.List
    public T get(int i) {
        l2.Companion.checkElementIndex$kotlin_stdlib(i, size());
        return (T) this.a[(this.c + i) % this.b];
    }

    @Override // defpackage.l2, defpackage.s0
    public int getSize() {
        return this.d;
    }

    public final boolean isFull() {
        return size() == this.b;
    }

    @Override // defpackage.l2, defpackage.s0, java.util.Collection, java.lang.Iterable, java.util.List
    @dza
    public Iterator<T> iterator() {
        return new a(this);
    }

    public final void removeFirst(int i) {
        if (i < 0) {
            throw new IllegalArgumentException(("n shouldn't be negative but it is " + i).toString());
        }
        if (i > size()) {
            throw new IllegalArgumentException(("n shouldn't be greater than the buffer size: n = " + i + ", size = " + size()).toString());
        }
        if (i > 0) {
            int i2 = this.c;
            int i3 = (i2 + i) % this.b;
            if (i2 > i3) {
                q70.fill(this.a, (Object) null, i2, this.b);
                q70.fill(this.a, (Object) null, 0, i3);
            } else {
                q70.fill(this.a, (Object) null, i2, i3);
            }
            this.c = i3;
            this.d = size() - i;
        }
    }

    @Override // defpackage.s0, java.util.Collection
    @dza
    public <T> T[] toArray(@dza T[] tArr) {
        t08.checkNotNullParameter(tArr, "array");
        int length = tArr.length;
        Object[] objArr = tArr;
        if (length < size()) {
            Object[] objArr2 = (T[]) Arrays.copyOf(tArr, size());
            t08.checkNotNullExpressionValue(objArr2, "copyOf(...)");
            objArr = objArr2;
        }
        int size = size();
        int i = 0;
        int i2 = 0;
        for (int i3 = this.c; i2 < size && i3 < this.b; i3++) {
            objArr[i2] = this.a[i3];
            i2++;
        }
        while (i2 < size) {
            objArr[i2] = this.a[i];
            i2++;
            i++;
        }
        return (T[]) s82.terminateCollectionToArray(size, objArr);
    }

    public xrd(int i) {
        this(new Object[i], 0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.s0, java.util.Collection
    @dza
    public Object[] toArray() {
        return toArray(new Object[size()]);
    }
}
