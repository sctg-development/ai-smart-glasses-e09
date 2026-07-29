package defpackage;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes7.dex */
@p9f({"SMAP\nCollections.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Collections.kt\nkotlin/collections/CollectionsKt__CollectionsKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,526:1\n1#2:527\n*E\n"})
public class t82 extends s82 {

    /* JADX INFO: Add missing generic type declarations: [T] */
    public static final class a<T> implements gm6<T, Integer> {
        public final /* synthetic */ gm6<T, K> a;

        /* JADX INFO: Incorrect field signature: TK; */
        public final /* synthetic */ Comparable b;

        /* JADX WARN: Incorrect types in method signature: (Lgm6<-TT;+TK;>;TK;)V */
        public a(gm6 gm6Var, Comparable comparable) {
            this.a = gm6Var;
            this.b = comparable;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // defpackage.gm6
        public final Integer invoke(T t) {
            return Integer.valueOf(wd2.compareValues((Comparable) this.a.invoke(t), this.b));
        }
    }

    @bq7
    @nxe(version = "1.1")
    private static final <T> List<T> List(int i, gm6<? super Integer, ? extends T> gm6Var) {
        t08.checkNotNullParameter(gm6Var, "init");
        ArrayList arrayList = new ArrayList(i);
        for (int i2 = 0; i2 < i; i2++) {
            arrayList.add(gm6Var.invoke(Integer.valueOf(i2)));
        }
        return arrayList;
    }

    @bq7
    @nxe(version = "1.1")
    private static final <T> List<T> MutableList(int i, gm6<? super Integer, ? extends T> gm6Var) {
        t08.checkNotNullParameter(gm6Var, "init");
        ArrayList arrayList = new ArrayList(i);
        for (int i2 = 0; i2 < i; i2++) {
            arrayList.add(gm6Var.invoke(Integer.valueOf(i2)));
        }
        return arrayList;
    }

    @bq7
    @nxe(version = "1.1")
    private static final <T> ArrayList<T> arrayListOf() {
        return new ArrayList<>();
    }

    @dza
    public static final <T> Collection<T> asCollection(@dza T[] tArr) {
        t08.checkNotNullParameter(tArr, "<this>");
        return new h50(tArr, false);
    }

    public static final <T extends Comparable<? super T>> int binarySearch(@dza List<? extends T> list, @k1b T t, int i, int i2) {
        t08.checkNotNullParameter(list, "<this>");
        rangeCheck$CollectionsKt__CollectionsKt(list.size(), i, i2);
        int i3 = i2 - 1;
        while (i <= i3) {
            int i4 = (i + i3) >>> 1;
            int iCompareValues = wd2.compareValues(list.get(i4), t);
            if (iCompareValues < 0) {
                i = i4 + 1;
            } else {
                if (iCompareValues <= 0) {
                    return i4;
                }
                i3 = i4 - 1;
            }
        }
        return -(i + 1);
    }

    public static /* synthetic */ int binarySearch$default(List list, Comparable comparable, int i, int i2, int i3, Object obj) {
        if ((i3 & 2) != 0) {
            i = 0;
        }
        if ((i3 & 4) != 0) {
            i2 = list.size();
        }
        return binarySearch((List<? extends Comparable>) list, comparable, i, i2);
    }

    public static final <T, K extends Comparable<? super K>> int binarySearchBy(@dza List<? extends T> list, @k1b K k, int i, int i2, @dza gm6<? super T, ? extends K> gm6Var) {
        t08.checkNotNullParameter(list, "<this>");
        t08.checkNotNullParameter(gm6Var, "selector");
        return binarySearch(list, i, i2, new a(gm6Var, k));
    }

    public static /* synthetic */ int binarySearchBy$default(List list, Comparable comparable, int i, int i2, gm6 gm6Var, int i3, Object obj) {
        if ((i3 & 2) != 0) {
            i = 0;
        }
        if ((i3 & 4) != 0) {
            i2 = list.size();
        }
        t08.checkNotNullParameter(list, "<this>");
        t08.checkNotNullParameter(gm6Var, "selector");
        return binarySearch(list, i, i2, new a(gm6Var, comparable));
    }

    @bq7
    @noh(markerClass = {l65.class})
    @nxe(version = "1.6")
    private static final <E> List<E> buildList(@lf1 gm6<? super List<E>, u1h> gm6Var) {
        t08.checkNotNullParameter(gm6Var, "builderAction");
        List listCreateListBuilder = s82.createListBuilder();
        gm6Var.invoke(listCreateListBuilder);
        return s82.build(listCreateListBuilder);
    }

    @dza
    public static final Object[] collectionToArrayCommonImpl(@dza Collection<?> collection) {
        t08.checkNotNullParameter(collection, "collection");
        int i = 0;
        if (collection.isEmpty()) {
            return new Object[0];
        }
        Object[] objArr = new Object[collection.size()];
        Iterator<?> it = collection.iterator();
        while (it.hasNext()) {
            objArr[i] = it.next();
            i++;
        }
        return objArr;
    }

    @bq7
    private static final <T> boolean containsAll(Collection<? extends T> collection, Collection<? extends T> collection2) {
        t08.checkNotNullParameter(collection, "<this>");
        t08.checkNotNullParameter(collection2, "elements");
        return collection.containsAll(collection2);
    }

    @dza
    public static <T> List<T> emptyList() {
        return as4.a;
    }

    @dza
    public static lu7 getIndices(@dza Collection<?> collection) {
        t08.checkNotNullParameter(collection, "<this>");
        return new lu7(0, collection.size() - 1);
    }

    public static <T> int getLastIndex(@dza List<? extends T> list) {
        t08.checkNotNullParameter(list, "<this>");
        return list.size() - 1;
    }

    /* JADX WARN: Incorrect types in method signature: <C::Ljava/util/Collection<*>;:TR;R:Ljava/lang/Object;>(TC;Ldm6<+TR;>;)TR; */
    @bq7
    @nxe(version = "1.3")
    private static final Object ifEmpty(Collection collection, dm6 dm6Var) {
        t08.checkNotNullParameter(dm6Var, "defaultValue");
        return collection.isEmpty() ? dm6Var.invoke() : collection;
    }

    @bq7
    private static final <T> boolean isNotEmpty(Collection<? extends T> collection) {
        t08.checkNotNullParameter(collection, "<this>");
        return !collection.isEmpty();
    }

    @bq7
    @nxe(version = "1.3")
    private static final <T> boolean isNullOrEmpty(Collection<? extends T> collection) {
        return collection == null || collection.isEmpty();
    }

    @dza
    public static <T> List<T> listOf(@dza T... tArr) {
        t08.checkNotNullParameter(tArr, "elements");
        return tArr.length > 0 ? q70.asList(tArr) : emptyList();
    }

    @dza
    public static final <T> List<T> listOfNotNull(@k1b T t) {
        return t != null ? s82.listOf(t) : emptyList();
    }

    @bq7
    @nxe(version = "1.1")
    private static final <T> List<T> mutableListOf() {
        return new ArrayList();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @dza
    public static final <T> List<T> optimizeReadOnlyList(@dza List<? extends T> list) {
        t08.checkNotNullParameter(list, "<this>");
        int size = list.size();
        if (size != 0) {
            return size != 1 ? list : s82.listOf(list.get(0));
        }
        return emptyList();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @bq7
    private static final <T> Collection<T> orEmpty(Collection<? extends T> collection) {
        return collection == 0 ? emptyList() : collection;
    }

    private static final void rangeCheck$CollectionsKt__CollectionsKt(int i, int i2, int i3) {
        if (i2 > i3) {
            throw new IllegalArgumentException("fromIndex (" + i2 + ") is greater than toIndex (" + i3 + ").");
        }
        if (i2 < 0) {
            throw new IndexOutOfBoundsException("fromIndex (" + i2 + ") is less than zero.");
        }
        if (i3 <= i) {
            return;
        }
        throw new IndexOutOfBoundsException("toIndex (" + i3 + ") is greater than size (" + i + ").");
    }

    @dza
    @nxe(version = "1.3")
    public static final <T> List<T> shuffled(@dza Iterable<? extends T> iterable, @dza j6d j6dVar) {
        t08.checkNotNullParameter(iterable, "<this>");
        t08.checkNotNullParameter(j6dVar, "random");
        List<T> mutableList = d92.toMutableList(iterable);
        d92.shuffle(mutableList, j6dVar);
        return mutableList;
    }

    @nxe(version = "1.3")
    @o1d
    public static void throwCountOverflow() {
        throw new ArithmeticException("Count overflow has happened.");
    }

    @nxe(version = "1.3")
    @o1d
    public static void throwIndexOverflow() {
        throw new ArithmeticException("Index overflow has happened.");
    }

    @dza
    public static <T> ArrayList<T> arrayListOf(@dza T... tArr) {
        t08.checkNotNullParameter(tArr, "elements");
        return tArr.length == 0 ? new ArrayList<>() : new ArrayList<>(new h50(tArr, true));
    }

    public static /* synthetic */ int binarySearch$default(List list, Object obj, Comparator comparator, int i, int i2, int i3, Object obj2) {
        if ((i3 & 4) != 0) {
            i = 0;
        }
        if ((i3 & 8) != 0) {
            i2 = list.size();
        }
        return binarySearch(list, obj, comparator, i, i2);
    }

    @bq7
    @noh(markerClass = {l65.class})
    @nxe(version = "1.6")
    private static final <E> List<E> buildList(int i, @lf1 gm6<? super List<E>, u1h> gm6Var) {
        t08.checkNotNullParameter(gm6Var, "builderAction");
        List listCreateListBuilder = s82.createListBuilder(i);
        gm6Var.invoke(listCreateListBuilder);
        return s82.build(listCreateListBuilder);
    }

    @bq7
    private static final <T> List<T> listOf() {
        return emptyList();
    }

    @dza
    public static <T> List<T> listOfNotNull(@dza T... tArr) {
        t08.checkNotNullParameter(tArr, "elements");
        return a80.filterNotNull(tArr);
    }

    @dza
    public static <T> List<T> mutableListOf(@dza T... tArr) {
        t08.checkNotNullParameter(tArr, "elements");
        return tArr.length == 0 ? new ArrayList() : new ArrayList(new h50(tArr, true));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @bq7
    private static final <T> List<T> orEmpty(List<? extends T> list) {
        return list == 0 ? emptyList() : list;
    }

    public static /* synthetic */ int binarySearch$default(List list, int i, int i2, gm6 gm6Var, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            i = 0;
        }
        if ((i3 & 2) != 0) {
            i2 = list.size();
        }
        return binarySearch(list, i, i2, gm6Var);
    }

    public static final <T> int binarySearch(@dza List<? extends T> list, T t, @dza Comparator<? super T> comparator, int i, int i2) {
        t08.checkNotNullParameter(list, "<this>");
        t08.checkNotNullParameter(comparator, "comparator");
        rangeCheck$CollectionsKt__CollectionsKt(list.size(), i, i2);
        int i3 = i2 - 1;
        while (i <= i3) {
            int i4 = (i + i3) >>> 1;
            int iCompare = comparator.compare(list.get(i4), t);
            if (iCompare < 0) {
                i = i4 + 1;
            } else {
                if (iCompare <= 0) {
                    return i4;
                }
                i3 = i4 - 1;
            }
        }
        return -(i + 1);
    }

    @dza
    public static final <T> T[] collectionToArrayCommonImpl(@dza Collection<?> collection, @dza T[] tArr) {
        Object[] objArr;
        t08.checkNotNullParameter(collection, "collection");
        t08.checkNotNullParameter(tArr, "array");
        int i = 0;
        if (collection.isEmpty()) {
            return (T[]) s82.terminateCollectionToArray(0, tArr);
        }
        if (tArr.length < collection.size()) {
            objArr = tArr;
            objArr = (T[]) o70.arrayOfNulls(tArr, collection.size());
        }
        objArr = tArr;
        Iterator<?> it = collection.iterator();
        while (it.hasNext()) {
            objArr[i] = it.next();
            i++;
        }
        return (T[]) s82.terminateCollectionToArray(collection.size(), objArr);
    }

    public static <T> int binarySearch(@dza List<? extends T> list, int i, int i2, @dza gm6<? super T, Integer> gm6Var) {
        t08.checkNotNullParameter(list, "<this>");
        t08.checkNotNullParameter(gm6Var, "comparison");
        rangeCheck$CollectionsKt__CollectionsKt(list.size(), i, i2);
        int i3 = i2 - 1;
        while (i <= i3) {
            int i4 = (i + i3) >>> 1;
            int iIntValue = gm6Var.invoke(list.get(i4)).intValue();
            if (iIntValue < 0) {
                i = i4 + 1;
            } else {
                if (iIntValue <= 0) {
                    return i4;
                }
                i3 = i4 - 1;
            }
        }
        return -(i + 1);
    }
}
