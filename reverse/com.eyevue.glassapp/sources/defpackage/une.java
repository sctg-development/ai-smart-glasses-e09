package defpackage;

import java.util.Collections;
import java.util.Comparator;
import java.util.Set;
import java.util.TreeSet;

/* JADX INFO: loaded from: classes7.dex */
public class une {
    @dza
    @nxe(version = "1.3")
    @o1d
    public static <E> Set<E> build(@dza Set<E> set) {
        t08.checkNotNullParameter(set, "builder");
        return ((gne) set).build();
    }

    @bq7
    @nxe(version = "1.3")
    @o1d
    private static final <E> Set<E> buildSetInternal(gm6<? super Set<E>, u1h> gm6Var) {
        t08.checkNotNullParameter(gm6Var, "builderAction");
        Set setCreateSetBuilder = createSetBuilder();
        gm6Var.invoke(setCreateSetBuilder);
        return build(setCreateSetBuilder);
    }

    @dza
    @nxe(version = "1.3")
    @o1d
    public static <E> Set<E> createSetBuilder() {
        return new gne();
    }

    @dza
    public static <T> Set<T> setOf(T t) {
        Set<T> setSingleton = Collections.singleton(t);
        t08.checkNotNullExpressionValue(setSingleton, "singleton(...)");
        return setSingleton;
    }

    @dza
    public static <T> TreeSet<T> sortedSetOf(@dza T... tArr) {
        t08.checkNotNullParameter(tArr, "elements");
        return (TreeSet) a80.toCollection(tArr, new TreeSet());
    }

    @bq7
    @nxe(version = "1.3")
    @o1d
    private static final <E> Set<E> buildSetInternal(int i, gm6<? super Set<E>, u1h> gm6Var) {
        t08.checkNotNullParameter(gm6Var, "builderAction");
        Set setCreateSetBuilder = createSetBuilder(i);
        gm6Var.invoke(setCreateSetBuilder);
        return build(setCreateSetBuilder);
    }

    @dza
    @nxe(version = "1.3")
    @o1d
    public static <E> Set<E> createSetBuilder(int i) {
        return new gne(i);
    }

    @dza
    public static final <T> TreeSet<T> sortedSetOf(@dza Comparator<? super T> comparator, @dza T... tArr) {
        t08.checkNotNullParameter(comparator, "comparator");
        t08.checkNotNullParameter(tArr, "elements");
        return (TreeSet) a80.toCollection(tArr, new TreeSet(comparator));
    }
}
