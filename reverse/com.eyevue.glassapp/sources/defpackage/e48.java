package defpackage;

import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.Queue;
import java.util.RandomAccess;
import java.util.Set;

/* JADX INFO: loaded from: classes5.dex */
@d17(emulated = true)
@np4
public final class e48 {

    /* JADX INFO: Add missing generic type declarations: [T] */
    public class a<T> extends oa6<T> {
        public final /* synthetic */ Iterable b;

        public a(final Iterable val$iterable) {
            this.b = val$iterable;
        }

        @Override // java.lang.Iterable
        public Iterator<T> iterator() {
            return f48.cycle(this.b);
        }

        @Override // defpackage.oa6
        public String toString() {
            return this.b.toString() + " (cycled)";
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    public class b<T> extends oa6<List<T>> {
        public final /* synthetic */ Iterable b;
        public final /* synthetic */ int c;

        public b(final Iterable val$iterable, final int val$size) {
            this.b = val$iterable;
            this.c = val$size;
        }

        @Override // java.lang.Iterable
        public Iterator<List<T>> iterator() {
            return f48.partition(this.b.iterator(), this.c);
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    public class c<T> extends oa6<List<T>> {
        public final /* synthetic */ Iterable b;
        public final /* synthetic */ int c;

        public c(final Iterable val$iterable, final int val$size) {
            this.b = val$iterable;
            this.c = val$size;
        }

        @Override // java.lang.Iterable
        public Iterator<List<T>> iterator() {
            return f48.paddedPartition(this.b.iterator(), this.c);
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    public class d<T> extends oa6<T> {
        public final /* synthetic */ Iterable b;
        public final /* synthetic */ rqc c;

        public d(final Iterable val$unfiltered, final rqc val$retainIfTrue) {
            this.b = val$unfiltered;
            this.c = val$retainIfTrue;
        }

        @Override // java.lang.Iterable
        public Iterator<T> iterator() {
            return f48.filter(this.b.iterator(), this.c);
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    public class e<T> extends oa6<T> {
        public final /* synthetic */ Iterable b;
        public final /* synthetic */ bn6 c;

        public e(final Iterable val$fromIterable, final bn6 val$function) {
            this.b = val$fromIterable;
            this.c = val$function;
        }

        @Override // java.lang.Iterable
        public Iterator<T> iterator() {
            return f48.transform(this.b.iterator(), this.c);
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    public class f<T> extends oa6<T> {
        public final /* synthetic */ Iterable b;
        public final /* synthetic */ int c;

        public class a implements Iterator<T> {
            public boolean a = true;
            public final /* synthetic */ Iterator b;
            public final /* synthetic */ f c;

            public a(final f this$0, final Iterator val$iterator) {
                this.b = val$iterator;
                this.c = this$0;
            }

            @Override // java.util.Iterator
            public boolean hasNext() {
                return this.b.hasNext();
            }

            @Override // java.util.Iterator
            @kzb
            public T next() {
                T t = (T) this.b.next();
                this.a = false;
                return t;
            }

            @Override // java.util.Iterator
            public void remove() {
                a82.e(!this.a);
                this.b.remove();
            }
        }

        public f(final Iterable val$iterable, final int val$numberToSkip) {
            this.b = val$iterable;
            this.c = val$numberToSkip;
        }

        @Override // java.lang.Iterable
        public Iterator<T> iterator() {
            Iterable iterable = this.b;
            if (iterable instanceof List) {
                List list = (List) iterable;
                return list.subList(Math.min(list.size(), this.c), list.size()).iterator();
            }
            Iterator<T> it = iterable.iterator();
            f48.advance(it, this.c);
            return new a(this, it);
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    public class g<T> extends oa6<T> {
        public final /* synthetic */ Iterable b;
        public final /* synthetic */ int c;

        public g(final Iterable val$iterable, final int val$limitSize) {
            this.b = val$iterable;
            this.c = val$limitSize;
        }

        @Override // java.lang.Iterable
        public Iterator<T> iterator() {
            return f48.limit(this.b.iterator(), this.c);
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    public class h<T> extends oa6<T> {
        public final /* synthetic */ Iterable b;

        public h(final Iterable val$iterable) {
            this.b = val$iterable;
        }

        @Override // java.lang.Iterable
        public Iterator<T> iterator() {
            Iterable iterable = this.b;
            return iterable instanceof Queue ? new zu2((Queue) iterable) : f48.consumingIterator(iterable.iterator());
        }

        @Override // defpackage.oa6
        public String toString() {
            return "Iterables.consumingIterable(...)";
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    public class i<T> extends oa6<T> {
        public final /* synthetic */ Iterable b;
        public final /* synthetic */ Comparator c;

        public i(final Iterable val$iterables, final Comparator val$comparator) {
            this.b = val$iterables;
            this.c = val$comparator;
        }

        @Override // java.lang.Iterable
        public Iterator<T> iterator() {
            return f48.mergeSorted(e48.transform(this.b, new pa6()), this.c);
        }
    }

    public static final class j<T> extends oa6<T> {
        public final Iterable<? extends T> b;

        public /* synthetic */ j(Iterable iterable, a aVar) {
            this(iterable);
        }

        @Override // java.lang.Iterable
        public Iterator<T> iterator() {
            return f48.unmodifiableIterator(this.b.iterator());
        }

        @Override // defpackage.oa6
        public String toString() {
            return this.b.toString();
        }

        private j(Iterable<? extends T> iterable) {
            this.b = iterable;
        }
    }

    private e48() {
    }

    @tv1
    public static <T> T a(Iterable<T> removeFrom, rqc<? super T> predicate) {
        bqc.checkNotNull(predicate);
        Iterator<T> it = removeFrom.iterator();
        while (it.hasNext()) {
            T next = it.next();
            if (predicate.apply(next)) {
                it.remove();
                return next;
            }
        }
        return null;
    }

    @vn1
    public static <T> boolean addAll(Collection<T> addTo, Iterable<? extends T> elementsToAdd) {
        return elementsToAdd instanceof Collection ? addTo.addAll((Collection) elementsToAdd) : f48.addAll(addTo, ((Iterable) bqc.checkNotNull(elementsToAdd)).iterator());
    }

    public static <T> boolean all(Iterable<T> iterable, rqc<? super T> predicate) {
        return f48.all(iterable.iterator(), predicate);
    }

    public static <T> boolean any(Iterable<T> iterable, rqc<? super T> predicate) {
        return f48.any(iterable.iterator(), predicate);
    }

    public static Object[] b(Iterable<?> iterable) {
        return castOrCopyToCollection(iterable).toArray();
    }

    public static <T> T[] c(Iterable<? extends T> iterable, T[] tArr) {
        return (T[]) castOrCopyToCollection(iterable).toArray(tArr);
    }

    private static <E> Collection<E> castOrCopyToCollection(Iterable<E> iterable) {
        return iterable instanceof Collection ? (Collection) iterable : dy8.newArrayList(iterable.iterator());
    }

    public static <T> Iterable<T> concat(Iterable<? extends T> a2, Iterable<? extends T> b2) {
        return oa6.concat(a2, b2);
    }

    public static <T> Iterable<T> consumingIterable(final Iterable<T> iterable) {
        bqc.checkNotNull(iterable);
        return new h(iterable);
    }

    public static boolean contains(Iterable<? extends Object> iterable, @tv1 Object element) {
        return iterable instanceof Collection ? p82.d((Collection) iterable, element) : f48.contains(iterable.iterator(), element);
    }

    public static <T> Iterable<T> cycle(final Iterable<T> iterable) {
        bqc.checkNotNull(iterable);
        return new a(iterable);
    }

    public static boolean elementsEqual(Iterable<?> iterable1, Iterable<?> iterable2) {
        if ((iterable1 instanceof Collection) && (iterable2 instanceof Collection) && ((Collection) iterable1).size() != ((Collection) iterable2).size()) {
            return false;
        }
        return f48.elementsEqual(iterable1.iterator(), iterable2.iterator());
    }

    public static <T> Iterable<T> filter(final Iterable<T> unfiltered, final rqc<? super T> retainIfTrue) {
        bqc.checkNotNull(unfiltered);
        bqc.checkNotNull(retainIfTrue);
        return new d(unfiltered, retainIfTrue);
    }

    @kzb
    public static <T> T find(Iterable<T> iterable, rqc<? super T> rqcVar) {
        return (T) f48.find(iterable.iterator(), rqcVar);
    }

    public static int frequency(Iterable<?> iterable, @tv1 Object obj) {
        if (iterable instanceof nna) {
            return ((nna) iterable).count(obj);
        }
        return iterable instanceof Set ? ((Set) iterable).contains(obj) ? 1 : 0 : f48.frequency(iterable.iterator(), obj);
    }

    @kzb
    public static <T> T get(Iterable<T> iterable, int i2) {
        bqc.checkNotNull(iterable);
        return iterable instanceof List ? (T) ((List) iterable).get(i2) : (T) f48.get(iterable.iterator(), i2);
    }

    @kzb
    public static <T> T getFirst(Iterable<? extends T> iterable, @kzb T t) {
        return (T) f48.getNext(iterable.iterator(), t);
    }

    @kzb
    public static <T> T getLast(Iterable<T> iterable) {
        if (!(iterable instanceof List)) {
            return (T) f48.getLast(iterable.iterator());
        }
        List list = (List) iterable;
        if (list.isEmpty()) {
            throw new NoSuchElementException();
        }
        return (T) getLastInNonemptyList(list);
    }

    @kzb
    private static <T> T getLastInNonemptyList(List<T> list) {
        return list.get(list.size() - 1);
    }

    @kzb
    public static <T> T getOnlyElement(Iterable<T> iterable) {
        return (T) f48.getOnlyElement(iterable.iterator());
    }

    public static <T> int indexOf(Iterable<T> iterable, rqc<? super T> predicate) {
        return f48.indexOf(iterable.iterator(), predicate);
    }

    public static boolean isEmpty(Iterable<?> iterable) {
        return iterable instanceof Collection ? ((Collection) iterable).isEmpty() : !iterable.iterator().hasNext();
    }

    public static <T> Iterable<T> limit(final Iterable<T> iterable, final int limitSize) {
        bqc.checkNotNull(iterable);
        bqc.checkArgument(limitSize >= 0, "limit is negative");
        return new g(iterable, limitSize);
    }

    public static <T> Iterable<T> mergeSorted(final Iterable<? extends Iterable<? extends T>> iterables, final Comparator<? super T> comparator) {
        bqc.checkNotNull(iterables, "iterables");
        bqc.checkNotNull(comparator, "comparator");
        return new j(new i(iterables, comparator), null);
    }

    public static <T> Iterable<List<T>> paddedPartition(final Iterable<T> iterable, final int size) {
        bqc.checkNotNull(iterable);
        bqc.checkArgument(size > 0);
        return new c(iterable, size);
    }

    public static <T> Iterable<List<T>> partition(final Iterable<T> iterable, final int size) {
        bqc.checkNotNull(iterable);
        bqc.checkArgument(size > 0);
        return new b(iterable, size);
    }

    @vn1
    public static boolean removeAll(Iterable<?> removeFrom, Collection<?> elementsToRemove) {
        return removeFrom instanceof Collection ? ((Collection) removeFrom).removeAll((Collection) bqc.checkNotNull(elementsToRemove)) : f48.removeAll(removeFrom.iterator(), elementsToRemove);
    }

    @vn1
    public static <T> boolean removeIf(Iterable<T> removeFrom, rqc<? super T> predicate) {
        return ((removeFrom instanceof RandomAccess) && (removeFrom instanceof List)) ? removeIfFromRandomAccessList((List) removeFrom, (rqc) bqc.checkNotNull(predicate)) : f48.removeIf(removeFrom.iterator(), predicate);
    }

    private static <T> boolean removeIfFromRandomAccessList(List<T> list, rqc<? super T> predicate) {
        int i2 = 0;
        int i3 = 0;
        while (i2 < list.size()) {
            T t = list.get(i2);
            if (!predicate.apply(t)) {
                if (i2 > i3) {
                    try {
                        list.set(i3, t);
                    } catch (IllegalArgumentException unused) {
                        slowRemoveIfForRemainingElements(list, predicate, i3, i2);
                        return true;
                    } catch (UnsupportedOperationException unused2) {
                        slowRemoveIfForRemainingElements(list, predicate, i3, i2);
                        return true;
                    }
                }
                i3++;
            }
            i2++;
        }
        list.subList(i3, list.size()).clear();
        return i2 != i3;
    }

    @vn1
    public static boolean retainAll(Iterable<?> removeFrom, Collection<?> elementsToRetain) {
        return removeFrom instanceof Collection ? ((Collection) removeFrom).retainAll((Collection) bqc.checkNotNull(elementsToRetain)) : f48.retainAll(removeFrom.iterator(), elementsToRetain);
    }

    public static int size(Iterable<?> iterable) {
        return iterable instanceof Collection ? ((Collection) iterable).size() : f48.size(iterable.iterator());
    }

    public static <T> Iterable<T> skip(final Iterable<T> iterable, final int numberToSkip) {
        bqc.checkNotNull(iterable);
        bqc.checkArgument(numberToSkip >= 0, "number to skip cannot be negative");
        return new f(iterable, numberToSkip);
    }

    private static <T> void slowRemoveIfForRemainingElements(List<T> list, rqc<? super T> predicate, int to, int from) {
        for (int size = list.size() - 1; size > from; size--) {
            if (predicate.apply(list.get(size))) {
                list.remove(size);
            }
        }
        for (int i2 = from - 1; i2 >= to; i2--) {
            list.remove(i2);
        }
    }

    @g17
    public static <T> T[] toArray(Iterable<? extends T> iterable, Class<T> cls) {
        return (T[]) c(iterable, v2b.newArray(cls, 0));
    }

    public static String toString(Iterable<?> iterable) {
        return f48.toString(iterable.iterator());
    }

    public static <F, T> Iterable<T> transform(final Iterable<F> fromIterable, final bn6<? super F, ? extends T> function) {
        bqc.checkNotNull(fromIterable);
        bqc.checkNotNull(function);
        return new e(fromIterable, function);
    }

    public static <T> cqb<T> tryFind(Iterable<T> iterable, rqc<? super T> predicate) {
        return f48.tryFind(iterable.iterator(), predicate);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static <T> Iterable<T> unmodifiableIterable(final Iterable<? extends T> iterable) {
        bqc.checkNotNull(iterable);
        return ((iterable instanceof j) || (iterable instanceof gk7)) ? iterable : new j(iterable, null);
    }

    public static <T> Iterable<T> concat(Iterable<? extends T> a2, Iterable<? extends T> b2, Iterable<? extends T> c2) {
        return oa6.concat(a2, b2, c2);
    }

    @tv1
    public static <T> T find(Iterable<? extends T> iterable, rqc<? super T> rqcVar, @tv1 T t) {
        return (T) f48.find(iterable.iterator(), rqcVar, t);
    }

    @kzb
    public static <T> T getOnlyElement(Iterable<? extends T> iterable, @kzb T t) {
        return (T) f48.getOnlyElement(iterable.iterator(), t);
    }

    public static <T> Iterable<T> concat(Iterable<? extends T> a2, Iterable<? extends T> b2, Iterable<? extends T> c2, Iterable<? extends T> d2) {
        return oa6.concat(a2, b2, c2, d2);
    }

    @SafeVarargs
    public static <T> Iterable<T> cycle(T... elements) {
        return cycle(dy8.newArrayList(elements));
    }

    @SafeVarargs
    public static <T> Iterable<T> concat(Iterable<? extends T>... inputs) {
        return oa6.concat(inputs);
    }

    @g17
    public static <T> Iterable<T> filter(final Iterable<?> unfiltered, final Class<T> desiredType) {
        bqc.checkNotNull(unfiltered);
        bqc.checkNotNull(desiredType);
        return filter(unfiltered, vqc.instanceOf(desiredType));
    }

    @Deprecated
    public static <E> Iterable<E> unmodifiableIterable(gk7<E> iterable) {
        return (Iterable) bqc.checkNotNull(iterable);
    }

    public static <T> Iterable<T> concat(Iterable<? extends Iterable<? extends T>> inputs) {
        return oa6.concat(inputs);
    }

    @kzb
    public static <T> T get(Iterable<? extends T> iterable, int i2, @kzb T t) {
        bqc.checkNotNull(iterable);
        f48.a(i2);
        if (iterable instanceof List) {
            List listB = dy8.b(iterable);
            return i2 < listB.size() ? (T) listB.get(i2) : t;
        }
        Iterator<? extends T> it = iterable.iterator();
        f48.advance(it, i2);
        return (T) f48.getNext(it, t);
    }

    @kzb
    public static <T> T getLast(Iterable<? extends T> iterable, @kzb T t) {
        if (iterable instanceof Collection) {
            if (((Collection) iterable).isEmpty()) {
                return t;
            }
            if (iterable instanceof List) {
                return (T) getLastInNonemptyList(dy8.b(iterable));
            }
        }
        return (T) f48.getLast(iterable.iterator(), t);
    }
}
