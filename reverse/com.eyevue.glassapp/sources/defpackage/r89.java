package defpackage;

import android.util.LongSparseArray;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
@p9f({"SMAP\nLongSparseArray.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LongSparseArray.kt\nandroidx/core/util/LongSparseArrayKt\n*L\n1#1,99:1\n77#1,4:100\n*S KotlinDebug\n*F\n+ 1 LongSparseArray.kt\nandroidx/core/util/LongSparseArrayKt\n*L\n73#1:100,4\n*E\n"})
public final class r89 {

    public static final class a extends x79 {
        public int a;
        public final /* synthetic */ LongSparseArray<T> b;

        public a(LongSparseArray<T> longSparseArray) {
            this.b = longSparseArray;
        }

        public final int getIndex() {
            return this.a;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.a < this.b.size();
        }

        @Override // defpackage.x79
        public long nextLong() {
            LongSparseArray<T> longSparseArray = this.b;
            int i = this.a;
            this.a = i + 1;
            return longSparseArray.keyAt(i);
        }

        public final void setIndex(int i) {
            this.a = i;
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    public static final class b<T> implements Iterator<T>, cc8 {
        public int a;
        public final /* synthetic */ LongSparseArray<T> b;

        public b(LongSparseArray<T> longSparseArray) {
            this.b = longSparseArray;
        }

        public final int getIndex() {
            return this.a;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.a < this.b.size();
        }

        @Override // java.util.Iterator
        public T next() {
            LongSparseArray<T> longSparseArray = this.b;
            int i = this.a;
            this.a = i + 1;
            return longSparseArray.valueAt(i);
        }

        @Override // java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }

        public final void setIndex(int i) {
            this.a = i;
        }
    }

    public static final <T> boolean contains(@dza LongSparseArray<T> longSparseArray, long j) {
        return longSparseArray.indexOfKey(j) >= 0;
    }

    public static final <T> boolean containsKey(@dza LongSparseArray<T> longSparseArray, long j) {
        return longSparseArray.indexOfKey(j) >= 0;
    }

    public static final <T> boolean containsValue(@dza LongSparseArray<T> longSparseArray, T t) {
        return longSparseArray.indexOfValue(t) >= 0;
    }

    public static final <T> void forEach(@dza LongSparseArray<T> longSparseArray, @dza wm6<? super Long, ? super T, u1h> wm6Var) {
        int size = longSparseArray.size();
        for (int i = 0; i < size; i++) {
            wm6Var.invoke(Long.valueOf(longSparseArray.keyAt(i)), longSparseArray.valueAt(i));
        }
    }

    public static final <T> T getOrDefault(@dza LongSparseArray<T> longSparseArray, long j, T t) {
        T t2 = longSparseArray.get(j);
        return t2 == null ? t : t2;
    }

    public static final <T> T getOrElse(@dza LongSparseArray<T> longSparseArray, long j, @dza dm6<? extends T> dm6Var) {
        T t = longSparseArray.get(j);
        return t == null ? dm6Var.invoke() : t;
    }

    public static final <T> int getSize(@dza LongSparseArray<T> longSparseArray) {
        return longSparseArray.size();
    }

    public static final <T> boolean isEmpty(@dza LongSparseArray<T> longSparseArray) {
        return longSparseArray.size() == 0;
    }

    public static final <T> boolean isNotEmpty(@dza LongSparseArray<T> longSparseArray) {
        return longSparseArray.size() != 0;
    }

    @dza
    public static final <T> x79 keyIterator(@dza LongSparseArray<T> longSparseArray) {
        return new a(longSparseArray);
    }

    @dza
    public static final <T> LongSparseArray<T> plus(@dza LongSparseArray<T> longSparseArray, @dza LongSparseArray<T> longSparseArray2) {
        LongSparseArray<T> longSparseArray3 = new LongSparseArray<>(longSparseArray.size() + longSparseArray2.size());
        putAll(longSparseArray3, longSparseArray);
        putAll(longSparseArray3, longSparseArray2);
        return longSparseArray3;
    }

    public static final <T> void putAll(@dza LongSparseArray<T> longSparseArray, @dza LongSparseArray<T> longSparseArray2) {
        int size = longSparseArray2.size();
        for (int i = 0; i < size; i++) {
            longSparseArray.put(longSparseArray2.keyAt(i), longSparseArray2.valueAt(i));
        }
    }

    public static final <T> boolean remove(@dza LongSparseArray<T> longSparseArray, long j, T t) {
        int iIndexOfKey = longSparseArray.indexOfKey(j);
        if (iIndexOfKey < 0 || !t08.areEqual(t, longSparseArray.valueAt(iIndexOfKey))) {
            return false;
        }
        longSparseArray.removeAt(iIndexOfKey);
        return true;
    }

    public static final <T> void set(@dza LongSparseArray<T> longSparseArray, long j, T t) {
        longSparseArray.put(j, t);
    }

    @dza
    public static final <T> Iterator<T> valueIterator(@dza LongSparseArray<T> longSparseArray) {
        return new b(longSparseArray);
    }
}
