package defpackage;

import java.util.Comparator;

/* JADX INFO: loaded from: classes7.dex */
public class yd2 extends xd2 {
    @nxe(version = "1.1")
    public static final <T> T maxOf(T t, T t2, T t3, @dza Comparator<? super T> comparator) {
        t08.checkNotNullParameter(comparator, "comparator");
        return (T) maxOf(t, maxOf(t2, t3, comparator), comparator);
    }

    @nxe(version = "1.1")
    public static final <T> T minOf(T t, T t2, T t3, @dza Comparator<? super T> comparator) {
        t08.checkNotNullParameter(comparator, "comparator");
        return (T) minOf(t, minOf(t2, t3, comparator), comparator);
    }

    @nxe(version = "1.1")
    public static final <T> T maxOf(T t, T t2, @dza Comparator<? super T> comparator) {
        t08.checkNotNullParameter(comparator, "comparator");
        return comparator.compare(t, t2) >= 0 ? t : t2;
    }

    @nxe(version = "1.1")
    public static final <T> T minOf(T t, T t2, @dza Comparator<? super T> comparator) {
        t08.checkNotNullParameter(comparator, "comparator");
        return comparator.compare(t, t2) <= 0 ? t : t2;
    }

    @nxe(version = "1.4")
    public static final <T> T maxOf(T t, @dza T[] tArr, @dza Comparator<? super T> comparator) {
        t08.checkNotNullParameter(tArr, "other");
        t08.checkNotNullParameter(comparator, "comparator");
        for (T t2 : tArr) {
            if (comparator.compare(t, t2) < 0) {
                t = t2;
            }
        }
        return t;
    }

    @nxe(version = "1.4")
    public static final <T> T minOf(T t, @dza T[] tArr, @dza Comparator<? super T> comparator) {
        t08.checkNotNullParameter(tArr, "other");
        t08.checkNotNullParameter(comparator, "comparator");
        for (T t2 : tArr) {
            if (comparator.compare(t, t2) > 0) {
                t = t2;
            }
        }
        return t;
    }
}
