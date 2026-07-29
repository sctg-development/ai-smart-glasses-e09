package defpackage;

import android.util.SparseArray;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
@p9f({"SMAP\nSparseArray.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SparseArray.kt\nandroidx/core/util/SparseArrayKt\n*L\n1#1,94:1\n76#1,4:95\n*S KotlinDebug\n*F\n+ 1 SparseArray.kt\nandroidx/core/util/SparseArrayKt\n*L\n72#1:95,4\n*E\n"})
public final class vaf {

    public static final class a extends ut7 {
        public int a;
        public final /* synthetic */ SparseArray<T> b;

        public a(SparseArray<T> sparseArray) {
            this.b = sparseArray;
        }

        public final int getIndex() {
            return this.a;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.a < this.b.size();
        }

        @Override // defpackage.ut7
        public int nextInt() {
            SparseArray<T> sparseArray = this.b;
            int i = this.a;
            this.a = i + 1;
            return sparseArray.keyAt(i);
        }

        public final void setIndex(int i) {
            this.a = i;
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    public static final class b<T> implements Iterator<T>, cc8 {
        public int a;
        public final /* synthetic */ SparseArray<T> b;

        public b(SparseArray<T> sparseArray) {
            this.b = sparseArray;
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
            SparseArray<T> sparseArray = this.b;
            int i = this.a;
            this.a = i + 1;
            return sparseArray.valueAt(i);
        }

        @Override // java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }

        public final void setIndex(int i) {
            this.a = i;
        }
    }

    public static final <T> boolean contains(@dza SparseArray<T> sparseArray, int i) {
        return sparseArray.indexOfKey(i) >= 0;
    }

    public static final <T> boolean containsKey(@dza SparseArray<T> sparseArray, int i) {
        return sparseArray.indexOfKey(i) >= 0;
    }

    public static final <T> boolean containsValue(@dza SparseArray<T> sparseArray, T t) {
        return sparseArray.indexOfValue(t) >= 0;
    }

    public static final <T> void forEach(@dza SparseArray<T> sparseArray, @dza wm6<? super Integer, ? super T, u1h> wm6Var) {
        int size = sparseArray.size();
        for (int i = 0; i < size; i++) {
            wm6Var.invoke(Integer.valueOf(sparseArray.keyAt(i)), sparseArray.valueAt(i));
        }
    }

    public static final <T> T getOrDefault(@dza SparseArray<T> sparseArray, int i, T t) {
        T t2 = sparseArray.get(i);
        return t2 == null ? t : t2;
    }

    public static final <T> T getOrElse(@dza SparseArray<T> sparseArray, int i, @dza dm6<? extends T> dm6Var) {
        T t = sparseArray.get(i);
        return t == null ? dm6Var.invoke() : t;
    }

    public static final <T> int getSize(@dza SparseArray<T> sparseArray) {
        return sparseArray.size();
    }

    public static final <T> boolean isEmpty(@dza SparseArray<T> sparseArray) {
        return sparseArray.size() == 0;
    }

    public static final <T> boolean isNotEmpty(@dza SparseArray<T> sparseArray) {
        return sparseArray.size() != 0;
    }

    @dza
    public static final <T> ut7 keyIterator(@dza SparseArray<T> sparseArray) {
        return new a(sparseArray);
    }

    @dza
    public static final <T> SparseArray<T> plus(@dza SparseArray<T> sparseArray, @dza SparseArray<T> sparseArray2) {
        SparseArray<T> sparseArray3 = new SparseArray<>(sparseArray.size() + sparseArray2.size());
        putAll(sparseArray3, sparseArray);
        putAll(sparseArray3, sparseArray2);
        return sparseArray3;
    }

    public static final <T> void putAll(@dza SparseArray<T> sparseArray, @dza SparseArray<T> sparseArray2) {
        int size = sparseArray2.size();
        for (int i = 0; i < size; i++) {
            sparseArray.put(sparseArray2.keyAt(i), sparseArray2.valueAt(i));
        }
    }

    public static final <T> boolean remove(@dza SparseArray<T> sparseArray, int i, T t) {
        int iIndexOfKey = sparseArray.indexOfKey(i);
        if (iIndexOfKey < 0 || !t08.areEqual(t, sparseArray.valueAt(iIndexOfKey))) {
            return false;
        }
        sparseArray.removeAt(iIndexOfKey);
        return true;
    }

    public static final <T> void set(@dza SparseArray<T> sparseArray, int i, T t) {
        sparseArray.put(i, t);
    }

    @dza
    public static final <T> Iterator<T> valueIterator(@dza SparseArray<T> sparseArray) {
        return new b(sparseArray);
    }
}
