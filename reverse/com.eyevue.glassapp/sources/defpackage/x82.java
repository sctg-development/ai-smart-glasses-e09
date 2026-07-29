package defpackage;

import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.Random;

/* JADX INFO: loaded from: classes7.dex */
public class x82 extends w82 {
    @bq7
    @nxe(version = "1.2")
    private static final <T> void fill(List<T> list, T t) {
        t08.checkNotNullParameter(list, "<this>");
        Collections.fill(list, t);
    }

    @bq7
    @nxe(version = "1.2")
    private static final <T> void shuffle(List<T> list) {
        t08.checkNotNullParameter(list, "<this>");
        Collections.shuffle(list);
    }

    @qz3(level = uz3.ERROR, message = "Use sortWith(comparator) instead.", replaceWith = @bkd(expression = "this.sortWith(comparator)", imports = {}))
    @bq7
    private static final <T> void sort(List<T> list, Comparator<? super T> comparator) {
        t08.checkNotNullParameter(list, "<this>");
        t08.checkNotNullParameter(comparator, "comparator");
        throw new bza(null, 1, null);
    }

    public static <T> void sortWith(@dza List<T> list, @dza Comparator<? super T> comparator) {
        t08.checkNotNullParameter(list, "<this>");
        t08.checkNotNullParameter(comparator, "comparator");
        if (list.size() > 1) {
            Collections.sort(list, comparator);
        }
    }

    @bq7
    @nxe(version = "1.2")
    private static final <T> void shuffle(List<T> list, Random random) {
        t08.checkNotNullParameter(list, "<this>");
        t08.checkNotNullParameter(random, "random");
        Collections.shuffle(list, random);
    }

    @qz3(level = uz3.ERROR, message = "Use sortWith(Comparator(comparison)) instead.", replaceWith = @bkd(expression = "this.sortWith(Comparator(comparison))", imports = {}))
    @bq7
    private static final <T> void sort(List<T> list, wm6<? super T, ? super T, Integer> wm6Var) {
        t08.checkNotNullParameter(list, "<this>");
        t08.checkNotNullParameter(wm6Var, "comparison");
        throw new bza(null, 1, null);
    }

    public static <T extends Comparable<? super T>> void sort(@dza List<T> list) {
        t08.checkNotNullParameter(list, "<this>");
        if (list.size() > 1) {
            Collections.sort(list);
        }
    }
}
