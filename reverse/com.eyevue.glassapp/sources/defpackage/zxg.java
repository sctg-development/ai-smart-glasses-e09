package defpackage;

import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes7.dex */
@db8
@p9f({"SMAP\nUIntArray.kt\nKotlin\n*S Kotlin\n*F\n+ 1 UIntArray.kt\nkotlin/UIntArray\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,82:1\n1734#2,3:83\n*S KotlinDebug\n*F\n+ 1 UIntArray.kt\nkotlin/UIntArray\n*L\n58#1:83,3\n*E\n"})
@s65
@nxe(version = "1.3")
public final class zxg implements Collection<qxg>, cc8 {

    @dza
    public final int[] a;

    public static final class a implements Iterator<qxg>, cc8 {

        @dza
        public final int[] a;
        public int b;

        public a(@dza int[] iArr) {
            t08.checkNotNullParameter(iArr, "array");
            this.a = iArr;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.b < this.a.length;
        }

        @Override // java.util.Iterator
        public /* bridge */ /* synthetic */ qxg next() {
            return qxg.m4023boximpl(m6354nextpVg5ArA());
        }

        /* JADX INFO: renamed from: next-pVg5ArA, reason: not valid java name */
        public int m6354nextpVg5ArA() {
            int i = this.b;
            int[] iArr = this.a;
            if (i >= iArr.length) {
                throw new NoSuchElementException(String.valueOf(this.b));
            }
            this.b = i + 1;
            return qxg.m4029constructorimpl(iArr[i]);
        }

        @Override // java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    @o1d
    private /* synthetic */ zxg(int[] iArr) {
        this.a = iArr;
    }

    /* JADX INFO: renamed from: box-impl, reason: not valid java name */
    public static final /* synthetic */ zxg m6337boximpl(int[] iArr) {
        return new zxg(iArr);
    }

    @dza
    @o1d
    /* JADX INFO: renamed from: constructor-impl, reason: not valid java name */
    public static int[] m6339constructorimpl(@dza int[] iArr) {
        t08.checkNotNullParameter(iArr, "storage");
        return iArr;
    }

    /* JADX INFO: renamed from: containsAll-impl, reason: not valid java name */
    public static boolean m6341containsAllimpl(int[] iArr, @dza Collection<qxg> collection) {
        t08.checkNotNullParameter(collection, "elements");
        Collection<qxg> collection2 = collection;
        if (collection2.isEmpty()) {
            return true;
        }
        for (Object obj : collection2) {
            if (!(obj instanceof qxg) || !a80.contains(iArr, ((qxg) obj).m4081unboximpl())) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: equals-impl, reason: not valid java name */
    public static boolean m6342equalsimpl(int[] iArr, Object obj) {
        return (obj instanceof zxg) && t08.areEqual(iArr, ((zxg) obj).m6353unboximpl());
    }

    /* JADX INFO: renamed from: equals-impl0, reason: not valid java name */
    public static final boolean m6343equalsimpl0(int[] iArr, int[] iArr2) {
        return t08.areEqual(iArr, iArr2);
    }

    /* JADX INFO: renamed from: get-pVg5ArA, reason: not valid java name */
    public static final int m6344getpVg5ArA(int[] iArr, int i) {
        return qxg.m4029constructorimpl(iArr[i]);
    }

    /* JADX INFO: renamed from: getSize-impl, reason: not valid java name */
    public static int m6345getSizeimpl(int[] iArr) {
        return iArr.length;
    }

    @o1d
    public static /* synthetic */ void getStorage$annotations() {
    }

    /* JADX INFO: renamed from: hashCode-impl, reason: not valid java name */
    public static int m6346hashCodeimpl(int[] iArr) {
        return Arrays.hashCode(iArr);
    }

    /* JADX INFO: renamed from: isEmpty-impl, reason: not valid java name */
    public static boolean m6347isEmptyimpl(int[] iArr) {
        return iArr.length == 0;
    }

    @dza
    /* JADX INFO: renamed from: iterator-impl, reason: not valid java name */
    public static Iterator<qxg> m6348iteratorimpl(int[] iArr) {
        return new a(iArr);
    }

    /* JADX INFO: renamed from: set-VXSXFK8, reason: not valid java name */
    public static final void m6349setVXSXFK8(int[] iArr, int i, int i2) {
        iArr[i] = i2;
    }

    /* JADX INFO: renamed from: toString-impl, reason: not valid java name */
    public static String m6350toStringimpl(int[] iArr) {
        return "UIntArray(storage=" + Arrays.toString(iArr) + ')';
    }

    @Override // java.util.Collection
    public /* bridge */ /* synthetic */ boolean add(qxg qxgVar) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    /* JADX INFO: renamed from: add-WZ4Q5Ns, reason: not valid java name */
    public boolean m6351addWZ4Q5Ns(int i) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Collection
    public boolean addAll(Collection<? extends qxg> collection) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Collection
    public void clear() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Collection
    public final /* bridge */ boolean contains(Object obj) {
        if (obj instanceof qxg) {
            return m6352containsWZ4Q5Ns(((qxg) obj).m4081unboximpl());
        }
        return false;
    }

    /* JADX INFO: renamed from: contains-WZ4Q5Ns, reason: not valid java name */
    public boolean m6352containsWZ4Q5Ns(int i) {
        return m6340containsWZ4Q5Ns(this.a, i);
    }

    @Override // java.util.Collection
    public boolean containsAll(@dza Collection<? extends Object> collection) {
        t08.checkNotNullParameter(collection, "elements");
        return m6341containsAllimpl(this.a, collection);
    }

    @Override // java.util.Collection
    public boolean equals(Object obj) {
        return m6342equalsimpl(this.a, obj);
    }

    @Override // java.util.Collection
    /* JADX INFO: renamed from: getSize, reason: merged with bridge method [inline-methods] */
    public int size() {
        return m6345getSizeimpl(this.a);
    }

    @Override // java.util.Collection
    public int hashCode() {
        return m6346hashCodeimpl(this.a);
    }

    @Override // java.util.Collection
    public boolean isEmpty() {
        return m6347isEmptyimpl(this.a);
    }

    @Override // java.util.Collection, java.lang.Iterable
    @dza
    public Iterator<qxg> iterator() {
        return m6348iteratorimpl(this.a);
    }

    @Override // java.util.Collection
    public boolean remove(Object obj) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Collection
    public boolean removeAll(Collection<? extends Object> collection) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Collection
    public boolean retainAll(Collection<? extends Object> collection) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Collection
    public Object[] toArray() {
        return n82.toArray(this);
    }

    public String toString() {
        return m6350toStringimpl(this.a);
    }

    /* JADX INFO: renamed from: unbox-impl, reason: not valid java name */
    public final /* synthetic */ int[] m6353unboximpl() {
        return this.a;
    }

    @dza
    /* JADX INFO: renamed from: constructor-impl, reason: not valid java name */
    public static int[] m6338constructorimpl(int i) {
        return m6339constructorimpl(new int[i]);
    }

    /* JADX INFO: renamed from: contains-WZ4Q5Ns, reason: not valid java name */
    public static boolean m6340containsWZ4Q5Ns(int[] iArr, int i) {
        return a80.contains(iArr, i);
    }

    @Override // java.util.Collection
    public <T> T[] toArray(T[] tArr) {
        t08.checkNotNullParameter(tArr, "array");
        return (T[]) n82.toArray(this, tArr);
    }
}
