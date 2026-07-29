package defpackage;

import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.function.BiConsumer;
import java.util.function.BinaryOperator;
import java.util.function.Function;
import java.util.function.Supplier;
import java.util.stream.Collector;

/* JADX INFO: loaded from: classes5.dex */
@d17
@np4
public final class id2 {
    private id2() {
    }

    @ye7
    public static <T> Collector<T, ?, List<T>> greatest(int k, Comparator<? super T> comparator) {
        return least(k, comparator.reversed());
    }

    public static <T> boolean isInOrder(Iterable<? extends T> iterable, Comparator<T> comparator) {
        bqc.checkNotNull(comparator);
        Iterator<? extends T> it = iterable.iterator();
        if (!it.hasNext()) {
            return true;
        }
        T next = it.next();
        while (it.hasNext()) {
            T next2 = it.next();
            if (comparator.compare(next, next2) > 0) {
                return false;
            }
            next = next2;
        }
        return true;
    }

    public static <T> boolean isInStrictOrder(Iterable<? extends T> iterable, Comparator<T> comparator) {
        bqc.checkNotNull(comparator);
        Iterator<? extends T> it = iterable.iterator();
        if (!it.hasNext()) {
            return true;
        }
        T next = it.next();
        while (it.hasNext()) {
            T next2 = it.next();
            if (comparator.compare(next, next2) >= 0) {
                return false;
            }
            next = next2;
        }
        return true;
    }

    @ye7
    public static <T> Collector<T, ?, List<T>> least(final int k, final Comparator<? super T> comparator) {
        a82.b(k, "k");
        bqc.checkNotNull(comparator);
        return Collector.of(new Supplier() { // from class: ed2
            @Override // java.util.function.Supplier
            public final Object get() {
                return cfg.least(k, comparator);
            }
        }, new BiConsumer() { // from class: fd2
            @Override // java.util.function.BiConsumer
            public final void accept(Object obj, Object obj2) {
                ((cfg) obj).offer(obj2);
            }
        }, new BinaryOperator() { // from class: gd2
            @Override // java.util.function.BiFunction
            public final Object apply(Object obj, Object obj2) {
                return ((cfg) obj).a((cfg) obj2);
            }
        }, new Function() { // from class: hd2
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return ((cfg) obj).topK();
            }
        }, Collector.Characteristics.UNORDERED);
    }

    public static <T, S extends T> Comparator<Iterable<S>> lexicographical(Comparator<T> comparator) {
        return new pr8((Comparator) bqc.checkNotNull(comparator));
    }

    public static <T extends Comparable<? super T>> T max(T a, T b) {
        return a.compareTo(b) >= 0 ? a : b;
    }

    public static <T extends Comparable<? super T>> T min(T a, T b) {
        return a.compareTo(b) <= 0 ? a : b;
    }

    @kzb
    public static <T> T max(@kzb T a, @kzb T b, Comparator<? super T> comparator) {
        return comparator.compare(a, b) >= 0 ? a : b;
    }

    @kzb
    public static <T> T min(@kzb T a, @kzb T b, Comparator<? super T> comparator) {
        return comparator.compare(a, b) <= 0 ? a : b;
    }
}
