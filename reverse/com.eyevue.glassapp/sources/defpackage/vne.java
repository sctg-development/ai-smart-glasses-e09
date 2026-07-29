package defpackage;

import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.Set;

/* JADX INFO: loaded from: classes7.dex */
public class vne extends une {
    @bq7
    @noh(markerClass = {l65.class})
    @nxe(version = "1.6")
    private static final <E> Set<E> buildSet(@lf1 gm6<? super Set<E>, u1h> gm6Var) {
        t08.checkNotNullParameter(gm6Var, "builderAction");
        Set setCreateSetBuilder = une.createSetBuilder();
        gm6Var.invoke(setCreateSetBuilder);
        return une.build(setCreateSetBuilder);
    }

    @dza
    public static <T> Set<T> emptySet() {
        return ms4.a;
    }

    @bq7
    @nxe(version = "1.1")
    private static final <T> HashSet<T> hashSetOf() {
        return new HashSet<>();
    }

    @bq7
    @nxe(version = "1.1")
    private static final <T> LinkedHashSet<T> linkedSetOf() {
        return new LinkedHashSet<>();
    }

    @bq7
    @nxe(version = "1.1")
    private static final <T> Set<T> mutableSetOf() {
        return new LinkedHashSet();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @dza
    public static final <T> Set<T> optimizeReadOnlySet(@dza Set<? extends T> set) {
        t08.checkNotNullParameter(set, "<this>");
        int size = set.size();
        if (size != 0) {
            return size != 1 ? set : une.setOf(set.iterator().next());
        }
        return emptySet();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @bq7
    private static final <T> Set<T> orEmpty(Set<? extends T> set) {
        return set == 0 ? emptySet() : set;
    }

    @dza
    public static <T> Set<T> setOf(@dza T... tArr) {
        t08.checkNotNullParameter(tArr, "elements");
        return a80.toSet(tArr);
    }

    @dza
    @nxe(version = "1.4")
    public static final <T> Set<T> setOfNotNull(@k1b T t) {
        return t != null ? une.setOf(t) : emptySet();
    }

    @bq7
    @noh(markerClass = {l65.class})
    @nxe(version = "1.6")
    private static final <E> Set<E> buildSet(int i, @lf1 gm6<? super Set<E>, u1h> gm6Var) {
        t08.checkNotNullParameter(gm6Var, "builderAction");
        Set setCreateSetBuilder = une.createSetBuilder(i);
        gm6Var.invoke(setCreateSetBuilder);
        return une.build(setCreateSetBuilder);
    }

    @dza
    public static final <T> HashSet<T> hashSetOf(@dza T... tArr) {
        t08.checkNotNullParameter(tArr, "elements");
        return (HashSet) a80.toCollection(tArr, new HashSet(og9.mapCapacity(tArr.length)));
    }

    @dza
    public static final <T> LinkedHashSet<T> linkedSetOf(@dza T... tArr) {
        t08.checkNotNullParameter(tArr, "elements");
        return (LinkedHashSet) a80.toCollection(tArr, new LinkedHashSet(og9.mapCapacity(tArr.length)));
    }

    @dza
    public static <T> Set<T> mutableSetOf(@dza T... tArr) {
        t08.checkNotNullParameter(tArr, "elements");
        return (Set) a80.toCollection(tArr, new LinkedHashSet(og9.mapCapacity(tArr.length)));
    }

    @bq7
    private static final <T> Set<T> setOf() {
        return emptySet();
    }

    @dza
    @nxe(version = "1.4")
    public static final <T> Set<T> setOfNotNull(@dza T... tArr) {
        t08.checkNotNullParameter(tArr, "elements");
        return (Set) a80.filterNotNullTo(tArr, new LinkedHashSet());
    }
}
