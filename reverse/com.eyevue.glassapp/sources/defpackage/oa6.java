package defpackage;

import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.SortedSet;

/* JADX INFO: loaded from: classes5.dex */
@d17(emulated = true)
@np4
public abstract class oa6<E> implements Iterable<E> {
    public final cqb<Iterable<E>> a;

    public class a extends oa6<E> {
        public final /* synthetic */ Iterable b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(Iterable iterable, final Iterable val$iterable) {
            super(iterable);
            this.b = val$iterable;
        }

        @Override // java.lang.Iterable
        public Iterator<E> iterator() {
            return this.b.iterator();
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    public class b<T> extends oa6<T> {
        public final /* synthetic */ Iterable b;

        public b(final Iterable val$inputs) {
            this.b = val$inputs;
        }

        @Override // java.lang.Iterable
        public Iterator<T> iterator() {
            return f48.concat(f48.transform(this.b.iterator(), new pa6()));
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    public class c<T> extends oa6<T> {
        public final /* synthetic */ Iterable[] b;

        public class a extends a2<Iterator<? extends T>> {
            public a(int size) {
                super(size);
            }

            @Override // defpackage.a2
            public Iterator<? extends T> get(int i) {
                return c.this.b[i].iterator();
            }
        }

        public c(final Iterable[] val$inputs) {
            this.b = val$inputs;
        }

        @Override // java.lang.Iterable
        public Iterator<T> iterator() {
            return f48.concat(new a(this.b.length));
        }
    }

    public static class d<E> implements bn6<Iterable<E>, oa6<E>> {
        private d() {
        }

        @Override // defpackage.bn6
        public oa6<E> apply(Iterable<E> fromObject) {
            return oa6.from(fromObject);
        }
    }

    public oa6() {
        this.a = cqb.absent();
    }

    public static <T> oa6<T> concat(Iterable<? extends T> a2, Iterable<? extends T> b2) {
        return concatNoDefensiveCopy(a2, b2);
    }

    private static <T> oa6<T> concatNoDefensiveCopy(final Iterable<? extends T>... inputs) {
        for (Iterable<? extends T> iterable : inputs) {
            bqc.checkNotNull(iterable);
        }
        return new c(inputs);
    }

    public static <E> oa6<E> from(final Iterable<E> iterable) {
        return iterable instanceof oa6 ? (oa6) iterable : new a(iterable, iterable);
    }

    private Iterable<E> getDelegate() {
        return this.a.or(this);
    }

    public static <E> oa6<E> of() {
        return from(Collections.emptyList());
    }

    public final boolean allMatch(rqc<? super E> predicate) {
        return e48.all(getDelegate(), predicate);
    }

    public final boolean anyMatch(rqc<? super E> predicate) {
        return e48.any(getDelegate(), predicate);
    }

    public final oa6<E> append(Iterable<? extends E> other) {
        return concat(getDelegate(), other);
    }

    public final boolean contains(@tv1 Object target) {
        return e48.contains(getDelegate(), target);
    }

    @vn1
    public final <C extends Collection<? super E>> C copyInto(C collection) {
        bqc.checkNotNull(collection);
        Iterable<E> delegate = getDelegate();
        if (delegate instanceof Collection) {
            collection.addAll((Collection) delegate);
        } else {
            Iterator<E> it = delegate.iterator();
            while (it.hasNext()) {
                collection.add(it.next());
            }
        }
        return collection;
    }

    public final oa6<E> cycle() {
        return from(e48.cycle(getDelegate()));
    }

    public final oa6<E> filter(rqc<? super E> predicate) {
        return from(e48.filter(getDelegate(), predicate));
    }

    public final cqb<E> first() {
        Iterator<E> it = getDelegate().iterator();
        return it.hasNext() ? cqb.of(it.next()) : cqb.absent();
    }

    public final cqb<E> firstMatch(rqc<? super E> predicate) {
        return e48.tryFind(getDelegate(), predicate);
    }

    @kzb
    public final E get(int i) {
        return (E) e48.get(getDelegate(), i);
    }

    public final <K> sk7<K, E> index(bn6<? super E, K> keyFunction) {
        return hna.index(getDelegate(), keyFunction);
    }

    public final boolean isEmpty() {
        return !getDelegate().iterator().hasNext();
    }

    public final String join(g78 joiner) {
        return joiner.join(this);
    }

    public final cqb<E> last() {
        E next;
        Iterable<E> delegate = getDelegate();
        if (delegate instanceof List) {
            List list = (List) delegate;
            return list.isEmpty() ? cqb.absent() : cqb.of(list.get(list.size() - 1));
        }
        Iterator<E> it = delegate.iterator();
        if (!it.hasNext()) {
            return cqb.absent();
        }
        if (delegate instanceof SortedSet) {
            return cqb.of(((SortedSet) delegate).last());
        }
        do {
            next = it.next();
        } while (it.hasNext());
        return cqb.of(next);
    }

    public final oa6<E> limit(int maxSize) {
        return from(e48.limit(getDelegate(), maxSize));
    }

    public final int size() {
        return e48.size(getDelegate());
    }

    public final oa6<E> skip(int numberToSkip) {
        return from(e48.skip(getDelegate(), numberToSkip));
    }

    @g17
    public final E[] toArray(Class<E> cls) {
        return (E[]) e48.toArray(getDelegate(), cls);
    }

    public final qk7<E> toList() {
        return qk7.copyOf(getDelegate());
    }

    public final <V> uk7<E, V> toMap(bn6<? super E, V> valueFunction) {
        return lg9.toMap(getDelegate(), valueFunction);
    }

    public final cl7<E> toMultiset() {
        return cl7.copyOf(getDelegate());
    }

    public final ml7<E> toSet() {
        return ml7.copyOf(getDelegate());
    }

    public final qk7<E> toSortedList(Comparator<? super E> comparator) {
        return wqb.from(comparator).immutableSortedCopy(getDelegate());
    }

    public final bm7<E> toSortedSet(Comparator<? super E> comparator) {
        return bm7.copyOf(comparator, getDelegate());
    }

    public String toString() {
        return e48.toString(getDelegate());
    }

    public final <T> oa6<T> transform(bn6<? super E, T> function) {
        return from(e48.transform(getDelegate(), function));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public <T> oa6<T> transformAndConcat(bn6<? super E, ? extends Iterable<? extends T>> function) {
        return concat(transform(function));
    }

    public final <K> uk7<K, E> uniqueIndex(bn6<? super E, K> keyFunction) {
        return lg9.uniqueIndex(getDelegate(), keyFunction);
    }

    public static <T> oa6<T> concat(Iterable<? extends T> a2, Iterable<? extends T> b2, Iterable<? extends T> c2) {
        return concatNoDefensiveCopy(a2, b2, c2);
    }

    public static <E> oa6<E> of(@kzb E element, E... elements) {
        return from(dy8.asList(element, elements));
    }

    public final oa6<E> append(E... elements) {
        return concat(getDelegate(), Arrays.asList(elements));
    }

    @g17
    public final <T> oa6<T> filter(Class<T> type) {
        return from(e48.filter((Iterable<?>) getDelegate(), (Class) type));
    }

    public oa6(Iterable<E> iterable) {
        this.a = cqb.of(iterable);
    }

    public static <T> oa6<T> concat(Iterable<? extends T> a2, Iterable<? extends T> b2, Iterable<? extends T> c2, Iterable<? extends T> d2) {
        return concatNoDefensiveCopy(a2, b2, c2, d2);
    }

    @SafeVarargs
    public static <T> oa6<T> concat(Iterable<? extends T>... inputs) {
        return concatNoDefensiveCopy((Iterable[]) Arrays.copyOf(inputs, inputs.length));
    }

    public static <E> oa6<E> from(E[] elements) {
        return from(Arrays.asList(elements));
    }

    public static <T> oa6<T> concat(final Iterable<? extends Iterable<? extends T>> inputs) {
        bqc.checkNotNull(inputs);
        return new b(inputs);
    }

    @Deprecated
    @xp7(replacement = "checkNotNull(iterable)", staticImports = {"com.google.common.base.Preconditions.checkNotNull"})
    public static <E> oa6<E> from(oa6<E> iterable) {
        return (oa6) bqc.checkNotNull(iterable);
    }
}
