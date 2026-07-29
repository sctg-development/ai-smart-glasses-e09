package defpackage;

import java.util.Comparator;
import java.util.SortedSet;

/* JADX INFO: loaded from: classes5.dex */
@d17
@np4
public final class x8f {
    private x8f() {
    }

    public static <E> Comparator<? super E> comparator(SortedSet<E> sortedSet) {
        Comparator<? super E> comparator = sortedSet.comparator();
        return comparator == null ? wqb.natural() : comparator;
    }

    public static boolean hasSameComparator(Comparator<?> comparator, Iterable<?> elements) {
        Comparator comparator2;
        bqc.checkNotNull(comparator);
        bqc.checkNotNull(elements);
        if (elements instanceof SortedSet) {
            comparator2 = comparator((SortedSet) elements);
        } else {
            if (!(elements instanceof w8f)) {
                return false;
            }
            comparator2 = ((w8f) elements).comparator();
        }
        return comparator.equals(comparator2);
    }
}
