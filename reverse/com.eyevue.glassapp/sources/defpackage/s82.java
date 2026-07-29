package defpackage;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.Enumeration;
import java.util.List;
import java.util.Random;

/* JADX INFO: loaded from: classes7.dex */
@p9f({"SMAP\nCollectionsJVM.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CollectionsJVM.kt\nkotlin/collections/CollectionsKt__CollectionsJVMKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,131:1\n1#2:132\n*E\n"})
public class s82 {
    @dza
    @nxe(version = "1.3")
    @o1d
    public static <E> List<E> build(@dza List<E> list) {
        t08.checkNotNullParameter(list, "builder");
        return ((kv8) list).build();
    }

    @bq7
    @nxe(version = "1.3")
    @o1d
    private static final <E> List<E> buildListInternal(gm6<? super List<E>, u1h> gm6Var) {
        t08.checkNotNullParameter(gm6Var, "builderAction");
        List listCreateListBuilder = createListBuilder();
        gm6Var.invoke(listCreateListBuilder);
        return build(listCreateListBuilder);
    }

    @bq7
    @nxe(version = "1.3")
    @o1d
    private static final int checkCountOverflow(int i) {
        if (i < 0) {
            if (!bgc.apiVersionIsAtLeast(1, 3, 0)) {
                throw new ArithmeticException("Count overflow has happened.");
            }
            t82.throwCountOverflow();
        }
        return i;
    }

    @bq7
    @nxe(version = "1.3")
    @o1d
    private static final int checkIndexOverflow(int i) {
        if (i < 0) {
            if (!bgc.apiVersionIsAtLeast(1, 3, 0)) {
                throw new ArithmeticException("Index overflow has happened.");
            }
            t82.throwIndexOverflow();
        }
        return i;
    }

    @bq7
    private static final Object[] collectionToArray(Collection<?> collection) {
        t08.checkNotNullParameter(collection, "collection");
        return n82.toArray(collection);
    }

    @dza
    public static final <T> Object[] copyToArrayOfAny(@dza T[] tArr, boolean z) {
        t08.checkNotNullParameter(tArr, "<this>");
        if (z && t08.areEqual(tArr.getClass(), Object[].class)) {
            return tArr;
        }
        Object[] objArrCopyOf = Arrays.copyOf(tArr, tArr.length, Object[].class);
        t08.checkNotNullExpressionValue(objArrCopyOf, "copyOf(...)");
        return objArrCopyOf;
    }

    @dza
    @nxe(version = "1.3")
    @o1d
    public static <E> List<E> createListBuilder() {
        return new kv8(0, 1, null);
    }

    @dza
    public static <T> List<T> listOf(T t) {
        List<T> listSingletonList = Collections.singletonList(t);
        t08.checkNotNullExpressionValue(listSingletonList, "singletonList(...)");
        return listSingletonList;
    }

    @dza
    @nxe(version = "1.2")
    public static <T> List<T> shuffled(@dza Iterable<? extends T> iterable) {
        t08.checkNotNullParameter(iterable, "<this>");
        List<T> mutableList = d92.toMutableList(iterable);
        Collections.shuffle(mutableList);
        return mutableList;
    }

    @dza
    public static <T> T[] terminateCollectionToArray(int i, @dza T[] tArr) {
        t08.checkNotNullParameter(tArr, "array");
        if (i < tArr.length) {
            tArr[i] = null;
        }
        return tArr;
    }

    @bq7
    private static final <T> List<T> toList(Enumeration<T> enumeration) {
        t08.checkNotNullParameter(enumeration, "<this>");
        ArrayList list = Collections.list(enumeration);
        t08.checkNotNullExpressionValue(list, "list(...)");
        return list;
    }

    @bq7
    @nxe(version = "1.3")
    @o1d
    private static final <E> List<E> buildListInternal(int i, gm6<? super List<E>, u1h> gm6Var) {
        t08.checkNotNullParameter(gm6Var, "builderAction");
        List listCreateListBuilder = createListBuilder(i);
        gm6Var.invoke(listCreateListBuilder);
        return build(listCreateListBuilder);
    }

    @bq7
    private static final <T> T[] collectionToArray(Collection<?> collection, T[] tArr) {
        t08.checkNotNullParameter(collection, "collection");
        t08.checkNotNullParameter(tArr, "array");
        return (T[]) n82.toArray(collection, tArr);
    }

    @dza
    @nxe(version = "1.3")
    @o1d
    public static <E> List<E> createListBuilder(int i) {
        return new kv8(i);
    }

    @dza
    @nxe(version = "1.2")
    public static final <T> List<T> shuffled(@dza Iterable<? extends T> iterable, @dza Random random) {
        t08.checkNotNullParameter(iterable, "<this>");
        t08.checkNotNullParameter(random, "random");
        List<T> mutableList = d92.toMutableList(iterable);
        Collections.shuffle(mutableList, random);
        return mutableList;
    }
}
