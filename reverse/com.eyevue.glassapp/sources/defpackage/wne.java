package defpackage;

import java.util.Collection;
import java.util.LinkedHashSet;
import java.util.Set;

/* JADX INFO: loaded from: classes7.dex */
@p9f({"SMAP\n_Sets.kt\nKotlin\n*S Kotlin\n*F\n+ 1 _Sets.kt\nkotlin/collections/SetsKt___SetsKt\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,140:1\n865#2,2:141\n855#2,2:143\n1#3:145\n*S KotlinDebug\n*F\n+ 1 _Sets.kt\nkotlin/collections/SetsKt___SetsKt\n*L\n29#1:141,2\n53#1:143,2\n*E\n"})
public class wne extends vne {
    @dza
    public static final <T> Set<T> minus(@dza Set<? extends T> set, T t) {
        t08.checkNotNullParameter(set, "<this>");
        LinkedHashSet linkedHashSet = new LinkedHashSet(og9.mapCapacity(set.size()));
        boolean z = false;
        for (T t2 : set) {
            boolean z2 = true;
            if (!z && t08.areEqual(t2, t)) {
                z = true;
                z2 = false;
            }
            if (z2) {
                linkedHashSet.add(t2);
            }
        }
        return linkedHashSet;
    }

    @bq7
    private static final <T> Set<T> minusElement(Set<? extends T> set, T t) {
        t08.checkNotNullParameter(set, "<this>");
        return minus(set, t);
    }

    @dza
    public static final <T> Set<T> plus(@dza Set<? extends T> set, T t) {
        t08.checkNotNullParameter(set, "<this>");
        LinkedHashSet linkedHashSet = new LinkedHashSet(og9.mapCapacity(set.size() + 1));
        linkedHashSet.addAll(set);
        linkedHashSet.add(t);
        return linkedHashSet;
    }

    @bq7
    private static final <T> Set<T> plusElement(Set<? extends T> set, T t) {
        t08.checkNotNullParameter(set, "<this>");
        return plus(set, t);
    }

    @dza
    public static final <T> Set<T> plus(@dza Set<? extends T> set, @dza T[] tArr) {
        t08.checkNotNullParameter(set, "<this>");
        t08.checkNotNullParameter(tArr, "elements");
        LinkedHashSet linkedHashSet = new LinkedHashSet(og9.mapCapacity(set.size() + tArr.length));
        linkedHashSet.addAll(set);
        y82.addAll(linkedHashSet, tArr);
        return linkedHashSet;
    }

    @dza
    public static final <T> Set<T> minus(@dza Set<? extends T> set, @dza T[] tArr) {
        t08.checkNotNullParameter(set, "<this>");
        t08.checkNotNullParameter(tArr, "elements");
        LinkedHashSet linkedHashSet = new LinkedHashSet(set);
        y82.removeAll(linkedHashSet, tArr);
        return linkedHashSet;
    }

    @dza
    public static <T> Set<T> plus(@dza Set<? extends T> set, @dza Iterable<? extends T> iterable) {
        int size;
        t08.checkNotNullParameter(set, "<this>");
        t08.checkNotNullParameter(iterable, "elements");
        Integer numCollectionSizeOrNull = u82.collectionSizeOrNull(iterable);
        if (numCollectionSizeOrNull != null) {
            size = set.size() + numCollectionSizeOrNull.intValue();
        } else {
            size = set.size() * 2;
        }
        LinkedHashSet linkedHashSet = new LinkedHashSet(og9.mapCapacity(size));
        linkedHashSet.addAll(set);
        y82.addAll(linkedHashSet, iterable);
        return linkedHashSet;
    }

    @dza
    public static final <T> Set<T> minus(@dza Set<? extends T> set, @dza Iterable<? extends T> iterable) {
        t08.checkNotNullParameter(set, "<this>");
        t08.checkNotNullParameter(iterable, "elements");
        Collection<?> collectionConvertToListIfNotCollection = y82.convertToListIfNotCollection(iterable);
        if (collectionConvertToListIfNotCollection.isEmpty()) {
            return d92.toSet(set);
        }
        if (collectionConvertToListIfNotCollection instanceof Set) {
            LinkedHashSet linkedHashSet = new LinkedHashSet();
            for (T t : set) {
                if (!((Set) collectionConvertToListIfNotCollection).contains(t)) {
                    linkedHashSet.add(t);
                }
            }
            return linkedHashSet;
        }
        LinkedHashSet linkedHashSet2 = new LinkedHashSet(set);
        linkedHashSet2.removeAll(collectionConvertToListIfNotCollection);
        return linkedHashSet2;
    }

    @dza
    public static final <T> Set<T> plus(@dza Set<? extends T> set, @dza yfe<? extends T> yfeVar) {
        t08.checkNotNullParameter(set, "<this>");
        t08.checkNotNullParameter(yfeVar, "elements");
        LinkedHashSet linkedHashSet = new LinkedHashSet(og9.mapCapacity(set.size() * 2));
        linkedHashSet.addAll(set);
        y82.addAll(linkedHashSet, yfeVar);
        return linkedHashSet;
    }

    @dza
    public static final <T> Set<T> minus(@dza Set<? extends T> set, @dza yfe<? extends T> yfeVar) {
        t08.checkNotNullParameter(set, "<this>");
        t08.checkNotNullParameter(yfeVar, "elements");
        LinkedHashSet linkedHashSet = new LinkedHashSet(set);
        y82.removeAll(linkedHashSet, yfeVar);
        return linkedHashSet;
    }
}
