package defpackage;

import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.RandomAccess;

/* JADX INFO: loaded from: classes7.dex */
public class y82 extends x82 {
    public static <T> boolean addAll(@dza Collection<? super T> collection, @dza Iterable<? extends T> iterable) {
        t08.checkNotNullParameter(collection, "<this>");
        t08.checkNotNullParameter(iterable, "elements");
        if (iterable instanceof Collection) {
            return collection.addAll((Collection) iterable);
        }
        Iterator<? extends T> it = iterable.iterator();
        boolean z = false;
        while (it.hasNext()) {
            if (collection.add(it.next())) {
                z = true;
            }
        }
        return z;
    }

    @dza
    public static <T> Collection<T> convertToListIfNotCollection(@dza Iterable<? extends T> iterable) {
        t08.checkNotNullParameter(iterable, "<this>");
        if (!(iterable instanceof Collection)) {
            iterable = d92.toList(iterable);
        }
        return (Collection) iterable;
    }

    private static final <T> boolean filterInPlace$CollectionsKt__MutableCollectionsKt(Iterable<? extends T> iterable, gm6<? super T, Boolean> gm6Var, boolean z) {
        Iterator<? extends T> it = iterable.iterator();
        boolean z2 = false;
        while (it.hasNext()) {
            if (gm6Var.invoke(it.next()).booleanValue() == z) {
                it.remove();
                z2 = true;
            }
        }
        return z2;
    }

    @bq7
    private static final <T> void minusAssign(Collection<? super T> collection, T t) {
        t08.checkNotNullParameter(collection, "<this>");
        collection.remove(t);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @bq7
    private static final <T> void plusAssign(Collection<? super T> collection, T t) {
        t08.checkNotNullParameter(collection, "<this>");
        collection.add(t);
    }

    @bq7
    private static final <T> boolean remove(Collection<? extends T> collection, T t) {
        t08.checkNotNullParameter(collection, "<this>");
        return kug.asMutableCollection(collection).remove(t);
    }

    @bq7
    private static final <T> boolean removeAll(Collection<? extends T> collection, Collection<? extends T> collection2) {
        t08.checkNotNullParameter(collection, "<this>");
        t08.checkNotNullParameter(collection2, "elements");
        return kug.asMutableCollection(collection).removeAll(collection2);
    }

    @nxe(version = "1.4")
    public static <T> T removeFirst(@dza List<T> list) {
        t08.checkNotNullParameter(list, "<this>");
        if (list.isEmpty()) {
            throw new NoSuchElementException("List is empty.");
        }
        return list.remove(0);
    }

    @nxe(version = "1.4")
    @k1b
    public static final <T> T removeFirstOrNull(@dza List<T> list) {
        t08.checkNotNullParameter(list, "<this>");
        if (list.isEmpty()) {
            return null;
        }
        return list.remove(0);
    }

    @nxe(version = "1.4")
    public static <T> T removeLast(@dza List<T> list) {
        t08.checkNotNullParameter(list, "<this>");
        if (list.isEmpty()) {
            throw new NoSuchElementException("List is empty.");
        }
        return list.remove(t82.getLastIndex(list));
    }

    @nxe(version = "1.4")
    @k1b
    public static <T> T removeLastOrNull(@dza List<T> list) {
        t08.checkNotNullParameter(list, "<this>");
        if (list.isEmpty()) {
            return null;
        }
        return list.remove(t82.getLastIndex(list));
    }

    @bq7
    private static final <T> boolean retainAll(Collection<? extends T> collection, Collection<? extends T> collection2) {
        t08.checkNotNullParameter(collection, "<this>");
        t08.checkNotNullParameter(collection2, "elements");
        return kug.asMutableCollection(collection).retainAll(collection2);
    }

    private static final boolean retainNothing$CollectionsKt__MutableCollectionsKt(Collection<?> collection) {
        boolean z = !collection.isEmpty();
        collection.clear();
        return z;
    }

    @bq7
    private static final <T> void minusAssign(Collection<? super T> collection, Iterable<? extends T> iterable) {
        t08.checkNotNullParameter(collection, "<this>");
        t08.checkNotNullParameter(iterable, "elements");
        removeAll(collection, iterable);
    }

    @bq7
    private static final <T> void plusAssign(Collection<? super T> collection, Iterable<? extends T> iterable) {
        t08.checkNotNullParameter(collection, "<this>");
        t08.checkNotNullParameter(iterable, "elements");
        addAll(collection, iterable);
    }

    @qz3(level = uz3.ERROR, message = "Use removeAt(index) instead.", replaceWith = @bkd(expression = "removeAt(index)", imports = {}))
    @bq7
    private static final <T> T remove(List<T> list, int i) {
        t08.checkNotNullParameter(list, "<this>");
        return list.remove(i);
    }

    public static <T> boolean removeAll(@dza Collection<? super T> collection, @dza Iterable<? extends T> iterable) {
        t08.checkNotNullParameter(collection, "<this>");
        t08.checkNotNullParameter(iterable, "elements");
        return collection.removeAll(convertToListIfNotCollection(iterable));
    }

    public static <T> boolean retainAll(@dza Collection<? super T> collection, @dza Iterable<? extends T> iterable) {
        t08.checkNotNullParameter(collection, "<this>");
        t08.checkNotNullParameter(iterable, "elements");
        return collection.retainAll(convertToListIfNotCollection(iterable));
    }

    @bq7
    private static final <T> void minusAssign(Collection<? super T> collection, T[] tArr) {
        t08.checkNotNullParameter(collection, "<this>");
        t08.checkNotNullParameter(tArr, "elements");
        removeAll(collection, tArr);
    }

    @bq7
    private static final <T> void plusAssign(Collection<? super T> collection, T[] tArr) {
        t08.checkNotNullParameter(collection, "<this>");
        t08.checkNotNullParameter(tArr, "elements");
        addAll(collection, tArr);
    }

    public static <T> boolean removeAll(@dza Collection<? super T> collection, @dza yfe<? extends T> yfeVar) {
        t08.checkNotNullParameter(collection, "<this>");
        t08.checkNotNullParameter(yfeVar, "elements");
        List list = xge.toList(yfeVar);
        return !list.isEmpty() && collection.removeAll(list);
    }

    public static final <T> boolean retainAll(@dza Collection<? super T> collection, @dza T[] tArr) {
        t08.checkNotNullParameter(collection, "<this>");
        t08.checkNotNullParameter(tArr, "elements");
        if (!(tArr.length == 0)) {
            return collection.retainAll(q70.asList(tArr));
        }
        return retainNothing$CollectionsKt__MutableCollectionsKt(collection);
    }

    public static <T> boolean addAll(@dza Collection<? super T> collection, @dza yfe<? extends T> yfeVar) {
        t08.checkNotNullParameter(collection, "<this>");
        t08.checkNotNullParameter(yfeVar, "elements");
        Iterator<? extends T> it = yfeVar.iterator();
        boolean z = false;
        while (it.hasNext()) {
            if (collection.add(it.next())) {
                z = true;
            }
        }
        return z;
    }

    @bq7
    private static final <T> void minusAssign(Collection<? super T> collection, yfe<? extends T> yfeVar) {
        t08.checkNotNullParameter(collection, "<this>");
        t08.checkNotNullParameter(yfeVar, "elements");
        removeAll(collection, yfeVar);
    }

    @bq7
    private static final <T> void plusAssign(Collection<? super T> collection, yfe<? extends T> yfeVar) {
        t08.checkNotNullParameter(collection, "<this>");
        t08.checkNotNullParameter(yfeVar, "elements");
        addAll(collection, yfeVar);
    }

    private static final <T> boolean filterInPlace$CollectionsKt__MutableCollectionsKt(List<T> list, gm6<? super T, Boolean> gm6Var, boolean z) {
        int i;
        if (!(list instanceof RandomAccess)) {
            t08.checkNotNull(list, "null cannot be cast to non-null type kotlin.collections.MutableIterable<T of kotlin.collections.CollectionsKt__MutableCollectionsKt.filterInPlace>");
            return filterInPlace$CollectionsKt__MutableCollectionsKt(kug.asMutableIterable(list), gm6Var, z);
        }
        int lastIndex = t82.getLastIndex(list);
        if (lastIndex >= 0) {
            int i2 = 0;
            i = 0;
            while (true) {
                T t = list.get(i2);
                if (gm6Var.invoke(t).booleanValue() != z) {
                    if (i != i2) {
                        list.set(i, t);
                    }
                    i++;
                }
                if (i2 == lastIndex) {
                    break;
                }
                i2++;
            }
        } else {
            i = 0;
        }
        if (i >= list.size()) {
            return false;
        }
        int lastIndex2 = t82.getLastIndex(list);
        if (i > lastIndex2) {
            return true;
        }
        while (true) {
            list.remove(lastIndex2);
            if (lastIndex2 == i) {
                return true;
            }
            lastIndex2--;
        }
    }

    public static <T> boolean removeAll(@dza Collection<? super T> collection, @dza T[] tArr) {
        t08.checkNotNullParameter(collection, "<this>");
        t08.checkNotNullParameter(tArr, "elements");
        return !(tArr.length == 0) && collection.removeAll(q70.asList(tArr));
    }

    public static <T> boolean addAll(@dza Collection<? super T> collection, @dza T[] tArr) {
        t08.checkNotNullParameter(collection, "<this>");
        t08.checkNotNullParameter(tArr, "elements");
        return collection.addAll(q70.asList(tArr));
    }

    public static <T> boolean removeAll(@dza Iterable<? extends T> iterable, @dza gm6<? super T, Boolean> gm6Var) {
        t08.checkNotNullParameter(iterable, "<this>");
        t08.checkNotNullParameter(gm6Var, "predicate");
        return filterInPlace$CollectionsKt__MutableCollectionsKt((Iterable) iterable, (gm6) gm6Var, true);
    }

    public static final <T> boolean retainAll(@dza Collection<? super T> collection, @dza yfe<? extends T> yfeVar) {
        t08.checkNotNullParameter(collection, "<this>");
        t08.checkNotNullParameter(yfeVar, "elements");
        List list = xge.toList(yfeVar);
        if (!list.isEmpty()) {
            return collection.retainAll(list);
        }
        return retainNothing$CollectionsKt__MutableCollectionsKt(collection);
    }

    public static <T> boolean removeAll(@dza List<T> list, @dza gm6<? super T, Boolean> gm6Var) {
        t08.checkNotNullParameter(list, "<this>");
        t08.checkNotNullParameter(gm6Var, "predicate");
        return filterInPlace$CollectionsKt__MutableCollectionsKt((List) list, (gm6) gm6Var, true);
    }

    public static <T> boolean retainAll(@dza Iterable<? extends T> iterable, @dza gm6<? super T, Boolean> gm6Var) {
        t08.checkNotNullParameter(iterable, "<this>");
        t08.checkNotNullParameter(gm6Var, "predicate");
        return filterInPlace$CollectionsKt__MutableCollectionsKt((Iterable) iterable, (gm6) gm6Var, false);
    }

    public static final <T> boolean retainAll(@dza List<T> list, @dza gm6<? super T, Boolean> gm6Var) {
        t08.checkNotNullParameter(list, "<this>");
        t08.checkNotNullParameter(gm6Var, "predicate");
        return filterInPlace$CollectionsKt__MutableCollectionsKt((List) list, (gm6) gm6Var, false);
    }
}
