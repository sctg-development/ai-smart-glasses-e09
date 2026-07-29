package defpackage;

import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes7.dex */
@db8
@p9f({"SMAP\nULongArray.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ULongArray.kt\nkotlin/ULongArray\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,82:1\n1734#2,3:83\n*S KotlinDebug\n*F\n+ 1 ULongArray.kt\nkotlin/ULongArray\n*L\n58#1:83,3\n*E\n"})
@s65
@nxe(version = "1.3")
public final class jyg implements Collection<iyg>, cc8 {

    @dza
    public final long[] a;

    public static final class a implements Iterator<iyg>, cc8 {

        @dza
        public final long[] a;
        public int b;

        public a(@dza long[] jArr) {
            t08.checkNotNullParameter(jArr, "array");
            this.a = jArr;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.b < this.a.length;
        }

        @Override // java.util.Iterator
        public /* bridge */ /* synthetic */ iyg next() {
            return iyg.m2341boximpl(m2525nextsVKNKU());
        }

        /* JADX INFO: renamed from: next-s-VKNKU, reason: not valid java name */
        public long m2525nextsVKNKU() {
            int i = this.b;
            long[] jArr = this.a;
            if (i >= jArr.length) {
                throw new NoSuchElementException(String.valueOf(this.b));
            }
            this.b = i + 1;
            return iyg.m2347constructorimpl(jArr[i]);
        }

        @Override // java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    @o1d
    private /* synthetic */ jyg(long[] jArr) {
        this.a = jArr;
    }

    /* JADX INFO: renamed from: box-impl, reason: not valid java name */
    public static final /* synthetic */ jyg m2508boximpl(long[] jArr) {
        return new jyg(jArr);
    }

    @dza
    @o1d
    /* JADX INFO: renamed from: constructor-impl, reason: not valid java name */
    public static long[] m2510constructorimpl(@dza long[] jArr) {
        t08.checkNotNullParameter(jArr, "storage");
        return jArr;
    }

    /* JADX INFO: renamed from: containsAll-impl, reason: not valid java name */
    public static boolean m2512containsAllimpl(long[] jArr, @dza Collection<iyg> collection) {
        t08.checkNotNullParameter(collection, "elements");
        Collection<iyg> collection2 = collection;
        if (collection2.isEmpty()) {
            return true;
        }
        for (Object obj : collection2) {
            if (!(obj instanceof iyg) || !a80.contains(jArr, ((iyg) obj).m2399unboximpl())) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: equals-impl, reason: not valid java name */
    public static boolean m2513equalsimpl(long[] jArr, Object obj) {
        return (obj instanceof jyg) && t08.areEqual(jArr, ((jyg) obj).m2524unboximpl());
    }

    /* JADX INFO: renamed from: equals-impl0, reason: not valid java name */
    public static final boolean m2514equalsimpl0(long[] jArr, long[] jArr2) {
        return t08.areEqual(jArr, jArr2);
    }

    /* JADX INFO: renamed from: get-s-VKNKU, reason: not valid java name */
    public static final long m2515getsVKNKU(long[] jArr, int i) {
        return iyg.m2347constructorimpl(jArr[i]);
    }

    /* JADX INFO: renamed from: getSize-impl, reason: not valid java name */
    public static int m2516getSizeimpl(long[] jArr) {
        return jArr.length;
    }

    @o1d
    public static /* synthetic */ void getStorage$annotations() {
    }

    /* JADX INFO: renamed from: hashCode-impl, reason: not valid java name */
    public static int m2517hashCodeimpl(long[] jArr) {
        return Arrays.hashCode(jArr);
    }

    /* JADX INFO: renamed from: isEmpty-impl, reason: not valid java name */
    public static boolean m2518isEmptyimpl(long[] jArr) {
        return jArr.length == 0;
    }

    @dza
    /* JADX INFO: renamed from: iterator-impl, reason: not valid java name */
    public static Iterator<iyg> m2519iteratorimpl(long[] jArr) {
        return new a(jArr);
    }

    /* JADX INFO: renamed from: set-k8EXiF4, reason: not valid java name */
    public static final void m2520setk8EXiF4(long[] jArr, int i, long j) {
        jArr[i] = j;
    }

    /* JADX INFO: renamed from: toString-impl, reason: not valid java name */
    public static String m2521toStringimpl(long[] jArr) {
        return "ULongArray(storage=" + Arrays.toString(jArr) + ')';
    }

    @Override // java.util.Collection
    public /* bridge */ /* synthetic */ boolean add(iyg iygVar) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    /* JADX INFO: renamed from: add-VKZWuLQ, reason: not valid java name */
    public boolean m2522addVKZWuLQ(long j) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Collection
    public boolean addAll(Collection<? extends iyg> collection) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Collection
    public void clear() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Collection
    public final /* bridge */ boolean contains(Object obj) {
        if (obj instanceof iyg) {
            return m2523containsVKZWuLQ(((iyg) obj).m2399unboximpl());
        }
        return false;
    }

    /* JADX INFO: renamed from: contains-VKZWuLQ, reason: not valid java name */
    public boolean m2523containsVKZWuLQ(long j) {
        return m2511containsVKZWuLQ(this.a, j);
    }

    @Override // java.util.Collection
    public boolean containsAll(@dza Collection<? extends Object> collection) {
        t08.checkNotNullParameter(collection, "elements");
        return m2512containsAllimpl(this.a, collection);
    }

    @Override // java.util.Collection
    public boolean equals(Object obj) {
        return m2513equalsimpl(this.a, obj);
    }

    @Override // java.util.Collection
    /* JADX INFO: renamed from: getSize, reason: merged with bridge method [inline-methods] */
    public int size() {
        return m2516getSizeimpl(this.a);
    }

    @Override // java.util.Collection
    public int hashCode() {
        return m2517hashCodeimpl(this.a);
    }

    @Override // java.util.Collection
    public boolean isEmpty() {
        return m2518isEmptyimpl(this.a);
    }

    @Override // java.util.Collection, java.lang.Iterable
    @dza
    public Iterator<iyg> iterator() {
        return m2519iteratorimpl(this.a);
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
        return m2521toStringimpl(this.a);
    }

    /* JADX INFO: renamed from: unbox-impl, reason: not valid java name */
    public final /* synthetic */ long[] m2524unboximpl() {
        return this.a;
    }

    @dza
    /* JADX INFO: renamed from: constructor-impl, reason: not valid java name */
    public static long[] m2509constructorimpl(int i) {
        return m2510constructorimpl(new long[i]);
    }

    /* JADX INFO: renamed from: contains-VKZWuLQ, reason: not valid java name */
    public static boolean m2511containsVKZWuLQ(long[] jArr, long j) {
        return a80.contains(jArr, j);
    }

    @Override // java.util.Collection
    public <T> T[] toArray(T[] tArr) {
        t08.checkNotNullParameter(tArr, "array");
        return (T[]) n82.toArray(this, tArr);
    }
}
