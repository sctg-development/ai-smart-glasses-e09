package defpackage;

import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes7.dex */
@db8
@p9f({"SMAP\nUShortArray.kt\nKotlin\n*S Kotlin\n*F\n+ 1 UShortArray.kt\nkotlin/UShortArray\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,82:1\n1734#2,3:83\n*S KotlinDebug\n*F\n+ 1 UShortArray.kt\nkotlin/UShortArray\n*L\n58#1:83,3\n*E\n"})
@s65
@nxe(version = "1.3")
public final class dzg implements Collection<czg>, cc8 {

    @dza
    public final short[] a;

    public static final class a implements Iterator<czg>, cc8 {

        @dza
        public final short[] a;
        public int b;

        public a(@dza short[] sArr) {
            t08.checkNotNullParameter(sArr, "array");
            this.a = sArr;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.b < this.a.length;
        }

        @Override // java.util.Iterator
        public /* bridge */ /* synthetic */ czg next() {
            return czg.m1148boximpl(m1516nextMh2AYeg());
        }

        /* JADX INFO: renamed from: next-Mh2AYeg, reason: not valid java name */
        public short m1516nextMh2AYeg() {
            int i = this.b;
            short[] sArr = this.a;
            if (i >= sArr.length) {
                throw new NoSuchElementException(String.valueOf(this.b));
            }
            this.b = i + 1;
            return czg.m1154constructorimpl(sArr[i]);
        }

        @Override // java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    @o1d
    private /* synthetic */ dzg(short[] sArr) {
        this.a = sArr;
    }

    /* JADX INFO: renamed from: box-impl, reason: not valid java name */
    public static final /* synthetic */ dzg m1499boximpl(short[] sArr) {
        return new dzg(sArr);
    }

    @dza
    @o1d
    /* JADX INFO: renamed from: constructor-impl, reason: not valid java name */
    public static short[] m1501constructorimpl(@dza short[] sArr) {
        t08.checkNotNullParameter(sArr, "storage");
        return sArr;
    }

    /* JADX INFO: renamed from: containsAll-impl, reason: not valid java name */
    public static boolean m1503containsAllimpl(short[] sArr, @dza Collection<czg> collection) {
        t08.checkNotNullParameter(collection, "elements");
        Collection<czg> collection2 = collection;
        if (collection2.isEmpty()) {
            return true;
        }
        for (Object obj : collection2) {
            if (!(obj instanceof czg) || !a80.contains(sArr, ((czg) obj).m1204unboximpl())) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: equals-impl, reason: not valid java name */
    public static boolean m1504equalsimpl(short[] sArr, Object obj) {
        return (obj instanceof dzg) && t08.areEqual(sArr, ((dzg) obj).m1515unboximpl());
    }

    /* JADX INFO: renamed from: equals-impl0, reason: not valid java name */
    public static final boolean m1505equalsimpl0(short[] sArr, short[] sArr2) {
        return t08.areEqual(sArr, sArr2);
    }

    /* JADX INFO: renamed from: get-Mh2AYeg, reason: not valid java name */
    public static final short m1506getMh2AYeg(short[] sArr, int i) {
        return czg.m1154constructorimpl(sArr[i]);
    }

    /* JADX INFO: renamed from: getSize-impl, reason: not valid java name */
    public static int m1507getSizeimpl(short[] sArr) {
        return sArr.length;
    }

    @o1d
    public static /* synthetic */ void getStorage$annotations() {
    }

    /* JADX INFO: renamed from: hashCode-impl, reason: not valid java name */
    public static int m1508hashCodeimpl(short[] sArr) {
        return Arrays.hashCode(sArr);
    }

    /* JADX INFO: renamed from: isEmpty-impl, reason: not valid java name */
    public static boolean m1509isEmptyimpl(short[] sArr) {
        return sArr.length == 0;
    }

    @dza
    /* JADX INFO: renamed from: iterator-impl, reason: not valid java name */
    public static Iterator<czg> m1510iteratorimpl(short[] sArr) {
        return new a(sArr);
    }

    /* JADX INFO: renamed from: set-01HTLdE, reason: not valid java name */
    public static final void m1511set01HTLdE(short[] sArr, int i, short s) {
        sArr[i] = s;
    }

    /* JADX INFO: renamed from: toString-impl, reason: not valid java name */
    public static String m1512toStringimpl(short[] sArr) {
        return "UShortArray(storage=" + Arrays.toString(sArr) + ')';
    }

    @Override // java.util.Collection
    public /* bridge */ /* synthetic */ boolean add(czg czgVar) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    /* JADX INFO: renamed from: add-xj2QHRw, reason: not valid java name */
    public boolean m1513addxj2QHRw(short s) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Collection
    public boolean addAll(Collection<? extends czg> collection) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Collection
    public void clear() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Collection
    public final /* bridge */ boolean contains(Object obj) {
        if (obj instanceof czg) {
            return m1514containsxj2QHRw(((czg) obj).m1204unboximpl());
        }
        return false;
    }

    /* JADX INFO: renamed from: contains-xj2QHRw, reason: not valid java name */
    public boolean m1514containsxj2QHRw(short s) {
        return m1502containsxj2QHRw(this.a, s);
    }

    @Override // java.util.Collection
    public boolean containsAll(@dza Collection<? extends Object> collection) {
        t08.checkNotNullParameter(collection, "elements");
        return m1503containsAllimpl(this.a, collection);
    }

    @Override // java.util.Collection
    public boolean equals(Object obj) {
        return m1504equalsimpl(this.a, obj);
    }

    @Override // java.util.Collection
    /* JADX INFO: renamed from: getSize, reason: merged with bridge method [inline-methods] */
    public int size() {
        return m1507getSizeimpl(this.a);
    }

    @Override // java.util.Collection
    public int hashCode() {
        return m1508hashCodeimpl(this.a);
    }

    @Override // java.util.Collection
    public boolean isEmpty() {
        return m1509isEmptyimpl(this.a);
    }

    @Override // java.util.Collection, java.lang.Iterable
    @dza
    public Iterator<czg> iterator() {
        return m1510iteratorimpl(this.a);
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
        return m1512toStringimpl(this.a);
    }

    /* JADX INFO: renamed from: unbox-impl, reason: not valid java name */
    public final /* synthetic */ short[] m1515unboximpl() {
        return this.a;
    }

    @dza
    /* JADX INFO: renamed from: constructor-impl, reason: not valid java name */
    public static short[] m1500constructorimpl(int i) {
        return m1501constructorimpl(new short[i]);
    }

    /* JADX INFO: renamed from: contains-xj2QHRw, reason: not valid java name */
    public static boolean m1502containsxj2QHRw(short[] sArr, short s) {
        return a80.contains(sArr, s);
    }

    @Override // java.util.Collection
    public <T> T[] toArray(T[] tArr) {
        t08.checkNotNullParameter(tArr, "array");
        return (T[]) n82.toArray(this, tArr);
    }
}
