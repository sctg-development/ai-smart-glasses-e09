package defpackage;

import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes7.dex */
@db8
@p9f({"SMAP\nUByteArray.kt\nKotlin\n*S Kotlin\n*F\n+ 1 UByteArray.kt\nkotlin/UByteArray\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,82:1\n1734#2,3:83\n*S KotlinDebug\n*F\n+ 1 UByteArray.kt\nkotlin/UByteArray\n*L\n58#1:83,3\n*E\n"})
@s65
@nxe(version = "1.3")
public final class bxg implements Collection<axg>, cc8 {

    @dza
    public final byte[] a;

    public static final class a implements Iterator<axg>, cc8 {

        @dza
        public final byte[] a;
        public int b;

        public a(@dza byte[] bArr) {
            t08.checkNotNullParameter(bArr, "array");
            this.a = bArr;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.b < this.a.length;
        }

        @Override // java.util.Iterator
        public /* bridge */ /* synthetic */ axg next() {
            return axg.m796boximpl(m969nextw2LRezQ());
        }

        /* JADX INFO: renamed from: next-w2LRezQ, reason: not valid java name */
        public byte m969nextw2LRezQ() {
            int i = this.b;
            byte[] bArr = this.a;
            if (i >= bArr.length) {
                throw new NoSuchElementException(String.valueOf(this.b));
            }
            this.b = i + 1;
            return axg.m802constructorimpl(bArr[i]);
        }

        @Override // java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    @o1d
    private /* synthetic */ bxg(byte[] bArr) {
        this.a = bArr;
    }

    /* JADX INFO: renamed from: box-impl, reason: not valid java name */
    public static final /* synthetic */ bxg m952boximpl(byte[] bArr) {
        return new bxg(bArr);
    }

    @dza
    @o1d
    /* JADX INFO: renamed from: constructor-impl, reason: not valid java name */
    public static byte[] m954constructorimpl(@dza byte[] bArr) {
        t08.checkNotNullParameter(bArr, "storage");
        return bArr;
    }

    /* JADX INFO: renamed from: containsAll-impl, reason: not valid java name */
    public static boolean m956containsAllimpl(byte[] bArr, @dza Collection<axg> collection) {
        t08.checkNotNullParameter(collection, "elements");
        Collection<axg> collection2 = collection;
        if (collection2.isEmpty()) {
            return true;
        }
        for (Object obj : collection2) {
            if (!(obj instanceof axg) || !a80.contains(bArr, ((axg) obj).m852unboximpl())) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: equals-impl, reason: not valid java name */
    public static boolean m957equalsimpl(byte[] bArr, Object obj) {
        return (obj instanceof bxg) && t08.areEqual(bArr, ((bxg) obj).m968unboximpl());
    }

    /* JADX INFO: renamed from: equals-impl0, reason: not valid java name */
    public static final boolean m958equalsimpl0(byte[] bArr, byte[] bArr2) {
        return t08.areEqual(bArr, bArr2);
    }

    /* JADX INFO: renamed from: get-w2LRezQ, reason: not valid java name */
    public static final byte m959getw2LRezQ(byte[] bArr, int i) {
        return axg.m802constructorimpl(bArr[i]);
    }

    /* JADX INFO: renamed from: getSize-impl, reason: not valid java name */
    public static int m960getSizeimpl(byte[] bArr) {
        return bArr.length;
    }

    @o1d
    public static /* synthetic */ void getStorage$annotations() {
    }

    /* JADX INFO: renamed from: hashCode-impl, reason: not valid java name */
    public static int m961hashCodeimpl(byte[] bArr) {
        return Arrays.hashCode(bArr);
    }

    /* JADX INFO: renamed from: isEmpty-impl, reason: not valid java name */
    public static boolean m962isEmptyimpl(byte[] bArr) {
        return bArr.length == 0;
    }

    @dza
    /* JADX INFO: renamed from: iterator-impl, reason: not valid java name */
    public static Iterator<axg> m963iteratorimpl(byte[] bArr) {
        return new a(bArr);
    }

    /* JADX INFO: renamed from: set-VurrAj0, reason: not valid java name */
    public static final void m964setVurrAj0(byte[] bArr, int i, byte b) {
        bArr[i] = b;
    }

    /* JADX INFO: renamed from: toString-impl, reason: not valid java name */
    public static String m965toStringimpl(byte[] bArr) {
        return "UByteArray(storage=" + Arrays.toString(bArr) + ')';
    }

    @Override // java.util.Collection
    public /* bridge */ /* synthetic */ boolean add(axg axgVar) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    /* JADX INFO: renamed from: add-7apg3OU, reason: not valid java name */
    public boolean m966add7apg3OU(byte b) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Collection
    public boolean addAll(Collection<? extends axg> collection) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Collection
    public void clear() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Collection
    public final /* bridge */ boolean contains(Object obj) {
        if (obj instanceof axg) {
            return m967contains7apg3OU(((axg) obj).m852unboximpl());
        }
        return false;
    }

    /* JADX INFO: renamed from: contains-7apg3OU, reason: not valid java name */
    public boolean m967contains7apg3OU(byte b) {
        return m955contains7apg3OU(this.a, b);
    }

    @Override // java.util.Collection
    public boolean containsAll(@dza Collection<? extends Object> collection) {
        t08.checkNotNullParameter(collection, "elements");
        return m956containsAllimpl(this.a, collection);
    }

    @Override // java.util.Collection
    public boolean equals(Object obj) {
        return m957equalsimpl(this.a, obj);
    }

    @Override // java.util.Collection
    /* JADX INFO: renamed from: getSize, reason: merged with bridge method [inline-methods] */
    public int size() {
        return m960getSizeimpl(this.a);
    }

    @Override // java.util.Collection
    public int hashCode() {
        return m961hashCodeimpl(this.a);
    }

    @Override // java.util.Collection
    public boolean isEmpty() {
        return m962isEmptyimpl(this.a);
    }

    @Override // java.util.Collection, java.lang.Iterable
    @dza
    public Iterator<axg> iterator() {
        return m963iteratorimpl(this.a);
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
        return m965toStringimpl(this.a);
    }

    /* JADX INFO: renamed from: unbox-impl, reason: not valid java name */
    public final /* synthetic */ byte[] m968unboximpl() {
        return this.a;
    }

    @dza
    /* JADX INFO: renamed from: constructor-impl, reason: not valid java name */
    public static byte[] m953constructorimpl(int i) {
        return m954constructorimpl(new byte[i]);
    }

    /* JADX INFO: renamed from: contains-7apg3OU, reason: not valid java name */
    public static boolean m955contains7apg3OU(byte[] bArr, byte b) {
        return a80.contains(bArr, b);
    }

    @Override // java.util.Collection
    public <T> T[] toArray(T[] tArr) {
        t08.checkNotNullParameter(tArr, "array");
        return (T[]) n82.toArray(this, tArr);
    }
}
